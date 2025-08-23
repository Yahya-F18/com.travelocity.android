package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITravelerSelector.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIRoomsTravelerSelector;", "Lcom/expedia/bookings/data/sdui/element/SDUITravelerSelector;", "maxRoomCount", "", "travelerSelectorInputConfig", "Lcom/expedia/bookings/data/sdui/element/SDUITravelerSelectorInputConfig;", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/data/sdui/element/SDUIRoom;", "tooManyTravelersErrorMessage", "", "invalidChildAgesErrorMessage", "<init>", "(ILcom/expedia/bookings/data/sdui/element/SDUITravelerSelectorInputConfig;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getMaxRoomCount", "()I", "getTravelerSelectorInputConfig", "()Lcom/expedia/bookings/data/sdui/element/SDUITravelerSelectorInputConfig;", "getRooms", "()Ljava/util/List;", "getTooManyTravelersErrorMessage", "()Ljava/lang/String;", "getInvalidChildAgesErrorMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIRoomsTravelerSelector extends SDUITravelerSelector {
    private final String invalidChildAgesErrorMessage;
    private final int maxRoomCount;

    @NotNull
    private final List<SDUIRoom> rooms;
    private final String tooManyTravelersErrorMessage;

    @NotNull
    private final SDUITravelerSelectorInputConfig travelerSelectorInputConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIRoomsTravelerSelector(int i14, @NotNull SDUITravelerSelectorInputConfig travelerSelectorInputConfig, @NotNull List<SDUIRoom> rooms, String str, String str2) {
        super(null);
        Intrinsics.checkNotNullParameter(travelerSelectorInputConfig, "travelerSelectorInputConfig");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.maxRoomCount = i14;
        this.travelerSelectorInputConfig = travelerSelectorInputConfig;
        this.rooms = rooms;
        this.tooManyTravelersErrorMessage = str;
        this.invalidChildAgesErrorMessage = str2;
    }

    public static /* synthetic */ SDUIRoomsTravelerSelector copy$default(SDUIRoomsTravelerSelector sDUIRoomsTravelerSelector, int i14, SDUITravelerSelectorInputConfig sDUITravelerSelectorInputConfig, List list, String str, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = sDUIRoomsTravelerSelector.maxRoomCount;
        }
        if ((i15 & 2) != 0) {
            sDUITravelerSelectorInputConfig = sDUIRoomsTravelerSelector.travelerSelectorInputConfig;
        }
        if ((i15 & 4) != 0) {
            list = sDUIRoomsTravelerSelector.rooms;
        }
        if ((i15 & 8) != 0) {
            str = sDUIRoomsTravelerSelector.tooManyTravelersErrorMessage;
        }
        if ((i15 & 16) != 0) {
            str2 = sDUIRoomsTravelerSelector.invalidChildAgesErrorMessage;
        }
        String str3 = str2;
        List list2 = list;
        return sDUIRoomsTravelerSelector.copy(i14, sDUITravelerSelectorInputConfig, list2, str, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMaxRoomCount() {
        return this.maxRoomCount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITravelerSelectorInputConfig getTravelerSelectorInputConfig() {
        return this.travelerSelectorInputConfig;
    }

    @NotNull
    public final List<SDUIRoom> component3() {
        return this.rooms;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTooManyTravelersErrorMessage() {
        return this.tooManyTravelersErrorMessage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInvalidChildAgesErrorMessage() {
        return this.invalidChildAgesErrorMessage;
    }

    @NotNull
    public final SDUIRoomsTravelerSelector copy(int maxRoomCount, @NotNull SDUITravelerSelectorInputConfig travelerSelectorInputConfig, @NotNull List<SDUIRoom> rooms, String tooManyTravelersErrorMessage, String invalidChildAgesErrorMessage) {
        Intrinsics.checkNotNullParameter(travelerSelectorInputConfig, "travelerSelectorInputConfig");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new SDUIRoomsTravelerSelector(maxRoomCount, travelerSelectorInputConfig, rooms, tooManyTravelersErrorMessage, invalidChildAgesErrorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIRoomsTravelerSelector)) {
            return false;
        }
        SDUIRoomsTravelerSelector sDUIRoomsTravelerSelector = (SDUIRoomsTravelerSelector) other;
        return this.maxRoomCount == sDUIRoomsTravelerSelector.maxRoomCount && Intrinsics.m123810e(this.travelerSelectorInputConfig, sDUIRoomsTravelerSelector.travelerSelectorInputConfig) && Intrinsics.m123810e(this.rooms, sDUIRoomsTravelerSelector.rooms) && Intrinsics.m123810e(this.tooManyTravelersErrorMessage, sDUIRoomsTravelerSelector.tooManyTravelersErrorMessage) && Intrinsics.m123810e(this.invalidChildAgesErrorMessage, sDUIRoomsTravelerSelector.invalidChildAgesErrorMessage);
    }

    public final String getInvalidChildAgesErrorMessage() {
        return this.invalidChildAgesErrorMessage;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUITravelerSelector
    public int getMaxRoomCount() {
        return this.maxRoomCount;
    }

    @NotNull
    public final List<SDUIRoom> getRooms() {
        return this.rooms;
    }

    public final String getTooManyTravelersErrorMessage() {
        return this.tooManyTravelersErrorMessage;
    }

    @NotNull
    public final SDUITravelerSelectorInputConfig getTravelerSelectorInputConfig() {
        return this.travelerSelectorInputConfig;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.maxRoomCount) * 31) + this.travelerSelectorInputConfig.hashCode()) * 31) + this.rooms.hashCode()) * 31;
        String str = this.tooManyTravelersErrorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.invalidChildAgesErrorMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIRoomsTravelerSelector(maxRoomCount=" + this.maxRoomCount + ", travelerSelectorInputConfig=" + this.travelerSelectorInputConfig + ", rooms=" + this.rooms + ", tooManyTravelersErrorMessage=" + this.tooManyTravelersErrorMessage + ", invalidChildAgesErrorMessage=" + this.invalidChildAgesErrorMessage + ")";
    }
}
