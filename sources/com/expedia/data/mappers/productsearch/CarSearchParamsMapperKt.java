package com.expedia.data.mappers.productsearch;

import com.expedia.bookings.utils.Constants;
import com.expedia.data.BooleanValue;
import com.expedia.data.SelectedValue;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalSearchParamsKt;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.CarSearchCriteriaInput;
import md0.DateTimeInput;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import oo2.CarSearchParams;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;

/* compiled from: CarSearchParamsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u001a*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010%\u001a\u00020$2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0006\u0010!\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b%\u0010&\u001a7\u0010(\u001a\u00020$2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020'0\u001dj\b\u0012\u0004\u0012\u00020'`\u001f2\u0006\u0010!\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b(\u0010)\u001a#\u0010*\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010\f\u001a!\u0010+\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b+\u0010\u0012\"\u0014\u0010,\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-\"\u0014\u0010.\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010-\"\u0014\u0010/\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010-\"\u0014\u00100\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010-\"\u0014\u00101\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010-\"\u0014\u00102\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010-\"\u0014\u00103\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010-\"\u0014\u00104\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010-\"\u0014\u00105\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010-\"\u0017\u00106\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0017\u0010;\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Lcom/expedia/data/cars/CarUniversalSearchParams;", "Lmd0/ge3;", "shoppingSearchCriteria", "Lmd0/fy;", "toCarSearchCriteriaInput", "(Lcom/expedia/data/cars/CarUniversalSearchParams;Lmd0/ge3;)Lmd0/fy;", "Lorg/joda/time/LocalDate;", "date", "Lorg/joda/time/LocalTime;", "time", "Lmd0/oc0;", "convertToDateTimeInput", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalTime;)Lmd0/oc0;", "", "searchTerm", "regionId", "Lmd0/vx;", "convertToCarRentalLocationInput", "(Ljava/lang/String;Ljava/lang/String;)Lmd0/vx;", "Loo2/a;", "Lcom/expedia/data/UniversalSearchParams;", "toUniversalSearchParams", "(Loo2/a;)Lcom/expedia/data/UniversalSearchParams;", "Lmd0/wv2;", "toPrimaryCarCriteriaInput", "(Lcom/expedia/data/cars/CarUniversalSearchParams;)Lmd0/wv2;", "Lcom/expedia/data/UniversalFilterParams;", "getAdditionalCarFilterParams", "(Lcom/expedia/data/cars/CarUniversalSearchParams;)Lcom/expedia/data/UniversalFilterParams;", "Ljava/util/ArrayList;", "Lcom/expedia/data/BooleanValue;", "Lkotlin/collections/ArrayList;", "list", "id", "", "value", "", "addBooleanValue", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/expedia/data/SelectedValue;", "addSelectedValue", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "getDateTimeInput", "getCarRentalLocationInput", "SALES_UNLOCKED", "Ljava/lang/String;", "USE_REWARDS_ID", "SHOP_WITH_POINTS", "SHOP_WITHOUT_POINTS", "SEL_PAGE_INDEX_ID", "SEL_PAGE_INDEX_VALUE", Constants.RESTRICTION_TYPE_AGE, "AGE_IN_RANGE", "CAR_OFFER_TOKEN", "defaultCarSearchParams", "Lcom/expedia/data/cars/CarUniversalSearchParams;", "getDefaultCarSearchParams", "()Lcom/expedia/data/cars/CarUniversalSearchParams;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "defaultLodgingSearchParams", "Lcom/expedia/data/lodging/LodgingSearchParams;", "getDefaultLodgingSearchParams", "()Lcom/expedia/data/lodging/LodgingSearchParams;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchParamsMapperKt {

    @NotNull
    private static final String AGE = "age";

    @NotNull
    private static final String AGE_IN_RANGE = "ageInRange";

    @NotNull
    private static final String CAR_OFFER_TOKEN = "carOfferToken";

    @NotNull
    private static final String SALES_UNLOCKED = "SALES_UNLOCKED";

    @NotNull
    private static final String SEL_PAGE_INDEX_ID = "selPageIndex";

    @NotNull
    private static final String SEL_PAGE_INDEX_VALUE = "0";

    @NotNull
    private static final String SHOP_WITHOUT_POINTS = "SHOP_WITHOUT_POINTS";

    @NotNull
    private static final String SHOP_WITH_POINTS = "SHOP_WITH_POINTS";

    @NotNull
    private static final String USE_REWARDS_ID = "useRewards";

    @NotNull
    private static final CarUniversalSearchParams defaultCarSearchParams;

    @NotNull
    private static final LodgingSearchParams defaultLodgingSearchParams;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        LocalDate localDate = null;
        defaultCarSearchParams = new CarUniversalSearchParams(null, null, null, null, localDate, null, null, null, null, null, null, 0, null, false, null, 32767, null);
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        defaultLodgingSearchParams = new LodgingSearchParams(objArr2, objArr3, objArr4, localDate, 0, objArr5, false, objArr6, objArr7, objArr8, null, objArr9, null, objArr10, null, objArr, null, null, null, null, null, null, null, 8388607, null);
    }

    public static final void addBooleanValue(@NotNull ArrayList<BooleanValue> list, @NotNull String id4, Boolean bool) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(id4, "id");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((BooleanValue) next).getId(), id4)) {
                    break;
                }
            }
        }
        BooleanValue booleanValue = (BooleanValue) next;
        if (booleanValue != null) {
            list.remove(booleanValue);
        }
        if (bool != null) {
            list.add(new BooleanValue(id4, bool.booleanValue()));
        }
    }

    public static final void addSelectedValue(@NotNull ArrayList<SelectedValue> list, @NotNull String id4, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(id4, "id");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((SelectedValue) next).getId(), id4)) {
                    break;
                }
            }
        }
        SelectedValue selectedValue = (SelectedValue) next;
        if (selectedValue != null) {
            list.remove(selectedValue);
        }
        if (str != null) {
            list.add(new SelectedValue(id4, str));
        }
    }

    @NotNull
    public static final CarRentalLocationInput convertToCarRentalLocationInput(String str, String str2) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new CarRentalLocationInput(null, null, null, null, companion.m146519c(str2), companion.m146519c(str), 15, null);
    }

    @NotNull
    public static final DateTimeInput convertToDateTimeInput(@NotNull LocalDate date, @NotNull LocalTime time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        int monthOfYear = date.getMonthOfYear();
        return new DateTimeInput(date.getDayOfMonth(), time.getHourOfDay(), time.getMinuteOfHour(), monthOfYear, time.getSecondOfMinute(), date.getYear());
    }

    @NotNull
    public static final UniversalFilterParams getAdditionalCarFilterParams(@NotNull CarUniversalSearchParams carUniversalSearchParams) {
        Intrinsics.checkNotNullParameter(carUniversalSearchParams, "<this>");
        UniversalFilterParams filterParams = carUniversalSearchParams.getFilterParams();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(carUniversalSearchParams.getFilterParams().getBooleans());
        addBooleanValue(arrayList, "SALES_UNLOCKED", Boolean.FALSE);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(carUniversalSearchParams.getFilterParams().getSelections());
        if (carUniversalSearchParams.getShopWithPoints()) {
            addSelectedValue(arrayList2, "useRewards", "SHOP_WITH_POINTS");
        } else {
            addSelectedValue(arrayList2, "useRewards", "SHOP_WITHOUT_POINTS");
        }
        addSelectedValue(arrayList2, "selPageIndex", SEL_PAGE_INDEX_VALUE);
        Integer driverAge = carUniversalSearchParams.getDriverAge();
        addSelectedValue(arrayList2, "age", driverAge != null ? driverAge.toString() : null);
        Boolean ageInRange = carUniversalSearchParams.getAgeInRange();
        addSelectedValue(arrayList2, AGE_IN_RANGE, ageInRange != null ? ageInRange.toString() : null);
        addSelectedValue(arrayList2, "carOfferToken", carUniversalSearchParams.getCarOfferToken());
        Unit unit = Unit.f159932a;
        return UniversalFilterParams.copy$default(filterParams, arrayList, null, null, arrayList2, 6, null);
    }

    @NotNull
    public static final CarRentalLocationInput getCarRentalLocationInput(String str, String str2) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new CarRentalLocationInput(companion.m146517a(), companion.m146517a(), companion.m146517a(), null, companion.m146519c(str), companion.m146519c(str2), 8, null);
    }

    public static final DateTimeInput getDateTimeInput(LocalDate localDate, LocalTime localTime) {
        if (localDate == null || localTime == null) {
            return null;
        }
        int year = localDate.getYear();
        return new DateTimeInput(localDate.getDayOfMonth(), localTime.getHourOfDay(), localTime.getMinuteOfHour(), localDate.getMonthOfYear(), localTime.getSecondOfMinute(), year);
    }

    @NotNull
    public static final CarUniversalSearchParams getDefaultCarSearchParams() {
        return defaultCarSearchParams;
    }

    @NotNull
    public static final LodgingSearchParams getDefaultLodgingSearchParams() {
        return defaultLodgingSearchParams;
    }

    public static final CarSearchCriteriaInput toCarSearchCriteriaInput(@NotNull CarUniversalSearchParams carUniversalSearchParams, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(carUniversalSearchParams, "<this>");
        if (carUniversalSearchParams.getPickUpDate() == null || carUniversalSearchParams.getDropOffDate() == null || carUniversalSearchParams.getPickUpTime() == null || carUniversalSearchParams.getDropOffTime() == null) {
            return null;
        }
        DateTimeInput dateTimeInputConvertToDateTimeInput = convertToDateTimeInput(carUniversalSearchParams.getPickUpDate(), carUniversalSearchParams.getPickUpTime());
        return new CarSearchCriteriaInput(new PrimaryCarCriteriaInput(convertToDateTimeInput(carUniversalSearchParams.getDropOffDate(), carUniversalSearchParams.getDropOffTime()), (carUniversalSearchParams.getDropOffSearchTerm() == null || carUniversalSearchParams.getDropOffRegionId() == null) ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(convertToCarRentalLocationInput(carUniversalSearchParams.getDropOffSearchTerm(), carUniversalSearchParams.getDropOffRegionId())), dateTimeInputConvertToDateTimeInput, convertToCarRentalLocationInput(carUniversalSearchParams.getPickUpSearchTerm(), carUniversalSearchParams.getPickUpRegionId())), AbstractC46506w0.INSTANCE.m146519c(shoppingSearchCriteriaInput));
    }

    public static /* synthetic */ CarSearchCriteriaInput toCarSearchCriteriaInput$default(CarUniversalSearchParams carUniversalSearchParams, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shoppingSearchCriteriaInput = null;
        }
        return toCarSearchCriteriaInput(carUniversalSearchParams, shoppingSearchCriteriaInput);
    }

    public static final PrimaryCarCriteriaInput toPrimaryCarCriteriaInput(@NotNull CarUniversalSearchParams carUniversalSearchParams) {
        Intrinsics.checkNotNullParameter(carUniversalSearchParams, "<this>");
        DateTimeInput dateTimeInput = getDateTimeInput(carUniversalSearchParams.getDropOffDate(), carUniversalSearchParams.getDropOffTime());
        DateTimeInput dateTimeInput2 = getDateTimeInput(carUniversalSearchParams.getPickUpDate(), carUniversalSearchParams.getPickUpTime());
        if (dateTimeInput == null || dateTimeInput2 == null) {
            return null;
        }
        return new PrimaryCarCriteriaInput(dateTimeInput, (carUniversalSearchParams.getDropOffRegionId() == null || carUniversalSearchParams.getDropOffSearchTerm() == null) ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(getCarRentalLocationInput(carUniversalSearchParams.getDropOffRegionId(), carUniversalSearchParams.getDropOffSearchTerm())), dateTimeInput2, getCarRentalLocationInput(carUniversalSearchParams.getPickUpRegionId(), carUniversalSearchParams.getPickUpSearchTerm()));
    }

    public static final UniversalSearchParams toUniversalSearchParams(@NotNull CarSearchParams carSearchParams) {
        String str;
        RegionNames regionNames;
        String str2;
        RegionNames regionNames2;
        RegionNames regionNames3;
        RegionNames regionNames4;
        Intrinsics.checkNotNullParameter(carSearchParams, "<this>");
        SuggestionV4 pickUpLocation = carSearchParams.getPickUpLocation();
        if (pickUpLocation == null || (regionNames4 = pickUpLocation.getRegionNames()) == null || (displayName = regionNames4.getShortName()) == null) {
            SuggestionV4 pickUpLocation2 = carSearchParams.getPickUpLocation();
            if (pickUpLocation2 == null || (regionNames = pickUpLocation2.getRegionNames()) == null) {
                str = null;
            } else {
                String displayName = regionNames.getDisplayName();
                str = displayName;
            }
        } else {
            str = displayName;
        }
        SuggestionV4 pickUpLocation3 = carSearchParams.getPickUpLocation();
        String gaiaId = pickUpLocation3 != null ? pickUpLocation3.getGaiaId() : null;
        SuggestionV4 dropOffLocation = carSearchParams.getDropOffLocation();
        if (dropOffLocation == null || (regionNames3 = dropOffLocation.getRegionNames()) == null || (displayName = regionNames3.getShortName()) == null) {
            SuggestionV4 dropOffLocation2 = carSearchParams.getDropOffLocation();
            if (dropOffLocation2 == null || (regionNames2 = dropOffLocation2.getRegionNames()) == null) {
                str2 = null;
            } else {
                String displayName2 = regionNames2.getDisplayName();
                str2 = displayName2;
            }
        } else {
            str2 = displayName2;
        }
        SuggestionV4 dropOffLocation3 = carSearchParams.getDropOffLocation();
        String gaiaId2 = dropOffLocation3 != null ? dropOffLocation3.getGaiaId() : null;
        if (str == null && gaiaId == null) {
            return null;
        }
        java.time.LocalDate pickUpDate = carSearchParams.getPickUpDate();
        LocalDate localDate = pickUpDate != null ? UniversalSearchParamsKt.toLocalDate(pickUpDate) : null;
        java.time.LocalTime pickUpTime = carSearchParams.getPickUpTime();
        LocalTime localTime = pickUpTime != null ? UniversalSearchParamsKt.toLocalTime(pickUpTime) : null;
        java.time.LocalDate dropOffDate = carSearchParams.getDropOffDate();
        LocalDate localDate2 = dropOffDate != null ? UniversalSearchParamsKt.toLocalDate(dropOffDate) : null;
        java.time.LocalTime dropOffTime = carSearchParams.getDropOffTime();
        return new CarUniversalSearchParams(str, gaiaId, str2, gaiaId2, localDate, localDate2, localTime, dropOffTime != null ? UniversalSearchParamsKt.toLocalTime(dropOffTime) : null, carSearchParams.getDriverAge(), null, null, 0, null, false, new UniversalFilterParams(null, null, null, null, 15, null), 15872, null);
    }
}
