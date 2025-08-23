package mo1;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import java.util.LinkedHashMap;
import java.util.List;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rg1.C65409c;
import rz2.C66903q;
import sg1.AbstractC68674f;
import to1.C73801c;
import tz2.AbstractC74583o;
import vd0.PaymentCardDetailsCVVField;

/* compiled from: PaymentCvvField.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0004\u0012 \u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR.\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lmo1/g;", "Lmo1/i;", "Lvd0/v;", "cvvFieldData", "Lkotlin/Function1;", "", "getSecureFieldValidationState", "fieldName", "", "isPositiveValidationEnabled", "Lfo1/g;", "", "trackPaymentModuleEvents", "Lkotlin/Function3;", "Ljm1/b2;", "updateErrorFieldsState", "setFormFieldEntry", "<init>", "(Lvd0/v;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "k", "()Ljava/util/List;", "g", "Lkotlin/jvm/functions/Function1;", "h", "Ljava/lang/String;", "i", "j", "Lkotlin/jvm/functions/Function3;", "shortFieldName", "Lrg1/c;", "l", "Lrg1/c;", "securePaymentCvvField", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo1.g */
/* loaded from: classes18.dex */
public final class C52653g extends AbstractC52655i {

    /* renamed from: m */
    public static final int f210735m = C65409c.f262139e;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> getSecureFieldValidationState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String fieldName;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<PaymentTrackingData, Unit> trackPaymentModuleEvents;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: k, reason: from kotlin metadata */
    public final String shortFieldName;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C65409c securePaymentCvvField;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C52653g(@NotNull PaymentCardDetailsCVVField cvvFieldData, @NotNull Function1<? super String, String> getSecureFieldValidationState, @NotNull String fieldName, boolean z14, @NotNull Function1<? super PaymentTrackingData, Unit> trackPaymentModuleEvents, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry) {
        super(true, fieldName);
        Intrinsics.checkNotNullParameter(cvvFieldData, "cvvFieldData");
        Intrinsics.checkNotNullParameter(getSecureFieldValidationState, "getSecureFieldValidationState");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(trackPaymentModuleEvents, "trackPaymentModuleEvents");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        this.getSecureFieldValidationState = getSecureFieldValidationState;
        this.fieldName = fieldName;
        this.trackPaymentModuleEvents = trackPaymentModuleEvents;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.shortFieldName = cvvFieldData.getContent().getEgdsTextInputField().getEgdsElementId();
        this.securePaymentCvvField = new C65409c(cvvFieldData, z14, new Function1() { // from class: mo1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C52653g.m165399m(this.f210734d, (AbstractC68674f) obj);
            }
        });
        setFormFieldEntry.invoke(fieldName);
    }

    /* renamed from: m */
    public static final Unit m165399m(C52653g c52653g, AbstractC68674f fieldInteraction) {
        Intrinsics.checkNotNullParameter(fieldInteraction, "fieldInteraction");
        if (fieldInteraction instanceof AbstractC68674f.b) {
            c52653g.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102230i, null, null, c52653g.shortFieldName, null, null, null, null, 246, null));
        } else if (fieldInteraction instanceof AbstractC68674f.c) {
            if (!c52653g.getIsFieldInputted()) {
                c52653g.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102231j, null, null, c52653g.shortFieldName, null, null, null, null, 246, null));
                c52653g.m165410h(true);
            }
        } else if (fieldInteraction instanceof AbstractC68674f.a) {
            if (((AbstractC68674f.a) fieldInteraction).getIsValid()) {
                c52653g.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102233l, null, null, c52653g.shortFieldName, null, null, null, null, 246, null));
                c52653g.updateErrorFieldsState.invoke(c52653g.fieldName, null, Boolean.TRUE);
            } else {
                c52653g.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102232k, null, null, c52653g.shortFieldName, null, null, null, null, 246, null));
                c52653g.updateErrorFieldsState.invoke(c52653g.fieldName, new ValidationError(c52653g.fieldName, c52653g.m165406d()), Boolean.TRUE);
            }
        }
        return Unit.f159932a;
    }

    @Override // mo1.AbstractC52655i
    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(1400630667);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1400630667, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentCvvField.Content (PaymentCvvField.kt:91)");
        }
        int i15 = C65409c.f262139e;
        super.mo165393a(modifier, interfaceC3048a, (i14 & 112) | (i14 & 14) | (i15 << 3));
        String strInvoke = this.getSecureFieldValidationState.invoke("payment_cvv_code");
        if (strInvoke != null && strInvoke.length() != 0) {
            this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        }
        boolean zM232776b = C73801c.m232776b((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isOneClickAutofillEnabled", Boolean.valueOf(zM232776b));
        this.securePaymentCvvField.m204652c(C3144z.m13102a(C2308d.m8650b(modifier, m165404b()), m165405c()), linkedHashMap, interfaceC3048a, i15 << 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // mo1.AbstractC52655i
    @NotNull
    /* renamed from: k */
    public List<ValidationError> mo165394k() {
        List<ValidationError> listM165412j = m165412j(this.securePaymentCvvField.m204655z());
        if (listM165412j.isEmpty()) {
            this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102233l, null, null, this.shortFieldName, null, null, null, null, 246, null));
            this.updateErrorFieldsState.invoke(this.fieldName, null, Boolean.FALSE);
            return listM165412j;
        }
        this.trackPaymentModuleEvents.invoke(new PaymentTrackingData(EnumC27675c.f102232k, null, null, this.shortFieldName, null, null, null, null, 246, null));
        this.updateErrorFieldsState.invoke(this.fieldName, new ValidationError(this.fieldName, m165406d()), Boolean.FALSE);
        return listM165412j;
    }
}
