package fn1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import com.p063eg.shareduicomponents.common.C9064R;
import dn1.GiftCardSheetContentState;
import du3.C23268a;
import ge.EgdsParagraph;
import ge.EgdsTextInputFieldFragment;
import hn1.C32422a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.C37286x;
import jm1.ValidationResult;
import ke.UiPrimaryButton;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import md0.PaymentMethodAttributeInput;
import md0.io0;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p513pi.PaymentsTextInputField;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p737xe.PaymentAction;
import p737xe.PaymentDialog;
import p737xe.PaymentForm;
import p737xe.PaymentIcon;
import p737xe.PaymentInformativeInputField;
import qq1.C62940u;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import zm1.EnumC88004a;

/* compiled from: GiftCardSheetContent.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\u001a³\u0001\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ai\u0010\u001d\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001ai\u0010\"\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0001¢\u0006\u0004\b\"\u0010#\u001ai\u0010.\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00022\b\u0010(\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b.\u0010/\u001a)\u00104\u001a\u00020\u00052\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b4\u00105\u001a-\u0010;\u001a\u00020:2\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00032\u0006\u0010'\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<\u001a]\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0@2\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0=2\u0006\u0010?\u001a\u00020\f2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00030@2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bA\u0010B\u001aU\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0@2\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0=2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00030@2\u0006\u00109\u001a\u000208H\u0000¢\u0006\u0004\bC\u0010D\u001a#\u0010G\u001a\u00020\u00052\b\u0010E\u001a\u0004\u0018\u00010\f2\b\u0010F\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\bG\u0010H\u001a!\u0010J\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010,H\u0001¢\u0006\u0004\bJ\u0010K\u001a'\u0010N\u001a\u0004\u0018\u00010M2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0=H\u0002¢\u0006\u0004\bN\u0010O\u001a\u000f\u0010P\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010Q¨\u0006S²\u0006\u000e\u0010 \u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010R\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lxe/i0;", "form", "Lkotlin/Function1;", "", "Lmd0/jp2;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Ldn1/b;", "giftCardSheetContentState", "Lkotlin/Function2;", "", "onValueChange", "updateErrorMessage", "Lzm1/a;", "trackGiftCardModuleEvent", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isNewInModuleErrorEnabled", "Lkotlin/Function0;", "onAdditionalDismissRequest", "A", "(Lxe/i0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ldn1/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lxe/i0$a;", "elements", "isValidatedAllFieldValue", "x", "(Ljava/util/List;Ldn1/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "validateFields", "shouldRequestFocus", "resetShouldRequestFocus", "O", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ldn1/b;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lpi/k5;", "field", "Ld2/q0;", "inputValue", "errorMessage", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trailingIcon", "validate", "Lxe/l;", "infoClickAction", "W", "(Lpi/k5;Ld2/q0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lkotlin/jvm/functions/Function0;Lxe/l;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f2;", "bottomSheetState", "Lcq1/j;", "bottomSheetDialogHelper", "d0", "(Landroidx/compose/material/f2;Lcq1/j;Lxe/l;Landroidx/compose/runtime/a;I)V", "Lge/ca$c;", "validationRules", "Ljm1/x;", "checkoutValidationEngine", "Ljm1/d2;", "l0", "(Ljava/util/List;Ljava/lang/String;Ljm1/x;)Ljm1/d2;", "", "inputValueMap", "fieldName", "", "n0", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljm1/x;)Ljava/util/Map;", "m0", "(Ljava/util/Map;Ljava/util/Map;Ljm1/x;)Ljava/util/Map;", "heading", GrowthMobileProviderImpl.MESSAGE, "M", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "data", "g0", "(Landroidx/compose/ui/Modifier;Lxe/l;Landroidx/compose/runtime/a;I)V", "inputValueErrorState", "", "k0", "(Ljava/util/Map;)Ljava/lang/Integer;", "j0", "()Ljava/lang/String;", "validatedOnFocusChange", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fn1.d0 */
/* loaded from: classes18.dex */
public final class C27635d0 {

    /* compiled from: GiftCardSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardSheetContentKt$GiftCardSheetInputFields$1$1", m123675f = "GiftCardSheetContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fn1.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101871d;

        /* renamed from: e */
        public final /* synthetic */ boolean f101872e;

        /* renamed from: f */
        public final /* synthetic */ GiftCardSheetContentState f101873f;

        /* renamed from: g */
        public final /* synthetic */ List<C3143y> f101874g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f101875h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, GiftCardSheetContentState giftCardSheetContentState, List<C3143y> list, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101872e = z14;
            this.f101873f = giftCardSheetContentState;
            this.f101874g = list;
            this.f101875h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101872e, this.f101873f, this.f101874g, this.f101875h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101871d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f101872e) {
                Integer numM82201k0 = C27635d0.m82201k0(this.f101873f.m66720e());
                if (numM82201k0 != null) {
                    this.f101874g.get(numM82201k0.intValue()).m13095g();
                }
                this.f101875h.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardSheetContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn1.d0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f101876d;

        /* renamed from: e */
        public final /* synthetic */ PaymentAction f101877e;

        /* compiled from: GiftCardSheetContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fn1.d0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PaymentAction f101878d;

            public a(PaymentAction paymentAction) {
                this.f101878d = paymentAction;
            }

            /* renamed from: a */
            public final void m82221a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1322817926, i14, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.IconInfoBottomSheet.<anonymous>.<anonymous> (GiftCardSheetContent.kt:394)");
                }
                C27635d0.m82193g0(Modifier.INSTANCE, this.f101878d, interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m82221a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(C2738f2 c2738f2, PaymentAction paymentAction) {
            this.f101876d = c2738f2;
            this.f101877e = paymentAction;
        }

        /* renamed from: a */
        public final void m82220a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(790292188, i14, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.IconInfoBottomSheet.<anonymous> (GiftCardSheetContent.kt:387)");
            }
            C87004d.m273024e(new AbstractC7990d.b(null, C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048a, 0), false, C76975c.m241308e(1322817926, true, new a(this.f101877e), interfaceC3048a, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "InfoIconBottomSheet"), this.f101876d, true, false, false, null, interfaceC3048a, 224304 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82220a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82154A(@org.jetbrains.annotations.NotNull final p737xe.PaymentForm r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<md0.PaymentMethodAttributeInput>, kotlin.Unit> r38, androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull final dn1.GiftCardSheetContentState r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zm1.EnumC88004a, kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, @org.jetbrains.annotations.NotNull final md0.xx1 r45, final boolean r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1139
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fn1.C27635d0.m82154A(xe.i0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, dn1.b, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: B */
    public static final boolean m82155B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final Unit m82156C(String str) {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m82157D(Function0 function0, Function2 function2, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        m82163J(function2, function0, key, value);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m82158E(GiftCardSheetContentState giftCardSheetContentState, PaymentForm paymentForm, Function2 function2, String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        m82165L(giftCardSheetContentState, paymentForm, function2, fieldName);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m82159F(PaymentForm paymentForm, Function1 function1, Modifier modifier, GiftCardSheetContentState giftCardSheetContentState, Function2 function2, Function2 function22, Function1 function12, String str, xx1 xx1Var, boolean z14, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m82154A(paymentForm, function1, modifier, giftCardSheetContentState, function2, function22, function12, str, xx1Var, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m82160G(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public static final Unit m82161H(InterfaceC53449i1 interfaceC53449i1) {
        m82160G(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m82162I(GiftCardSheetContentState giftCardSheetContentState, PaymentForm paymentForm, Function2 function2, InterfaceC53449i1 interfaceC53449i1) {
        Map<String, String> mapM82205m0 = m82205m0(giftCardSheetContentState.m66721f(), C32422a.m96028a(paymentForm.m260613a()), giftCardSheetContentState.getCheckoutValidationEngine());
        for (Map.Entry<String, String> entry : mapM82205m0.entrySet()) {
            m82164K(function2, entry.getKey(), entry.getValue());
        }
        m82160G(interfaceC53449i1, true);
        Collection<String> collectionValues = mapM82205m0.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((String) it.next()) != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: J */
    public static final void m82163J(Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0, String str, String str2) {
        function2.invoke(str, str2);
        function0.invoke();
    }

    /* renamed from: K */
    public static final void m82164K(Function2<? super String, ? super String, Unit> function2, String str, String str2) {
        function2.invoke(str, str2);
    }

    /* renamed from: L */
    public static final void m82165L(GiftCardSheetContentState giftCardSheetContentState, PaymentForm paymentForm, Function2<? super String, ? super String, Unit> function2, String str) {
        for (Map.Entry<String, String> entry : m82207n0(giftCardSheetContentState.m66721f(), str, C32422a.m96028a(paymentForm.m260613a()), giftCardSheetContentState.getCheckoutValidationEngine()).entrySet()) {
            m82164K(function2, entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: M */
    public static final void m82166M(String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-699405612);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            str4 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-699405612, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardSheetErrorBanner (GiftCardSheetContent.kt:466)");
            }
            int i16 = i15 << 6;
            str3 = str;
            str4 = str2;
            C18432h.m45947j(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "GiftCardSheetErrorBanner"), new AbstractC79142e.b(EnumC79139b.f325966e), str3, str4, null, null, EnumC79141d.f325973f, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572870 | (i16 & 896) | (i16 & 7168), 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27635d0.m82167N(str3, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m82167N(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82166M(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r14v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r6v24, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [int] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* renamed from: O */
    public static final void m82168O(@NotNull final List<PaymentForm.Element> elements, @NotNull final Function2<? super String, ? super String, Unit> onValueChange, @NotNull final Function1<? super String, Unit> validateFields, @NotNull final GiftCardSheetContentState giftCardSheetContentState, final boolean z14, @NotNull final Function0<Unit> resetShouldRequestFocus, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z15;
        Iterator it;
        int i15;
        int i16;
        PaymentIcon paymentIcon;
        PaymentIcon.Action action;
        PaymentIcon paymentIcon2;
        PaymentIcon.Icon icon;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(validateFields, "validateFields");
        Intrinsics.checkNotNullParameter(giftCardSheetContentState, "giftCardSheetContentState");
        Intrinsics.checkNotNullParameter(resetShouldRequestFocus, "resetShouldRequestFocus");
        ?? Mo12172C = interfaceC3048a.mo12172C(824513359);
        int i17 = (i14 & 6) == 0 ? (Mo12172C.mo12203Q(elements) ? 4 : 2) | i14 : i14;
        int i18 = 32;
        if ((i14 & 48) == 0) {
            i17 |= Mo12172C.mo12203Q(onValueChange) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= Mo12172C.mo12203Q(validateFields) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= Mo12172C.mo12203Q(giftCardSheetContentState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            z15 = z14;
            i17 |= Mo12172C.mo12274v(z15) ? 16384 : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((196608 & i14) == 0) {
            i17 |= Mo12172C.mo12203Q(resetShouldRequestFocus) ? 131072 : 65536;
        }
        int i19 = i17;
        if ((74899 & i19) == 74898 && Mo12172C.mo12229d()) {
            Mo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(824513359, i19, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardSheetInputFields (GiftCardSheetContent.kt:230)");
            }
            Mo12172C.mo12271u(-674203409);
            Object objMo12199O = Mo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<PaymentForm.Element> list = elements;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (PaymentForm.Element element : list) {
                    arrayList.add(new C3143y());
                }
                Mo12172C.mo12187I(arrayList);
                objMo12199O = arrayList;
            }
            List list2 = (List) objMo12199O;
            Mo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(z15);
            Mo12172C.mo12271u(-674200437);
            boolean z16 = false;
            boolean zMo12203Q = ((57344 & i19) == 16384) | Mo12172C.mo12203Q(giftCardSheetContentState) | Mo12172C.mo12203Q(list2) | ((458752 & i19) == 131072);
            Object objMo12199O2 = Mo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(z15, giftCardSheetContentState, list2, resetShouldRequestFocus, null);
                list2 = list2;
                Mo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            Mo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, Mo12172C, (i19 >> 12) & 14);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(Mo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), Mo12172C, 0);
            int iM167445a = C53447i.m167445a(Mo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = Mo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(Mo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (Mo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            Mo12172C.mo12250n();
            if (Mo12172C.getInserting()) {
                Mo12172C.mo12213V(function0M14357a);
            } else {
                Mo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(Mo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Mo12172C.mo12271u(2024646395);
            Iterator it4 = elements.iterator();
            int i24 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i25 = i24 + 1;
                if (i24 < 0) {
                    C41063f.m123537x();
                }
                PaymentForm.Element element2 = (PaymentForm.Element) next;
                if (element2.getPaymentInputTextFieldGC() != null) {
                    Mo12172C.mo12271u(1298854309);
                    final PaymentsTextInputField paymentsTextInputField = element2.getPaymentInputTextFieldGC().getContent().getPaymentsTextInputField();
                    String str = giftCardSheetContentState.m66721f().get("CARD_NUMBER");
                    String str2 = str == null ? "" : str;
                    String str3 = giftCardSheetContentState.m66721f().get("CARD_NUMBER");
                    final TextFieldValue textFieldValue = new TextFieldValue(str2, C81435u0.m257777a(str3 != null ? str3.length() : z16), (C81433t0) null, 4, (DefaultConstructorMarker) null);
                    Mo12172C.mo12271u(-1066462798);
                    boolean z17 = (i19 & 112) == i18 ? true : z16;
                    Object objMo12199O3 = Mo12172C.mo12199O();
                    if (z17 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: fn1.c0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27635d0.m82169P(onValueChange, (String) obj);
                            }
                        };
                        Mo12172C.mo12187I(objMo12199O3);
                    }
                    Function1 function1 = (Function1) objMo12199O3;
                    Mo12172C.mo12262r();
                    String str4 = giftCardSheetContentState.m66720e().get("CARD_NUMBER");
                    Mo12172C.mo12271u(-1066455857);
                    boolean z18 = (i19 & 896) == 256;
                    Object objMo12199O4 = Mo12172C.mo12199O();
                    if (z18 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: fn1.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C27635d0.m82170Q(validateFields);
                            }
                        };
                        Mo12172C.mo12187I(objMo12199O4);
                    }
                    Function0 function0 = (Function0) objMo12199O4;
                    Mo12172C.mo12262r();
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Mo12172C.mo12271u(-1066449227);
                    boolean zMo12203Q2 = Mo12172C.mo12203Q(paymentsTextInputField) | Mo12172C.mo12268t(textFieldValue);
                    Object objMo12199O5 = Mo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: fn1.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27635d0.m82171R(paymentsTextInputField, textFieldValue, (InterfaceC77038w) obj);
                            }
                        };
                        Mo12172C.mo12187I(objMo12199O5);
                    }
                    Mo12172C.mo12262r();
                    it = it4;
                    Modifier modifierM13102a = C3144z.m13102a(C77028m.m241498f(companion3, false, (Function1) objMo12199O5, 1, null), (C3143y) list2.get(i24));
                    i15 = i19;
                    m82176W(paymentsTextInputField, textFieldValue, function1, str4, null, function0, null, modifierM13102a, Mo12172C, 1572864, 16);
                    Mo12172C.mo12262r();
                    i16 = 32;
                } else {
                    it = it4;
                    boolean z19 = z16;
                    i15 = i19;
                    if (element2.getPaymentInformativeInputField() != null) {
                        Mo12172C.mo12271u(1300276868);
                        final PaymentInformativeInputField paymentInformativeInputField = element2.getPaymentInformativeInputField();
                        String str5 = giftCardSheetContentState.m66721f().get("PIN");
                        String str6 = str5 == null ? "" : str5;
                        String str7 = giftCardSheetContentState.m66721f().get("PIN");
                        final TextFieldValue textFieldValue2 = new TextFieldValue(str6, C81435u0.m257777a(str7 != null ? str7.length() : z19), (C81433t0) null, 4, (DefaultConstructorMarker) null);
                        PaymentsTextInputField paymentsTextInputField2 = paymentInformativeInputField.getContent().getPaymentsTextInputField();
                        PaymentInformativeInputField.InteractiveIcon interactiveIcon = paymentInformativeInputField.getInteractiveIcon();
                        Icon icon2 = (interactiveIcon == null || (paymentIcon2 = interactiveIcon.getPaymentIcon()) == null || (icon = paymentIcon2.getIcon()) == null) ? null : icon.getIcon();
                        String str8 = giftCardSheetContentState.m66720e().get("PIN");
                        PaymentInformativeInputField.InteractiveIcon interactiveIcon2 = paymentInformativeInputField.getInteractiveIcon();
                        PaymentAction paymentAction = (interactiveIcon2 == null || (paymentIcon = interactiveIcon2.getPaymentIcon()) == null || (action = paymentIcon.getAction()) == null) ? null : action.getPaymentAction();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        Mo12172C.mo12271u(-1066399463);
                        boolean zMo12203Q3 = Mo12172C.mo12203Q(paymentInformativeInputField) | Mo12172C.mo12268t(textFieldValue2);
                        Object objMo12199O6 = Mo12172C.mo12199O();
                        if (zMo12203Q3 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O6 = new Function1() { // from class: fn1.j
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C27635d0.m82172S(paymentInformativeInputField, textFieldValue2, (InterfaceC77038w) obj);
                                }
                            };
                            Mo12172C.mo12187I(objMo12199O6);
                        }
                        Mo12172C.mo12262r();
                        Modifier modifierM13102a2 = C3144z.m13102a(C77028m.m241498f(companion4, z19, (Function1) objMo12199O6, 1, null), (C3143y) list2.get(i24));
                        Mo12172C.mo12271u(-1066416017);
                        boolean z24 = (i15 & 112) == 32 ? true : z19;
                        Object objMo12199O7 = Mo12172C.mo12199O();
                        if (z24 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O7 = new Function1() { // from class: fn1.k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C27635d0.m82173T(onValueChange, (String) obj);
                                }
                            };
                            Mo12172C.mo12187I(objMo12199O7);
                        }
                        Function1 function12 = (Function1) objMo12199O7;
                        Mo12172C.mo12262r();
                        Mo12172C.mo12271u(-1066407700);
                        boolean z25 = (i15 & 896) == 256;
                        Object objMo12199O8 = Mo12172C.mo12199O();
                        if (z25 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O8 = new Function0() { // from class: fn1.l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C27635d0.m82174U(validateFields);
                                }
                            };
                            Mo12172C.mo12187I(objMo12199O8);
                        }
                        Mo12172C.mo12262r();
                        i16 = 32;
                        m82176W(paymentsTextInputField2, textFieldValue2, function12, str8, icon2, (Function0) objMo12199O8, paymentAction, modifierM13102a2, Mo12172C, 0, 0);
                        Mo12172C.mo12262r();
                    } else {
                        i16 = 32;
                        Mo12172C.mo12271u(1301721251);
                        Mo12172C.mo12262r();
                    }
                }
                z16 = false;
                i19 = i15;
                i24 = i25;
                it4 = it;
                i18 = i16;
            }
            Mo12172C.mo12262r();
            Mo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = Mo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27635d0.m82175V(elements, onValueChange, validateFields, giftCardSheetContentState, z14, resetShouldRequestFocus, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m82169P(Function2 function2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke("CARD_NUMBER", it);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m82170Q(Function1 function1) {
        function1.invoke("CARD_NUMBER");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m82171R(PaymentsTextInputField paymentsTextInputField, TextFieldValue textFieldValue, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241670w0(semantics, new C81400d(paymentsTextInputField.getLabel() + CollectionsKt.m123302E0(C41407m.m130433z1(textFieldValue.m62133h(), 1), " ", null, null, 0, null, null, 62, null), null, null, 6, null));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m82172S(PaymentInformativeInputField paymentInformativeInputField, TextFieldValue textFieldValue, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241670w0(semantics, new C81400d(paymentInformativeInputField.getName() + CollectionsKt.m123302E0(C41407m.m130433z1(textFieldValue.m62133h(), 1), " ", null, null, 0, null, null, 62, null), null, null, 6, null));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m82173T(Function2 function2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke("PIN", it);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m82174U(Function1 function1) {
        function1.invoke("PIN");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m82175V(List list, Function2 function2, Function1 function1, GiftCardSheetContentState giftCardSheetContentState, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82168O(list, function2, function1, giftCardSheetContentState, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0138  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82176W(@org.jetbrains.annotations.NotNull final p513pi.PaymentsTextInputField r34, @org.jetbrains.annotations.NotNull final p166d2.TextFieldValue r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final java.lang.String r37, com.bex.graphqlmodels.egds.fragment.Icon r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, final p737xe.PaymentAction r40, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fn1.C27635d0.m82176W(pi.k5, d2.q0, kotlin.jvm.functions.Function1, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, kotlin.jvm.functions.Function0, xe.l, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final boolean m82177X(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Y */
    public static final void m82178Y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Z */
    public static final Unit m82179Z(Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.mo12973b()) {
            m82178Y(interfaceC53449i1, true);
        } else if (m82177X(interfaceC53449i1)) {
            function0.invoke();
            m82178Y(interfaceC53449i1, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m82181a0(PaymentAction paymentAction, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        if (paymentAction != null) {
            C9033a.m35720a(interfaceC84103o0, c2738f2);
        }
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m82183b0(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m82185c0(PaymentsTextInputField paymentsTextInputField, TextFieldValue textFieldValue, Function1 function1, String str, Icon icon, Function0 function0, PaymentAction paymentAction, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82176W(paymentsTextInputField, textFieldValue, function1, str, icon, function0, paymentAction, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m82187d0(@NotNull final C2738f2 bottomSheetState, @NotNull final C20475j bottomSheetDialogHelper, final PaymentAction paymentAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1588753604);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1588753604, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.IconInfoBottomSheet (GiftCardSheetContent.kt:381)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            if (bottomSheetState.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(1545100853);
                boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: fn1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27635d0.m82189e0(coroutineScope, bottomSheetState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData((Function0) objMo12199O2, C76975c.m241308e(790292188, true, new b(bottomSheetState, paymentAction), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                bottomSheetDialogHelper.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27635d0.m82191f0(bottomSheetState, bottomSheetDialogHelper, paymentAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m82189e0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m82191f0(C2738f2 c2738f2, C20475j c20475j, PaymentAction paymentAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82187d0(c2738f2, c20475j, paymentAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m82193g0(@NotNull final Modifier modifier, final PaymentAction paymentAction, InterfaceC3048a interfaceC3048a, final int i14) {
        PaymentAction.OnPaymentShowDialogAction onPaymentShowDialogAction;
        PaymentAction.Dialog dialog;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-210283134);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-210283134, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.InfoIconBottomSheetContent (GiftCardSheetContent.kt:484)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48247R4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48247R4(interfaceC3048aMo12172C, i16), c18518c.m48247R4(interfaceC3048aMo12172C, i16), 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PaymentDialog paymentDialog = (paymentAction == null || (onPaymentShowDialogAction = paymentAction.getOnPaymentShowDialogAction()) == null || (dialog = onPaymentShowDialogAction.getDialog()) == null) ? null : dialog.getPaymentDialog();
            interfaceC3048aMo12172C.mo12271u(484045598);
            if (paymentDialog != null) {
                interfaceC3048aMo12172C.mo12271u(484046518);
                for (PaymentDialog.Element element : paymentDialog.m260586a()) {
                    interfaceC3048aMo12172C.mo12271u(484047651);
                    if (element.getPaymentParagraph() != null) {
                        C62940u.m195924b(C3519q2.m15206a(Modifier.INSTANCE, "InfoIconBottomSheetContent"), null, false, null, null, 0, new EgdsParagraph(element.getPaymentParagraph().getEgdsText().getEgdsText().getText(), io0.f193081g), interfaceC3048aMo12172C, 6, 62);
                        C2049t1.m7612a(C2043r1.m7574i(modifier, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27635d0.m82195h0(modifier, paymentAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m82195h0(Modifier modifier, PaymentAction paymentAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82193g0(modifier, paymentAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final String m82199j0() {
        return "MESSAGE_MODULE_VIEWMODEL_KEYGIFTCARD_IN_MODULE";
    }

    /* renamed from: k0 */
    public static final Integer m82201k0(Map<String, String> map) {
        String str = map.get("CARD_NUMBER");
        if (str != null && str.length() != 0) {
            return 0;
        }
        String str2 = map.get("PIN");
        return (str2 == null || str2.length() == 0) ? null : 1;
    }

    /* renamed from: l0 */
    public static final ValidationResult m82203l0(List<EgdsTextInputFieldFragment.Validation> list, String str, C37286x c37286x) {
        return c37286x.m111474f(list, str);
    }

    @NotNull
    /* renamed from: m0 */
    public static final Map<String, String> m82205m0(@NotNull Map<String, String> inputValueMap, @NotNull Map<String, List<EgdsTextInputFieldFragment.Validation>> validationRules, @NotNull C37286x checkoutValidationEngine) {
        Intrinsics.checkNotNullParameter(inputValueMap, "inputValueMap");
        Intrinsics.checkNotNullParameter(validationRules, "validationRules");
        Intrinsics.checkNotNullParameter(checkoutValidationEngine, "checkoutValidationEngine");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = inputValueMap.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(m82207n0(inputValueMap, it.next().getKey(), validationRules, checkoutValidationEngine));
        }
        return linkedHashMap;
    }

    /* renamed from: n0 */
    public static final Map<String, String> m82207n0(Map<String, String> map, String str, Map<String, List<EgdsTextInputFieldFragment.Validation>> map2, C37286x c37286x) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<EgdsTextInputFieldFragment.Validation> listM123527n = map2.get(str);
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        String str2 = map.get(str);
        if (str2 == null) {
            str2 = "";
        }
        ValidationResult validationResultM82203l0 = m82203l0(listM123527n, str2, c37286x);
        if (validationResultM82203l0.getHasError()) {
            linkedHashMap.put(str, validationResultM82203l0.getErrorMessage());
            return linkedHashMap;
        }
        linkedHashMap.put(str, null);
        return linkedHashMap;
    }

    /* renamed from: x */
    public static final void m82217x(@NotNull final List<PaymentForm.Element> elements, @NotNull final GiftCardSheetContentState giftCardSheetContentState, @NotNull final Modifier modifier, @NotNull final Function1<? super List<PaymentMethodAttributeInput>, Unit> onClick, @NotNull final Function1<? super EnumC88004a, Unit> trackGiftCardModuleEvent, @NotNull final Function0<Boolean> isValidatedAllFieldValue, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(giftCardSheetContentState, "giftCardSheetContentState");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(trackGiftCardModuleEvent, "trackGiftCardModuleEvent");
        Intrinsics.checkNotNullParameter(isValidatedAllFieldValue, "isValidatedAllFieldValue");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1397889321);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(elements) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(giftCardSheetContentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        int i18 = i14 & 24576;
        int i19 = Http2.INITIAL_MAX_FRAME_SIZE;
        if (i18 == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(trackGiftCardModuleEvent) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(isValidatedAllFieldValue) ? 131072 : 65536;
        }
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1397889321, i17, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardApplyButton (GiftCardSheetContent.kt:183)");
            }
            for (PaymentForm.Element element : elements) {
                interfaceC3048aMo12172C.mo12271u(-779567586);
                if (element.getPaymentPrimaryButton() != null) {
                    UiPrimaryButton uiPrimaryButton = element.getPaymentPrimaryButton().getButton().getUiPrimaryButton();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "GiftCardSheetButton - " + uiPrimaryButton.getPrimary());
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, uiPrimaryButton.getPrimary(), false, false, false, null, 122, null);
                    interfaceC3048aMo12172C.mo12271u(-976639117);
                    boolean zMo12203Q = ((57344 & i17) == i19) | ((458752 & i17) == 131072) | ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(giftCardSheetContentState);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: fn1.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C27635d0.m82218y(trackGiftCardModuleEvent, isValidatedAllFieldValue, onClick, giftCardSheetContentState);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i15 = i17;
                    i16 = i19;
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
                } else {
                    i15 = i17;
                    i16 = i19;
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = i15;
                i19 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27635d0.m82219z(elements, giftCardSheetContentState, modifier, onClick, trackGiftCardModuleEvent, isValidatedAllFieldValue, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m82218y(Function1 function1, Function0 function0, Function1 function12, GiftCardSheetContentState giftCardSheetContentState) {
        function1.invoke(EnumC88004a.f364176g);
        if (((Boolean) function0.invoke()).booleanValue()) {
            String str = giftCardSheetContentState.m66721f().get("CARD_NUMBER");
            if (str == null) {
                str = "";
            }
            PaymentMethodAttributeInput paymentMethodAttributeInput = new PaymentMethodAttributeInput("CARD_NUMBER", str);
            String str2 = giftCardSheetContentState.m66721f().get("PIN");
            function12.invoke(C41063f.m123530q(paymentMethodAttributeInput, new PaymentMethodAttributeInput("PIN", str2 != null ? str2 : "")));
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m82219z(List list, GiftCardSheetContentState giftCardSheetContentState, Modifier modifier, Function1 function1, Function1 function12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82217x(list, giftCardSheetContentState, modifier, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
