package com.expedia.bookings.data;

import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/TNSRegisterUserDeviceFlightsRequestBody;", "", "courier", "Lcom/expedia/bookings/data/Courier;", "flights", "", "Lcom/expedia/bookings/data/TNSFlight;", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/data/TNSUser;", "<init>", "(Lcom/expedia/bookings/data/Courier;Ljava/util/List;Lcom/expedia/bookings/data/TNSUser;)V", "getCourier", "()Lcom/expedia/bookings/data/Courier;", "getFlights", "()Ljava/util/List;", "getUser", "()Lcom/expedia/bookings/data/TNSUser;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TNSRegisterUserDeviceFlightsRequestBody {

    @NotNull
    private final Courier courier;

    @NotNull
    private final List<TNSFlight> flights;

    @NotNull
    private final TNSUser user;

    public TNSRegisterUserDeviceFlightsRequestBody(@NotNull Courier courier, @NotNull List<TNSFlight> flights, @NotNull TNSUser user) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(user, "user");
        this.courier = courier;
        this.flights = flights;
        this.user = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TNSRegisterUserDeviceFlightsRequestBody copy$default(TNSRegisterUserDeviceFlightsRequestBody tNSRegisterUserDeviceFlightsRequestBody, Courier courier, List list, TNSUser tNSUser, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            courier = tNSRegisterUserDeviceFlightsRequestBody.courier;
        }
        if ((i14 & 2) != 0) {
            list = tNSRegisterUserDeviceFlightsRequestBody.flights;
        }
        if ((i14 & 4) != 0) {
            tNSUser = tNSRegisterUserDeviceFlightsRequestBody.user;
        }
        return tNSRegisterUserDeviceFlightsRequestBody.copy(courier, list, tNSUser);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Courier getCourier() {
        return this.courier;
    }

    @NotNull
    public final List<TNSFlight> component2() {
        return this.flights;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final TNSUser getUser() {
        return this.user;
    }

    @NotNull
    public final TNSRegisterUserDeviceFlightsRequestBody copy(@NotNull Courier courier, @NotNull List<TNSFlight> flights, @NotNull TNSUser user) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(user, "user");
        return new TNSRegisterUserDeviceFlightsRequestBody(courier, flights, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNSRegisterUserDeviceFlightsRequestBody)) {
            return false;
        }
        TNSRegisterUserDeviceFlightsRequestBody tNSRegisterUserDeviceFlightsRequestBody = (TNSRegisterUserDeviceFlightsRequestBody) other;
        return Intrinsics.m123810e(this.courier, tNSRegisterUserDeviceFlightsRequestBody.courier) && Intrinsics.m123810e(this.flights, tNSRegisterUserDeviceFlightsRequestBody.flights) && Intrinsics.m123810e(this.user, tNSRegisterUserDeviceFlightsRequestBody.user);
    }

    @NotNull
    public final Courier getCourier() {
        return this.courier;
    }

    @NotNull
    public final List<TNSFlight> getFlights() {
        return this.flights;
    }

    @NotNull
    public final TNSUser getUser() {
        return this.user;
    }

    public int hashCode() {
        return (((this.courier.hashCode() * 31) + this.flights.hashCode()) * 31) + this.user.hashCode();
    }

    @NotNull
    public String toString() {
        return "TNSRegisterUserDeviceFlightsRequestBody(courier=" + this.courier + ", flights=" + this.flights + ", user=" + this.user + ")";
    }
}
