package p288he;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bl0;
import md0.ef1;
import md0.fl0;
import md0.gm0;
import md0.hn0;
import md0.jq4;
import md0.pr4;
import md0.qh1;
import md0.sq4;
import md0.th1;
import md0.tq4;
import md0.uq4;
import md0.vp0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43679w;
import p405le.C43680x;
import p405le.C43681y;

/* compiled from: EgdsStandardMessagingCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lhe/t1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onIcon", "d", "__url", "e", "__onMark", PhoneLaunchActivity.TAG, "__onIllustration", "g", "__graphic", "h", "__rightIcon", "i", "__resource", "j", "__action", "k", "__links", "l", "__resource1", "m", "__analytics", "n", "__onUILinkAction", "o", "__action1", "p", "__onUIPrimaryButton", "q", "__buttons", "r", "__impressionTracking", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: he.t1 */
/* loaded from: classes12.dex */
public final class C31945t1 {

    /* renamed from: a */
    @NotNull
    public static final C31945t1 f120060a = new C31945t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismiss;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __url;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __links;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUILinkAction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSDismissAction", C41062e.m123518e("EGDSDismissAction")).m146496c(C31872b0.f119816a.m94559a()).m146494a());
        __dismiss = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __onIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HttpURI", C41062e.m123518e("HttpURI")).m146496c(C43679w.f174890a.m137115a()).m146494a());
        __url = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", qh1.INSTANCE.m156200a()).m146482a("markUrl").m146486e(listM123530q3).m146484c());
        __onMark = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(C43681y.f174894a.m137117a()).m146494a());
        __onIllustration = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q2).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q4).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q5).m146494a());
        __graphic = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __rightIcon = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource = listM123518e;
        uq4.Companion companion2 = uq4.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("target", C46503v.m146498b(companion2.m159326a())).m146484c();
        pr4.Companion companion3 = pr4.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("resource", C46503v.m146498b(companion3.m155782a())).m146486e(listM123518e).m146484c());
        __action = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("size", C46503v.m146498b(hn0.INSTANCE.m151153a())).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q8).m146484c());
        __links = listM123530q9;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource1 = listM123518e2;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q10;
        C46499t c46499tM146484c4 = new C46499t.a("target", C46503v.m146498b(companion2.m159326a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("resource", C46503v.m146498b(companion3.m155782a())).m146482a("buttonLinkResource").m146486e(listM123518e2).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("analytics", C46503v.m146498b(companion4.m147017a())).m146486e(listM123530q10).m146484c());
        __onUILinkAction = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(listM123530q11).m146494a());
        __action1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("action", jq4.INSTANCE.m152290a()).m146482a("buttonAction").m146486e(listM123530q12).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onUIPrimaryButton = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123530q13).m146494a());
        __buttons = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impressionTracking = listM123530q15;
        __root = C41063f.m123530q(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("dismiss", gm0.INSTANCE.m150603a()).m146486e(listM123530q).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q6).m146484c(), new C46499t.a("rightIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q7).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_LINKS, C46503v.m146497a(C46503v.m146498b(vp0.INSTANCE.m161314a()))).m146486e(listM123530q9).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146497a(C46503v.m146498b(bl0.INSTANCE.m147853a()))).m146486e(listM123530q14).m146484c(), new C46499t.a("background", companion.m149368a()).m146484c(), new C46499t.a("impressionTracking", companion4.m147017a()).m146486e(listM123530q15).m146484c(), new C46499t.a("themes", C46503v.m146497a(C46503v.m146498b(fl0.INSTANCE.m150036a()))).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m94632a() {
        return __root;
    }
}
