package p191dw;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p191dw.InitialAuthFormSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InitialAuthFormSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/p7;", "Lma/a;", "Ldw/k7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/k7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/k7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.p7 */
/* loaded from: classes15.dex */
public final class C23467p7 implements InterfaceC46460a<InitialAuthFormSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23467p7 f82039a = new C23467p7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CarsTestingTags.CONTINUE_BUTTON, "toolbar", "description", "emailInputField", "termsAndConditionsFooterText", "regulationsFooterBlock", "heading", "impressionAnalytics", "logoLockupComponent", "mainSocialAuthBlock", "otherSocialAuthOptionsBlock", "legalConsentPopup", "identitySingleTapComponent");

    /* renamed from: c */
    public static final int f82041c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InitialAuthFormSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InitialAuthFormSuccessResponse.ContinueButton continueButton = null;
        InitialAuthFormSuccessResponse.Toolbar toolbar = null;
        String strFromJson = null;
        InitialAuthFormSuccessResponse.EmailInputField emailInputField = null;
        InitialAuthFormSuccessResponse.TermsAndConditionsFooterText termsAndConditionsFooterText = null;
        InitialAuthFormSuccessResponse.RegulationsFooterBlock regulationsFooterBlock = null;
        String strFromJson2 = null;
        List list = null;
        InitialAuthFormSuccessResponse.LogoLockupComponent logoLockupComponent = null;
        InitialAuthFormSuccessResponse.MainSocialAuthBlock mainSocialAuthBlock = null;
        InitialAuthFormSuccessResponse.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock = null;
        InitialAuthFormSuccessResponse.LegalConsentPopup legalConsentPopup = null;
        InitialAuthFormSuccessResponse.IdentitySingleTapComponent identitySingleTapComponent = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    continueButton = (InitialAuthFormSuccessResponse.ContinueButton) C46463b.m146338b(C46463b.m146339c(C23423l7.f81867a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    toolbar = (InitialAuthFormSuccessResponse.Toolbar) C46463b.m146338b(C46463b.m146339c(C23544w7.f82396a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    emailInputField = (InitialAuthFormSuccessResponse.EmailInputField) C46463b.m146338b(C46463b.m146339c(C23434m7.f81917a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    termsAndConditionsFooterText = (InitialAuthFormSuccessResponse.TermsAndConditionsFooterText) C46463b.m146338b(C46463b.m146339c(C23533v7.f82350a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    regulationsFooterBlock = (InitialAuthFormSuccessResponse.RegulationsFooterBlock) C46463b.m146338b(C46463b.m146339c(C23522u7.f82283a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23456o7.f81992a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    logoLockupComponent = (InitialAuthFormSuccessResponse.LogoLockupComponent) C46463b.m146338b(C46463b.m146339c(C23489r7.f82121a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    mainSocialAuthBlock = (InitialAuthFormSuccessResponse.MainSocialAuthBlock) C46463b.m146338b(C46463b.m146339c(C23500s7.f82171a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    otherSocialAuthOptionsBlock = (InitialAuthFormSuccessResponse.OtherSocialAuthOptionsBlock) C46463b.m146338b(C46463b.m146339c(C23511t7.f82250a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    legalConsentPopup = (InitialAuthFormSuccessResponse.LegalConsentPopup) C46463b.m146338b(C46463b.m146339c(C23478q7.f82085a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    identitySingleTapComponent = (InitialAuthFormSuccessResponse.IdentitySingleTapComponent) C46463b.m146338b(C46463b.m146339c(C23445n7.f81953a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new InitialAuthFormSuccessResponse(continueButton, toolbar, strFromJson, emailInputField, termsAndConditionsFooterText, regulationsFooterBlock, strFromJson2, list, logoLockupComponent, mainSocialAuthBlock, otherSocialAuthOptionsBlock, legalConsentPopup, identitySingleTapComponent);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InitialAuthFormSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarsTestingTags.CONTINUE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C23423l7.f81867a, true)).toJson(writer, customScalarAdapters, value.getContinueButton());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C23544w7.f82396a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("emailInputField");
        C46463b.m146338b(C46463b.m146339c(C23434m7.f81917a, true)).toJson(writer, customScalarAdapters, value.getEmailInputField());
        writer.mo193593r0("termsAndConditionsFooterText");
        C46463b.m146338b(C46463b.m146339c(C23533v7.f82350a, true)).toJson(writer, customScalarAdapters, value.getTermsAndConditionsFooterText());
        writer.mo193593r0("regulationsFooterBlock");
        C46463b.m146338b(C46463b.m146339c(C23522u7.f82283a, true)).toJson(writer, customScalarAdapters, value.getRegulationsFooterBlock());
        writer.mo193593r0("heading");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23456o7.f81992a, true))).toJson(writer, customScalarAdapters, value.m68696f());
        writer.mo193593r0("logoLockupComponent");
        C46463b.m146338b(C46463b.m146339c(C23489r7.f82121a, true)).toJson(writer, customScalarAdapters, value.getLogoLockupComponent());
        writer.mo193593r0("mainSocialAuthBlock");
        C46463b.m146338b(C46463b.m146339c(C23500s7.f82171a, true)).toJson(writer, customScalarAdapters, value.getMainSocialAuthBlock());
        writer.mo193593r0("otherSocialAuthOptionsBlock");
        C46463b.m146338b(C46463b.m146339c(C23511t7.f82250a, true)).toJson(writer, customScalarAdapters, value.getOtherSocialAuthOptionsBlock());
        writer.mo193593r0("legalConsentPopup");
        C46463b.m146338b(C46463b.m146339c(C23478q7.f82085a, true)).toJson(writer, customScalarAdapters, value.getLegalConsentPopup());
        writer.mo193593r0("identitySingleTapComponent");
        C46463b.m146338b(C46463b.m146339c(C23445n7.f81953a, true)).toJson(writer, customScalarAdapters, value.getIdentitySingleTapComponent());
    }
}
