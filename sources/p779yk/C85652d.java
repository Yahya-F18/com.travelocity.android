package p779yk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import ma.CompiledCondition;
import md0.C47320d5;
import md0.C48525j0;
import md0.C49586o4;
import md0.C49796p4;
import md0.C50194r1;
import md0.C51413x;
import md0.EnumC48730k0;
import md0.EnumC50810u1;
import md0.bf1;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p743xk.C83069a1;
import p743xk.C83079e;
import p743xk.C83083f0;

/* compiled from: ActivityNewSearchResultsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lyk/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__activityTiles", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__activityGroups", "d", "__banners", "e", "__aboveTheFold", PhoneLaunchActivity.TAG, "__searchSummary", "g", "__activitySearch", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk.d */
/* loaded from: classes13.dex */
public final class C85652d {

    /* renamed from: a */
    @NotNull
    public static final C85652d f353288a = new C85652d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityTiles;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityGroups;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __aboveTheFold;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activitySearch;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f353296i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityMessageTile", C41062e.m123518e("ActivityMessageTile")).m146496c(C83083f0.f342889a.m262292a()).m146494a(), new C46501u.a("Activity", C41062e.m123518e("Activity")).m146496c(C83069a1.f342797a.m262278a()).m146494a(), new C46501u.a("ActivityAssortedComponentsTile", C41062e.m123518e("ActivityAssortedComponentsTile")).m146495b(C41062e.m123518e(new CompiledCondition("isPaginationQuery", false))).m146496c(C83079e.f342867a.m262288a()).m146494a());
        __activityTiles = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("viewType", C46503v.m146498b(EnumC50810u1.INSTANCE.m158885a())).m146484c(), new C46499t.a("activityTiles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47320d5.INSTANCE.m148686a())))).m146486e(listM123530q).m146484c());
        __activityGroups = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("type", C46503v.m146498b(EnumC48730k0.INSTANCE.m152455a())).m146484c());
        __banners = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(C48525j0.INSTANCE.m151879a()))).m146486e(listM123530q3).m146484c());
        __aboveTheFold = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("activitySize", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("aboveTheFold", C51413x.INSTANCE.m162003a()).m146486e(listM123518e).m146484c());
        __searchSummary = listM123530q4;
        C46499t.a aVar = new C46499t.a("activityGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50194r1.INSTANCE.m156529a()))));
        C49586o4.Companion companion2 = C49586o4.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m154830b()).m146463b(new C46464b0("activityGroupTypes")).m146462a())).m146486e(listM123530q2).m146484c(), new C46499t.a("searchSummary", C46503v.m146498b(C49796p4.INSTANCE.m155396a())).m146486e(listM123530q4).m146484c());
        __activitySearch = listM123530q5;
        C46499t.a aVar2 = new C46499t.a("activitySearch", C46503v.m146498b(companion2.m154829a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160370I()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160384J()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion3.m160398K()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion3.m160412L()).m146463b(new C46464b0("filters")).m146462a(), new C46491p.a(companion3.m160426M()).m146463b(new C46464b0("pagination")).m146462a(), new C46491p.a(companion3.m160440N()).m146463b(new C46464b0("searchOptions")).m146462a(), new C46491p.a(companion3.m160454O()).m146463b(new C46464b0("searchViewOptions")).m146462a(), new C46491p.a(companion3.m160468P()).m146463b(new C46464b0(Constants.HOTEL_FILTER_SORT_KEY)).m146462a())).m146486e(listM123530q5).m146484c());
        f353296i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269075a() {
        return __root;
    }
}
