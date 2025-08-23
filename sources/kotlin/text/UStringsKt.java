package kotlin.text;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.WasExperimental;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;

/* compiled from: UStrings.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", "Lkotlin/UByte;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)B", "Lkotlin/UShort;", "j", "(Ljava/lang/String;)S", "Lkotlin/UInt;", "d", "(Ljava/lang/String;)I", "Lkotlin/ULong;", "g", "(Ljava/lang/String;)J", "b", "(Ljava/lang/String;)Lkotlin/UByte;", "", "radix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;I)Lkotlin/UByte;", "k", "(Ljava/lang/String;)Lkotlin/UShort;", "l", "(Ljava/lang/String;I)Lkotlin/UShort;", "e", "(Ljava/lang/String;)Lkotlin/UInt;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;I)Lkotlin/UInt;", "h", "(Ljava/lang/String;)Lkotlin/ULong;", "i", "(Ljava/lang/String;I)Lkotlin/ULong;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class UStringsKt {
    @SinceKotlin
    @WasExperimental
    /* renamed from: a */
    public static final byte m130368a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UByte uByteM130369b = m130369b(str);
        if (uByteM130369b != null) {
            return uByteM130369b.getData();
        }
        StringsKt__StringNumberConversionsKt.m130273o(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: b */
    public static final UByte m130369b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130370c(str, 10);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: c */
    public static final UByte m130370c(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntM130373f = m130373f(str, i14);
        if (uIntM130373f == null) {
            return null;
        }
        int data = uIntM130373f.getData();
        if (Integer.compareUnsigned(data, UInt.m123016b(SuggestionResultType.REGION)) > 0) {
            return null;
        }
        return UByte.m122992a(UByte.m122993b((byte) data));
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: d */
    public static final int m130371d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntM130372e = m130372e(str);
        if (uIntM130372e != null) {
            return uIntM130372e.getData();
        }
        StringsKt__StringNumberConversionsKt.m130273o(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: e */
    public static final UInt m130372e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130373f(str, 10);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: f */
    public static final UInt m130373f(@NotNull String str, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i14);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i16 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.m123814i(cCharAt, 48) < 0) {
            i15 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i15 = 0;
        }
        int iM123016b = UInt.m123016b(i14);
        int iDivideUnsigned = 119304647;
        while (i15 < length) {
            int iM130182a = CharsKt__CharJVMKt.m130182a(str.charAt(i15), i14);
            if (iM130182a < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i16, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iM123016b);
                    if (Integer.compareUnsigned(i16, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iM123016b2 = UInt.m123016b(i16 * iM123016b);
            int iM123016b3 = UInt.m123016b(UInt.m123016b(iM130182a) + iM123016b2);
            if (Integer.compareUnsigned(iM123016b3, iM123016b2) < 0) {
                return null;
            }
            i15++;
            i16 = iM123016b3;
        }
        return UInt.m123015a(i16);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: g */
    public static final long m130374g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongM130375h = m130375h(str);
        if (uLongM130375h != null) {
            return uLongM130375h.getData();
        }
        StringsKt__StringNumberConversionsKt.m130273o(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: h */
    public static final ULong m130375h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130376i(str, 10);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: i */
    public static final ULong m130376i(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i14);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i15 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.m123814i(cCharAt, 48) < 0) {
            i15 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM123039b = ULong.m123039b(i14);
        long j14 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i15 < length) {
            if (CharsKt__CharJVMKt.m130182a(str.charAt(i15), i14) < 0) {
                return null;
            }
            if (Long.compareUnsigned(j14, jDivideUnsigned) > 0) {
                if (jDivideUnsigned == 512409557603043100L) {
                    jDivideUnsigned = Long.divideUnsigned(-1L, jM123039b);
                    if (Long.compareUnsigned(j14, jDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            long jM123039b2 = ULong.m123039b(j14 * jM123039b);
            long jM123039b3 = ULong.m123039b(ULong.m123039b(UInt.m123016b(r13) & 4294967295L) + jM123039b2);
            if (Long.compareUnsigned(jM123039b3, jM123039b2) < 0) {
                return null;
            }
            i15++;
            j14 = jM123039b3;
        }
        return ULong.m123038a(j14);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: j */
    public static final short m130377j(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UShort uShortM130378k = m130378k(str);
        if (uShortM130378k != null) {
            return uShortM130378k.getData();
        }
        StringsKt__StringNumberConversionsKt.m130273o(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: k */
    public static final UShort m130378k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130379l(str, 10);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: l */
    public static final UShort m130379l(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntM130373f = m130373f(str, i14);
        if (uIntM130373f == null) {
            return null;
        }
        int data = uIntM130373f.getData();
        if (Integer.compareUnsigned(data, UInt.m123016b(Settings.DEFAULT_INITIAL_WINDOW_SIZE)) > 0) {
            return null;
        }
        return UShort.m123062a(UShort.m123063b((short) data));
    }
}
