package com.expedia.hotels.infosite.details.map;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.tracking.HotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: HotelMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/map/HotelMapViewModel;", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "searchSuggestionRepository", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "<init>", "(Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "trackPOIAddedOnHISMap", "", "count", "", "trackClearHISMapPOIS", "trackPOIDetailError", "errorReason", "", "trackSearchLandMarkClickedOnHIS", "trackSearchLandMarkClickedOnHISMap", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelMapViewModel extends BaseHotelMapViewModel {
    public static final int $stable = 8;

    @NotNull
    private final HotelTracking hotelTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelMapViewModel(@NotNull HotelTracking hotelTracking, @NotNull StringSource stringSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull FetchResources fetchResources, @NotNull IPOSInfoProvider posInfoProvider, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull TnLEvaluator tnlEvaluator, @NotNull DeviceTypeProvider deviceTypeProvider) {
        super(stringSource, pointOfSaleSource, fetchResources, posInfoProvider, searchSuggestionRepository, productFlavourFeatureConfig, tnlEvaluator, deviceTypeProvider);
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.hotelTracking = hotelTracking;
        getHotelNameSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.map.HotelMapViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                HotelMapViewModel.this.setNewHotel(true);
            }
        });
    }

    @Override // com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel
    public void trackClearHISMapPOIS() {
        this.hotelTracking.trackClearHISMapPOIS();
    }

    @Override // com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel
    public void trackPOIAddedOnHISMap(int count) {
        this.hotelTracking.trackPOIAddedOnHISMap(count);
    }

    @Override // com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel
    public void trackPOIDetailError(@NotNull String errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        this.hotelTracking.trackPOIDetailError(errorReason);
    }

    @Override // com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel
    public void trackSearchLandMarkClickedOnHIS() {
        this.hotelTracking.trackSearchLandMarkClickedOnHIS();
    }

    @Override // com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel
    public void trackSearchLandMarkClickedOnHISMap() {
        this.hotelTracking.trackSearchLandMarkClickedOnHISMap();
    }
}
