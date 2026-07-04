#pragma once

#include "protocol_client.h"

#include <string>

namespace zaladrion::desktop {
class DesktopShell {
public:
    DesktopShell();

    int run();

private:
    ProtocolClient client_;
    StateSnapshot state_;
    std::string lastResponse_;

    void refreshState();
    void renderMainMenu();
    void renderStatus();
};
} // namespace zaladrion::desktop
