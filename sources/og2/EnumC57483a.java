package og2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import s72.EventWrapper;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OptimizedRoomDetailsEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Log2/a;", "", "", "Ls72/f;", "event", "<init>", "(Ljava/lang/String;ILs72/f;)V", "d", "Ls72/f;", "b", "()Ls72/f;", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: og2.a */
/* loaded from: classes19.dex */
public final class EnumC57483a {

    /* renamed from: e */
    public static final EnumC57483a f228444e = new EnumC57483a("EVENT_OPTIMIZED_ROOM_DETAILS_BAR_CLICKED", 0, new EventWrapper("HOT.HIS.RoomDetailsBanner.Clicked", "Room details banner button click"));

    /* renamed from: f */
    public static final EnumC57483a f228445f = new EnumC57483a("EVENT_OPTIMIZED_ROOM_DETAILS_BAR_SEEN", 1, new EventWrapper("HOT.HIS.RoomDetailsBanner.Seen", "Room details banner impression"));

    /* renamed from: g */
    public static final /* synthetic */ EnumC57483a[] f228446g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f228447h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EventWrapper event;

    static {
        EnumC57483a[] enumC57483aArrM179596a = m179596a();
        f228446g = enumC57483aArrM179596a;
        f228447h = EnumEntriesKt.m123683a(enumC57483aArrM179596a);
    }

    public EnumC57483a(String str, int i14, EventWrapper eventWrapper) {
        this.event = eventWrapper;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57483a[] m179596a() {
        return new EnumC57483a[]{f228444e, f228445f};
    }

    public static EnumC57483a valueOf(String str) {
        return (EnumC57483a) Enum.valueOf(EnumC57483a.class, str);
    }

    public static EnumC57483a[] values() {
        return (EnumC57483a[]) f228446g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public EventWrapper getEvent() {
        return this.event;
    }
}
