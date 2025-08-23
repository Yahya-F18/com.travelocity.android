package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@KeepForSdk
/* loaded from: classes10.dex */
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder sb4, @NonNull HashMap<String, String> map) {
        sb4.append("{");
        boolean z14 = true;
        for (String str : map.keySet()) {
            if (!z14) {
                sb4.append(",");
            }
            String str2 = map.get(str);
            sb4.append("\"");
            sb4.append(str);
            sb4.append("\":");
            if (str2 == null) {
                sb4.append("null");
            } else {
                sb4.append("\"");
                sb4.append(str2);
                sb4.append("\"");
            }
            z14 = false;
        }
        sb4.append("}");
    }
}
