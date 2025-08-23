package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import re.LoyaltyAnonymousOnboardingScreenFragment;

/* compiled from: LoyaltyAnonymousOnboardingScreenFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/uz;", "Lma/a;", "Lre/kz;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/kz;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/kz;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.uz */
/* loaded from: classes13.dex */
public final class C65062uz implements InterfaceC46460a<LoyaltyAnonymousOnboardingScreenFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65062uz f260443a = new C65062uz();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heroImage", "title", "subTitles", "primaryButton", "dismissTertiaryButton", "dismissButton");

    /* renamed from: c */
    public static final int f260445c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyAnonymousOnboardingScreenFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyAnonymousOnboardingScreenFragment.HeroImage heroImage = null;
        String strFromJson = null;
        List listFromJson = null;
        LoyaltyAnonymousOnboardingScreenFragment.PrimaryButton primaryButton = null;
        LoyaltyAnonymousOnboardingScreenFragment.DismissTertiaryButton dismissTertiaryButton = null;
        LoyaltyAnonymousOnboardingScreenFragment.DismissButton dismissButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heroImage = (LoyaltyAnonymousOnboardingScreenFragment.HeroImage) C46463b.m146339c(C65017tz.f260225a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                primaryButton = (LoyaltyAnonymousOnboardingScreenFragment.PrimaryButton) C46463b.m146340d(C65110vz.f260687a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                dismissTertiaryButton = (LoyaltyAnonymousOnboardingScreenFragment.DismissTertiaryButton) C46463b.m146338b(C46463b.m146340d(C64973sz.f259969a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                dismissButton = (LoyaltyAnonymousOnboardingScreenFragment.DismissButton) C46463b.m146338b(C46463b.m146340d(C64928rz.f259742a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heroImage == null) {
            C46471f.m146418a(reader, "heroImage");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "subTitles");
            throw new KotlinNothingValueException();
        }
        if (primaryButton != null) {
            return new LoyaltyAnonymousOnboardingScreenFragment(heroImage, strFromJson, listFromJson, primaryButton, dismissTertiaryButton, dismissButton);
        }
        C46471f.m146418a(reader, "primaryButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyAnonymousOnboardingScreenFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heroImage");
        C46463b.m146339c(C65017tz.f260225a, true).toJson(writer, customScalarAdapters, value.getHeroImage());
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subTitles");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m201351e());
        writer.mo193593r0("primaryButton");
        C46463b.m146340d(C65110vz.f260687a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("dismissTertiaryButton");
        C46463b.m146338b(C46463b.m146340d(C64973sz.f259969a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismissTertiaryButton());
        writer.mo193593r0("dismissButton");
        C46463b.m146338b(C46463b.m146340d(C64928rz.f259742a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismissButton());
    }
}
