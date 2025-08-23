package com.expedia.bookings.engagement.appUpgrade;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.engagement.C14423R;
import com.p063eg.android.p064ui.components.C8877R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpgradeResourcesProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeResourcesProvider;", "", "brandProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "getPhoneFrameResources", "", "isDarkMode", "", "getMarkApp", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppUpgradeResourcesProvider {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider brandProvider;

    public AppUpgradeResourcesProvider(@NotNull BuildConfigProvider brandProvider) {
        Intrinsics.checkNotNullParameter(brandProvider, "brandProvider");
        this.brandProvider = brandProvider;
    }

    public final int getMarkApp() {
        return C8877R.drawable.mark__app;
    }

    public final int getPhoneFrameResources(boolean isDarkMode) {
        String flavor = this.brandProvider.getFlavor();
        int iHashCode = flavor.hashCode();
        if (iHashCode != -1309367916) {
            if (iHashCode != 3196953) {
                if (iHashCode == 3628041 && flavor.equals("vrbo")) {
                    return isDarkMode ? C14423R.drawable.vrbo___dark : C14423R.drawable.vrbo___light;
                }
            } else if (flavor.equals("hcom")) {
                return isDarkMode ? C14423R.drawable.hcom___dark : C14423R.drawable.hcom___light;
            }
        } else if (flavor.equals("expedia")) {
            return isDarkMode ? C14423R.drawable.bex___dark : C14423R.drawable.bex___light;
        }
        return C14423R.drawable.brandless_grayscale;
    }
}
