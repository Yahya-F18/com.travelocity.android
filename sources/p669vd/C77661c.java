package p669vd;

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
import md0.ef1;
import md0.ej3;
import md0.oj3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p639ud.C75461c;
import p639ud.C75462d;

/* compiled from: SocialConnectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvd/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__profileDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__socialConnections", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vd.c */
/* loaded from: classes12.dex */
public final class C77661c {

    /* renamed from: a */
    @NotNull
    public static final C77661c f316737a = new C77661c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __profileDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __socialConnections;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f316741e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("SocialConnectionsProfileDetailsSuccessResponse", C41062e.m123518e("SocialConnectionsProfileDetailsSuccessResponse")).m146496c(C75462d.f305568a.m236631a()).m146494a(), new C46501u.a("SocialConnectionsProfileDetailsFailureResponse", C41062e.m123518e("SocialConnectionsProfileDetailsFailureResponse")).m146496c(C75461c.f305561a.m236630a()).m146494a());
        __profileDetails = listM123530q;
        C46499t.a aVar = new C46499t.a("profileDetails", C46503v.m146498b(ej3.INSTANCE.m149447a()));
        oj3.Companion companion = oj3.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion.m155071b()).m146463b(new C46464b0("requestInput")).m146462a())).m146486e(listM123530q).m146484c());
        __socialConnections = listM123518e;
        C46499t.a aVar2 = new C46499t.a("socialConnections", C46503v.m146498b(companion.m155070a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160965y9()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion2.m160979z9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f316741e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243600a() {
        return __root;
    }
}
