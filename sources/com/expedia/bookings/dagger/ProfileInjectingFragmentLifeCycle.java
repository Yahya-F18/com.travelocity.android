package com.expedia.bookings.dagger;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragment;
import com.expedia.profile.personalinfo.LegacyProfileErrorHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileInjectingFragmentLifeCycle.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileInjectingFragmentLifeCycle;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/ProfileComponent;", "profileComponent", "<init>", "(Lcom/expedia/bookings/dagger/ProfileComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/dagger/ProfileComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileInjectingFragmentLifeCycle extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final ProfileComponent profileComponent;

    public ProfileInjectingFragmentLifeCycle(@NotNull ProfileComponent profileComponent) {
        Intrinsics.checkNotNullParameter(profileComponent, "profileComponent");
        this.profileComponent = profileComponent;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentCreated(@NotNull FragmentManager fm4, @NotNull Fragment fragment, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof UDSDialog) {
            UDSDialog uDSDialog = (UDSDialog) fragment;
            if (Intrinsics.m123810e(uDSDialog.getTag(), LegacyProfileErrorHandler.DIALOG_TAG)) {
                this.profileComponent.inject(uDSDialog);
                uDSDialog.setViewModel(this.profileComponent.getProfileErrorDialogViewModel());
                return;
            }
        }
        if (fragment instanceof TypeAheadFragment) {
            this.profileComponent.inject((TypeAheadFragment) fragment);
        }
    }
}
