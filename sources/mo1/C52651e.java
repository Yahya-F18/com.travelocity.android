package mo1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import ge.EgdsBasicCheckBox;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import p689w1.C78665b;
import p689w1.EnumC78664a;

/* compiled from: PaymentCheckboxField.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0011\u0012\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0001¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R.\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010%R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u0016\u0010-\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'¨\u0006."}, m122960d2 = {"Lmo1/e;", "Lmo1/i;", "Lge/u;", "data", "Lkotlin/Function2;", "", "", "onValueChange", "Law3/s0;", "", "inputValueFlow", "fieldName", "updateErrorMessage", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "Lkotlin/Function1;", "setFormFieldEntry", "errorMessageFlow", "Lfo1/g;", "trackPaymentModuleEvents", "<init>", "(Lge/u;Lkotlin/jvm/functions/Function2;Law3/s0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Law3/s0;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "k", "()Ljava/util/List;", "n", "g", "Lge/u;", "h", "Lkotlin/jvm/functions/Function2;", "i", "Law3/s0;", "j", "Ljava/lang/String;", "l", "Lkotlin/jvm/functions/Function3;", "m", "Lkotlin/jvm/functions/Function1;", "o", "shortFieldName", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo1.e */
/* loaded from: classes18.dex */
public final class C52651e extends AbstractC52655i {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EgdsBasicCheckBox data;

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
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> errorMessageFlow;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Function1<PaymentTrackingData, Unit> trackPaymentModuleEvents;

    /* renamed from: o, reason: from kotlin metadata */
    public final String shortFieldName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C52651e(@NotNull EgdsBasicCheckBox data, @NotNull Function2<? super String, ? super String, Unit> onValueChange, @NotNull InterfaceC5625s0<? extends Map<String, String>> inputValueFlow, @NotNull String fieldName, @NotNull Function2<? super String, ? super String, Unit> updateErrorMessage, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry, @NotNull InterfaceC5625s0<? extends Map<String, String>> errorMessageFlow, @NotNull Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents) {
        super(true, fieldName);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(updateErrorMessage, "updateErrorMessage");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        Intrinsics.checkNotNullParameter(errorMessageFlow, "errorMessageFlow");
        Intrinsics.checkNotNullParameter(trackPaymentModuleEvents, "trackPaymentModuleEvents");
        this.data = data;
        this.onValueChange = onValueChange;
        this.inputValueFlow = inputValueFlow;
        this.fieldName = fieldName;
        this.updateErrorMessage = updateErrorMessage;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.errorMessageFlow = errorMessageFlow;
        this.trackPaymentModuleEvents = trackPaymentModuleEvents;
        if (data.getState() == kl0.f194392g) {
            onValueChange.invoke(fieldName, data.getState().getRawValue());
        }
        String errorMessage = data.getErrorMessage();
        if (errorMessage != null && errorMessage.length() != 0) {
            String errorMessage2 = data.getErrorMessage();
            updateErrorMessage.invoke(fieldName, errorMessage2 == null ? "" : errorMessage2);
            updateErrorFieldsState.invoke(fieldName, new ValidationError(fieldName, m165406d()), Boolean.FALSE);
        }
        setFormFieldEntry.invoke(fieldName);
        this.shortFieldName = data.getEgdsElementId();
    }

    /* renamed from: m */
    public static final Unit m165396m(C52651e c52651e, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c52651e.onValueChange.invoke(c52651e.fieldName, it == EnumC78664a.On ? kl0.f194392g.getRawValue() : kl0.f194394i.getRawValue());
        return Unit.f159932a;
    }

    @Override // mo1.AbstractC52655i
    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(1281228843);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1281228843, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentCheckboxField.Content (PaymentCheckboxField.kt:44)");
        }
        super.mo165393a(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        String str = (String) ((Map) C77246a.m242495c(this.inputValueFlow, null, null, null, interfaceC3048a, 0, 7).getValue()).get(this.fieldName);
        String str2 = (String) ((Map) C77246a.m242495c(this.errorMessageFlow, null, null, null, interfaceC3048a, 0, 7).getValue()).get(this.fieldName);
        if (str2 != null && str2.length() != 0) {
            this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        }
        interfaceC3048a.mo12271u(1346148127);
        boolean zMo12268t = interfaceC3048a.mo12268t(str);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C78665b.m247018a(Intrinsics.m123810e(str, "CHECKED"));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        EnumC78664a enumC78664a = (EnumC78664a) objMo12199O;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "PaymentCheckboxField");
        String text = this.data.getCheckboxLabel().getText();
        String description = this.data.getDescription();
        boolean enabled = this.data.getEnabled();
        boolean checkboxRequired = this.data.getCheckboxRequired();
        interfaceC3048a.mo12271u(1346162721);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: mo1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C52651e.m165396m(this.f210724d, (EnumC78664a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C18448p.m46206h(text, enumC78664a, (Function1) objMo12199O2, modifierM15206a, enabled, checkboxRequired, null, null, str2, description, interfaceC3048a, 0, 192);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // mo1.AbstractC52655i
    @NotNull
    /* renamed from: k */
    public List<ValidationError> mo165394k() {
        List<ValidationError> listM165397n = m165397n();
        if (listM165397n.isEmpty()) {
            this.updateErrorFieldsState.invoke(this.fieldName, null, Boolean.FALSE);
            return listM165397n;
        }
        this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        return listM165397n;
    }

    @NotNull
    /* renamed from: n */
    public final List<ValidationError> m165397n() {
        String str = this.inputValueFlow.getValue().get(this.fieldName);
        if (str == null) {
            str = "";
        }
        if (!this.data.getCheckboxRequired() || str.length() != 0) {
            this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102233l, null, null, this.shortFieldName, null, null, null, null, 246, null));
            this.updateErrorMessage.invoke(this.fieldName, null);
            return C41063f.m123527n();
        }
        this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102232k, null, null, this.shortFieldName, null, null, null, null, 246, null));
        Function2<String, String, Unit> function2 = this.updateErrorMessage;
        String str2 = this.fieldName;
        String errorMessage = this.data.getErrorMessage();
        function2.invoke(str2, errorMessage != null ? errorMessage : "");
        return C41063f.m123533t(new ValidationError(this.fieldName, m165406d()));
    }
}
