package io.ably.lib.util;

import io.ably.lib.transport.Defaults;
import java.util.Map;

/* loaded from: classes11.dex */
public class AgentHeaderCreator {
    public static final String AGENT_DIVIDER = "/";
    private static final String AGENT_ENTRY_SEPARATOR = " ";

    public static String create(Map<String, String> map, PlatformAgentProvider platformAgentProvider) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(Defaults.ABLY_AGENT_VERSION);
        if (map != null && !map.isEmpty()) {
            sb4.append(AGENT_ENTRY_SEPARATOR);
            sb4.append(getAdditionalAgentEntries(map));
        }
        String strCreatePlatformAgent = platformAgentProvider.createPlatformAgent();
        if (strCreatePlatformAgent != null) {
            sb4.append(AGENT_ENTRY_SEPARATOR);
            sb4.append(strCreatePlatformAgent);
        }
        return sb4.toString();
    }

    private static String getAdditionalAgentEntries(Map<String, String> map) {
        StringBuilder sb4 = new StringBuilder();
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            sb4.append(str);
            if (str2 != null) {
                sb4.append(AGENT_DIVIDER);
                sb4.append(str2);
            }
            sb4.append(AGENT_ENTRY_SEPARATOR);
        }
        return sb4.toString().trim();
    }
}
