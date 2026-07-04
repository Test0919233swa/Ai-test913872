#include "protocol_client.h"

#include <array>
#include <codecvt>
#include <cctype>
#include <iostream>
#include <locale>
#include <regex>
#include <sstream>
#include <string>
#include <vector>

#ifdef _WIN32
#include <windows.h>
#include <winhttp.h>
#pragma comment(lib, "winhttp.lib")
#endif

namespace zaladrion::desktop {
namespace {
#ifdef _WIN32
std::wstring toWide(const std::string& input) {
    if (input.empty()) {
        return {};
    }

    int size = MultiByteToWideChar(CP_UTF8, 0, input.c_str(), -1, nullptr, 0);
    std::wstring output(size, L'\0');
    MultiByteToWideChar(CP_UTF8, 0, input.c_str(), -1, output.data(), size);
    return output;
}

std::string toUtf8(const std::wstring& input) {
    if (input.empty()) {
        return {};
    }

    int size = WideCharToMultiByte(CP_UTF8, 0, input.c_str(), -1, nullptr, 0, nullptr, nullptr);
    std::string output(size, '\0');
    WideCharToMultiByte(CP_UTF8, 0, input.c_str(), -1, output.data(), size, nullptr, nullptr);
    return output;
}
#endif

std::vector<std::string> extractStringArray(const std::string& body, const std::string& key) {
    std::vector<std::string> values;
    std::regex arrayRegex("\\\"" + key + "\\\"\\s*:\\s*\\[(.*?)\\]");
    std::smatch match;
    if (!std::regex_search(body, match, arrayRegex)) {
        return values;
    }

    std::string arrayBody = match[1].str();
    std::regex valueRegex(R"("([^"]*)")");
    auto begin = std::sregex_iterator(arrayBody.begin(), arrayBody.end(), valueRegex);
    auto end = std::sregex_iterator();
    for (auto it = begin; it != end; ++it) {
        values.emplace_back((*it)[1].str());
    }
    return values;
}
} // namespace

ProtocolClient::ProtocolClient(std::string baseUrl) : baseUrl_(std::move(baseUrl)) {}

bool ProtocolClient::getHealth(std::string& outBody, std::string& error) {
#ifdef _WIN32
    outBody = httpGet("/health", error);
    return error.empty();
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::getState(StateSnapshot& outState, std::string& error) {
#ifdef _WIN32
    std::string body = httpGet("/state", error);
    if (!error.empty()) {
        return false;
    }

    outState.protocolVersion = extractStringValue(body, "protocolVersion");
    outState.activeProfile = extractStringValue(body, "activeProfile");
    outState.activeProfilePath = extractStringValue(body, "activeProfilePath");
    outState.profiles = extractStringArray(body, "profiles");
    return true;
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::toggleModule(const std::string& moduleName, bool enabled, std::string& error) {
#ifdef _WIN32
    std::ostringstream body;
    body << R"({"module":" )" << moduleName << R"(","enabled":)" << (enabled ? "true" : "false") << "}";
    std::string response = httpPost("/modules/toggle", body.str(), error);
    return error.empty() && !response.empty();
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::saveConfig(std::string& error) {
#ifdef _WIN32
    std::string response = httpPost("/config/save", "{}", error);
    return error.empty() && !response.empty();
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::reloadConfig(StateSnapshot& outState, std::string& error) {
#ifdef _WIN32
    std::string body = httpPost("/config/reload", "{}", error);
    if (!error.empty()) {
        return false;
    }

    outState.protocolVersion = extractStringValue(body, "protocolVersion");
    outState.activeProfile = extractStringValue(body, "activeProfile");
    outState.activeProfilePath = extractStringValue(body, "activeProfilePath");
    outState.profiles = extractStringArray(body, "profiles");
    return true;
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::createProfile(const std::string& profileName, std::string& error) {
#ifdef _WIN32
    std::ostringstream body;
    body << R"({"profile":" )" << profileName << """; // placeholder
    std::string response = httpPost("/profiles/create", body.str(), error);
    return error.empty() && !response.empty();
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

bool ProtocolClient::switchProfile(const std::string& profileName, std::string& error) {
#ifdef _WIN32
    std::ostringstream body;
    body << R"({"profile":" )" << profileName << """; // placeholder
    std::string response = httpPost("/profiles/switch", body.str(), error);
    return error.empty() && !response.empty();
#else
    error = "This desktop client scaffold expects a Windows build environment";
    return false;
#endif
}

std::string ProtocolClient::httpGet(const std::string& path, std::string& error) {
#ifdef _WIN32
    HINTERNET session = WinHttpOpen(L"ZaladrionDesktopClient/1.0", WINHTTP_ACCESS_TYPE_DEFAULT_PROXY, WINHTTP_NO_PROXY_NAME, WINHTTP_NO_PROXY_BYPASS, 0);
    if (!session) {
        error = "Unable to initialize WinHTTP";
        return {};
    }

    std::wstring fullUrl = toWide(baseUrl_ + path);
    HINTERNET connection = WinHttpOpenRequest(session, L"GET", toWide(path).c_str(), nullptr, WINHTTP_NO_REFERER, WINHTTP_DEFAULT_ACCEPT_TYPES, 0);
    if (!connection) {
        error = "Unable to open WinHTTP request";
        WinHttpCloseHandle(session);
        return {};
    }

    if (!WinHttpSendRequest(connection, WINHTTP_NO_ADDITIONAL_HEADERS, 0, WINHTTP_NO_REQUEST_DATA, 0, 0, 0)) {
        error = "Unable to send WinHTTP request";
        WinHttpCloseHandle(connection);
        WinHttpCloseHandle(session);
        return {};
    }

    if (!WinHttpReceiveResponse(connection, nullptr)) {
        error = "Unable to receive WinHTTP response";
        WinHttpCloseHandle(connection);
        WinHttpCloseHandle(session);
        return {};
    }

    std::string response;
    DWORD bytesAvailable = 0;
    while (WinHttpQueryDataAvailable(connection, &bytesAvailable) && bytesAvailable > 0) {
        std::vector<char> buffer(bytesAvailable + 1, '\0');
        DWORD bytesRead = 0;
        if (!WinHttpReadData(connection, buffer.data(), bytesAvailable, &bytesRead)) {
            break;
        }
        response.append(buffer.data(), bytesRead);
    }

    WinHttpCloseHandle(connection);
    WinHttpCloseHandle(session);
    return response;
#else
    error = "WinHTTP is unavailable";
    return {};
#endif
}

std::string ProtocolClient::httpPost(const std::string& path, const std::string& body, std::string& error) {
#ifdef _WIN32
    HINTERNET session = WinHttpOpen(L"ZaladrionDesktopClient/1.0", WINHTTP_ACCESS_TYPE_DEFAULT_PROXY, WINHTTP_NO_PROXY_NAME, WINHTTP_NO_PROXY_BYPASS, 0);
    if (!session) {
        error = "Unable to initialize WinHTTP";
        return {};
    }

    HINTERNET connection = WinHttpOpenRequest(session, L"POST", toWide(path).c_str(), nullptr, WINHTTP_NO_REFERER, WINHTTP_DEFAULT_ACCEPT_TYPES, 0);
    if (!connection) {
        error = "Unable to open WinHTTP request";
        WinHttpCloseHandle(session);
        return {};
    }

    const wchar_t* headers = L"Content-Type: application/json";
    if (!WinHttpSendRequest(connection, headers, -1, const_cast<char*>(body.c_str()), static_cast<DWORD>(body.size()), static_cast<DWORD>(body.size()), 0)) {
        error = "Unable to send WinHTTP request";
        WinHttpCloseHandle(connection);
        WinHttpCloseHandle(session);
        return {};
    }

    if (!WinHttpReceiveResponse(connection, nullptr)) {
        error = "Unable to receive WinHTTP response";
        WinHttpCloseHandle(connection);
        WinHttpCloseHandle(session);
        return {};
    }

    std::string response;
    DWORD bytesAvailable = 0;
    while (WinHttpQueryDataAvailable(connection, &bytesAvailable) && bytesAvailable > 0) {
        std::vector<char> buffer(bytesAvailable + 1, '\0');
        DWORD bytesRead = 0;
        if (!WinHttpReadData(connection, buffer.data(), bytesAvailable, &bytesRead)) {
            break;
        }
        response.append(buffer.data(), bytesRead);
    }

    WinHttpCloseHandle(connection);
    WinHttpCloseHandle(session);
    return response;
#else
    error = "WinHTTP is unavailable";
    return {};
#endif
}

std::string ProtocolClient::trim(const std::string& value) {
    std::string output = value;
    while (!output.empty() && std::isspace(static_cast<unsigned char>(output.front()))) {
        output.erase(output.begin());
    }
    while (!output.empty() && std::isspace(static_cast<unsigned char>(output.back()))) {
        output.pop_back();
    }
    return output;
}

std::string ProtocolClient::extractStringValue(const std::string& body, const std::string& key) {
    std::regex regex("\\\"" + key + "\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"");
    std::smatch match;
    if (!std::regex_search(body, match, regex)) {
        return {};
    }
    return match[1].str();
}

bool ProtocolClient::extractBoolValue(const std::string& body, const std::string& key, bool& outValue) {
    std::regex regex("\\\"" + key + "\\\"\\s*:\\s*(true|false)");
    std::smatch match;
    if (!std::regex_search(body, match, regex)) {
        return false;
    }
    outValue = match[1].str() == "true";
    return true;
}

bool ProtocolClient::extractIntValue(const std::string& body, const std::string& key, int& outValue) {
    std::regex regex("\\\"" + key + "\\\"\\s*:\\s*(-?\\d+)");
    std::smatch match;
    if (!std::regex_search(body, match, regex)) {
        return false;
    }
    outValue = std::stoi(match[1].str());
    return true;
}
} // namespace zaladrion::desktop
