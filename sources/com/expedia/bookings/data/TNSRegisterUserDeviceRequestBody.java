package com.expedia.bookings.data;

import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/TNSRegisterUserDeviceRequestBody;", "", "courier", "Lcom/expedia/bookings/data/Courier;", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/data/TNSUser;", "<init>", "(Lcom/expedia/bookings/data/Courier;Lcom/expedia/bookings/data/TNSUser;)V", "getCourier", "()Lcom/expedia/bookings/data/Courier;", "getUser", "()Lcom/expedia/bookings/data/TNSUser;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TNSRegisterUserDeviceRequestBody {

    @NotNull
    private final Courier courier;

    @NotNull
    private final TNSUser user;

    public TNSRegisterUserDeviceRequestBody(@NotNull Courier courier, @NotNull TNSUser user) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        Intrinsics.checkNotNullParameter(user, "user");
        this.courier = courier;
        this.user = user;
    }

    public static /* synthetic */ TNSRegisterUserDeviceRequestBody copy$default(TNSRegisterUserDeviceRequestBody tNSRegisterUserDeviceRequestBody, Courier courier, TNSUser tNSUser, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            courier = tNSRegisterUserDeviceRequestBody.courier;
        }
        if ((i14 & 2) != 0) {
            tNSUser = tNSRegisterUserDeviceRequestBody.user;
        }
        return tNSRegisterUserDeviceRequestBody.copy(courier, tNSUser);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Courier getCourier() {
        return this.courier;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TNSUser getUser() {
        return this.user;
    }

    @NotNull
    public final TNSRegisterUserDeviceRequestBody copy(@NotNull Courier courier, @NotNull TNSUser user) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        Intrinsics.checkNotNullParameter(user, "user");
        return new TNSRegisterUserDeviceRequestBody(courier, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNSRegisterUserDeviceRequestBody)) {
            return false;
        }
        TNSRegisterUserDeviceRequestBody tNSRegisterUserDeviceRequestBody = (TNSRegisterUserDeviceRequestBody) other;
        return Intrinsics.m123810e(this.courier, tNSRegisterUserDeviceRequestBody.courier) && Intrinsics.m123810e(this.user, tNSRegisterUserDeviceRequestBody.user);
    }

    @NotNull
    public final Courier getCourier() {
        return this.courier;
    }

    @NotNull
    public final TNSUser getUser() {
        return this.user;
    }

    public int hashCode() {
        return (this.courier.hashCode() * 31) + this.user.hashCode();
    }

    @NotNull
    public String toString() {
        return "TNSRegisterUserDeviceRequestBody(courier=" + this.courier + ", user=" + this.user + ")";
    }
}
