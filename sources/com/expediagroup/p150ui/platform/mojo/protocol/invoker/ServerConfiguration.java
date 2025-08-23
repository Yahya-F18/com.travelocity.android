package com.expediagroup.p150ui.platform.mojo.protocol.invoker;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Map;

/* loaded from: classes6.dex */
public class ServerConfiguration {
    public String URL;
    public String description;
    public Map<String, ServerVariable> variables;

    public ServerConfiguration(String str, String str2, Map<String, ServerVariable> map) {
        this.URL = str;
        this.description = str2;
        this.variables = map;
    }

    public String URL(Map<String, String> map) {
        String strReplace = this.URL;
        for (Map.Entry<String, ServerVariable> entry : this.variables.entrySet()) {
            String key = entry.getKey();
            ServerVariable value = entry.getValue();
            String str = value.defaultValue;
            if (map != null && map.containsKey(key)) {
                str = map.get(key);
                if (value.enumValues.size() > 0 && !value.enumValues.contains(str)) {
                    throw new IllegalArgumentException("The variable " + key + " in the server URL has invalid value " + str + TypeaheadConstants.DOT_VALUE);
                }
            }
            strReplace = strReplace.replace("{" + key + "}", str);
        }
        return strReplace;
    }

    public String URL() {
        return URL(null);
    }
}
