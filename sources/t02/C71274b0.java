package t02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: isDiscoveryPriceSummaryV2Enabled.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ltz2/o;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/o;)Z", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t02.b0 */
/* loaded from: classes19.dex */
public final class C71274b0 {
    /* renamed from: a */
    public static final boolean m222936a(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322597y3.getId()).isVariant1() && abstractC74583o.resolveExperiment(EnumC78671a.f322602z3.getId()).isVariant1();
    }
}
