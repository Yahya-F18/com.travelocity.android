package kotlin;

import androidx.view.AbstractC4086d1;
import fr2.AttachMarketingCoachMarkContent;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchUniversalFiltersQuery;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilterContentFragment;
import p813zj.ShoppingSortAndFilters;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;

/* compiled from: QuickAccessFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR/\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lhr2/k0;", "Landroidx/lifecycle/d1;", "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "<init>", "(Ltz2/o;Ltz2/u;)V", "Liv/c$g;", "filtersResponse", "", "q3", "(Liv/c$g;)Z", "Lzj/f9;", "content", "", "u3", "(Lzj/f9;)V", "Lzj/f9$b;", "Lke/l;", "s3", "(Lzj/f9$b;)Lke/l;", "Lzj/f9$c;", "t3", "(Lzj/f9$c;)Lke/l;", "d", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "Lfr2/a;", "<set-?>", "e", "Ln0/i1;", "p3", "()Lfr2/a;", "r3", "(Lfr2/a;)V", "attachCoachMark", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.k0 */
/* loaded from: classes2.dex */
public final class C32820k0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 attachCoachMark;

    public C32820k0(@NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.telemetryProvider = telemetryProvider;
        this.attachCoachMark = C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: v3 */
    public static final boolean m97299v3(String str, ShoppingSortAndFilterContentFragment.Overlay it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getOverlayId(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p3 */
    public final AttachMarketingCoachMarkContent m97300p3() {
        return (AttachMarketingCoachMarkContent) this.attachCoachMark.getValue();
    }

    /* renamed from: q3 */
    public final boolean m97301q3(PropertySearchUniversalFiltersQuery.UniversalSortAndFilter filtersResponse) {
        ShoppingSortAndFilters shoppingSortAndFilters;
        QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters;
        return ((filtersResponse == null || (shoppingSortAndFilters = filtersResponse.getShoppingSortAndFilters()) == null || (quickAccessFiltersOnShoppingSortAndFilters = shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters()) == null) ? null : quickAccessFiltersOnShoppingSortAndFilters.m276159b()) != null;
    }

    /* renamed from: r3 */
    public final void m97302r3(AttachMarketingCoachMarkContent attachMarketingCoachMarkContent) {
        this.attachCoachMark.setValue(attachMarketingCoachMarkContent);
    }

    /* renamed from: s3 */
    public final ClientSideAnalytics m97303s3(ShoppingSortAndFilterContentFragment.Analytics analytics) {
        return new ClientSideAnalytics(analytics.getOnClientSideAnalytics().getLinkName(), analytics.getOnClientSideAnalytics().getReferrerId(), vr0.f205001h);
    }

    /* renamed from: t3 */
    public final ClientSideAnalytics m97304t3(ShoppingSortAndFilterContentFragment.CloseAnalytics closeAnalytics) {
        return new ClientSideAnalytics(closeAnalytics.getOnClientSideAnalytics().getLinkName(), closeAnalytics.getOnClientSideAnalytics().getReferrerId(), vr0.f205000g);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* renamed from: u3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m97305u3(p813zj.ShoppingSortAndFilterContentFragment r19) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32820k0.m97305u3(zj.f9):void");
    }
}
