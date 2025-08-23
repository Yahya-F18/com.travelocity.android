package p535qd;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.sq4;
import md0.sx4;
import md0.th1;
import md0.tu4;
import md0.v33;
import md0.wp0;
import md0.wu4;
import md0.xu4;
import md0.zv4;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: DashBoardAccountQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lqd/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__rightIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__graphic", "d", "__card", "e", "__publicProfileOptions", PhoneLaunchActivity.TAG, "__heading1", "g", "__rightIcon1", "h", "__graphic1", "i", "__card1", "j", "__options", "k", "__onUniversalProfileDashboardComponent", "l", "__dashboard", "m", "__universalProfile", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd.a */
/* loaded from: classes12.dex */
public final class C62207a {

    /* renamed from: a */
    @NotNull
    public static final C62207a f247623a = new C62207a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __publicProfileOptions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUniversalProfileDashboardComponent;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dashboard;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalProfile;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: o */
    public static final int f247637o;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __rightIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __graphic = listM123530q2;
        th1.Companion companion2 = th1.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("rightIcon", companion2.m158586a()).m146486e(listM123530q).m146484c();
        sq4.Companion companion3 = sq4.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("graphic", companion3.m158149a()).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __card = listM123530q3;
        xu4.Companion companion4 = xu4.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("type", C46503v.m146498b(companion4.m162504a())).m146484c();
        wp0.Companion companion5 = wp0.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("card", C46503v.m146498b(companion5.m161845a())).m146486e(listM123530q3).m146484c());
        __publicProfileOptions = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c());
        __heading1 = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __rightIcon1 = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __graphic1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("rightIcon", companion2.m158586a()).m146486e(listM123530q6).m146484c(), new C46499t.a("graphic", companion3.m158149a()).m146486e(listM123530q7).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __card1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(companion4.m162504a())).m146484c(), new C46499t.a("card", C46503v.m146498b(companion5.m161845a())).m146486e(listM123530q8).m146484c());
        __options = listM123530q9;
        wu4.Companion companion6 = wu4.INSTANCE;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("publicProfileOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m161931a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("heading", C46503v.m146498b(zv4.INSTANCE.m163630a())).m146486e(listM123530q5).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m161931a())))).m146486e(listM123530q9).m146484c());
        __onUniversalProfileDashboardComponent = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileDashboardComponent", C41062e.m123518e("UniversalProfileDashboardComponent")).m146496c(listM123530q10).m146494a());
        __dashboard = listM123530q11;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar2 = new C46499t.a("dashboard", C46503v.m146498b(tu4.INSTANCE.m158788a()));
        sx4.Companion companion7 = sx4.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c4, aVar2.m146483b(C41062e.m123518e(new C46491p.a(companion7.m158265c()).m146463b(C41077t.m123590j()).m146462a())).m146486e(listM123530q11).m146484c());
        __universalProfile = listM123530q12;
        C46499t.a aVar3 = new C46499t.a("universalProfile", C46503v.m146498b(companion7.m158263a()));
        v33.Companion companion8 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion8.m160884sc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion8.m160898tc()).m146463b(C41076s.m123584f(TuplesKt.m122991a("channelType", "ANDROID"))).m146462a())).m146486e(listM123530q12).m146484c());
        f247637o = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m193804a() {
        return __root;
    }
}
