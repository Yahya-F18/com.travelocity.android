package com.expedia.flights.shared.launchers;

import android.content.Context;
import android.net.Uri;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import e52.InterfaceC24057e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsLinkLauncherImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;", "Le52/e1;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flightsNavigationSourceProviderFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Landroid/content/Context;", "context", "", "url", "", "openExternally", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", "launchUrl", "(Landroid/content/Context;Ljava/lang/String;ZZ)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsLinkLauncherImpl implements InterfaceC24057e1 {
    public static final int $stable = 8;

    @NotNull
    private final FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;

    @NotNull
    private final SignInLauncher signInLauncher;

    public FlightsLinkLauncherImpl(@NotNull SignInLauncher signInLauncher, @NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "flightsNavigationSourceProviderFactory");
        this.signInLauncher = signInLauncher;
        this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    @Override // e52.InterfaceC24057e1
    public void launchUrl(@NotNull Context context, @NotNull String url, boolean openExternally, boolean openLaunchScreenOnBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        FlightsNavigationSource flightsNavSourceProvider = this.flightsNavigationSourceProviderFactory.getFlightsNavSourceProvider(context);
        String path = Uri.parse(url).getPath();
        if (path != null && StringsKt.m130297S(path, FlightsConstants.SIGN_IN_DEEPLINK_PATH, true)) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
            return;
        }
        if (path != null && (StringsKt.m130297S(path, FlightsConstants.PMP_URI_PATH_KEY, true) || StringsKt.m130297S(path, FlightsConstants.PDRP_URI_PATH_KEY, true))) {
            flightsNavSourceProvider.navigateToPriceDropProtectionTermsFromFlightResults(url);
        } else if (path == null || !StringsKt.m130297S(path, FlightsConstants.FLIGHT_SUSTAINABILITY_LINK_PATH, true)) {
            flightsNavSourceProvider.navigateToWebCKO(url);
        } else {
            new ChromeTabsHelper(url).showInfoInChromeTab(context);
        }
    }
}
