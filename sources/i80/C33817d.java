package i80;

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
import md0.b64;
import md0.ef1;
import md0.qh1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p405le.C43679w;

/* compiled from: SharedUIAndroid_ConnectExternalMailboxMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Li80/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__redirectUri", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__connectExternalMailbox", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i80.d */
/* loaded from: classes16.dex */
public final class C33817d {

    /* renamed from: a */
    @NotNull
    public static final C33817d f127826a = new C33817d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redirectUri;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectExternalMailbox;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f127830e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("HttpURI", C41062e.m123518e("HttpURI")).m146496c(C43679w.f174890a.m137115a()).m146494a());
        __redirectUri = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("redirectUri", C46503v.m146498b(qh1.INSTANCE.m156200a())).m146486e(listM123530q).m146484c());
        __connectExternalMailbox = listM123518e;
        C46499t.a aVar = new C46499t.a("connectExternalMailbox", C46503v.m146498b(b64.INSTANCE.m147672a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157929y()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157936z()).m146463b(new C46464b0("mailboxType")).m146462a(), new C46491p.a(companion.m157595A()).m146463b(new C46464b0("redirectUri")).m146462a())).m146486e(listM123518e).m146484c());
        f127830e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m100575a() {
        return __root;
    }
}
