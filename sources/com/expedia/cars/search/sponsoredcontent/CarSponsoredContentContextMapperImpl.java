package com.expedia.cars.search.sponsoredcontent;

import com.expedia.cars.data.CarSearchParamsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.SponsoredContentContextInput;
import md0.SponsoredContentTargetingInput;
import md0.wl3;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CarSponsoredContentContextMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentContextMapperImpl;", "Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentContextMapper;", "<init>", "()V", "Lcom/expedia/cars/data/CarSearchParamsData;", "carSearchParamsData", "Lmd0/sl3;", "toSponsoredContentContext", "(Lcom/expedia/cars/data/CarSearchParamsData;)Lmd0/sl3;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSponsoredContentContextMapperImpl implements CarSponsoredContentContextMapper {
    public static final int $stable = 0;

    @Override // com.expedia.cars.search.sponsoredcontent.CarSponsoredContentContextMapper
    @NotNull
    public SponsoredContentContextInput toSponsoredContentContext(@NotNull CarSearchParamsData carSearchParamsData) {
        Intrinsics.checkNotNullParameter(carSearchParamsData, "carSearchParamsData");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(carSearchParamsData.getPickUpLocationId());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(carSearchParamsData.getDropOffLocationId());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(wl3.f205495g);
        LocalDate pickUpDate = carSearchParamsData.getPickUpDate();
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(new DateInput(pickUpDate.getDayOfMonth(), pickUpDate.getMonthOfYear(), pickUpDate.getYear()));
        LocalDate dropOffDate = carSearchParamsData.getDropOffDate();
        return new SponsoredContentContextInput("App.Car-Search.native", "INT", companion.m146518b(new SponsoredContentTargetingInput(companion.m146519c(1), null, companion.m146519c(new DateInput(dropOffDate.getDayOfMonth(), dropOffDate.getMonthOfYear(), dropOffDate.getYear())), abstractC46506w0M146519c4, abstractC46506w0M146519c2, companion.m146519c(1), abstractC46506w0M146519c3, abstractC46506w0M146519c, 2, null)), null, 8, null);
    }
}
