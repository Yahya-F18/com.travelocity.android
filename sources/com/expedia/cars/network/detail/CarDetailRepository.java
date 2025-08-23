package com.expedia.cars.network.detail;

import aw3.InterfaceC5604i;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.domain.CarDetailsUseCase;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetailRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/network/detail/CarDetailRepository;", "", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "Lcom/expedia/cars/data/details/CarDetails;", "carDetails", "(Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;)Law3/i;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarDetailRepository {
    @NotNull
    InterfaceC5604i<ServerResponse<CarDetails>> carDetails(@NotNull CarDetailsUseCase.CarDetailsRequest params);
}
