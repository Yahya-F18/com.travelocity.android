package com.expedia.packages.cars.results.helpers;

import com.expedia.bookings.data.packages.CarRentalDateTime;
import com.expedia.bookings.data.packages.CarRentalLocation;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.DateTimeInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCarResultsHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "Lmd0/ak2;", "toPackageType", "(Ljava/lang/String;)Lmd0/ak2;", "Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "Ljava/time/LocalDateTime;", "toLocalDateTime", "(Lcom/expedia/bookings/data/packages/CarRentalDateTime;)Ljava/time/LocalDateTime;", "Lcom/expedia/bookings/data/packages/CarRentalLocation;", "Lmd0/vx;", "toCarRentalLocationInput", "(Lcom/expedia/bookings/data/packages/CarRentalLocation;)Lmd0/vx;", "Lmd0/oc0;", "toDateTimeInput", "(Lcom/expedia/bookings/data/packages/CarRentalDateTime;)Lmd0/oc0;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesCarResultsHelperKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CarRentalLocationInput toCarRentalLocationInput(CarRentalLocation carRentalLocation) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new CarRentalLocationInput(companion.m146519c(carRentalLocation.getAirportCode()), null, companion.m146519c(carRentalLocation.isExactLocationSearch()), null, companion.m146519c(carRentalLocation.getRegionId()), companion.m146519c(carRentalLocation.getSearchTerm()), 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeInput toDateTimeInput(CarRentalDateTime carRentalDateTime) {
        int year = carRentalDateTime.getYear();
        return new DateTimeInput(carRentalDateTime.getDay(), carRentalDateTime.getHour(), carRentalDateTime.getMinute(), carRentalDateTime.getMonth(), carRentalDateTime.getSecond(), year);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDateTime toLocalDateTime(CarRentalDateTime carRentalDateTime) {
        return LocalDateTime.of(carRentalDateTime.getYear(), carRentalDateTime.getMonth(), carRentalDateTime.getDay(), carRentalDateTime.getHour(), carRentalDateTime.getMinute(), carRentalDateTime.getSecond());
    }

    public static final ak2 toPackageType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return ak2.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
