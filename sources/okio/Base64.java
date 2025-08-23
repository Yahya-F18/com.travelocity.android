package okio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: Base64.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\nH\u0000\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005¨\u0006\r"}, m122960d2 = {"BASE64", "", "getBASE64$annotations", "()V", "getBASE64", "()[B", "BASE64_URL_SAFE", "getBASE64_URL_SAFE$annotations", "getBASE64_URL_SAFE", "decodeBase64ToArray", "", "encodeBase64", "map", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* renamed from: okio.-Base64, reason: invalid class name */
/* loaded from: classes11.dex */
public final class Base64 {

    @NotNull
    private static final byte[] BASE64;

    @NotNull
    private static final byte[] BASE64_URL_SAFE;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        BASE64 = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData();
        BASE64_URL_SAFE = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData();
    }

    public static final byte[] decodeBase64ToArray(@NotNull String str) {
        int i14;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i15 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i15];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < length; i19++) {
            char cCharAt2 = str.charAt(i19);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i14 = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i14 = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i14 = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i14 = 62;
            } else if (cCharAt2 == '/' || cCharAt2 == '_') {
                i14 = 63;
            } else {
                if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i17 = (i17 << 6) | i14;
            i16++;
            if (i16 % 4 == 0) {
                bArr[i18] = (byte) (i17 >> 16);
                int i24 = i18 + 2;
                bArr[i18 + 1] = (byte) (i17 >> 8);
                i18 += 3;
                bArr[i24] = (byte) i17;
            }
        }
        int i25 = i16 % 4;
        if (i25 == 1) {
            return null;
        }
        if (i25 == 2) {
            bArr[i18] = (byte) ((i17 << 12) >> 16);
            i18++;
        } else if (i25 == 3) {
            int i26 = i17 << 6;
            int i27 = i18 + 1;
            bArr[i18] = (byte) (i26 >> 16);
            i18 += 2;
            bArr[i27] = (byte) (i26 >> 8);
        }
        if (i18 == i15) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i18);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @NotNull
    public static final String encodeBase64(@NotNull byte[] bArr, @NotNull byte[] map) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            byte b14 = bArr[i14];
            int i16 = i14 + 2;
            byte b15 = bArr[i14 + 1];
            i14 += 3;
            byte b16 = bArr[i16];
            bArr2[i15] = map[(b14 & 255) >> 2];
            bArr2[i15 + 1] = map[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            int i17 = i15 + 3;
            bArr2[i15 + 2] = map[((b15 & 15) << 2) | ((b16 & 255) >> 6)];
            i15 += 4;
            bArr2[i17] = map[b16 & Utf8.REPLACEMENT_BYTE];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b17 = bArr[i14];
            bArr2[i15] = map[(b17 & 255) >> 2];
            bArr2[i15 + 1] = map[(b17 & 3) << 4];
            bArr2[i15 + 2] = 61;
            bArr2[i15 + 3] = 61;
        } else if (length2 == 2) {
            int i18 = i14 + 1;
            byte b18 = bArr[i14];
            byte b19 = bArr[i18];
            bArr2[i15] = map[(b18 & 255) >> 2];
            bArr2[i15 + 1] = map[((b18 & 3) << 4) | ((b19 & 255) >> 4)];
            bArr2[i15 + 2] = map[(b19 & 15) << 2];
            bArr2[i15 + 3] = 61;
        }
        return _JvmPlatformKt.toUtf8String(bArr2);
    }

    public static /* synthetic */ String encodeBase64$default(byte[] bArr, byte[] bArr2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bArr2 = BASE64;
        }
        return encodeBase64(bArr, bArr2);
    }

    @NotNull
    public static final byte[] getBASE64() {
        return BASE64;
    }

    @NotNull
    public static final byte[] getBASE64_URL_SAFE() {
        return BASE64_URL_SAFE;
    }

    public static /* synthetic */ void getBASE64$annotations() {
    }

    public static /* synthetic */ void getBASE64_URL_SAFE$annotations() {
    }
}
