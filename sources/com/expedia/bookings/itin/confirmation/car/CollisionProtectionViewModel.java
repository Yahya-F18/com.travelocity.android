package com.expedia.bookings.itin.confirmation.car;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollisionProtectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/car/CollisionProtectionViewModel;", "", "collisionProtectionUrlBuilder", "Lcom/expedia/bookings/itin/confirmation/car/CollisionProtectionUrlBuilder;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinConfirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/car/CollisionProtectionUrlBuilder;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;)V", "openCollisionProtectionWebView", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollisionProtectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CollisionProtectionUrlBuilder collisionProtectionUrlBuilder;

    @NotNull
    private final ItinConfirmationTracking itinConfirmationTracking;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final WebViewLauncher webViewLauncher;

    public CollisionProtectionViewModel(@NotNull CollisionProtectionUrlBuilder collisionProtectionUrlBuilder, @NotNull WebViewLauncher webViewLauncher, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinConfirmationTracking itinConfirmationTracking) {
        Intrinsics.checkNotNullParameter(collisionProtectionUrlBuilder, "collisionProtectionUrlBuilder");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(itinConfirmationTracking, "itinConfirmationTracking");
        this.collisionProtectionUrlBuilder = collisionProtectionUrlBuilder;
        this.webViewLauncher = webViewLauncher;
        this.itinIdentifier = itinIdentifier;
        this.itinConfirmationTracking = itinConfirmationTracking;
    }

    public final void openCollisionProtectionWebView() {
        WebViewLauncher.DefaultImpls.launchWebViewActivity$default(this.webViewLauncher, C9867R.string.itin_car_confirmation_add_collision_protection_text, this.collisionProtectionUrlBuilder.getUrl(this.itinIdentifier.getItinId()), null, false, false, false, false, Constants.SWIPE_MIN_DISTANCE, null);
        this.itinConfirmationTracking.trackCollisionProtectionClick();
    }
}
