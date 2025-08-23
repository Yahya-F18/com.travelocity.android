package com.expedia.hotels.searchresults.helpers;

import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.socialshare.utils.SearchCriteriaInputHelper;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatter;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HSRShareHelper.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J0\u0010!\u001a\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\"\u001a\u00020\u001d2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0$H\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\fR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u001b\u0010\u0011\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\f¨\u0006'"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/HSRShareHelper;", "", "dataFormatter", "Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatter;", "criteriaInputHelper", "Lcom/expedia/bookings/androidcommon/socialshare/utils/SearchCriteriaInputHelper;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatter;Lcom/expedia/bookings/androidcommon/socialshare/utils/SearchCriteriaInputHelper;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isShareOn", "", "()Z", "isShareOn$delegate", "Lkotlin/Lazy;", "isShareExpansionVrboOn", "isShareExpansionVrboOn$delegate", "isShareExpansionBexHcomOn", "isShareExpansionBexHcomOn$delegate", "getShareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "isFilteredResult", "isFromPackages", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "addRoomData", "", "map", "", "", "getNameFromRegionNames", "regionNames", "Lcom/expedia/bookings/data/SuggestionV4$RegionNames;", "addIfNotNull", Element.JSON_PROPERTY_KEY, "block", "Lkotlin/Function0;", "shouldHideShareButton", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HSRShareHelper {

    @NotNull
    private static final String ADULTS = "adults";

    @NotNull
    private static final String CHILDREN = "children";

    @NotNull
    private static final String DESTINATION = "destination";

    @NotNull
    private static final String END = "endDate";

    @NotNull
    private static final String HOTEL_ID = "hotelId";

    @NotNull
    private static final String LAT = "latitude";

    @NotNull
    private static final String LONG = "longitude";

    @NotNull
    private static final String PATTERN = "yyyy-MM-dd";

    @NotNull
    private static final String REGION_ID = "regionId";

    @NotNull
    private static final String ROOMS = "rooms";

    @NotNull
    private static final String SORT_TYPE = "sortType";

    @NotNull
    private static final String START = "startDate";

    @NotNull
    private final SearchCriteriaInputHelper criteriaInputHelper;

    @NotNull
    private final LocaleBasedDateFormatter dataFormatter;

    /* renamed from: isShareExpansionBexHcomOn$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isShareExpansionBexHcomOn;

    /* renamed from: isShareExpansionVrboOn$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isShareExpansionVrboOn;

    /* renamed from: isShareOn$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isShareOn;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HSRShareHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/HSRShareHelper$Companion;", "", "<init>", "()V", "PATTERN", "", "START", "END", "LAT", "LONG", "HOTEL_ID", "REGION_ID", "DESTINATION", "ADULTS", "CHILDREN", "SORT_TYPE", "ROOMS", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HSRShareHelper(@NotNull LocaleBasedDateFormatter dataFormatter, @NotNull SearchCriteriaInputHelper criteriaInputHelper, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(dataFormatter, "dataFormatter");
        Intrinsics.checkNotNullParameter(criteriaInputHelper, "criteriaInputHelper");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.dataFormatter = dataFormatter;
        this.criteriaInputHelper = criteriaInputHelper;
        this.tnLEvaluator = tnLEvaluator;
        this.isShareOn = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.helpers.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HSRShareHelper.isShareOn_delegate$lambda$0(this.f52781d));
            }
        });
        this.isShareExpansionVrboOn = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.helpers.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HSRShareHelper.isShareExpansionVrboOn_delegate$lambda$1(this.f52782d));
            }
        });
        this.isShareExpansionBexHcomOn = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.helpers.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HSRShareHelper.isShareExpansionBexHcomOn_delegate$lambda$2(this.f52783d));
            }
        });
    }

    private final void addIfNotNull(Map<String, String> map, String str, Function0<String> function0) {
        String strInvoke = function0.invoke();
        if (strInvoke != null) {
            map.put(str, strInvoke);
        }
    }

    private final void addRoomData(HotelSearchParams params, Map<String, String> map) {
        if (params.getMultiRoomAdults().size() <= 1) {
            map.put("adults", String.valueOf(params.getAdults()));
            map.put("children", CollectionsKt.m123302E0(params.getChildren(), ",", null, null, 0, null, new Function1() { // from class: com.expedia.hotels.searchresults.helpers.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HSRShareHelper.addRoomData$lambda$12(((Integer) obj).intValue());
                }
            }, 30, null));
            map.put("rooms", "1");
            return;
        }
        map.put("adults", CollectionsKt.m123302E0(params.getMultiRoomAdults().keySet(), ",", null, null, 0, null, null, 62, null));
        map.put("rooms", String.valueOf(params.getMultiRoomAdults().size()));
        Map<Integer, List<Integer>> multiRoomChildren = params.getMultiRoomChildren();
        ArrayList arrayList = new ArrayList(multiRoomChildren.size());
        for (Map.Entry<Integer, List<Integer>> entry : multiRoomChildren.entrySet()) {
            final int iIntValue = entry.getKey().intValue();
            arrayList.add(CollectionsKt.m123302E0(entry.getValue(), ",", null, null, 0, null, new Function1() { // from class: com.expedia.hotels.searchresults.helpers.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HSRShareHelper.addRoomData$lambda$11$lambda$10(iIntValue, ((Integer) obj).intValue());
                }
            }, 30, null));
        }
        map.put("children", CollectionsKt.m123302E0(arrayList, ",", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence addRoomData$lambda$11$lambda$10(int i14, int i15) {
        return i14 + "_" + i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence addRoomData$lambda$12(int i14) {
        return "1_" + i14;
    }

    private final String getNameFromRegionNames(SuggestionV4.RegionNames regionNames) {
        String str = regionNames.shortName;
        if (str != null) {
            return str;
        }
        String str2 = regionNames.displayName;
        if (str2 != null) {
            return str2;
        }
        String str3 = regionNames.fullName;
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getShareData$lambda$4(HotelSearchParams hotelSearchParams, HSRShareHelper hSRShareHelper) {
        LocalDate checkIn = hotelSearchParams.getCheckIn();
        if (checkIn != null) {
            return hSRShareHelper.dataFormatter.localTimeToPattern(checkIn, "yyyy-MM-dd");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getShareData$lambda$6(HotelSearchParams hotelSearchParams, HSRShareHelper hSRShareHelper) {
        LocalDate checkOut = hotelSearchParams.getCheckOut();
        if (checkOut != null) {
            return hSRShareHelper.dataFormatter.localTimeToPattern(checkOut, "yyyy-MM-dd");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getShareData$lambda$7(HotelSearchParams hotelSearchParams) {
        return hotelSearchParams.getSuggestion().filteredHotelId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getShareData$lambda$8(HotelSearchParams hotelSearchParams) {
        return hotelSearchParams.getSuggestion().gaiaId;
    }

    private final boolean isShareExpansionBexHcomOn() {
        return ((Boolean) this.isShareExpansionBexHcomOn.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isShareExpansionBexHcomOn_delegate$lambda$2(HSRShareHelper hSRShareHelper) {
        return hSRShareHelper.tnLEvaluator.isVariant(TnLMVTValue.HOTEL_SRP_SHARE_REMOVE_FILTERS_EXPANSION_BEX_HCOM, true);
    }

    private final boolean isShareExpansionVrboOn() {
        return ((Boolean) this.isShareExpansionVrboOn.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isShareExpansionVrboOn_delegate$lambda$1(HSRShareHelper hSRShareHelper) {
        return hSRShareHelper.tnLEvaluator.isVariant(TnLMVTValue.HOTEL_SRP_SHARE_REMOVE_FILTERS_EXPANSION_VRBO, true);
    }

    private final boolean isShareOn() {
        return ((Boolean) this.isShareOn.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isShareOn_delegate$lambda$0(HSRShareHelper hSRShareHelper) {
        return hSRShareHelper.tnLEvaluator.isVariant(TnLMVTValue.HOTEL_SRP_SHARE, true);
    }

    private final boolean shouldHideShareButton(boolean isFilteredResult) {
        if (isShareExpansionVrboOn() || isShareExpansionBexHcomOn()) {
            return false;
        }
        return (isShareOn() && isFilteredResult) ? false : true;
    }

    public final ShareData getShareData(boolean isFilteredResult, boolean isFromPackages, @NotNull final HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (isFromPackages || shouldHideShareButton(isFilteredResult)) {
            return null;
        }
        HashMap map = new HashMap();
        SuggestionV4.RegionNames regionNames = params.getSuggestion().regionNames;
        Intrinsics.checkNotNullExpressionValue(regionNames, "regionNames");
        String nameFromRegionNames = getNameFromRegionNames(regionNames);
        SuggestionV4.RegionNames regionNames2 = params.getSuggestion().regionNames;
        Intrinsics.checkNotNullExpressionValue(regionNames2, "regionNames");
        String nameFromRegionNames2 = getNameFromRegionNames(regionNames2);
        addIfNotNull(map, "startDate", new Function0() { // from class: com.expedia.hotels.searchresults.helpers.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HSRShareHelper.getShareData$lambda$4(params, this);
            }
        });
        addIfNotNull(map, "endDate", new Function0() { // from class: com.expedia.hotels.searchresults.helpers.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HSRShareHelper.getShareData$lambda$6(params, this);
            }
        });
        SuggestionV4.RegionNames regionNames3 = params.getSuggestion().regionNames;
        Intrinsics.checkNotNullExpressionValue(regionNames3, "regionNames");
        map.put("destination", getNameFromRegionNames(regionNames3));
        addIfNotNull(map, "hotelId", new Function0() { // from class: com.expedia.hotels.searchresults.helpers.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HSRShareHelper.getShareData$lambda$7(params);
            }
        });
        addIfNotNull(map, "regionId", new Function0() { // from class: com.expedia.hotels.searchresults.helpers.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HSRShareHelper.getShareData$lambda$8(params);
            }
        });
        map.put("sortType", params.getSortOrder().name());
        if (params.getSuggestion().coordinates != null) {
            map.put("latitude", String.valueOf(params.getSuggestion().coordinates.lat));
            map.put("longitude", String.valueOf(params.getSuggestion().coordinates.lat));
        }
        addRoomData(params, map);
        ShoppingSearchCriteriaInput filterCriteria = params.getFilterCriteria();
        if (filterCriteria != null) {
            this.criteriaInputHelper.getParams(filterCriteria, map);
        }
        return new ShareData.HotelSearch(nameFromRegionNames2, nameFromRegionNames, map, null, 8, null);
    }
}
