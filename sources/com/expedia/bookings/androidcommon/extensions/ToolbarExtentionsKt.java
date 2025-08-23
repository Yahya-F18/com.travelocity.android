package com.expedia.bookings.androidcommon.extensions;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToolbarExtentions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"addShareButtonToMenu", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "Landroidx/appcompat/widget/Toolbar;", "shareViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ToolbarExtentionsKt {
    @SuppressLint({"InflateParams"})
    @NotNull
    public static final GrowthShareButton addShareButtonToMenu(@NotNull Toolbar toolbar, @NotNull GrowthShareViewModel shareViewModel) {
        Intrinsics.checkNotNullParameter(toolbar, "<this>");
        Intrinsics.checkNotNullParameter(shareViewModel, "shareViewModel");
        View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(C10001R.layout.growth_share_button, (ViewGroup) null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
        GrowthShareButton growthShareButton = (GrowthShareButton) viewInflate;
        growthShareButton.setViewModel(shareViewModel);
        if (toolbar.getMenu().size() == 0) {
            toolbar.inflateMenu(C10001R.menu.share_menu);
            toolbar.getMenu().findItem(C10001R.id.menu_share).setActionView(growthShareButton);
            return growthShareButton;
        }
        MenuItem menuItemFindItem = toolbar.getMenu().findItem(C10001R.id.menu_uds_share);
        if (menuItemFindItem != null) {
            menuItemFindItem.setActionView(growthShareButton);
            menuItemFindItem.setVisible(true);
        }
        return growthShareButton;
    }
}
