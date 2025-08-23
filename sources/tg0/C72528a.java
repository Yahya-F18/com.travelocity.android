package tg0;

import cj0.C8281e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fs3.InterfaceC27988c;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg0.TraceContext;

/* compiled from: TraceContextExt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsg0/c;", "Lfs3/c;", "b", "(Lsg0/c;)Lfs3/c;", "", "value", "Ljava/math/BigInteger;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/math/BigInteger;", "dd-sdk-android-okhttp_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: tg0.a */
/* loaded from: classes17.dex */
public final class C72528a {
    /* renamed from: a */
    public static final BigInteger m228560a(String str) {
        try {
            return new BigInteger(str, 16);
        } catch (ArithmeticException unused) {
            BigInteger bigInteger = BigInteger.ZERO;
            Intrinsics.checkNotNullExpressionValue(bigInteger, "{\n        BigInteger.ZERO\n    }");
            return bigInteger;
        } catch (NumberFormatException unused2) {
            BigInteger bigInteger2 = BigInteger.ZERO;
            Intrinsics.checkNotNullExpressionValue(bigInteger2, "{\n        BigInteger.ZERO\n    }");
            return bigInteger2;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC27988c m228561b(@NotNull TraceContext traceContext) {
        Intrinsics.checkNotNullParameter(traceContext, "<this>");
        return new C8281e(m228560a(traceContext.getTraceId()), m228560a(traceContext.getSpanId()), traceContext.getSamplingPriority(), null, C41077t.m123590j(), C41077t.m123590j());
    }
}
