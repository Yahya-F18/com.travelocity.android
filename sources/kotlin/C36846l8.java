package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesCreateLinkRequestInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateLinkRequestInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ljj1/l8;", "", "Ljj1/d4;", "config", "<init>", "(Ljj1/d4;)V", "Lmd0/v9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/v9;", "Ljj1/d4;", "getConfig", "()Ljj1/d4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.l8 */
/* loaded from: classes18.dex */
public final class C36846l8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesCreateLinkRequestInputConfig config;

    public C36846l8(@NotNull AffiliatesCreateLinkRequestInputConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @NotNull
    /* renamed from: a */
    public AffiliatesCreateLinkRequestInput m110333a() {
        return new AffiliatesCreateLinkRequestInput(null, this.config.m110073a(), this.config.getTargetUrl(), 1, null);
    }
}
