package zh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;

/* compiled from: TelemetryEventId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lpg0/a;", "Lzh0/e;", "b", "(Lpg0/a;)Lzh0/e;", "Lzh0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpg0/a;)Lzh0/c;", "identity", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zh0.d */
/* loaded from: classes17.dex */
public final class C87340d {
    @NotNull
    /* renamed from: a */
    public static final TelemetryEventId m274340a(@NotNull AbstractC60023a abstractC60023a) {
        Intrinsics.checkNotNullParameter(abstractC60023a, "<this>");
        if (!(abstractC60023a instanceof AbstractC60023a.d.b)) {
            return abstractC60023a instanceof AbstractC60023a.d.a ? new TelemetryEventId(m274341b(abstractC60023a), ((AbstractC60023a.d.a) abstractC60023a).getMessage(), null) : new TelemetryEventId(m274341b(abstractC60023a), "", null);
        }
        EnumC87341e enumC87341eM274341b = m274341b(abstractC60023a);
        AbstractC60023a.d.b bVar = (AbstractC60023a.d.b) abstractC60023a;
        return new TelemetryEventId(enumC87341eM274341b, bVar.getMessage(), bVar.m187481d());
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC87341e m274341b(@NotNull AbstractC60023a abstractC60023a) {
        Intrinsics.checkNotNullParameter(abstractC60023a, "<this>");
        if (abstractC60023a instanceof AbstractC60023a.d.a) {
            return EnumC87341e.DEBUG;
        }
        if (abstractC60023a instanceof AbstractC60023a.d.b) {
            return EnumC87341e.ERROR;
        }
        if (abstractC60023a instanceof AbstractC60023a.Configuration) {
            return EnumC87341e.CONFIGURATION;
        }
        if (abstractC60023a instanceof AbstractC60023a.Metric) {
            return EnumC87341e.METRIC;
        }
        if (abstractC60023a instanceof AbstractC60023a.a) {
            return EnumC87341e.API_USAGE;
        }
        if (abstractC60023a instanceof AbstractC60023a.c) {
            return EnumC87341e.INTERCEPTOR_SETUP;
        }
        throw new NoWhenBranchMatchedException();
    }
}
