package sd0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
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
import md0.C47943g6;
import md0.C48491iu;
import md0.EnumC46996bm;
import md0.EnumC51124vm;
import md0.a10;
import md0.ad2;
import md0.bf1;
import md0.bl0;
import md0.c05;
import md0.dn1;
import md0.ef1;
import md0.eh1;
import md0.en1;
import md0.f05;
import md0.fn1;
import md0.g05;
import md0.gk0;
import md0.gm2;
import md0.gn1;
import md0.gz2;
import md0.h05;
import md0.hk0;
import md0.hz2;
import md0.i10;
import md0.iz1;
import md0.j05;
import md0.ks2;
import md0.o43;
import md0.qh1;
import md0.qr4;
import md0.rn1;
import md0.sq4;
import md0.th1;
import md0.uh1;
import md0.v33;
import md0.vh1;
import md0.vr0;
import md0.xm1;
import md0.xr2;
import md0.xw1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31937r1;
import py.C61618q0;
import rd0.C64049a;
import rd0.C64051c;
import rd0.C64052d;
import rd0.C64053e;
import rd0.C64054f;

/* compiled from: VideoExperienceCarousalQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bd\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0007R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0007R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0007R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0007R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0007R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0007R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0007R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0007R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0007R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0007R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0007R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0007R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0007R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0007R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0007\u001a\u0004\bf\u0010g¨\u0006i"}, m122960d2 = {"Lsd0/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cta", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onMark", "d", "__brand", "e", "__brandLogo", PhoneLaunchActivity.TAG, "__immersiveView", "g", "__interactionAnalyticsList", "h", "__impressionAnalyticsList", "i", "__interactionAnalyticsV2", "j", "__carouselPresented", "k", "__impressionAnalyticsV2", "l", "__impressionAnalytics", "m", "__leftSwipeAnalytics", "n", "__rightSwipeAnalytics", "o", "__watchAllAnalytics", "p", "__badge", "q", "__rating", "r", "__clickAnalytics", "s", "__impressionAnalytics1", "t", "__interactionAnalytics", "u", "__image", Defaults.ABLY_VERSION_PARAM, "__icon", "w", "__avatar", "x", "__clickAnalytics1", "y", "__affiliateProfile", "z", "__helperScreenControls", "A", "__moreOptionControls", "B", "__pagingControls", "C", "__videoControls", "D", "__immersiveViewControls", "E", "__price1", "F", "__priceInfo", "G", "__badge1", "H", "__rating1", "I", "__postSummary", "J", "__interactionAnalytics1", "K", "__analytics", "L", "__icon1", "M", "__button", "N", "__deeplink", "O", "__progressionBar", "P", "__immersiveViewElement", "Q", "__interactionAnalyticsList1", "R", "__impressionAnalyticsList1", "S", "__interactionAnalyticsV21", "T", "__impressionAnalyticsV21", "U", "__videoElements", "V", "__videoExperienceCarousal", "W", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sd0.a */
/* loaded from: classes17.dex */
public final class C68262a {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreOptionControls;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pagingControls;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoControls;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __immersiveViewControls;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price1;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInfo;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge1;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating1;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __postSummary;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalytics1;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __deeplink;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __progressionBar;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __immersiveViewElement;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalyticsList1;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalyticsList1;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalyticsV21;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalyticsV21;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoElements;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoExperienceCarousal;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: X */
    public static final int f273179X;

    /* renamed from: a */
    @NotNull
    public static final C68262a f273180a = new C68262a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cta;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brand;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandLogo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __immersiveView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalyticsList;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalyticsList;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalyticsV2;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carouselPresented;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalyticsV2;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftSwipeAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightSwipeAnalytics;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __watchAllAnalytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics1;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalytics;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __avatar;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics1;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliateProfile;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helperScreenControls;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __cta = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMark = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q2).m146494a());
        __brand = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("brand", C46503v.m146498b(sq4.INSTANCE.m158149a())).m146486e(listM123530q3).m146484c(), new C46499t.a("subTitle", C46503v.m146498b(companion.m149368a())).m146484c());
        __brandLogo = listM123530q4;
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("autoPlayEnabled", companion2.m162790a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("brandLogo", C48491iu.INSTANCE.m151791a()).m146486e(listM123530q4).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a(OTUXParamsKeys.OT_UX_HEIGHT, companion3.m147782a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("helperScreenText", companion.m149368a()).m146484c();
        qr4.Companion companion4 = qr4.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("helperScreenUrl", companion4.m156363a()).m146484c(), new C46499t.a("navigationType", fn1.INSTANCE.m150076a()).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_WIDTH, companion3.m147782a()).m146484c());
        __immersiveView = listM123530q5;
        C46499t c46499tM146484c5 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent"));
        C64049a c64049a = C64049a.f255454a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c5, aVar.m146496c(c64049a.m199222a()).m146494a());
        __interactionAnalyticsList = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent")).m146496c(c64049a.m199222a()).m146494a());
        __impressionAnalyticsList = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InteractionAnalyticsV2", C41062e.m123518e("InteractionAnalyticsV2")).m146496c(C64053e.f255482a.m199226a()).m146494a());
        __interactionAnalyticsV2 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceImpressionAnalyticEvent", C41062e.m123518e("VideoExperienceImpressionAnalyticEvent")).m146496c(C64054f.f255488a.m199227a()).m146494a());
        __carouselPresented = listM123530q9;
        g05.Companion companion5 = g05.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("carouselPresented", companion5.m150260a()).m146486e(listM123530q9).m146484c());
        __impressionAnalyticsV2 = listM123518e;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, companion.m149368a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __impressionAnalytics = listM123530q10;
        vr0.Companion companion6 = vr0.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __leftSwipeAnalytics = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __rightSwipeAnalytics = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __watchAllAnalytics = listM123530q13;
        C46499t c46499tM146484c6 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge"));
        C31937r1 c31937r1 = C31937r1.f120029a;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c6, aVar2.m146496c(c31937r1.m94624a()).m146494a());
        __badge = listM123530q14;
        hk0.Companion companion7 = hk0.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("badge", C46503v.m146498b(companion7.m151098a())).m146486e(listM123530q14).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c());
        __rating = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __clickAnalytics = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, companion.m149368a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __impressionAnalytics1 = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent")).m146496c(c64049a.m199222a()).m146494a());
        __interactionAnalytics = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(companion4.m156363a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, EnumC46996bm.INSTANCE.m147866a()).m146484c());
        __image = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("spotLight", vh1.INSTANCE.m161180a()).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", uh1.INSTANCE.m159157a()).m146484c());
        __icon = listM123530q20;
        C46499t c46499tM146484c7 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q19).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("border", C46503v.m146498b(companion2.m162790a())).m146484c();
        th1.Companion companion8 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(c46499tM146484c7, c46499tM146484c8, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion8.m158586a()).m146486e(listM123530q20).m146484c(), new C46499t.a("size", EnumC51124vm.INSTANCE.m161252a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __avatar = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __clickAnalytics1 = listM123530q22;
        h05.Companion companion9 = h05.INSTANCE;
        C46499t c46499tM146484c9 = new C46499t.a("interactionAnalytics", companion9.m150828a()).m146486e(listM123530q18).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("avatar", C46503v.m146498b(gk0.INSTANCE.m150576a())).m146486e(listM123530q21).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("shopName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("shopUrl", companion4.m156363a()).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("avatarAccessibility", companion.m149368a()).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("legalDisclaimer", companion.m149368a()).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("legalDisclaimerAccessibility", companion.m149368a()).m146484c();
        a10.Companion companion10 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, new C46499t.a("clickAnalytics", C46503v.m146498b(companion10.m147017a())).m146486e(listM123530q22).m146484c());
        __affiliateProfile = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("closeActionAccessibility", companion.m149368a()).m146484c(), new C46499t.a("openActionAccessibility", companion.m149368a()).m146484c());
        __helperScreenControls = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("closeAccessibility", companion.m149368a()).m146484c(), new C46499t.a("hideAccessibility", companion.m149368a()).m146484c(), new C46499t.a("hideAccessibleControlsText", companion.m149368a()).m146484c(), new C46499t.a("hideActionAccessibility", companion.m149368a()).m146484c(), new C46499t.a("showAccessibility", companion.m149368a()).m146484c(), new C46499t.a("showAccessibleControlsText", companion.m149368a()).m146484c(), new C46499t.a("showActionAccessibility", companion.m149368a()).m146484c());
        __moreOptionControls = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("nextAccessibility", companion.m149368a()).m146484c(), new C46499t.a("nextDisabledAccessibility", companion.m149368a()).m146484c(), new C46499t.a("previousAccessibility", companion.m149368a()).m146484c(), new C46499t.a("previousDisabledAccessibility", companion.m149368a()).m146484c());
        __pagingControls = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("moreOptionsAccessibility", companion.m149368a()).m146484c(), new C46499t.a("soundOffAccessibility", companion.m149368a()).m146484c(), new C46499t.a("soundOnAccessibility", companion.m149368a()).m146484c(), new C46499t.a("videoPausedAccessibility", companion.m149368a()).m146484c(), new C46499t.a("videoPlayingAccessibility", companion.m149368a()).m146484c());
        __videoControls = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("closeAccessibility", companion.m149368a()).m146484c(), new C46499t.a("helperScreenControls", C46503v.m146498b(eh1.INSTANCE.m149412a())).m146486e(listM123530q24).m146484c(), new C46499t.a("moreOptionControls", C46503v.m146498b(ad2.INSTANCE.m147192a())).m146486e(listM123530q25).m146484c(), new C46499t.a("pagingControls", C46503v.m146498b(gm2.INSTANCE.m150607a())).m146486e(listM123530q26).m146484c(), new C46499t.a("videoControls", C46503v.m146498b(c05.INSTANCE.m148080a())).m146486e(listM123530q27).m146484c());
        __immersiveViewControls = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, companion.m149368a()).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, companion.m149368a()).m146484c(), new C46499t.a("priceDescription", companion.m149368a()).m146484c(), new C46499t.a("totalPrice", companion.m149368a()).m146484c());
        __price1 = listM123530q29;
        List<AbstractC46511z> listM123530q30 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCardPriceSection", C41062e.m123518e("LodgingCardPriceSection")).m146496c(C61618q0.f245054a.m192331a()).m146494a());
        __priceInfo = listM123530q30;
        List<AbstractC46511z> listM123530q31 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(c31937r1.m94624a()).m146494a());
        __badge1 = listM123530q31;
        List<AbstractC46511z> listM123530q32 = C41063f.m123530q(new C46499t.a("badge", C46503v.m146498b(companion7.m151098a())).m146486e(listM123530q31).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c());
        __rating1 = listM123530q32;
        C46499t c46499tM146484c16 = new C46499t.a("description", companion.m149368a()).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a(AppsFlyerConstants.PRICE, ks2.INSTANCE.m152880a()).m146486e(listM123530q29).m146484c();
        C46499t c46499tM146484c18 = new C46499t.a("priceInfo", iz1.INSTANCE.m151864a()).m146486e(listM123530q30).m146484c();
        C46499t c46499tM146484c19 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        C46499t c46499tM146484c20 = new C46499t.a("primaryText", companion.m149368a()).m146484c();
        o43.Companion companion11 = o43.INSTANCE;
        List<AbstractC46511z> listM123530q33 = C41063f.m123530q(c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, c46499tM146484c19, c46499tM146484c20, new C46499t.a("rating", companion11.m154846a()).m146486e(listM123530q32).m146484c(), new C46499t.a("secondaryText", companion.m149368a()).m146484c());
        __postSummary = listM123530q33;
        List<AbstractC46511z> listM123530q34 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent")).m146496c(c64049a.m199222a()).m146494a());
        __interactionAnalytics1 = listM123530q34;
        List<AbstractC46511z> listM123530q35 = C41063f.m123530q(new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion6.m161353a()).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q35;
        List<AbstractC46511z> listM123530q36 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon1 = listM123530q36;
        List<AbstractC46511z> listM123530q37 = C41063f.m123530q(new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("analytics", companion10.m147017a()).m146486e(listM123530q35).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion8.m158586a()).m146486e(listM123530q36).m146484c());
        __button = listM123530q37;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __deeplink = listM123518e2;
        C46499t c46499tM146484c21 = new C46499t.a("interactionAnalytics", companion9.m150828a()).m146486e(listM123530q34).m146484c();
        C46499t c46499tM146484c22 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c23 = new C46499t.a("action", C46503v.m146498b(hz2.INSTANCE.m151343a())).m146484c();
        C46499t c46499tM146484c24 = new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q37).m146484c();
        qh1.Companion companion12 = qh1.INSTANCE;
        List<AbstractC46511z> listM123530q38 = C41063f.m123530q(c46499tM146484c21, c46499tM146484c22, c46499tM146484c23, c46499tM146484c24, new C46499t.a("deeplink", companion12.m156200a()).m146486e(listM123518e2).m146484c());
        __progressionBar = listM123530q38;
        List<AbstractC46511z> listM123530q39 = C41063f.m123530q(new C46499t.a("contentOverlayAccessibility", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("actionAccessibility", companion.m149368a()).m146484c(), new C46499t.a("affiliateProfile", C47943g6.INSTANCE.m150354a()).m146486e(listM123530q23).m146484c(), new C46499t.a("immersiveViewControls", dn1.INSTANCE.m148976a()).m146486e(listM123530q28).m146484c(), new C46499t.a("postSummary", xr2.INSTANCE.m162451a()).m146486e(listM123530q33).m146484c(), new C46499t.a("progressionBar", gz2.INSTANCE.m150798a()).m146486e(listM123530q38).m146484c());
        __immersiveViewElement = listM123530q39;
        List<AbstractC46511z> listM123530q40 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent")).m146496c(c64049a.m199222a()).m146494a());
        __interactionAnalyticsList1 = listM123530q40;
        List<AbstractC46511z> listM123530q41 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceAnalyticEvent", C41063f.m123530q("VideoExperienceImpressionAnalyticEvent", "VideoExperienceInteractionAnalyticEvent")).m146496c(c64049a.m199222a()).m146494a());
        __impressionAnalyticsList1 = listM123530q41;
        List<AbstractC46511z> listM123530q42 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InteractionAnalyticsV2", C41062e.m123518e("InteractionAnalyticsV2")).m146496c(C64052d.f255468a.m199225a()).m146494a());
        __interactionAnalyticsV21 = listM123530q42;
        List<AbstractC46511z> listM123530q43 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ImpressionAnalyticsV2", C41062e.m123518e("ImpressionAnalyticsV2")).m146496c(C64051c.f255460a.m199224a()).m146494a());
        __impressionAnalyticsV21 = listM123530q43;
        C46499t c46499tM146484c25 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        C46499t c46499tM146484c26 = new C46499t.a("fullVideoUrl", C46503v.m146498b(companion4.m156363a())).m146484c();
        C46499t c46499tM146484c27 = new C46499t.a("numberOfViews", C46503v.m146498b(companion3.m147782a())).m146484c();
        C46499t c46499tM146484c28 = new C46499t.a(AppsFlyerConstants.PRICE, companion.m149368a()).m146484c();
        C46499t c46499tM146484c29 = new C46499t.a("propertyName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c30 = new C46499t.a("propertyId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c31 = new C46499t.a("videoId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c32 = new C46499t.a("rating", companion11.m154846a()).m146486e(listM123530q15).m146484c();
        C46499t c46499tM146484c33 = new C46499t.a("regionName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c34 = new C46499t.a("shortVideoUrl", C46503v.m146498b(companion4.m156363a())).m146484c();
        C46499t c46499tM146484c35 = new C46499t.a("videoTitle", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c36 = new C46499t.a("clickAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion10.m147017a())))).m146486e(listM123530q16).m146484c();
        i10.Companion companion13 = i10.INSTANCE;
        C46499t c46499tM146484c37 = new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion13.m151380a())))).m146486e(listM123530q17).m146484c();
        C46499t c46499tM146484c38 = new C46499t.a("immersiveViewElement", C46503v.m146498b(en1.INSTANCE.m149506a())).m146486e(listM123530q39).m146484c();
        C46499t c46499tM146484c39 = new C46499t.a("interactionAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion9.m150828a()))).m146486e(listM123530q40).m146484c();
        C46499t c46499tM146484c40 = new C46499t.a("impressionAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion5.m150260a()))).m146486e(listM123530q41).m146484c();
        xw1.Companion companion14 = xw1.INSTANCE;
        C46499t c46499tM146484c41 = new C46499t.a("interactionAnalyticsV2", companion14.m162521a()).m146486e(listM123530q42).m146484c();
        rn1.Companion companion15 = rn1.INSTANCE;
        List<AbstractC46511z> listM123530q44 = C41063f.m123530q(c46499tM146484c25, c46499tM146484c26, c46499tM146484c27, c46499tM146484c28, c46499tM146484c29, c46499tM146484c30, c46499tM146484c31, c46499tM146484c32, c46499tM146484c33, c46499tM146484c34, c46499tM146484c35, c46499tM146484c36, c46499tM146484c37, c46499tM146484c38, c46499tM146484c39, c46499tM146484c40, c46499tM146484c41, new C46499t.a("impressionAnalyticsV2", companion15.m156873a()).m146486e(listM123530q43).m146484c());
        __videoElements = listM123530q44;
        List<AbstractC46511z> listM123530q45 = C41063f.m123530q(new C46499t.a("videoIndex", companion3.m147782a()).m146484c(), new C46499t.a("watchAllText", companion.m149368a()).m146484c(), new C46499t.a("cta", companion12.m156200a()).m146486e(listM123530q).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("immersiveView", C46503v.m146498b(gn1.INSTANCE.m150617a())).m146486e(listM123530q5).m146484c(), new C46499t.a("interactionAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion9.m150828a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("impressionAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion5.m150260a()))).m146486e(listM123530q7).m146484c(), new C46499t.a("interactionAnalyticsV2", companion14.m162521a()).m146486e(listM123530q8).m146484c(), new C46499t.a("impressionAnalyticsV2", companion15.m156873a()).m146486e(listM123518e).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(companion13.m151380a())).m146486e(listM123530q10).m146484c(), new C46499t.a("leftSwipeAnalytics", C46503v.m146498b(companion10.m147017a())).m146486e(listM123530q11).m146484c(), new C46499t.a("rightSwipeAnalytics", C46503v.m146498b(companion10.m147017a())).m146486e(listM123530q12).m146484c(), new C46499t.a("watchAllAnalytics", C46503v.m146498b(companion10.m147017a())).m146486e(listM123530q13).m146484c(), new C46499t.a("videoElements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(j05.INSTANCE.m151901a())))).m146486e(listM123530q44).m146484c());
        __videoExperienceCarousal = listM123530q45;
        C46499t.a aVar3 = new C46499t.a("videoExperienceCarousal", f05.INSTANCE.m149711a());
        v33.Companion companion16 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion16.m160285Bc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion16.m160299Cc()).m146463b(new C46464b0("videoExperienceCarousalRequest")).m146462a())).m146486e(listM123530q45).m146484c());
        f273179X = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214162a() {
        return __root;
    }
}
