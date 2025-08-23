package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesDeviceContextInput;
import md0.AffiliatesPartnerContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesClientContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Ljj1/j8;", "", "Ljj1/c4;", "affiliatesClientContextInputConfig", "<init>", "(Ljj1/c4;)V", "Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/s7;", "Ljj1/c4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.j8 */
/* loaded from: classes18.dex */
public final class C36823j8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInputConfig affiliatesClientContextInputConfig;

    public C36823j8(@NotNull AffiliatesClientContextInputConfig affiliatesClientContextInputConfig) {
        Intrinsics.checkNotNullParameter(affiliatesClientContextInputConfig, "affiliatesClientContextInputConfig");
        this.affiliatesClientContextInputConfig = affiliatesClientContextInputConfig;
    }

    @NotNull
    /* renamed from: a */
    public AffiliatesClientContextInput m110312a() {
        AbstractC46506w0<AffiliatesDeviceContextInput> abstractC46506w0M109948a = this.affiliatesClientContextInputConfig.m109948a();
        AbstractC46506w0<AffiliatesPartnerContextInput> abstractC46506w0M109952e = this.affiliatesClientContextInputConfig.m109952e();
        return new AffiliatesClientContextInput(abstractC46506w0M109948a, this.affiliatesClientContextInputConfig.getLineOfBusiness(), this.affiliatesClientContextInputConfig.m109950c(), this.affiliatesClientContextInputConfig.getPageLocation(), abstractC46506w0M109952e);
    }
}
