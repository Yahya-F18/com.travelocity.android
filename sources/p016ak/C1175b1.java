package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.dl3;
import md0.ef1;
import md0.i10;
import md0.jq0;
import md0.kq0;
import md0.mo0;
import md0.mr4;
import md0.oq0;
import md0.pe3;
import md0.rq4;
import md0.th1;
import md0.zq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43668p0;
import p405le.C43680x;

/* compiled from: ShoppingSortAndFilterButtonTriggerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lak/b1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__revealAction", "d", "__onShoppingSortAndFilterDialogContainer", "e", "__toolbar", PhoneLaunchActivity.TAG, "__applyAction", "g", "__revealAction1", "h", "__icon", "i", "__impressionAnalytics", "j", "__suggestions", "k", "__leftIcon", "l", "__textInput", "m", "__onEGDSPlainText", "n", "__suggestionTitle", "o", "__onShoppingSortAndFilterCenteredSheetAIContainer", "p", "__container", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.b1 */
/* loaded from: classes13.dex */
public final class C1175b1 {

    /* renamed from: a */
    @NotNull
    public static final C1175b1 f5991a = new C1175b1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __revealAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingSortAndFilterDialogContainer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __applyAction;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __revealAction1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __suggestions;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __textInput;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __suggestionTitle;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingSortAndFilterCenteredSheetAIContainer;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __container;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C1229t1.f6259a.m3774a()).m146494a());
        __analytics = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UIFloatingActionButton", C41063f.m123530q("UIFlightFloatingActionButton", "UIPrimaryFloatingActionButton", "UISecondaryFloatingActionButton"));
        C1223r1 c1223r1 = C1223r1.f6226a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c1223r1.m3768a()).m146494a(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c());
        __revealAction = listM123530q2;
        rq4.Companion companion2 = rq4.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("revealAction", companion2.m156920a()).m146486e(listM123530q2).m146484c();
        dl3.Companion companion3 = dl3.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("view", C46503v.m146498b(companion3.m148906a())).m146484c());
        __onShoppingSortAndFilterDialogContainer = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIToolbar", C41062e.m123518e("UIToolbar")).m146496c(C1226s1.f6238a.m3771a()).m146494a());
        __toolbar = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIFloatingActionButton", C41063f.m123530q("UIFlightFloatingActionButton", "UIPrimaryFloatingActionButton", "UISecondaryFloatingActionButton")).m146496c(c1223r1.m3768a()).m146494a());
        __applyAction = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C43668p0.f174857a.m137104a()).m146494a());
        __revealAction1 = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, companion.m149368a()).m146484c());
        __impressionAnalytics = listM123530q8;
        C46499t c46499tM146484c4 = new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        th1.Companion companion4 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion4.m158586a())).m146486e(listM123530q7).m146484c(), new C46499t.a("style", oq0.INSTANCE.m155168a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q8).m146484c());
        __suggestions = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __leftIcon = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("errorMessage", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("leftIcon", companion4.m158586a()).m146486e(listM123530q10).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c());
        __textInput = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onEGDSPlainText = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123530q12).m146494a());
        __suggestionTitle = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("toolbar", mr4.INSTANCE.m154011a()).m146486e(listM123530q4).m146484c(), new C46499t.a("applyAction", companion2.m156920a()).m146486e(listM123530q5).m146484c(), new C46499t.a("revealAction", zq4.INSTANCE.m163540a()).m146486e(listM123530q6).m146484c(), new C46499t.a("view", C46503v.m146498b(companion3.m148906a())).m146484c(), new C46499t.a("suggestions", C46503v.m146497a(C46503v.m146498b(jq0.INSTANCE.m152278a()))).m146486e(listM123530q9).m146484c(), new C46499t.a("textInput", kq0.INSTANCE.m152845a()).m146486e(listM123530q11).m146484c(), new C46499t.a("suggestionTitle", mo0.INSTANCE.m153949a()).m146486e(listM123530q13).m146484c());
        __onShoppingSortAndFilterCenteredSheetAIContainer = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterDialogContainer", C41062e.m123518e("ShoppingSortAndFilterDialogContainer")).m146496c(listM123530q3).m146494a(), new C46501u.a("ShoppingSortAndFilterCenteredSheetAIContainer", C41062e.m123518e("ShoppingSortAndFilterCenteredSheetAIContainer")).m146496c(listM123530q14).m146494a());
        __container = listM123530q15;
        __root = C41062e.m123518e(new C46499t.a("container", C46503v.m146498b(pe3.INSTANCE.m155615a())).m146486e(listM123530q15).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3720a() {
        return __root;
    }
}
