package p683vw;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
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
import md0.jq4;
import md0.pr4;
import md0.qr4;
import md0.sq4;
import md0.th1;
import md0.tq4;
import md0.uq4;
import md0.vp0;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43680x;
import p493ou.C58371h;

/* compiled from: OneKeyStandardMessagingCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lvw/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onMark", "d", "__onIllustration", "e", "__graphic", PhoneLaunchActivity.TAG, "__rightIcon", "g", "__resource", "h", "__analytics", "i", "__action", "j", "__links", "k", "__resource1", "l", "__analytics1", "m", "__onUILinkAction", "n", "__action1", "o", "__onUIPrimaryButton", "p", "__resource2", "q", "__analytics2", "r", "__onUILinkAction1", "s", "__action2", "t", "__onUITertiaryButton", "u", "__buttons", Defaults.ABLY_VERSION_PARAM, "__impressionTracking", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vw.g */
/* loaded from: classes15.dex */
public final class C78462g {

    /* renamed from: a */
    @NotNull
    public static final C78462g f321425a = new C78462g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __links;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUILinkAction;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource2;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics2;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUILinkAction1;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action2;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUITertiaryButton;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __onIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMark = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __onIllustration = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q2).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q3).m146494a());
        __graphic = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __rightIcon = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q6;
        uq4.Companion companion2 = uq4.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("target", C46503v.m146498b(companion2.m159326a())).m146484c();
        pr4.Companion companion3 = pr4.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("resource", C46503v.m146498b(companion3.m155782a())).m146486e(listM123518e).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("analytics", C46503v.m146498b(companion4.m147017a())).m146486e(listM123530q6).m146484c());
        __action = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q7).m146484c());
        __links = listM123530q8;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource1 = listM123518e2;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __analytics1 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("target", C46503v.m146498b(companion2.m159326a())).m146484c(), new C46499t.a("resource", C46503v.m146498b(companion3.m155782a())).m146486e(listM123518e2).m146484c(), new C46499t.a("analytics", C46503v.m146498b(companion4.m147017a())).m146486e(listM123530q9).m146484c());
        __onUILinkAction = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(listM123530q10).m146494a());
        __action1 = listM123530q11;
        jq4.Companion companion5 = jq4.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("action", companion5.m152290a()).m146486e(listM123530q11).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onUIPrimaryButton = listM123530q12;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource2 = listM123518e3;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __analytics2 = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("target", C46503v.m146498b(companion2.m159326a())).m146484c(), new C46499t.a("resource", C46503v.m146498b(companion3.m155782a())).m146486e(listM123518e3).m146484c(), new C46499t.a("analytics", C46503v.m146498b(companion4.m147017a())).m146486e(listM123530q13).m146484c());
        __onUILinkAction1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(listM123530q14).m146494a());
        __action2 = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("action", companion5.m152290a()).m146486e(listM123530q15).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onUITertiaryButton = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123530q12).m146494a(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(listM123530q16).m146494a(), new C46501u.a("InsurTechExperienceDialogTrigger", C41062e.m123518e("InsurTechExperienceDialogTrigger")).m146496c(C58371h.f232246a.m182639a()).m146494a());
        __buttons = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impressionTracking = listM123530q18;
        __root = C41063f.m123530q(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q4).m146484c(), new C46499t.a("rightIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q5).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_LINKS, C46503v.m146497a(C46503v.m146498b(vp0.INSTANCE.m161314a()))).m146486e(listM123530q8).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146497a(C46503v.m146498b(bl0.INSTANCE.m147853a()))).m146486e(listM123530q17).m146484c(), new C46499t.a("background", companion.m149368a()).m146484c(), new C46499t.a("impressionTracking", companion4.m147017a()).m146486e(listM123530q18).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m246347a() {
        return __root;
    }
}
