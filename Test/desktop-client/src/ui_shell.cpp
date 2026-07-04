#include "ui_shell.h"

#include <iostream>
#include <string>

namespace zaladrion::desktop {
namespace {
void printDivider() {
    std::cout << "--------------------------------------------------\n";
}
} // namespace

DesktopShell::DesktopShell() = default;

int DesktopShell::run() {
    std::cout << "Zaladrion Desktop Client\n";
    std::cout << "Local protocol shell for the Fabric backend\n";
    printDivider();

    refreshState();
    while (true) {
        renderMainMenu();
        int choice = 0;
        std::cout << "Select an option: ";
        std::cin >> choice;

        if (choice == 1) {
            refreshState();
        } else if (choice == 2) {
            std::string moduleName;
            std::cout << "Module name: ";
            std::cin >> moduleName;
            std::string error;
            if (client_.toggleModule(moduleName, true, error)) {
                std::cout << "Module enabled.\n";
            } else {
                std::cout << "Toggle failed: " << error << "\n";
            }
        } else if (choice == 3) {
            std::string error;
            if (client_.saveConfig(error)) {
                std::cout << "Config saved.\n";
            } else {
                std::cout << "Save failed: " << error << "\n";
            }
        } else if (choice == 4) {
            refreshState();
            std::cout << "State reloaded.\n";
        } else if (choice == 5) {
            break;
        }
    }

    return 0;
}

void DesktopShell::refreshState() {
    std::string error;
    if (client_.getState(state_, error)) {
        std::cout << "Connected to local backend.\n";
        renderStatus();
    } else {
        std::cout << "Connection failed: " << error << "\n";
    }
}

void DesktopShell::renderMainMenu() {
    std::cout << "1. Refresh state\n";
    std::cout << "2. Enable module\n";
    std::cout << "3. Save config\n";
    std::cout << "4. Reload config\n";
    std::cout << "5. Quit\n";
    printDivider();
}

void DesktopShell::renderStatus() {
    std::cout << "Protocol version: " << state_.protocolVersion << "\n";
    std::cout << "Active profile: " << state_.activeProfile << "\n";
    std::cout << "Profiles available: ";
    for (const auto& profile : state_.profiles) {
        std::cout << profile << " ";
    }
    std::cout << "\n";
    std::cout << "Modules tracked: " << state_.modules.size() << "\n";
    printDivider();
}
} // namespace zaladrion::desktop
