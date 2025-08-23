package com.expedia.bookings.utils;

import com.expedia.bookings.C9869R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterResourceProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/RouterResourceProviderImpl;", "Lcom/expedia/bookings/utils/RouterResourceProvider;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;)V", "getLayoutResource", "", "()Ljava/lang/Integer;", "getLottieResource", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RouterResourceProviderImpl implements RouterResourceProvider {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameProvider brandNameProvider;

    public RouterResourceProviderImpl(@NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.brandNameProvider = brandNameProvider;
    }

    @Override // com.expedia.bookings.utils.RouterResourceProvider
    public Integer getLayoutResource() {
        String brandConfigFlavor = this.brandNameProvider.getBrandConfigFlavor();
        int iHashCode = brandConfigFlavor.hashCode();
        if (iHashCode != -1939573992) {
            if (iHashCode != -310793344) {
                if (iHashCode != 3196953 || !brandConfigFlavor.equals("hcom")) {
                    return null;
                }
            } else if (!brandConfigFlavor.equals("travelocity")) {
                return null;
            }
        } else if (!brandConfigFlavor.equals(Constants.CHEAPTICKETS_FLAVOR)) {
            return null;
        }
        return Integer.valueOf(C9869R.layout.activity_router_image_splash);
    }

    @Override // com.expedia.bookings.utils.RouterResourceProvider
    public Integer getLottieResource() {
        if (Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), "hcom")) {
            return Integer.valueOf(C9869R.raw.splash_animation);
        }
        return null;
    }
}
