package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a12;
import md0.bf1;
import md0.ef1;
import md0.g03;
import md0.i10;
import md0.pm0;
import md0.q02;
import md0.qz2;
import md0.rz2;
import md0.vq0;
import md0.yz2;
import md0.zz2;
import org.jetbrains.annotations.NotNull;
import p288he.C31896h0;
import p288he.C31945t1;
import p405le.C43645e;
import p405le.C43673s;
import py.C61606m0;

/* compiled from: PropertyContentSectionGroupSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lty/h2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__header1", "d", "__elements", "e", "__elementsV2", PhoneLaunchActivity.TAG, "__expando", "g", "__actions", "h", "__bodySubSections", "i", "__expando1", "j", "__expandoPeek", "k", "__impressionAnalytics", "l", "__action", "m", "__sections", "n", "__expando2", "o", "__expandoPeek1", "p", "__impressionAnalytics1", "q", "__themeProvider", "r", "__action1", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.h2 */
/* loaded from: classes15.dex */
public final class C74430h2 {

    /* renamed from: a */
    @NotNull
    public static final C74430h2 f300743a = new C74430h2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elementsV2;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bodySubSections;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandoPeek;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sections;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando2;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandoPeek1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __themeProvider;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingHeader", C41062e.m123518e("LodgingHeader")).m146496c(C61606m0.f245010a.m192319a()).m146494a());
        __header = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("subText", companion.m149368a()).m146484c());
        __header1 = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT, C41062e.m123518e(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT)).m146496c(C74448k2.f300886a.m234499a()).m146494a(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __elements = listM123530q3;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("maxColumns", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qz2.INSTANCE.m156498a())))).m146486e(listM123530q3).m146484c());
        __elementsV2 = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("LodgingExpando", C41063f.m123530q("LodgingExpandoPeek", "RatePlansExpando"));
        C74518w1 c74518w1 = C74518w1.f301381a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74518w1.m234569a()).m146494a());
        __expando = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("PropertyContentSectionAction", C41063f.m123530q("PropertyContentSectionDetailedDialog", "PropertyContentSectionDialog", "PropertyContentSectionListTypeDialog", "LodgingLinkMessage"));
        C74412e2 c74412e2 = C74412e2.f300626a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c74412e2.m234463a()).m146494a());
        __actions = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("maxColumns", C46503v.m146498b(companion2.m147782a())).m146484c();
        a12.Companion companion3 = a12.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("header", companion3.m147021a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("elementsV2", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(rz2.INSTANCE.m157044a())))).m146486e(listM123530q4).m146484c();
        q02.Companion companion4 = q02.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("expando", companion4.m155920a()).m146486e(listM123530q5).m146484c();
        zz2.Companion companion5 = zz2.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(companion5.m163686a()))).m146486e(listM123530q6).m146484c());
        __bodySubSections = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingExpando", C41063f.m123530q("LodgingExpandoPeek", "RatePlansExpando")).m146496c(c74518w1.m234569a()).m146494a());
        __expando1 = listM123530q8;
        C46499t c46499tM146484c7 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek"));
        C31896h0 c31896h0 = C31896h0.f119896a;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c7, aVar3.m146496c(c31896h0.m94583a()).m146494a());
        __expandoPeek = listM123530q9;
        C46499t c46499tM146484c8 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics"));
        C43645e c43645e = C43645e.f174773a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c8, aVar4.m146496c(c43645e.m137081a()).m146494a());
        __impressionAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyContentSectionAction", C41063f.m123530q("PropertyContentSectionDetailedDialog", "PropertyContentSectionDialog", "PropertyContentSectionListTypeDialog", "LodgingLinkMessage")).m146496c(c74412e2.m234463a()).m146494a());
        __action = listM123530q11;
        C46499t c46499tM146484c9 = new C46499t.a("sectionId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("sectionName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("header", companion3.m147021a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("bodySubSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(g03.INSTANCE.m150256a())))).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("expando", companion4.m155920a()).m146482a("expandoBodySubSections").m146486e(listM123530q8).m146484c();
        pm0.Companion companion6 = pm0.INSTANCE;
        C46499t c46499tM146484c14 = new C46499t.a("expandoPeek", companion6.m155710a()).m146486e(listM123530q9).m146484c();
        i10.Companion companion7 = i10.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, new C46499t.a("impressionAnalytics", companion7.m151380a()).m146486e(listM123530q10).m146484c(), new C46499t.a("action", companion5.m163686a()).m146486e(listM123530q11).m146484c());
        __sections = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingExpando", C41063f.m123530q("LodgingExpandoPeek", "RatePlansExpando")).m146496c(c74518w1.m234569a()).m146494a());
        __expando2 = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(c31896h0.m94583a()).m146494a());
        __expandoPeek1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(c43645e.m137081a()).m146494a());
        __impressionAnalytics1 = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSThemeProvider", C41062e.m123518e("EGDSThemeProvider")).m146496c(C43673s.f174875a.m137109a()).m146494a());
        __themeProvider = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyContentSectionAction", C41063f.m123530q("PropertyContentSectionDetailedDialog", "PropertyContentSectionDialog", "PropertyContentSectionListTypeDialog", "LodgingLinkMessage")).m146496c(c74412e2.m234463a()).m146494a());
        __action1 = listM123530q17;
        __root = C41063f.m123530q(new C46499t.a("sectionId", companion.m149368a()).m146484c(), new C46499t.a("sectionName", companion.m149368a()).m146484c(), new C46499t.a("sections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(yz2.INSTANCE.m163133a())))).m146486e(listM123530q12).m146484c(), new C46499t.a("expando", companion4.m155920a()).m146486e(listM123530q13).m146484c(), new C46499t.a("expandoPeek", companion6.m155710a()).m146486e(listM123530q14).m146484c(), new C46499t.a("impressionAnalytics", companion7.m151380a()).m146486e(listM123530q15).m146484c(), new C46499t.a("themeProvider", vq0.INSTANCE.m161330a()).m146486e(listM123530q16).m146484c(), new C46499t.a("action", companion5.m163686a()).m146486e(listM123530q17).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234481a() {
        return __root;
    }
}
