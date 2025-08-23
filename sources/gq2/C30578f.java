package gq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import cp2.LegalTextState;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchPlaybackFragment;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import s72.C68042r;
import tz2.InterfaceC74590v;
import yp2.C85873b;
import yp2.C85876e;
import yp2.C85878g;
import yp2.C85879h;
import z10.EGUisMicroMessageFragment;

/* compiled from: LodgingSearchFormTracker.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001e\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010 \u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b%\u0010$J\u001d\u0010*\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001900*\u00020\bH\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00103¨\u00064"}, m122960d2 = {"Lgq2/f;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Ll10/c0;", "searchButton", "Lz10/l;", "adaptExAnalytics", "", "j", "(Ll10/c0;Lz10/l;)V", "Ll10/j;", "errorSummary", "k", "(Ll10/j;)V", "Lq10/k1;", "travelers", "e", "(Lq10/k1;)V", "Ll10/v0;", "playbackField", "g", "(Ll10/v0;)V", "", "filterDisplayName", "client", CarConstants.KEY_LINE_OF_BUSINESS, "locationValue", "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h", "Lq10/a;", "checkbox", "b", "(Lq10/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "show", "Lcp2/h;", "legalTextState", PhoneLaunchActivity.TAG, "(ZLcp2/h;)V", "Lke/l;", "clientSideAnalytics", "d", "(Lke/l;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz10/l;)Ljava/util/Map;", "Ltz2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.f */
/* loaded from: classes2.dex */
public final class C30578f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C30578f(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: a */
    public final Map<String, String> m91278a(EGUisMicroMessageFragment eGUisMicroMessageFragment) {
        return C41076s.m123584f(TuplesKt.m122991a(eGUisMicroMessageFragment.getSchemaName(), eGUisMicroMessageFragment.getMessageContent()));
    }

    /* renamed from: b */
    public final void m91279b(@NotNull EGDSBasicCheckBoxFragment checkbox) {
        Intrinsics.checkNotNullParameter(checkbox, "checkbox");
        C68042r.m213549l(this.tracking, C85878g.m269619b(checkbox));
    }

    /* renamed from: c */
    public final void m91280c(@NotNull EGDSBasicCheckBoxFragment checkbox) {
        Intrinsics.checkNotNullParameter(checkbox, "checkbox");
        C68042r.m213549l(this.tracking, C85878g.m269627j(checkbox));
    }

    /* renamed from: d */
    public final void m91281d(ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(this.tracking, clientSideAnalytics);
    }

    /* renamed from: e */
    public final void m91282e(EgdsSearchFormTravelersField travelers) {
        C68042r.m213549l(this.tracking, C85879h.m269633E(travelers));
    }

    /* renamed from: f */
    public final void m91283f(boolean show, @NotNull LegalTextState legalTextState) {
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        C68042r.m213549l(this.tracking, show ? legalTextState.getOpenAnalytics() : legalTextState.getCloseAnalytics());
    }

    /* renamed from: g */
    public final void m91284g(EGDSSearchPlaybackFragment playbackField) {
        C68042r.m213549l(this.tracking, C85879h.m269666o(playbackField));
    }

    /* renamed from: h */
    public final void m91285h(String filterDisplayName, String client, String lineOfBusiness, String locationValue) {
        C68042r.m213549l(this.tracking, new ClientSideAnalytics("PopularFilter removed", client + TypeaheadConstants.DOT_VALUE + lineOfBusiness + ".Location.Change.PopularFilter.Removed." + locationValue + FlightsConstants.MINUS_OPERATOR + filterDisplayName, vr0.f205000g));
    }

    /* renamed from: i */
    public final void m91286i(String filterDisplayName, String client, String lineOfBusiness, String locationValue) {
        C68042r.m213549l(this.tracking, new ClientSideAnalytics("PopularFilter selected", client + TypeaheadConstants.DOT_VALUE + lineOfBusiness + ".Location.Change.PopularFilter.Selected." + locationValue + FlightsConstants.MINUS_OPERATOR + filterDisplayName, vr0.f205000g));
    }

    /* renamed from: j */
    public final void m91287j(EGDSSearchFormButtonFragment searchButton, EGUisMicroMessageFragment adaptExAnalytics) {
        Map<String, String> mapM123590j;
        InterfaceC74590v interfaceC74590v = this.tracking;
        ClientSideAnalytics clientSideAnalyticsM269611a = C85876e.m269611a(searchButton);
        String strValueOf = String.valueOf(clientSideAnalyticsM269611a != null ? clientSideAnalyticsM269611a.getReferrerId() : null);
        ClientSideAnalytics clientSideAnalyticsM269611a2 = C85876e.m269611a(searchButton);
        String linkName = clientSideAnalyticsM269611a2 != null ? clientSideAnalyticsM269611a2.getLinkName() : null;
        ClientSideAnalytics clientSideAnalyticsM269611a3 = C85876e.m269611a(searchButton);
        String strValueOf2 = String.valueOf(clientSideAnalyticsM269611a3 != null ? clientSideAnalyticsM269611a3.getEventType() : null);
        if (adaptExAnalytics == null || (mapM123590j = m91278a(adaptExAnalytics)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        interfaceC74590v.trackEvent(strValueOf, linkName, strValueOf2, mapM123590j);
    }

    /* renamed from: k */
    public final void m91288k(EGDSErrorSummaryFragment errorSummary) {
        C68042r.m213549l(this.tracking, errorSummary != null ? C85873b.m269603b(errorSummary) : null);
    }
}
