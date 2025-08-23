package mh3;

import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ih3.CarsDeepLinkParam;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.CarSearchCriteriaInput;
import md0.DateTimeInput;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import okhttp3.HttpUrl;
import oo2.CarSearchParams;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

/* compiled from: CarsDeepLinkParamUtils.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010!\u001a\u0004\u0018\u00010 *\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lokhttp3/HttpUrl;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokhttp3/HttpUrl;)Z", "Loo2/a;", "", "dateFormat", "Lih3/a;", "g", "(Loo2/a;Ljava/lang/String;)Lih3/a;", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "pointOfSale", "Lmd0/fy;", "h", "(Lih3/a;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;)Lmd0/fy;", "Lmh3/d;", "type", "Lmd0/oc0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lih3/a;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;Lmh3/d;)Lmd0/oc0;", "pattern", C20314k.a.f69542n, "dateTime", "Lorg/joda/time/DateTime;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/joda/time/DateTime;", "Ljava/util/Locale;", "b", "(Ljava/lang/String;)Ljava/util/Locale;", "Lmd0/vx;", "d", "(Lih3/a;Lmh3/d;)Lmd0/vx;", "Lmd0/m50;", "e", "(Lih3/a;Lmh3/d;)Lmd0/m50;", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mh3.a */
/* loaded from: classes7.dex */
public final class C52263a {
    /* renamed from: a */
    public static final DateTimeInput m164366a(CarsDeepLinkParam carsDeepLinkParam, IPointOfSale iPointOfSale, EnumC52266d enumC52266d) {
        EnumC52266d enumC52266d2 = EnumC52266d.f209234d;
        String pickUpDatePrimary = enumC52266d == enumC52266d2 ? carsDeepLinkParam.getPickUpDatePrimary() : carsDeepLinkParam.getDropOffDatePrimary();
        String pickUpDateSecondary = enumC52266d == enumC52266d2 ? carsDeepLinkParam.getPickUpDateSecondary() : carsDeepLinkParam.getDropOffDateSecondary();
        String pickUpTime = enumC52266d == enumC52266d2 ? carsDeepLinkParam.getPickUpTime() : carsDeepLinkParam.getDropOffTime();
        if ((pickUpDatePrimary == null && pickUpDateSecondary == null) || pickUpTime == null) {
            return null;
        }
        String dateFormat = iPointOfSale.getDateFormat();
        Intrinsics.checkNotNullExpressionValue(dateFormat, "getDateFormat(...)");
        String localeIdentifier = iPointOfSale.getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        DateTime dateTimeM164371f = m164371f(dateFormat, localeIdentifier, pickUpDatePrimary);
        if (dateTimeM164371f == null) {
            String dateFormat2 = iPointOfSale.getDateFormat();
            Intrinsics.checkNotNullExpressionValue(dateFormat2, "getDateFormat(...)");
            String localeIdentifier2 = iPointOfSale.getLocaleIdentifier();
            Intrinsics.checkNotNullExpressionValue(localeIdentifier2, "getLocaleIdentifier(...)");
            dateTimeM164371f = m164371f(dateFormat2, localeIdentifier2, pickUpDateSecondary);
        }
        String localeIdentifier3 = iPointOfSale.getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier3, "getLocaleIdentifier(...)");
        DateTime dateTimeM164371f2 = m164371f(CarResultsDeepLinkParserKt.CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR, localeIdentifier3, pickUpTime);
        if (dateTimeM164371f == null || dateTimeM164371f2 == null) {
            return null;
        }
        return new DateTimeInput(dateTimeM164371f.getDayOfMonth(), dateTimeM164371f2.getHourOfDay(), dateTimeM164371f2.getMinuteOfHour(), dateTimeM164371f.getMonthOfYear(), dateTimeM164371f2.getSecondOfMinute(), dateTimeM164371f.getYear());
    }

    /* renamed from: b */
    public static final Locale m164367b(String str) {
        List listSplit$default = StringsKt.split$default(str, new String[]{"_"}, false, 0, 6, null);
        return new Locale((String) listSplit$default.get(0), (String) listSplit$default.get(1));
    }

    /* renamed from: c */
    public static final boolean m164368c(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        List<String> listM164377a = C52265c.m164377a();
        if ((listM164377a instanceof Collection) && listM164377a.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM164377a.iterator();
        while (it.hasNext()) {
            if (StringsKt.m130297S(httpUrl.encodedPath(), (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static final CarRentalLocationInput m164369d(CarsDeepLinkParam carsDeepLinkParam, EnumC52266d enumC52266d) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC52266d enumC52266d2 = EnumC52266d.f209234d;
        return new CarRentalLocationInput(null, companion.m146519c(m164370e(carsDeepLinkParam, enumC52266d)), null, null, companion.m146519c(enumC52266d == enumC52266d2 ? carsDeepLinkParam.getPickUpRegionId() : carsDeepLinkParam.getDropOffRegionId()), companion.m146519c(enumC52266d == enumC52266d2 ? carsDeepLinkParam.getPickUpLocation() : carsDeepLinkParam.getDropOffLocation()), 13, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.CoordinatesInput m164370e(ih3.CarsDeepLinkParam r4, mh3.EnumC52266d r5) {
        /*
            mh3.d r0 = mh3.EnumC52266d.f209234d
            r1 = 0
            if (r5 != r0) goto L12
            java.lang.String r2 = r4.getPickUpLatitude()
            if (r2 == 0) goto L10
            java.lang.Double r2 = kotlin.text.C41404j.m130396m(r2)
            goto L1c
        L10:
            r2 = r1
            goto L1c
        L12:
            java.lang.String r2 = r4.getDropOffLatitude()
            if (r2 == 0) goto L10
            java.lang.Double r2 = kotlin.text.C41404j.m130396m(r2)
        L1c:
            if (r5 != r0) goto L2b
            java.lang.String r4 = r4.getPickUpLongitude()
            if (r4 == 0) goto L29
            java.lang.Double r4 = kotlin.text.C41404j.m130396m(r4)
            goto L35
        L29:
            r4 = r1
            goto L35
        L2b:
            java.lang.String r4 = r4.getDropOffLongitude()
            if (r4 == 0) goto L29
            java.lang.Double r4 = kotlin.text.C41404j.m130396m(r4)
        L35:
            if (r2 == 0) goto L47
            if (r4 == 0) goto L47
            md0.m50 r5 = new md0.m50
            double r0 = r2.doubleValue()
            double r2 = r4.doubleValue()
            r5.<init>(r0, r2)
            return r5
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mh3.C52263a.m164370e(ih3.a, mh3.d):md0.m50");
    }

    /* renamed from: f */
    public static final DateTime m164371f(String str, String str2, String str3) {
        try {
            return DateTimeFormat.forPattern(str).withLocale(m164367b(str2)).parseDateTime(str3);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* renamed from: g */
    public static final CarsDeepLinkParam m164372g(@NotNull CarSearchParams carSearchParams, @NotNull String dateFormat) {
        RegionNames regionNames;
        RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(carSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        SuggestionV4 pickUpLocation = carSearchParams.getPickUpLocation();
        String gaiaId = pickUpLocation != null ? pickUpLocation.getGaiaId() : null;
        SuggestionV4 dropOffLocation = carSearchParams.getDropOffLocation();
        String gaiaId2 = dropOffLocation != null ? dropOffLocation.getGaiaId() : null;
        SuggestionV4 pickUpLocation2 = carSearchParams.getPickUpLocation();
        String anyDetailedRegionName = (pickUpLocation2 == null || (regionNames2 = pickUpLocation2.getRegionNames()) == null) ? null : regionNames2.getAnyDetailedRegionName();
        SuggestionV4 dropOffLocation2 = carSearchParams.getDropOffLocation();
        String anyDetailedRegionName2 = (dropOffLocation2 == null || (regionNames = dropOffLocation2.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
        LocalDate pickUpDate = carSearchParams.getPickUpDate();
        String str = pickUpDate != null ? pickUpDate.format(DateTimeFormatter.ofPattern(dateFormat)) : null;
        LocalDate pickUpDate2 = carSearchParams.getPickUpDate();
        String str2 = pickUpDate2 != null ? pickUpDate2.format(DateTimeFormatter.ofPattern(dateFormat)) : null;
        LocalDate dropOffDate = carSearchParams.getDropOffDate();
        String str3 = dropOffDate != null ? dropOffDate.format(DateTimeFormatter.ofPattern(dateFormat)) : null;
        LocalDate dropOffDate2 = carSearchParams.getDropOffDate();
        String str4 = dropOffDate2 != null ? dropOffDate2.format(DateTimeFormatter.ofPattern(dateFormat)) : null;
        LocalTime pickUpTime = carSearchParams.getPickUpTime();
        String str5 = pickUpTime != null ? pickUpTime.format(DateTimeFormatter.ofPattern(CarResultsDeepLinkParserKt.CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR)) : null;
        LocalTime dropOffTime = carSearchParams.getDropOffTime();
        return new CarsDeepLinkParam(anyDetailedRegionName, gaiaId, null, null, anyDetailedRegionName2, gaiaId2, null, null, str, str3, str2, str4, str5, dropOffTime != null ? dropOffTime.format(DateTimeFormatter.ofPattern(CarResultsDeepLinkParserKt.CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR)) : null, String.valueOf(carSearchParams.getDriverAge()), OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, null);
    }

    /* renamed from: h */
    public static final CarSearchCriteriaInput m164373h(@NotNull CarsDeepLinkParam carsDeepLinkParam, @NotNull IPointOfSale pointOfSale) {
        Intrinsics.checkNotNullParameter(carsDeepLinkParam, "<this>");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        EnumC52266d enumC52266d = EnumC52266d.f209234d;
        CarRentalLocationInput carRentalLocationInputM164369d = m164369d(carsDeepLinkParam, enumC52266d);
        EnumC52266d enumC52266d2 = EnumC52266d.f209235e;
        CarRentalLocationInput carRentalLocationInputM164369d2 = m164369d(carsDeepLinkParam, enumC52266d2);
        DateTimeInput dateTimeInputM164366a = m164366a(carsDeepLinkParam, pointOfSale, enumC52266d);
        DateTimeInput dateTimeInputM164366a2 = m164366a(carsDeepLinkParam, pointOfSale, enumC52266d2);
        if (carRentalLocationInputM164369d == null || dateTimeInputM164366a == null || dateTimeInputM164366a2 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PrimaryCarCriteriaInput primaryCarCriteriaInput = new PrimaryCarCriteriaInput(dateTimeInputM164366a2, companion.m146519c(carRentalLocationInputM164369d2), dateTimeInputM164366a, carRentalLocationInputM164369d);
        String driverAge = carsDeepLinkParam.getDriverAge();
        return new CarSearchCriteriaInput(primaryCarCriteriaInput, companion.m146519c(driverAge != null ? new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146519c(C41062e.m123518e(new SelectedValueInput("age", driverAge.toString()))), 15, null) : null));
    }
}
