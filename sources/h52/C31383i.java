package h52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeUisPrimeMessage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardOffer;
import tz2.InterfaceC74590v;

/* compiled from: FlightsDetailsAndFaresPresentationExtensions.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwr/k6;", "", "Lwr/cf$b;", "airline", "", "selectedCodeShareTab", "", "keepCodeShareDetails", "Lh52/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwr/k6;Ljava/util/List;IZ)Lh52/h;", "Lge/d1$a;", "Lkd3/a;", "b", "(Lge/d1$a;)Lkd3/a;", "tabs", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkd3/a;Ljava/util/List;)Lke/l;", "Ltz2/v;", "Lke/u;", "analytics", "", "e", "(Ltz2/v;Lke/u;)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h52.i */
/* loaded from: classes19.dex */
public final class C31383i {
    /* renamed from: a */
    public static final ClientSideAnalytics m93492a(@NotNull EGDSTab eGDSTab, @NotNull List<EgdsBasicTabs.Tab> tabs) {
        Object next;
        EgdsBasicTab egdsBasicTab;
        EgdsBasicTab.ClickAnalytics clickAnalytics;
        Intrinsics.checkNotNullParameter(eGDSTab, "<this>");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Iterator<T> it = tabs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicTab egdsBasicTab2 = ((EgdsBasicTabs.Tab) next).getEgdsBasicTab();
            if (Intrinsics.m123810e(egdsBasicTab2 != null ? egdsBasicTab2.getLabel() : null, eGDSTab.getText())) {
                break;
            }
        }
        EgdsBasicTabs.Tab tab = (EgdsBasicTabs.Tab) next;
        if (tab == null || (egdsBasicTab = tab.getEgdsBasicTab()) == null || (clickAnalytics = egdsBasicTab.getClickAnalytics()) == null) {
            return null;
        }
        return clickAnalytics.getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: b */
    public static final EGDSTab m93493b(@NotNull EgdsBasicTabs.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        EgdsBasicTab egdsBasicTab = tab.getEgdsBasicTab();
        String label = egdsBasicTab != null ? egdsBasicTab.getLabel() : null;
        if (label == null) {
            label = "";
        }
        return new EGDSTab(label, false, 2, null);
    }

    @NotNull
    /* renamed from: c */
    public static final FlightsDetailsAndFaresData m93494c(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, List<FlightsStandardOffer.Airline> list, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        return new FlightsDetailsAndFaresData(flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares(), flightsDetailsAndFaresPresentation.getFlightsFaresWrapper(), flightsDetailsAndFaresPresentation.getFooter(), flightsDetailsAndFaresPresentation.getTrigger(), flightsDetailsAndFaresPresentation.getPreloadedInfo(), z14 ? flightsDetailsAndFaresPresentation.getAirlineTabs() : null, z14 ? flightsDetailsAndFaresPresentation.getSideSheetInformationText() : null, list, i14);
    }

    /* renamed from: d */
    public static /* synthetic */ FlightsDetailsAndFaresData m93495d(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, List list, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = null;
        }
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        return m93494c(flightsDetailsAndFaresPresentation, list, i14, z14);
    }

    /* renamed from: e */
    public static final void m93496e(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClientSideIncludeUisPrimeMessage analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String referrerId = analytics.getClientSideAnalytics().getReferrerId();
        String linkName = analytics.getClientSideAnalytics().getLinkName();
        List<ClientSideIncludeUisPrimeMessage.UisPrimeMessage> listM120919b = analytics.m120919b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM120919b, 10)), 16));
        for (ClientSideIncludeUisPrimeMessage.UisPrimeMessage uisPrimeMessage : listM120919b) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        vr0 eventType = analytics.getClientSideAnalytics().getEventType();
        interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, linkedHashMap);
    }
}
