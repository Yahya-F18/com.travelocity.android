package uy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.b13;
import md0.ef1;
import md0.my1;
import md0.o23;
import md0.pm0;
import md0.r23;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p625ty.C74390a4;
import p625ty.C74510u4;
import p625ty.C74530y3;

/* compiled from: ReviewsListQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Luy/u;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__paginateAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__summary", "d", "__reviewsExpando", "e", "__reviewInfo", PhoneLaunchActivity.TAG, "__propertyInfo", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.u */
/* loaded from: classes15.dex */
public final class C76809u {

    /* renamed from: a */
    @NotNull
    public static final C76809u f311648a = new C76809u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paginateAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewsExpando;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f311655h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __paginateAction = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("paginateAction", my1.INSTANCE.m154138a()).m146486e(listM123518e).m146484c());
        __summary = listM123518e2;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("collapsedLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("expandedLabel", C46503v.m146498b(companion.m149368a())).m146484c());
        __reviewsExpando = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyReviews", C41062e.m123518e("PropertyReviews")).m146496c(C74390a4.f300493a.m234441a()).m146494a(), new C46501u.a("PropertyReviews", C41062e.m123518e("PropertyReviews")).m146496c(C74530y3.f301462a.m234581a()).m146494a(), new C46501u.a("PropertyReviews", C41062e.m123518e("PropertyReviews")).m146496c(C74510u4.f301336a.m234561a()).m146494a(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(o23.INSTANCE.m154805a())).m146486e(listM123518e2).m146484c(), new C46499t.a("reviewsExpando", pm0.INSTANCE.m155710a()).m146486e(listM123530q).m146484c(), new C46499t.a("impressionAnalytics", C51324wk.INSTANCE.m161773a()).m146484c());
        __reviewInfo = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("reviewInfo", C46503v.m146498b(r23.INSTANCE.m156561a()));
        b13.Companion companion2 = b13.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m147583i()).m146463b(new C46464b0("pagination")).m146462a(), new C46491p.a(companion2.m147584j()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123530q2).m146484c());
        __propertyInfo = listM123530q3;
        C46499t.a aVar2 = new C46499t.a("propertyInfo", C46503v.m146498b(companion2.m147575a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q3).m146484c());
        f311655h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240607a() {
        return __root;
    }
}
