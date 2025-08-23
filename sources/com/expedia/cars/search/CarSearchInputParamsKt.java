package com.expedia.cars.search;

import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.CarRentalLocationInput;
import md0.CoordinatesInput;
import md0.DateTimeInput;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CarSearchInputParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/data/CarSearchParamsData;", "carSearchDataParams", "Lmd0/wv2;", "getPrimarySearchCriteria", "(Lcom/expedia/cars/data/CarSearchParamsData;)Lmd0/wv2;", "paramsData", "", "pointsApplied", "isSalesUnlocked", "Lmd0/ge3;", "getSecondarySearchCriteria", "(Lcom/expedia/cars/data/CarSearchParamsData;Ljava/lang/Boolean;Z)Lmd0/ge3;", "Lcom/google/android/gms/maps/model/LatLng;", "Lma/w0;", "Lmd0/m50;", "toCoOrdinateInput", "(Lcom/google/android/gms/maps/model/LatLng;)Lma/w0;", "criteria", "toPrimaryParams", "(Lcom/expedia/cars/data/CarSearchParamsData;Lmd0/wv2;)Lcom/expedia/cars/data/CarSearchParamsData;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSearchInputParamsKt {
    @NotNull
    public static final PrimaryCarCriteriaInput getPrimarySearchCriteria(@NotNull CarSearchParamsData carSearchDataParams) {
        CarRentalLocationInput c51189vx;
        Intrinsics.checkNotNullParameter(carSearchDataParams, "carSearchDataParams");
        DateTimeInput oc0Var = new DateTimeInput(carSearchDataParams.getPickUpDate().getDayOfMonth(), carSearchDataParams.localStartTime().getHourOfDay(), carSearchDataParams.localStartTime().getMinuteOfHour(), carSearchDataParams.getPickUpDate().getMonthOfYear(), carSearchDataParams.localStartTime().getSecondOfMinute(), carSearchDataParams.getPickUpDate().getYear());
        DateTimeInput oc0Var2 = new DateTimeInput(carSearchDataParams.getDropOffDate().getDayOfMonth(), carSearchDataParams.localEndTime().getHourOfDay(), carSearchDataParams.localEndTime().getMinuteOfHour(), carSearchDataParams.getDropOffDate().getMonthOfYear(), carSearchDataParams.localEndTime().getSecondOfMinute(), carSearchDataParams.getDropOffDate().getYear());
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present cVarM146518b = bVar.m146518b(carSearchDataParams.getPickUpLocation());
        CarRentalLocationInput c51189vx2 = new CarRentalLocationInput(null, (carSearchDataParams.getPickUpLocation() == null && carSearchDataParams.getPickUpLocationId() == null) ? toCoOrdinateInput(carSearchDataParams.getPickUpLatLng()) : bVar.m146517a(), null, null, bVar.m146518b(carSearchDataParams.getPickUpLocationId()), cVarM146518b, 13, null);
        if (carSearchDataParams.isDropOffLocationSame()) {
            c51189vx = null;
        } else {
            AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(carSearchDataParams.getDropOffLocation());
            c51189vx = new CarRentalLocationInput(null, (carSearchDataParams.getDropOffLocation() == null && carSearchDataParams.getDropOffLocationId() == null) ? toCoOrdinateInput(carSearchDataParams.getDropOffLatLng()) : bVar.m146517a(), null, null, bVar.m146519c(carSearchDataParams.getDropOffLocationId()), abstractC46506w0M146519c, 13, null);
        }
        return new PrimaryCarCriteriaInput(oc0Var2, bVar.m146519c(c51189vx), oc0Var, c51189vx2);
    }

    @NotNull
    public static final ShoppingSearchCriteriaInput getSecondarySearchCriteria(CarSearchParamsData carSearchParamsData, Boolean bool, boolean z14) {
        List<SelectedValueInput> defaultSelectedValues;
        List list = null;
        String driverAge = carSearchParamsData != null ? carSearchParamsData.getDriverAge() : null;
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(C41062e.m123518e(new BooleanValueInput(ShoppingSearchCriteria.SALES_UNLOCKED_KEY, z14)));
        if (carSearchParamsData != null && (defaultSelectedValues = carSearchParamsData.getDefaultSelectedValues()) != null) {
            List listW0 = CollectionsKt.m123320W0(defaultSelectedValues, new SelectedValueInput("useRewards", Intrinsics.m123810e(bool, Boolean.FALSE) ? ShoppingSearchCriteria.NOT_APPLY_REWARD_VALUE : ShoppingSearchCriteria.APPLY_REWARD_VALUE));
            if (listW0 != null) {
                if (driverAge != null) {
                    listW0 = CollectionsKt.m123320W0(listW0, new SelectedValueInput("age", driverAge));
                }
                list = listW0;
            }
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, null, null, null, bVar.m146519c(list), 14, null);
    }

    public static /* synthetic */ ShoppingSearchCriteriaInput getSecondarySearchCriteria$default(CarSearchParamsData carSearchParamsData, Boolean bool, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carSearchParamsData = null;
        }
        if ((i14 & 2) != 0) {
            bool = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return getSecondarySearchCriteria(carSearchParamsData, bool, z14);
    }

    @NotNull
    public static final AbstractC46506w0<CoordinatesInput> toCoOrdinateInput(LatLng latLng) {
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M146519c;
        return (latLng == null || (abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(new CoordinatesInput(latLng.latitude, latLng.longitude))) == null) ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0M146519c;
    }

    @NotNull
    public static final CarSearchParamsData toPrimaryParams(@NotNull CarSearchParamsData carSearchParamsData, @NotNull PrimaryCarCriteriaInput criteria) {
        AbstractC46506w0<String> abstractC46506w0M161441g;
        AbstractC46506w0<String> abstractC46506w0M161440f;
        Intrinsics.checkNotNullParameter(carSearchParamsData, "<this>");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        String strM146515a = criteria.getPickUpLocation().m161440f().m146515a();
        String strM146515a2 = criteria.getPickUpLocation().m161441g().m146515a();
        CarRentalLocationInput c51189vxM146515a = criteria.m161941d().m146515a();
        String strM146515a3 = null;
        String strM146515a4 = (c51189vxM146515a == null || (abstractC46506w0M161440f = c51189vxM146515a.m161440f()) == null) ? null : abstractC46506w0M161440f.m146515a();
        CarRentalLocationInput c51189vxM146515a2 = criteria.m161941d().m146515a();
        if (c51189vxM146515a2 != null && (abstractC46506w0M161441g = c51189vxM146515a2.m161441g()) != null) {
            strM146515a3 = abstractC46506w0M161441g.m146515a();
        }
        return CarSearchParamsData.copy$default(carSearchParamsData, strM146515a, strM146515a2, strM146515a4, strM146515a3, new LocalDate(criteria.getPickUpDateTime().getYear(), criteria.getPickUpDateTime().getMonth(), criteria.getPickUpDateTime().getDay()), new LocalDate(criteria.getDropOffDateTime().getYear(), criteria.getDropOffDateTime().getMonth(), criteria.getDropOffDateTime().getDay()), null, null, null, null, null, null, null, null, null, null, null, null, 262080, null);
    }
}
