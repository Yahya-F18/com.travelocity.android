package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesCreateCustomLinkRequestInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateCustomLinkRequestInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Ljj1/k8;", "", "Ljj1/e4;", "affiliatesCreateVanityLinkRequestInputConfig", "<init>", "(Ljj1/e4;)V", "Lmd0/m9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/m9;", "Ljj1/e4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.k8 */
/* loaded from: classes18.dex */
public final class C36835k8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesCreateVanityLinkRequestInputConfig affiliatesCreateVanityLinkRequestInputConfig;

    public C36835k8(@NotNull AffiliatesCreateVanityLinkRequestInputConfig affiliatesCreateVanityLinkRequestInputConfig) {
        Intrinsics.checkNotNullParameter(affiliatesCreateVanityLinkRequestInputConfig, "affiliatesCreateVanityLinkRequestInputConfig");
        this.affiliatesCreateVanityLinkRequestInputConfig = affiliatesCreateVanityLinkRequestInputConfig;
    }

    @NotNull
    /* renamed from: a */
    public AffiliatesCreateCustomLinkRequestInput m110326a() {
        String targetUrl = this.affiliatesCreateVanityLinkRequestInputConfig.getTargetUrl();
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.affiliatesCreateVanityLinkRequestInputConfig.getUserText());
        return new AffiliatesCreateCustomLinkRequestInput(this.affiliatesCreateVanityLinkRequestInputConfig.m110077a(), this.affiliatesCreateVanityLinkRequestInputConfig.m110078b(), targetUrl, presentM146518b);
    }
}
