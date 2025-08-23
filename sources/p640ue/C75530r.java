package p640ue;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.C48725jz;
import md0.a15;
import md0.bf1;
import md0.d35;
import md0.ef1;
import md0.f50;
import md0.l35;
import md0.m35;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatConfigFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lue/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__notificationConfig", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__presenceConfig", "d", "__chatCapabilities", "e", "__channelOrigin", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue.r */
/* loaded from: classes13.dex */
public final class C75530r {

    /* renamed from: a */
    @NotNull
    public static final C75530r f306000a = new C75530r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notificationConfig;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __presenceConfig;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __chatCapabilities;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __channelOrigin;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f306006g;

    static {
        ye1.Companion companion = ye1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("enableSound", C46503v.m146498b(companion.m162790a())).m146484c();
        ef1.Companion companion2 = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("audioUrl", companion2.m149368a()).m146484c());
        __notificationConfig = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("heartbeatIntervalInMillis", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("mode", C46503v.m146498b(m35.INSTANCE.m153659a())).m146484c());
        __presenceConfig = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("enableCoachmark", companion.m162790a()).m146484c(), new C46499t.a("enableHistory", companion.m162790a()).m146484c(), new C46499t.a("enableTagging", companion.m162790a()).m146484c(), new C46499t.a("showAvatar", companion.m162790a()).m146484c(), new C46499t.a("showParticipantEventMarker", companion.m162790a()).m146484c(), new C46499t.a("participantTypesForEventMarkers", C46503v.m146497a(C46503v.m146498b(f50.INSTANCE.m149792a()))).m146484c(), new C46499t.a("notificationConfig", C46503v.m146498b(d35.INSTANCE.m148668a())).m146486e(listM123530q).m146484c(), new C46499t.a("presenceConfig", l35.INSTANCE.m153081a()).m146486e(listM123530q2).m146484c());
        __chatCapabilities = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("partnerGuid", C46503v.m146498b(companion2.m149368a())).m146484c());
        __channelOrigin = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("chatCapabilities", C48725jz.INSTANCE.m152416a()).m146486e(listM123530q3).m146484c(), new C46499t.a("channelOrigin", C46503v.m146498b(a15.INSTANCE.m147029a())).m146486e(listM123518e).m146484c());
        f306006g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236740a() {
        return __root;
    }
}
