package com.expedia.bookings.tripplanning.car;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.utils.CarDateTimeFormatter;
import com.expedia.bookings.p090vo.CarSearchDetails;
import com.expedia.bookings.p090vo.RecentSearchSection;
import com.expedia.bookings.p090vo.SearchHistoryLobItems;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.shared.data.BadgeDataItem;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewModel;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.utils.navigation.CarRouter;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41067j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import vt3.C78332b;

/* compiled from: TripPlanningCarSectionUseCase.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J:\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b%\u0010&J6\u0010%\u001a\b\u0012\u0004\u0012\u00020'0\u001f2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b%\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.R%\u00102\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u000100000/8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;", "formatter", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "posSource", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "router", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/utils/navigation/CarRouter;)V", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "", "pickUpRegionId", "pickUpRegionName", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "getSearchCard", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;", "details", "tripName", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewModel;", "getCarousel", "(Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;Ljava/lang/String;)Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewModel;", "", "Lcom/expedia/bookings/tripplanning/car/TripPlanningCarCarouselViewModel;", "getCarouselViewModelFromCarDetails", "(Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;Ljava/lang/String;)Ljava/util/List;", "gaiaId", "Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "invoke", "(Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "Lvt3/b;", "Lcom/expedia/bookings/vo/CarSearchDetails;", "kotlin.jvm.PlatformType", "removeItemObservable", "Lvt3/b;", "getRemoveItemObservable", "()Lvt3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningCarSectionUseCase {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final CarDateTimeFormatter formatter;

    @NotNull
    private final PointOfSaleSource posSource;

    @NotNull
    private final C78332b<CarSearchDetails> removeItemObservable;

    @NotNull
    private final CarRouter router;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningCarSectionUseCase(@NotNull StringSource stringSource, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking, @NotNull EndpointProviderInterface endPointProvider, @NotNull CarDateTimeFormatter formatter, @NotNull PointOfSaleSource posSource, @NotNull CarRouter router) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(router, "router");
        this.stringSource = stringSource;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.endPointProvider = endPointProvider;
        this.formatter = formatter;
        this.posSource = posSource;
        this.router = router;
        C78332b<CarSearchDetails> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.removeItemObservable = c78332bM246056c;
    }

    private final TripPlanningCarouselViewModel getCarousel(SearchHistoryLobItems.CarDetails details, String tripName) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getCarouselViewModelFromCarDetails(details, tripName));
        if (arrayList.size() > 1) {
            C41067j.m123543D(arrayList, new Comparator() { // from class: com.expedia.bookings.tripplanning.car.TripPlanningCarSectionUseCase$getCarousel$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t14, T t15) {
                    return C20691b.m60631d(Long.valueOf(((TripPlanningCarCarouselViewModel) t15).getCarouselDataItem().getInteractionEpochMillis()), Long.valueOf(((TripPlanningCarCarouselViewModel) t14).getCarouselDataItem().getInteractionEpochMillis()));
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        int i14 = 0;
        for (Object obj : arrayList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            TripPlanningCarCarouselViewModel tripPlanningCarCarouselViewModel = (TripPlanningCarCarouselViewModel) obj;
            tripPlanningCarCarouselViewModel.setPosition(i14);
            arrayList2.add(tripPlanningCarCarouselViewModel);
            i14 = i15;
        }
        return new TripPlanningCarouselViewModel(5, this.stringSource.fetch(C9869R.string.trip_planning_properties_carousel_title), arrayList);
    }

    private final List<TripPlanningCarCarouselViewModel> getCarouselViewModelFromCarDetails(SearchHistoryLobItems.CarDetails details, String tripName) {
        List<CarSearchDetails> items = details.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (CarSearchDetails carSearchDetails : items) {
            HttpUrl.Builder queryParameter = new HttpUrl.Builder().scheme(this.endPointProvider.getE3EndpointAsHttpUrl().scheme()).host(this.endPointProvider.getE3EndpointAsHttpUrl().host()).addPathSegments(CarConstants.CARS_PDP_URL_PATH).setQueryParameter("dpln", carSearchDetails.getGaiaId());
            String pickUpRegionFullName = carSearchDetails.getPickUpRegionFullName();
            if (pickUpRegionFullName == null) {
                pickUpRegionFullName = tripName;
            }
            HttpUrl.Builder queryParameter2 = queryParameter.setQueryParameter("locn", pickUpRegionFullName).setQueryParameter("date1", this.formatter.formatDate(new DateTime(carSearchDetails.getStartDate()))).setQueryParameter("date2", this.formatter.formatDate(new DateTime(carSearchDetails.getEndDate()))).setQueryParameter("piid", carSearchDetails.getPiid());
            String dropOffRegionId = carSearchDetails.getDropOffRegionId();
            if (dropOffRegionId != null && !StringsKt.m130339n0(dropOffRegionId)) {
                queryParameter2.setQueryParameter("drid1", carSearchDetails.getDropOffRegionId());
            }
            String dropOffRegionFullName = carSearchDetails.getDropOffRegionFullName();
            if (dropOffRegionFullName != null && !StringsKt.m130339n0(dropOffRegionFullName)) {
                queryParameter2.setQueryParameter("loc2", carSearchDetails.getDropOffRegionFullName());
            }
            queryParameter2.setQueryParameter("referenceTotalShown", "0");
            String searchKey = carSearchDetails.getSearchKey();
            if (searchKey != null && !StringsKt.m130339n0(searchKey)) {
                queryParameter2.setQueryParameter("searchKey", carSearchDetails.getSearchKey());
            }
            String string = queryParameter2.build().url().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String formattedPrice = carSearchDetails.getFormattedPrice();
            arrayList.add(new TripPlanningCarCarouselViewModel(new CarouselDataItem(carSearchDetails.getPiid(), carSearchDetails.getCategory(), (formattedPrice == null || StringsKt.m130339n0(formattedPrice)) ? null : this.stringSource.template(C9869R.string.trip_planning_car_carousel_item_subtitle_TEMPLATE).put(AppsFlyerConstants.PRICE, carSearchDetails.getFormattedPrice()).format().toString(), carSearchDetails.getImage(), new BadgeDataItem(this.stringSource.fetch(C9869R.string.badge_text_viewed), null, 0, Integer.valueOf(C9869R.drawable.icon__visibility_badge_notification2), 6, null), null, true, carSearchDetails.getLastViewed(), 32, null), this.router, string, this.tripPlanningFoldersTracking));
        }
        return arrayList;
    }

    private final TripPlanningSearchCardDataItem getSearchCard(LocalDate startDate, LocalDate endDate, String pickUpRegionId, String pickUpRegionName) {
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        String string = this.stringSource.template(C9869R.string.trip_planning_card_subtitle_TEMPLATE).put("startdate", strLocalDateToMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)).format().toString();
        DateTime dateTimeAtStartOfDay = startDate.toDateTimeAtStartOfDay();
        DateTime dateTimeAtStartOfDay2 = endDate.toDateTimeAtStartOfDay();
        HttpUrl.Builder queryParameter = new HttpUrl.Builder().scheme(this.endPointProvider.getE3EndpointAsHttpUrl().scheme()).host(this.endPointProvider.getE3EndpointAsHttpUrl().host()).setPathSegment(0, CarSearchUrlQueryParams.CAR_SEARCH_PATH).setQueryParameter("dpln", pickUpRegionId).setQueryParameter("locn", pickUpRegionName);
        CarDateTimeFormatter carDateTimeFormatter = this.formatter;
        Intrinsics.m123812g(dateTimeAtStartOfDay);
        HttpUrl.Builder queryParameter2 = queryParameter.setQueryParameter("date1", carDateTimeFormatter.formatDate(dateTimeAtStartOfDay));
        CarDateTimeFormatter carDateTimeFormatter2 = this.formatter;
        Intrinsics.m123812g(dateTimeAtStartOfDay2);
        String string2 = queryParameter2.setQueryParameter("date2", carDateTimeFormatter2.formatDate(dateTimeAtStartOfDay2)).setQueryParameter(CarSearchUrlQueryParams.PARAM_MICID, CarSearchUrlQueryParams.MICID_VALUE).build().url().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new TripPlanningSearchCardDataItem(3, new TripPlanningCarSearchCardViewModel(this.stringSource.fetch(C9869R.string.trip_planning_car_search_card_title), string, "", string2, this.router, this.tripPlanningFoldersTracking));
    }

    @NotNull
    public final C78332b<CarSearchDetails> getRemoveItemObservable() {
        return this.removeItemObservable;
    }

    public final RecentSearchSection.Car invoke(@NotNull SearchHistoryLobItems.CarDetails details, @NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String tripName) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        TripPlanningCarouselViewModel carousel = getCarousel(details, tripName);
        if (carousel.getCarouselItems().isEmpty()) {
            return null;
        }
        return new RecentSearchSection.Car(C41063f.m123530q(new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_car_section_header), 0, 2, null), getSearchCard(startDate, endDate, gaiaId, tripName), carousel));
    }

    @NotNull
    public final List<LaunchDataItem> invoke(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String tripName) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        if (this.posSource.getPointOfSale().supports(LineOfBusiness.CARS)) {
            return C41063f.m123530q(new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_car_section_header), 0, 2, null), getSearchCard(startDate, endDate, gaiaId, tripName));
        }
        return C41063f.m123527n();
    }
}
