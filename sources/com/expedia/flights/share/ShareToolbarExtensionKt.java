package com.expedia.flights.share;

import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareToolbarExtension.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u001a\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\f¨\u0006\r"}, m122960d2 = {"addShareToolbar", "", "Lcom/expedia/android/design/component/UDSToolbar;", "title", "", GrowthMobileProviderImpl.MESSAGE, "viewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "shareButton", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "attachShareButton", "addComposeViewOnRightAction", "Landroidx/compose/ui/platform/ComposeView;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShareToolbarExtensionKt {
    public static final void addComposeViewOnRightAction(@NotNull UDSToolbar uDSToolbar, @NotNull ComposeView shareButton) {
        Intrinsics.checkNotNullParameter(uDSToolbar, "<this>");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        uDSToolbar.getRightActionMenu().addView(shareButton);
        uDSToolbar.getRightActionMenu().setVisibility(0);
    }

    public static final void addShareToolbar(@NotNull UDSToolbar uDSToolbar, @NotNull String title, @NotNull String message, @NotNull GrowthShareViewModel viewModel, @NotNull GrowthShareButton shareButton) {
        Intrinsics.checkNotNullParameter(uDSToolbar, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        shareButton.setViewModel(viewModel);
        shareButton.setColorFilter(uDSToolbar.getIconColorFilter());
        uDSToolbar.getRightActionMenu().addView(shareButton);
        uDSToolbar.getRightActionMenu().setVisibility(0);
        viewModel.setShareTitle(title);
        viewModel.setShareMessage(message);
        shareButton.subscribeShareButtonDescription(viewModel.getShareButtonDescriptionObservable());
    }

    public static final void attachShareButton(@NotNull UDSToolbar uDSToolbar, @NotNull GrowthShareViewModel viewModel, @NotNull GrowthShareButton shareButton) {
        Intrinsics.checkNotNullParameter(uDSToolbar, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        shareButton.setViewModel(viewModel);
        shareButton.subscribeShareButtonDescription(viewModel.getShareButtonDescriptionObservable());
    }
}
