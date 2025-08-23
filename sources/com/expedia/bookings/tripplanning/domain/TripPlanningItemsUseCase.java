package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.launch.coupon.CouponCardDataItem;
import com.expedia.bookings.launch.pullrefresh.PullRefreshMessageDataItem;
import com.expedia.bookings.p090vo.RecentSearchSection;
import com.expedia.bookings.p090vo.TripOverviewRecentSearchItems;
import com.expedia.bookings.p090vo.TripOverviewRecentSearchItemsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.result.EGResultKt;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewModel;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellDataItem;
import com.expedia.bookings.tripplanning.explore.TripPlanningExploreDataItem;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightDetailDataItem;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSearchCardViewModel;
import com.expedia.bookings.tripplanning.hotel.TripPlanningHotelSearchCardViewModel;
import com.expedia.bookings.tripplanning.hotel.TripPlanningPropertyCarouselViewModel;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import com.expedia.flights.search.params.FlightSearchParams;
import com.expedia.hotels.deeplink.HotelExtras;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningItemsUseCase.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J«\u0001\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0086\u0002J$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001e\u001a\u00020\nH\u0002J.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\u001c\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\rH\u0002J>\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0002JR\u0010*\u001a\u00020&2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0002J,\u0010+\u001a\u00020,2\u0006\u0010(\u001a\u00020\u00172\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0/H\u0002J,\u00100\u001a\u00020,2\u0006\u0010(\u001a\u00020\u00172\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0/H\u0002J,\u00102\u001a\u00020,2\u0006\u0010(\u001a\u00020\u00172\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0/H\u0002J\u001e\u00104\u001a\u00020,2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010(\u001a\u00020\u0017H\u0002J&\u00106\u001a\u0004\u0018\u0001H7\"\u0006\b\u0000\u00107\u0018\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082\b¢\u0006\u0002\u00109J\u0018\u0010:\u001a\u0004\u0018\u00010;2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J,\u0010<\u001a\u00020,2\u0006\u0010(\u001a\u00020\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0/H\u0002J\u001e\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020;2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J&\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\n2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0002J\u001e\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0/H\u0002J\u001e\u0010H\u001a\u00020,2\u0006\u0010I\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/domain/TripPlanningItemsUseCase;", "", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "trackedEvents", "", "", "unintendedMaxShown", "", "invoke", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "pullRefreshMessageDataItem", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageDataItem;", "couponBannerResult", "hotelXSellDataItem", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellDataItem;", "travelGuide", "lxUnintendedResult", "recentSearchResult", "Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "propertyUnintendedResult", "carUnintendedSection", "flightUnintendedSection", "directWordDataItem", "trimCarouselItemsSize", "dataItem", "size", "getFilterOutIntendedFromUnintended", "intendedItems", "unintendedItems", "getErrorThrowable", "", "results", "isAnyLoadingAndEmpty", "", "lxSection", "recentSearchItems", "propertySection", "isAllErrorAndEmpty", "addCarSection", "", "carUnintendedItems", "res", "", "addLXSection", "lxUnintendedItems", "addFlightSection", "flightUnintendedItems", "updateFlightPassengerWithHotelTraveler", "unintendedFlightItems", "findSearchCardViewModel", "T", "items", "(Ljava/util/List;)Ljava/lang/Object;", "findCarousel", "Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselViewModel;", "addPropertySection", "propertyUnintendedItems", "updateUnintendedHotelTravelerWithIntended", "unintendedCarousel", "propertyIntended", "getHotelSearchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "adults", "childrenAges", "trackEvent", "item", "appendEvent", "event", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningItemsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final Set<String> trackedEvents;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;
    private final int unintendedMaxShown;

    public TripPlanningItemsUseCase(@NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.trackedEvents = new LinkedHashSet();
        this.unintendedMaxShown = 6;
    }

    private final void addCarSection(TripOverviewRecentSearchItems recentSearchItems, List<? extends LaunchDataItem> carUnintendedItems, List<LaunchDataItem> res) {
        List<LaunchDataItem> list = res;
        if (recentSearchItems.getCarSection() != null) {
            carUnintendedItems = recentSearchItems.getCarSection().getItems();
        }
        C41068k.m123544E(list, carUnintendedItems);
    }

    private final void addFlightSection(TripOverviewRecentSearchItems recentSearchItems, List<? extends LaunchDataItem> flightUnintendedItems, List<LaunchDataItem> res) {
        List<LaunchDataItem> list = res;
        if (recentSearchItems.getFlightSection() == null) {
            updateFlightPassengerWithHotelTraveler(flightUnintendedItems, recentSearchItems);
        } else {
            flightUnintendedItems = recentSearchItems.getFlightSection().getItems();
        }
        C41068k.m123544E(list, flightUnintendedItems);
    }

    private final void addLXSection(TripOverviewRecentSearchItems recentSearchItems, List<? extends LaunchDataItem> lxUnintendedItems, List<LaunchDataItem> res) {
        if (recentSearchItems.getLxSection() == null) {
            C41068k.m123544E(res, lxUnintendedItems);
        } else {
            C41068k.m123544E(res, recentSearchItems.getLxSection().getItems());
            CollectionsExtKt.addIfNonNull(res, findCarousel(lxUnintendedItems));
        }
    }

    private final void addPropertySection(TripOverviewRecentSearchItems recentSearchItems, List<? extends LaunchDataItem> propertyUnintendedItems, List<LaunchDataItem> res) {
        if (recentSearchItems.getPropertySection() == null) {
            C41068k.m123544E(res, propertyUnintendedItems);
            return;
        }
        List<LaunchDataItem> list = res;
        C41068k.m123544E(list, recentSearchItems.getPropertySection().getItems());
        TripPlanningCarouselViewModel tripPlanningCarouselViewModelFindCarousel = findCarousel(propertyUnintendedItems);
        if (tripPlanningCarouselViewModelFindCarousel == null) {
            return;
        }
        updateUnintendedHotelTravelerWithIntended(tripPlanningCarouselViewModelFindCarousel, recentSearchItems.getPropertySection().getItems());
        list.add(tripPlanningCarouselViewModelFindCarousel);
    }

    private final void appendEvent(String event, List<String> res) {
        if (this.trackedEvents.add(event)) {
            res.add(event);
        }
    }

    private final TripPlanningCarouselViewModel findCarousel(List<? extends LaunchDataItem> items) {
        Object next;
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LaunchDataItem) next) instanceof TripPlanningCarouselViewModel) {
                break;
            }
        }
        if (next instanceof TripPlanningCarouselViewModel) {
            return (TripPlanningCarouselViewModel) next;
        }
        return null;
    }

    private final /* synthetic */ <T> T findSearchCardViewModel(List<? extends LaunchDataItem> items) {
        T t14;
        T next;
        Iterator<T> it = items.iterator();
        while (true) {
            t14 = null;
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem = (LaunchDataItem) next;
            if (tripPlanningSearchCardDataItem instanceof TripPlanningSearchCardDataItem) {
                TripPlanningSearchCardViewModel viewModel = tripPlanningSearchCardDataItem.getViewModel();
                Intrinsics.m123818m(3, "T");
                if (viewModel != null) {
                    break;
                }
            }
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem2 = next instanceof TripPlanningSearchCardDataItem ? next : null;
        if (tripPlanningSearchCardDataItem2 != null) {
            t14 = (T) tripPlanningSearchCardDataItem2.getViewModel();
        }
        Intrinsics.m123818m(2, "T");
        return t14;
    }

    private final Throwable getErrorThrowable(List<? extends EGResult<? extends Object>> results) {
        for (EGResult<? extends Object> eGResult : results) {
            if (eGResult instanceof EGResult.Error) {
                return ((EGResult.Error) eGResult).getThrowable();
            }
        }
        throw new IllegalStateException("No EGResult.Error found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.expedia.bookings.tripplanning.domain.TripPlanningItemsUseCase] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    private final List<LaunchDataItem> getFilterOutIntendedFromUnintended(List<? extends LaunchDataItem> intendedItems, List<? extends LaunchDataItem> unintendedItems) {
        List<LaunchDataItem> listT1;
        Object next;
        TripPlanningCarouselViewModel next2;
        if (unintendedItems == null || (listT1 = CollectionsKt.m123358t1(unintendedItems)) == null) {
            return C41063f.m123527n();
        }
        if (intendedItems == null) {
            return trimCarouselItemsSize(listT1, this.unintendedMaxShown);
        }
        Iterator it = intendedItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LaunchDataItem) next) instanceof TripPlanningCarouselViewModel) {
                break;
            }
        }
        TripPlanningCarouselViewModel tripPlanningCarouselViewModel = next instanceof TripPlanningCarouselViewModel ? (TripPlanningCarouselViewModel) next : null;
        Iterator it4 = listT1.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = 0;
                break;
            }
            next2 = it4.next();
            if (((LaunchDataItem) next2) instanceof TripPlanningCarouselViewModel) {
                break;
            }
        }
        TripPlanningCarouselViewModel tripPlanningCarouselViewModel2 = next2 instanceof TripPlanningCarouselViewModel ? next2 : null;
        if (tripPlanningCarouselViewModel == null) {
            return trimCarouselItemsSize(listT1, this.unintendedMaxShown);
        }
        if (tripPlanningCarouselViewModel2 == null) {
            return C41063f.m123527n();
        }
        int iIndexOf = listT1.indexOf(tripPlanningCarouselViewModel2);
        TripPlanningCarouselViewModel tripPlanningCarouselViewModelCopy$default = TripPlanningCarouselViewModel.copy$default(tripPlanningCarouselViewModel2, 0, null, null, 7, null);
        List<CarouselItemViewModel> carouselItems = tripPlanningCarouselViewModelCopy$default.getCarouselItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : carouselItems) {
            CarouselItemViewModel carouselItemViewModel = (CarouselItemViewModel) obj;
            List<CarouselItemViewModel> carouselItems2 = tripPlanningCarouselViewModel.getCarouselItems();
            if (!(carouselItems2 instanceof Collection) || !carouselItems2.isEmpty()) {
                Iterator it5 = carouselItems2.iterator();
                while (it5.hasNext()) {
                    if (Intrinsics.m123810e(carouselItemViewModel.getCarouselDataItem().getId(), ((CarouselItemViewModel) it5.next()).getCarouselDataItem().getId())) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        tripPlanningCarouselViewModelCopy$default.setCarouselItems(CollectionsKt.m123336i1(arrayList, this.unintendedMaxShown));
        listT1.remove(tripPlanningCarouselViewModel2);
        listT1.add(iIndexOf, tripPlanningCarouselViewModelCopy$default);
        return listT1;
    }

    private final HotelSearchParams getHotelSearchParams(HotelSearchParams hotelSearchParams, int adults, List<Integer> childrenAges) {
        return new HotelSearchParams(hotelSearchParams.getSuggestion(), hotelSearchParams.getCheckIn(), hotelSearchParams.getCheckOut(), adults, childrenAges, false, null, null, null, null, null, null, null, false, false, false, null, 131008, null);
    }

    private final boolean isAllErrorAndEmpty(EGResult<? extends List<? extends LaunchDataItem>> travelGuide, EGResult<? extends List<? extends LaunchDataItem>> lxSection, EGResult<TripOverviewRecentSearchItems> recentSearchItems, EGResult<? extends List<? extends LaunchDataItem>> propertySection) {
        return EGResultKt.isErrorAndNoItems(travelGuide) && EGResultKt.isErrorAndNoItems(lxSection) && TripOverviewRecentSearchItemsKt.isErrorAndNoItems(recentSearchItems) && EGResultKt.isErrorAndNoItems(propertySection);
    }

    private final boolean isAnyLoadingAndEmpty(EGResult<? extends List<? extends LaunchDataItem>> lxSection, EGResult<TripOverviewRecentSearchItems> recentSearchItems, EGResult<? extends List<? extends LaunchDataItem>> propertySection) {
        return EGResultKt.isLoadingAndNoItems(lxSection) || TripOverviewRecentSearchItemsKt.isLoadingAndNoItems(recentSearchItems) || EGResultKt.isLoadingAndNoItems(propertySection);
    }

    private final void trackEvent(LaunchDataItem item, List<String> res) {
        if (item instanceof TripPlanningSearchCardDataItem) {
            int id4 = ((TripPlanningSearchCardDataItem) item).getId();
            if (id4 == 1) {
                appendEvent(TripPlanningFoldersTracking.LX_SEP, res);
                return;
            }
            if (id4 == 2) {
                appendEvent(TripPlanningFoldersTracking.HOTEL_SEP, res);
                return;
            } else if (id4 == 3) {
                appendEvent(TripPlanningFoldersTracking.CAR_SEP, res);
                return;
            } else {
                if (id4 != 4) {
                    return;
                }
                appendEvent(TripPlanningFoldersTracking.FLIGHT_SEP, res);
                return;
            }
        }
        if (!(item instanceof TripPlanningCarouselViewModel)) {
            if (item instanceof TripPlanningFlightDetailDataItem) {
                appendEvent(TripPlanningFoldersTracking.FLIGHT_INTENDED, res);
                return;
            }
            if (item instanceof TripPlanningExploreDataItem) {
                appendEvent(TripPlanningFoldersTracking.TRAVEL_GUIDE, res);
                return;
            } else if (item instanceof CouponCardDataItem) {
                appendEvent(TripPlanningFoldersTracking.COUPON_CARD, res);
                return;
            } else {
                if (item instanceof TripPlanningHotelXSellDataItem) {
                    appendEvent(TripPlanningFoldersTracking.HOTEL_X_SELL, res);
                    return;
                }
                return;
            }
        }
        int id5 = ((TripPlanningCarouselViewModel) item).getId();
        if (id5 == 2) {
            appendEvent(TripPlanningFoldersTracking.HOTEL_INTENDED_CAROUSEL, res);
            return;
        }
        if (id5 == 3) {
            appendEvent(TripPlanningFoldersTracking.LX_INTENDED_CAROUSEL, res);
            return;
        }
        if (id5 == 4) {
            appendEvent(TripPlanningFoldersTracking.LX_UNINTENDED_CAROUSEL, res);
        } else if (id5 == 5) {
            appendEvent(TripPlanningFoldersTracking.CAR_INTENDED_CAROUSEL, res);
        } else {
            if (id5 != 6) {
                return;
            }
            appendEvent(TripPlanningFoldersTracking.HOTEL_UNINTENDED_CAROUSEL, res);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<LaunchDataItem> trimCarouselItemsSize(List<? extends LaunchDataItem> dataItem, int size) {
        ArrayList<TripPlanningCarouselViewModel> arrayList = new ArrayList();
        for (Object obj : dataItem) {
            if (obj instanceof TripPlanningCarouselViewModel) {
                arrayList.add(obj);
            }
        }
        for (TripPlanningCarouselViewModel tripPlanningCarouselViewModel : arrayList) {
            tripPlanningCarouselViewModel.setCarouselItems(CollectionsKt.m123336i1(tripPlanningCarouselViewModel.getCarouselItems(), size));
        }
        return dataItem;
    }

    private final void updateFlightPassengerWithHotelTraveler(List<? extends LaunchDataItem> unintendedFlightItems, TripOverviewRecentSearchItems recentSearchItems) {
        Object next;
        Object next2;
        if (recentSearchItems.getPropertySection() == null) {
            return;
        }
        Iterator<T> it = unintendedFlightItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LaunchDataItem launchDataItem = (LaunchDataItem) next;
            if ((launchDataItem instanceof TripPlanningSearchCardDataItem) && (((TripPlanningSearchCardDataItem) launchDataItem).getViewModel() instanceof TripPlanningFlightSearchCardViewModel)) {
                break;
            }
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem = next instanceof TripPlanningSearchCardDataItem ? (TripPlanningSearchCardDataItem) next : null;
        TripPlanningSearchCardViewModel viewModel = tripPlanningSearchCardDataItem != null ? tripPlanningSearchCardDataItem.getViewModel() : null;
        if (!(viewModel instanceof TripPlanningFlightSearchCardViewModel)) {
            viewModel = null;
        }
        TripPlanningFlightSearchCardViewModel tripPlanningFlightSearchCardViewModel = (TripPlanningFlightSearchCardViewModel) viewModel;
        if (tripPlanningFlightSearchCardViewModel == null) {
            return;
        }
        Iterator<T> it4 = recentSearchItems.getPropertySection().getItems().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            LaunchDataItem launchDataItem2 = (LaunchDataItem) next2;
            if ((launchDataItem2 instanceof TripPlanningSearchCardDataItem) && (((TripPlanningSearchCardDataItem) launchDataItem2).getViewModel() instanceof TripPlanningHotelSearchCardViewModel)) {
                break;
            }
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem2 = next2 instanceof TripPlanningSearchCardDataItem ? (TripPlanningSearchCardDataItem) next2 : null;
        TripPlanningSearchCardViewModel viewModel2 = tripPlanningSearchCardDataItem2 != null ? tripPlanningSearchCardDataItem2.getViewModel() : null;
        TripPlanningHotelSearchCardViewModel tripPlanningHotelSearchCardViewModel = (TripPlanningHotelSearchCardViewModel) (viewModel2 instanceof TripPlanningHotelSearchCardViewModel ? viewModel2 : null);
        if (tripPlanningHotelSearchCardViewModel == null) {
            return;
        }
        HotelSearchParams hotelSearchParams = tripPlanningHotelSearchCardViewModel.getHotelSearchParams();
        tripPlanningFlightSearchCardViewModel.getSearchParams().setNumAdults(hotelSearchParams.getAdults());
        FlightSearchParams searchParams = tripPlanningFlightSearchCardViewModel.getSearchParams();
        List<Integer> children = hotelSearchParams.getChildren();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(children, 10));
        Iterator<T> it5 = children.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            boolean z14 = true;
            if (iIntValue <= 1) {
                z14 = false;
            }
            arrayList.add(new ChildTraveler(iIntValue, z14));
        }
        searchParams.setChildren(arrayList);
    }

    private final void updateUnintendedHotelTravelerWithIntended(TripPlanningCarouselViewModel unintendedCarousel, List<? extends LaunchDataItem> propertyIntended) {
        for (LaunchDataItem launchDataItem : propertyIntended) {
            if (launchDataItem instanceof TripPlanningSearchCardDataItem) {
                TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem = (TripPlanningSearchCardDataItem) launchDataItem;
                if (tripPlanningSearchCardDataItem.getViewModel() instanceof TripPlanningHotelSearchCardViewModel) {
                    int adults = ((TripPlanningHotelSearchCardViewModel) tripPlanningSearchCardDataItem.getViewModel()).getHotelSearchParams().getAdults();
                    List<Integer> children = ((TripPlanningHotelSearchCardViewModel) tripPlanningSearchCardDataItem.getViewModel()).getHotelSearchParams().getChildren();
                    for (CarouselItemViewModel carouselItemViewModel : unintendedCarousel.getCarouselItems()) {
                        Intrinsics.m123813h(carouselItemViewModel, "null cannot be cast to non-null type com.expedia.bookings.tripplanning.hotel.TripPlanningPropertyCarouselViewModel");
                        TripPlanningPropertyCarouselViewModel tripPlanningPropertyCarouselViewModel = (TripPlanningPropertyCarouselViewModel) carouselItemViewModel;
                        tripPlanningPropertyCarouselViewModel.setSearchParams(getHotelSearchParams(tripPlanningPropertyCarouselViewModel.getSearchParams(), adults, children));
                    }
                }
            }
        }
    }

    @NotNull
    public final EGResult<List<LaunchDataItem>> invoke(@NotNull PullRefreshMessageDataItem pullRefreshMessageDataItem, @NotNull EGResult<? extends List<? extends LaunchDataItem>> couponBannerResult, TripPlanningHotelXSellDataItem hotelXSellDataItem, @NotNull EGResult<? extends List<? extends LaunchDataItem>> travelGuide, @NotNull EGResult<? extends List<? extends LaunchDataItem>> lxUnintendedResult, @NotNull EGResult<TripOverviewRecentSearchItems> recentSearchResult, @NotNull EGResult<? extends List<? extends LaunchDataItem>> propertyUnintendedResult, @NotNull List<? extends LaunchDataItem> carUnintendedSection, @NotNull List<? extends LaunchDataItem> flightUnintendedSection, LaunchDataItem directWordDataItem) {
        Intrinsics.checkNotNullParameter(pullRefreshMessageDataItem, "pullRefreshMessageDataItem");
        Intrinsics.checkNotNullParameter(couponBannerResult, "couponBannerResult");
        Intrinsics.checkNotNullParameter(travelGuide, "travelGuide");
        Intrinsics.checkNotNullParameter(lxUnintendedResult, "lxUnintendedResult");
        Intrinsics.checkNotNullParameter(recentSearchResult, "recentSearchResult");
        Intrinsics.checkNotNullParameter(propertyUnintendedResult, "propertyUnintendedResult");
        Intrinsics.checkNotNullParameter(carUnintendedSection, "carUnintendedSection");
        Intrinsics.checkNotNullParameter(flightUnintendedSection, "flightUnintendedSection");
        if (isAnyLoadingAndEmpty(lxUnintendedResult, recentSearchResult, propertyUnintendedResult)) {
            return new EGResult.Loading(null);
        }
        if (isAllErrorAndEmpty(travelGuide, lxUnintendedResult, recentSearchResult, propertyUnintendedResult)) {
            return new EGResult.Error(null, getErrorThrowable(C41063f.m123530q(travelGuide, lxUnintendedResult, recentSearchResult, propertyUnintendedResult)));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(pullRefreshMessageDataItem);
        List<? extends LaunchDataItem> data = couponBannerResult.getData();
        if (data != null) {
            arrayList.addAll(data);
        }
        TripOverviewRecentSearchItems data2 = recentSearchResult.getData();
        if (data2 == null) {
            data2 = TripOverviewRecentSearchItems.INSTANCE.getEMPTY();
        }
        RecentSearchSection.LX lxSection = data2.getLxSection();
        List<LaunchDataItem> filterOutIntendedFromUnintended = getFilterOutIntendedFromUnintended(lxSection != null ? lxSection.getItems() : null, lxUnintendedResult.getData());
        RecentSearchSection.Property propertySection = data2.getPropertySection();
        addPropertySection(data2, getFilterOutIntendedFromUnintended(propertySection != null ? propertySection.getItems() : null, propertyUnintendedResult.getData()), arrayList);
        if (hotelXSellDataItem != null) {
            arrayList.add(hotelXSellDataItem);
        }
        addFlightSection(data2, flightUnintendedSection, arrayList);
        addLXSection(data2, filterOutIntendedFromUnintended, arrayList);
        addCarSection(data2, carUnintendedSection, arrayList);
        List<? extends LaunchDataItem> data3 = travelGuide.getData();
        if (data3 != null) {
            arrayList.addAll(data3);
        }
        CollectionsExtKt.addIfNonNull(arrayList, directWordDataItem);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            trackEvent((LaunchDataItem) it.next(), arrayList2);
        }
        this.tripPlanningFoldersTracking.trackModulesLoaded(arrayList2);
        return new EGResult.Success(arrayList);
    }
}
