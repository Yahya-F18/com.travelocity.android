package yh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC51616xz;
import md0.n00;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertyAvailabilityQuery;
import sy.AvailabilityDate;

/* compiled from: AvailabilityParser.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000e\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\t0\t*\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0001¢\u0006\u0004\b!\u0010\"JA\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020.0-2\u0006\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100JC\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 0-2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00072\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020(2\u0006\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lyh2/d;", "", "<init>", "()V", "Lqy/h$c;", "configuration", "", "Lqy/h$f;", "days", "Ljava/time/LocalDate;", "checkInDate", "Lyh2/h;", "h", "(Lqy/h$c;Ljava/util/List;Ljava/time/LocalDate;)Lyh2/h;", "date", "kotlin.jvm.PlatformType", "d", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "Lsy/t1;", "i", "(Lsy/t1;)Ljava/time/LocalDate;", "", "previousDayAvailable", "dateAvailability", "Lyh2/g;", "b", "(ZZ)Lyh2/g;", "isAfterCheckIn", "minStayMet", "maxStayWindowExceeded", "invalidChangeover", "invalidDayOfWeek", "Lyh2/a;", "g", "(ZZZZZ)Lyh2/a;", "thisDate", "checkInDay", "currentDay", "Lyh2/e;", "stayConstraints", "Lyh2/f;", "timeProgression", "Lyh2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/LocalDate;Ljava/time/LocalDate;ZLqy/h$f;Lyh2/e;Lyh2/f;)Lyh2/b;", "Lkotlin/Pair;", "Lmd0/xz;", "e", "(Lqy/h$f;)Lkotlin/Pair;", "constraints", "time", PhoneLaunchActivity.TAG, "(Ljava/time/LocalDate;Lqy/h$f;Lyh2/e;Lyh2/f;Ljava/time/LocalDate;)Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZZZZZ)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.d */
/* loaded from: classes19.dex */
public final class C85446d {

    /* renamed from: a */
    @NotNull
    public static final C85446d f352702a = new C85446d();

    /* renamed from: a */
    public final AvailabilityDay m268455a(LocalDate thisDate, LocalDate checkInDay, boolean previousDayAvailable, PropertyAvailabilityQuery.Day currentDay, AvailabilityParserStayConstraints stayConstraints, AvailabilityParserTimeProgression timeProgression) {
        boolean zBooleanValue;
        EnumC85443a enumC85443aM122968b;
        EnumC85449g enumC85449gM268456b = m268456b(previousDayAvailable, currentDay.getAvailable());
        int minimumStayInDays = currentDay.getStayConstraints().getMinimumStayInDays();
        EnumC51616xz enumC51616xzM122968b = null;
        if (checkInDay == null) {
            Pair<Boolean, EnumC51616xz> pairM268459e = m268459e(currentDay);
            zBooleanValue = pairM268459e.m122967a().booleanValue();
            enumC85443aM122968b = null;
            enumC51616xzM122968b = pairM268459e.m122968b();
        } else {
            Pair<Boolean, EnumC85443a> pairM268460f = m268460f(checkInDay, currentDay, stayConstraints, timeProgression, thisDate);
            zBooleanValue = pairM268460f.m122967a().booleanValue();
            enumC85443aM122968b = pairM268460f.m122968b();
        }
        String string = thisDate.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AvailabilityDay(thisDate, string, enumC85449gM268456b, minimumStayInDays, zBooleanValue, enumC51616xzM122968b, enumC85443aM122968b);
    }

    @NotNull
    /* renamed from: b */
    public final EnumC85449g m268456b(boolean previousDayAvailable, boolean dateAvailability) {
        return previousDayAvailable ? dateAvailability ? EnumC85449g.f352709d : EnumC85449g.f352712g : dateAvailability ? EnumC85449g.f352711f : EnumC85449g.f352710e;
    }

    /* renamed from: c */
    public final boolean m268457c(boolean isAfterCheckIn, boolean minStayMet, boolean maxStayWindowExceeded, boolean invalidChangeover, boolean invalidDayOfWeek) {
        return (!isAfterCheckIn || !minStayMet || maxStayWindowExceeded || invalidDayOfWeek || invalidChangeover) ? false : true;
    }

    /* renamed from: d */
    public final LocalDate m268458d(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return date.plusDays(1L);
    }

    /* renamed from: e */
    public final Pair<Boolean, EnumC51616xz> m268459e(PropertyAvailabilityQuery.Day currentDay) {
        EnumC51616xz checkinValidity = currentDay.getCheckinValidity();
        return TuplesKt.m122991a(Boolean.valueOf(checkinValidity == EnumC51616xz.f206451p), checkinValidity);
    }

    /* renamed from: f */
    public final Pair<Boolean, EnumC85443a> m268460f(LocalDate checkInDay, PropertyAvailabilityQuery.Day currentDay, AvailabilityParserStayConstraints constraints, AvailabilityParserTimeProgression time, LocalDate thisDate) {
        boolean z14;
        boolean z15;
        PropertyAvailabilityQuery.StayConstraints stayConstraints = currentDay.getStayConstraints();
        n00 checkoutValidity = currentDay.getCheckoutValidity();
        int minimumStayInDays = stayConstraints.getMinimumStayInDays();
        int maximumStayInDays = stayConstraints.getMaximumStayInDays();
        if (checkInDay.compareTo((ChronoLocalDate) thisDate) != 0) {
            if (time.getDaysSinceCheckIn() >= 0) {
                time.m268473f(time.getDaysSinceCheckIn() + 1);
                time.m268472e(time.getDaysSinceCheckIn() > 0);
                time.m268475h(time.getDaysSinceCheckIn() >= constraints.getMinStay());
                time.m268474g(time.getDaysSinceCheckIn() > constraints.getMaxStay());
                z14 = checkoutValidity == n00.f196098h;
                z15 = checkoutValidity == n00.f196099i;
            }
            return TuplesKt.m122991a(Boolean.valueOf(m268457c(time.getIsAfterCheckIn(), time.getMinStayMet(), time.getMaxStayWindowExceeded(), z14, z15)), m268461g(time.getIsAfterCheckIn(), time.getMinStayMet(), time.getMaxStayWindowExceeded(), z14, z15));
        }
        time.m268473f(0);
        constraints.m268467d(minimumStayInDays);
        constraints.m268466c(maximumStayInDays);
        z14 = false;
        z15 = false;
        return TuplesKt.m122991a(Boolean.valueOf(m268457c(time.getIsAfterCheckIn(), time.getMinStayMet(), time.getMaxStayWindowExceeded(), z14, z15)), m268461g(time.getIsAfterCheckIn(), time.getMinStayMet(), time.getMaxStayWindowExceeded(), z14, z15));
    }

    @NotNull
    /* renamed from: g */
    public final EnumC85443a m268461g(boolean isAfterCheckIn, boolean minStayMet, boolean maxStayWindowExceeded, boolean invalidChangeover, boolean invalidDayOfWeek) {
        return !isAfterCheckIn ? EnumC85443a.f352684e : !minStayMet ? EnumC85443a.f352686g : maxStayWindowExceeded ? EnumC85443a.f352685f : invalidChangeover ? EnumC85443a.f352683d : invalidDayOfWeek ? EnumC85443a.f352687h : EnumC85443a.f352688i;
    }

    @NotNull
    /* renamed from: h */
    public final PropertyAvailabilityData m268462h(@NotNull PropertyAvailabilityQuery.Configuration configuration, @NotNull List<PropertyAvailabilityQuery.Day> days, LocalDate checkInDate) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(days, "days");
        AvailabilityDefaults availabilityDefaults = new AvailabilityDefaults(configuration.getAvailableByDefault() ? EnumC85449g.f352709d : EnumC85449g.f352710e, configuration.getDefaultStayConstraints().getMinimumStayInDays(), configuration.getAvailableByDefault(), configuration.getDefaultCheckinValidityAfterEndDate());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LocalDate localDateM268463i = m268463i(configuration.getBeginDate().getAvailabilityDate());
        LocalDate localDateM268463i2 = m268463i(configuration.getEndDate().getAvailabilityDate());
        boolean available = false;
        AvailabilityParserTimeProgression availabilityParserTimeProgression = new AvailabilityParserTimeProgression(0, false, false, false, 15, null);
        AvailabilityParserStayConstraints availabilityParserStayConstraints = new AvailabilityParserStayConstraints(0, 0, 3, null);
        LocalDate localDateM268458d = localDateM268463i;
        int i14 = -1;
        while (localDateM268458d.compareTo((ChronoLocalDate) localDateM268463i2) <= 0) {
            i14++;
            PropertyAvailabilityQuery.Day day = days.get(i14);
            Intrinsics.m123812g(localDateM268458d);
            LocalDate localDate = checkInDate;
            AvailabilityParserTimeProgression availabilityParserTimeProgression2 = availabilityParserTimeProgression;
            C85446d c85446d = this;
            AvailabilityDay availabilityDayM268455a = c85446d.m268455a(localDateM268458d, localDate, available, day, availabilityParserStayConstraints, availabilityParserTimeProgression2);
            linkedHashMap.put(availabilityDayM268455a.getDateText(), availabilityDayM268455a);
            available = day.getAvailable();
            Intrinsics.m123812g(localDateM268458d);
            localDateM268458d = c85446d.m268458d(localDateM268458d);
            this = c85446d;
            checkInDate = localDate;
            availabilityParserTimeProgression = availabilityParserTimeProgression2;
        }
        return new PropertyAvailabilityData(availabilityDefaults, linkedHashMap);
    }

    /* renamed from: i */
    public final LocalDate m268463i(@NotNull AvailabilityDate availabilityDate) {
        Intrinsics.checkNotNullParameter(availabilityDate, "<this>");
        return LocalDate.of(availabilityDate.getYear(), availabilityDate.getMonth(), availabilityDate.getDay());
    }
}
