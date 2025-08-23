package p640ue;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.go0;
import md0.nj0;
import org.jetbrains.annotations.NotNull;
import p288he.C31881d1;

/* compiled from: DynamicCardCarouselFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lue/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cards", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__nextButton", "d", "__prevButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue.m */
/* loaded from: classes13.dex */
public final class C75520m {

    /* renamed from: a */
    @NotNull
    public static final C75520m f305929a = new C75520m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prevButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f305934f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("cardPayload", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", companion.m149368a()).m146484c());
        __cards = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton"));
        C31881d1 c31881d1 = C31881d1.f119845a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31881d1.m94568a()).m146494a());
        __nextButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton")).m146496c(c31881d1.m94568a()).m146494a());
        __prevButton = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("cards", C46503v.m146497a(C46503v.m146498b(nj0.INSTANCE.m154439a()))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("carouselId", companion.m149368a()).m146484c();
        go0.Companion companion2 = go0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("nextButton", companion2.m150631a()).m146486e(listM123530q2).m146484c(), new C46499t.a("prevButton", companion2.m150631a()).m146486e(listM123530q3).m146484c());
        f305934f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236730a() {
        return __root;
    }
}
