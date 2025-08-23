package com.google.android.libraries.places.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\nH\u0000\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005¨\u0006\r"}, m122960d2 = {"BASE64", "", "getBASE64$annotations", "()V", "getBASE64", "()[B", "BASE64_URL_SAFE", "getBASE64_URL_SAFE$annotations", "getBASE64_URL_SAFE", "decodeBase64ToArray", "", "encodeBase64", "map", "third_party.java_src.okio_okio-jvm"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes10.dex */
public final class zzboq {

    @NotNull
    private static final byte[] zza;

    static {
        zzboz zzbozVar = zzboz.zza;
        zza = zzboy.zza("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getZzb();
        zzboy.zza("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
    }

    public static /* synthetic */ String zza(byte[] bArr, byte[] bArr2, int i14, Object obj) {
        byte[] map = zza;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        int length = bArr.length;
        int i15 = length + 2;
        int i16 = length - (length % 3);
        byte[] bArr3 = new byte[(i15 / 3) * 4];
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16) {
            int i19 = i18 + 3;
            byte b14 = bArr[i17];
            int i24 = i17 + 2;
            byte b15 = bArr[i17 + 1];
            i17 += 3;
            byte b16 = bArr[i24];
            bArr3[i18] = map[(b14 & 255) >> 2];
            bArr3[i18 + 1] = map[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            bArr3[i18 + 2] = map[((b15 & 15) << 2) | ((b16 & 255) >> 6)];
            i18 += 4;
            bArr3[i19] = map[b16 & Utf8.REPLACEMENT_BYTE];
        }
        int length2 = bArr.length - i16;
        if (length2 == 1) {
            byte b17 = bArr[i17];
            bArr3[i18] = map[(b17 & 255) >> 2];
            bArr3[i18 + 1] = map[(b17 & 3) << 4];
            bArr3[i18 + 2] = 61;
            bArr3[i18 + 3] = 61;
        } else if (length2 == 2) {
            int i25 = i17 + 1;
            byte b18 = bArr[i17];
            byte b19 = bArr[i25];
            bArr3[i18] = map[(b18 & 255) >> 2];
            bArr3[i18 + 1] = map[((b18 & 3) << 4) | ((b19 & 255) >> 4)];
            bArr3[i18 + 2] = map[(b19 & 15) << 2];
            bArr3[i18 + 3] = 61;
        }
        return zzbpo.zza(bArr3);
    }
}
