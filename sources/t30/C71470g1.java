package t30;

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
import md0.ec0;
import md0.ef1;
import md0.kc0;
import md0.ku3;
import md0.mu3;
import md0.ru3;
import org.jetbrains.annotations.NotNull;
import p405le.C43655j;

/* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt30/g1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__start", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__end", "d", "__dateRange", "e", "__destination", PhoneLaunchActivity.TAG, "__origin", "g", "__tripsData", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.g1 */
/* loaded from: classes16.dex */
public final class C71470g1 {

    /* renamed from: a */
    @NotNull
    public static final C71470g1 f286418a = new C71470g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __start;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __end;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destination;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __origin;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsData;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        C43655j c43655j = C43655j.f174798a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43655j.m137091a()).m146494a());
        __start = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c43655j.m137091a()).m146494a());
        __end = listM123530q2;
        ec0.Companion companion2 = ec0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("start", C46503v.m146498b(companion2.m149322a())).m146486e(listM123530q).m146484c(), new C46499t.a("end", C46503v.m146498b(companion2.m149322a())).m146486e(listM123530q2).m146484c());
        __dateRange = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("TripsCustomerNotificationOptionalContextJourneyCriteriaLocation", C41062e.m123518e("TripsCustomerNotificationOptionalContextJourneyCriteriaLocation"));
        C71463f1 c71463f1 = C71463f1.f286396a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c71463f1.m223348a()).m146494a());
        __destination = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsCustomerNotificationOptionalContextJourneyCriteriaLocation", C41062e.m123518e("TripsCustomerNotificationOptionalContextJourneyCriteriaLocation")).m146496c(c71463f1.m223348a()).m146494a());
        __origin = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsData", C41062e.m123518e("TripsData")).m146496c(C71491j1.f286523a.m223376a()).m146494a());
        __tripsData = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("dateRange", kc0.INSTANCE.m152647a()).m146486e(listM123530q3).m146484c();
        ku3.Companion companion3 = ku3.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, new C46499t.a("destination", companion3.m152916a()).m146486e(listM123530q4).m146484c(), new C46499t.a("origin", companion3.m152916a()).m146486e(listM123530q5).m146484c(), new C46499t.a("tripScheduleChangeStatus", mu3.INSTANCE.m154084a()).m146484c(), new C46499t.a("tripsData", ru3.INSTANCE.m156982a()).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223355a() {
        return __root;
    }
}
