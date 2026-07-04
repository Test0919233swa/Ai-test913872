#pragma once

#include <map>
#include <string>
#include <vector>

namespace zaladrion::desktop {
struct ModuleSnapshot {
    std::string name;
    std::string description;
    std::string category;
    bool enabled = false;
    int keybind = 0;
};

struct StateSnapshot {
    std::string protocolVersion;
    std::string activeProfile;
    std::string activeProfilePath;
    std::vector<std::string> profiles;
    std::map<std::string, ModuleSnapshot> modules;
};

class ProtocolClient {
public:
    explicit ProtocolClient(std::string baseUrl = "http://127.0.0.1:27864");

    bool getHealth(std::string& outBody, std::string& error);
    bool getState(StateSnapshot& outState, std::string& error);
    bool toggleModule(const std::string& moduleName, bool enabled, std::string& error);
    bool saveConfig(std::string& error);
    bool reloadConfig(StateSnapshot& outState, std::string& error);
    bool createProfile(const std::string& profileName, std::string& error);
    bool switchProfile(const std::string& profileName, std::string& error);

private:
    std::string baseUrl_;

    std::string httpGet(const std::string& path, std::string& error);
    std::string httpPost(const std::string& path, const std::string& body, std::string& error);
    static std::string trim(const std::string& value);
    static std::string extractStringValue(const std::string& body, const std::string& key);
    static bool extractBoolValue(const std::string& body, const std::string& key, bool& outValue);
    static bool extractIntValue(const std::string& body, const std::string& key, int& outValue);
};
} // namespace zaladrion::desktop
