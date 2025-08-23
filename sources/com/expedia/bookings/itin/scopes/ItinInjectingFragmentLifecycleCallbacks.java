package com.expedia.bookings.itin.scopes;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment;
import com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener;
import com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment;
import com.expedia.bookings.androidcommon.trips.TripsShareDialogListener;
import com.expedia.bookings.dagger.ItinScreenComponent;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinInjectingFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ)\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/ItinInjectingFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/ItinScreenComponent;", "itinScreenComponent", "<init>", "(Lcom/expedia/bookings/dagger/ItinScreenComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "Landroid/content/Context;", "context", "", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "onFragmentAttached", "fragment", "Landroid/os/Bundle;", "savedInstanceState", "onFragmentCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "onFragmentStarted", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentDetached", "Lcom/expedia/bookings/dagger/ItinScreenComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinInjectingFragmentLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final ItinScreenComponent itinScreenComponent;

    public ItinInjectingFragmentLifecycleCallbacks(@NotNull ItinScreenComponent itinScreenComponent) {
        Intrinsics.checkNotNullParameter(itinScreenComponent, "itinScreenComponent");
        this.itinScreenComponent = itinScreenComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            if (context instanceof ChatBotDialogListener) {
                ((AbstractChatBotUrlDialogFragment) f14).setResultListener((ChatBotDialogListener) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be ChatBotDialogListener. Context: " + context).toString());
        }
        if (f14 instanceof AbstractTripsShareDialogFragment) {
            if (context instanceof TripsShareDialogListener) {
                ((AbstractTripsShareDialogFragment) f14).setTripShareDialogListener((TripsShareDialogListener) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be TripsShareDialogListener. Context: " + context).toString());
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentCreated(@NotNull FragmentManager fm4, @NotNull Fragment fragment, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onFragmentCreated(fm4, fragment, savedInstanceState);
        if (fragment instanceof UDSDialog) {
            this.itinScreenComponent.inject((UDSDialog) fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentDetached(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            ((AbstractChatBotUrlDialogFragment) f14).setResultListener(null);
        } else if (f14 instanceof AbstractTripsShareDialogFragment) {
            ((AbstractTripsShareDialogFragment) f14).setTripShareDialogListener(null);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            this.itinScreenComponent.inject((AbstractChatBotUrlDialogFragment) f14);
        } else if (f14 instanceof AbstractTripsShareDialogFragment) {
            this.itinScreenComponent.inject((AbstractTripsShareDialogFragment) f14);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentStarted(@NotNull FragmentManager fm4, @NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onFragmentStarted(fm4, fragment);
        if (fragment instanceof ItinPricingRewardsAdditionalInfoDialogFragment) {
            this.itinScreenComponent.inject((ItinPricingRewardsAdditionalInfoDialogFragment) fragment);
        }
    }
}
