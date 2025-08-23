package p706wj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.a45;
import md0.ef1;
import md0.m05;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68491qb;

/* compiled from: VacLiteQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lwj/m1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__trigger", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__virtualAgentControl", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.m1 */
/* loaded from: classes13.dex */
public final class C79536m1 {

    /* renamed from: a */
    @NotNull
    public static final C79536m1 f328090a = new C79536m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __virtualAgentControl;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f328094e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlTrigger", C41062e.m123518e("VirtualAgentControlTrigger")).m146496c(C68491qb.f274400a.m214399a()).m146494a());
        __trigger = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("trigger", a45.INSTANCE.m147083a()).m146486e(listM123530q).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __virtualAgentControl = listM123530q2;
        C46499t.a aVar = new C46499t.a("virtualAgentControl", m05.INSTANCE.m153589a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160481Pc()).m146463b(new C46464b0("authenticationConfig")).m146462a(), new C46491p.a(companion2.m160495Qc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160509Rc()).m146463b(new C46464b0("conversationContext")).m146462a())).m146486e(listM123530q2).m146484c());
        f328094e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250712a() {
        return __root;
    }
}
