package com.expedia.bookings.launch.megaHero;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.launch.merchandising.MerchandisingCardViewModel;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCardViewModelFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tracking", "Lcom/expedia/bookings/launch/LaunchScreenTracking;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/launch/LaunchScreenTracking;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "create", "Lcom/expedia/bookings/launch/merchandising/MerchandisingCardViewModel;", "campaign", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "isHero", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCardViewModelFactoryImpl implements MerchandisingCardViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final NavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final LaunchScreenTracking tracking;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public MerchandisingCardViewModelFactoryImpl(@NotNull StringSource stringSource, @NotNull LaunchScreenTracking tracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull NavUtilsWrapper navUtilsWrapper) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        this.stringSource = stringSource;
        this.tracking = tracking;
        this.webViewLauncher = webViewLauncher;
        this.navUtilsWrapper = navUtilsWrapper;
    }

    @Override // com.expedia.bookings.launch.megaHero.MerchandisingCardViewModelFactory
    @NotNull
    public MerchandisingCardViewModel create(@NotNull MerchandisingCampaign campaign, boolean isHero) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        return new MerchandisingCardViewModel(campaign, this.stringSource, this.tracking, this.webViewLauncher, this.navUtilsWrapper, isHero);
    }
}
