package kv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc0.TripContext;
import jc0.TripsJourneyCriteria;
import jc0.TripsJourneyCriteriaLocation;
import jc0.TripsUICustomerNotificationOptionalContext;
import jc0.TripsUICustomerNotificationPrimer;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DateRangeInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.af2;
import md0.x64;
import md0.xr3;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.DateRange;
import uz2.AbstractC76863d;

/* compiled from: TripsPrimerCustomerNotificationsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\"\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\b*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0007*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0015\u0010\u0017\u001a\u00020\u0014*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001b\u001a\u00020\u0018*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010$\u001a\u00020!*\u00020 8F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0015\u0010-\u001a\u00020&*\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0015\u00102\u001a\u00020/*\u00020.8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0015\u00107\u001a\u000204*\u0002038F¢\u0006\u0006\u001a\u0004\b5\u00106\"\u0015\u0010;\u001a\u000204*\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u0018\u0010?\u001a\u000204*\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>\"\u0017\u0010A\u001a\u0004\u0018\u00010\u0007*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b@\u0010\u0012\"\u001b\u0010F\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020C0B8F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Ljc0/n;", "Lmd0/ef2;", "q", "(Ljc0/n;)Lmd0/ef2;", "Ljc0/n$a;", "p", "(Ljc0/n$a;)Lmd0/ef2;", "", "Lma/w0;", "k", "(Ljava/lang/String;)Lma/w0;", CarConstants.KEY_PAGE_IDENTITY, "Lmd0/x64;", "Lmd0/xr3;", "n", "(Lmd0/x64;)Lmd0/xr3;", "scheduleChangeInput", "o", "(Ljc0/n$a;)Ljava/lang/String;", "tripId", "Lmd0/af2;", "i", "(Ljc0/n;)Lmd0/af2;", "notificationLocationInput", "Lmd0/xx1;", "g", "(Ljc0/n;)Lmd0/xx1;", "lineOfBusinessInput", "Lmd0/zl2;", "l", "(Ljc0/n;)Lmd0/zl2;", "pageLocation", "Lke/z;", "Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/z;)Lmd0/fc0;", "dateInput", "", "Lmd0/gf2;", PhoneLaunchActivity.TAG, "(Ljc0/n$a;)Ljava/util/List;", "journeyCriterias", "Ljc0/c;", "e", "(Ljc0/c;)Lmd0/gf2;", "journeyCriteriaInput", "Ljc0/c$a;", "Lmd0/lc0;", "b", "(Ljc0/c$a;)Lmd0/lc0;", "dateRangeInput", "Ljc0/c$b;", "Lmd0/hf2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljc0/c$b;)Lmd0/hf2;", "destinationInput", "Ljc0/c$c;", "j", "(Ljc0/c$c;)Lmd0/hf2;", "originInput", "Ljc0/h;", "h", "(Ljc0/h;)Lmd0/hf2;", "locationInput", "d", "itineraryNumber", "Luz2/d$c;", "Lhc0/b$c;", "m", "(Luz2/d$c;)Ljc0/n;", "primer", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kv2.a */
/* loaded from: classes2.dex */
public final class C42206a {
    @NotNull
    /* renamed from: a */
    public static final DateInput m132930a(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    /* renamed from: b */
    public static final DateRangeInput m132931b(@NotNull TripsJourneyCriteria.DateRange dateRange) {
        Intrinsics.checkNotNullParameter(dateRange, "<this>");
        DateRange dateRange2 = dateRange.getDateRange();
        return new DateRangeInput(m132930a(dateRange2.getEnd().getDate()), m132930a(dateRange2.getStart().getDate()));
    }

    @NotNull
    /* renamed from: c */
    public static final NotificationOptionalContextJourneyCriteriaLocationInput m132932c(@NotNull TripsJourneyCriteria.Destination destination) {
        Intrinsics.checkNotNullParameter(destination, "<this>");
        return m132937h(destination.getTripsJourneyCriteriaLocation());
    }

    /* renamed from: d */
    public static final String m132933d(@NotNull TripsUICustomerNotificationPrimer.OptionalContext optionalContext) {
        Intrinsics.checkNotNullParameter(optionalContext, "<this>");
        return optionalContext.getTripsUICustomerNotificationOptionalContext().getItineraryNumber();
    }

    @NotNull
    /* renamed from: e */
    public static final NotificationOptionalContextJourneyCriteriaInput m132934e(@NotNull TripsJourneyCriteria tripsJourneyCriteria) {
        Intrinsics.checkNotNullParameter(tripsJourneyCriteria, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        TripsJourneyCriteria.Origin origin = tripsJourneyCriteria.getOrigin();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(origin != null ? m132939j(origin) : null);
        TripsJourneyCriteria.Destination destination = tripsJourneyCriteria.getDestination();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(destination != null ? m132932c(destination) : null);
        TripsJourneyCriteria.DateRange dateRange = tripsJourneyCriteria.getDateRange();
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(dateRange != null ? m132931b(dateRange) : null);
        x64 tripScheduleChangeStatus = tripsJourneyCriteria.getTripScheduleChangeStatus();
        return new NotificationOptionalContextJourneyCriteriaInput(null, abstractC46506w0M146519c3, abstractC46506w0M146519c2, null, abstractC46506w0M146519c, companion.m146519c(tripScheduleChangeStatus != null ? m132943n(tripScheduleChangeStatus) : null), null, null, null, 457, null);
    }

    @NotNull
    /* renamed from: f */
    public static final List<NotificationOptionalContextJourneyCriteriaInput> m132935f(@NotNull TripsUICustomerNotificationPrimer.OptionalContext optionalContext) {
        Intrinsics.checkNotNullParameter(optionalContext, "<this>");
        List<TripsUICustomerNotificationOptionalContext.JourneyCriterium> listM108949b = optionalContext.getTripsUICustomerNotificationOptionalContext().m108949b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM108949b, 10));
        Iterator<T> it = listM108949b.iterator();
        while (it.hasNext()) {
            arrayList.add(m132934e(((TripsUICustomerNotificationOptionalContext.JourneyCriterium) it.next()).getTripsJourneyCriteria()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final xx1 m132936g(@NotNull TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer) {
        Intrinsics.checkNotNullParameter(tripsUICustomerNotificationPrimer, "<this>");
        return xx1.INSTANCE.m162541b(tripsUICustomerNotificationPrimer.getLineOfBusiness());
    }

    /* renamed from: h */
    public static final NotificationOptionalContextJourneyCriteriaLocationInput m132937h(TripsJourneyCriteriaLocation tripsJourneyCriteriaLocation) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new NotificationOptionalContextJourneyCriteriaLocationInput(companion.m146519c(tripsJourneyCriteriaLocation.getAirportTLA()), companion.m146519c(tripsJourneyCriteriaLocation.getPropertyId()), companion.m146519c(tripsJourneyCriteriaLocation.getRegionId()));
    }

    @NotNull
    /* renamed from: i */
    public static final af2 m132938i(@NotNull TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer) {
        Intrinsics.checkNotNullParameter(tripsUICustomerNotificationPrimer, "<this>");
        return af2.INSTANCE.m147227a(tripsUICustomerNotificationPrimer.getNotificationLocation());
    }

    @NotNull
    /* renamed from: j */
    public static final NotificationOptionalContextJourneyCriteriaLocationInput m132939j(@NotNull TripsJourneyCriteria.Origin origin) {
        Intrinsics.checkNotNullParameter(origin, "<this>");
        return m132937h(origin.getTripsJourneyCriteriaLocation());
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC46506w0<String> m132940k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List listS0 = StringsKt.m130298S0(str, new char[]{','}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m130352t1((String) it.next()).toString());
        }
        return companion.m146519c(CollectionsKt.firstOrNull(arrayList));
    }

    @NotNull
    /* renamed from: l */
    public static final zl2 m132941l(@NotNull TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer) {
        Intrinsics.checkNotNullParameter(tripsUICustomerNotificationPrimer, "<this>");
        return zl2.INSTANCE.m163464b(tripsUICustomerNotificationPrimer.getFunnelLocation());
    }

    @NotNull
    /* renamed from: m */
    public static final TripsUICustomerNotificationPrimer m132942m(@NotNull AbstractC76863d.Success<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> success) {
        Intrinsics.checkNotNullParameter(success, "<this>");
        return success.mo240752a().getTripsPrimer().getCustomerNotification().getTripsUICustomerNotificationPrimer();
    }

    /* renamed from: n */
    public static final xr3 m132943n(x64 x64Var) {
        return xr3.INSTANCE.m162455a(x64Var.getRawValue());
    }

    /* renamed from: o */
    public static final String m132944o(@NotNull TripsUICustomerNotificationPrimer.OptionalContext optionalContext) {
        TripContext tripContext;
        Intrinsics.checkNotNullParameter(optionalContext, "<this>");
        TripsUICustomerNotificationOptionalContext.TripContext tripContext2 = optionalContext.getTripsUICustomerNotificationOptionalContext().getTripContext();
        if (tripContext2 == null || (tripContext = tripContext2.getTripContext()) == null) {
            return null;
        }
        return tripContext.getTripId();
    }

    @NotNull
    /* renamed from: p */
    public static final NotificationOptionalContextInput m132945p(@NotNull TripsUICustomerNotificationPrimer.OptionalContext optionalContext) {
        Intrinsics.checkNotNullParameter(optionalContext, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new NotificationOptionalContextInput(null, null, null, null, companion.m146519c(m132933d(optionalContext)), companion.m146519c(m132935f(optionalContext)), null, companion.m146517a(), null, null, companion.m146519c(m132944o(optionalContext)), null, null, 6991, null);
    }

    @NotNull
    /* renamed from: q */
    public static final NotificationOptionalContextInput m132946q(@NotNull TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer) {
        NotificationOptionalContextInput notificationOptionalContextInputM132945p;
        Intrinsics.checkNotNullParameter(tripsUICustomerNotificationPrimer, "<this>");
        TripsUICustomerNotificationPrimer.OptionalContext optionalContext = tripsUICustomerNotificationPrimer.getOptionalContext();
        return (optionalContext == null || (notificationOptionalContextInputM132945p = m132945p(optionalContext)) == null) ? new NotificationOptionalContextInput(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null) : notificationOptionalContextInputM132945p;
    }
}
