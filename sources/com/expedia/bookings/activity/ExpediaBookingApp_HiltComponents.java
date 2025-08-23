package com.expedia.bookings.activity;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.C4135s0;
import ch3.InterfaceC8203c;
import com.expedia.bookings.account.AccountSyncService_GeneratedInjector;
import com.expedia.bookings.affiliate.AffiliateActivity_GeneratedInjector;
import com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity_GeneratedInjector;
import com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity_GeneratedInjector;
import com.expedia.bookings.affiliate.managecollection.CollectionListActivity_GeneratedInjector;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.captcha.CaptchaWebViewActivity_GeneratedInjector;
import com.expedia.bookings.car.activity.CarSearchActivity_GeneratedInjector;
import com.expedia.bookings.car.activity.CarWebViewActivity_GeneratedInjector;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewActivity_GeneratedInjector;
import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity_GeneratedInjector;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.engagement.google.GoogleEngageBroadcastReceiver_GeneratedInjector;
import com.expedia.bookings.launch.PhoneLaunchActivity_GeneratedInjector;
import com.expedia.bookings.launch.PhoneLaunchFragment_GeneratedInjector;
import com.expedia.bookings.launch.referral.landing.LandingFriendActivity_GeneratedInjector;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerActivity_GeneratedInjector;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity_GeneratedInjector;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2_GeneratedInjector;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity_GeneratedInjector;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingActivity_GeneratedInjector;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity_GeneratedInjector;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.InterfaceC11994xe452196c;
import com.expedia.bookings.nextclick.NextClickExperienceActivity_GeneratedInjector;
import com.expedia.bookings.notification.FCMListenerService;
import com.expedia.bookings.privacy.gdpr.consent.activity.TcfActivity_GeneratedInjector;
import com.expedia.bookings.sdui.TripsModalActivity_GeneratedInjector;
import com.expedia.bookings.shaketoreport.view.ShakeToReportActivity_GeneratedInjector;
import com.expedia.bookings.shoppingpath.ShoppingPathActivity_GeneratedInjector;
import com.expedia.bookings.tripplanning.TripPlanningFoldersActivity_GeneratedInjector;
import com.expedia.bookings.trustwidget.EfrBroadcastReceiver_GeneratedInjector;
import com.expedia.bookings.vac.TripCollaborationActivity_GeneratedInjector;
import com.expedia.bookings.vac.VacActivity_GeneratedInjector;
import com.expedia.bookingservicing.BookingServicingActivity_GeneratedInjector;
import com.expedia.cars.shared.CarResultsActivity_GeneratedInjector;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity_GeneratedInjector;
import com.expedia.dealdiscovery.presentation.DealDiscoveryActivity_GeneratedInjector;
import com.expedia.destination.DestinationActivity_GeneratedInjector;
import com.expedia.flights.searchresults.presentation.TestActivity_GeneratedInjector;
import com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity_GeneratedInjector;
import com.expedia.p125lx.infosite.view.LXInfositeActivity_GeneratedInjector;
import com.expedia.p125lx.infosite.view.LXInfositeContentWidget_GeneratedInjector;
import com.expedia.p125lx.infosite.view.NewLXInfositeActivity_GeneratedInjector;
import com.expedia.profile.account.SignInActivity_GeneratedInjector;
import com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity_GeneratedInjector;
import com.expedia.profile.avatar.AvatarActivity_GeneratedInjector;
import com.expedia.profile.communicationpref.CommunicationPrefBaseActivity_GeneratedInjector;
import com.expedia.profile.rewards.RewardsBasePageActivity_GeneratedInjector;
import com.expedia.profile.rewards.RewardsFragment_GeneratedInjector;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity_GeneratedInjector;
import com.expedia.travellerwallet.activity.TravellerWalletBaseActivity_GeneratedInjector;
import com.expedia.travellerwallet.fragment.WalletLandingFragment_GeneratedInjector;
import com.expedia.trips.template.TripsTemplateViewFragment_GeneratedInjector;
import com.experiences.merchandising.p151ui.MerchandisingActivity;
import com.experiences.searchentry.containers.searchform.p152ui.SearchFormsActivity;
import com.identity.presentation.LoginContainerActivity;
import com.p063eg.checkout.presentation.CheckoutActivity;
import com.p063eg.checkout.presentation.InterfaceC8942r;
import com.p063eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity;
import com.p063eg.checkout.presentation.webview.CheckoutWebViewFragment;
import com.p063eg.shareduicomponents.share.sheet.p067ui.TrackSelectionBroadcastReceiver;
import java.util.Map;
import java.util.Set;
import lh3.C44022e;
import lh3.InterfaceC44024g;
import mq3.InterfaceC53087a;
import or3.InterfaceC58285a;
import or3.InterfaceC58289e;
import ph3.InterfaceC60079h;
import pr3.InterfaceC60906a;
import pr3.InterfaceC60907b;
import pr3.InterfaceC60908c;
import pr3.InterfaceC60909d;
import pr3.InterfaceC60910e;
import pr3.InterfaceC60911f;
import pr3.InterfaceC60912g;
import qr3.C62981a;
import rq2.InterfaceC65890q;
import sr3.InterfaceC69639a;
import sr3.InterfaceC69640b;
import sr3.InterfaceC69641c;
import sr3.InterfaceC69642d;
import sr3.InterfaceC69643e;
import sr3.InterfaceC69644f;
import sr3.InterfaceC69645g;
import tr3.C74081a;
import tr3.C74083c;
import tr3.InterfaceC74085e;
import uk0.InterfaceC75875l;
import ur3.C76314a;
import ur3.C76315b;
import ur3.C76320g;
import ur3.C76321h;
import ur3.C76322i;
import ur3.C76323j;
import xk0.InterfaceC83131e;
import xr3.InterfaceC83892a;

/* loaded from: classes3.dex */
public final class ExpediaBookingApp_HiltComponents {

    @ActivityScope
    public static abstract class ActivityC implements InterfaceC8942r, InterfaceC75875l, ChatBotWebViewActivity_GeneratedInjector, ForceUpgradeActivity_GeneratedInjector, TravelerChatActivity_GeneratedInjector, UniversalLoginActivity_GeneratedInjector, AffiliateActivity_GeneratedInjector, AffiliateShopActivity_GeneratedInjector, CollectionDetailActivity_GeneratedInjector, CollectionListActivity_GeneratedInjector, CaptchaWebViewActivity_GeneratedInjector, CarSearchActivity_GeneratedInjector, CarWebViewActivity_GeneratedInjector, CreditCardApplicationWebViewActivity_GeneratedInjector, CreditCardPillarPageActivity_GeneratedInjector, PhoneLaunchActivity_GeneratedInjector, LandingFriendActivity_GeneratedInjector, NonDismissibleBannerActivity_GeneratedInjector, OneIdentityAccountMergeActivity_GeneratedInjector, PreSignInActivityV2_GeneratedInjector, UniversalContextualOnboardingScreenActivity_GeneratedInjector, UniversalOnboardingActivity_GeneratedInjector, UniversalOnboardingWelcomeScreenActivity_GeneratedInjector, NextClickExperienceActivity_GeneratedInjector, TcfActivity_GeneratedInjector, TripsModalActivity_GeneratedInjector, ShakeToReportActivity_GeneratedInjector, ShoppingPathActivity_GeneratedInjector, TripPlanningFoldersActivity_GeneratedInjector, TripCollaborationActivity_GeneratedInjector, VacActivity_GeneratedInjector, BookingServicingActivity_GeneratedInjector, CarResultsActivity_GeneratedInjector, CreditCardApplicationActivity_GeneratedInjector, DealDiscoveryActivity_GeneratedInjector, DestinationActivity_GeneratedInjector, TestActivity_GeneratedInjector, InsurtechPostPurchaseActivity_GeneratedInjector, LXInfositeActivity_GeneratedInjector, NewLXInfositeActivity_GeneratedInjector, SignInActivity_GeneratedInjector, AffiliatesAccountDashboardActivity_GeneratedInjector, AvatarActivity_GeneratedInjector, CommunicationPrefBaseActivity_GeneratedInjector, RewardsBasePageActivity_GeneratedInjector, ShoppingNavigationActivity_GeneratedInjector, TravellerWalletBaseActivity_GeneratedInjector, InterfaceC8203c, InterfaceC60079h, InterfaceC53087a, InterfaceC60906a, C74081a.a, InterfaceC74085e, C76320g.a, C76323j.b, InterfaceC83892a {

        public interface Builder extends InterfaceC69639a {
            @Override // sr3.InterfaceC69639a
            /* synthetic */ InterfaceC69639a activity(Activity activity);

            @Override // sr3.InterfaceC69639a
            /* synthetic */ InterfaceC60906a build();
        }

        public abstract /* synthetic */ InterfaceC69641c fragmentComponentBuilder();

        public abstract /* synthetic */ C74081a.c getHiltInternalFactoryFactory();

        public abstract /* synthetic */ InterfaceC69644f getViewModelComponentBuilder();

        public abstract /* synthetic */ Map getViewModelKeys();

        @Override // com.p063eg.checkout.presentation.InterfaceC8942r
        public abstract /* synthetic */ void injectCheckoutActivity(CheckoutActivity checkoutActivity);

        public abstract /* synthetic */ void injectConfirmationScreenPreviewActivity(ConfirmationScreenPreviewActivity confirmationScreenPreviewActivity);

        public abstract /* synthetic */ void injectLoginContainerActivity(LoginContainerActivity loginContainerActivity);

        public abstract /* synthetic */ void injectMerchandisingActivity(MerchandisingActivity merchandisingActivity);

        public abstract /* synthetic */ void injectSearchFormsActivity(SearchFormsActivity searchFormsActivity);

        public abstract /* synthetic */ InterfaceC69643e viewComponentBuilder();
    }

    public interface ActivityCBuilderModule {
        InterfaceC69639a bind(ActivityC.Builder builder);
    }

    public static abstract class ActivityRetainedC implements InterfaceC60907b, C76314a.a, C76315b.d, InterfaceC83892a {

        public interface Builder extends InterfaceC69640b {
            @Override // sr3.InterfaceC69640b
            /* synthetic */ InterfaceC60907b build();

            @Override // sr3.InterfaceC69640b
            /* synthetic */ InterfaceC69640b savedStateHandleHolder(C76321h c76321h);
        }

        public abstract /* synthetic */ InterfaceC69639a activityComponentBuilder();

        public abstract /* synthetic */ InterfaceC58285a getActivityRetainedLifecycle();
    }

    public interface ActivityRetainedCBuilderModule {
        InterfaceC69640b bind(ActivityRetainedC.Builder builder);
    }

    public static abstract class FragmentC implements InterfaceC83131e, PhoneLaunchFragment_GeneratedInjector, RewardsFragment_GeneratedInjector, WalletLandingFragment_GeneratedInjector, TripsTemplateViewFragment_GeneratedInjector, InterfaceC44024g, InterfaceC60908c, C74081a.b, C76323j.c, InterfaceC83892a {

        public interface Builder extends InterfaceC69641c {
            @Override // sr3.InterfaceC69641c
            /* synthetic */ InterfaceC60908c build();

            @Override // sr3.InterfaceC69641c
            /* synthetic */ InterfaceC69641c fragment(Fragment fragment);
        }

        public abstract /* synthetic */ C74081a.c getHiltInternalFactoryFactory();

        @Override // xk0.InterfaceC83131e
        public abstract /* synthetic */ void injectCheckoutWebViewFragment(CheckoutWebViewFragment checkoutWebViewFragment);

        public abstract /* synthetic */ void injectProductSelectorFragment(C44022e c44022e);

        public abstract /* synthetic */ InterfaceC69645g viewWithFragmentComponentBuilder();
    }

    public interface FragmentCBuilderModule {
        InterfaceC69641c bind(FragmentC.Builder builder);
    }

    public static abstract class ServiceC implements AccountSyncService_GeneratedInjector, InterfaceC60909d, InterfaceC83892a {

        public interface Builder extends InterfaceC69642d {
            @Override // sr3.InterfaceC69642d
            /* synthetic */ InterfaceC60909d build();

            @Override // sr3.InterfaceC69642d
            /* synthetic */ InterfaceC69642d service(Service service);
        }
    }

    public interface ServiceCBuilderModule {
        InterfaceC69642d bind(ServiceC.Builder builder);
    }

    public static abstract class SingletonC implements InterfaceC65890q, ExpediaBookingApp_GeneratedInjector, AppComponent, GoogleEngageBroadcastReceiver_GeneratedInjector, InterfaceC11994xe452196c, FCMListenerService.FirebaseMessagingServiceInterface, EfrBroadcastReceiver_GeneratedInjector, C62981a.a, C76315b.b, C76322i.a, InterfaceC83892a {
        public abstract /* synthetic */ Set getDisableFragmentGetContextFix();

        @Override // rq2.InterfaceC65890q
        public abstract /* synthetic */ void injectTrackSelectionBroadcastReceiver(TrackSelectionBroadcastReceiver trackSelectionBroadcastReceiver);

        public abstract /* synthetic */ InterfaceC69640b retainedComponentBuilder();

        public abstract /* synthetic */ InterfaceC69642d serviceComponentBuilder();
    }

    public static abstract class ViewC implements LXInfositeContentWidget_GeneratedInjector, InterfaceC60910e, InterfaceC83892a {

        public interface Builder extends InterfaceC69643e {
            @Override // sr3.InterfaceC69643e
            /* synthetic */ InterfaceC60910e build();

            @Override // sr3.InterfaceC69643e
            /* synthetic */ InterfaceC69643e view(View view);
        }
    }

    public interface ViewCBuilderModule {
        InterfaceC69643e bind(ViewC.Builder builder);
    }

    public static abstract class ViewModelC implements InterfaceC60911f, C74083c.d, InterfaceC83892a {

        public interface Builder extends InterfaceC69644f {
            @Override // sr3.InterfaceC69644f
            /* synthetic */ InterfaceC60911f build();

            @Override // sr3.InterfaceC69644f
            /* synthetic */ InterfaceC69644f savedStateHandle(C4135s0 c4135s0);

            @Override // sr3.InterfaceC69644f
            /* synthetic */ InterfaceC69644f viewModelLifecycle(InterfaceC58289e interfaceC58289e);
        }

        public abstract /* synthetic */ Map getHiltViewModelAssistedMap();

        public abstract /* synthetic */ Map getHiltViewModelMap();
    }

    public interface ViewModelCBuilderModule {
        InterfaceC69644f bind(ViewModelC.Builder builder);
    }

    public static abstract class ViewWithFragmentC implements InterfaceC60912g, InterfaceC83892a {

        public interface Builder extends InterfaceC69645g {
            @Override // sr3.InterfaceC69645g
            /* synthetic */ InterfaceC60912g build();

            @Override // sr3.InterfaceC69645g
            /* synthetic */ InterfaceC69645g view(View view);
        }
    }

    public interface ViewWithFragmentCBuilderModule {
        InterfaceC69645g bind(ViewWithFragmentC.Builder builder);
    }

    private ExpediaBookingApp_HiltComponents() {
    }
}
