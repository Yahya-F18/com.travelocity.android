package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.CarLocation;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinProduct;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleProvider;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getTitleIfApplicable", "", "product", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "getCarProductTitle", "car", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductTitleProvider {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public ProductTitleProvider(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final String getCarProductTitle(ItinCar car) {
        String cityName;
        CarLocation pickupLocation = car.getPickupLocation();
        if (pickupLocation == null || (cityName = pickupLocation.getCityName()) == null) {
            return null;
        }
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_car_confirmation_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", cityName)));
    }

    public final String getTitleIfApplicable(@NotNull ItinProduct product) {
        Intrinsics.checkNotNullParameter(product, "product");
        if (product instanceof ItinCar) {
            return getCarProductTitle((ItinCar) product);
        }
        return null;
    }
}
