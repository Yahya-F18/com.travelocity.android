package o03;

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
import o03.BasicBlock;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BasicBlockImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/e;", "Lma/a;", "Lo03/c$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/c$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/c$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.e */
/* loaded from: classes3.dex */
public final class C56542e implements InterfaceC46460a<BasicBlock.Element> {

    /* renamed from: a */
    @NotNull
    public static final C56542e f224113a = new C56542e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BasicBlock.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Heading headingFromJson;
        ErrorStandardMessageCard errorStandardMessageCardFromJson;
        EmailInput emailInputFromJson;
        PasswordInput passwordInputFromJson;
        PasswordStrengthInput passwordStrengthInputM176203a;
        TextInput textInputFromJson;
        CheckBox checkBoxFromJson;
        SpannableText spannableTextFromJson;
        IdentityButton identityButtonFromJson;
        IdentitySocialButton identitySocialButtonM177124a;
        ConsentNestedCheckBox consentNestedCheckBoxM177064a;
        IdentityInfoLinkComponent identityInfoLinkComponentFromJson;
        IdentityImage identityImageM176557a;
        IdentityResendButton identityResendButtonFromJson;
        EgdsNumberInputField egdsNumberInputFieldFromJson;
        IdentityText identityTextFromJson;
        StandardLink standardLinkFromJson;
        IdentityImageGallery identityImageGalleryM176531a;
        EgdsToast egdsToastFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentityLegalConsentPopupComponent identityLegalConsentPopupComponentM176396a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            headingFromJson = C56492a1.f223893a.fromJson(reader, customScalarAdapters);
        } else {
            headingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            errorStandardMessageCardFromJson = C56750v0.f224814a.fromJson(reader, customScalarAdapters);
        } else {
            errorStandardMessageCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSEmailInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            emailInputFromJson = C56678p0.f224591a.fromJson(reader, customScalarAdapters);
        } else {
            emailInputFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPasswordInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            passwordInputFromJson = C56769w7.f224887a.fromJson(reader, customScalarAdapters);
        } else {
            passwordInputFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityPasswordStrengthComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            passwordStrengthInputM176203a = C56525c8.f224033a.fromJson(reader, customScalarAdapters);
        } else {
            passwordStrengthInputM176203a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSTextInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            textInputFromJson = C56795y9.f224975a.fromJson(reader, customScalarAdapters);
        } else {
            textInputFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBasicCheckBox"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            checkBoxFromJson = C56605j.f224342a.fromJson(reader, customScalarAdapters);
        } else {
            checkBoxFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            spannableTextFromJson = C56663n9.f224514a.fromJson(reader, customScalarAdapters);
        } else {
            spannableTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityButtonFromJson = C56667o1.f224534a.fromJson(reader, customScalarAdapters);
        } else {
            identityButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentitySocialButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identitySocialButtonM177124a = C56790y4.f224953a.fromJson(reader, customScalarAdapters);
        } else {
            identitySocialButtonM177124a = null;
        }
        Heading heading = headingFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityConsentNestedCheckBox"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            consentNestedCheckBoxM177064a = C56773x.f224895a.fromJson(reader, customScalarAdapters);
        } else {
            consentNestedCheckBoxM177064a = null;
        }
        ErrorStandardMessageCard errorStandardMessageCard = errorStandardMessageCardFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityInfoLinkComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityInfoLinkComponentFromJson = C56740u2.f224788a.fromJson(reader, customScalarAdapters);
        } else {
            identityInfoLinkComponentFromJson = null;
        }
        IdentityInfoLinkComponent identityInfoLinkComponent = identityInfoLinkComponentFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityImage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityImageM176557a = C56620k2.f224387a.fromJson(reader, customScalarAdapters);
        } else {
            identityImageM176557a = null;
        }
        IdentityImage identityImage = identityImageM176557a;
        if (C46487n.m146445c(C46487n.m146453k("IdentityResendButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityResendButtonFromJson = C56521c4.f224024a.fromJson(reader, customScalarAdapters);
        } else {
            identityResendButtonFromJson = null;
        }
        IdentityResendButton identityResendButton = identityResendButtonFromJson;
        if (C46487n.m146445c(C46487n.m146453k("EGDSNumberInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsNumberInputFieldFromJson = C56618k0.f224383a.fromJson(reader, customScalarAdapters);
        } else {
            egdsNumberInputFieldFromJson = null;
        }
        EgdsNumberInputField egdsNumberInputField = egdsNumberInputFieldFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityTextFromJson = C56684p6.f224603a.fromJson(reader, customScalarAdapters);
        } else {
            identityTextFromJson = null;
        }
        IdentityText identityText = identityTextFromJson;
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            standardLinkFromJson = C56711r9.f224675a.fromJson(reader, customScalarAdapters);
        } else {
            standardLinkFromJson = null;
        }
        StandardLink standardLink = standardLinkFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityImageGallery"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityImageGalleryM176531a = C56608j2.f224361a.fromJson(reader, customScalarAdapters);
        } else {
            identityImageGalleryM176531a = null;
        }
        IdentityImageGallery identityImageGallery = identityImageGalleryM176531a;
        if (C46487n.m146445c(C46487n.m146453k("EGDSToast"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsToastFromJson = C56654n0.f224494a.fromJson(reader, customScalarAdapters);
        } else {
            egdsToastFromJson = null;
        }
        EgdsToast egdsToast = egdsToastFromJson;
        if (C46487n.m146445c(C46487n.m146453k("IdentityLegalConsentPopupComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityLegalConsentPopupComponentM176396a = C56572g3.f224226a.fromJson(reader, customScalarAdapters);
        }
        return new BasicBlock.Element(strFromJson, heading, errorStandardMessageCard, emailInputFromJson, passwordInputFromJson, passwordStrengthInputM176203a, textInputFromJson, checkBoxFromJson, spannableTextFromJson, identityButtonFromJson, identitySocialButtonM177124a, consentNestedCheckBoxM177064a, identityInfoLinkComponent, identityImage, identityResendButton, egdsNumberInputField, identityText, standardLink, identityImageGallery, egdsToast, identityLegalConsentPopupComponentM176396a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BasicBlock.Element value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getHeading() != null) {
            C56492a1.f223893a.toJson(writer, customScalarAdapters, value.getHeading());
        }
        if (value.getErrorStandardMessageCard() != null) {
            C56750v0.f224814a.toJson(writer, customScalarAdapters, value.getErrorStandardMessageCard());
        }
        if (value.getEmailInput() != null) {
            C56678p0.f224591a.toJson(writer, customScalarAdapters, value.getEmailInput());
        }
        if (value.getPasswordInput() != null) {
            C56769w7.f224887a.toJson(writer, customScalarAdapters, value.getPasswordInput());
        }
        if (value.getPasswordStrengthInput() != null) {
            C56525c8.f224033a.toJson(writer, customScalarAdapters, value.getPasswordStrengthInput());
        }
        if (value.getTextInput() != null) {
            C56795y9.f224975a.toJson(writer, customScalarAdapters, value.getTextInput());
        }
        if (value.getCheckBox() != null) {
            C56605j.f224342a.toJson(writer, customScalarAdapters, value.getCheckBox());
        }
        if (value.getSpannableText() != null) {
            C56663n9.f224514a.toJson(writer, customScalarAdapters, value.getSpannableText());
        }
        if (value.getIdentityButton() != null) {
            C56667o1.f224534a.toJson(writer, customScalarAdapters, value.getIdentityButton());
        }
        if (value.getIdentitySocialButton() != null) {
            C56790y4.f224953a.toJson(writer, customScalarAdapters, value.getIdentitySocialButton());
        }
        if (value.getConsentNestedCheckBox() != null) {
            C56773x.f224895a.toJson(writer, customScalarAdapters, value.getConsentNestedCheckBox());
        }
        if (value.getIdentityInfoLinkComponent() != null) {
            C56740u2.f224788a.toJson(writer, customScalarAdapters, value.getIdentityInfoLinkComponent());
        }
        if (value.getIdentityImage() != null) {
            C56620k2.f224387a.toJson(writer, customScalarAdapters, value.getIdentityImage());
        }
        if (value.getIdentityResendButton() != null) {
            C56521c4.f224024a.toJson(writer, customScalarAdapters, value.getIdentityResendButton());
        }
        if (value.getEgdsNumberInputField() != null) {
            C56618k0.f224383a.toJson(writer, customScalarAdapters, value.getEgdsNumberInputField());
        }
        if (value.getIdentityText() != null) {
            C56684p6.f224603a.toJson(writer, customScalarAdapters, value.getIdentityText());
        }
        if (value.getStandardLink() != null) {
            C56711r9.f224675a.toJson(writer, customScalarAdapters, value.getStandardLink());
        }
        if (value.getIdentityImageGallery() != null) {
            C56608j2.f224361a.toJson(writer, customScalarAdapters, value.getIdentityImageGallery());
        }
        if (value.getEgdsToast() != null) {
            C56654n0.f224494a.toJson(writer, customScalarAdapters, value.getEgdsToast());
        }
        if (value.getIdentityLegalConsentPopupComponent() != null) {
            C56572g3.f224226a.toJson(writer, customScalarAdapters, value.getIdentityLegalConsentPopupComponent());
        }
    }
}
