package h42;

import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cl0;
import md0.s11;
import md0.u41;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;
import p415lq.ClientSideAnalyticsFragment;
import p818zp.FlightInfoSiteErrorFragment;

/* compiled from: FlightsInfoSiteMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lzp/a;", "Lh42/c;", "b", "(Lzp/a;)Lh42/c;", "Las/x0;", "Lh42/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/x0;)Lh42/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h42.d */
/* loaded from: classes19.dex */
public final class C31354d {
    @NotNull
    /* renamed from: a */
    public static final ErrorButtonData m93418a(@NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
        ClientSideAnalyticsFragment clientSideAnalyticsFragment;
        Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "<this>");
        String primary = flightsExperienceActionButtonFragment.getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        cl0 style = flightsExperienceActionButtonFragment.getStyle();
        FlightsExperienceActionButtonFragment.Icon icon = flightsExperienceActionButtonFragment.getIcon();
        FlightsIconFragment flightsIconFragment = icon != null ? icon.getFlightsIconFragment() : null;
        FlightsExperienceActionButtonFragment.ClientAction clientAction = flightsExperienceActionButtonFragment.getClientAction();
        String accessibility = flightsExperienceActionButtonFragment.getAccessibility();
        u41 iconPosition = flightsExperienceActionButtonFragment.getIconPosition();
        FlightsExperienceActionButtonFragment.Analytics analytics = flightsExperienceActionButtonFragment.getAnalytics();
        ClientSideAnalytics clientSideAnalyticsM177847g = (analytics == null || (clientSideAnalyticsFragment = analytics.getClientSideAnalyticsFragment()) == null) ? null : C57030a.m177847g(clientSideAnalyticsFragment, null, 1, null);
        s11 width = flightsExperienceActionButtonFragment.getWidth();
        FlightClickActionFragment flightClickActionFragment = flightsExperienceActionButtonFragment.getClientAction().getFlightClickActionFragment();
        return new ErrorButtonData(str, style, clientAction, iconPosition, accessibility, clientSideAnalyticsM177847g, width, flightsIconFragment, flightClickActionFragment != null ? flightClickActionFragment.m67107c() : null);
    }

    @NotNull
    /* renamed from: b */
    public static final FlightsInfoSiteErrorModel m93419b(@NotNull FlightInfoSiteErrorFragment flightInfoSiteErrorFragment) {
        FlightInfoSiteErrorFragment.SecondaryAction secondaryAction;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;
        FlightInfoSiteErrorFragment.PrimaryAction primaryAction;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment2;
        Intrinsics.checkNotNullParameter(flightInfoSiteErrorFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        FlightInfoSiteErrorFragment.OnFlightsCriticalErrorMessaging onFlightsCriticalErrorMessaging = flightInfoSiteErrorFragment.getOnFlightsCriticalErrorMessaging();
        if (onFlightsCriticalErrorMessaging != null && (primaryAction = onFlightsCriticalErrorMessaging.getPrimaryAction()) != null && (flightsExperienceActionButtonFragment2 = primaryAction.getFlightsExperienceActionButtonFragment()) != null) {
            arrayList.add(m93418a(flightsExperienceActionButtonFragment2));
        }
        FlightInfoSiteErrorFragment.OnFlightsCriticalErrorMessaging onFlightsCriticalErrorMessaging2 = flightInfoSiteErrorFragment.getOnFlightsCriticalErrorMessaging();
        if (onFlightsCriticalErrorMessaging2 != null && (secondaryAction = onFlightsCriticalErrorMessaging2.getSecondaryAction()) != null && (flightsExperienceActionButtonFragment = secondaryAction.getFlightsExperienceActionButtonFragment()) != null) {
            arrayList.add(m93418a(flightsExperienceActionButtonFragment));
        }
        String title = flightInfoSiteErrorFragment.getTitle();
        String message = flightInfoSiteErrorFragment.getMessage();
        FlightsIconFragment flightsIconFragment = new FlightsIconFragment(flightInfoSiteErrorFragment.getIcon().getIconFragment().getDescription(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getId(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getSize(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getTheme(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getTitle(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getToken(), flightInfoSiteErrorFragment.getIcon().getIconFragment().getWithBackground());
        List<FlightInfoSiteErrorFragment.DisplayAnalytic> listM277271a = flightInfoSiteErrorFragment.m277271a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM277271a, 10));
        Iterator<T> it = listM277271a.iterator();
        while (it.hasNext()) {
            arrayList2.add(C57030a.m177847g(((FlightInfoSiteErrorFragment.DisplayAnalytic) it.next()).getClientSideAnalyticsFragment(), null, 1, null));
        }
        List<FlightInfoSiteErrorFragment.EgcsDisplayAnalytic> listM277272b = flightInfoSiteErrorFragment.m277272b();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM277272b, 10));
        Iterator<T> it4 = listM277272b.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((FlightInfoSiteErrorFragment.EgcsDisplayAnalytic) it4.next()).getFlightsClickStreamAnalyticsFragment());
        }
        return new FlightsInfoSiteErrorModel(message, title, flightsIconFragment, arrayList2, arrayList3, arrayList);
    }
}
