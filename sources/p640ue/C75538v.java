package p640ue;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51112vk;
import md0.C51324wk;
import md0.bf1;
import md0.bl0;
import md0.ef1;
import md0.fq0;
import md0.gq0;
import md0.kl0;
import md0.th1;
import md0.u15;
import md0.w15;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacFeedbackFormAsReportProblemFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lue/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onUITertiaryButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__openForm", "d", "__icon", "e", "__onUITertiaryButton1", PhoneLaunchActivity.TAG, "__dismissForm", "g", "__onEGDSPlainText", "h", "__label", "i", "__onEGDSBasicCheckBox", "j", "__options", "k", "__comments", "l", "__onUIPrimaryButton", "m", "__submitForm", "n", "__onVirtualAgentControlInteractionAnalyticEvent", "o", "__analytics", "p", "__onReportProblemForm", "q", "__form", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue.v */
/* loaded from: classes13.dex */
public final class C75538v {

    /* renamed from: a */
    @NotNull
    public static final C75538v f306047a = new C75538v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUITertiaryButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __openForm;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUITertiaryButton1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissForm;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSBasicCheckBox;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __comments;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submitForm;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlInteractionAnalyticEvent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onReportProblemForm;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __form;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: s */
    public static final int f306065s;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("disabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __onUITertiaryButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(listM123530q).m146494a());
        __openForm = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("disabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c());
        __onUITertiaryButton1 = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(listM123530q4).m146494a());
        __dismissForm = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSPlainText = listM123518e;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123518e).m146494a());
        __label = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(fq0.INSTANCE.m150115a())).m146486e(listM123530q6).m146484c(), new C46499t.a("enabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("required", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("state", C46503v.m146498b(kl0.INSTANCE.m152767a())).m146484c());
        __onEGDSBasicCheckBox = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicCheckBox", C41062e.m123518e("EGDSBasicCheckBox")).m146496c(listM123530q7).m146494a());
        __options = listM123530q8;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("placeholder", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("disabled", companion2.m162790a()).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("maxRows", companion3.m147782a()).m146484c(), new C46499t.a("minRows", companion3.m147782a()).m146484c(), new C46499t.a("readOnly", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("required", companion2.m162790a()).m146484c());
        __comments = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("disabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __onUIPrimaryButton = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123530q10).m146494a());
        __submitForm = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(C51324wk.INSTANCE.m161773a())).m146484c());
        __onVirtualAgentControlInteractionAnalyticEvent = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlInteractionAnalyticEvent", C41062e.m123518e("VirtualAgentControlInteractionAnalyticEvent")).m146496c(listM123530q12).m146494a());
        __analytics = listM123530q13;
        bl0.Companion companion4 = bl0.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("dismissForm", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q5).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("secondary", companion.m149368a()).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(w15.INSTANCE.m161521a()))).m146486e(listM123530q8).m146484c(), new C46499t.a("comments", gq0.INSTANCE.m150658a()).m146486e(listM123530q9).m146484c(), new C46499t.a("submitForm", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q11).m146484c(), new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(C51112vk.INSTANCE.m161213a()))).m146486e(listM123530q13).m146484c());
        __onReportProblemForm = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ReportProblemForm", C41062e.m123518e("ReportProblemForm")).m146496c(listM123530q14).m146494a());
        __form = listM123530q15;
        __root = C41063f.m123530q(new C46499t.a("openForm", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q2).m146484c(), new C46499t.a("form", C46503v.m146498b(u15.INSTANCE.m158898a())).m146486e(listM123530q15).m146484c());
        f306065s = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m236748a() {
        return __root;
    }
}
