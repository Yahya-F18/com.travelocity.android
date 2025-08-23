package x12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: PriceExperiments.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, m122960d2 = {"Ltz2/o;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/o;)Z", PhoneLaunchActivity.TAG, "b", "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x12.a */
/* loaded from: classes19.dex */
public final class C81455a {
    /* renamed from: a */
    public static final boolean m257918a(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322405I3.getId()).isVariant2();
    }

    /* renamed from: b */
    public static final boolean m257919b(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322484Y2.getId()).isVariant2();
    }

    /* renamed from: c */
    public static final boolean m257920c(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322471W.getId()).isVariant1();
    }

    /* renamed from: d */
    public static final boolean m257921d(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322592x3.getId()).isVariant1();
    }

    /* renamed from: e */
    public static final boolean m257922e(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322489Z2.getId()).isVariant1();
    }

    /* renamed from: f */
    public static final boolean m257923f(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322419L2.getId()).isControl();
    }
}
