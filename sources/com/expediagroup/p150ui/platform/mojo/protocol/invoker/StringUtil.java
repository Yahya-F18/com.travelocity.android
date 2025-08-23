package com.expediagroup.p150ui.platform.mojo.protocol.invoker;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class StringUtil {
    public static boolean containsIgnoreCase(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str == null && str2 == null) {
                return true;
            }
            if (str != null && str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String join(String[] strArr, String str) {
        int length = strArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strArr[0]);
        for (int i14 = 1; i14 < length; i14++) {
            sb4.append(str);
            sb4.append(strArr[i14]);
        }
        return sb4.toString();
    }

    public static String join(Collection<String> collection, String str) {
        Iterator<String> it = collection.iterator();
        StringBuilder sb4 = new StringBuilder();
        if (it.hasNext()) {
            sb4.append(it.next());
        }
        while (it.hasNext()) {
            sb4.append(str);
            sb4.append(it.next());
        }
        return sb4.toString();
    }
}
