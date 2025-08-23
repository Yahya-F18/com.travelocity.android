package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@ShowFirstParty
@KeepForSdk
/* loaded from: classes10.dex */
public class Hex {
    private static final char[] zza = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] zzb = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NonNull
    @KeepForSdk
    public static String bytesToStringLowercase(@NonNull byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i14 = 0;
        for (byte b14 : bArr) {
            char[] cArr2 = zzb;
            cArr[i14] = cArr2[(b14 & 255) >>> 4];
            cArr[i14 + 1] = cArr2[b14 & 15];
            i14 += 2;
        }
        return new String(cArr);
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] bArr) {
        return bytesToStringUppercase(bArr, false);
    }

    @NonNull
    @KeepForSdk
    public static byte[] stringToBytes(@NonNull String str) throws IllegalArgumentException {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Hex string has odd number of characters");
        }
        byte[] bArr = new byte[length / 2];
        int i14 = 0;
        while (i14 < length) {
            int i15 = i14 + 2;
            bArr[i14 / 2] = (byte) Integer.parseInt(str.substring(i14, i15), 16);
            i14 = i15;
        }
        return bArr;
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] bArr, boolean z14) {
        int length = bArr.length;
        StringBuilder sb4 = new StringBuilder(length + length);
        for (int i14 = 0; i14 < length && (!z14 || i14 != length - 1 || (bArr[i14] & 255) != 0); i14++) {
            char[] cArr = zza;
            sb4.append(cArr[(bArr[i14] & 240) >>> 4]);
            sb4.append(cArr[bArr[i14] & 15]);
        }
        return sb4.toString();
    }
}
