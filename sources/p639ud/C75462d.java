package p639ud;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.aj3;
import md0.ak3;
import md0.bi3;
import md0.bj3;
import md0.bl0;
import md0.ef1;
import md0.lo0;
import md0.pi3;
import md0.qr4;
import md0.rh3;
import md0.sh3;
import md0.th1;
import md0.uh1;
import md0.uh3;
import md0.up0;
import md0.wh1;
import md0.wh3;
import md0.xh3;
import md0.xj3;
import md0.xm1;
import md0.ye1;
import md0.ym0;
import md0.zj3;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;

/* compiled from: ProfileDetailsSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lud/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__avatar", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__country", "d", "__analytics", "e", "__onSocialConnectionsBackAction", PhoneLaunchActivity.TAG, "__action", "g", "__icon", "h", "__button", "i", "__backButton", "j", "__badge", "k", "__loyaltyBadge", "l", "__pill", "m", "__items", "n", "__interests", "o", "__impressionAnalytics", "p", "__image", "q", "__egdsImageCard", "r", "__places", "s", "__visitedPlaces", "t", "__travelerBio", "u", "__ctas", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ud.d */
/* loaded from: classes12.dex */
public final class C75462d {

    /* renamed from: a */
    @NotNull
    public static final C75462d f305568a = new C75462d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __avatar;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __country;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onSocialConnectionsBackAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyBadge;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pill;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interests;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egdsImageCard;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __places;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visitedPlaces;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerBio;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ctas;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: w */
    public static final int f305590w;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsAvatar", C41062e.m123518e("SocialConnectionsAvatar")).m146496c(C75471m.f305635a.m236640a()).m146494a());
        __avatar = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsCountry", C41062e.m123518e("SocialConnectionsCountry")).m146496c(C75467i.f305612a.m236636a()).m146494a());
        __country = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("SocialConnectionsAnalyticEvent", C41063f.m123530q("SocialConnectionsImpressionAnalyticEvent", "SocialConnectionsInteractionAnalyticEvent"));
        C75459a c75459a = C75459a.f305551a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c75459a.m236628a()).m146494a());
        __analytics = listM123530q3;
        rh3.Companion companion2 = rh3.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m156785a())))).m146486e(listM123530q3).m146484c());
        __onSocialConnectionsBackAction = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsBackAction", C41062e.m123518e("SocialConnectionsBackAction")).m146496c(listM123518e).m146494a());
        __action = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", uh1.INSTANCE.m159157a()).m146484c(), new C46499t.a("theme", wh1.INSTANCE.m161736a()).m146484c());
        __icon = listM123530q5;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q5).m146484c());
        __button = listM123518e2;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("action", C46503v.m146498b(xh3.INSTANCE.m162312a())).m146486e(listM123530q4).m146484c(), new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123518e2).m146484c());
        __backButton = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badge = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("badge", C46503v.m146498b(up0.INSTANCE.m159273a())).m146486e(listM123530q7).m146484c());
        __loyaltyBadge = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __pill = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pill", C46503v.m146498b(lo0.INSTANCE.m153374a())).m146486e(listM123530q9).m146484c());
        __items = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(aj3.INSTANCE.m147277a())))).m146486e(listM123530q10).m146484c());
        __interests = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsAnalyticEvent", C41063f.m123530q("SocialConnectionsImpressionAnalyticEvent", "SocialConnectionsInteractionAnalyticEvent")).m146496c(c75459a.m236628a()).m146494a());
        __impressionAnalytics = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __image = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q13).m146484c());
        __egdsImageCard = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("egdsImageCard", C46503v.m146498b(ym0.INSTANCE.m162906a())).m146486e(listM123530q14).m146484c());
        __places = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m156785a())))).m146486e(listM123530q12).m146484c(), new C46499t.a("places", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pi3.INSTANCE.m155664a())))).m146486e(listM123530q15).m146484c());
        __visitedPlaces = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsSpannableText", C41062e.m123518e("SocialConnectionsSpannableText")).m146496c(C75472n.f305639a.m236641a()).m146494a());
        __travelerBio = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialConnectionsSelfProfileDetailsCtas", C41062e.m123518e("SocialConnectionsSelfProfileDetailsCtas")).m146496c(C75464f.f305595a.m236633a()).m146494a(), new C46501u.a("SocialConnectionsOtherProfileDetailsCtas", C41062e.m123518e("SocialConnectionsOtherProfileDetailsCtas")).m146496c(C75460b.f305554a.m236629a()).m146494a());
        __ctas = listM123530q18;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("avatar", C46503v.m146498b(sh3.INSTANCE.m158005a())).m146486e(listM123530q).m146484c(), new C46499t.a("country", C46503v.m146498b(bi3.INSTANCE.m147825a())).m146486e(listM123530q2).m146484c(), new C46499t.a("fullName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("navigationTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("backButton", C46503v.m146498b(wh3.INSTANCE.m161741a())).m146486e(listM123530q6).m146484c(), new C46499t.a("loyaltyBadge", uh3.INSTANCE.m159161a()).m146486e(listM123530q8).m146484c(), new C46499t.a("interests", zj3.INSTANCE.m163427a()).m146486e(listM123530q11).m146484c(), new C46499t.a("visitedPlaces", ak3.INSTANCE.m147299a()).m146486e(listM123530q16).m146484c(), new C46499t.a("travelerBio", C46503v.m146498b(xj3.INSTANCE.m162340a())).m146486e(listM123530q17).m146484c(), new C46499t.a("ctas", C46503v.m146498b(bj3.INSTANCE.m147836a())).m146486e(listM123530q18).m146484c());
        f305590w = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236631a() {
        return __root;
    }
}
