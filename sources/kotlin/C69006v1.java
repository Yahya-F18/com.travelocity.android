package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kk0.CheckoutSessionIdentifier;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa0;
import md0.xx1;
import p735xc.CheckoutDetailsBookButtonQuery;
import tk0.CheckoutScreenState;

/* compiled from: NonTemplateApiView.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\u001a\u0087\u0003\u0010+\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0017\u001a\u00020\b2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b+\u0010,\u001aS\u00100\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0006H\u0001¢\u0006\u0004\b0\u00101\u001a[\u00104\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010 H\u0001¢\u0006\u0004\b4\u00105¨\u00067²\u0006\f\u00106\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkk0/a;", "moduleIdentifiers", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "tripId", "", "shouldShowBookingDialog", "Ltk0/t;", "uiState", "legacyUrl", "Lkotlin/Function1;", "", "navigateToWebView", "shouldShowLoadingSpinner", "criticalModuleLoadingState", "loyaltyBurnModuleLoadingState", "partialBurnInputFocusState", "handleRedirectUrl", "Lym1/a;", "navigateToError", "isBookButtonEnabled", "Lkotlin/Function2;", "Lmd0/pa0;", "navigateToOKCCApplicationWebView", "onShowToast", "Landroidx/compose/material/h3;", "snackBarHostState", "isUserLoggedIn", "isBookingInProgress", "Lxc/a$c;", "checkoutBookButtonData", "Lxc/a$d;", "checkoutBookingDialogData", "buildVariant", "domainUrl", "isProductionEndpoint", "", "filterFOPList", "toggleBookingLoaderState", "toggleCenterLoadingSpinner", "y", "(Landroidx/compose/ui/Modifier;Lkk0/a;Lmd0/xx1;Ljava/lang/String;ZLtk0/t;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;ZZLxc/a$c;Lxc/a$d;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "checkoutSessionId", "isQueryBoundBookButtonEnabled", "testTag", "u", "(Landroidx/compose/ui/Modifier;Lmd0/xx1;Ljava/lang/String;ZZLxc/a$c;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "isStickyBookButtonVisible", "buttonsData", "w", "(Landroidx/compose/ui/Modifier;ZZLjava/lang/String;Lkk0/a;Lmd0/xx1;ZZLxc/a$c;Landroidx/compose/runtime/a;II)V", "hasScrolledToEnd", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.v1 */
/* loaded from: classes17.dex */
public final class C69006v1 {

    /* compiled from: NonTemplateApiView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.v1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f276763d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutSessionIdentifier f276764e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276765f;

        /* renamed from: g */
        public final /* synthetic */ boolean f276766g;

        /* renamed from: h */
        public final /* synthetic */ boolean f276767h;

        /* renamed from: i */
        public final /* synthetic */ CheckoutDetailsBookButtonQuery.CheckoutBookButton f276768i;

        /* renamed from: j */
        public final /* synthetic */ boolean f276769j;

        public a(AbstractC3154b0 abstractC3154b0, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z14, boolean z15, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, boolean z16) {
            this.f276763d = abstractC3154b0;
            this.f276764e = checkoutSessionIdentifier;
            this.f276765f = xx1Var;
            this.f276766g = z14;
            this.f276767h = z15;
            this.f276768i = checkoutBookButton;
            this.f276769j = z16;
        }

        /* renamed from: a */
        public final void m215874a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2063153930, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.NonTemplateApiView.<anonymous>.<anonymous> (NonTemplateApiView.kt:612)");
            }
            Modifier modifierM6776b = C1882e.m6776b(Modifier.INSTANCE, this.f276763d, null, 0.0f, 6, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C69006v1.m215868u(C1998d1.m7352o(modifierM6776b, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), this.f276765f, this.f276764e.getCheckoutSessionId(), this.f276766g, this.f276767h, this.f276768i, this.f276769j, "StickyBookButton", interfaceC3048a, 12582912 | (CheckoutDetailsBookButtonQuery.CheckoutBookButton.f340331c << 15), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215874a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m215828A(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final boolean m215829B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final Unit m215830C(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m215831D(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(url);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m215832E(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m215833F(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m215834G(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m215835H(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m215836I(Function2 function2, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function2.invoke(url, pa0.f197604h);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m215837J(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(!z14));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m215838K(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m215839L(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m215840M(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m215841N(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m215842O(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(!z14));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m215843P(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m215844Q(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m215845R(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(url);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m215846S(Modifier modifier, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, String str, boolean z14, CheckoutScreenState checkoutScreenState, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, boolean z15, Function2 function2, Function1 function18, C2749h3 c2749h3, boolean z16, boolean z17, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, String str3, String str4, boolean z18, List list, Function1 function19, Function1 function110, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m215872y(modifier, checkoutSessionIdentifier, xx1Var, str, z14, checkoutScreenState, str2, function1, function12, function13, function14, function15, function16, function17, z15, function2, function18, c2749h3, z16, z17, checkoutBookButton, checkoutBookingDialogGroup, str3, str4, z18, list, function19, function110, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m215847T(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab A[PHI: r10
  0x00ab: PHI (r10v15 int) = (r10v0 int), (r10v6 int), (r10v7 int) binds: [B:55:0x00a9, B:65:0x00c3, B:64:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215868u(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final md0.xx1 r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, final boolean r19, final boolean r20, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r21, final boolean r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69006v1.m215868u(androidx.compose.ui.Modifier, md0.xx1, java.lang.String, boolean, boolean, xc.a$c, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m215869v(Modifier modifier, xx1 xx1Var, String str, boolean z14, boolean z15, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, boolean z16, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215868u(modifier, xx1Var, str, z14, z15, checkoutBookButton, z16, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc A[PHI: r14
  0x00fc: PHI (r14v21 int) = (r14v0 int), (r14v6 int), (r14v7 int) binds: [B:86:0x00fa, B:96:0x0114, B:95:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215870w(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r27, final boolean r28, final boolean r29, @org.jetbrains.annotations.NotNull final java.lang.String r30, @org.jetbrains.annotations.NotNull final kk0.CheckoutSessionIdentifier r31, @org.jetbrains.annotations.NotNull final md0.xx1 r32, final boolean r33, final boolean r34, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69006v1.m215870w(androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, kk0.a, md0.xx1, boolean, boolean, xc.a$c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m215871x(Modifier modifier, boolean z14, boolean z15, String str, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, boolean z16, boolean z17, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215870w(modifier, z14, z15, str, checkoutSessionIdentifier, xx1Var, z16, z17, checkoutBookButton, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x16ce  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x1725  */
    /* JADX WARN: Removed duplicated region for block: B:750:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b7  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215872y(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r72, @org.jetbrains.annotations.NotNull final kk0.CheckoutSessionIdentifier r73, @org.jetbrains.annotations.NotNull final md0.xx1 r74, @org.jetbrains.annotations.NotNull final java.lang.String r75, final boolean r76, @org.jetbrains.annotations.NotNull final tk0.CheckoutScreenState r77, @org.jetbrains.annotations.NotNull final java.lang.String r78, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r79, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r80, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r81, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r82, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r83, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r84, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r85, final boolean r86, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super md0.pa0, kotlin.Unit> r87, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r88, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r89, final boolean r90, final boolean r91, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r92, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup r93, @org.jetbrains.annotations.NotNull final java.lang.String r94, @org.jetbrains.annotations.NotNull final java.lang.String r95, final boolean r96, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r97, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r98, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r99, androidx.compose.runtime.InterfaceC3048a r100, final int r101, final int r102, final int r103, final int r104) {
        /*
            Method dump skipped, instructions count: 5932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69006v1.m215872y(androidx.compose.ui.Modifier, kk0.a, md0.xx1, java.lang.String, boolean, tk0.t, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.material.h3, boolean, boolean, xc.a$c, xc.a$d, java.lang.String, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: z */
    public static final boolean m215873z(ScrollState scrollState) {
        return scrollState.m6678j() >= scrollState.m6677i();
    }
}
