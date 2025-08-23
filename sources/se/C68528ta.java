package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import md0.C49073ln;
import md0.ef1;
import md0.if2;
import md0.jf2;
import md0.le2;
import md0.pe2;
import md0.pr4;
import md0.qe2;
import md0.qr4;
import md0.se2;
import md0.sf2;
import md0.th1;
import md0.xe2;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43674s0;

/* compiled from: SduiInlineNotificationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lse/ta;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__body", "d", "__title1", "e", "__body1", PhoneLaunchActivity.TAG, "__onNotificationMultiBody", "g", "__subBody", "h", "__uri", "i", "__actions", "j", "__containerLink", "k", "__uri1", "l", "__actions1", "m", "__icon", "n", "__links", "o", "__revealActions", "p", "__icon1", "q", "__legalText", "r", "__logo", "s", "__icon2", "t", "__actions2", "u", "__dismiss", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.ta */
/* loaded from: classes13.dex */
public final class C68528ta {

    /* renamed from: a */
    @NotNull
    public static final C68528ta f274582a = new C68528ta();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onNotificationMultiBody;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subBody;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uri;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __containerLink;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uri1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __links;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __revealActions;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legalText;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __logo;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon2;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions2;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismiss;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: w */
    public static final int f274604w;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("NotificationPhrase", C41062e.m123518e("NotificationPhrase"));
        C68564wa c68564wa = C68564wa.f274758a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68564wa.m214472a()).m146494a());
        __title = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationPhrase", C41062e.m123518e("NotificationPhrase")).m146496c(c68564wa.m214472a()).m146494a());
        __body = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __title1 = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __body1 = listM123518e2;
        if2.Companion companion2 = if2.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion2.m151594a())).m146486e(listM123518e).m146484c(), new C46499t.a("body", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m151594a())))).m146486e(listM123518e2).m146484c());
        __onNotificationMultiBody = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationMultiBody", C41062e.m123518e("NotificationMultiBody")).m146496c(listM123530q3).m146494a());
        __subBody = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(C43674s0.f174879a.m137110a()).m146494a());
        __uri = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("NotificationAction", C41063f.m123530q("NotificationAnalytics", "NotificationAnalyticsEgClickstream", "NotificationCookie", "NotificationMarketing", "NotificationSchema", "NotificationSpecifications"));
        C68540ua c68540ua = C68540ua.f274659a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c68540ua.m214448a()).m146494a());
        __actions = listM123530q6;
        pr4.Companion companion3 = pr4.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("uri", companion3.m155782a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("target", xe2.INSTANCE.m162264a()).m146484c();
        le2.Companion companion4 = le2.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(companion4.m153231a()))).m146486e(listM123530q6).m146484c());
        __containerLink = listM123530q7;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __uri1 = listM123518e3;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationAction", C41063f.m123530q("NotificationAnalytics", "NotificationAnalyticsEgClickstream", "NotificationCookie", "NotificationMarketing", "NotificationSchema", "NotificationSpecifications")).m146496c(c68540ua.m214448a()).m146494a());
        __actions1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123530q9;
        C46499t c46499tM146484c5 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("uri", companion3.m155782a()).m146486e(listM123518e3).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("id", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(companion4.m153231a()))).m146486e(listM123530q8).m146484c();
        th1.Companion companion5 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion5.m158586a()).m146486e(listM123530q9).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c());
        __links = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationAction", C41063f.m123530q("NotificationAnalytics", "NotificationAnalyticsEgClickstream", "NotificationCookie", "NotificationMarketing", "NotificationSchema", "NotificationSpecifications")).m146496c(c68540ua.m214448a()).m146494a());
        __revealActions = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C68552va.f274710a.m214460a()).m146494a());
        __icon1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationPhrase", C41062e.m123518e("NotificationPhrase")).m146496c(c68564wa.m214472a()).m146494a());
        __legalText = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __logo = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon2 = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NotificationAction", C41063f.m123530q("NotificationAnalytics", "NotificationAnalyticsEgClickstream", "NotificationCookie", "NotificationMarketing", "NotificationSchema", "NotificationSpecifications")).m146496c(c68540ua.m214448a()).m146494a());
        __actions2 = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion5.m158586a())).m146486e(listM123530q15).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(companion4.m153231a()))).m146486e(listM123530q16).m146484c());
        __dismiss = listM123530q17;
        __root = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(sf2.INSTANCE.m157968a())).m146484c(), new C46499t.a("title", companion2.m151594a()).m146486e(listM123530q).m146484c(), new C46499t.a("body", C46503v.m146497a(C46503v.m146498b(companion2.m151594a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("subBody", C46503v.m146497a(C46503v.m146498b(C49073ln.INSTANCE.m153349a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("containerLink", qe2.INSTANCE.m156164a()).m146486e(listM123530q7).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_LINKS, C46503v.m146497a(C46503v.m146498b(jf2.INSTANCE.m152139a()))).m146486e(listM123530q10).m146484c(), new C46499t.a("revealActions", C46503v.m146497a(C46503v.m146498b(companion4.m153231a()))).m146486e(listM123530q11).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion5.m158586a()).m146486e(listM123530q12).m146484c(), new C46499t.a("legalText", companion2.m151594a()).m146486e(listM123530q13).m146484c(), new C46499t.a("logo", xm1.INSTANCE.m162376a()).m146486e(listM123530q14).m146484c(), new C46499t.a("dismiss", se2.INSTANCE.m157953a()).m146486e(listM123530q17).m146484c(), new C46499t.a("animationType", C46503v.m146498b(pe2.INSTANCE.m155612a())).m146484c());
        f274604w = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214436a() {
        return __root;
    }
}
