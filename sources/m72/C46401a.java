package m72;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: HelpCenterExperiments.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Ltz2/o;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/o;)Z", "b", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m72.a */
/* loaded from: classes19.dex */
public final class C46401a {
    @NoTestCoverageGenerated
    /* renamed from: a */
    public static final boolean m146188a(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322527i2.getId()).isVariant1();
    }

    @NoTestCoverageGenerated
    /* renamed from: b */
    public static final boolean m146189b(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322596y2.getId()).isVariant1();
    }
}
