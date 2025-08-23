package f23;

import aw3.InterfaceC5597e0;
import c23.AbstractC7438e;
import c23.C7437d;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import d23.EnumC21203e;
import g23.MigrationParams;
import h23.InterfaceC31268a;
import j03.IdentityLayoutQuery;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import n13.C53608a;
import o03.ClickstreamAnalyticsData;
import o03.IdentityATOWidgetAction;
import o03.IdentityOneTapSelection;
import o03.IdentityResendButton;
import o03.IdentitySubmitAction;
import o03.Layout;
import o13.InterfaceC56825b;
import org.jetbrains.annotations.NotNull;
import p13.InterfaceC59321a;
import t03.AbstractC71317s;
import t03.InterfaceC71309k;
import v13.C77126r;
import v13.CenteredSheetInfoModel;
import v13.ErrorDialog;
import v13.InterfaceC77110b;
import v13.InterfaceC77112d;
import v13.InterfaceC77116h;
import v13.InterfaceC77118j;
import v13.InterfaceC77119k;
import v13.InterfaceC77123o;
import v13.InterfaceC77124p;
import x03.EnumC81292f2;
import x03.EnumC81326m1;
import x03.IdentitySocialInput;
import x03.OpenIdConnectInput;
import y13.C84666e;

/* compiled from: IdentityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH&¢\u0006\u0004\b\u001c\u0010\u0017JU\u0010*\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH&¢\u0006\u0004\b,\u0010\u0017J\u000f\u0010-\u001a\u00020\fH&¢\u0006\u0004\b-\u0010\u0017J\u000f\u0010.\u001a\u00020\fH&¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\fH&¢\u0006\u0004\b/\u0010\u0017J5\u00101\u001a\u00020\f2\u0006\u0010\u001e\u001a\u0002002\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010$\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020!H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020!H&¢\u0006\u0004\b5\u00104J1\u0010=\u001a\u00020\f2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010#2\u0006\u0010<\u001a\u00020;H&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\fH&¢\u0006\u0004\b?\u0010\u0017J\u000f\u0010@\u001a\u00020!H&¢\u0006\u0004\b@\u00104J\u000f\u0010A\u001a\u00020\fH&¢\u0006\u0004\bA\u0010\u0017J\u000f\u0010B\u001a\u00020\fH&¢\u0006\u0004\bB\u0010\u0017R\u001e\u0010H\u001a\u0004\u0018\u00010C8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010N\u001a\u0004\u0018\u00010I8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010T\u001a\u0004\u0018\u00010O8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010Z\u001a\u0004\u0018\u00010U8&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001e\u0010`\u001a\u0004\u0018\u00010[8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b0a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001e\u0010n\u001a\u0004\u0018\u00010i8&@&X¦\u000e¢\u0006\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020!0a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010eR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020!0a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010eR\u001c\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u001e\u0010}\u001a\u0004\u0018\u00010x8&@&X¦\u000e¢\u0006\f\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\"\u0010\u0083\u0001\u001a\u0004\u0018\u00010~8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R$\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008e\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0094\u0001"}, m122960d2 = {"Lf23/c;", "Lv13/h;", "Lv13/b;", "Lv13/k;", "Lv13/j;", "Lv13/o;", "Lv13/d;", "Lv13/p;", "Ld23/e;", "sharedUIScreen", "Lh23/a;", "action", "", "W1", "(Ld23/e;Lh23/a;)V", "Lo03/z3;", "button", "", "maxTimerInSeconds", "Lo03/s5;", "c0", "(Lo03/z3;ILo03/s5;)V", "k1", "()V", "Lt03/k;", "event", "s1", "(Lt03/k;)V", "b0", "", "submitAction", "Lx03/b2;", "socialInput", "", "shouldSaveCredentials", "", "loadingElementId", "", "Lo03/d1;", "overrideAtoActions", "Lo03/p;", "successAnalyticsData", "p2", "(Ljava/lang/Object;Lx03/b2;ZLjava/lang/String;Ljava/util/List;Lo03/p;)V", "F", "onStop", "onDestroy", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "Lma/m0;", "b1", "(Lma/m0;Lx03/b2;Ljava/lang/String;Lo03/p;)V", "u2", "()Z", "h2", "Lx03/f2;", "identitySocialType", "Lx03/e3;", "openIdConnectInput", "nonce", "Lx03/m1;", "loginType", "l3", "(Lx03/f2;Lx03/e3;Ljava/lang/String;Lx03/m1;)V", "x", "N2", "m1", "L", "Lo03/c7;", "Z2", "()Lo03/c7;", "setLayout", "(Lo03/c7;)V", "layout", "Lc23/e;", "w2", "()Lc23/e;", "setScreenContext", "(Lc23/e;)V", "screenContext", "Lp13/a;", "getPasswordComponent", "()Lp13/a;", "z2", "(Lp13/a;)V", "passwordComponent", "Lo03/m3;", "getOneTapAction", "()Lo03/m3;", "U", "(Lo03/m3;)V", "oneTapAction", "Lc23/d;", "A", "()Lc23/d;", "setNavigationViewModel", "(Lc23/d;)V", "navigationViewModel", "Law3/e0;", "Lt03/s;", "Lj03/c$b;", "getViewState", "()Law3/e0;", "setViewState", "(Law3/e0;)V", "viewState", "Lo13/b;", "getNestedCheckboxComponent", "()Lo13/b;", "o0", "(Lo13/b;)V", "nestedCheckboxComponent", "f0", "showInfoCenteredSheet", "C0", "showWebView", "Ln0/i1;", "Lv13/e;", "k3", "()Ln0/i1;", "showErrorDialog", "Lv13/c;", "p1", "()Lv13/c;", "u0", "(Lv13/c;)V", "centeredSheetInfoModel", "Lv13/r;", "L0", "()Lv13/r;", "setWebViewModel", "(Lv13/r;)V", "webViewModel", "Ly13/e;", "R", "()Ly13/e;", "resourceHelper", "Ln13/a;", "getLegalConsentPopUpViewModel", "()Ln13/a;", "b3", "(Ln13/a;)V", "legalConsentPopUpViewModel", "Lg23/b;", "e3", "()Lg23/b;", "K", "(Lg23/b;)V", "migrationParams", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f23.c */
/* loaded from: classes3.dex */
public interface InterfaceC26302c extends InterfaceC77116h, InterfaceC77110b, InterfaceC77119k, InterfaceC77118j, InterfaceC77123o, InterfaceC77112d, InterfaceC77124p {

    /* compiled from: IdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.c$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m78093a(InterfaceC26302c interfaceC26302c, InterfaceC46486m0 interfaceC46486m0, IdentitySocialInput identitySocialInput, String str, ClickstreamAnalyticsData clickstreamAnalyticsData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onOneTapSuccess");
            }
            if ((i14 & 2) != 0) {
                identitySocialInput = null;
            }
            interfaceC26302c.mo78073b1(interfaceC46486m0, identitySocialInput, str, clickstreamAnalyticsData);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ void m78094b(InterfaceC26302c interfaceC26302c, Object obj, IdentitySocialInput identitySocialInput, boolean z14, String str, List list, ClickstreamAnalyticsData clickstreamAnalyticsData, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performIdentityMutation");
            }
            if ((i14 & 2) != 0) {
                identitySocialInput = null;
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                str = null;
            }
            if ((i14 & 16) != 0) {
                list = null;
            }
            interfaceC26302c.mo78086p2(obj, identitySocialInput, z14, str, list, clickstreamAnalyticsData);
        }
    }

    /* renamed from: A */
    C7437d mo78061A();

    @NotNull
    /* renamed from: C0 */
    InterfaceC5597e0<Boolean> mo78062C0();

    /* renamed from: F */
    void mo78063F();

    /* renamed from: K */
    void mo78064K(MigrationParams migrationParams);

    /* renamed from: L */
    void mo78065L();

    /* renamed from: L0 */
    C77126r mo78066L0();

    /* renamed from: N2 */
    boolean mo78067N2();

    @NotNull
    /* renamed from: R */
    C84666e mo78068R();

    /* renamed from: U */
    void mo78069U(IdentityOneTapSelection identityOneTapSelection);

    /* renamed from: W1 */
    void mo78070W1(@NotNull EnumC21203e sharedUIScreen, @NotNull InterfaceC31268a action);

    /* renamed from: Z2 */
    Layout mo78071Z2();

    /* renamed from: b0 */
    void mo78072b0();

    /* renamed from: b1 */
    void mo78073b1(@NotNull InterfaceC46486m0 submitAction, IdentitySocialInput socialInput, @NotNull String loadingElementId, ClickstreamAnalyticsData successAnalyticsData);

    /* renamed from: b3 */
    void mo78074b3(C53608a c53608a);

    /* renamed from: c0 */
    void mo78075c0(@NotNull IdentityResendButton button, int maxTimerInSeconds, IdentitySubmitAction action);

    /* renamed from: d2 */
    void mo78076d2();

    /* renamed from: e3 */
    MigrationParams mo78077e3();

    @NotNull
    /* renamed from: f0 */
    InterfaceC5597e0<Boolean> mo78078f0();

    @NotNull
    InterfaceC5597e0<AbstractC71317s<IdentityLayoutQuery.Data>> getViewState();

    /* renamed from: h2 */
    boolean mo78079h2();

    /* renamed from: k1 */
    void mo78080k1();

    @NotNull
    /* renamed from: k3 */
    InterfaceC53449i1<ErrorDialog> mo78081k3();

    /* renamed from: l3 */
    void mo78082l3(@NotNull EnumC81292f2 identitySocialType, @NotNull OpenIdConnectInput openIdConnectInput, String nonce, @NotNull EnumC81326m1 loginType);

    /* renamed from: m1 */
    void mo78083m1();

    /* renamed from: o0 */
    void mo78084o0(InterfaceC56825b interfaceC56825b);

    void onDestroy();

    void onStop();

    /* renamed from: p1 */
    CenteredSheetInfoModel mo78085p1();

    /* renamed from: p2 */
    void mo78086p2(@NotNull Object submitAction, IdentitySocialInput socialInput, boolean shouldSaveCredentials, String loadingElementId, List<IdentityATOWidgetAction> overrideAtoActions, ClickstreamAnalyticsData successAnalyticsData);

    /* renamed from: s1 */
    void mo78087s1(@NotNull InterfaceC71309k event);

    /* renamed from: u0 */
    void mo78088u0(CenteredSheetInfoModel centeredSheetInfoModel);

    /* renamed from: u2 */
    boolean mo78089u2();

    /* renamed from: w2 */
    AbstractC7438e mo78090w2();

    /* renamed from: x */
    void mo78091x();

    /* renamed from: z2 */
    void mo78092z2(InterfaceC59321a interfaceC59321a);
}
