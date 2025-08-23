package com.google.android.libraries.places.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.Iterator;
import mm3.C52594c;
import nm3.AbstractC55477b2;
import nm3.AbstractC55519p0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzol {
    public static final /* synthetic */ int zza = 0;
    private static final AbstractC55519p0 zzb = AbstractC55519p0.m172973G("http", CarSearchUrlQueryParams.SCHEME_HTTPS, "mailto", "ftp");
    private static final AbstractC55519p0 zzc = AbstractC55519p0.m172975J("audio/3gpp2", "audio/3gpp", "audio/aac", "audio/midi", "audio/mp3", "audio/mp4", "audio/mpeg", "audio/oga", "audio/ogg", "audio/opus", "audio/x-m4a", "audio/x-matroska", "audio/x-wav", "audio/wav", "audio/webm", "image/bmp", "image/gif", "image/jpeg", "image/jpg", "image/png", "image/svg+xml", "image/tiff", "image/webp", "image/x-icon", "video/mpeg", "video/mp4", "video/ogg", "video/webm", "video/x-matroska", "font/ttf");
    private static final AbstractC55519p0 zzd = AbstractC55519p0.m172969C();

    /* JADX WARN: Multi-variable type inference failed */
    public static zzok zza(String str, zzok zzokVar) {
        char cCharAt;
        int i14;
        char cCharAt2;
        char cCharAt3;
        AbstractC55519p0 abstractC55519p0 = zzd;
        String strM165221e = C52594c.m165221e(str);
        AbstractC55477b2 it = zzb.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (strM165221e.startsWith("data:")) {
                    String strM165221e2 = C52594c.m165221e(str);
                    if (strM165221e2.startsWith("data:") && strM165221e2.length() > 5) {
                        int i15 = 5;
                        while (i15 < strM165221e2.length() && (cCharAt3 = strM165221e2.charAt(i15)) != ';' && cCharAt3 != ',') {
                            i15++;
                        }
                        if (zzc.contains(strM165221e2.substring(5, i15)) && strM165221e2.startsWith(";base64,", i15) && (i14 = i15 + 8) < strM165221e2.length()) {
                            while (i14 < strM165221e2.length() && (cCharAt2 = strM165221e2.charAt(i14)) != '=') {
                                if ((cCharAt2 < 'a' || cCharAt2 > 'z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '/')) {
                                    break;
                                }
                                i14++;
                            }
                            while (i14 < strM165221e2.length()) {
                                if (strM165221e2.charAt(i14) == '=') {
                                    i14++;
                                }
                            }
                        }
                    }
                    return zzokVar;
                }
                Iterator<E> it4 = abstractC55519p0.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (strM165221e.startsWith(String.valueOf(C52594c.m165221e(((zzog) it4.next()).name()).replace('_', '-')).concat(":"))) {
                            break;
                        }
                    } else {
                        for (int i16 = 0; i16 < str.length() && (cCharAt = str.charAt(i16)) != '#' && cCharAt != '/'; i16++) {
                            if (cCharAt != ':') {
                                if (cCharAt == '?') {
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                if (strM165221e.startsWith(String.valueOf((String) it.next()).concat(":"))) {
                    break;
                }
            }
        }
        return new zzok(str);
    }
}
