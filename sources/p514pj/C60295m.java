package p514pj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.bf1;
import md0.ef1;
import md0.mm0;
import md0.pm0;
import md0.pt0;
import md0.qr4;
import md0.r52;
import md0.sn3;
import md0.sq4;
import md0.t62;
import md0.th1;
import md0.v00;
import md0.v62;
import md0.x62;
import md0.ye1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p405le.C43639b;
import se.C68500r7;

/* compiled from: LoyaltyRewardsActivityItemsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lpj/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__collapseAnalytics", "d", "__expandAnalytics", "e", "__expandoCard", PhoneLaunchActivity.TAG, "__icon", "g", "__onIcon", "h", "__onIllustration", "i", "__onMark", "j", "__rewardsProgramGraphic", "k", "__onIcon1", "l", "__onIllustration1", "m", "__onMark1", "n", "__descriptionGraphic", "o", "__amountChanged", "p", "__description4", "q", "__overview", "r", "__expando", "s", "__records", "t", "__showMorePeek", "u", "__showMoreAnalytics", Defaults.ABLY_VERSION_PARAM, "__showLessAnalytics", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj.m */
/* loaded from: classes13.dex */
public final class C60295m {

    /* renamed from: a */
    @NotNull
    public static final C60295m f239701a = new C60295m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collapseAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandoCard;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rewardsProgramGraphic;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __descriptionGraphic;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amountChanged;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description4;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overview;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __records;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __showMorePeek;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __showMoreAnalytics;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __showLessAnalytics;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: x */
    public static final int f239724x;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyBookingExpandoContent", C41062e.m123518e("LoyaltyBookingExpandoContent")).m146496c(C60279e.f239619a.m188191a()).m146494a());
        __content = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData"));
        C43639b c43639b = C43639b.f174753a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43639b.m137075a()).m146494a());
        __collapseAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData")).m146496c(c43639b.m137075a()).m146494a());
        __expandAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("collapsedLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("expanded", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("expandedLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("triggerPosition", pt0.INSTANCE.m155805a()).m146484c());
        __expandoCard = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C68500r7 c68500r7 = C68500r7.f274445a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c68500r7.m214408a()).m146494a());
        __icon = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c68500r7.m214408a()).m146494a());
        __onIcon = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        qr4.Companion companion2 = qr4.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("url", C46503v.m146498b(companion2.m156363a())).m146484c());
        __onIllustration = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMark = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q6).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q7).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q8).m146494a());
        __rewardsProgramGraphic = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c68500r7.m214408a()).m146494a());
        __onIcon1 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(companion2.m156363a())).m146484c());
        __onIllustration1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMark1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q10).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q11).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q12).m146494a());
        __descriptionGraphic = listM123530q13;
        C46499t c46499tM146484c5 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c();
        sn3.Companion companion3 = sn3.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c5, new C46499t.a("theme", companion3.m158101a()).m146484c());
        __amountChanged = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion3.m158101a()).m146484c());
        __description4 = listM123530q15;
        sq4.Companion companion4 = sq4.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("rewardsProgramGraphic", companion4.m158149a()).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("descriptionGraphic", companion4.m158149a()).m146486e(listM123530q13).m146484c();
        zp0.Companion companion5 = zp0.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, new C46499t.a("amountChanged", C46503v.m146498b(companion5.m163516a())).m146486e(listM123530q14).m146484c(), new C46499t.a("description", companion5.m163516a()).m146486e(listM123530q15).m146484c());
        __overview = listM123530q16;
        v00.Companion companion6 = v00.INSTANCE;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("collapseAnalytics", companion6.m159464a()).m146486e(listM123530q2).m146484c(), new C46499t.a("expandAnalytics", companion6.m159464a()).m146486e(listM123530q3).m146484c(), new C46499t.a("expandoCard", C46503v.m146498b(mm0.INSTANCE.m153921a())).m146486e(listM123530q4).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q5).m146484c(), new C46499t.a("overview", t62.INSTANCE.m158422a()).m146486e(listM123530q16).m146484c());
        __expando = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(v62.INSTANCE.m161024a())).m146486e(listM123530q).m146484c(), new C46499t.a("expando", C46503v.m146498b(r52.INSTANCE.m156600a())).m146486e(listM123530q17).m146484c());
        __records = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(C60293l.f239692a.m188205a()).m146494a());
        __showMorePeek = listM123530q19;
        C46499t c46499tM146484c8 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("eventName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, companion.m149368a()).m146484c();
        C51324wk.Companion companion7 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, new C46499t.a("payload", C46503v.m146498b(companion7.m161773a())).m146484c());
        __showMoreAnalytics = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("eventName", companion.m149368a()).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, companion.m149368a()).m146484c(), new C46499t.a("payload", C46503v.m146498b(companion7.m161773a())).m146484c());
        __showLessAnalytics = listM123530q21;
        __root = C41063f.m123530q(new C46499t.a("records", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(x62.INSTANCE.m162142a())))).m146486e(listM123530q18).m146484c(), new C46499t.a("showMorePeek", pm0.INSTANCE.m155710a()).m146486e(listM123530q19).m146484c(), new C46499t.a("initialVisibleItems", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("showMoreAnalytics", companion6.m159464a()).m146486e(listM123530q20).m146484c(), new C46499t.a("showLessAnalytics", companion6.m159464a()).m146486e(listM123530q21).m146484c());
        f239724x = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m188207a() {
        return __root;
    }
}
