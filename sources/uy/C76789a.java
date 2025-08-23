package uy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.C47285d;
import md0.C47489e;
import md0.C48319i;
import md0.ef1;
import md0.nb3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p029ay.C5711j;
import p625ty.C74385a;
import p625ty.C74427h;

/* compiled from: AboutTheHostQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Luy/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__hostContents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__hostSummary", "d", "__shoppingJoinListContainer", "e", "__aboutTheHost", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.a */
/* loaded from: classes15.dex */
public final class C76789a {

    /* renamed from: a */
    @NotNull
    public static final C76789a f311523a = new C76789a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __hostContents;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __hostSummary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingJoinListContainer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __aboutTheHost;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f311529g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AboutTheHostContentContainer", C41062e.m123518e("AboutTheHostContentContainer")).m146496c(C74385a.f300472a.m234436a()).m146494a());
        __hostContents = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AboutTheHostSummary", C41062e.m123518e("AboutTheHostSummary")).m146496c(C74427h.f300721a.m234478a()).m146494a());
        __hostSummary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingJoinListContainer", C41062e.m123518e("ShoppingJoinListContainer")).m146496c(C5711j.f30331a.m25976a()).m146494a());
        __shoppingJoinListContainer = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("hostContents", C46503v.m146497a(C46503v.m146498b(C47489e.INSTANCE.m149149a()))).m146486e(listM123530q).m146484c(), new C46499t.a("hostSummary", C46503v.m146498b(C48319i.INSTANCE.m151354a())).m146486e(listM123530q2).m146484c(), new C46499t.a("shoppingJoinListContainer", nb3.INSTANCE.m154323a()).m146486e(listM123530q3).m146484c());
        __aboutTheHost = listM123530q4;
        C46499t.a aVar = new C46499t.a("aboutTheHost", C47285d.INSTANCE.m148606a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160675e()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160689f()).m146463b(new C46464b0("productIdentifier")).m146462a())).m146486e(listM123530q4).m146484c());
        f311529g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240587a() {
        return __root;
    }
}
