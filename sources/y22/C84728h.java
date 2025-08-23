package y22;

import as.FlightsSeatAncillaryFooterFragment;
import as.FlightsSeatAncillaryLegendDetailsFooterFragment;
import as.FlightsSeatLegendVariantFragment;
import as.FlightsUIFloatingActionButtonFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.ka1;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSTextFragment;
import p415lq.FlightsActionButtonFragment;
import p714wr.EGDSStylizedTextFragment;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import qr1.C62959d;
import re.IconFragment;

/* compiled from: LegendData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyr/b$n;", "", "legIndex", "Ly22/r;", "d", "(Lyr/b$n;I)Ly22/r;", "Las/j2;", "", "Ly22/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/j2;)Ljava/util/List;", "Lre/kx;", "Lmd0/uh1;", "sizeOverride", "Lqr1/d;", "b", "(Lre/kx;Lmd0/uh1;)Lqr1/d;", "Lyr/b$b;", "Ly22/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyr/b$b;)Ly22/o;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y22.h */
/* loaded from: classes19.dex */
public final class C84728h {
    @NotNull
    /* renamed from: a */
    public static final List<List<SeatLegendVariant>> m266729a(@NotNull FlightsSeatAncillaryLegendDetailsFooterFragment flightsSeatAncillaryLegendDetailsFooterFragment) {
        EGDSTextFragment eGDSTextFragment;
        Intrinsics.checkNotNullParameter(flightsSeatAncillaryLegendDetailsFooterFragment, "<this>");
        List<FlightsSeatAncillaryLegendDetailsFooterFragment.LegendVariant> listM24573b = flightsSeatAncillaryLegendDetailsFooterFragment.m24573b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM24573b, 10));
        Iterator<T> it = listM24573b.iterator();
        while (it.hasNext()) {
            FlightsSeatLegendVariantFragment flightsSeatLegendVariantFragment = ((FlightsSeatAncillaryLegendDetailsFooterFragment.LegendVariant) it.next()).getFlightsSeatLegendVariantFragment();
            String title = flightsSeatLegendVariantFragment.getTitle();
            FlightsSeatLegendVariantFragment.Text text = flightsSeatLegendVariantFragment.getLegendCard().getText();
            EGDSStylizedTextFragment eGDSStylizedTextFragment = (text == null || (eGDSTextFragment = text.getEGDSTextFragment()) == null) ? null : eGDSTextFragment.getEGDSStylizedTextFragment();
            String accessibilityMessage = flightsSeatLegendVariantFragment.getLegendCard().getAccessibilityMessage();
            FlightsSeatLegendVariantFragment.Icon icon = flightsSeatLegendVariantFragment.getLegendCard().getIcon();
            arrayList.add(new SeatLegendVariant(title, eGDSStylizedTextFragment, accessibilityMessage, icon != null ? icon.getIconFragment() : null, flightsSeatLegendVariantFragment.getLegendCard().getTheme(), flightsSeatLegendVariantFragment.getLegendCard().getHasBorder() == ka1.f194223g));
        }
        return CollectionsKt.m123335i0(arrayList, 2);
    }

    @NotNull
    /* renamed from: b */
    public static final C62959d m266730b(@NotNull IconFragment iconFragment, uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(iconFragment, "<this>");
        String id4 = iconFragment.getId();
        String str = C41405k.m130413P(id4, "icon__", false, 2, null) ? id4 : null;
        if (str == null) {
            str = "icon__" + id4;
        }
        String str2 = str;
        String description = iconFragment.getDescription();
        if (uh1Var == null) {
            uh1Var = uh1.EXTRA_SMALL;
        }
        uh1 uh1Var2 = uh1Var;
        wh1 theme = iconFragment.getTheme();
        if (theme == null) {
            theme = wh1.UNKNOWN__;
        }
        return new C62959d(str2, description, uh1Var2, theme, null, null, 48, null);
    }

    @NotNull
    /* renamed from: c */
    public static final LegendFloatingButton m266731c(@NotNull AndroidSeatMapDetailsLoadedQuery.Content content) {
        IconFragment iconFragment;
        Intrinsics.checkNotNullParameter(content, "<this>");
        FlightsUIFloatingActionButtonFragment flightsUIFloatingActionButtonFragment = content.getLegendButton().getFlightsUIFloatingActionButtonFragment();
        String primary = flightsUIFloatingActionButtonFragment.getPrimary();
        String accessibility = flightsUIFloatingActionButtonFragment.getAccessibility();
        FlightsUIFloatingActionButtonFragment.Analytics analytics = flightsUIFloatingActionButtonFragment.getAnalytics();
        C62959d c62959dM266730b = null;
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        FlightsUIFloatingActionButtonFragment.Icon icon = flightsUIFloatingActionButtonFragment.getIcon();
        if (icon != null && (iconFragment = icon.getIconFragment()) != null) {
            c62959dM266730b = m266730b(iconFragment, flightsUIFloatingActionButtonFragment.getIcon().getIconFragment().getSize());
        }
        return new LegendFloatingButton(primary, accessibility, clientSideAnalytics, c62959dM266730b);
    }

    @NotNull
    /* renamed from: d */
    public static final SeatLegendBottomSheetModel m266732d(@NotNull AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, int i14) {
        FlightsSeatAncillaryLegendDetailsFooterFragment.Close close;
        FlightsActionButtonFragment flightsActionButtonFragment;
        Intrinsics.checkNotNullParameter(onFlightsSeatAncillaryDetailsLoaded, "<this>");
        FlightsSeatAncillaryFooterFragment.LegendFooter legendFooter = (FlightsSeatAncillaryFooterFragment.LegendFooter) CollectionsKt.m123365x0(onFlightsSeatAncillaryDetailsLoaded.getFooter().getFlightsSeatAncillaryFooterFragment().m24926b(), i14);
        FlightsActionButtonFragment.ClientAction clientAction = null;
        FlightsSeatAncillaryLegendDetailsFooterFragment flightsSeatAncillaryLegendDetailsFooterFragment = legendFooter != null ? legendFooter.getFlightsSeatAncillaryLegendDetailsFooterFragment() : null;
        String title = flightsSeatAncillaryLegendDetailsFooterFragment != null ? flightsSeatAncillaryLegendDetailsFooterFragment.getTitle() : null;
        if (title == null) {
            title = "";
        }
        List<List<SeatLegendVariant>> listM266729a = flightsSeatAncillaryLegendDetailsFooterFragment != null ? m266729a(flightsSeatAncillaryLegendDetailsFooterFragment) : null;
        if (listM266729a == null) {
            listM266729a = C41063f.m123527n();
        }
        if (flightsSeatAncillaryLegendDetailsFooterFragment != null && (close = flightsSeatAncillaryLegendDetailsFooterFragment.getClose()) != null && (flightsActionButtonFragment = close.getFlightsActionButtonFragment()) != null) {
            clientAction = flightsActionButtonFragment.getClientAction();
        }
        return new SeatLegendBottomSheetModel(title, listM266729a, clientAction);
    }
}
