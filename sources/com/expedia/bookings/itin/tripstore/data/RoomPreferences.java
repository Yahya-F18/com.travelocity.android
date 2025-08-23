package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/RoomPreferences;", "", "primaryOccupant", "Lcom/expedia/bookings/itin/tripstore/data/Traveler;", "occupantSelectedRoomOptions", "Lcom/expedia/bookings/itin/tripstore/data/OccupantSelectedRoomOptions;", "otherOccupantInfo", "Lcom/expedia/bookings/itin/tripstore/data/OccupantInfo;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/Traveler;Lcom/expedia/bookings/itin/tripstore/data/OccupantSelectedRoomOptions;Lcom/expedia/bookings/itin/tripstore/data/OccupantInfo;)V", "getPrimaryOccupant", "()Lcom/expedia/bookings/itin/tripstore/data/Traveler;", "getOccupantSelectedRoomOptions", "()Lcom/expedia/bookings/itin/tripstore/data/OccupantSelectedRoomOptions;", "getOtherOccupantInfo", "()Lcom/expedia/bookings/itin/tripstore/data/OccupantInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RoomPreferences {
    private final OccupantSelectedRoomOptions occupantSelectedRoomOptions;
    private final OccupantInfo otherOccupantInfo;
    private final Traveler primaryOccupant;

    public RoomPreferences(Traveler traveler, OccupantSelectedRoomOptions occupantSelectedRoomOptions, OccupantInfo occupantInfo) {
        this.primaryOccupant = traveler;
        this.occupantSelectedRoomOptions = occupantSelectedRoomOptions;
        this.otherOccupantInfo = occupantInfo;
    }

    public static /* synthetic */ RoomPreferences copy$default(RoomPreferences roomPreferences, Traveler traveler, OccupantSelectedRoomOptions occupantSelectedRoomOptions, OccupantInfo occupantInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            traveler = roomPreferences.primaryOccupant;
        }
        if ((i14 & 2) != 0) {
            occupantSelectedRoomOptions = roomPreferences.occupantSelectedRoomOptions;
        }
        if ((i14 & 4) != 0) {
            occupantInfo = roomPreferences.otherOccupantInfo;
        }
        return roomPreferences.copy(traveler, occupantSelectedRoomOptions, occupantInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final Traveler getPrimaryOccupant() {
        return this.primaryOccupant;
    }

    /* renamed from: component2, reason: from getter */
    public final OccupantSelectedRoomOptions getOccupantSelectedRoomOptions() {
        return this.occupantSelectedRoomOptions;
    }

    /* renamed from: component3, reason: from getter */
    public final OccupantInfo getOtherOccupantInfo() {
        return this.otherOccupantInfo;
    }

    @NotNull
    public final RoomPreferences copy(Traveler primaryOccupant, OccupantSelectedRoomOptions occupantSelectedRoomOptions, OccupantInfo otherOccupantInfo) {
        return new RoomPreferences(primaryOccupant, occupantSelectedRoomOptions, otherOccupantInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomPreferences)) {
            return false;
        }
        RoomPreferences roomPreferences = (RoomPreferences) other;
        return Intrinsics.m123810e(this.primaryOccupant, roomPreferences.primaryOccupant) && Intrinsics.m123810e(this.occupantSelectedRoomOptions, roomPreferences.occupantSelectedRoomOptions) && Intrinsics.m123810e(this.otherOccupantInfo, roomPreferences.otherOccupantInfo);
    }

    public final OccupantSelectedRoomOptions getOccupantSelectedRoomOptions() {
        return this.occupantSelectedRoomOptions;
    }

    public final OccupantInfo getOtherOccupantInfo() {
        return this.otherOccupantInfo;
    }

    public final Traveler getPrimaryOccupant() {
        return this.primaryOccupant;
    }

    public int hashCode() {
        Traveler traveler = this.primaryOccupant;
        int iHashCode = (traveler == null ? 0 : traveler.hashCode()) * 31;
        OccupantSelectedRoomOptions occupantSelectedRoomOptions = this.occupantSelectedRoomOptions;
        int iHashCode2 = (iHashCode + (occupantSelectedRoomOptions == null ? 0 : occupantSelectedRoomOptions.hashCode())) * 31;
        OccupantInfo occupantInfo = this.otherOccupantInfo;
        return iHashCode2 + (occupantInfo != null ? occupantInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomPreferences(primaryOccupant=" + this.primaryOccupant + ", occupantSelectedRoomOptions=" + this.occupantSelectedRoomOptions + ", otherOccupantInfo=" + this.otherOccupantInfo + ")";
    }
}
