package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment;
import com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener;
import com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragment;
import com.expedia.bookings.androidcommon.fragments.UserReviewRatingDialogFragment;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment;
import com.expedia.bookings.androidcommon.trips.TripsShareDialogListener;
import com.expedia.bookings.dialog.ClearPrivateDataDialog;
import com.expedia.bookings.home.HomeScreenFragment;
import com.expedia.bookings.inbox.InboxVrboFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.PhoneLaunchFragment;
import com.expedia.bookings.launch.widget.CruiseLinkOffDialogFragment;
import com.expedia.bookings.loyalty.LoyaltyPillarFragment;
import com.expedia.bookings.sdui.TripsItineraryFragment;
import com.expedia.bookings.sdui.TripsParentFragment;
import com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment;
import com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerFragment;
import com.expedia.bookings.sdui.dialog.TripsDialogFragment;
import com.expedia.bookings.sdui.dialog.TripsShareDialogFragment;
import com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment;
import com.expedia.bookings.sdui.loader.TripsLoaderDialogFragment;
import com.expedia.bookings.sdui.map.TripsMapFragment;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragment;
import com.expedia.communications.fragment.CommunicationCenterFragment;
import com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment;
import com.expedia.communications.fragment.InboxFragment;
import com.expedia.profile.account.AccountFragment;
import com.expedia.profile.account.VrbexProfileWebviewFragment;
import com.expedia.profile.fragment.BasicInfoEditFragment;
import com.expedia.profile.fragment.ContactInfoEditFragment;
import com.expedia.profile.fragment.TravelerInfoFragment;
import com.expedia.profile.helpfeedback.HelpAndFeedbackChatFragment;
import com.expedia.profile.helpfeedback.HelpCenterExpediaFragment;
import com.expedia.profile.helpfeedback.HelpCenterFragment;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseFragment;
import com.expedia.profile.legal.LegalInfoFragment;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment;
import com.expedia.profile.rewards.RewardsFragment;
import com.expedia.profile.settings.SettingsFragment;
import com.expedia.trips.legacy.AbstractLegacyTripsFragment;
import com.expedia.trips.legacy.LegacyNonTemplateTripsFragment;
import com.expedia.trips.legacy.LegacyTripsFabFragment;
import com.expedia.trips.legacy.LegacyTripsFragment;
import com.expedia.trips.legacy.LegacyTripsNavBarFragment;
import com.expedia.trips.legacy.LegacyTripsTIDFragment;
import com.expedia.trips.template.TripsTemplateViewFragment;
import fg3.C27255d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchFragmentsLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LaunchFragmentsLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/LaunchComponent;", "launchComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "appComponent", "<init>", "(Lcom/expedia/bookings/dagger/LaunchComponent;Lcom/expedia/bookings/dagger/AppComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "Landroid/content/Context;", "context", "", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "onFragmentAttached", "onFragmentDetached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "Lcom/expedia/bookings/dagger/LaunchComponent;", "Lcom/expedia/bookings/dagger/AppComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchFragmentsLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    @NotNull
    private final LaunchComponent launchComponent;

    public LaunchFragmentsLifecycleCallbacks(@NotNull LaunchComponent launchComponent, @NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(launchComponent, "launchComponent");
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.launchComponent = launchComponent;
        this.appComponent = appComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        if (f14 instanceof PhoneLaunchFragment) {
            if (!(context instanceof PhoneLaunchFragment.LaunchFragmentListener)) {
                throw new IllegalStateException(("Attached context must be LaunchFragmentListener. Context: " + context).toString());
            }
            PhoneLaunchFragment.LaunchFragmentListener launchFragmentListener = (PhoneLaunchFragment.LaunchFragmentListener) context;
            PhoneLaunchFragment phoneLaunchFragment = (PhoneLaunchFragment) f14;
            launchFragmentListener.onLaunchFragmentAttached(phoneLaunchFragment);
            phoneLaunchFragment.setLaunchListener(launchFragmentListener);
            return;
        }
        if (f14 instanceof AbstractTripsFragment) {
            if (context instanceof SnackbarShower) {
                ((AbstractTripsFragment) f14).setSnackbarShower((SnackbarShower) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be SnackbarShower. Context: " + context).toString());
        }
        if (f14 instanceof AbstractLegacyTripsFragment) {
            if (context instanceof SnackbarShower) {
                ((AbstractLegacyTripsFragment) f14).setSnackbarShower((SnackbarShower) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be SnackbarShower. Context: " + context).toString());
        }
        if (f14 instanceof TripsDialogFragment) {
            if (context instanceof SnackbarShower) {
                ((TripsDialogFragment) f14).setSnackbarShower((SnackbarShower) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be SnackbarShower. Context: " + context).toString());
        }
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            if (context instanceof ChatBotDialogListener) {
                ((AbstractChatBotUrlDialogFragment) f14).setResultListener((ChatBotDialogListener) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be ChatBotDialogListener. Context: " + context).toString());
        }
        if (f14 instanceof TripsShareDialogFragment) {
            if (context instanceof TripsShareDialogListener) {
                ((TripsShareDialogFragment) f14).setTripShareDialogListener((TripsShareDialogListener) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be TripsShareDialogListener. Context: " + context).toString());
        }
        if (f14 instanceof TripsComposableDrawerFragment) {
            if (context instanceof SnackbarShower) {
                ((TripsComposableDrawerFragment) f14).setSnackbarShower((SnackbarShower) context);
                return;
            }
            throw new IllegalStateException(("Attached context must be SnackbarShower. Context: " + context).toString());
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentDetached(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        if (f14 instanceof PhoneLaunchFragment) {
            ((PhoneLaunchFragment) f14).setLaunchListener(null);
            return;
        }
        if (f14 instanceof AbstractTripsFragment) {
            ((AbstractTripsFragment) f14).setSnackbarShower(null);
            return;
        }
        if (f14 instanceof TripsDialogFragment) {
            ((TripsDialogFragment) f14).setSnackbarShower(null);
            return;
        }
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            ((AbstractChatBotUrlDialogFragment) f14).setResultListener(null);
        } else if (f14 instanceof TripsComposableDrawerFragment) {
            ((TripsComposableDrawerFragment) f14).setSnackbarShower(null);
        } else if (f14 instanceof TripsShareDialogFragment) {
            ((TripsShareDialogFragment) f14).setTripShareDialogListener(null);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        if (f14 instanceof AccountFragment) {
            this.launchComponent.getAccountFactory().create().inject((AccountFragment) f14);
            return;
        }
        if (f14 instanceof TravelerInfoFragment) {
            this.appComponent.profileBaseComponentFactory().create().inject((TravelerInfoFragment) f14);
            return;
        }
        if (f14 instanceof SettingsFragment) {
            this.appComponent.settingBaseComponentFactory().create().inject((SettingsFragment) f14);
            return;
        }
        if (f14 instanceof MobileNumberVerificationFragment) {
            this.appComponent.mobileNumberVerificationComponentFactory().create().inject((MobileNumberVerificationFragment) f14);
            return;
        }
        if (f14 instanceof BasicInfoEditFragment) {
            this.appComponent.profileBaseComponentFactory().create().inject((BasicInfoEditFragment) f14);
            return;
        }
        if (f14 instanceof ContactInfoEditFragment) {
            this.appComponent.profileBaseComponentFactory().create().inject((ContactInfoEditFragment) f14);
            return;
        }
        if (f14 instanceof HomeScreenFragment) {
            this.launchComponent.inject((HomeScreenFragment) f14);
            return;
        }
        if (f14 instanceof TripsParentFragment) {
            this.launchComponent.inject((TripsParentFragment) f14);
            return;
        }
        if (f14 instanceof AbstractTripsFragment) {
            this.launchComponent.inject((AbstractTripsFragment) f14);
            return;
        }
        if (f14 instanceof TripsItineraryFragment) {
            this.launchComponent.inject((TripsItineraryFragment) f14);
            return;
        }
        if (f14 instanceof TripsTemplateViewFragment) {
            this.launchComponent.inject((TripsTemplateViewFragment) f14);
            return;
        }
        if (f14 instanceof LegacyTripsFragment) {
            this.launchComponent.inject((LegacyTripsFragment) f14);
            return;
        }
        if (f14 instanceof LegacyTripsFabFragment) {
            this.launchComponent.inject((LegacyTripsFabFragment) f14);
            return;
        }
        if (f14 instanceof LegacyNonTemplateTripsFragment) {
            this.launchComponent.inject((LegacyNonTemplateTripsFragment) f14);
            return;
        }
        if (f14 instanceof LegacyTripsTIDFragment) {
            this.launchComponent.inject((LegacyTripsTIDFragment) f14);
            return;
        }
        if (f14 instanceof LegacyTripsNavBarFragment) {
            this.launchComponent.inject((LegacyTripsNavBarFragment) f14);
            return;
        }
        if (f14 instanceof TripsMapFragment) {
            this.launchComponent.inject((TripsMapFragment) f14);
            return;
        }
        if (f14 instanceof HelpAndFeedbackChatFragment) {
            this.appComponent.helpFeedbackComponentFactory().create().inject((HelpAndFeedbackChatFragment) f14);
            return;
        }
        if (f14 instanceof AbstractChatBotUrlDialogFragment) {
            this.launchComponent.inject((AbstractChatBotUrlDialogFragment) f14);
            return;
        }
        if (f14 instanceof AbstractTripsShareDialogFragment) {
            this.launchComponent.inject((AbstractTripsShareDialogFragment) f14);
            return;
        }
        if (f14 instanceof TripsFullScreenDialogFragment) {
            this.launchComponent.inject((TripsFullScreenDialogFragment) f14);
            return;
        }
        if (f14 instanceof TripsBottomSheetFragment) {
            this.launchComponent.inject((TripsBottomSheetFragment) f14);
            return;
        }
        if (f14 instanceof TripsDialogFragment) {
            this.launchComponent.inject((TripsDialogFragment) f14);
            return;
        }
        if (f14 instanceof ClearPrivateDataDialog) {
            this.launchComponent.inject((ClearPrivateDataDialog) f14);
            return;
        }
        if (f14 instanceof CruiseLinkOffDialogFragment) {
            this.launchComponent.inject((CruiseLinkOffDialogFragment) f14);
            return;
        }
        if (f14 instanceof LoyaltyPillarFragment) {
            this.appComponent.loyaltyPillarComponent().create().inject((LoyaltyPillarFragment) f14);
            return;
        }
        if (f14 instanceof TripsComposableDrawerFragment) {
            this.launchComponent.inject((TripsComposableDrawerFragment) f14);
            return;
        }
        if (f14 instanceof UserReviewRatingDialogFragment) {
            this.launchComponent.inject((UserReviewRatingDialogFragment) f14);
            return;
        }
        if (f14 instanceof BlockingBannerDialogFragment) {
            this.launchComponent.inject((BlockingBannerDialogFragment) f14);
            return;
        }
        if (f14 instanceof TripsLoaderDialogFragment) {
            this.launchComponent.inject((TripsLoaderDialogFragment) f14);
            return;
        }
        if (f14 instanceof CommunicationCenterFragment) {
            this.launchComponent.inject((CommunicationCenterFragment) f14);
            return;
        }
        if (f14 instanceof InboxFragment) {
            this.launchComponent.inject((InboxFragment) f14);
            return;
        }
        if (f14 instanceof InboxVrboFragment) {
            this.launchComponent.inject((InboxVrboFragment) f14);
            return;
        }
        if (f14 instanceof CommunicationCenterMessagePreviewsFragment) {
            this.launchComponent.inject((CommunicationCenterMessagePreviewsFragment) f14);
            return;
        }
        if (f14 instanceof RewardsFragment) {
            this.appComponent.profileBaseComponentFactory().create().inject((RewardsFragment) f14);
            return;
        }
        if (f14 instanceof VrbexProfileWebviewFragment) {
            this.launchComponent.inject((VrbexProfileWebviewFragment) f14);
            return;
        }
        if (f14 instanceof HelpFeedbackBaseFragment) {
            this.appComponent.helpFeedbackComponentFactory().create().inject((HelpFeedbackBaseFragment) f14);
            return;
        }
        if (f14 instanceof HelpCenterFragment) {
            this.appComponent.helpFeedbackComponentFactory().create().inject((HelpCenterFragment) f14);
            return;
        }
        if (f14 instanceof HelpCenterExpediaFragment) {
            this.appComponent.helpFeedbackComponentFactory().create().inject((HelpCenterExpediaFragment) f14);
        } else if (f14 instanceof LegalInfoFragment) {
            this.appComponent.legalComponentFactory().create().inject((LegalInfoFragment) f14);
        } else if (f14 instanceof C27255d) {
            this.launchComponent.getExploreTabFactory().create().inject((C27255d) f14);
        }
    }
}
