package p454nt;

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
import ma.C46503v;
import md0.dh1;
import md0.ef1;
import md0.qr4;
import md0.tg1;
import md0.v33;
import md0.xg1;
import md0.xm1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterConfigurationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lnt/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heroImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__banner", "d", "__helpCenterPersonalizedView", "e", "__helpCenterPersonalization", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt.j */
/* loaded from: classes14.dex */
public final class C56015j {

    /* renamed from: a */
    @NotNull
    public static final C56015j f222382a = new C56015j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heroImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banner;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterPersonalizedView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterPersonalization;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f222388g;

    static {
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __heroImage = listM123518e;
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subHeading", companion.m149368a()).m146484c(), new C46499t.a("heroImage", xm1.INSTANCE.m162376a()).m146486e(listM123518e).m146484c());
        __banner = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("banner", C46503v.m146498b(dh1.INSTANCE.m148852a())).m146486e(listM123530q).m146484c(), new C46499t.a("helpArticleTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pageId", companion.m149368a()).m146484c(), new C46499t.a("isVacEnabled", ye1.INSTANCE.m162790a()).m146484c());
        __helpCenterPersonalizedView = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("helpCenterPersonalizedView", C46503v.m146498b(xg1.INSTANCE.m162294a())).m146486e(listM123530q2).m146484c());
        __helpCenterPersonalization = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("helpCenterPersonalization", C46503v.m146498b(tg1.INSTANCE.m158574a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160722h4()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e2).m146484c());
        f222388g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174805a() {
        return __root;
    }
}
