package th;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.aq0;
import md0.ef1;
import md0.wn0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTextMenuSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lth/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__subMenus", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th.b */
/* loaded from: classes13.dex */
public final class C72558b {

    /* renamed from: a */
    @NotNull
    public static final C72558b f293007a = new C72558b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subMenus;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f293011e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c());
        __items = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wn0.INSTANCE.m161817a())))).m146486e(listM123518e).m146484c());
        __subMenus = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subMenus", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(aq0.INSTANCE.m147400a())))).m146486e(listM123530q).m146484c());
        f293011e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m228638a() {
        return __root;
    }
}
