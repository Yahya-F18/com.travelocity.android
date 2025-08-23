package p779yk;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import md0.C46664a2;
import md0.C46678a4;
import md0.C46878b2;
import md0.C47090c2;
import md0.C47300d2;
import md0.C47313d4;
import md0.C47521e5;
import md0.C47706f2;
import md0.C47902g0;
import md0.C47909g1;
import md0.C48113h0;
import md0.C48126h2;
import md0.C48138h4;
import md0.C48326i1;
import md0.C48964l4;
import md0.C49149m1;
import md0.C49370n3;
import md0.C49775p1;
import md0.C50001q3;
import md0.C50205r3;
import md0.C50411s3;
import md0.C50418s4;
import md0.C50815u2;
import md0.C51006v1;
import md0.C51013v2;
import md0.C51204w;
import md0.C51211w1;
import md0.C51431x3;
import md0.EnumC51642y3;
import md0.a10;
import md0.ec0;
import md0.ef1;
import md0.fm0;
import md0.gg0;
import md0.hk0;
import md0.k04;
import md0.l50;
import md0.pg0;
import md0.pr4;
import md0.qm0;
import md0.tc2;
import md0.th1;
import md0.v33;
import md0.ye1;
import md0.z82;
import md0.ze1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;
import p016ak.C1185f;
import p288he.C31937r1;
import p288he.C31960x1;
import p405le.C43643d;
import p405le.C43655j;
import p405le.C43674s0;
import p405le.C43680x;
import p405le.C43682z;
import p743xk.C83082f;
import p743xk.C83089h0;
import p743xk.C83100m0;
import p743xk.C83109r;
import p743xk.C83111s;
import p743xk.C83114t0;
import p743xk.C83125z;
import t30.C71480h4;

/* compiled from: AndroidActivityDetailsActivityInfoQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bd\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0007R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0007R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0007R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0007R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0007R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0007R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0007R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0007R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0007R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0007R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0007R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0007R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0007R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0007R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0007\u001a\u0004\bf\u0010g¨\u0006i"}, m122960d2 = {"Lyk/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__playPauseAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__thumbnail", "d", "__url", "e", "__onVideo", PhoneLaunchActivity.TAG, "__medias", "g", "__gallery", "h", "__loyaltyPoints", "i", "__redemption", "j", "__secondary", "k", "__badges", "l", "__promotion", "m", "__volumePricing", "n", "__features", "o", "__reviewRatingBadge", "p", "__reviewSuperlative", "q", "__closeAnalytics", "r", "__toolbar", "s", "__dialog", "t", "__trigger", "u", "__reviewCommentsDialog", Defaults.ABLY_VERSION_PARAM, "__reviewSummary", "w", "__activity", "x", "__coordinates", "y", "__region", "z", "__event", "A", "__coordinates1", "B", "__redemption1", "C", "__location", "D", "__pointsToRemember", "E", "__detailsSectionGroups", "F", "__loyaltyPointsValue", "G", "__features1", "H", "__presentation", "I", "__date", "J", "__availabilities", "K", "__feedbackFormAction", "L", "__directFeedbackLink", "M", "__offers", "N", "__price", "O", "__likelyToSellOut", "P", "__ticket", "Q", "__leadTicketView", "R", "__offersSummary", "S", "__saveItem", "T", "__navigationBar", "U", "__uisPayload", "V", "__activityInfo", "W", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk.i */
/* loaded from: classes13.dex */
public final class C85657i {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates1;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redemption1;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __location;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pointsToRemember;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsSectionGroups;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyPointsValue;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features1;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __presentation;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __availabilities;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __feedbackFormAction;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __directFeedbackLink;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offers;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __likelyToSellOut;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ticket;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadTicketView;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offersSummary;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItem;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigationBar;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uisPayload;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityInfo;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C85657i f353354a = new C85657i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __playPauseAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnail;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __url;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVideo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __medias;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __gallery;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyPoints;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redemption;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __promotion;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __volumePricing;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewRatingBadge;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSuperlative;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewCommentsDialog;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSummary;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activity;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __region;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __event;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __playPauseAnalytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __thumbnail = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(C43674s0.f174879a.m137110a()).m146494a());
        __url = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("playPauseAnalytics", companion2.m147017a()).m146486e(listM123530q).m146484c();
        pr4.Companion companion3 = pr4.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("thumbnail", companion3.m155782a()).m146486e(listM123518e).m146484c(), new C46499t.a("url", C46503v.m146498b(companion3.m155782a())).m146482a("videoUrl").m146486e(listM123530q2).m146484c());
        __onVideo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a(), new C46501u.a("Video", C41062e.m123518e("Video")).m146496c(listM123530q3).m146494a());
        __medias = listM123530q4;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("medias", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(z82.INSTANCE.m163272a())))).m146486e(listM123530q4).m146484c());
        __gallery = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __loyaltyPoints = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("type", EnumC51642y3.INSTANCE.m162635a()).m146484c());
        __redemption = listM123518e4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityBadge", C41062e.m123518e("ActivityBadge")).m146496c(C83082f.f342885a.m262291a()).m146494a());
        __secondary = listM123530q5;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("secondary", C48113h0.INSTANCE.m150811a()).m146486e(listM123530q5).m146484c());
        __badges = listM123518e5;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c4, aVar2.m146496c(c43680x.m137116a()).m146494a());
        __promotion = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __volumePricing = listM123530q7;
        th1.Companion companion4 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("promotion", companion4.m158586a()).m146486e(listM123530q6).m146484c(), new C46499t.a("volumePricing", companion4.m158586a()).m146486e(listM123530q7).m146484c());
        __features = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __reviewRatingBadge = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a());
        __reviewSuperlative = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __closeAnalytics = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("closeText", companion.m149368a()).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c());
        __toolbar = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("closeAnalytics", companion2.m147017a()).m146486e(listM123530q11).m146484c(), new C46499t.a("toolbar", C46503v.m146498b(fm0.INSTANCE.m150053a())).m146486e(listM123530q12).m146484c());
        __dialog = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityLinkDialogTrigger", C41062e.m123518e("ActivityLinkDialogTrigger")).m146496c(C83125z.f343151a.m262334a()).m146494a(), new C46501u.a("ActivityGraphicDialogTrigger", C41062e.m123518e("ActivityGraphicDialogTrigger")).m146496c(C83109r.f343055a.m262318a()).m146494a());
        __trigger = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("activityId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("dialog", C46503v.m146498b(qm0.INSTANCE.m156272a())).m146486e(listM123530q13).m146484c(), new C46499t.a("trigger", C46503v.m146498b(C48326i1.INSTANCE.m151378a())).m146486e(listM123530q14).m146484c());
        __reviewCommentsDialog = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("reviewRatingBadge", hk0.INSTANCE.m151098a()).m146486e(listM123530q9).m146484c(), new C46499t.a("reviewSuperlative", zp0.INSTANCE.m163516a()).m146486e(listM123530q10).m146484c(), new C46499t.a("reviewCommentsDialog", C47313d4.INSTANCE.m148670a()).m146486e(listM123530q15).m146484c());
        __reviewSummary = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("redemption", C51431x3.INSTANCE.m162083a()).m146482a("redemptionType").m146486e(listM123518e4).m146484c(), new C46499t.a("badges", C47521e5.INSTANCE.m149235a()).m146486e(listM123518e5).m146484c(), new C46499t.a("features", C46503v.m146498b(C48964l4.INSTANCE.m153083a())).m146486e(listM123530q8).m146484c(), new C46499t.a("reviewSummary", C48138h4.INSTANCE.m150890a()).m146486e(listM123530q16).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("thirdPartyPartnerName", companion.m149368a()).m146484c());
        __activity = listM123530q17;
        C46499t c46499tM146484c5 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("Coordinates", C41062e.m123518e("Coordinates"));
        C1176c c1176c = C1176c.f6008a;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c5, aVar3.m146496c(c1176c.m3721a()).m146494a());
        __coordinates = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("regionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("regionName", companion.m149368a()).m146484c());
        __region = listM123530q19;
        l50.Companion companion5 = l50.INSTANCE;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("coordinates", C46503v.m146498b(companion5.m153105a())).m146486e(listM123530q18).m146484c(), new C46499t.a("formattedAddress", companion.m149368a()).m146484c(), new C46499t.a("region", C46503v.m146498b(C46678a4.INSTANCE.m147067a())).m146486e(listM123530q19).m146484c());
        __event = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(c1176c.m3721a()).m146494a());
        __coordinates1 = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("formattedAddress", companion.m149368a()).m146484c(), new C46499t.a("coordinates", C46503v.m146498b(companion5.m153105a())).m146486e(listM123530q21).m146484c());
        __redemption1 = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(C49149m1.INSTANCE.m153591a())).m146486e(listM123530q20).m146484c(), new C46499t.a("redemption", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47706f2.INSTANCE.m149729a())))).m146486e(listM123530q22).m146484c());
        __location = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c());
        __pointsToRemember = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivitySectionGroup", C41062e.m123518e("ActivitySectionGroup")).m146496c(C83114t0.f343088a.m262323a()).m146494a());
        __detailsSectionGroups = listM123530q25;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c());
        __loyaltyPointsValue = listM123518e6;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityIcon", C41062e.m123518e("ActivityIcon")).m146496c(C83111s.f343065a.m262320a()).m146494a());
        __features1 = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pointsToRemember", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50001q3.INSTANCE.m155982a())))).m146486e(listM123530q24).m146484c(), new C46499t.a("detailsSectionGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50418s4.INSTANCE.m157119a())))).m146486e(listM123530q25).m146484c(), new C46499t.a("loyaltyPointsValue", tc2.INSTANCE.m158518a()).m146486e(listM123518e6).m146484c(), new C46499t.a("features", C46503v.m146497a(C46503v.m146498b(C51006v1.INSTANCE.m159476a()))).m146486e(listM123530q26).m146484c());
        __presentation = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("isoFormat", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(C43655j.f174798a.m137091a()).m146494a());
        __date = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("date", C46503v.m146498b(ec0.INSTANCE.m149322a())).m146486e(listM123530q28).m146484c(), new C46499t.a("isAvailable", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c());
        __availabilities = listM123530q29;
        List<AbstractC46511z> listM123530q30 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DirectFeedbackCallToAction", C41062e.m123518e("DirectFeedbackCallToAction")).m146496c(C1185f.f6058a.m3730a()).m146494a());
        __feedbackFormAction = listM123530q30;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("feedbackFormAction", C46503v.m146498b(gg0.INSTANCE.m150509a())).m146486e(listM123530q30).m146484c());
        __directFeedbackLink = listM123518e7;
        List<AbstractC46511z> listM123530q31 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityOffer", C41062e.m123518e("ActivityOffer")).m146496c(C83089h0.f342948a.m262298a()).m146494a());
        __offers = listM123530q31;
        List<AbstractC46511z> listM123530q32 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityPrice", C41062e.m123518e("ActivityPrice")).m146496c(C83100m0.f343009a.m262309a()).m146494a());
        __price = listM123530q32;
        List<AbstractC46511z> listM123518e8 = C41062e.m123518e(new C46499t.a("formatted", companion.m149368a()).m146484c());
        __likelyToSellOut = listM123518e8;
        List<AbstractC46511z> listM123530q33 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C50411s3.INSTANCE.m157105a()).m146486e(listM123530q32).m146484c(), new C46499t.a("likelyToSellOut", C47090c2.INSTANCE.m148096a()).m146486e(listM123518e8).m146484c());
        __ticket = listM123530q33;
        List<AbstractC46511z> listM123530q34 = C41063f.m123530q(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("ticket", C46503v.m146498b(C46664a2.INSTANCE.m147031a())).m146486e(listM123530q33).m146484c(), new C46499t.a("leadPriceMessages", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c());
        __leadTicketView = listM123530q34;
        List<AbstractC46511z> listM123518e9 = C41062e.m123518e(new C46499t.a("leadTicketView", C46503v.m146498b(C46878b2.INSTANCE.m147594a())).m146486e(listM123530q34).m146484c());
        __offersSummary = listM123518e9;
        List<AbstractC46511z> listM123530q35 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __saveItem = listM123530q35;
        List<AbstractC46511z> listM123518e10 = C41062e.m123518e(new C46499t.a("saveItem", k04.INSTANCE.m152472a()).m146486e(listM123530q35).m146484c());
        __navigationBar = listM123518e10;
        List<AbstractC46511z> listM123518e11 = C41062e.m123518e(new C46499t.a("detailsPayload", C46503v.m146498b(companion.m149368a())).m146484c());
        __uisPayload = listM123518e11;
        List<AbstractC46511z> listM123530q36 = C41063f.m123530q(new C46499t.a("gallery", C46503v.m146498b(C49775p1.INSTANCE.m155348a())).m146486e(listM123518e2).m146484c(), new C46499t.a("loyaltyPoints", C48126h2.INSTANCE.m150844a()).m146486e(listM123518e3).m146484c(), new C46499t.a("activity", C46503v.m146498b(C51204w.INSTANCE.m161482a())).m146486e(listM123530q17).m146484c(), new C46499t.a("location", C46503v.m146498b(C47300d2.INSTANCE.m148644a())).m146486e(listM123530q23).m146484c(), new C46499t.a("presentation", C46503v.m146498b(C50205r3.INSTANCE.m156567a())).m146486e(listM123530q27).m146484c(), new C46499t.a("availabilities", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47902g0.INSTANCE.m150248a())))).m146486e(listM123530q29).m146484c(), new C46499t.a("directFeedbackLink", pg0.INSTANCE.m155633a()).m146486e(listM123518e7).m146484c(), new C46499t.a("offers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51013v2.INSTANCE.m159498a())))).m146486e(listM123530q31).m146484c(), new C46499t.a("offersSummary", C46503v.m146498b(C49370n3.INSTANCE.m154209a())).m146486e(listM123518e9).m146484c(), new C46499t.a("navigationBar", C50815u2.INSTANCE.m158900a()).m146486e(listM123518e10).m146484c(), new C46499t.a("uisPayload", C46503v.m146498b(C47909g1.INSTANCE.m150262a())).m146486e(listM123518e11).m146484c());
        __activityInfo = listM123530q36;
        C46499t.a aVar4 = new C46499t.a("activityInfo", C46503v.m146498b(C51211w1.INSTANCE.m161505a()));
        v33.Companion companion6 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar4.m146483b(C41063f.m123530q(new C46491p.a(companion6.m160885t()).m146463b(new C46464b0("activityId")).m146462a(), new C46491p.a(companion6.m160899u()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion6.m160913v()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion6.m160927w()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion6.m160941x()).m146463b(new C46464b0("detailsViewOptions")).m146462a(), new C46491p.a(companion6.m160969z()).m146463b(new C46464b0("priceOptions")).m146462a(), new C46491p.a(companion6.m160286C()).m146463b(new C46464b0("viewOptions")).m146462a())).m146486e(listM123530q36).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269080a() {
        return __root;
    }
}
