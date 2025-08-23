package com.expedia.tempGraphQLDataConverters;

import com.expedia.bookings.apollographql.Property.fragment.PropertyData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyTravelAdTrackingInfo;
import p497oy.TrackingInfo;
import p755xw.PropertyNaturalKey;
import sy.HotelOfferNaturalKey;
import sy.Offer;

/* compiled from: HotelGraphQLMapper.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010*\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0012\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/tempGraphQLDataConverters/HotelGraphQLMapper;", "", "<init>", "()V", "Lsy/p3;", "Lmd0/t13;", "toApolloPropertyNaturalKeyInput", "(Lsy/p3;)Lmd0/t13;", "Lke/z;", "Lmd0/fc0;", "toDateInput", "(Lke/z;)Lmd0/fc0;", "Lxw/y2$c;", "Lmd0/u23;", "toPropertyRoomInput", "(Lxw/y2$c;)Lmd0/u23;", "", "Lsy/ca$u;", "toMapped", "(Ljava/util/List;)Ljava/util/List;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "Loy/tb;", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;)Loy/tb;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class HotelGraphQLMapper {

    @NotNull
    public static final HotelGraphQLMapper INSTANCE = new HotelGraphQLMapper();

    private HotelGraphQLMapper() {
    }

    private final PropertyNaturalKeyInput toApolloPropertyNaturalKeyInput(HotelOfferNaturalKey hotelOfferNaturalKey) {
        DateInput dateInput = toDateInput(hotelOfferNaturalKey.getPropertyNaturalKey().getCheckIn().getDate());
        DateInput dateInput2 = toDateInput(hotelOfferNaturalKey.getPropertyNaturalKey().getCheckOut().getDate());
        String id4 = hotelOfferNaturalKey.getPropertyNaturalKey().getId();
        ax1 inventoryType = hotelOfferNaturalKey.getPropertyNaturalKey().getInventoryType();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getNoCreditCard());
        String ratePlanId = hotelOfferNaturalKey.getPropertyNaturalKey().getRatePlanId();
        String roomTypeId = hotelOfferNaturalKey.getPropertyNaturalKey().getRoomTypeId();
        List<PropertyNaturalKey.Room> listM265126j = hotelOfferNaturalKey.getPropertyNaturalKey().m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        Iterator<T> it = listM265126j.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toPropertyRoomInput((PropertyNaturalKey.Room) it.next()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertyNaturalKeyInput(companion.m146519c(hotelOfferNaturalKey.getBusinessModelType()), dateInput, dateInput2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c, companion.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getPetsIncluded()), ratePlanId, null, arrayList, roomTypeId, companion.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getShoppingPath()), 4552, null);
    }

    private final DateInput toDateInput(Date date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    private final PropertyRoomInput toPropertyRoomInput(PropertyNaturalKey.Room room) {
        return new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null);
    }

    @NotNull
    public final List<PropertyNaturalKeyInput> toMapped(@NotNull List<Offer.PropertyNaturalKey> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Offer.PropertyNaturalKey> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.toApolloPropertyNaturalKeyInput(((Offer.PropertyNaturalKey) it.next()).getHotelOfferNaturalKey()));
        }
        return arrayList;
    }

    @NotNull
    public final TrackingInfo toMapped(@NotNull PropertyData.TrackingInfo trackingInfo) {
        Intrinsics.checkNotNullParameter(trackingInfo, "<this>");
        return new TrackingInfo("", new PropertyTravelAdTrackingInfo(trackingInfo.getBeaconIssued(), trackingInfo.getCandidateHmGuid(), trackingInfo.getPosition(), trackingInfo.getRank(), trackingInfo.getSlots(), trackingInfo.getTestVersionOverride(), trackingInfo.getTrackingData()));
    }
}
