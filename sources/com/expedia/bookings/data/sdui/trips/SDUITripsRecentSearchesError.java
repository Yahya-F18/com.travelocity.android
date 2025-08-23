package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.element.SDUIEmptyState;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsRecentSearches.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesError;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "title", "", GrowthMobileProviderImpl.MESSAGE, "Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "()Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsRecentSearchesError implements SDUITripsRecentSearches {

    @NotNull
    private final SDUIEmptyState message;
    private final String title;

    public SDUITripsRecentSearchesError(String str, @NotNull SDUIEmptyState message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.title = str;
        this.message = message;
    }

    public static /* synthetic */ SDUITripsRecentSearchesError copy$default(SDUITripsRecentSearchesError sDUITripsRecentSearchesError, String str, SDUIEmptyState sDUIEmptyState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsRecentSearchesError.title;
        }
        if ((i14 & 2) != 0) {
            sDUIEmptyState = sDUITripsRecentSearchesError.message;
        }
        return sDUITripsRecentSearchesError.copy(str, sDUIEmptyState);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIEmptyState getMessage() {
        return this.message;
    }

    @NotNull
    public final SDUITripsRecentSearchesError copy(String title, @NotNull SDUIEmptyState message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new SDUITripsRecentSearchesError(title, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsRecentSearchesError)) {
            return false;
        }
        SDUITripsRecentSearchesError sDUITripsRecentSearchesError = (SDUITripsRecentSearchesError) other;
        return Intrinsics.m123810e(this.title, sDUITripsRecentSearchesError.title) && Intrinsics.m123810e(this.message, sDUITripsRecentSearchesError.message);
    }

    @NotNull
    public final SDUIEmptyState getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsRecentSearchesError(title=" + this.title + ", message=" + this.message + ")";
    }
}
