package ml;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.C46778al;
import md0.C46990bl;
import md0.C47202cl;
import md0.C47407dl;
import md0.C49684ol;
import md0.C50186r;
import md0.C50513sl;
import md0.a10;
import md0.ef1;
import md0.en3;
import md0.gn3;
import md0.hn0;
import md0.in3;
import md0.jl0;
import md0.jn3;
import md0.kn3;
import md0.po0;
import md0.sp0;
import md0.th1;
import md0.tp0;
import md0.tq4;
import md0.up0;
import md0.vm0;
import md0.vp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31933q1;
import p288he.C31937r1;
import p405le.C43643d;
import p405le.C43664n0;
import p405le.C43666o0;
import p405le.C43668p0;
import se.C68500r7;

/* compiled from: SweepstakesDashboardResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bB\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0007\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lml/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clientSideAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__navigation", "d", "__iconLogo", "e", "__backgroundImageUrl", PhoneLaunchActivity.TAG, "__action", "g", "__icon", "h", "__link", "i", "__progressBar", "j", "__headerSection", "k", "__clientSideErrorDialog", "l", "__serverSideErrorDialog", "m", "__inlineContent", "n", "__content", "o", "__footerSection", "p", "__standardBadge", "q", "__actionButtonType", "r", "__rightNavIcon", "s", "__uiAction", "t", "__actions", "u", "__bodySection", Defaults.ABLY_VERSION_PARAM, "__backgroundImageUrl1", "w", "__checkbox", "x", "__clientSideAnalytics1", "y", "__clientSideAnalyticsLogin", "z", "__content1", "A", "__iconLogo1", "B", "__navigation1", "C", "__primaryButton", "D", "__summary", "E", "__signupPrompt", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml.t */
/* loaded from: classes13.dex */
public final class C52439t {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __iconLogo1;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigation1;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryButton;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signupPrompt;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: G */
    public static final int f209995G;

    /* renamed from: a */
    @NotNull
    public static final C52439t f209996a = new C52439t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __iconLogo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backgroundImageUrl;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __link;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __progressBar;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headerSection;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideErrorDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSideErrorDialog;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footerSection;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standardBadge;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionButtonType;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightNavIcon;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uiAction;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bodySection;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backgroundImageUrl1;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkbox;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics1;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalyticsLogin;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content1;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AppGrowthNavigation", C41062e.m123518e("AppGrowthNavigation"));
        C52422c c52422c = C52422c.f209891a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c52422c.m164872a()).m146494a());
        __navigation = listM123530q2;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("AppGrowthMediaItem", C41062e.m123518e("AppGrowthMediaItem"));
        C52421b c52421b = C52421b.f209886a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c52421b.m164871a()).m146494a());
        __iconLogo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthMediaItem", C41062e.m123518e("AppGrowthMediaItem")).m146496c(c52421b.m164871a()).m146494a());
        __backgroundImageUrl = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __action = listM123530q5;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C68500r7 c68500r7 = C68500r7.f274445a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c68500r7.m214408a()).m146494a());
        __icon = listM123530q6;
        C46499t c46499tM146484c5 = new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("iconPosition", vm0.INSTANCE.m161258a()).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q6).m146484c(), new C46499t.a("size", C46503v.m146498b(hn0.INSTANCE.m151153a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __link = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSProgressBar", C41062e.m123518e("EGDSProgressBar")).m146496c(C52437r.f209980a.m164887a()).m146494a());
        __progressBar = listM123530q8;
        C47407dl.Companion companion3 = C47407dl.INSTANCE;
        C46499t c46499tM146484c8 = new C46499t.a("navigation", companion3.m148895a()).m146486e(listM123530q2).m146484c();
        C47202cl.Companion companion4 = C47202cl.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c8, new C46499t.a("iconLogo", companion4.m148374a()).m146486e(listM123530q3).m146484c(), new C46499t.a("backgroundImageUrl", companion4.m148374a()).m146486e(listM123530q4).m146484c(), new C46499t.a("name", companion.m149368a()).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("link", vp0.INSTANCE.m161314a()).m146486e(listM123530q7).m146484c(), new C46499t.a("date", companion.m149368a()).m146484c(), new C46499t.a("progressBar", po0.INSTANCE.m155735a()).m146486e(listM123530q8).m146484c());
        __headerSection = listM123530q9;
        C46499t c46499tM146484c9 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("AppGrowthDialog", C41062e.m123518e("AppGrowthDialog"));
        C52436q c52436q = C52436q.f209970a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c9, aVar5.m146496c(c52436q.m164886a()).m146494a());
        __clientSideErrorDialog = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthDialog", C41062e.m123518e("AppGrowthDialog")).m146496c(c52436q.m164886a()).m146494a());
        __serverSideErrorDialog = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C52430k.f209934a.m164880a()).m146494a(), new C46501u.a("EGDSInlineLink", C41062e.m123518e("EGDSInlineLink")).m146496c(C52429j.f209928a.m164879a()).m146494a());
        __inlineContent = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tp0.INSTANCE.m158710a())))).m146486e(listM123530q12).m146484c());
        __content = listM123530q13;
        sp0.Companion companion5 = sp0.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("content", C46503v.m146498b(companion5.m158128a())).m146486e(listM123530q13).m146484c());
        __footerSection = listM123518e;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __standardBadge = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C43668p0.f174857a.m137104a()).m146494a());
        __actionButtonType = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c68500r7.m214408a()).m146494a());
        __rightNavIcon = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthUIAction", C41062e.m123518e("AppGrowthUIAction")).m146496c(C52425f.f209904a.m164875a()).m146494a());
        __uiAction = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("standardBadge", up0.INSTANCE.m159273a()).m146486e(listM123530q14).m146484c(), new C46499t.a("actionButtonType", C50186r.INSTANCE.m156505a()).m146486e(listM123530q15).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("actionType", companion.m149368a()).m146484c(), new C46499t.a("campaignId", companion.m149368a()).m146484c(), new C46499t.a("triviaId", companion.m149368a()).m146484c(), new C46499t.a("shareText", companion.m149368a()).m146484c(), new C46499t.a("rightNavIcon", companion2.m158586a()).m146486e(listM123530q16).m146484c(), new C46499t.a("uiAction", C46503v.m146498b(C50513sl.INSTANCE.m158058a())).m146486e(listM123530q17).m146484c());
        __actions = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(en3.INSTANCE.m149510a()))).m146486e(listM123530q18).m146484c());
        __bodySection = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthMediaItem", C41062e.m123518e("AppGrowthMediaItem")).m146496c(c52421b.m164871a()).m146494a());
        __backgroundImageUrl1 = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicCheckBox", C41062e.m123518e("EGDSBasicCheckBox")).m146496c(C52438s.f209983a.m164888a()).m146494a());
        __checkbox = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __clientSideAnalytics1 = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __clientSideAnalyticsLogin = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C31933q1.f120015a.m94620a()).m146494a());
        __content1 = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthMediaItem", C41062e.m123518e("AppGrowthMediaItem")).m146496c(c52421b.m164871a()).m146494a());
        __iconLogo1 = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthNavigation", C41062e.m123518e("AppGrowthNavigation")).m146496c(c52422c.m164872a()).m146494a());
        __navigation1 = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthButton", C41062e.m123518e("AppGrowthButton")).m146496c(C52419a.f209865a.m164869a()).m146494a());
        __primaryButton = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppGrowthSummary", C41062e.m123518e("AppGrowthSummary")).m146496c(C52423d.f209896a.m164873a()).m146494a());
        __summary = listM123530q28;
        C46499t c46499tM146484c10 = new C46499t.a("backgroundImageUrl", companion4.m148374a()).m146486e(listM123530q20).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("checkbox", C46503v.m146498b(jl0.INSTANCE.m152214a())).m146486e(listM123530q21).m146484c();
        a10.Companion companion6 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(c46499tM146484c10, c46499tM146484c11, new C46499t.a("clientSideAnalytics", C46503v.m146498b(companion6.m147017a())).m146486e(listM123530q22).m146484c(), new C46499t.a("clientSideAnalyticsLogin", companion6.m147017a()).m146486e(listM123530q23).m146484c(), new C46499t.a("content", companion5.m158128a()).m146486e(listM123530q24).m146484c(), new C46499t.a("iconLogo", companion4.m148374a()).m146486e(listM123530q25).m146484c(), new C46499t.a("navigation", companion3.m148895a()).m146486e(listM123530q26).m146484c(), new C46499t.a("primaryButton", C46778al.INSTANCE.m147303a()).m146486e(listM123530q27).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C49684ol.INSTANCE.m155089a()).m146486e(listM123530q28).m146484c());
        __signupPrompt = listM123530q29;
        C46499t c46499tM146484c12 = new C46499t.a("clientSideAnalytics", C46503v.m146498b(companion6.m147017a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("headerSection", jn3.INSTANCE.m152245a()).m146486e(listM123530q9).m146484c();
        C46990bl.Companion companion7 = C46990bl.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c12, c46499tM146484c13, new C46499t.a("clientSideErrorDialog", C46503v.m146498b(companion7.m147851a())).m146486e(listM123530q10).m146484c(), new C46499t.a("serverSideErrorDialog", companion7.m147851a()).m146486e(listM123530q11).m146484c(), new C46499t.a("footerSection", in3.INSTANCE.m151705a()).m146486e(listM123518e).m146484c(), new C46499t.a("bodySection", gn3.INSTANCE.m150621a()).m146486e(listM123530q19).m146484c(), new C46499t.a("signupPrompt", kn3.INSTANCE.m152805a()).m146486e(listM123530q29).m146484c());
        f209995G = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m164889a() {
        return __root;
    }
}
