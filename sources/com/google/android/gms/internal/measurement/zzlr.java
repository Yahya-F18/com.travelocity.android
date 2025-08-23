package com.google.android.gms.internal.measurement;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzlr {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzlm zzlmVar, String str) throws SecurityException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("# ");
        sb4.append(str);
        zza(zzlmVar, sb4, 0);
        return sb4.toString();
    }

    private static void zza(int i14, StringBuilder sb4) {
        while (i14 > 0) {
            char[] cArr = zza;
            int length = i14 > cArr.length ? cArr.length : i14;
            sb4.append(cArr, 0, length);
            i14 -= length;
        }
    }

    public static void zza(StringBuilder sb4, int i14, String str, Object obj) throws SecurityException {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zza(sb4, i14, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it4 = ((Map) obj).entrySet().iterator();
            while (it4.hasNext()) {
                zza(sb4, i14, str, (Map.Entry) it4.next());
            }
            return;
        }
        sb4.append('\n');
        zza(i14, sb4);
        if (!str.isEmpty()) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(Character.toLowerCase(str.charAt(0)));
            for (int i15 = 1; i15 < str.length(); i15++) {
                char cCharAt = str.charAt(i15);
                if (Character.isUpperCase(cCharAt)) {
                    sb5.append("_");
                }
                sb5.append(Character.toLowerCase(cCharAt));
            }
            str = sb5.toString();
        }
        sb4.append(str);
        if (obj instanceof String) {
            sb4.append(": \"");
            sb4.append(zzmq.zza(zziy.zza((String) obj)));
            sb4.append('\"');
            return;
        }
        if (obj instanceof zziy) {
            sb4.append(": \"");
            sb4.append(zzmq.zza((zziy) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof zzkg) {
            sb4.append(" {");
            zza((zzkg) obj, sb4, i14 + 2);
            sb4.append("\n");
            zza(i14, sb4);
            sb4.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            sb4.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i16 = i14 + 2;
            zza(sb4, i16, Element.JSON_PROPERTY_KEY, entry.getKey());
            zza(sb4, i16, "value", entry.getValue());
            sb4.append("\n");
            zza(i14, sb4);
            sb4.append("}");
            return;
        }
        sb4.append(": ");
        sb4.append(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zza(com.google.android.gms.internal.measurement.zzlm r21, java.lang.StringBuilder r22, int r23) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlr.zza(com.google.android.gms.internal.measurement.zzlm, java.lang.StringBuilder, int):void");
    }
}
