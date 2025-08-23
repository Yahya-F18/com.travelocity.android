package np2;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import mp2.RoomState;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerSelectorRoomFragment;

/* compiled from: RoomTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "Lmp2/b;", ShareLogConstants.ROOMS, "Lq10/s;", "travelerSelector", "Lq10/n0;", "baseRoom", "b", "(Ljava/util/List;Lq10/s;Lq10/n0;)Lq10/s;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np2.n */
/* loaded from: classes2.dex */
public final class C55848n {
    /* renamed from: b */
    public static final EGDSRoomsTravelerSelectorFragment m174265b(List<RoomState> list, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment) {
        List<RoomState> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (RoomState roomState : list2) {
            EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLapM192793b = null;
            EGDSTravelerSelectorRoomFragment.Adults adultsM192781b = EGDSTravelerSelectorRoomFragment.Adults.m192781b(eGDSTravelerSelectorRoomFragment.getAdults(), null, roomState.getAdults(), 1, null);
            EGDSTravelerSelectorRoomFragment.Children childrenM192785b = EGDSTravelerSelectorRoomFragment.Children.m192785b(eGDSTravelerSelectorRoomFragment.getChildren(), null, roomState.getChildren(), 1, null);
            EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = eGDSTravelerSelectorRoomFragment.getInfantsInSeat();
            EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeatM192789b = infantsInSeat != null ? EGDSTravelerSelectorRoomFragment.InfantsInSeat.m192789b(infantsInSeat, null, roomState.getInfantsInSeat(), 1, null) : null;
            EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = eGDSTravelerSelectorRoomFragment.getInfantsOnLap();
            if (infantsOnLap != null) {
                infantsOnLapM192793b = EGDSTravelerSelectorRoomFragment.InfantsOnLap.m192793b(infantsOnLap, null, roomState.getInfantsOnLap(), 1, null);
            }
            arrayList.add(new EGDSRoomsTravelerSelectorFragment.Room("", EGDSTravelerSelectorRoomFragment.m192772b(eGDSTravelerSelectorRoomFragment, adultsM192781b, childrenM192785b, infantsInSeatM192789b, infantsOnLapM192793b, null, null, null, 112, null)));
        }
        return EGDSRoomsTravelerSelectorFragment.m192841b(eGDSRoomsTravelerSelectorFragment, null, null, null, null, null, null, arrayList, null, 191, null);
    }
}
