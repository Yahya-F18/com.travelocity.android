package mo1;

import android.annotation.SuppressLint;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import ge.EgdsTextInputFieldFragment;
import ie.EgdsMaxLengthInputValidation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.C37286x;
import jm1.ValidationError;
import jm1.ValidationResult;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p166d2.TextFieldValue;
import p662v4.C77246a;
import p724x1.C81433t0;
import p724x1.C81435u0;
import qr1.C62963h;
import sb3.EnumC68191p;
import sb3.IconData;
import to1.C73804f;

/* compiled from: PaymentTextInputField.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \b\u0001\u0018\u00002\u00020\u0001Bç\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012 \u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0013\u0012\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100!2\b\b\u0002\u0010$\u001a\u00020\u0011H\u0001¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b)\u0010*J?\u00101\u001a\u00020\u0006*\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020/H\u0003¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100!H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u0004\u0018\u000106*\u00020\u0000H\u0003¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010AR(\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R.\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010>R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR(\u0010R\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u0010K\u0012\u0004\bP\u0010Q\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010T\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010@¨\u0006V²\u0006\u000e\u0010U\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmo1/q;", "Lmo1/i;", "Lmo1/t;", "data", "Lkotlin/Function2;", "", "", "onValueChange", "Law3/s0;", "", "inputValueFlow", "fieldName", "Ljm1/x;", "validationEngine", "updateErrorMessage", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "Lkotlin/Function1;", "setFormFieldEntry", "errorMessageFlow", "Lfo1/g;", "trackPaymentModuleEvents", "Ld2/r;", "imeAction", "isPositiveValidationEnabled", "<init>", "(Lmo1/t;Lkotlin/jvm/functions/Function2;Law3/s0;Ljava/lang/String;Ljm1/x;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Law3/s0;Lkotlin/jvm/functions/Function1;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "k", "()Ljava/util/List;", "withValidationTracking", "E", "(Z)Ljava/util/List;", "errorMessage", "inputValue", "D", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "maxLength", "Ld2/q0;", "textFieldValue", "Lsb3/p;", "textInputType", "r", "(Lmo1/q;Ljava/lang/Integer;Landroidx/compose/ui/Modifier;Ld2/q0;Ljava/lang/String;Lsb3/p;Landroidx/compose/runtime/a;I)V", "result", "C", "(Ljava/util/List;)V", "Lsb3/s;", "B", "(Lmo1/q;Landroidx/compose/runtime/a;I)Lsb3/s;", "g", "Lmo1/t;", "h", "Lkotlin/jvm/functions/Function2;", "i", "Law3/s0;", "j", "Ljava/lang/String;", "Ljm1/x;", "l", "m", "Lkotlin/jvm/functions/Function3;", "n", "o", "Lkotlin/jvm/functions/Function1;", "p", "I", "q", "Z", "getValidateOnValueChange", "()Z", "setValidateOnValueChange", "(Z)V", "getValidateOnValueChange$annotations", "()V", "validateOnValueChange", "s", "shortFieldName", "validatedOnFocusChange", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo1.q */
/* loaded from: classes18.dex */
public final class C52663q extends AbstractC52655i {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final PaymentTextInputFieldData data;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onValueChange;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> inputValueFlow;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String fieldName;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C37286x validationEngine;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> errorMessageFlow;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Function1<PaymentTrackingData, Unit> trackPaymentModuleEvents;

    /* renamed from: p, reason: from kotlin metadata */
    public final int imeAction;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean validateOnValueChange;

    /* renamed from: s, reason: from kotlin metadata */
    public final String shortFieldName;

    public /* synthetic */ C52663q(PaymentTextInputFieldData paymentTextInputFieldData, Function2 function2, InterfaceC5625s0 interfaceC5625s0, String str, C37286x c37286x, Function2 function22, Function3 function3, Function1 function1, InterfaceC5625s0 interfaceC5625s02, Function1 function12, int i14, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(paymentTextInputFieldData, function2, interfaceC5625s0, str, c37286x, function22, function3, function1, interfaceC5625s02, function12, i14, z14);
    }

    /* renamed from: A */
    public static final void m165413A(Integer num, C52663q c52663q, String str) {
        if (num == null || str.length() <= num.intValue()) {
            if (!c52663q.getIsFieldInputted()) {
                c52663q.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102231j, null, null, c52663q.shortFieldName, null, null, null, null, 246, null));
                c52663q.m165410h(true);
            }
            c52663q.onValueChange.invoke(c52663q.fieldName, str);
            if (c52663q.validateOnValueChange) {
                c52663q.m165432E(false);
            }
        }
    }

    /* renamed from: F */
    public static /* synthetic */ List m165414F(C52663q c52663q, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c52663q.m165432E(z14);
    }

    /* renamed from: s */
    public static final Unit m165421s(C52663q c52663q, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.mo12973b()) {
            m165428z(interfaceC53449i1, true);
            c52663q.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102230i, null, null, c52663q.shortFieldName, null, null, null, null, 246, null));
        } else if (m165427y(interfaceC53449i1)) {
            c52663q.m165430C(m165414F(c52663q, false, 1, null));
            m165428z(interfaceC53449i1, false);
            c52663q.validateOnValueChange = true;
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m165422t(C52663q c52663q, TextFieldValue textFieldValue, Integer num, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(c52663q.fieldName, "payment_expiration_date")) {
            String strM165442c = C52667u.m165442c(textFieldValue.m62133h(), it.m62133h());
            m165413A(num, c52663q, strM165442c);
            if (strM165442c.length() == 5) {
                C52647a.f210713a.m165390b("payment_cvv_code");
            }
        } else {
            m165413A(num, c52663q, it.m62133h());
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m165423u(C52663q c52663q, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.mo12973b()) {
            m165428z(interfaceC53449i1, true);
            c52663q.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102230i, null, null, c52663q.shortFieldName, null, null, null, null, 246, null));
        } else if (m165427y(interfaceC53449i1)) {
            c52663q.m165430C(m165414F(c52663q, false, 1, null));
            m165428z(interfaceC53449i1, false);
            c52663q.validateOnValueChange = true;
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m165424v(C52663q c52663q, TextFieldValue textFieldValue, Integer num, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(c52663q.fieldName, "payment_expiration_date")) {
            String strM165442c = C52667u.m165442c(textFieldValue.m62133h(), it.m62133h());
            m165413A(num, c52663q, strM165442c);
            if (strM165442c.length() == 5) {
                C52647a.f210713a.m165390b("payment_cvv_code");
            }
        } else {
            m165413A(num, c52663q, it.m62133h());
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m165425w(C52663q c52663q, C52663q c52663q2, Integer num, Modifier modifier, TextFieldValue textFieldValue, String str, EnumC68191p enumC68191p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c52663q.m165433r(c52663q2, num, modifier, textFieldValue, str, enumC68191p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m165426x(C52663q c52663q, String filledValue) {
        Intrinsics.checkNotNullParameter(filledValue, "filledValue");
        c52663q.onValueChange.invoke(c52663q.fieldName, filledValue);
        c52663q.m165430C(m165414F(c52663q, false, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m165427y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m165428z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public final IconData m165429B(C52663q c52663q, InterfaceC3048a interfaceC3048a, int i14) {
        Integer numM195972m;
        interfaceC3048a.mo12271u(643531640);
        if (C3049b.m12463J()) {
            C3049b.m12472S(643531640, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentTextInputField.getLeadingIcon (PaymentTextInputField.kt:295)");
        }
        EgdsTextInputFieldFragment.LeftIcon leftIcon = c52663q.data.getInputField().getLeftIcon();
        IconData iconData = null;
        Icon icon = leftIcon != null ? leftIcon.getIcon() : null;
        if (icon != null && (numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048a, 48, 0)) != null) {
            iconData = new IconData(numM195972m.intValue(), icon.getDescription(), c52663q.data.m165439f());
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }

    /* renamed from: C */
    public final void m165430C(List<ValidationError> result) {
        if (result.isEmpty()) {
            this.updateErrorFieldsState.invoke(this.fieldName, null, Boolean.TRUE);
        } else {
            this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.TRUE);
        }
    }

    /* renamed from: D */
    public final boolean m165431D(String errorMessage, String inputValue) {
        return (errorMessage == null && inputValue == null) ? false : true;
    }

    @NotNull
    /* renamed from: E */
    public final List<ValidationError> m165432E(boolean withValidationTracking) {
        List<EgdsTextInputFieldFragment.Validation> listM87447k = this.data.getInputField().m87447k();
        if (listM87447k == null) {
            listM87447k = C41063f.m123527n();
        }
        String str = this.inputValueFlow.getValue().get(this.fieldName);
        if (str == null) {
            str = "";
        }
        ValidationResult validationResultM111474f = this.validationEngine.m111474f(listM87447k, str);
        if (!validationResultM111474f.getHasError()) {
            if (withValidationTracking) {
                this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102233l, null, null, this.shortFieldName, null, null, null, null, 246, null));
            }
            this.updateErrorMessage.invoke(this.fieldName, null);
            return C41063f.m123527n();
        }
        if (withValidationTracking) {
            this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102232k, null, null, this.shortFieldName, null, null, null, null, 246, null));
        }
        Function2<String, String, Unit> function2 = this.updateErrorMessage;
        String str2 = this.fieldName;
        String errorMessage = validationResultM111474f.getErrorMessage();
        function2.invoke(str2, errorMessage != null ? errorMessage : "");
        if (!this.validateOnValueChange) {
            this.validateOnValueChange = true;
        }
        return C41063f.m123533t(new ValidationError(this.fieldName, m165406d()));
    }

    @Override // mo1.AbstractC52655i
    @SuppressLint({"SuspiciousIndentation"})
    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsTextInputFieldFragment.Validation validation;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;
        Object next;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1622635573);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1622635573, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentTextInputField.Content (PaymentTextInputField.kt:82)");
        }
        super.mo165393a(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        String str = (String) ((Map) C77246a.m242495c(this.inputValueFlow, null, null, null, interfaceC3048a, 0, 7).getValue()).get(this.fieldName);
        TextFieldValue textFieldValue = new TextFieldValue(str == null ? "" : str, C81435u0.m257777a(str != null ? str.length() : 0), (C81433t0) null, 4, (DefaultConstructorMarker) null);
        String str2 = (String) ((Map) C77246a.m242495c(this.errorMessageFlow, null, null, null, interfaceC3048a, 0, 7).getValue()).get(this.fieldName);
        if (str2 != null && str2.length() != 0) {
            this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        }
        List<EgdsTextInputFieldFragment.Validation> listM87447k = this.data.getInputField().m87447k();
        interfaceC3048a.mo12271u(-1097902965);
        boolean zMo12268t = interfaceC3048a.mo12268t(listM87447k);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            List<EgdsTextInputFieldFragment.Validation> listM87447k2 = this.data.getInputField().m87447k();
            objMo12199O = null;
            if (listM87447k2 != null) {
                Iterator<T> it = listM87447k2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((EgdsTextInputFieldFragment.Validation) next).getEgdsInputValidation().getEgdsMaxLengthInputValidation() != null) {
                            break;
                        }
                    }
                }
                validation = (EgdsTextInputFieldFragment.Validation) next;
            } else {
                validation = null;
            }
            if (validation != null && (egdsMaxLengthInputValidation = validation.getEgdsInputValidation().getEgdsMaxLengthInputValidation()) != null) {
                objMo12199O = Integer.valueOf(egdsMaxLengthInputValidation.getMaxLength());
            }
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Integer num = (Integer) objMo12199O;
        interfaceC3048a.mo12262r();
        String str3 = this.fieldName;
        interfaceC3048a.mo12271u(-1097889125);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(str3);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = C73804f.m232821k(this.fieldName);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        EnumC68191p enumC68191p = (EnumC68191p) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1097886266);
        if (interfaceC3048a.mo12199O() == InterfaceC3048a.INSTANCE.m12453a()) {
            this.validateOnValueChange = m165431D(str2, str);
            interfaceC3048a.mo12187I(Unit.f159932a);
        }
        interfaceC3048a.mo12262r();
        m165433r(this, num, modifier, textFieldValue, str2, enumC68191p, interfaceC3048a, ((i14 >> 3) & 14) | ((i14 << 6) & 896) | ((i14 << 15) & 3670016));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // mo1.AbstractC52655i
    @NotNull
    /* renamed from: k */
    public List<ValidationError> mo165394k() {
        List<ValidationError> listM165414F = m165414F(this, false, 1, null);
        if (listM165414F.isEmpty()) {
            this.updateErrorFieldsState.invoke(this.fieldName, null, Boolean.FALSE);
            return listM165414F;
        }
        this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        return listM165414F;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0215  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m165433r(final mo1.C52663q r29, final java.lang.Integer r30, final androidx.compose.p019ui.Modifier r31, final p166d2.TextFieldValue r32, final java.lang.String r33, final sb3.EnumC68191p r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mo1.C52663q.m165433r(mo1.q, java.lang.Integer, androidx.compose.ui.Modifier, d2.q0, java.lang.String, sb3.p, androidx.compose.runtime.a, int):void");
    }

    public /* synthetic */ C52663q(PaymentTextInputFieldData paymentTextInputFieldData, Function2 function2, InterfaceC5625s0 interfaceC5625s0, String str, C37286x c37286x, Function2 function22, Function3 function3, Function1 function1, InterfaceC5625s0 interfaceC5625s02, Function1 function12, int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(paymentTextInputFieldData, function2, interfaceC5625s0, str, c37286x, function22, function3, function1, interfaceC5625s02, function12, (i15 & 1024) != 0 ? C21173r.INSTANCE.m62155d() : i14, (i15 & 2048) != 0 ? false : z14, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C52663q(PaymentTextInputFieldData data, Function2<? super String, ? super String, Unit> onValueChange, InterfaceC5625s0<? extends Map<String, String>> inputValueFlow, String fieldName, C37286x validationEngine, Function2<? super String, ? super String, Unit> updateErrorMessage, Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, Function1<? super String, Unit> setFormFieldEntry, InterfaceC5625s0<? extends Map<String, String>> errorMessageFlow, Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents, int i14, boolean z14) {
        super(true, fieldName);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(validationEngine, "validationEngine");
        Intrinsics.checkNotNullParameter(updateErrorMessage, "updateErrorMessage");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        Intrinsics.checkNotNullParameter(errorMessageFlow, "errorMessageFlow");
        Intrinsics.checkNotNullParameter(trackPaymentModuleEvents, "trackPaymentModuleEvents");
        this.data = data;
        this.onValueChange = onValueChange;
        this.inputValueFlow = inputValueFlow;
        this.fieldName = fieldName;
        this.validationEngine = validationEngine;
        this.updateErrorMessage = updateErrorMessage;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.errorMessageFlow = errorMessageFlow;
        this.trackPaymentModuleEvents = trackPaymentModuleEvents;
        this.imeAction = i14;
        this.isPositiveValidationEnabled = z14;
        String value = data.getInputField().getValue();
        if (value != null && value.length() != 0) {
            String value2 = data.getInputField().getValue();
            onValueChange.invoke(fieldName, value2 == null ? "" : value2);
        }
        String errorMessage = data.getInputField().getErrorMessage();
        if (errorMessage != null && errorMessage.length() != 0) {
            String errorMessage2 = data.getInputField().getErrorMessage();
            updateErrorMessage.invoke(fieldName, errorMessage2 != null ? errorMessage2 : "");
            updateErrorFieldsState.invoke(fieldName, new ValidationError(fieldName, m165406d()), Boolean.FALSE);
        }
        setFormFieldEntry.invoke(fieldName);
        this.shortFieldName = data.getInputField().getEgdsElementId();
    }
}
