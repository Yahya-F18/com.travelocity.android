package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaqw {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzaqu zzaquVar, String str) throws SecurityException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("# ");
        sb4.append(str);
        zzc(zzaquVar, sb4, 0);
        return sb4.toString();
    }

    public static void zzb(StringBuilder sb4, int i14, String str, Object obj) throws SecurityException {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb4, i14, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it4 = ((Map) obj).entrySet().iterator();
            while (it4.hasNext()) {
                zzb(sb4, i14, str, (Map.Entry) it4.next());
            }
            return;
        }
        sb4.append('\n');
        zzd(i14, sb4);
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
            zzaok zzaokVar = zzaok.zzb;
            sb4.append(zzarq.zza(new zzaoj(((String) obj).getBytes(zzapy.zza))));
            sb4.append('\"');
            return;
        }
        if (obj instanceof zzaok) {
            sb4.append(": \"");
            sb4.append(zzarq.zza((zzaok) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof zzapo) {
            sb4.append(" {");
            zzc((zzapo) obj, sb4, i14 + 2);
            sb4.append("\n");
            zzd(i14, sb4);
            sb4.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb4.append(": ");
            sb4.append(obj);
            return;
        }
        int i16 = i14 + 2;
        sb4.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb4, i16, Element.JSON_PROPERTY_KEY, entry.getKey());
        zzb(sb4, i16, "value", entry.getValue());
        sb4.append("\n");
        zzd(i14, sb4);
        sb4.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzc(com.google.android.libraries.places.internal.zzaqu r18, java.lang.StringBuilder r19, int r20) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzaqw.zzc(com.google.android.libraries.places.internal.zzaqu, java.lang.StringBuilder, int):void");
    }

    private static void zzd(int i14, StringBuilder sb4) {
        while (i14 > 0) {
            int i15 = 80;
            if (i14 <= 80) {
                i15 = i14;
            }
            sb4.append(zza, 0, i15);
            i14 -= i15;
        }
    }
}
