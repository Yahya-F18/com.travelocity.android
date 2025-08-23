package gi0;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BigIntegerUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\f\u0010\u0003¨\u0006\u000e"}, m122960d2 = {"Lgi0/b;", "", "<init>", "()V", "Ljava/math/BigInteger;", ReqResponseLog.KEY_TRACE_ID, "", "b", "(Ljava/math/BigInteger;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/math/BigInteger;", "getLONG_MASK$annotations", "LONG_MASK", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gi0.b */
/* loaded from: classes17.dex */
public final class C30145b {

    /* renamed from: a */
    @NotNull
    public static final C30145b f112613a = new C30145b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final BigInteger LONG_MASK = new BigInteger("ffffffffffffffff", 16);

    @NotNull
    /* renamed from: a */
    public final String m89942a(@NotNull BigInteger traceId) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        try {
            String string = traceId.and(LONG_MASK).toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n            traceId.an…ASK).toString()\n        }");
            return string;
        } catch (ArithmeticException | NumberFormatException unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: b */
    public final String m89943b(@NotNull BigInteger traceId) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        try {
            String string = traceId.and(LONG_MASK).toString(16);
            Intrinsics.checkNotNullExpressionValue(string, "traceId.and(LONG_MASK).toString(HEX_RADIX)");
            return StringsKt.m130359x0(string, 16, '0');
        } catch (ArithmeticException | NumberFormatException | IllegalArgumentException unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: c */
    public final String m89944c(@NotNull BigInteger traceId) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        try {
            String string = traceId.shiftRight(64).toString(16);
            Intrinsics.checkNotNullExpressionValue(string, "traceId.shiftRight(LONG_…SIZE).toString(HEX_RADIX)");
            return StringsKt.m130359x0(string, 16, '0');
        } catch (ArithmeticException | NumberFormatException | IllegalArgumentException unused) {
            return "";
        }
    }
}
