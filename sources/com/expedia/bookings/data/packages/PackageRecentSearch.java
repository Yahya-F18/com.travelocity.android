package com.expedia.bookings.data.packages;

import com.expedia.bookings.data.flights.RecentSearch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageRecentSearch.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageRecentSearch;", "Lcom/expedia/bookings/data/flights/RecentSearch;", "sourceAirportCode", "", "destinationAirportCode", "sourceSuggestion", "", "destinationSuggestion", "startDate", "endDate", "flightClass", "dateSearchedOn", "", "adultTravelerCount", "", "childTraveler", "isInfantInLap", "", "isRoundTrip", "multiRoomAdults", "multiRoomChildren", "packageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMultiRoomAdults", "()Ljava/lang/String;", "getMultiRoomChildren", "getPackageType", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageRecentSearch extends RecentSearch {
    public static final int $stable = 0;

    @NotNull
    private final String multiRoomAdults;

    @NotNull
    private final String multiRoomChildren;

    @NotNull
    private final String packageType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageRecentSearch(@NotNull String sourceAirportCode, @NotNull String destinationAirportCode, @NotNull byte[] sourceSuggestion, @NotNull byte[] destinationSuggestion, @NotNull String startDate, @NotNull String endDate, @NotNull String flightClass, long j14, int i14, @NotNull String childTraveler, boolean z14, boolean z15, @NotNull String multiRoomAdults, @NotNull String multiRoomChildren, @NotNull String packageType) {
        super(sourceAirportCode, destinationAirportCode, sourceSuggestion, destinationSuggestion, startDate, endDate, flightClass, j14, i14, childTraveler, z14, z15);
        Intrinsics.checkNotNullParameter(sourceAirportCode, "sourceAirportCode");
        Intrinsics.checkNotNullParameter(destinationAirportCode, "destinationAirportCode");
        Intrinsics.checkNotNullParameter(sourceSuggestion, "sourceSuggestion");
        Intrinsics.checkNotNullParameter(destinationSuggestion, "destinationSuggestion");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(flightClass, "flightClass");
        Intrinsics.checkNotNullParameter(childTraveler, "childTraveler");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.multiRoomAdults = multiRoomAdults;
        this.multiRoomChildren = multiRoomChildren;
        this.packageType = packageType;
    }

    @NotNull
    public final String getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final String getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    @NotNull
    public final String getPackageType() {
        return this.packageType;
    }
}
