package mq;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import md0.bq1;
import md0.dd1;
import md0.ef1;
import md0.m31;
import org.jetbrains.annotations.NotNull;
import p493ou.C58371h;

/* compiled from: PriceMatchPromiseContentSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmq/l2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__infoTrigger", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__switchToggle", "d", "__attachSwitchToggle", "e", "__infoDialogTrigger", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.l2 */
/* loaded from: classes14.dex */
public final class C52962l2 {

    /* renamed from: a */
    @NotNull
    public static final C52962l2 f212253a = new C52962l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infoTrigger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __switchToggle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attachSwitchToggle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infoDialogTrigger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogTrigger", C41062e.m123518e("FlightsDialogTrigger")).m146496c(C52984r0.f212344a.m166469a()).m146494a());
        __infoTrigger = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsSwitchToggle", C41062e.m123518e("FlightsSwitchToggle"));
        C52926c2 c52926c2 = C52926c2.f212072a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52926c2.m166411a()).m146494a());
        __switchToggle = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSwitchToggle", C41062e.m123518e("FlightsSwitchToggle")).m146496c(c52926c2.m166411a()).m146494a());
        __attachSwitchToggle = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurTechExperienceDialogTrigger", C41062e.m123518e("InsurTechExperienceDialogTrigger")).m146496c(C58371h.f232246a.m182639a()).m146494a());
        __infoDialogTrigger = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("infoTrigger", C46503v.m146498b(m31.INSTANCE.m153639a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a(AppsFlyerConstants.PRICE, companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("description", companion.m149368a()).m146484c();
        dd1.Companion companion2 = dd1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("switchToggle", C46503v.m146498b(companion2.m148800a())).m146486e(listM123530q2).m146484c(), new C46499t.a("attachSwitchToggle", companion2.m148800a()).m146486e(listM123530q3).m146484c(), new C46499t.a("infoDialogTrigger", bq1.INSTANCE.m147938a()).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166447a() {
        return __root;
    }
}
