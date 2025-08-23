package com.expedia.bookings.car.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.map.CarsMapSharedViewModelImpl;
import com.expedia.cars.network.detail.CarDetailNetworkSource;
import com.expedia.cars.network.detail.CarDetailNetworkSourceImpl;
import com.expedia.cars.network.detail.CarDetailRepository;
import com.expedia.cars.network.detail.CarDetailRepositoryImpl;
import com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSource;
import com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl;
import com.expedia.cars.network.dropoffselection.CarDropOffSearchRepository;
import com.expedia.cars.network.dropoffselection.CarDropOffSearchRepositoryImpl;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTrackingImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsViewModelModule.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH'¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/car/dagger/CarsViewModelModule;", "", "<init>", "()V", "provideCarDropOffSearchRepository", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchRepository;", "carDropOffSearchNetworkSourceImpl", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchRepositoryImpl;", "provideCarDropOffNetworkDataSource", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchNetworkSource;", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchNetworkSourceImpl;", "provideCarDetailRepository", "Lcom/expedia/cars/network/detail/CarDetailRepository;", "carDetailRepositoryImpl", "Lcom/expedia/cars/network/detail/CarDetailRepositoryImpl;", "provideCarDetailNetworkDataSource", "Lcom/expedia/cars/network/detail/CarDetailNetworkSource;", "carDetailNetworkSourceImpl", "Lcom/expedia/cars/network/detail/CarDetailNetworkSourceImpl;", "provideCarsSortAndFilterTracking", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "carsSortAndFilterTrackingImpl", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTrackingImpl;", "provideCarMapSharedViewModel", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModelImpl", "Lcom/expedia/cars/map/CarsMapSharedViewModelImpl;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class CarsViewModelModule {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CarsViewModelModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/car/dagger/CarsViewModelModule$Companion;", "", "<init>", "()V", "providePageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PageUsableData providePageUsableData() {
            return new PageUsableData();
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract CarDetailNetworkSource provideCarDetailNetworkDataSource(@NotNull CarDetailNetworkSourceImpl carDetailNetworkSourceImpl);

    @NotNull
    public abstract CarDetailRepository provideCarDetailRepository(@NotNull CarDetailRepositoryImpl carDetailRepositoryImpl);

    @NotNull
    public abstract CarDropOffSearchNetworkSource provideCarDropOffNetworkDataSource(@NotNull CarDropOffSearchNetworkSourceImpl carDropOffSearchNetworkSourceImpl);

    @NotNull
    public abstract CarDropOffSearchRepository provideCarDropOffSearchRepository(@NotNull CarDropOffSearchRepositoryImpl carDropOffSearchNetworkSourceImpl);

    @NotNull
    public abstract CarMapSharedViewModel provideCarMapSharedViewModel(@NotNull CarsMapSharedViewModelImpl carsMapSharedViewModelImpl);

    @NotNull
    public abstract CarsSortAndFilterTracking provideCarsSortAndFilterTracking(@NotNull CarsSortAndFilterTrackingImpl carsSortAndFilterTrackingImpl);
}
