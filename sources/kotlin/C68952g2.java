package kotlin;

import a92.C0370a0;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bp1.C6831v;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateComponentMetadata;
import com.p063eg.android.core.template.models.TemplateState;
import en1.C25262m0;
import ep1.C25395x;
import fp1.C27719m;
import gn1.C30407h;
import in1.C34975d;
import java.util.List;
import java.util.Map;
import kk0.CheckoutSessionIdentifier;
import kotlin.C40919n;
import kotlin.C53512x1;
import kotlin.C68952g2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ln1.C44407h0;
import lp1.C44497c;
import ma.AbstractC46506w0;
import md0.GiftCardRequestInput;
import md0.ProductSummaryInput;
import md0.m53;
import md0.pa0;
import md0.xh1;
import md0.xr1;
import md0.xx1;
import mp1.C52885c;
import nn1.C55557a2;
import nn1.C55565c2;
import nn1.C55612s0;
import nn1.C55625w1;
import nn1.C55631y1;
import np1.C55832f;
import op1.C58180h;
import p595s4.C67895a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import p735xc.CheckoutDetailsBookButtonQuery;
import po1.C60750u1;
import qn1.C62675l;
import qo1.C62726b1;
import ro1.C65766p;
import sm1.C69358g0;
import so1.C69503m;
import tk0.CheckoutScreenState;
import um1.C76076d;
import vn1.C78097n;
import yk0.C85663c;
import ym1.ErrorScreenIdentifiers;
import zn1.C88063h;
import zn1.C88065j;

/* compiled from: TemplateApiView.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0093\u0003\u0010-\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0017\u001a\u00020\b2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)2\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b-\u0010.\u001a\u0015\u00100\u001a\u00020\b*\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b0\u00101¨\u00065²\u0006\u000e\u00102\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u00103\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u00104\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkk0/a;", "moduleIdentifiers", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "tripId", "", "shouldShowBookingDialog", "Ltk0/t;", "uiState", "legacyUrl", "Lkotlin/Function1;", "", "navigateToWebView", "shouldShowLoadingSpinner", "criticalModuleLoadingState", "loyaltyBurnModuleLoadingState", "partialBurnInputFocusState", "handleRedirectUrl", "Lym1/a;", "navigateToError", "isBookButtonEnabled", "Lkotlin/Function2;", "Lmd0/pa0;", "navigateToOKCCApplicationWebView", "onShowToast", "Landroidx/compose/material/h3;", "snackBarHostState", "Lcom/eg/android/core/template/models/TemplateState;", "templateState", "isUserLoggedIn", "isBookingInProgress", "Lxc/a$c;", "checkoutBookButtonData", "Lxc/a$d;", "checkoutBookingDialogData", "buildVariant", "domainUrl", "isProductionEndpoint", "", "filterFOPList", "toggleBookingLoaderState", "toggleCentreLoadingSpinner", "d", "(Landroidx/compose/ui/Modifier;Lkk0/a;Lmd0/xx1;Ljava/lang/String;ZLtk0/t;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Lcom/eg/android/core/template/models/TemplateState;ZZLxc/a$c;Lxc/a$d;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "", "r", "(Ljava/lang/Object;)Z", "hasBookTemplateLoaded", "hasScrolledToEnd", "isStickyBookButtonVisible", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.g2 */
/* loaded from: classes17.dex */
public final class C68952g2 {

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$a */
    public static final class a implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f276455d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276456e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f276457f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f276458g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f276459h;

        /* renamed from: i */
        public final /* synthetic */ boolean f276460i;

        /* renamed from: j */
        public final /* synthetic */ boolean f276461j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(float f14, CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super Boolean, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, boolean z14, boolean z15) {
            this.f276455d = f14;
            this.f276456e = checkoutSessionIdentifier;
            this.f276457f = function1;
            this.f276458g = function12;
            this.f276459h = function13;
            this.f276460i = z14;
            this.f276461j = z15;
        }

        /* renamed from: i */
        public static final Unit m215663i(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m215664k(Function1 function1, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            function1.invoke(url);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215665h(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-959396883, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:307)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276455d, interfaceC3048a, 6, 1), "coupon_module");
            String checkoutSessionId = this.f276456e.getCheckoutSessionId();
            String checkoutSessionToken = this.f276456e.getCheckoutSessionToken();
            if (checkoutSessionToken == null) {
                checkoutSessionToken = "";
            }
            String str = checkoutSessionToken;
            xx1 xx1Var = xx1.f206408l;
            interfaceC3048a.mo12197N(1890788296);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
            interfaceC3048a.mo12197N(1729797275);
            AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(C76076d.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            C76076d c76076d = (C76076d) abstractC4086d1M258241d;
            interfaceC3048a.mo12271u(-1818267444);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276457f);
            final Function1<Boolean, Unit> function1 = this.f276457f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.e2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.a.m215663i(function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            Function1<String, Unit> function13 = this.f276458g;
            interfaceC3048a.mo12271u(-1818272599);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f276459h);
            final Function1<String, Unit> function14 = this.f276459h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sk0.f2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.a.m215664k(function14, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69358g0.m216654b(null, checkoutSessionId, null, null, null, null, false, null, null, null, modifierM15206a, str, xx1Var, function12, c76076d, function13, (Function1) objMo12199O2, this.f276460i, this.f276461j, interfaceC3048a, 0, (C76076d.f308403v << 12) | 384, 1021);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215665h(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$b */
    public static final class b implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276462d;

        /* renamed from: e */
        public final /* synthetic */ float f276463e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f276464f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f276465g;

        /* renamed from: h */
        public final /* synthetic */ boolean f276466h;

        /* renamed from: i */
        public final /* synthetic */ boolean f276467i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CheckoutSessionIdentifier checkoutSessionIdentifier, float f14, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, boolean z14, boolean z15) {
            this.f276462d = checkoutSessionIdentifier;
            this.f276463e = f14;
            this.f276464f = function1;
            this.f276465g = function12;
            this.f276466h = z14;
            this.f276467i = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m215667h(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m215668g(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1985984820, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:328)");
            }
            String checkoutSessionId = this.f276462d.getCheckoutSessionId();
            String checkoutSessionToken = this.f276462d.getCheckoutSessionToken();
            if (checkoutSessionToken == null) {
                checkoutSessionToken = "";
            }
            String str = checkoutSessionToken;
            Modifier modifierM269086c = C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276463e, interfaceC3048a, 6, 1);
            xx1 xx1Var = xx1.f206408l;
            GiftCardRequestInput giftCardRequestInput = new GiftCardRequestInput(this.f276462d.getCheckoutSessionId());
            interfaceC3048a.mo12197N(1890788296);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
            interfaceC3048a.mo12197N(1729797275);
            AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(C30407h.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            C30407h c30407h = (C30407h) abstractC4086d1M258241d;
            Function1<String, Unit> function1 = this.f276464f;
            interfaceC3048a.mo12271u(-1818240116);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276465g);
            final Function1<Boolean, Unit> function12 = this.f276465g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.h2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.b.m215667h(function12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C25262m0.m75004b(giftCardRequestInput, null, null, null, null, false, null, null, null, checkoutSessionId, str, function1, modifierM269086c, c30407h, (Function1) objMo12199O, xx1Var, this.f276466h, this.f276467i, interfaceC3048a, 0, (C30407h.f113715w << 9) | 196608, 510);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215668g(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$c */
    public static final class c implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276468d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f276469e;

        /* renamed from: f */
        public final /* synthetic */ String f276470f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f276471g;

        /* renamed from: h */
        public final /* synthetic */ float f276472h;

        /* renamed from: i */
        public final /* synthetic */ boolean f276473i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, String str, Function1<? super String, Unit> function1, float f14, boolean z14) {
            this.f276468d = checkoutSessionIdentifier;
            this.f276469e = xx1Var;
            this.f276470f = str;
            this.f276471g = function1;
            this.f276472h = f14;
            this.f276473i = z14;
        }

        /* renamed from: a */
        public final void m215669a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1586867818, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:345)");
            }
            Map<String, Object> config = it.getConfig();
            if (C68952g2.m215660r(config != null ? config.get("shouldShowCompressedModule") : null)) {
                interfaceC3048a.mo12271u(-530460848);
                String checkoutSessionId = this.f276468d.getCheckoutSessionId();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM269086c = C85663c.m269086c(companion, c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48493w5(interfaceC3048a, i16), interfaceC3048a, 6, 0);
                interfaceC3048a.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55832f.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12221Z();
                C55832f c55832f = (C55832f) abstractC4086d1M258242e;
                String checkoutSessionToken = this.f276468d.getCheckoutSessionToken();
                C44497c.m140003b(null, checkoutSessionId, null, null, null, false, null, null, null, this.f276469e, modifierM269086c, c55832f, checkoutSessionToken != null ? checkoutSessionToken : "", this.f276470f, this.f276471g, interfaceC3048a, 0, C55832f.f221418p << 3, 509);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-529875227);
                Modifier modifierM269086c2 = C85663c.m269086c(Modifier.INSTANCE, this.f276472h, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 0);
                String checkoutSessionId2 = this.f276468d.getCheckoutSessionId();
                interfaceC3048a.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a2 = C81550a.f337110a.m258235a(interfaceC3048a, 6);
                if (interfaceC4101i1M258235a2 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e2 = C81552c.m258242e(Reflection.m123839c(C58180h.class), interfaceC4101i1M258235a2, null, null, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12221Z();
                C58180h c58180h = (C58180h) abstractC4086d1M258242e2;
                String checkoutSessionToken2 = this.f276468d.getCheckoutSessionToken();
                C52885c.m166301b(null, checkoutSessionId2, null, null, null, false, null, null, null, this.f276469e, modifierM269086c2, c58180h, checkoutSessionToken2 != null ? checkoutSessionToken2 : "", this.f276470f, this.f276471g, this.f276473i, interfaceC3048a, 0, C58180h.f231385v << 3, 509);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215669a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$d */
    public static final class d implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276474d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f276475e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f276476f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276477g;

        /* renamed from: h */
        public final /* synthetic */ boolean f276478h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super Boolean, Unit> function1, Function1<? super String, Unit> function12, boolean z14, boolean z15) {
            this.f276474d = checkoutSessionIdentifier;
            this.f276475e = function1;
            this.f276476f = function12;
            this.f276477g = z14;
            this.f276478h = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m215671h(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m215672g(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1681511541, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:378)");
            }
            xr1 xr1Var = xr1.f206285h;
            Modifier modifierM269086c = C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1);
            String checkoutSessionId = this.f276474d.getCheckoutSessionId();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(m53.f195530h);
            AbstractC46506w0.a aVarM146517a = companion.m146517a();
            xx1 xx1Var = xx1.f206408l;
            interfaceC3048a.mo12271u(-1818169176);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276475e);
            final Function1<Boolean, Unit> function1 = this.f276475e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.i2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.d.m215671h(function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0370a0.m1011A(modifierM269086c, checkoutSessionId, xx1Var, xr1Var, aVarM146517a, presentM146518b, (Function1) objMo12199O, this.f276476f, null, null, this.f276477g, this.f276478h, interfaceC3048a, 3456, 0, 768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215672g(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$e */
    public static final class e implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276479d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f276480e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f276481f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276482g;

        /* renamed from: h */
        public final /* synthetic */ List<String> f276483h;

        /* renamed from: i */
        public final /* synthetic */ String f276484i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f276485j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Boolean, Unit> f276486k;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, Function1<? super Boolean, Unit> function1, boolean z14, List<String> list, String str, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13) {
            this.f276479d = checkoutSessionIdentifier;
            this.f276480e = xx1Var;
            this.f276481f = function1;
            this.f276482g = z14;
            this.f276483h = list;
            this.f276484i = str;
            this.f276485j = function12;
            this.f276486k = function13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m215676k(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(!z14));
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m215677m(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(!z14));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m215678n(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m215679i(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            String str;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(654923604, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:397)");
            }
            Map<String, Object> config = it.getConfig();
            if (C68952g2.m215660r(config != null ? config.get("shouldShowCompressedModule") : null)) {
                interfaceC3048a.mo12271u(-528153022);
                Modifier modifierM15206a = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), "PaymentCollapsibleCardContainer");
                String checkoutSessionId = this.f276479d.getCheckoutSessionId();
                AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.f276479d.getCheckoutSessionId());
                String checkoutSessionToken = this.f276479d.getCheckoutSessionToken();
                str = checkoutSessionToken != null ? checkoutSessionToken : "";
                C4095g1.c cVarM206363a = C65766p.INSTANCE.m206363a();
                interfaceC3048a.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C65766p.class), interfaceC4101i1M258235a, null, cVarM206363a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12221Z();
                C65766p c65766p = (C65766p) abstractC4086d1M258242e;
                xx1 xx1Var = this.f276480e;
                interfaceC3048a.mo12271u(-1818134318);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f276481f);
                final Function1<Boolean, Unit> function1 = this.f276481f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sk0.j2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68952g2.e.m215676k(function1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C60750u1.m189635b(presentM146518b, null, null, null, null, false, null, null, null, modifierM15206a, checkoutSessionId, str, xx1Var, (Function1) objMo12199O, c65766p, this.f276482g, this.f276483h, this.f276484i, this.f276485j, interfaceC3048a, 0, C65766p.f264102D0 << 12, 510);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-527079275);
                Modifier modifierM15206a2 = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), "PaymentSavedCardContainer");
                String checkoutSessionId2 = this.f276479d.getCheckoutSessionId();
                AbstractC46506w0.Present presentM146518b2 = AbstractC46506w0.INSTANCE.m146518b(this.f276479d.getCheckoutSessionId());
                String checkoutSessionToken2 = this.f276479d.getCheckoutSessionToken();
                str = checkoutSessionToken2 != null ? checkoutSessionToken2 : "";
                interfaceC3048a.mo12197N(1890788296);
                InterfaceC4101i1 interfaceC4101i1M258235a2 = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                if (interfaceC4101i1M258235a2 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a2, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(C69503m.class, interfaceC4101i1M258235a2, null, cVarM213168a, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                C69503m c69503m = (C69503m) abstractC4086d1M258241d;
                xx1 xx1Var2 = this.f276480e;
                interfaceC3048a.mo12271u(-1818099950);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f276481f);
                final Function1<Boolean, Unit> function12 = this.f276481f;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: sk0.k2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68952g2.e.m215677m(function12, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function1 function13 = (Function1) objMo12199O2;
                interfaceC3048a.mo12262r();
                String str2 = this.f276484i;
                boolean z14 = this.f276482g;
                List<String> list = this.f276483h;
                Function1<Boolean, Unit> function14 = this.f276485j;
                interfaceC3048a.mo12271u(-1818086558);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f276486k);
                final Function1<Boolean, Unit> function15 = this.f276486k;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: sk0.l2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68952g2.e.m215678n(function15, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C62726b1.m195418b(presentM146518b2, null, null, null, null, false, null, null, null, modifierM15206a2, checkoutSessionId2, str, xx1Var2, function13, c69503m, str2, z14, list, function14, (Function1) objMo12199O3, interfaceC3048a, 0, C69503m.f278456D0 << 12, 510);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215679i(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$f */
    public static final class f implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276487d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f276488e;

        /* renamed from: f */
        public final /* synthetic */ String f276489f;

        public f(CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, String str) {
            this.f276487d = checkoutSessionIdentifier;
            this.f276488e = xx1Var;
            this.f276489f = str;
        }

        /* renamed from: a */
        public final void m215680a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-371664333, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:446)");
            }
            C44407h0.m139810b(null, this.f276487d.getCheckoutSessionId(), null, null, null, false, null, null, null, C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), this.f276488e, this.f276489f, interfaceC3048a, 0, 0, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215680a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$g */
    public static final class g implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276490d;

        /* renamed from: e */
        public final /* synthetic */ String f276491e;

        /* renamed from: f */
        public final /* synthetic */ float f276492f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f276493g;

        public g(CheckoutSessionIdentifier checkoutSessionIdentifier, String str, float f14, xx1 xx1Var) {
            this.f276490d = checkoutSessionIdentifier;
            this.f276491e = str;
            this.f276492f = f14;
            this.f276493g = xx1Var;
        }

        /* renamed from: a */
        public final void m215681a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1398252270, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:457)");
            }
            Map<String, Object> config = it.getConfig();
            Object obj = config != null ? config.get("messageId") : null;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                CheckoutSessionIdentifier checkoutSessionIdentifier = this.f276490d;
                String str2 = this.f276491e;
                float fM48128C5 = this.f276492f;
                xx1 xx1Var = this.f276493g;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion.m146518b(str);
                AbstractC46506w0.Present presentM146518b2 = companion.m146518b(checkoutSessionIdentifier.getCheckoutSessionId());
                AbstractC46506w0.Present presentM146518b3 = companion.m146518b(str2);
                AbstractC46506w0.Present presentM146518b4 = companion.m146518b(checkoutSessionIdentifier.getCheckoutSessionId());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-1818053545);
                if (!Intrinsics.m123810e(str, "checkout.pay")) {
                    fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
                }
                float f14 = fM48128C5;
                interfaceC3048a.mo12262r();
                C40919n.m122704b(null, presentM146518b2, presentM146518b, presentM146518b3, presentM146518b4, null, null, null, false, null, null, null, C85663c.m269086c(companion2, 0.0f, f14, interfaceC3048a, 6, 1), xx1Var, interfaceC3048a, 0, 0, 4065);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215681a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$h */
    public static final class h implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276494d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f276495e;

        /* renamed from: f */
        public final /* synthetic */ boolean f276496f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276497g;

        /* renamed from: h */
        public final /* synthetic */ CheckoutDetailsBookButtonQuery.CheckoutBookButton f276498h;

        /* renamed from: i */
        public final /* synthetic */ boolean f276499i;

        public h(CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z14, boolean z15, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, boolean z16) {
            this.f276494d = checkoutSessionIdentifier;
            this.f276495e = xx1Var;
            this.f276496f = z14;
            this.f276497g = z15;
            this.f276498h = checkoutBookButton;
            this.f276499i = z16;
        }

        /* renamed from: a */
        public final void m215682a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1870127089, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:477)");
            }
            C69006v1.m215868u(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48127C4(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), this.f276495e, this.f276494d.getCheckoutSessionId(), this.f276496f, this.f276497g, this.f276498h, this.f276499i, "DefaultBookButton", interfaceC3048a, (CheckoutDetailsBookButtonQuery.CheckoutBookButton.f340331c << 15) | 12582912, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215682a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$i */
    public static final class i implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276500d;

        /* renamed from: e */
        public final /* synthetic */ Function2<String, pa0, Unit> f276501e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276502f;

        /* JADX WARN: Multi-variable type inference failed */
        public i(CheckoutSessionIdentifier checkoutSessionIdentifier, Function2<? super String, ? super pa0, Unit> function2, xx1 xx1Var) {
            this.f276500d = checkoutSessionIdentifier;
            this.f276501e = function2;
            this.f276502f = xx1Var;
        }

        /* renamed from: h */
        public static final Unit m215684h(Function2 function2, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            function2.invoke(url, pa0.f197604h);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m215685g(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1809851047, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:493)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), "OKCCModule");
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.f276500d.getCheckoutSessionId());
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C88063h.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C88063h c88063h = (C88063h) abstractC4086d1M258242e;
            interfaceC3048a.mo12271u(-1818013315);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276501e);
            final Function2<String, pa0, Unit> function2 = this.f276501e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.i.m215684h(function2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88065j.m277164b(presentM146518b, null, null, null, null, false, null, null, null, modifierM15206a, (Function1) objMo12199O, this.f276502f, c88063h, interfaceC3048a, 0, C88063h.f364344h << 6, 510);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215685g(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$j */
    public static final class j implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276503d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f276504e;

        /* renamed from: f */
        public final /* synthetic */ boolean f276505f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f276506g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f276507h;

        /* JADX WARN: Multi-variable type inference failed */
        public j(CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super Boolean, Unit> function1, boolean z14, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13) {
            this.f276503d = checkoutSessionIdentifier;
            this.f276504e = function1;
            this.f276505f = z14;
            this.f276506g = function12;
            this.f276507h = function13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m215688i(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m215689k(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215690h(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(843539152, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:513)");
            }
            Map<String, Object> config = it.getConfig();
            boolean zM215660r = C68952g2.m215660r(config != null ? config.get("shouldShowCompressedModule") : null);
            xx1 xx1Var = xx1.f206408l;
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.f276503d.getCheckoutSessionId());
            Modifier modifierM15206a = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), "LoyaltyBurnModule");
            C4095g1.c cVarM173508a = C55612s0.INSTANCE.m173508a();
            interfaceC3048a.mo12197N(1729797275);
            C81550a c81550a = C81550a.f337110a;
            InterfaceC4101i1 interfaceC4101i1M258235a = c81550a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55612s0.class), interfaceC4101i1M258235a, null, cVarM173508a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C55612s0 c55612s0 = (C55612s0) abstractC4086d1M258242e;
            C4095g1.c cVarM195034a = C62675l.INSTANCE.m195034a();
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a2 = c81550a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e2 = C81552c.m258242e(Reflection.m123839c(C62675l.class), interfaceC4101i1M258235a2, "LOYALTY_BURN_VIEWMODEL_KEY", cVarM195034a, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
            interfaceC3048a.mo12221Z();
            C62675l c62675l = (C62675l) abstractC4086d1M258242e2;
            interfaceC3048a.mo12271u(-1817981209);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276504e);
            final Function1<Boolean, Unit> function1 = this.f276504e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.n2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.j.m215688i(function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            boolean z14 = this.f276505f;
            Function1<Boolean, Unit> function13 = this.f276506g;
            interfaceC3048a.mo12271u(-1817961148);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f276507h);
            final Function1<Boolean, Unit> function14 = this.f276507h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sk0.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.j.m215689k(function14, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55631y1.m173530b(null, presentM146518b, null, null, null, false, null, null, null, xx1Var, modifierM15206a, function12, c55612s0, c62675l, zM215660r, z14, function13, (Function1) objMo12199O2, interfaceC3048a, 805306368, (C55612s0.f220318n << 6) | (C62675l.f249583f << 9), 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215690h(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$k */
    public static final class k implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f276508d;

        /* renamed from: e */
        public final /* synthetic */ boolean f276509e;

        /* renamed from: f */
        public final /* synthetic */ String f276510f;

        /* renamed from: g */
        public final /* synthetic */ CheckoutSessionIdentifier f276511g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f276512h;

        /* renamed from: i */
        public final /* synthetic */ boolean f276513i;

        /* renamed from: j */
        public final /* synthetic */ CheckoutDetailsBookButtonQuery.CheckoutBookButton f276514j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f276515k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f276516l;

        public k(boolean z14, boolean z15, String str, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z16, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f276508d = z14;
            this.f276509e = z15;
            this.f276510f = str;
            this.f276511g = checkoutSessionIdentifier;
            this.f276512h = xx1Var;
            this.f276513i = z16;
            this.f276514j = checkoutBookButton;
            this.f276515k = interfaceC53449i1;
            this.f276516l = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m215691a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-183048785, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:543)");
            }
            C68952g2.m215652j(this.f276515k, true);
            C69006v1.m215870w(Modifier.INSTANCE, this.f276508d, this.f276509e, this.f276510f, this.f276511g, this.f276512h, C68952g2.m215655m(this.f276516l), this.f276513i, this.f276514j, interfaceC3048a, (CheckoutDetailsBookButtonQuery.CheckoutBookButton.f340331c << 24) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215691a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$l */
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function1<String, Function3<? super TemplateComponent, ? super InterfaceC3048a, ? super Integer, ? extends Unit>> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, Function3<TemplateComponent, InterfaceC3048a, Integer, Unit>> f276517d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Map<String, Function3<TemplateComponent, InterfaceC3048a, Integer, Unit>> map) {
            super(1, Intrinsics.Kotlin.class, "getViewByType", "TemplateApiView$getViewByType(Ljava/util/Map;Ljava/lang/String;)Lkotlin/jvm/functions/Function3;", 0);
            this.f276517d = map;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> invoke(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return C68952g2.m215647e(this.f276517d, p04);
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$m */
    public static final class m implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f276518d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276519e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276520f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276521g;

        /* renamed from: h */
        public final /* synthetic */ boolean f276522h;

        /* renamed from: i */
        public final /* synthetic */ CheckoutDetailsBookButtonQuery.CheckoutBookButton f276523i;

        /* renamed from: j */
        public final /* synthetic */ boolean f276524j;

        public m(AbstractC3154b0 abstractC3154b0, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z14, boolean z15, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, boolean z16) {
            this.f276518d = abstractC3154b0;
            this.f276519e = checkoutSessionIdentifier;
            this.f276520f = xx1Var;
            this.f276521g = z14;
            this.f276522h = z15;
            this.f276523i = checkoutBookButton;
            this.f276524j = z16;
        }

        /* renamed from: a */
        public final void m215693a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(579749895, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous>.<anonymous>.<anonymous> (TemplateApiView.kt:655)");
            }
            Modifier modifierM6776b = C1882e.m6776b(Modifier.INSTANCE, this.f276518d, null, 0.0f, 6, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C69006v1.m215868u(C1998d1.m7352o(modifierM6776b, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), this.f276520f, this.f276519e.getCheckoutSessionId(), this.f276521g, this.f276522h, this.f276523i, this.f276524j, "StickyBookButton", interfaceC3048a, 12582912 | (CheckoutDetailsBookButtonQuery.CheckoutBookButton.f340331c << 15), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215693a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$n */
    public static final class n implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276525d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f276526e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f276527f;

        /* renamed from: g */
        public final /* synthetic */ String f276528g;

        /* JADX WARN: Multi-variable type inference failed */
        public n(CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, Function1<? super String, Unit> function1, String str) {
            this.f276525d = checkoutSessionIdentifier;
            this.f276526e = xx1Var;
            this.f276527f = function1;
            this.f276528g = str;
        }

        /* renamed from: a */
        public final void m215694a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1134216299, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:175)");
            }
            Map<String, Object> config = it.getConfig();
            C68981o.m215821d(String.valueOf(config != null ? config.get("notificationLocation") : null), this.f276525d.getCheckoutSessionId(), this.f276526e, this.f276527f, this.f276528g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215694a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$o */
    public static final class o implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276529d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f276530e;

        /* renamed from: f */
        public final /* synthetic */ String f276531f;

        /* JADX WARN: Multi-variable type inference failed */
        public o(CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super String, Unit> function1, String str) {
            this.f276529d = checkoutSessionIdentifier;
            this.f276530e = function1;
            this.f276531f = str;
        }

        /* renamed from: a */
        public final void m215695a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48128C5;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1931751380, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:186)");
            }
            TemplateComponentMetadata metadata = it.getMetadata();
            String id4 = metadata != null ? metadata.getId() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            if (Intrinsics.m123810e(id4, "classicCheckoutReroutingBannerAbovePayment")) {
                interfaceC3048a.mo12271u(-536750438);
                fM48128C5 = C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-536684966);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            C68928a2.m215633e(C85663c.m269086c(companion, 0.0f, fM48128C5, interfaceC3048a, 6, 1), this.f276529d.getCheckoutSessionId(), this.f276530e, this.f276531f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215695a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$p */
    public static final class p implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f276532d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276533e;

        /* renamed from: f */
        public final /* synthetic */ boolean f276534f;

        /* renamed from: g */
        public final /* synthetic */ Function1<ErrorScreenIdentifiers, Unit> f276535g;

        /* renamed from: h */
        public final /* synthetic */ CheckoutScreenState f276536h;

        /* JADX WARN: Multi-variable type inference failed */
        public p(boolean z14, CheckoutSessionIdentifier checkoutSessionIdentifier, boolean z15, Function1<? super ErrorScreenIdentifiers, Unit> function1, CheckoutScreenState checkoutScreenState) {
            this.f276532d = z14;
            this.f276533e = checkoutSessionIdentifier;
            this.f276534f = z15;
            this.f276535g = function1;
            this.f276536h = checkoutScreenState;
        }

        /* renamed from: a */
        public final void m215696a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(905163443, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:202)");
            }
            if (this.f276532d) {
                interfaceC3048a.mo12271u(-536322359);
                C78097n.m245373n(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), this.f276533e.getCheckoutSessionId(), this.f276534f, this.f276535g, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-535921498);
                C68965k.m215804f(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), this.f276533e.getCheckoutSessionId(), this.f276536h, this.f276534f, this.f276535g, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m215696a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$q */
    public static final class q implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f276537d;

        public q(float f14) {
            this.f276537d = f14;
        }

        /* renamed from: a */
        public final void m215697a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-121424494, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:225)");
            }
            C34975d.m104550e(C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276537d, interfaceC3048a, 6, 1), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215697a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$r */
    public static final class r implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckoutSessionIdentifier f276538d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f276539e;

        /* JADX WARN: Multi-variable type inference failed */
        public r(CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super String, Unit> function1) {
            this.f276538d = checkoutSessionIdentifier;
            this.f276539e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m215699h(Function1 function1, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            function1.invoke(url);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m215700g(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1148012431, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:234)");
            }
            Modifier modifierM269086c = C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1);
            String checkoutSessionId = this.f276538d.getCheckoutSessionId();
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(xx1.f206408l);
            interfaceC3048a.mo12271u(-1818371223);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f276539e);
            final Function1<String, Unit> function1 = this.f276539e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.p2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68952g2.r.m215699h(function1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55557a2.m173313b(null, checkoutSessionId, null, presentM146518b, null, null, null, null, false, null, null, null, modifierM269086c, (Function1) objMo12199O, interfaceC3048a, 0, 0, 4085);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215700g(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$s */
    public static final class s implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f276540d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276541e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276542f;

        public s(float f14, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var) {
            this.f276540d = f14;
            this.f276541e = checkoutSessionIdentifier;
            this.f276542f = xx1Var;
        }

        /* renamed from: a */
        public final void m215701a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(it) : interfaceC3048a.mo12203Q(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2120366928, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:247)");
            }
            Map<String, Object> config = it.getConfig();
            if (C68952g2.m215660r(config != null ? config.get("shouldShowCompressedModule") : null)) {
                interfaceC3048a.mo12271u(-534538650);
                C25395x.m75316b(null, new ProductSummaryInput(this.f276541e.getCheckoutSessionId(), xh1.f206128j, null, 4, null), null, null, null, false, null, null, null, this.f276541e.getCheckoutSessionId(), this.f276542f, C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276540d, interfaceC3048a, 6, 1), interfaceC3048a, 0, 0, 509);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-534009263);
                C27719m.m82615b(null, new ProductSummaryInput(this.f276541e.getCheckoutSessionId(), xh1.f206128j, null, 4, null), null, null, null, false, null, null, null, this.f276541e.getCheckoutSessionId(), this.f276542f, C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276540d, interfaceC3048a, 6, 1), interfaceC3048a, 0, 0, 509);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215701a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.g2$t */
    public static final class t implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f276543d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276544e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276545f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276546g;

        public t(float f14, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z14) {
            this.f276543d = f14;
            this.f276544e = checkoutSessionIdentifier;
            this.f276545f = xx1Var;
            this.f276546g = z14;
        }

        /* renamed from: a */
        public final void m215702a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1093778991, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:277)");
            }
            C6831v.m29447b(null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(this.f276544e.getCheckoutSessionId()), null, null, null, false, null, null, null, C85663c.m269086c(Modifier.INSTANCE, 0.0f, this.f276543d, interfaceC3048a, 6, 1), this.f276545f, this.f276546g, interfaceC3048a, 0, 0, 4079);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215702a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.g2$u */
    public static final class u implements Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f276547d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276548e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f276549f;

        /* JADX WARN: Multi-variable type inference failed */
        public u(boolean z14, CheckoutSessionIdentifier checkoutSessionIdentifier, Function1<? super String, Unit> function1) {
            this.f276547d = z14;
            this.f276548e = checkoutSessionIdentifier;
            this.f276549f = function1;
        }

        /* renamed from: a */
        public final void m215703a(TemplateComponent it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(67191054, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.TemplateApiView.<anonymous> (TemplateApiView.kt:288)");
            }
            if (this.f276547d) {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion.m146518b(Boolean.TRUE);
                String checkoutSessionId = this.f276548e.getCheckoutSessionId();
                Modifier modifierM15206a = C3519q2.m15206a(C85663c.m269086c(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), interfaceC3048a, 6, 1), "LoyaltySYWModule");
                C4095g1.c cVarM173528a = C55625w1.INSTANCE.m173528a();
                interfaceC3048a.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55625w1.class), interfaceC4101i1M258235a, null, cVarM173528a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12221Z();
                C55565c2.m173323b(null, checkoutSessionId, null, companion.m146518b(xx1.f206408l), presentM146518b, null, null, null, false, null, null, null, modifierM15206a, this.f276549f, (C55625w1) abstractC4086d1M258242e, interfaceC3048a, 0, C55625w1.f220382n << 12, 4069);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, Integer num) {
            m215703a(templateComponent, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0b84  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0b91  */
    /* JADX WARN: Removed duplicated region for block: B:445:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c2  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215646d(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r47, @org.jetbrains.annotations.NotNull final kk0.CheckoutSessionIdentifier r48, @org.jetbrains.annotations.NotNull final md0.xx1 r49, @org.jetbrains.annotations.NotNull final java.lang.String r50, final boolean r51, @org.jetbrains.annotations.NotNull final tk0.CheckoutScreenState r52, @org.jetbrains.annotations.NotNull final java.lang.String r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r57, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r60, final boolean r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super md0.pa0, kotlin.Unit> r62, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r63, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r64, com.p063eg.android.core.template.models.TemplateState r65, final boolean r66, final boolean r67, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r68, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup r69, @org.jetbrains.annotations.NotNull final java.lang.String r70, @org.jetbrains.annotations.NotNull final java.lang.String r71, final boolean r72, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r73, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r74, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r75, androidx.compose.runtime.InterfaceC3048a r76, final int r77, final int r78, final int r79, final int r80) {
        /*
            Method dump skipped, instructions count: 3050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68952g2.m215646d(androidx.compose.ui.Modifier, kk0.a, md0.xx1, java.lang.String, boolean, tk0.t, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.material.h3, com.eg.android.core.template.models.TemplateState, boolean, boolean, xc.a$c, xc.a$d, java.lang.String, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: e */
    public static final Function3<TemplateComponent, InterfaceC3048a, Integer, Unit> m215647e(Map<String, Function3<TemplateComponent, InterfaceC3048a, Integer, Unit>> map, String str) {
        return map.get(str);
    }

    /* renamed from: f */
    public static final Unit m215648f(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m215649g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final Unit m215650h(Modifier modifier, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, String str, boolean z14, CheckoutScreenState checkoutScreenState, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, boolean z15, Function2 function2, Function1 function18, C2749h3 c2749h3, TemplateState templateState, boolean z16, boolean z17, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, String str3, String str4, boolean z18, List list, Function1 function19, Function1 function110, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m215646d(modifier, checkoutSessionIdentifier, xx1Var, str, z14, checkoutScreenState, str2, function1, function12, function13, function14, function15, function16, function17, z15, function2, function18, c2749h3, templateState, z16, z17, checkoutBookButton, checkoutBookingDialogGroup, str3, str4, z18, list, function19, function110, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m215651i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m215652j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final boolean m215653k(ScrollState scrollState) {
        return scrollState.m6678j() >= scrollState.m6677i();
    }

    /* renamed from: l */
    public static final boolean m215654l(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final boolean m215655m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final boolean m215660r(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        return false;
    }
}
