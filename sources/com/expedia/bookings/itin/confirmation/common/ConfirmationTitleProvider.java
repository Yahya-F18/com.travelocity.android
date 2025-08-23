package com.expedia.bookings.itin.confirmation.common;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.CarLocation;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfirmationTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ConfirmationTitleProvider;", "", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getTitleIfApplicable", "", "getCarProductTitle", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ConfirmationTitleProvider {
    public static final int $stable = 8;
    private final ItinConfirmationType itinConfirmationType;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final StringSource stringSource;

    public ConfirmationTitleProvider(@NotNull ItinConfirmationRepository repository, ItinConfirmationType itinConfirmationType, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.repository = repository;
        this.itinConfirmationType = itinConfirmationType;
        this.stringSource = stringSource;
    }

    private final String getCarProductTitle() {
        List<ItinCar> cars;
        ItinCar itinCar;
        CarLocation pickupLocation;
        String cityName;
        Itin itin = this.repository.getItin();
        if (itin == null || (cars = itin.getCars()) == null || (itinCar = (ItinCar) CollectionsKt.firstOrNull(cars)) == null || (pickupLocation = itinCar.getPickupLocation()) == null || (cityName = pickupLocation.getCityName()) == null) {
            return null;
        }
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_car_confirmation_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", cityName)));
    }

    public final String getTitleIfApplicable() {
        if (this.itinConfirmationType == ItinConfirmationType.CAR) {
            return getCarProductTitle();
        }
        return null;
    }
}
