package lc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47949g7;
import md0.C48157h7;
import md0.C50869uc;
import md0.C51043v7;
import md0.bl0;
import md0.ef1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43656j0;
import p405le.C43666o0;
import p405le.C43668p0;

/* compiled from: AffiliatesStripeSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Llc/l5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__getLinkButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__getLinkCoachMark", "d", "__impressionAnalytics", "e", "__toolboxButton", PhoneLaunchActivity.TAG, "__toolboxCoachMark", "g", "__statsButton", "h", "__statsCoachMark", "i", "__addToCollectionButton", "j", "__addToCollectionCoachMark", "k", "__button", "l", "__action", "m", "__addTravelVideoButton", "n", "__addTravelVideoCoachMark", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.l5 */
/* loaded from: classes12.dex */
public final class C43495l5 {

    /* renamed from: a */
    @NotNull
    public static final C43495l5 f173983a = new C43495l5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __getLinkButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __getLinkCoachMark;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolboxButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolboxCoachMark;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __statsButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __statsCoachMark;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addToCollectionButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addToCollectionCoachMark;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addTravelVideoButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addTravelVideoCoachMark;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: p */
    public static final int f173998p;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton"));
        C43601z c43601z = C43601z.f174594a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43601z.m137005a()).m146494a());
        __getLinkButton = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesCoachMark", C41062e.m123518e("AffiliatesCoachMark"));
        C43466i0 c43466i0 = C43466i0.f173818a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43466i0.m136870a()).m146494a());
        __getLinkCoachMark = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesImpressionAnalyticEvent", C41062e.m123518e("AffiliatesImpressionAnalyticEvent")).m146496c(C43508n2.f174054a.m136912a()).m146494a());
        __impressionAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43601z.m137005a()).m146494a());
        __toolboxButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCoachMark", C41062e.m123518e("AffiliatesCoachMark")).m146496c(c43466i0.m136870a()).m146494a());
        __toolboxCoachMark = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43601z.m137005a()).m146494a());
        __statsButton = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCoachMark", C41062e.m123518e("AffiliatesCoachMark")).m146496c(c43466i0.m136870a()).m146494a());
        __statsCoachMark = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43601z.m137005a()).m146494a());
        __addToCollectionButton = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCoachMark", C41062e.m123518e("AffiliatesCoachMark")).m146496c(c43466i0.m136870a()).m146494a());
        __addToCollectionCoachMark = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C43656j0.f174800a.m137092a()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C43668p0.f174857a.m137104a()).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a(), new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton")).m146496c(C43584w6.f174517a.m136988a()).m146494a());
        __button = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSelectVideoAction", C41062e.m123518e("AffiliatesSelectVideoAction")).m146496c(C43453g4.f173741a.m136857a()).m146494a());
        __action = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q10).m146484c(), new C46499t.a("showActionProgress", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("action", C46503v.m146498b(C48157h7.INSTANCE.m150932a())).m146486e(listM123530q11).m146484c());
        __addTravelVideoButton = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCoachMark", C41062e.m123518e("AffiliatesCoachMark")).m146496c(c43466i0.m136870a()).m146494a());
        __addTravelVideoCoachMark = listM123530q13;
        C47949g7.Companion companion2 = C47949g7.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("getLinkButton", C46503v.m146498b(companion2.m150370a())).m146486e(listM123530q).m146484c();
        C51043v7.Companion companion3 = C51043v7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, new C46499t.a("getLinkCoachMark", C46503v.m146498b(companion3.m161030a())).m146486e(listM123530q2).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50869uc.INSTANCE.m159077a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("toolboxButton", C46503v.m146498b(companion2.m150370a())).m146486e(listM123530q4).m146484c(), new C46499t.a("toolboxCoachMark", C46503v.m146498b(companion3.m161030a())).m146486e(listM123530q5).m146484c(), new C46499t.a("statsButton", C46503v.m146498b(companion2.m150370a())).m146486e(listM123530q6).m146484c(), new C46499t.a("statsCoachMark", C46503v.m146498b(companion3.m161030a())).m146486e(listM123530q7).m146484c(), new C46499t.a("addToCollectionButton", companion2.m150370a()).m146486e(listM123530q8).m146484c(), new C46499t.a("addToCollectionCoachMark", companion3.m161030a()).m146486e(listM123530q9).m146484c(), new C46499t.a("addTravelVideoButton", companion2.m150370a()).m146486e(listM123530q12).m146484c(), new C46499t.a("addTravelVideoCoachMark", companion3.m161030a()).m146486e(listM123530q13).m146484c());
        f173998p = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136899a() {
        return __root;
    }
}
