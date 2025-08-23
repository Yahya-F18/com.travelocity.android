package com.expedia.bookings.sdui.p087db;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import sw3.AbstractC70099b;

/* compiled from: TripsDrawerConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/TripsDrawerConverter;", "", "<init>", "()V", "fromJson", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", TypeaheadConstants.RESPONSE_FORMAT, "", "toJson", "tripsView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDrawerConverter {
    public static final int $stable = 0;

    @NotNull
    public static final TripsDrawerConverter INSTANCE = new TripsDrawerConverter();

    private TripsDrawerConverter() {
    }

    @JvmStatic
    public static final SDUITripsDrawer fromJson(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            AbstractC70099b abstractC70099bTripsSerializer = TripsSerializersModuleKt.tripsSerializer();
            abstractC70099bTripsSerializer.getSerializersModule();
            return (SDUITripsDrawer) abstractC70099bTripsSerializer.mo175548b(C58471a.m182808u(SDUITripsDrawer.INSTANCE.serializer()), json);
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String toJson(@NotNull SDUITripsDrawer tripsView) {
        Intrinsics.checkNotNullParameter(tripsView, "tripsView");
        AbstractC70099b abstractC70099bTripsSerializer = TripsSerializersModuleKt.tripsSerializer();
        abstractC70099bTripsSerializer.getSerializersModule();
        return abstractC70099bTripsSerializer.mo175549c(SDUITripsDrawer.INSTANCE.serializer(), tripsView);
    }
}
