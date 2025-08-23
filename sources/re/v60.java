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
import re.OneKeyUniversalOnboardingContextualScreenFragment;

/* compiled from: OneKeyUniversalOnboardingContextualScreenFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/v60;", "Lma/a;", "Lre/p60;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/p60;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/p60;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class v60 implements InterfaceC46460a<OneKeyUniversalOnboardingContextualScreenFragment> {

    /* renamed from: a */
    @NotNull
    public static final v60 f260530a = new v60();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("balanceSection", "benefits", "brandAssets", "dismissButton", "oneKeyCashInfoSection", "primaryButton", "primaryLink", "tierBadge", "title");

    /* renamed from: c */
    public static final int f260532c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OneKeyUniversalOnboardingContextualScreenFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OneKeyUniversalOnboardingContextualScreenFragment.BalanceSection balanceSection = null;
        List list = null;
        OneKeyUniversalOnboardingContextualScreenFragment.BrandAssets brandAssets = null;
        OneKeyUniversalOnboardingContextualScreenFragment.DismissButton dismissButton = null;
        OneKeyUniversalOnboardingContextualScreenFragment.OneKeyCashInfoSection oneKeyCashInfoSection = null;
        OneKeyUniversalOnboardingContextualScreenFragment.PrimaryButton primaryButton = null;
        OneKeyUniversalOnboardingContextualScreenFragment.PrimaryLink primaryLink = null;
        OneKeyUniversalOnboardingContextualScreenFragment.TierBadge tierBadge = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    balanceSection = (OneKeyUniversalOnboardingContextualScreenFragment.BalanceSection) C46463b.m146338b(C46463b.m146339c(q60.f259379a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(r60.f259593a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    brandAssets = (OneKeyUniversalOnboardingContextualScreenFragment.BrandAssets) C46463b.m146338b(C46463b.m146339c(s60.f259792a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dismissButton = (OneKeyUniversalOnboardingContextualScreenFragment.DismissButton) C46463b.m146338b(C46463b.m146339c(t60.f260051a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    oneKeyCashInfoSection = (OneKeyUniversalOnboardingContextualScreenFragment.OneKeyCashInfoSection) C46463b.m146338b(C46463b.m146339c(u60.f260284a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    primaryButton = (OneKeyUniversalOnboardingContextualScreenFragment.PrimaryButton) C46463b.m146339c(w60.f260742a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    primaryLink = (OneKeyUniversalOnboardingContextualScreenFragment.PrimaryLink) C46463b.m146338b(C46463b.m146339c(x60.f260985a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    tierBadge = (OneKeyUniversalOnboardingContextualScreenFragment.TierBadge) C46463b.m146339c(y60.f261178a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (primaryButton == null) {
                        C46471f.m146418a(reader, "primaryButton");
                        throw new KotlinNothingValueException();
                    }
                    if (tierBadge == null) {
                        C46471f.m146418a(reader, "tierBadge");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new OneKeyUniversalOnboardingContextualScreenFragment(balanceSection, list, brandAssets, dismissButton, oneKeyCashInfoSection, primaryButton, primaryLink, tierBadge, strFromJson);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OneKeyUniversalOnboardingContextualScreenFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("balanceSection");
        C46463b.m146338b(C46463b.m146339c(q60.f259379a, true)).toJson(writer, customScalarAdapters, value.getBalanceSection());
        writer.mo193593r0("benefits");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(r60.f259593a, true))).toJson(writer, customScalarAdapters, value.m202241b());
        writer.mo193593r0("brandAssets");
        C46463b.m146338b(C46463b.m146339c(s60.f259792a, true)).toJson(writer, customScalarAdapters, value.getBrandAssets());
        writer.mo193593r0("dismissButton");
        C46463b.m146338b(C46463b.m146339c(t60.f260051a, true)).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("oneKeyCashInfoSection");
        C46463b.m146338b(C46463b.m146339c(u60.f260284a, true)).toJson(writer, customScalarAdapters, value.getOneKeyCashInfoSection());
        writer.mo193593r0("primaryButton");
        C46463b.m146339c(w60.f260742a, true).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("primaryLink");
        C46463b.m146338b(C46463b.m146339c(x60.f260985a, true)).toJson(writer, customScalarAdapters, value.getPrimaryLink());
        writer.mo193593r0("tierBadge");
        C46463b.m146339c(y60.f261178a, true).toJson(writer, customScalarAdapters, value.getTierBadge());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
