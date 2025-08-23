package com.expedia.bookings.itin.utils.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GuestItinInfo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/data/GuestItinInfo;", "", "siteId", "", "email", "", "itineraryNumber", "isAdded", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getSiteId", "()I", "getEmail", "()Ljava/lang/String;", "getItineraryNumber", "()Z", "setAdded", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GuestItinInfo {
    public static final int $stable = 8;

    @NotNull
    private final String email;
    private boolean isAdded;

    @NotNull
    private final String itineraryNumber;
    private final int siteId;

    public GuestItinInfo(int i14, @NotNull String email, @NotNull String itineraryNumber, boolean z14) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        this.siteId = i14;
        this.email = email;
        this.itineraryNumber = itineraryNumber;
        this.isAdded = z14;
    }

    public static /* synthetic */ GuestItinInfo copy$default(GuestItinInfo guestItinInfo, int i14, String str, String str2, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = guestItinInfo.siteId;
        }
        if ((i15 & 2) != 0) {
            str = guestItinInfo.email;
        }
        if ((i15 & 4) != 0) {
            str2 = guestItinInfo.itineraryNumber;
        }
        if ((i15 & 8) != 0) {
            z14 = guestItinInfo.isAdded;
        }
        return guestItinInfo.copy(i14, str, str2, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsAdded() {
        return this.isAdded;
    }

    @NotNull
    public final GuestItinInfo copy(int siteId, @NotNull String email, @NotNull String itineraryNumber, boolean isAdded) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        return new GuestItinInfo(siteId, email, itineraryNumber, isAdded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestItinInfo)) {
            return false;
        }
        GuestItinInfo guestItinInfo = (GuestItinInfo) other;
        return this.siteId == guestItinInfo.siteId && Intrinsics.m123810e(this.email, guestItinInfo.email) && Intrinsics.m123810e(this.itineraryNumber, guestItinInfo.itineraryNumber) && this.isAdded == guestItinInfo.isAdded;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    public final int getSiteId() {
        return this.siteId;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.siteId) * 31) + this.email.hashCode()) * 31) + this.itineraryNumber.hashCode()) * 31) + Boolean.hashCode(this.isAdded);
    }

    public final boolean isAdded() {
        return this.isAdded;
    }

    public final void setAdded(boolean z14) {
        this.isAdded = z14;
    }

    @NotNull
    public String toString() {
        return "GuestItinInfo(siteId=" + this.siteId + ", email=" + this.email + ", itineraryNumber=" + this.itineraryNumber + ", isAdded=" + this.isAdded + ")";
    }

    public /* synthetic */ GuestItinInfo(int i14, String str, String str2, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, str2, (i15 & 8) != 0 ? false : z14);
    }
}
