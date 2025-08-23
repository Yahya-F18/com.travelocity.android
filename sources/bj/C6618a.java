package bj;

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
import md0.ax2;
import md0.ef1;
import md0.v33;
import md0.yw2;
import md0.zw2;
import org.jetbrains.annotations.NotNull;
import p015aj.C1037a;
import p015aj.C1038b;
import p015aj.C1040d;
import p015aj.C1041e;
import p015aj.C1042f;
import p015aj.C1044h;
import p015aj.C1046j;

/* compiled from: ProductSummaryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lbj/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__elements", "d", "__body", "e", "__footer", PhoneLaunchActivity.TAG, "__productSummary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bj.a */
/* loaded from: classes13.dex */
public final class C6618a {

    /* renamed from: a */
    @NotNull
    public static final C6618a f34773a = new C6618a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f34780h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductDetailsHeader", C41062e.m123518e("ProductDetailsHeader")).m146496c(C1041e.f5578a.m3403a()).m146494a());
        __header = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ProductAmenitiesSection", C41062e.m123518e("ProductAmenitiesSection"));
        C1037a c1037a = C1037a.f5558a;
        C46501u c46501uM146494a = aVar.m146496c(c1037a.m3399a()).m146494a();
        C46501u.a aVar2 = new C46501u.a("ProductAttributesSection", C41062e.m123518e("ProductAttributesSection"));
        C1038b c1038b = C1038b.f5563a;
        C46501u c46501uM146494a2 = aVar2.m146496c(c1038b.m3400a()).m146494a();
        C46501u.a aVar3 = new C46501u.a("ProductBenefitsSection", C41062e.m123518e("ProductBenefitsSection"));
        C1040d c1040d = C1040d.f5572a;
        C46501u c46501uM146494a3 = aVar3.m146496c(c1040d.m3402a()).m146494a();
        C46501u.a aVar4 = new C46501u.a("ProductPoliciesSection", C41062e.m123518e("ProductPoliciesSection"));
        C1042f c1042f = C1042f.f5588a;
        C46501u c46501uM146494a4 = aVar4.m146496c(c1042f.m3404a()).m146494a();
        C46501u.a aVar5 = new C46501u.a("ProductSupplierSection", C41062e.m123518e("ProductSupplierSection"));
        C1044h c1044h = C1044h.f5596a;
        C46501u c46501uM146494a5 = aVar5.m146496c(c1044h.m3406a()).m146494a();
        C46501u.a aVar6 = new C46501u.a("ProductTravelScheduleSection", C41062e.m123518e("ProductTravelScheduleSection"));
        C1046j c1046j = C1046j.f5607a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46501uM146494a, c46501uM146494a2, c46501uM146494a3, c46501uM146494a4, c46501uM146494a5, aVar6.m146496c(c1046j.m3408a()).m146494a());
        __elements = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductAmenitiesSection", C41062e.m123518e("ProductAmenitiesSection")).m146496c(c1037a.m3399a()).m146494a(), new C46501u.a("ProductAttributesSection", C41062e.m123518e("ProductAttributesSection")).m146496c(c1038b.m3400a()).m146494a(), new C46501u.a("ProductBenefitsSection", C41062e.m123518e("ProductBenefitsSection")).m146496c(c1040d.m3402a()).m146494a(), new C46501u.a("ProductPoliciesSection", C41062e.m123518e("ProductPoliciesSection")).m146496c(c1042f.m3404a()).m146494a(), new C46501u.a("ProductSupplierSection", C41062e.m123518e("ProductSupplierSection")).m146496c(c1044h.m3406a()).m146494a(), new C46501u.a("ProductTravelScheduleSection", C41062e.m123518e("ProductTravelScheduleSection")).m146496c(c1046j.m3408a()).m146494a());
        __body = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductAmenitiesSection", C41062e.m123518e("ProductAmenitiesSection")).m146496c(c1037a.m3399a()).m146494a(), new C46501u.a("ProductAttributesSection", C41062e.m123518e("ProductAttributesSection")).m146496c(c1038b.m3400a()).m146494a(), new C46501u.a("ProductBenefitsSection", C41062e.m123518e("ProductBenefitsSection")).m146496c(c1040d.m3402a()).m146494a(), new C46501u.a("ProductPoliciesSection", C41062e.m123518e("ProductPoliciesSection")).m146496c(c1042f.m3404a()).m146494a(), new C46501u.a("ProductSupplierSection", C41062e.m123518e("ProductSupplierSection")).m146496c(c1044h.m3406a()).m146494a(), new C46501u.a("ProductTravelScheduleSection", C41062e.m123518e("ProductTravelScheduleSection")).m146496c(c1046j.m3408a()).m146494a());
        __footer = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("header", C46503v.m146498b(zw2.INSTANCE.m163638a())).m146486e(listM123530q).m146484c();
        yw2.Companion companion2 = yw2.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(companion2.m163096a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("body", C46503v.m146497a(C46503v.m146498b(companion2.m163096a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("footer", C46503v.m146498b(C46503v.m146497a(companion2.m163096a()))).m146486e(listM123530q4).m146484c());
        __productSummary = listM123530q5;
        C46499t.a aVar7 = new C46499t.a("productSummary", ax2.INSTANCE.m147497a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar7.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160406K7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160420L7()).m146463b(new C46464b0("productSummaryInput")).m146462a())).m146486e(listM123530q5).m146484c());
        f34780h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m28756a() {
        return __root;
    }
}
