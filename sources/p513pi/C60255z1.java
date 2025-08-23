package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentCommonFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/z1;", "Lma/a;", "Lpi/y1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/y1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/y1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.z1 */
/* loaded from: classes13.dex */
public final class C60255z1 implements InterfaceC46460a<PaymentCommonField> {

    /* renamed from: a */
    @NotNull
    public static final C60255z1 f239507a = new C60255z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f239509c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentCommonField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        PaymentCardDetailsNameField paymentCardDetailsNameFieldFromJson;
        PaymentCardDetailsNumberField paymentCardDetailsNumberFieldM187767a;
        PaymentInputTextField paymentInputTextFieldFromJson;
        PaymentCardDetailsCVVField paymentCardDetailsCVVFieldM188140a;
        PaymentCardDetailsBillingZipCodeField paymentCardDetailsBillingZipCodeFieldM188067a;
        StoredInstrumentBillingZipCodeField storedInstrumentBillingZipCodeFieldFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentCheckboxField paymentCheckboxFieldFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardDetailsNameField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardDetailsNameFieldFromJson = C60101c1.f238948a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardDetailsNameFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardDetailsNumberField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardDetailsNumberFieldM187767a = C60129g1.f239050a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardDetailsNumberFieldM187767a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentInputTextField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentInputTextFieldFromJson = C60194p3.f239286a.fromJson(reader, customScalarAdapters);
        } else {
            paymentInputTextFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardDetailsCVVField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardDetailsCVVFieldM188140a = C60254z0.f239504a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardDetailsCVVFieldM188140a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardDetailsBillingZipCodeField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardDetailsBillingZipCodeFieldM188067a = C60230v0.f239417a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardDetailsBillingZipCodeFieldM188067a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("StoredInstrumentBillingZipCodeField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            storedInstrumentBillingZipCodeFieldFromJson = C60210r5.f239337a.fromJson(reader, customScalarAdapters);
        } else {
            storedInstrumentBillingZipCodeFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCheckboxField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCheckboxFieldFromJson = C60213s1.f239349a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentCommonField(strFromJson, paymentCardDetailsNameFieldFromJson, paymentCardDetailsNumberFieldM187767a, paymentInputTextFieldFromJson, paymentCardDetailsCVVFieldM188140a, paymentCardDetailsBillingZipCodeFieldM188067a, storedInstrumentBillingZipCodeFieldFromJson, paymentCheckboxFieldFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentCommonField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPaymentCardDetailsNameField() != null) {
            C60101c1.f238948a.toJson(writer, customScalarAdapters, value.getPaymentCardDetailsNameField());
        }
        if (value.getPaymentCardDetailsNumberField() != null) {
            C60129g1.f239050a.toJson(writer, customScalarAdapters, value.getPaymentCardDetailsNumberField());
        }
        if (value.getPaymentInputTextField() != null) {
            C60194p3.f239286a.toJson(writer, customScalarAdapters, value.getPaymentInputTextField());
        }
        if (value.getPaymentCardDetailsCVVField() != null) {
            C60254z0.f239504a.toJson(writer, customScalarAdapters, value.getPaymentCardDetailsCVVField());
        }
        if (value.getPaymentCardDetailsBillingZipCodeField() != null) {
            C60230v0.f239417a.toJson(writer, customScalarAdapters, value.getPaymentCardDetailsBillingZipCodeField());
        }
        if (value.getStoredInstrumentBillingZipCodeField() != null) {
            C60210r5.f239337a.toJson(writer, customScalarAdapters, value.getStoredInstrumentBillingZipCodeField());
        }
        if (value.getPaymentCheckboxField() != null) {
            C60213s1.f239349a.toJson(writer, customScalarAdapters, value.getPaymentCheckboxField());
        }
    }
}
