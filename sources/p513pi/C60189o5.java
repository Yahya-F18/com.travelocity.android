package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentsTextInputField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentsTextInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/o5;", "Lma/a;", "Lpi/k5$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/k5$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/k5$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.o5 */
/* loaded from: classes13.dex */
public final class C60189o5 implements InterfaceC46460a<PaymentsTextInputField.Validation> {

    /* renamed from: a */
    @NotNull
    public static final C60189o5 f239270a = new C60189o5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f239272c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentsTextInputField.Validation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidationFromJson;
        PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidationFromJson;
        PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidationFromJson;
        PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidationFromJson;
        PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidationFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentAllowedBrandValidation paymentAllowedBrandValidationFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRegexInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentEgdsRegexInputValidationFromJson = C60214s2.f239352a.fromJson(reader, customScalarAdapters);
        } else {
            paymentEgdsRegexInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRequiredInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentEgdsRequiredInputValidationFromJson = C60226u2.f239405a.fromJson(reader, customScalarAdapters);
        } else {
            paymentEgdsRequiredInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMaxLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentEgdsMaxLengthInputValidationFromJson = C60186o2.f239263a.fromJson(reader, customScalarAdapters);
        } else {
            paymentEgdsMaxLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMinLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentEgdsMinLengthInputValidationFromJson = C60200q2.f239307a.fromJson(reader, customScalarAdapters);
        } else {
            paymentEgdsMinLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardNumberLuhnValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardNumberLuhnValidationFromJson = C60178n1.f239241a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardNumberLuhnValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentAllowedBrandValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentAllowedBrandValidationFromJson = C60128g0.f239047a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentsTextInputField.Validation(strFromJson, paymentEgdsRegexInputValidationFromJson, paymentEgdsRequiredInputValidationFromJson, paymentEgdsMaxLengthInputValidationFromJson, paymentEgdsMinLengthInputValidationFromJson, paymentCardNumberLuhnValidationFromJson, paymentAllowedBrandValidationFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentsTextInputField.Validation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPaymentEgdsRegexInputValidation() != null) {
            C60214s2.f239352a.toJson(writer, customScalarAdapters, value.getPaymentEgdsRegexInputValidation());
        }
        if (value.getPaymentEgdsRequiredInputValidation() != null) {
            C60226u2.f239405a.toJson(writer, customScalarAdapters, value.getPaymentEgdsRequiredInputValidation());
        }
        if (value.getPaymentEgdsMaxLengthInputValidation() != null) {
            C60186o2.f239263a.toJson(writer, customScalarAdapters, value.getPaymentEgdsMaxLengthInputValidation());
        }
        if (value.getPaymentEgdsMinLengthInputValidation() != null) {
            C60200q2.f239307a.toJson(writer, customScalarAdapters, value.getPaymentEgdsMinLengthInputValidation());
        }
        if (value.getPaymentCardNumberLuhnValidation() != null) {
            C60178n1.f239241a.toJson(writer, customScalarAdapters, value.getPaymentCardNumberLuhnValidation());
        }
        if (value.getPaymentAllowedBrandValidation() != null) {
            C60128g0.f239047a.toJson(writer, customScalarAdapters, value.getPaymentAllowedBrandValidation());
        }
    }
}
