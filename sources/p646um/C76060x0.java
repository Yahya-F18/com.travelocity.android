package p646um;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.ht4;
import md0.kp0;
import md0.os4;
import org.jetbrains.annotations.NotNull;
import se.C68572x6;

/* compiled from: UniversalProfileDeletePhoneNumberSheetSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/x0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__deleteButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cancelButton", "d", "__egdsSheet", "e", "__analytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.x0 */
/* loaded from: classes14.dex */
public final class C76060x0 {

    /* renamed from: a */
    @NotNull
    public static final C76060x0 f308324a = new C76060x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __deleteButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancelButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egdsSheet;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f308330g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton"));
        C76056w0 c76056w0 = C76056w0.f308304a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c76056w0.m238129a()).m146494a());
        __deleteButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton")).m146496c(c76056w0.m238129a()).m146494a());
        __cancelButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSheet", C41062e.m123518e("EGDSSheet")).m146496c(C68572x6.f274811a.m214480a()).m146494a());
        __egdsSheet = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileImpressionAnalyticEvent", C41062e.m123518e("UniversalProfileImpressionAnalyticEvent")).m146496c(C76017m1.f308089a.m238090a()).m146494a());
        __analytics = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        ht4.Companion companion2 = ht4.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("deleteButton", C46503v.m146498b(companion2.m151251a())).m146486e(listM123530q).m146484c(), new C46499t.a("cancelButton", C46503v.m146498b(companion2.m151251a())).m146486e(listM123530q2).m146484c(), new C46499t.a("egdsSheet", C46503v.m146498b(kp0.INSTANCE.m152822a())).m146486e(listM123530q3).m146484c(), new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(os4.INSTANCE.m155200a())))).m146486e(listM123530q4).m146484c());
        f308330g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238133a() {
        return __root;
    }
}
