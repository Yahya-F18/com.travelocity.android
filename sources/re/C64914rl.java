package re;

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

/* compiled from: CreditCardApplicationFormModuleFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/rl;", "Lma/a;", "Lre/ql;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/ql;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/ql;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.rl */
/* loaded from: classes13.dex */
public final class C64914rl implements InterfaceC46460a<CreditCardApplicationFormModuleField> {

    /* renamed from: a */
    @NotNull
    public static final C64914rl f259697a = new C64914rl();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f259699c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationFormModuleField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsCreditCardApplicationTextInputField egdsCreditCardApplicationTextInputFieldFromJson;
        EgdsCreditCardApplicationBasicCheckBox egdsCreditCardApplicationBasicCheckBoxFromJson;
        EgdsCreditCardApplicationRadioGroup egdsCreditCardApplicationRadioGroupFromJson;
        EgdsCreditCardApplicationBasicSelect egdsCreditCardApplicationBasicSelectFromJson;
        EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputFieldFromJson;
        CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputFieldFromJson;
        CreditCardDateInputField creditCardDateInputFieldFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardInputFieldRemoteValidation creditCardInputFieldRemoteValidationFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSTextInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCreditCardApplicationTextInputFieldFromJson = C64444ht.f257393a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCreditCardApplicationTextInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBasicCheckBox"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCreditCardApplicationBasicCheckBoxFromJson = C64966ss.f259924a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCreditCardApplicationBasicCheckBoxFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackRadioGroup", "EGDSBasicRadioGroup", "EGDSTravelerInfantSeatSelection", "FlightsBaggageRadioButtonGroup", "FlightSelectableAncillary", "FlightSelectableBaggageAncillary", "ProfileRadioButtonGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCreditCardApplicationRadioGroupFromJson = C64347ft.f256859a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCreditCardApplicationRadioGroupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBasicSelect"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCreditCardApplicationBasicSelectFromJson = C65103vs.f260668a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCreditCardApplicationBasicSelectFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSNumberInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCreditCardApplicationNumberInputFieldFromJson = C65296zs.f261608a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCreditCardApplicationNumberInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CreditCardApplicationFormMaskedNumberInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            creditCardApplicationFormMaskedNumberInputFieldFromJson = C64728nl.f258757a.fromJson(reader, customScalarAdapters);
        } else {
            creditCardApplicationFormMaskedNumberInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CreditCardDateInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            creditCardDateInputFieldFromJson = C64916rn.f259703a.fromJson(reader, customScalarAdapters);
        } else {
            creditCardDateInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CreditCardInputFieldRemoteValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            creditCardInputFieldRemoteValidationFromJson = C65292zo.f261589a.fromJson(reader, customScalarAdapters);
        }
        return new CreditCardApplicationFormModuleField(strFromJson, egdsCreditCardApplicationTextInputFieldFromJson, egdsCreditCardApplicationBasicCheckBoxFromJson, egdsCreditCardApplicationRadioGroupFromJson, egdsCreditCardApplicationBasicSelectFromJson, egdsCreditCardApplicationNumberInputFieldFromJson, creditCardApplicationFormMaskedNumberInputFieldFromJson, creditCardDateInputFieldFromJson, creditCardInputFieldRemoteValidationFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationFormModuleField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsCreditCardApplicationTextInputField() != null) {
            C64444ht.f257393a.toJson(writer, customScalarAdapters, value.getEgdsCreditCardApplicationTextInputField());
        }
        if (value.getEgdsCreditCardApplicationBasicCheckBox() != null) {
            C64966ss.f259924a.toJson(writer, customScalarAdapters, value.getEgdsCreditCardApplicationBasicCheckBox());
        }
        if (value.getEgdsCreditCardApplicationRadioGroup() != null) {
            C64347ft.f256859a.toJson(writer, customScalarAdapters, value.getEgdsCreditCardApplicationRadioGroup());
        }
        if (value.getEgdsCreditCardApplicationBasicSelect() != null) {
            C65103vs.f260668a.toJson(writer, customScalarAdapters, value.getEgdsCreditCardApplicationBasicSelect());
        }
        if (value.getEgdsCreditCardApplicationNumberInputField() != null) {
            C65296zs.f261608a.toJson(writer, customScalarAdapters, value.getEgdsCreditCardApplicationNumberInputField());
        }
        if (value.getCreditCardApplicationFormMaskedNumberInputField() != null) {
            C64728nl.f258757a.toJson(writer, customScalarAdapters, value.getCreditCardApplicationFormMaskedNumberInputField());
        }
        if (value.getCreditCardDateInputField() != null) {
            C64916rn.f259703a.toJson(writer, customScalarAdapters, value.getCreditCardDateInputField());
        }
        if (value.getCreditCardInputFieldRemoteValidation() != null) {
            C65292zo.f261589a.toJson(writer, customScalarAdapters, value.getCreditCardInputFieldRemoteValidation());
        }
    }
}
