package okio;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.MessagePack;

/* compiled from: Utf8.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, m122960d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", "size", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i14) {
        if (i14 < 0 || i14 >= 32) {
            return 127 <= i14 && i14 < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b14) {
        return (b14 & MessagePack.Code.NIL) == 128;
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i14, int i15, @NotNull Function1<? super Integer, Unit> yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i16 = i14 + 1;
        if (i15 <= i16) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b14 = bArr[i14];
        byte b15 = bArr[i16];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i17 = (b15 ^ 3968) ^ (b14 << 6);
        if (i17 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i17));
        return 2;
    }

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i14, int i15, @NotNull Function1<? super Integer, Unit> yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i16 = i14 + 2;
        if (i15 <= i16) {
            yield.invoke(numValueOf);
            int i17 = i14 + 1;
            return (i15 <= i17 || (bArr[i17] & MessagePack.Code.NIL) != 128) ? 1 : 2;
        }
        byte b14 = bArr[i14];
        byte b15 = bArr[i14 + 1];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b16 = bArr[i16];
        if ((b16 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i18 = ((b16 ^ (-123008)) ^ (b15 << 6)) ^ (b14 << 12);
        if (i18 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 > i18 || i18 >= 57344) {
            yield.invoke(Integer.valueOf(i18));
            return 3;
        }
        yield.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i14, int i15, @NotNull Function1<? super Integer, Unit> yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i16 = i14 + 3;
        if (i15 <= i16) {
            yield.invoke(numValueOf);
            int i17 = i14 + 1;
            if (i15 <= i17 || (bArr[i17] & MessagePack.Code.NIL) != 128) {
                return 1;
            }
            int i18 = i14 + 2;
            return (i15 <= i18 || (bArr[i18] & MessagePack.Code.NIL) != 128) ? 2 : 3;
        }
        byte b14 = bArr[i14];
        byte b15 = bArr[i14 + 1];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b16 = bArr[i14 + 2];
        if ((b16 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b17 = bArr[i16];
        if ((b17 & MessagePack.Code.NIL) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i19 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b14 << 18);
        if (i19 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i19 && i19 < 57344) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i19 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i19));
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void processUtf16Chars(@org.jetbrains.annotations.NotNull byte[] r12, int r13, int r14, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Character, kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf16Chars(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    public static final void processUtf8Bytes(@NotNull String str, int i14, int i15, @NotNull Function1<? super Byte, Unit> yield) {
        int i16;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i14 < i15) {
            char cCharAt2 = str.charAt(i14);
            if (Intrinsics.m123814i(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i14++;
                while (i14 < i15 && Intrinsics.m123814i(str.charAt(i14), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i14)));
                    i14++;
                }
            } else {
                if (Intrinsics.m123814i(cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (Intrinsics.m123814i(cCharAt2, 56319) > 0 || i15 <= (i16 = i14 + 1) || 56320 > (cCharAt = str.charAt(i16)) || cCharAt >= 57344) {
                    yield.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + str.charAt(i16)) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i14 += 2;
                }
                i14++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void processUtf8CodePoints(@org.jetbrains.annotations.NotNull byte[] r11, int r12, int r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf8CodePoints(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = str.length();
        }
        return size(str, i14, i15);
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, i14, 0, 2, null);
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i14).toString());
        }
        if (i15 >= i14) {
            if (i15 > str.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i15 + " > " + str.length()).toString());
            }
            long j14 = 0;
            while (i14 < i15) {
                char cCharAt = str.charAt(i14);
                if (cCharAt < 128) {
                    j14++;
                } else {
                    if (cCharAt < 2048) {
                        i16 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i16 = 3;
                    } else {
                        int i17 = i14 + 1;
                        char cCharAt2 = i17 < i15 ? str.charAt(i17) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j14++;
                            i14 = i17;
                        } else {
                            j14 += 4;
                            i14 += 2;
                        }
                    }
                    j14 += i16;
                }
                i14++;
            }
            return j14;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i15 + " < " + i14).toString());
    }
}
