package cb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertyRoomInput;
import org.jetbrains.annotations.NotNull;
import s30.PropertyRoom;

/* compiled from: TripsRoomData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ls30/n0;", "Lcb2/a;", "b", "(Ls30/n0;)Lcb2/a;", "Lmd0/u23;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcb2/a;)Lmd0/u23;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cb2.b */
/* loaded from: classes19.dex */
public final class C7834b {
    @NotNull
    /* renamed from: a */
    public static final PropertyRoomInput m32273a(@NotNull TripsRoomData tripsRoomData) {
        Intrinsics.checkNotNullParameter(tripsRoomData, "<this>");
        return new PropertyRoomInput(tripsRoomData.m32271a(), tripsRoomData.getNumberOfAdults(), null, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public static final TripsRoomData m32274b(@NotNull PropertyRoom propertyRoom) {
        Intrinsics.checkNotNullParameter(propertyRoom, "<this>");
        return new TripsRoomData(propertyRoom.m211877a(), propertyRoom.getNumberOfAdults());
    }
}
