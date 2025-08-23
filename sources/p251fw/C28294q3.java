package p251fw;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLegalConsentPopup;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityLegalConsentPopupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfw/q3;", "Lma/a;", "Lfw/l3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfw/l3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfw/l3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.q3 */
/* loaded from: classes15.dex */
public final class C28294q3 implements InterfaceC46460a<IdentityLegalConsentPopup> {

    /* renamed from: a */
    @NotNull
    public static final C28294q3 f104935a = new C28294q3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("consentCheckBox", "cancelButton", CarsTestingTags.CONTINUE_BUTTON, "egdsSheet", "googleDisclaimerText", "termsAndConditionsText");

    /* renamed from: c */
    public static final int f104937c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityLegalConsentPopup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentityLegalConsentPopup.ConsentCheckBox consentCheckBox = null;
        IdentityLegalConsentPopup.CancelButton cancelButton = null;
        IdentityLegalConsentPopup.ContinueButton continueButton = null;
        IdentityLegalConsentPopup.EgdsSheet egdsSheet = null;
        String strFromJson = null;
        IdentityLegalConsentPopup.TermsAndConditionsText termsAndConditionsText = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                consentCheckBox = (IdentityLegalConsentPopup.ConsentCheckBox) C46463b.m146338b(C46463b.m146339c(C28261n3.f104793a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                cancelButton = (IdentityLegalConsentPopup.CancelButton) C46463b.m146338b(C46463b.m146339c(C28250m3.f104756a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                continueButton = (IdentityLegalConsentPopup.ContinueButton) C46463b.m146338b(C46463b.m146339c(C28272o3.f104836a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                egdsSheet = (IdentityLegalConsentPopup.EgdsSheet) C46463b.m146338b(C46463b.m146339c(C28283p3.f104887a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new IdentityLegalConsentPopup(consentCheckBox, cancelButton, continueButton, egdsSheet, strFromJson, termsAndConditionsText);
                }
                termsAndConditionsText = (IdentityLegalConsentPopup.TermsAndConditionsText) C46463b.m146338b(C46463b.m146339c(C28305r3.f104991a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityLegalConsentPopup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("consentCheckBox");
        C46463b.m146338b(C46463b.m146339c(C28261n3.f104793a, true)).toJson(writer, customScalarAdapters, value.getConsentCheckBox());
        writer.mo193593r0("cancelButton");
        C46463b.m146338b(C46463b.m146339c(C28250m3.f104756a, true)).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0(CarsTestingTags.CONTINUE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C28272o3.f104836a, true)).toJson(writer, customScalarAdapters, value.getContinueButton());
        writer.mo193593r0("egdsSheet");
        C46463b.m146338b(C46463b.m146339c(C28283p3.f104887a, true)).toJson(writer, customScalarAdapters, value.getEgdsSheet());
        writer.mo193593r0("googleDisclaimerText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getGoogleDisclaimerText());
        writer.mo193593r0("termsAndConditionsText");
        C46463b.m146338b(C46463b.m146339c(C28305r3.f104991a, true)).toJson(writer, customScalarAdapters, value.getTermsAndConditionsText());
    }
}
