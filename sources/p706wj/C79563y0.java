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
import md0.dl2;
import md0.ef1;
import md0.fd2;
import md0.v33;
import md0.wp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31945t1;

/* compiled from: PackagesUdpMessagingCardQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lwj/y0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cards", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__messagingCard", "d", "__packageDetails", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.y0 */
/* loaded from: classes13.dex */
public final class C79563y0 {

    /* renamed from: a */
    @NotNull
    public static final C79563y0 f328359a = new C79563y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messagingCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageDetails;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f328364f;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __cards = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wp0.INSTANCE.m161845a())))).m146486e(listM123530q).m146484c());
        __messagingCard = listM123518e;
        C46499t.a aVar = new C46499t.a("messagingCard", C46503v.m146498b(dl2.INSTANCE.m148901a()));
        fd2.Companion companion = fd2.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m149918b()).m146463b(new C46464b0("input")).m146462a(), new C46491p.a(companion.m149919c()).m146463b(new C46464b0("type")).m146462a())).m146486e(listM123518e).m146484c());
        __packageDetails = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("packageDetails", C46503v.m146498b(companion.m149917a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160433M6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e2).m146484c());
        f328364f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250739a() {
        return __root;
    }
}
