package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

/* compiled from: -Utf8.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class _Utf8Kt {
    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String str) {
        int i14;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i15 = 0;
        while (i15 < length) {
            char cCharAt2 = str.charAt(i15);
            if (Intrinsics.m123814i(cCharAt2, 128) >= 0) {
                int length2 = str.length();
                int i16 = i15;
                while (i15 < length2) {
                    char cCharAt3 = str.charAt(i15);
                    if (Intrinsics.m123814i(cCharAt3, 128) < 0) {
                        int i17 = i16 + 1;
                        bArr[i16] = (byte) cCharAt3;
                        i15++;
                        while (true) {
                            i16 = i17;
                            if (i15 >= length2 || Intrinsics.m123814i(str.charAt(i15), 128) >= 0) {
                                break;
                            }
                            i17 = i16 + 1;
                            bArr[i16] = (byte) str.charAt(i15);
                            i15++;
                        }
                    } else {
                        if (Intrinsics.m123814i(cCharAt3, 2048) < 0) {
                            bArr[i16] = (byte) ((cCharAt3 >> 6) | 192);
                            i16 += 2;
                            bArr[i16 + 1] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (55296 > cCharAt3 || cCharAt3 >= 57344) {
                            bArr[i16] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr[i16 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i16 += 3;
                            bArr[i16 + 2] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (Intrinsics.m123814i(cCharAt3, 56319) > 0 || length2 <= (i14 = i15 + 1) || 56320 > (cCharAt = str.charAt(i14)) || cCharAt >= 57344) {
                            bArr[i16] = Utf8.REPLACEMENT_BYTE;
                            i15++;
                            i16++;
                        } else {
                            int iCharAt = ((cCharAt3 << '\n') + str.charAt(i14)) - 56613888;
                            bArr[i16] = (byte) ((iCharAt >> 18) | 240);
                            bArr[i16 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                            bArr[i16 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                            i16 += 4;
                            bArr[i16 + 3] = (byte) ((iCharAt & 63) | 128);
                            i15 += 2;
                        }
                        i15++;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
            bArr[i15] = (byte) cCharAt2;
            i15++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        return bArrCopyOf2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        if ((r16[r5] & org.msgpack.core.MessagePack.Code.NIL) == 128) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fc, code lost:
    
        if ((r16[r5] & org.msgpack.core.MessagePack.Code.NIL) == 128) goto L73;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String commonToUtf8String(@org.jetbrains.annotations.NotNull byte[] r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._Utf8Kt.commonToUtf8String(byte[], int, int):java.lang.String");
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = bArr.length;
        }
        return commonToUtf8String(bArr, i14, i15);
    }
}
