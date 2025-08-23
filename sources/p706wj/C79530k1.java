package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.b35;
import md0.c35;
import md0.e50;
import md0.ef1;
import md0.f50;
import md0.h50;
import md0.im2;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68452nb;

/* compiled from: VacChatHistoryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lwj/k1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__user", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__participants", "d", "__meta", "e", "__vacChatContent", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.k1 */
/* loaded from: classes13.dex */
public final class C79530k1 {

    /* renamed from: a */
    @NotNull
    public static final C79530k1 f328051a = new C79530k1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __user;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __participants;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __meta;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __vacChatContent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f328057g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("avatarUrl", companion.m149368a()).m146484c(), new C46499t.a("preferredName", companion.m149368a()).m146484c());
        __user = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("participantType", C46503v.m146498b(f50.INSTANCE.m149792a())).m146484c(), new C46499t.a("cpUserId", companion.m149368a()).m146484c(), new C46499t.a(RewardsTrackingProviderFactoryKt.USER, h50.INSTANCE.m150906a()).m146486e(listM123530q).m146484c(), new C46499t.a("participantState", im2.INSTANCE.m151690a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __participants = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("participants", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e50.INSTANCE.m149237a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __meta = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("meta", c35.INSTANCE.m148122a()).m146486e(listM123530q3).m146484c(), new C46501u.a("VirtualAgentControlMessages", C41062e.m123518e("VirtualAgentControlMessages")).m146496c(C68452nb.f274203a.m214360a()).m146494a());
        __vacChatContent = listM123530q4;
        C46499t.a aVar = new C46499t.a("vacChatContent", b35.INSTANCE.m147626a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160940wc()).m146463b(new C46464b0("authenticationConfig")).m146462a(), new C46491p.a(companion2.m160954xc()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion2.m160968yc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160982zc()).m146463b(new C46464b0("conversationContext")).m146462a())).m146486e(listM123530q4).m146484c());
        f328057g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250706a() {
        return __root;
    }
}
