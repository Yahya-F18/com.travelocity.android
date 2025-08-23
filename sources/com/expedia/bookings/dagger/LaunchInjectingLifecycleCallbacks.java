package com.expedia.bookings.dagger;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.expedia.account.AccountService;
import com.expedia.account.onetap.OneTapBottomSheetLauncherImpl;
import com.expedia.account.signin.MFADialogActivity;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.bookings.account.AccountLibActivityViewModel;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.activity.DeepLinkWebViewActivity;
import com.expedia.bookings.activity.RouterActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.dagger.StoriesComponent;
import com.expedia.bookings.dagger.TravelStoriesComponent;
import com.expedia.bookings.engagement.activity.TravelTriviaActivity;
import com.expedia.bookings.itin.utils.DialogLauncher;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.incentives.IncentivesActivity;
import com.expedia.bookings.launch.referral.ShortJourneyActivity;
import com.expedia.bookings.launch.referral.invite.InviteFriendActivity;
import com.expedia.bookings.launch.referral.invite.InviteFriendViewModel;
import com.expedia.bookings.loyalty.FlightDelayBenefitActivity;
import com.expedia.bookings.mia.activity.MerchandisingOffersActivity;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity;
import com.expedia.bookings.profile.ProfileComponentResolver;
import com.expedia.bookings.sdui.TripsModalActivity;
import com.expedia.bookings.stories.StoriesActivity;
import com.expedia.bookings.stories.TravelStoryFullScreenActivity;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import com.expedia.bookings.utils.intent.EGIntentFactoryImpl;
import com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity;
import com.expedia.communications.activity.ConversationActivity;
import com.expedia.profile.activity.ProfileActivity;
import com.expedia.profile.activity.ProfileMainActivity;
import com.expedia.profile.communicationpref.CommunicationPrefBaseActivity;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseActivity;
import com.expedia.profile.legal.LegalActivity;
import com.expedia.profile.profilebase.ProfileBasePageActivity;
import com.expedia.profile.rewards.RewardsBasePageActivity;
import com.expedia.profile.settings.SettingsActivity;
import com.google.gson.C19427e;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: LaunchInjectingLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LaunchInjectingLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "tripComponent", "Lcom/expedia/bookings/dagger/TripComponent;", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;Lcom/expedia/bookings/dagger/TripComponent;)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "createLaunchComponent", "Lcom/expedia/bookings/dagger/LaunchComponent;", "buildDeepLinkRouterComponent", "Lcom/expedia/bookings/dagger/DeepLinkRouterComponent;", "Landroidx/appcompat/app/AppCompatActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchInjectingLifecycleCallbacks extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    @NotNull
    private final TripComponent tripComponent;

    public LaunchInjectingLifecycleCallbacks(@NotNull AppComponent appComponent, @NotNull TripComponent tripComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        Intrinsics.checkNotNullParameter(tripComponent, "tripComponent");
        this.appComponent = appComponent;
        this.tripComponent = tripComponent;
    }

    private final DeepLinkRouterComponent buildDeepLinkRouterComponent(AppCompatActivity activity) {
        return this.appComponent.provideDeepLinkRouterComponentFactory().create(activity, activity);
    }

    private final LaunchComponent createLaunchComponent() {
        return this.appComponent.provideLaunchComponentFactory().create();
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MFADialogActivity) {
            MFADialogActivity mFADialogActivity = (MFADialogActivity) activity;
            StringSource stringSource = this.appComponent.stringSource();
            Intrinsics.checkNotNullExpressionValue(stringSource, "stringSource(...)");
            CompositeDisposableProvider compositeDisposableProvider = this.appComponent.compositeDisposableProvider();
            Intrinsics.checkNotNullExpressionValue(compositeDisposableProvider, "compositeDisposableProvider(...)");
            C19427e c19427eGson = this.appComponent.gson();
            Intrinsics.checkNotNullExpressionValue(c19427eGson, "gson(...)");
            AccountService accountService = this.appComponent.accountService();
            Intrinsics.checkNotNullExpressionValue(accountService, "accountService(...)");
            EGIntentFactoryImpl eGIntentFactoryImpl = new EGIntentFactoryImpl();
            WeakReference weakReference = new WeakReference(mFADialogActivity.getSupportFragmentManager());
            UDSDialogHelper udsDialogHelper = this.appComponent.udsDialogHelper();
            Intrinsics.checkNotNullExpressionValue(udsDialogHelper, "udsDialogHelper(...)");
            DialogLauncher dialogLauncher = new DialogLauncher(weakReference, udsDialogHelper);
            SystemEventLogger systemEventLogger = this.appComponent.systemEventLogger();
            Intrinsics.checkNotNullExpressionValue(systemEventLogger, "systemEventLogger(...)");
            SignInTracking signInTrackingProvideSignInTracking = this.appComponent.provideSignInTracking();
            Intrinsics.checkNotNullExpressionValue(signInTrackingProvideSignInTracking, "provideSignInTracking(...)");
            mFADialogActivity.setViewModel(new MFADialogViewModel(stringSource, compositeDisposableProvider, c19427eGson, accountService, eGIntentFactoryImpl, dialogLauncher, systemEventLogger, signInTrackingProvideSignInTracking));
            return;
        }
        if (activity instanceof PhoneLaunchActivity) {
            LaunchComponent launchComponentCreateLaunchComponent = createLaunchComponent();
            PhoneLaunchActivity phoneLaunchActivity = (PhoneLaunchActivity) activity;
            phoneLaunchActivity.getSupportFragmentManager().m18183q1(launchComponentCreateLaunchComponent.launchActivityFragmentInjectingCallbacks(), true);
            phoneLaunchActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent, this.appComponent), true);
            phoneLaunchActivity.getSupportFragmentManager().m18183q1(new ShoppingPathFragmentsLifecycleCallbacks(this.appComponent.shoppingPathComponent().create()), true);
            ProductFlavourUserConfig productFlavourUserConfig = this.appComponent.productFlavourUserConfig();
            AccountService accountService2 = this.appComponent.accountService();
            Intrinsics.checkNotNullExpressionValue(accountService2, "accountService(...)");
            FragmentManager.AbstractC3984l rewardFragmentCallBacks = productFlavourUserConfig.getRewardFragmentCallBacks(accountService2);
            if (rewardFragmentCallBacks != null) {
                phoneLaunchActivity.getSupportFragmentManager().m18183q1(rewardFragmentCallBacks, true);
                return;
            }
            return;
        }
        if (activity instanceof StoriesActivity) {
            StoriesComponent.Factory storiesFactory = createLaunchComponent().getStoriesFactory();
            StoriesActivity storiesActivity = (StoriesActivity) activity;
            String stringExtra = storiesActivity.getIntent().getStringExtra(StoriesActivity.VIDEO_ID);
            storiesFactory.create(stringExtra != null ? stringExtra : "0", storiesActivity.getIntent().getBooleanExtra(StoriesActivity.IS_WATCH_ALL, false)).inject(storiesActivity);
            return;
        }
        if (activity instanceof TravelStoryFullScreenActivity) {
            TravelStoriesComponent.Factory travelStoriesFullScreenFactory = createLaunchComponent().getTravelStoriesFullScreenFactory();
            TravelStoryFullScreenActivity travelStoryFullScreenActivity = (TravelStoryFullScreenActivity) activity;
            String stringExtra2 = travelStoryFullScreenActivity.getIntent().getStringExtra(StoriesActivity.VIDEO_ID);
            travelStoriesFullScreenFactory.create(stringExtra2 != null ? stringExtra2 : "0", travelStoryFullScreenActivity.getIntent().getBooleanExtra(StoriesActivity.IS_WATCH_ALL, false)).inject(travelStoryFullScreenActivity);
            return;
        }
        if (activity instanceof RouterActivity) {
            RouterActivityComponent routerActivityComponentCreate = this.appComponent.routerComponentFactory().create((FragmentActivity) activity);
            RouterActivity routerActivity = (RouterActivity) activity;
            routerActivityComponentCreate.inject(routerActivity);
            routerActivity.tripsSyncOnLaunchListener = this.tripComponent.tripsSyncOnLaunchListener();
            return;
        }
        if (activity instanceof GdprPrivacySettingsActivity) {
            this.appComponent.inject((GdprPrivacySettingsActivity) activity);
            return;
        }
        if (activity instanceof DeepLinkRouterActivity) {
            buildDeepLinkRouterComponent((AppCompatActivity) activity).inject((DeepLinkRouterActivity) activity);
            return;
        }
        if (activity instanceof AccountLibActivity) {
            AccountLibActivity accountLibActivity = (AccountLibActivity) activity;
            this.appComponent.inject(accountLibActivity);
            accountLibActivity.itinPageUsableTracking = this.tripComponent.itinPageUsableTracking();
            InterfaceC83974a<AccountLibActivityViewModel> interfaceC83974aAccountLibActivityViewModelProvider = this.appComponent.accountLibActivityViewModelProvider();
            Intrinsics.checkNotNullExpressionValue(interfaceC83974aAccountLibActivityViewModelProvider, "accountLibActivityViewModelProvider(...)");
            accountLibActivity.setViewModel((AccountLibActivityViewModel) this.appComponent.viewModelFactory().newViewModel((FragmentActivity) activity, (InterfaceC83974a) interfaceC83974aAccountLibActivityViewModelProvider));
            accountLibActivity.setOneTapBottomSheetLauncher(new OneTapBottomSheetLauncherImpl((AppCompatActivity) activity));
            return;
        }
        if (activity instanceof MerchandisingOffersActivity) {
            createLaunchComponent().inject((MerchandisingOffersActivity) activity);
            return;
        }
        if (activity instanceof CommunicationCenterMessageDetailsActivity) {
            createLaunchComponent().inject((CommunicationCenterMessageDetailsActivity) activity);
            return;
        }
        if (activity instanceof DeepLinkWebViewActivity) {
            buildDeepLinkRouterComponent((AppCompatActivity) activity).inject((DeepLinkWebViewActivity) activity);
            return;
        }
        if (activity instanceof InviteFriendActivity) {
            InviteFriendActivity inviteFriendActivity = (InviteFriendActivity) activity;
            this.appComponent.inject(inviteFriendActivity);
            InterfaceC83974a<InviteFriendViewModel> interfaceC83974aInviteFriendViewModel = this.appComponent.inviteFriendViewModel();
            Intrinsics.checkNotNullExpressionValue(interfaceC83974aInviteFriendViewModel, "inviteFriendViewModel(...)");
            Object objNewViewModel = this.appComponent.viewModelFactory().newViewModel((FragmentActivity) activity, (InterfaceC83974a<Object>) interfaceC83974aInviteFriendViewModel);
            Intrinsics.checkNotNullExpressionValue(objNewViewModel, "newViewModel(...)");
            inviteFriendActivity.setViewModel((InviteFriendViewModel) objNewViewModel);
            return;
        }
        if (activity instanceof ShortJourneyActivity) {
            this.appComponent.inject((ShortJourneyActivity) activity);
            return;
        }
        if (activity instanceof IncentivesActivity) {
            this.appComponent.inject((IncentivesActivity) activity);
            return;
        }
        if (activity instanceof ProfileActivity) {
            ProfileComponentResolver profileComponentResolver = this.appComponent.profileSDUIActivityComponentFactory().create((AppCompatActivity) activity).profileComponentResolver();
            ProfileActivity profileActivity = (ProfileActivity) activity;
            Intent intent = profileActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            ProfileComponent profileComponentResolve = profileComponentResolver.resolve(intent);
            profileActivity.getSupportFragmentManager().m18183q1(new ProfileInjectingFragmentLifeCycle(profileComponentResolve), true);
            profileComponentResolve.inject(profileActivity);
            return;
        }
        if (activity instanceof ProfileMainActivity) {
            ProfileSDUIActivityComponent profileSDUIActivityComponentCreate = this.appComponent.profileSDUIActivityComponentFactory().create((AppCompatActivity) activity);
            ProfileMainActivity profileMainActivity = (ProfileMainActivity) activity;
            profileSDUIActivityComponentCreate.inject(profileMainActivity);
            profileMainActivity.getSupportFragmentManager().m18183q1(profileSDUIActivityComponentCreate.fragmentLifecycleCallbacks(), true);
            return;
        }
        if (activity instanceof TripsModalActivity) {
            LaunchComponent launchComponentCreateLaunchComponent2 = createLaunchComponent();
            TripsModalActivity tripsModalActivity = (TripsModalActivity) activity;
            launchComponentCreateLaunchComponent2.inject(tripsModalActivity);
            tripsModalActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent2, this.appComponent), true);
            return;
        }
        if (activity instanceof ProfileBasePageActivity) {
            ((ProfileBasePageActivity) activity).getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(createLaunchComponent(), this.appComponent), true);
            return;
        }
        if (activity instanceof SettingsActivity) {
            LaunchComponent launchComponentCreateLaunchComponent3 = createLaunchComponent();
            SettingsActivity settingsActivity = (SettingsActivity) activity;
            this.appComponent.settingBaseComponentFactory().create().inject(settingsActivity);
            settingsActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent3, this.appComponent), true);
            return;
        }
        if (activity instanceof RewardsBasePageActivity) {
            ((RewardsBasePageActivity) activity).getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(createLaunchComponent(), this.appComponent), true);
            return;
        }
        if (activity instanceof CommunicationPrefBaseActivity) {
            LaunchComponent launchComponentCreateLaunchComponent4 = createLaunchComponent();
            CommunicationPrefBaseActivity communicationPrefBaseActivity = (CommunicationPrefBaseActivity) activity;
            this.appComponent.communicationPrefsComponentFactory().create().inject(communicationPrefBaseActivity);
            communicationPrefBaseActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent4, this.appComponent), true);
            return;
        }
        if (activity instanceof HelpFeedbackBaseActivity) {
            LaunchComponent launchComponentCreateLaunchComponent5 = createLaunchComponent();
            HelpFeedbackBaseActivity helpFeedbackBaseActivity = (HelpFeedbackBaseActivity) activity;
            this.appComponent.helpFeedbackComponentFactory().create().inject(helpFeedbackBaseActivity);
            helpFeedbackBaseActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent5, this.appComponent), true);
            return;
        }
        if (activity instanceof LegalActivity) {
            LaunchComponent launchComponentCreateLaunchComponent6 = createLaunchComponent();
            LegalActivity legalActivity = (LegalActivity) activity;
            this.appComponent.legalComponentFactory().create().inject(legalActivity);
            legalActivity.getSupportFragmentManager().m18183q1(new LaunchFragmentsLifecycleCallbacks(launchComponentCreateLaunchComponent6, this.appComponent), true);
            return;
        }
        if (activity instanceof TravelTriviaActivity) {
            this.appComponent.provideEngagementComponentFactory().create().inject((TravelTriviaActivity) activity);
        } else if (activity instanceof ConversationActivity) {
            createLaunchComponent().inject((ConversationActivity) activity);
        } else if (activity instanceof FlightDelayBenefitActivity) {
            this.appComponent.inject((FlightDelayBenefitActivity) activity);
        }
    }
}
