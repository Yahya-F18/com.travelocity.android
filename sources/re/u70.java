package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.OneKeyUniversalOnboardingWelcomeScreen;

/* compiled from: OneKeyUniversalOnboardingWelcomeScreenImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/u70;", "Lma/a;", "Lre/o70;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/o70;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/o70;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class u70 implements InterfaceC46460a<OneKeyUniversalOnboardingWelcomeScreen> {

    /* renamed from: a */
    @NotNull
    public static final u70 f260290a = new u70();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heroImage", "brandAssets", "title", "perks", "learnMoreLink", "primaryButton", "consentText", "termsAndConditionsLink", "privacyLink", "dismissButton", "onLoadOperation");

    /* renamed from: c */
    public static final int f260292c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OneKeyUniversalOnboardingWelcomeScreen fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OneKeyUniversalOnboardingWelcomeScreen.HeroImage heroImage = null;
        OneKeyUniversalOnboardingWelcomeScreen.BrandAssets brandAssets = null;
        String strFromJson = null;
        List listFromJson = null;
        OneKeyUniversalOnboardingWelcomeScreen.LearnMoreLink learnMoreLink = null;
        OneKeyUniversalOnboardingWelcomeScreen.PrimaryButton primaryButton = null;
        String strFromJson2 = null;
        OneKeyUniversalOnboardingWelcomeScreen.TermsAndConditionsLink termsAndConditionsLink = null;
        OneKeyUniversalOnboardingWelcomeScreen.PrivacyLink privacyLink = null;
        OneKeyUniversalOnboardingWelcomeScreen.DismissButton dismissButton = null;
        OneKeyUniversalOnboardingWelcomeScreen.OnLoadOperation onLoadOperation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heroImage = (OneKeyUniversalOnboardingWelcomeScreen.HeroImage) C46463b.m146340d(r70.f259599a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    brandAssets = (OneKeyUniversalOnboardingWelcomeScreen.BrandAssets) C46463b.m146338b(C46463b.m146339c(p70.f259155a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(v70.f260536a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    learnMoreLink = (OneKeyUniversalOnboardingWelcomeScreen.LearnMoreLink) C46463b.m146339c(s70.f259801a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    primaryButton = (OneKeyUniversalOnboardingWelcomeScreen.PrimaryButton) C46463b.m146339c(w70.f260760a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    termsAndConditionsLink = (OneKeyUniversalOnboardingWelcomeScreen.TermsAndConditionsLink) C46463b.m146338b(C46463b.m146339c(y70.f261184a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    privacyLink = (OneKeyUniversalOnboardingWelcomeScreen.PrivacyLink) C46463b.m146338b(C46463b.m146339c(x70.f260991a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    dismissButton = (OneKeyUniversalOnboardingWelcomeScreen.DismissButton) C46463b.m146338b(C46463b.m146339c(q70.f259385a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    onLoadOperation = (OneKeyUniversalOnboardingWelcomeScreen.OnLoadOperation) C46463b.m146338b(C46463b.m146340d(t70.f260057a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heroImage == null) {
                        C46471f.m146418a(reader, "heroImage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "perks");
                        throw new KotlinNothingValueException();
                    }
                    if (learnMoreLink == null) {
                        C46471f.m146418a(reader, "learnMoreLink");
                        throw new KotlinNothingValueException();
                    }
                    if (primaryButton != null) {
                        return new OneKeyUniversalOnboardingWelcomeScreen(heroImage, brandAssets, strFromJson, listFromJson, learnMoreLink, primaryButton, strFromJson2, termsAndConditionsLink, privacyLink, dismissButton, onLoadOperation);
                    }
                    C46471f.m146418a(reader, "primaryButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OneKeyUniversalOnboardingWelcomeScreen value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heroImage");
        C46463b.m146340d(r70.f259599a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeroImage());
        writer.mo193593r0("brandAssets");
        C46463b.m146338b(C46463b.m146339c(p70.f259155a, true)).toJson(writer, customScalarAdapters, value.getBrandAssets());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("perks");
        C46463b.m146337a(C46463b.m146339c(v70.f260536a, true)).toJson(writer, customScalarAdapters, value.m202029g());
        writer.mo193593r0("learnMoreLink");
        C46463b.m146339c(s70.f259801a, true).toJson(writer, customScalarAdapters, value.getLearnMoreLink());
        writer.mo193593r0("primaryButton");
        C46463b.m146339c(w70.f260760a, true).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("consentText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getConsentText());
        writer.mo193593r0("termsAndConditionsLink");
        C46463b.m146338b(C46463b.m146339c(y70.f261184a, true)).toJson(writer, customScalarAdapters, value.getTermsAndConditionsLink());
        writer.mo193593r0("privacyLink");
        C46463b.m146338b(C46463b.m146339c(x70.f260991a, true)).toJson(writer, customScalarAdapters, value.getPrivacyLink());
        writer.mo193593r0("dismissButton");
        C46463b.m146338b(C46463b.m146339c(q70.f259385a, true)).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("onLoadOperation");
        C46463b.m146338b(C46463b.m146340d(t70.f260057a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOnLoadOperation());
    }
}
