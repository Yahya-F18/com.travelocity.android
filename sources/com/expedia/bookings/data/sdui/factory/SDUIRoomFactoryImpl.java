package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.element.SDUIRoom;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ie.EgdsTravelerSelectorRoom;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIRoomFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactory;", "<init>", "()V", "Lie/l0;", PlaceTypes.ROOM, "Lcom/expedia/bookings/data/sdui/element/SDUIRoom;", "createRoom", "(Lie/l0;)Lcom/expedia/bookings/data/sdui/element/SDUIRoom;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIRoomFactoryImpl implements SDUIRoomFactory {
    @Override // com.expedia.bookings.data.sdui.factory.SDUIRoomFactory
    @NotNull
    public SDUIRoom createRoom(@NotNull EgdsTravelerSelectorRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        return new SDUIRoom(room.getAdults().getEgdsStepInput().getEgdsStepInputFields().getValue(), C41063f.m123527n());
    }
}
