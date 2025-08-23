package p242fh;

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
import md0.ef1;
import md0.fy2;
import md0.or2;
import md0.tr2;
import md0.v33;
import md0.v63;
import md0.w63;
import org.jetbrains.annotations.NotNull;
import p209eh.C24745j;
import p209eh.C24747l;

/* compiled from: RulesAndRestrictionsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lfh/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__policyContentSection", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__policyHeaderSection", "d", "__rnrProductPolicies", "e", "__rnrContainer", PhoneLaunchActivity.TAG, "__rulesAndRestrictions", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh.c */
/* loaded from: classes13.dex */
public final class C27260c {

    /* renamed from: a */
    @NotNull
    public static final C27260c f99787a = new C27260c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __policyContentSection;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __policyHeaderSection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rnrProductPolicies;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rnrContainer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rulesAndRestrictions;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f99794h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PolicyContentSection", C41063f.m123530q("EGDSBulletedList", "EGDSStandardLink", "PolicyExpandoList")).m146496c(C24745j.f88648a.m73424a()).m146494a());
        __policyContentSection = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PolicyHeaderSection", C41062e.m123518e("PolicyHeaderSection")).m146496c(C24747l.f88657a.m73426a()).m146494a());
        __policyHeaderSection = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("policyContentSection", C46503v.m146498b(or2.INSTANCE.m155184a())).m146486e(listM123530q).m146484c(), new C46499t.a("policyHeaderSection", C46503v.m146498b(tr2.INSTANCE.m158741a())).m146486e(listM123530q2).m146484c());
        __rnrProductPolicies = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("rnrProductPolicies", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(fy2.INSTANCE.m150228a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("rnrToolbarTitle", C46503v.m146498b(companion.m149368a())).m146484c());
        __rnrContainer = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("rnrContainer", C46503v.m146498b(v63.INSTANCE.m161026a())).m146486e(listM123530q4).m146484c());
        __rulesAndRestrictions = listM123518e;
        C46499t.a aVar = new C46499t.a("rulesAndRestrictions", C46503v.m146498b(w63.INSTANCE.m161597a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160741i9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160755j9()).m146463b(new C46464b0("policyFetchParams")).m146462a())).m146486e(listM123518e).m146484c());
        f99794h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m80797a() {
        return __root;
    }
}
