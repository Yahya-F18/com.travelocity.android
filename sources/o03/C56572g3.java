package o03;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import o03.IdentityLegalConsentPopupComponent;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityLegalConsentPopupComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/g3;", "Lma/a;", "Lo03/b3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/b3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/b3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.g3 */
/* loaded from: classes3.dex */
public final class C56572g3 implements InterfaceC46460a<IdentityLegalConsentPopupComponent> {

    /* renamed from: a */
    @NotNull
    public static final C56572g3 f224226a = new C56572g3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "consentCheckBox", CarsTestingTags.CONTINUE_BUTTON, "cancelButton", "egdsSheet", "regulationInformationText", "termsAndConditionsText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityLegalConsentPopupComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox = null;
        IdentityLegalConsentPopupComponent.ContinueButton continueButton = null;
        IdentityLegalConsentPopupComponent.CancelButton cancelButton = null;
        IdentityLegalConsentPopupComponent.EgdsSheet egdsSheet = null;
        IdentityLegalConsentPopupComponent.RegulationInformationText regulationInformationText = null;
        IdentityLegalConsentPopupComponent.TermsAndConditionsText termsAndConditionsText = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    consentCheckBox = (IdentityLegalConsentPopupComponent.ConsentCheckBox) C46463b.m146338b(C46463b.m146339c(C56533d3.f224061a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    continueButton = (IdentityLegalConsentPopupComponent.ContinueButton) C46463b.m146338b(C46463b.m146339c(C56546e3.f224122a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    cancelButton = (IdentityLegalConsentPopupComponent.CancelButton) C46463b.m146338b(C46463b.m146339c(C56520c3.f224022a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    egdsSheet = (IdentityLegalConsentPopupComponent.EgdsSheet) C46463b.m146338b(C46463b.m146339c(C56559f3.f224178a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    regulationInformationText = (IdentityLegalConsentPopupComponent.RegulationInformationText) C46463b.m146338b(C46463b.m146339c(C56585h3.f224272a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    termsAndConditionsText = (IdentityLegalConsentPopupComponent.TermsAndConditionsText) C46463b.m146338b(C46463b.m146339c(C56597i3.f224311a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new IdentityLegalConsentPopupComponent(strFromJson, consentCheckBox, continueButton, cancelButton, egdsSheet, regulationInformationText, termsAndConditionsText);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityLegalConsentPopupComponent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("consentCheckBox");
        C46463b.m146338b(C46463b.m146339c(C56533d3.f224061a, true)).toJson(writer, customScalarAdapters, value.getConsentCheckBox());
        writer.mo193593r0(CarsTestingTags.CONTINUE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C56546e3.f224122a, true)).toJson(writer, customScalarAdapters, value.getContinueButton());
        writer.mo193593r0("cancelButton");
        C46463b.m146338b(C46463b.m146339c(C56520c3.f224022a, true)).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0("egdsSheet");
        C46463b.m146338b(C46463b.m146339c(C56559f3.f224178a, true)).toJson(writer, customScalarAdapters, value.getEgdsSheet());
        writer.mo193593r0("regulationInformationText");
        C46463b.m146338b(C46463b.m146339c(C56585h3.f224272a, true)).toJson(writer, customScalarAdapters, value.getRegulationInformationText());
        writer.mo193593r0("termsAndConditionsText");
        C46463b.m146338b(C46463b.m146339c(C56597i3.f224311a, true)).toJson(writer, customScalarAdapters, value.getTermsAndConditionsText());
    }
}
