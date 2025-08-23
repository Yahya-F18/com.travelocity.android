package uz;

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
import md0.C51324wk;
import md0.dk0;
import md0.ef1;
import md0.v33;
import md0.w33;
import md0.x33;
import org.jetbrains.annotations.NotNull;
import p405le.C43637a;
import tz.C74564a;

/* compiled from: ReferAFriendBannerQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Luz/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__banner", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clickEvent", "d", "__impressionEvent", "e", "__referAFriendBanner", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz.a */
/* loaded from: classes15.dex */
public final class C76853a {

    /* renamed from: a */
    @NotNull
    public static final C76853a f311856a = new C76853a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banner;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickEvent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __referAFriendBanner;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RAFBanner", C41062e.m123518e("RAFSimpleBanner")).m146496c(C74564a.f301586a.m234638a()).m146494a());
        __banner = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent"));
        C43637a c43637a = C43637a.f174749a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43637a.m137073a()).m146494a());
        __clickEvent = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(c43637a.m137073a()).m146494a());
        __impressionEvent = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("banner", C46503v.m146498b(w33.INSTANCE.m161551a())).m146486e(listM123530q).m146484c();
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("clickAnalytics", companion2.m161773a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("impressionAnalytics", companion2.m161773a()).m146484c();
        dk0.Companion companion3 = dk0.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("clickEvent", companion3.m148885a()).m146486e(listM123530q2).m146484c(), new C46499t.a("impressionEvent", companion3.m148885a()).m146486e(listM123530q3).m146484c());
        __referAFriendBanner = listM123530q4;
        C46499t.a aVar2 = new C46499t.a("referAFriendBanner", x33.INSTANCE.m162095a());
        v33.Companion companion4 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion4.m160615Z8()).m146463b(new C46464b0("bannerLocation")).m146462a(), new C46491p.a(companion4.m160629a9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240723a() {
        return __root;
    }
}
