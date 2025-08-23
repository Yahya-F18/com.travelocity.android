package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.nv2;
import md0.o02;
import md0.ov2;
import md0.qv2;
import org.jetbrains.annotations.NotNull;
import py.C61600k0;

/* compiled from: PriceSummarySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lty/r1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__disclaimers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__priceSummaryHeading", "d", "__items", "e", "__footer", PhoneLaunchActivity.TAG, "__sectionHeading", "g", "__footerMessages", "h", "__sectionFooter", "i", "__sections", "j", "__footer1", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.r1 */
/* loaded from: classes15.dex */
public final class C74489r1 {

    /* renamed from: a */
    @NotNull
    public static final C74489r1 f301128a = new C74489r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummaryHeading;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sectionHeading;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footerMessages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sectionFooter;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sections;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer1;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage"));
        C61600k0 c61600k0 = C61600k0.f244984a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c61600k0.m192313a()).m146494a());
        __disclaimers = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __priceSummaryHeading = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("PriceSummaryLineItem", C41062e.m123518e("PriceSummaryLineItem"));
        C74483q1 c74483q1 = C74483q1.f301093a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c74483q1.m234534a()).m146494a());
        __items = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceSummaryLineItem", C41062e.m123518e("PriceSummaryLineItem")).m146496c(c74483q1.m234534a()).m146494a());
        __footer = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __sectionHeading = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __footerMessages = listM123530q6;
        o02.Companion companion2 = o02.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("footerMessages", C46503v.m146497a(C46503v.m146498b(companion2.m154764a()))).m146486e(listM123530q6).m146484c());
        __sectionFooter = listM123518e;
        C46499t c46499tM146484c3 = new C46499t.a("heading", companion.m149368a()).m146484c();
        ov2.Companion companion3 = ov2.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m155251a())))).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("footer", companion3.m155251a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("sectionHeading", companion2.m154764a()).m146486e(listM123530q5).m146484c();
        nv2.Companion companion4 = nv2.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("sectionFooter", companion4.m154692a()).m146486e(listM123518e).m146484c());
        __sections = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a(C20312i.f69494e, C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c());
        __footer1 = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("disclaimers", C46503v.m146497a(C46503v.m146498b(companion2.m154764a()))).m146486e(listM123530q).m146484c(), new C46499t.a("priceSummaryHeading", companion2.m154764a()).m146486e(listM123530q2).m146484c(), new C46499t.a("sections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qv2.INSTANCE.m156428a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("footer", companion4.m154692a()).m146486e(listM123530q8).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234540a() {
        return __root;
    }
}
