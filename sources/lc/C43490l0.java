package lc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46911b7;
import md0.C47539e8;
import md0.C47584eg;
import md0.C47745f8;
import md0.C47949g7;
import md0.C48180hb;
import md0.C49611o8;
import md0.C49654og;
import md0.C50673td;
import md0.C51282wd;
import md0.C51449x6;
import md0.C51873z7;
import md0.ef1;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCollectionDetailsSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Llc/l0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__confirmDeleteDialog", "d", "__description", "e", "__dismissButton", PhoneLaunchActivity.TAG, "__editCollectionForm", "g", "__options", "h", "__footer", "i", "__heroImage", "j", "__impressionAnalytics", "k", "__items", "l", "__menu", "m", "__menuIconButton", "n", "__shareIconButton", "o", "__value", "p", "__visibilityTypeToConfirmDialogMap", "q", "__visibilityTypeMenu", "r", "__visibilityInterstitial", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.l0 */
/* loaded from: classes12.dex */
public final class C43490l0 {

    /* renamed from: a */
    @NotNull
    public static final C43490l0 f173940a = new C43490l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __confirmDeleteDialog;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __editCollectionForm;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heroImage;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __menu;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __menuIconButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shareIconButton;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __value;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visibilityTypeToConfirmDialogMap;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visibilityTypeMenu;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visibilityInterstitial;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: t */
    public static final int f173959t;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBadge", C41062e.m123518e("AffiliatesBadge")).m146496c(C43585x.f174521a.m136989a()).m146494a());
        __badges = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesDialog", C41062e.m123518e("AffiliatesDialog"));
        C43531q1 c43531q1 = C43531q1.f174196a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43531q1.m136935a()).m146494a());
        __confirmDeleteDialog = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableText", C41062e.m123518e("AffiliatesSpannableText")).m146496c(C43400a5.f173468a.m136804a()).m146494a());
        __description = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton"));
        C43412c c43412c = C43412c.f173525a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43412c.m136816a()).m146494a());
        __dismissButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCollectionForm", C41062e.m123518e("AffiliatesCollectionForm")).m146496c(C43568u6.f174409a.m136972a()).m146494a());
        __editCollectionForm = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesMessagingCard", C41062e.m123518e("AffiliatesMessagingCard")).m146496c(C43461h3.f173792a.m136865a()).m146494a());
        __options = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51282wd.INSTANCE.m161680a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c());
        __footer = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43560t6.f174376a.m136964a()).m146494a());
        __heroImage = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesAnalyticEvent", C41063f.m123530q("AffiliatesImpressionAnalyticEvent", "AffiliatesInteractionAnalyticEvent")).m146496c(C43561u.f174381a.m136965a()).m146494a());
        __impressionAnalytics = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCollectionItemCard", C41062e.m123518e("AffiliatesCollectionItemCard")).m146496c(C43538r0.f174244a.m136942a()).m146494a());
        __items = listM123530q10;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("AffiliatesMenu", C41062e.m123518e("AffiliatesMenu"));
        C43452g3 c43452g3 = C43452g3.f173733a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c43452g3.m136856a()).m146494a());
        __menu = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43412c.m136816a()).m146494a());
        __menuIconButton = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43412c.m136816a()).m146494a());
        __shareIconButton = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesDialog", C41062e.m123518e("AffiliatesDialog")).m146496c(c43531q1.m136935a()).m146494a());
        __value = listM123530q14;
        C46499t c46499tM146484c4 = new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c();
        C48180hb.Companion companion2 = C48180hb.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(c46499tM146484c4, new C46499t.a("value", C46503v.m146498b(companion2.m150984a())).m146486e(listM123530q14).m146484c());
        __visibilityTypeToConfirmDialogMap = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesMenu", C41062e.m123518e("AffiliatesMenu")).m146496c(c43452g3.m136856a()).m146494a());
        __visibilityTypeMenu = listM123530q16;
        C46499t c46499tM146484c5 = new C46499t.a("visibilityTypeToConfirmDialogMap", C46503v.m146497a(C46503v.m146498b(C49654og.INSTANCE.m155024a()))).m146486e(listM123530q15).m146484c();
        C50673td.Companion companion3 = C50673td.INSTANCE;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(c46499tM146484c5, new C46499t.a("visibilityTypeMenu", companion3.m158524a()).m146486e(listM123530q16).m146484c());
        __visibilityInterstitial = listM123530q17;
        C46499t c46499tM146484c6 = new C46499t.a("badges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46911b7.INSTANCE.m147674a())))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("collectionId", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("confirmDeleteDialog", companion2.m150984a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("description", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47584eg.INSTANCE.m149391a())))).m146486e(listM123530q3).m146484c();
        C47949g7.Companion companion4 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a("dismissButton", C46503v.m146498b(companion4.m150370a())).m146486e(listM123530q4).m146484c(), new C46499t.a("editCollectionForm", C47539e8.INSTANCE.m149273a()).m146486e(listM123530q5).m146484c(), new C46499t.a("footer", C51873z7.INSTANCE.m163254a()).m146486e(listM123530q7).m146484c(), new C46499t.a("heroImage", xm1.INSTANCE.m162376a()).m146486e(listM123530q8).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51449x6.INSTANCE.m162136a())))).m146486e(listM123530q9).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47745f8.INSTANCE.m149827a())))).m146486e(listM123530q10).m146484c(), new C46499t.a("menu", C46503v.m146498b(companion3.m158524a())).m146486e(listM123530q11).m146484c(), new C46499t.a("menuIconButton", companion4.m150370a()).m146486e(listM123530q12).m146484c(), new C46499t.a("shareIconButton", companion4.m150370a()).m146486e(listM123530q13).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("visibilityInterstitial", C49611o8.INSTANCE.m154898a()).m146486e(listM123530q17).m146484c());
        f173959t = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136894a() {
        return __root;
    }
}
