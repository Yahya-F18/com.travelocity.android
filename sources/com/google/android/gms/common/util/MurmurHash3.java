package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@KeepForSdk
/* loaded from: classes10.dex */
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] bArr, int i14, int i15, int i16) {
        int i17;
        int i18 = i14;
        while (true) {
            i17 = (i15 & (-4)) + i14;
            if (i18 >= i17) {
                break;
            }
            int i19 = ((bArr[i18] & SuggestionResultType.REGION) | ((bArr[i18 + 1] & SuggestionResultType.REGION) << 8) | ((bArr[i18 + 2] & SuggestionResultType.REGION) << 16) | (bArr[i18 + 3] << 24)) * (-862048943);
            int i24 = i16 ^ (((i19 >>> 17) | (i19 << 15)) * 461845907);
            i16 = (((i24 >>> 19) | (i24 << 13)) * 5) - 430675100;
            i18 += 4;
        }
        int i25 = i15 & 3;
        if (i25 == 1) {
            int i26 = ((bArr[i17] & SuggestionResultType.REGION) | i) * (-862048943);
            i16 ^= ((i26 >>> 17) | (i26 << 15)) * 461845907;
        } else {
            if (i25 != 2) {
                i = i25 == 3 ? (bArr[i17 + 2] & SuggestionResultType.REGION) << 16 : 0;
            }
            i |= (bArr[i17 + 1] & SuggestionResultType.REGION) << 8;
            int i262 = ((bArr[i17] & SuggestionResultType.REGION) | i) * (-862048943);
            i16 ^= ((i262 >>> 17) | (i262 << 15)) * 461845907;
        }
        int i27 = i16 ^ i15;
        int i28 = (i27 ^ (i27 >>> 16)) * (-2048144789);
        int i29 = (i28 ^ (i28 >>> 13)) * (-1028477387);
        return i29 ^ (i29 >>> 16);
    }
}
