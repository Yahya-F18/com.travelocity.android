package com.expedia.profile.dagger;

import android.os.Bundle;
import androidx.view.AbstractC4086d1;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.profile.C17494R;
import com.expedia.profile.fragment.ProfileFragmentType;
import com.expedia.profile.fragment.ProfileFragmentViewModel;
import com.expedia.profile.fragment.ProfileRootFragmentViewModel;
import com.expedia.profile.fragment.RootFragment;
import com.expedia.profile.utils.ToolbarOptions;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigationModule.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/dagger/ProfileNavigationModule;", "", "<init>", "()V", "Lcom/expedia/profile/fragment/ProfileFragmentType;", "type", "", "providePushAction", "(Lcom/expedia/profile/fragment/ProfileFragmentType;)I", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "", "toolbarTitle", "Landroid/os/Bundle;", "args", "Lcom/expedia/profile/utils/ToolbarOptions;", "provideToolBarOptions", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Ljava/lang/String;Landroid/os/Bundle;)Lcom/expedia/profile/utils/ToolbarOptions;", "provideBottomSheetAction", "Lcom/expedia/profile/fragment/ProfileFragmentViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "providesProfileFragmentViewModel", "(Lcom/expedia/profile/fragment/ProfileFragmentViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/profile/fragment/ProfileRootFragmentViewModel;", "providesProfileViewModelKey", "(Lcom/expedia/profile/fragment/ProfileRootFragmentViewModel;)Landroidx/lifecycle/d1;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileNavigationModule {
    public static final int $stable = 0;

    public final int provideBottomSheetAction(@NotNull ProfileFragmentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.m123810e(type, RootFragment.INSTANCE) ? C17494R.id.action_profileRootFragment_to_profileFragment_bottomSheet : C17494R.id.action_profileFragment_bottomSheet;
    }

    public final int providePushAction(@NotNull ProfileFragmentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.m123810e(type, RootFragment.INSTANCE) ? C17494R.id.action_profileRootFragment_to_profileFragment_push : C17494R.id.action_profileFragment_push;
    }

    @NotNull
    public final ToolbarOptions provideToolBarOptions(@NotNull StringSource stringSource, @NotNull String toolbarTitle, Bundle args) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        return BoolExtensionsKt.orFalse(args != null ? Boolean.valueOf(args.getBoolean("isPush")) : null) ? new ToolbarOptions(stringSource.fetch(C9671R.string.toolbar_nav_icon_cont_desc), EnumC54971t.f217475e) : new ToolbarOptions(stringSource.fetchWithPhrase(C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("toolbar_title", toolbarTitle))), EnumC54971t.f217476f);
    }

    @ViewModelKey(ProfileFragmentViewModel.class)
    @NotNull
    public final AbstractC4086d1 providesProfileFragmentViewModel(@NotNull ProfileFragmentViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @ViewModelKey(ProfileRootFragmentViewModel.class)
    @NotNull
    public final AbstractC4086d1 providesProfileViewModelKey(@NotNull ProfileRootFragmentViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }
}
