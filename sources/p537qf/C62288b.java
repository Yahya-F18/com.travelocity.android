package p537qf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.C46657a1;
import md0.C47104c4;
import md0.C47286d0;
import md0.C47930g4;
import md0.C48138h4;
import md0.C48326i1;
import md0.C48531j1;
import md0.C51856z4;
import md0.ef1;
import md0.fk0;
import md0.fq0;
import md0.io0;
import md0.ud2;
import md0.v33;
import md0.ye1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31883e;
import p288he.C31960x1;
import p743xk.C83073c;
import p743xk.C83118v0;
import p743xk.C83125z;
import pf.C59971c;

/* compiled from: AndroidActivityDetailsActivityReviewsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lqf/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__comments", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__clickAction", "e", "__onNavigationTab", PhoneLaunchActivity.TAG, "__tabs", "g", "__sortTabs", "h", "__averageScorePhraseParts", "i", "__onEGDSParagraph", "j", "__contents", "k", "__trigger", "l", "__dialog", "m", "__onActivityLinkClickAction", "n", "__dialogActions", "o", "__disclaimer", "p", "__summary", "q", "__activityReviews", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qf.b */
/* loaded from: classes13.dex */
public final class C62288b {

    /* renamed from: a */
    @NotNull
    public static final C62288b f248117a = new C62288b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __comments;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onNavigationTab;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tabs;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sortTabs;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __averageScorePhraseParts;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSParagraph;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contents;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onActivityLinkClickAction;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogActions;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityReviews;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityReview", C41062e.m123518e("ActivityReview")).m146496c(C59971c.f238393a.m187352a()).m146494a());
        __comments = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityAnalytics", C41062e.m123518e("ActivityAnalytics")).m146496c(C83073c.f342839a.m262282a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("analytics", C47286d0.INSTANCE.m148608a()).m146486e(listM123530q2).m146484c(), new C46501u.a("ActivitySelectionClickAction", C41062e.m123518e("ActivitySelectionClickAction")).m146496c(C83118v0.f343115a.m262327a()).m146494a());
        __clickAction = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("selected", ye1.INSTANCE.m162790a()).m146484c();
        C46657a1.Companion companion2 = C46657a1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("clickAction", companion2.m147015a()).m146486e(listM123530q3).m146484c());
        __onNavigationTab = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NavigationTab", C41062e.m123518e("NavigationTab")).m146496c(listM123530q4).m146494a());
        __tabs = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("tabs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ud2.INSTANCE.m159108a())))).m146486e(listM123530q5).m146484c());
        __sortTabs = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a());
        __averageScorePhraseParts = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("style", C46503v.m146498b(io0.INSTANCE.m151714a())).m146484c());
        __onEGDSParagraph = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSParagraph", C41062e.m123518e("EGDSParagraph")).m146496c(listM123530q8).m146494a());
        __contents = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityLinkDialogTrigger", C41062e.m123518e("ActivityLinkDialogTrigger")).m146496c(C83125z.f343151a.m262334a()).m146494a());
        __trigger = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSActionDialog", C41062e.m123518e("EGDSActionDialog")).m146496c(C31883e.f119855a.m94570a()).m146494a());
        __dialog = listM123530q11;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("linkTagUrl", companion.m149368a()).m146484c());
        __onActivityLinkClickAction = listM123518e;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityLinkClickAction", C41062e.m123518e("ActivityLinkClickAction")).m146496c(listM123518e).m146494a());
        __dialogActions = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("contents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a())))).m146486e(listM123530q9).m146484c(), new C46499t.a("trigger", C46503v.m146498b(C48326i1.INSTANCE.m151378a())).m146486e(listM123530q10).m146484c(), new C46499t.a("dialog", C46503v.m146498b(fk0.INSTANCE.m150022a())).m146486e(listM123530q11).m146484c(), new C46499t.a("dialogActions", C46503v.m146497a(C46503v.m146498b(companion2.m147015a()))).m146486e(listM123530q12).m146484c());
        __disclaimer = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("total", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("reviewCountMessage", companion.m149368a()).m146484c(), new C46499t.a("reviewRatingMessage", companion.m149368a()).m146484c(), new C46499t.a("source", companion.m149368a()).m146484c(), new C46499t.a("averageScorePhraseParts", C46503v.m146497a(C46503v.m146498b(zp0.INSTANCE.m163516a()))).m146486e(listM123530q7).m146484c(), new C46499t.a("disclaimer", C48531j1.INSTANCE.m151903a()).m146486e(listM123530q13).m146484c());
        __summary = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("comments", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47104c4.INSTANCE.m148124a())))).m146486e(listM123530q).m146484c(), new C46499t.a("sortTabs", C51856z4.INSTANCE.m163210a()).m146486e(listM123530q6).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C48138h4.INSTANCE.m150890a()).m146486e(listM123530q14).m146484c());
        __activityReviews = listM123530q15;
        C46499t.a aVar = new C46499t.a("activityReviews", C46503v.m146498b(C47930g4.INSTANCE.m150320a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160300D()).m146463b(new C46464b0("activityId")).m146462a(), new C46491p.a(companion3.m160314E()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160328F()).m146463b(new C46464b0("pagination")).m146462a(), new C46491p.a(companion3.m160342G()).m146463b(new C46464b0("selections")).m146462a())).m146486e(listM123530q15).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194067a() {
        return __root;
    }
}
