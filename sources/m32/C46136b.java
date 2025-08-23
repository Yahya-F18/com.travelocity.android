package m32;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p415lq.FlightsAnalytics;
import tz2.InterfaceC74590v;

/* compiled from: FlexSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\"\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lm32/b;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "q3", "Lap/a$e;", "flexibleSearch", "Ltz2/v;", "tracking", "s3", "(Lap/a$e;Ltz2/v;)V", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "r3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltz2/v;)V", "", "d", "Z", "p3", "()Z", "setFirstLaunch", "(Z)V", "isFirstLaunch", "Landroidx/compose/foundation/lazy/LazyListState;", "e", "Landroidx/compose/foundation/lazy/LazyListState;", "getLazyListState", "()Landroidx/compose/foundation/lazy/LazyListState;", "setLazyListState", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "getLazyListState$annotations", "lazyListState", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_initialLazyListStateFlow", "Law3/s0;", "g", "Law3/s0;", "o3", "()Law3/s0;", "setInitialLazyListStateFlow", "(Law3/s0;)V", "initialLazyListStateFlow", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m32.b */
/* loaded from: classes19.dex */
public final class C46136b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isFirstLaunch = true;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public LazyListState lazyListState = new LazyListState(0, 0, 3, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<LazyListState> _initialLazyListStateFlow;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<LazyListState> initialLazyListStateFlow;

    public C46136b() {
        InterfaceC5597e0<LazyListState> interfaceC5597e0M25784a = C5629u0.m25784a(new LazyListState(0, 0, 3, null));
        this._initialLazyListStateFlow = interfaceC5597e0M25784a;
        this.initialLazyListStateFlow = interfaceC5597e0M25784a;
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<LazyListState> m145505o3() {
        return this.initialLazyListStateFlow;
    }

    /* renamed from: p3, reason: from getter */
    public final boolean getIsFirstLaunch() {
        return this.isFirstLaunch;
    }

    /* renamed from: q3 */
    public final void m145507q3() {
        this.isFirstLaunch = false;
    }

    /* renamed from: r3 */
    public final void m145508r3(@NotNull String eventName, String linkName, String eventType, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC74590v.a.m234672f(tracking, eventName, linkName, eventType, null, 8, null);
    }

    /* renamed from: s3 */
    public final void m145509s3(FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch, @NotNull InterfaceC74590v tracking) {
        FlightsFlexibleDiscoverySearchQuery.CoverageAnalytics coverageAnalytics;
        FlightsAnalytics flightsAnalytics;
        List<FlightsFlexibleDiscoverySearchQuery.DisplayAnalytic> listM23772b;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (flexibleSearch != null && (listM23772b = flexibleSearch.m23772b()) != null) {
            List<FlightsFlexibleDiscoverySearchQuery.DisplayAnalytic> list = listM23772b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsFlexibleDiscoverySearchQuery.DisplayAnalytic displayAnalytic : list) {
                m145508r3(displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getLinkName(), vr0.f205001h.getRawValue(), tracking);
                arrayList.add(Unit.f159932a);
            }
        }
        if (flexibleSearch != null && (coverageAnalytics = flexibleSearch.getCoverageAnalytics()) != null && (flightsAnalytics = coverageAnalytics.getFlightsAnalytics()) != null) {
            m145508r3(flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName(), vr0.f205001h.getRawValue(), tracking);
        }
        m145508r3("FLT.SR.FlexibleSearch.Displayed", "Flex Grid was displayed", vr0.f205001h.getRawValue(), tracking);
    }
}
