package com.bookerthegeek.badrealms.extension;

import com.bookerthegeek.badrealms.ChatReportStatus;

public interface ServerDataExtension {
    ChatReportStatus badrealms$status();
    void badrealms$setPreventsChatReports(boolean value);
}
