package p537qf;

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
import md0.C46678a4;
import md0.C47320d5;
import md0.C48525j0;
import md0.C49586o4;
import md0.C49796p4;
import md0.C50194r1;
import md0.C50398s1;
import md0.C51413x;
import md0.EnumC48730k0;
import md0.EnumC50810u1;
import md0.bf1;
import md0.dm2;
import md0.ef1;
import md0.fq0;
import md0.v33;
import md0.ye3;
import org.jetbrains.annotations.NotNull;
import p016ak.C1202k1;
import p288he.C31920n0;
import pf.C59969a;
import pf.C59970b;
import pf.C59972d;

/* compiled from: AndroidActivityResultsActivitySearchQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lqf/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__activityTiles", "d", "__pagination", "e", "__action", PhoneLaunchActivity.TAG, "__activityGroups", "g", "__resolvedRegion", "h", "__banners", "i", "__aboveTheFold", "j", "__searchSummary", "k", "__universalSortAndFilter", "l", "__activitySearch", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qf.d */
/* loaded from: classes13.dex */
public final class C62290d {

    /* renamed from: a */
    @NotNull
    public static final C62290d f248148a = new C62290d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityTiles;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pagination;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityGroups;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resolvedRegion;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __aboveTheFold;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchSummary;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalSortAndFilter;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activitySearch;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Activity", C41062e.m123518e("Activity")).m146496c(C59972d.f238395a.m187353a()).m146494a(), new C46501u.a("ActivityMessageTile", C41062e.m123518e("ActivityMessageTile")).m146496c(C59970b.f238383a.m187351a()).m146494a(), new C46501u.a("ActivityAssortedComponentsTile", C41062e.m123518e("ActivityAssortedComponentsTile")).m146496c(C59969a.f238377a.m187350a()).m146494a());
        __activityTiles = listM123530q2;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("size", companion2.m147782a()).m146484c(), new C46499t.a("startingIndex", companion2.m147782a()).m146484c());
        __pagination = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("pagination", dm2.INSTANCE.m148918a()).m146486e(listM123530q3).m146484c());
        __action = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("heading", fq0.INSTANCE.m150115a()).m146486e(listM123530q).m146484c(), new C46499t.a("viewType", C46503v.m146498b(EnumC50810u1.INSTANCE.m158885a())).m146484c(), new C46499t.a("activityTiles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47320d5.INSTANCE.m148686a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("action", C50398s1.INSTANCE.m157072a()).m146486e(listM123518e).m146484c());
        __activityGroups = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("fullRegionName", companion.m149368a()).m146484c(), new C46499t.a("regionName", companion.m149368a()).m146484c(), new C46499t.a("regionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __resolvedRegion = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("type", C46503v.m146498b(EnumC48730k0.INSTANCE.m152455a())).m146484c());
        __banners = listM123530q6;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(C48525j0.INSTANCE.m151879a()))).m146486e(listM123530q6).m146484c());
        __aboveTheFold = listM123518e2;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("activitySize", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("resolvedRegion", C46678a4.INSTANCE.m147067a()).m146486e(listM123530q5).m146484c(), new C46499t.a("aboveTheFold", C51413x.INSTANCE.m162003a()).m146486e(listM123518e2).m146484c());
        __searchSummary = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C1202k1.f6123a.m3747a()).m146494a());
        __universalSortAndFilter = listM123530q8;
        C46499t.a aVar = new C46499t.a("activityGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50194r1.INSTANCE.m156529a()))));
        C49586o4.Companion companion3 = C49586o4.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion3.m154830b()).m146463b(new C46464b0("activityGroupTypes")).m146462a())).m146486e(listM123530q4).m146484c(), new C46499t.a("searchSummary", C46503v.m146498b(C49796p4.INSTANCE.m155396a())).m146485d(C41062e.m123518e(new CompiledCondition("onlyActivityCards", true))).m146486e(listM123530q7).m146484c(), new C46499t.a("universalSortAndFilter", ye3.INSTANCE.m162798a()).m146485d(C41062e.m123518e(new CompiledCondition("onlyActivityCards", true))).m146486e(listM123530q8).m146484c());
        __activitySearch = listM123530q9;
        C46499t.a aVar2 = new C46499t.a("activitySearch", C46503v.m146498b(companion3.m154829a()));
        v33.Companion companion4 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion4.m160370I()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion4.m160384J()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion4.m160398K()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion4.m160412L()).m146463b(new C46464b0("filters")).m146462a(), new C46491p.a(companion4.m160426M()).m146463b(new C46464b0("pagination")).m146462a(), new C46491p.a(companion4.m160440N()).m146463b(new C46464b0("searchOptions")).m146462a(), new C46491p.a(companion4.m160454O()).m146463b(new C46464b0("searchViewOptions")).m146462a(), new C46491p.a(companion4.m160468P()).m146463b(new C46464b0(Constants.HOTEL_FILTER_SORT_KEY)).m146462a())).m146486e(listM123530q9).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194069a() {
        return __root;
    }
}
