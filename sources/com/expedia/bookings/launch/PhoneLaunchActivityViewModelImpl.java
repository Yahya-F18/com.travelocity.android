package com.expedia.bookings.launch;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.service.notification.StatusBarNotification;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import androidx.work.AbstractC4905h0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.analytics.tracking.PushNotificationsTracking;
import com.expedia.bookings.affiliate.AffiliateActivity;
import com.expedia.bookings.affiliate.AffiliateConstantKt;
import com.expedia.bookings.affiliate.AffiliateUserState;
import com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepo;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.navigation.ProfileAction;
import com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.apollographql.AndroidClickToClaimToastQuery;
import com.expedia.bookings.appupdate.AppUpdater;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.AffiliateDeepLink;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.itin.utils.UserReviewDialogHelper;
import com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder;
import com.expedia.bookings.launch.geosoftprompt.GeoSoftPromptFlags;
import com.expedia.bookings.launch.launchcompose.HomeScreenTabListener;
import com.expedia.bookings.launch.p080vm.LaunchDiscoverTabViewModel;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory;
import com.expedia.bookings.launch.page.HomeScreenPage;
import com.expedia.bookings.launch.page.HomeScreenTabbedPage;
import com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider;
import com.expedia.bookings.launch.performacentti.HomeKeyComponents;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView;
import com.expedia.bookings.launch.widget.LaunchDiscoverTabView;
import com.expedia.bookings.launch.widget.LaunchTabView;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingFromLaunchScreen;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepo;
import com.expedia.bookings.services.repo.EGResultRepo;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.ActivityTelemetryEvent;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.work.PeriodicWorkRequestBuilderProvider;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterChannel;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.rum.listener.AppStartupListener;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import e12.SDUIAppUpgradeData;
import fw3.C28469j;
import java.util.List;
import java.util.Locale;
import kotlin.AffiliatesClientContextInputConfig;
import kotlin.C36771f4;
import kotlin.C36823j8;
import kotlin.C53473n2;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.AffiliatesPartnerContextInput;
import md0.qo3;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p412ln.TravelShopCollectionsQuery;
import sg3.C68684c;
import tj0.EnumC72665t;
import tj0.InterfaceC72640c0;
import tj0.SingleAction;
import tj0.ViewInit;
import tj0.ViewUnload;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: PhoneLaunchActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005Bï\u0003\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u0010/\u001a\u00020\u0004\u0012\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200¢\u0006\u0002\b3\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\b\b\u0001\u0010@\u001a\u00020?\u0012\b\b\u0001\u0010A\u001a\u00020?\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010P\u001a\u00020+\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u0010V\u001a\u00020U\u0012\u0006\u0010W\u001a\u00020\u0005\u0012\u0006\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010]\u001a\u00020\\\u0012\u0006\u0010_\u001a\u00020^\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010c\u001a\u00020b\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010g\u001a\u00020f\u0012\u0017\u0010k\u001a\u0013\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020j0h¢\u0006\u0002\b3\u0012\u0006\u0010m\u001a\u00020l\u0012\u0006\u0010o\u001a\u00020n\u0012\u0006\u0010q\u001a\u00020p\u0012\u0006\u0010s\u001a\u00020r\u0012\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bv\u0010wJ#\u0010|\u001a\u00020z2\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020z0xH\u0002¢\u0006\u0004\b|\u0010}J\u0018\u0010\u007f\u001a\u00020z2\u0006\u0010~\u001a\u000201H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0012\u0010\u0083\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0012\u0010\u0084\u0001\u001a\u000202H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0012\u0010\u0086\u0001\u001a\u000202H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J\u001c\u0010\u0089\u0001\u001a\u00020z2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J'\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0012\u0010\u0092\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0082\u0001J\u001b\u0010\u0094\u0001\u001a\u0002022\u0007\u0010\u0093\u0001\u001a\u000202H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0012\u0010\u0096\u0001\u001a\u000202H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0085\u0001J\u0012\u0010\u0097\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0082\u0001J\u0012\u0010\u0098\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0082\u0001J\u0012\u0010\u0099\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u0082\u0001J\u0012\u0010\u009a\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u0082\u0001J\u0012\u0010\u009b\u0001\u001a\u000202H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u0085\u0001J\"\u0010\u009e\u0001\u001a\u00020z2\u000e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020z0\u009c\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010¡\u0001\u001a\u00020z2\t\u0010 \u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b¡\u0001\u0010\u0080\u0001J\u001b\u0010£\u0001\u001a\u00020z2\u0007\u0010¢\u0001\u001a\u000201H\u0016¢\u0006\u0006\b£\u0001\u0010\u0080\u0001J\u0012\u0010¤\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b¤\u0001\u0010\u0082\u0001J'\u0010¨\u0001\u001a\u00020z2\u0007\u0010¥\u0001\u001a\u0002022\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J#\u0010\u00ad\u0001\u001a\u00020z2\u000f\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010ª\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J#\u0010¯\u0001\u001a\u00020z2\u000f\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010ª\u0001H\u0016¢\u0006\u0006\b¯\u0001\u0010®\u0001J\u001c\u0010²\u0001\u001a\u00020z2\b\u0010±\u0001\u001a\u00030°\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0012\u0010´\u0001\u001a\u000202H\u0016¢\u0006\u0006\b´\u0001\u0010\u0085\u0001J\u0012\u0010µ\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bµ\u0001\u0010\u0082\u0001J%\u0010¶\u0001\u001a\u00020z2\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020z0xH\u0016¢\u0006\u0005\b¶\u0001\u0010}J\u001b\u0010¸\u0001\u001a\u00020z2\u0007\u0010·\u0001\u001a\u000202H\u0016¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0012\u0010º\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bº\u0001\u0010\u0082\u0001J\u0012\u0010»\u0001\u001a\u00020zH\u0014¢\u0006\u0006\b»\u0001\u0010\u0082\u0001J\u0012\u0010¼\u0001\u001a\u000202H\u0016¢\u0006\u0006\b¼\u0001\u0010\u0085\u0001J\u0012\u0010½\u0001\u001a\u000202H\u0016¢\u0006\u0006\b½\u0001\u0010\u0085\u0001J\u0012\u0010¾\u0001\u001a\u000202H\u0016¢\u0006\u0006\b¾\u0001\u0010\u0085\u0001J\u0012\u0010¿\u0001\u001a\u000202H\u0016¢\u0006\u0006\b¿\u0001\u0010\u0085\u0001J\u0012\u0010À\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bÀ\u0001\u0010\u0082\u0001J\u0012\u0010Á\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bÁ\u0001\u0010\u0082\u0001J\u001a\u0010Â\u0001\u001a\u00020z2\u0006\u0010~\u001a\u000201H\u0016¢\u0006\u0006\bÂ\u0001\u0010\u0080\u0001J\u0012\u0010Ã\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bÃ\u0001\u0010\u0082\u0001J\u0012\u0010Ä\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÄ\u0001\u0010\u0085\u0001J\u0012\u0010Å\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÅ\u0001\u0010\u0085\u0001J\u0012\u0010Æ\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÆ\u0001\u0010\u0085\u0001J&\u0010È\u0001\u001a\u00020z2\u0013\u0010Ç\u0001\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020z0xH\u0016¢\u0006\u0005\bÈ\u0001\u0010}J\u0012\u0010É\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÉ\u0001\u0010\u0085\u0001J\u0012\u0010Ê\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÊ\u0001\u0010\u0085\u0001J\u0012\u0010Ë\u0001\u001a\u000202H\u0016¢\u0006\u0006\bË\u0001\u0010\u0085\u0001J\u0012\u0010Ì\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÌ\u0001\u0010\u0085\u0001J\u001b\u0010Î\u0001\u001a\u00020z2\u0007\u0010Í\u0001\u001a\u000201H\u0016¢\u0006\u0006\bÎ\u0001\u0010\u0080\u0001J\u0012\u0010Ï\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bÏ\u0001\u0010\u0082\u0001J\u0012\u0010Ð\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bÐ\u0001\u0010\u0082\u0001J\u001b\u0010Ò\u0001\u001a\u00020z2\u0007\u0010Ñ\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÒ\u0001\u0010¹\u0001J&\u0010Õ\u0001\u001a\u00020z2\b\u0010Ô\u0001\u001a\u00030Ó\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001c\u0010Ù\u0001\u001a\u00020z2\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0016¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0012\u0010Û\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÛ\u0001\u0010\u0085\u0001J\u0012\u0010Ü\u0001\u001a\u000202H\u0016¢\u0006\u0006\bÜ\u0001\u0010\u0085\u0001J\u001c\u0010Ý\u0001\u001a\u0002022\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0012\u0010ß\u0001\u001a\u000202H\u0016¢\u0006\u0006\bß\u0001\u0010\u0085\u0001J\u0012\u0010à\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bà\u0001\u0010\u0082\u0001J\u0012\u0010á\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bá\u0001\u0010\u0082\u0001J\u001b\u0010ã\u0001\u001a\u00020z2\u0007\u0010â\u0001\u001a\u000202H\u0016¢\u0006\u0006\bã\u0001\u0010¹\u0001J\u0012\u0010ä\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bä\u0001\u0010\u0082\u0001J\u0012\u0010å\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bå\u0001\u0010\u0082\u0001J\u0012\u0010æ\u0001\u001a\u000202H\u0016¢\u0006\u0006\bæ\u0001\u0010\u0085\u0001J\u0012\u0010ç\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bç\u0001\u0010\u0082\u0001J\u0019\u0010é\u0001\u001a\t\u0012\u0004\u0012\u0002020è\u0001H\u0016¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001c\u0010ë\u0001\u001a\u00020z2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001c\u0010í\u0001\u001a\u00020z2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\bí\u0001\u0010ì\u0001J\u001c\u0010î\u0001\u001a\u00020z2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\bî\u0001\u0010ì\u0001J\u001b\u0010ð\u0001\u001a\u00020z2\u0007\u0010ï\u0001\u001a\u00020yH\u0016¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u0012\u0010ò\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bò\u0001\u0010\u0082\u0001J\u0012\u0010ó\u0001\u001a\u00020+H\u0016¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u0012\u0010õ\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bõ\u0001\u0010\u0082\u0001J\u0012\u0010ö\u0001\u001a\u00020zH\u0016¢\u0006\u0006\bö\u0001\u0010\u0082\u0001J\u0012\u0010÷\u0001\u001a\u000202H\u0016¢\u0006\u0006\b÷\u0001\u0010\u0085\u0001J'\u0010û\u0001\u001a\u00020z2\b\u0010ø\u0001\u001a\u00030\u008b\u00012\b\u0010ú\u0001\u001a\u00030ù\u0001H\u0096\u0001¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u0013\u0010ý\u0001\u001a\u00020zH\u0096\u0001¢\u0006\u0006\bý\u0001\u0010\u0082\u0001J\u001e\u0010ÿ\u0001\u001a\u00020z2\t\u0010þ\u0001\u001a\u0004\u0018\u000101H\u0096\u0001¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0002R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0002R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0002R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0002R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0084\u0002R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0085\u0002R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0086\u0002R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0087\u0002R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0088\u0002R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0089\u0002R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000f\n\u0005\b\u001d\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010\u008d\u0002R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u008e\u0002R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010\u008f\u0002R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0090\u0002R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0091\u0002R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u0092\u0002R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010\u0093\u0002R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0094\u0002R&\u00104\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200¢\u0006\u0002\b38\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010\u0095\u0002R\u0015\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u0096\u0002R\u0015\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010\u0097\u0002R\u0015\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010\u0098\u0002R\u0015\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010\u0099\u0002R\u0015\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b@\u0010\u009a\u0002R\u0015\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u009a\u0002R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u009b\u0002R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010\u009c\u0002R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010\u009d\u0002R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u009e\u0002R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u009f\u0002R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010 \u0002R\u0015\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010¡\u0002R\u0015\u0010P\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0093\u0002R\u0015\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010¢\u0002R\u0015\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bT\u0010£\u0002R\u0015\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010¤\u0002R\u0015\u0010W\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010¥\u0002R\u0015\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010¦\u0002R\u0015\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010§\u0002R\u0015\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b]\u0010¨\u0002R\u0015\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010©\u0002R\u0015\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010ª\u0002R\u0015\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bc\u0010«\u0002R\u0015\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010¬\u0002R\u0015\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010\u00ad\u0002R&\u0010k\u001a\u0013\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020j0h¢\u0006\u0002\b38\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bk\u0010®\u0002R\u001d\u0010m\u001a\u00020l8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bm\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R\u0015\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bo\u0010²\u0002R\u0015\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bq\u0010³\u0002R\u0015\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010´\u0002R\u0015\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010µ\u0002R \u0010·\u0002\u001a\u00030¶\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002R.\u0010½\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0087\u00010¼\u00020»\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002R.\u0010Â\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Á\u00020¼\u00020»\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÂ\u0002\u0010¾\u0002\u001a\u0006\bÃ\u0002\u0010À\u0002R\u001e\u0010Å\u0002\u001a\t\u0012\u0004\u0012\u00020z0Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u0017\u0010¼\u0001\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010Ç\u0002R\u0017\u0010È\u0002\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010Ç\u0002R\u0017\u0010É\u0002\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0002\u0010Ç\u0002R!\u0010Ï\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0002\u0010Ì\u0002\u001a\u0006\bÍ\u0002\u0010Î\u0002R!\u0010Ò\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÐ\u0002\u0010Ì\u0002\u001a\u0006\bÑ\u0002\u0010Î\u0002R!\u0010Õ\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0002\u0010Ì\u0002\u001a\u0006\bÔ\u0002\u0010Î\u0002R!\u0010Ø\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0002\u0010Ì\u0002\u001a\u0006\b×\u0002\u0010Î\u0002R!\u0010Û\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0002\u0010Ì\u0002\u001a\u0006\bÚ\u0002\u0010Î\u0002R!\u0010Þ\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÜ\u0002\u0010Ì\u0002\u001a\u0006\bÝ\u0002\u0010Î\u0002R!\u0010á\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0002\u0010Ì\u0002\u001a\u0006\bà\u0002\u0010Î\u0002R\u001d\u0010ã\u0002\u001a\u00030â\u00028\u0006¢\u0006\u0010\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0006\bå\u0002\u0010æ\u0002R\u001e\u0010è\u0002\u001a\t\u0012\u0004\u0012\u0002010ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010é\u0002R\u001c\u0010ë\u0002\u001a\u0005\u0018\u00010ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0002\u0010ì\u0002R%\u0010î\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020z0¼\u00020í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0002R-\u0010ð\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020z0¼\u00020»\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bð\u0002\u0010¾\u0002\u001a\u0006\bñ\u0002\u0010À\u0002R%\u0010ò\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002010¼\u00020í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010ï\u0002R-\u0010ó\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002010¼\u00020»\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bó\u0002\u0010¾\u0002\u001a\u0006\bô\u0002\u0010À\u0002R(\u0010ö\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010õ\u00020¼\u00020í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0002\u0010ï\u0002R\u001e\u0010ø\u0002\u001a\t\u0012\u0004\u0012\u0002020÷\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0002\u0010ù\u0002R&\u0010ú\u0002\u001a\t\u0012\u0004\u0012\u0002020÷\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bú\u0002\u0010ù\u0002\u001a\u0006\bû\u0002\u0010ü\u0002R\u001e\u0010ý\u0002\u001a\t\u0012\u0004\u0012\u00020y0÷\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0002\u0010ù\u0002R&\u0010þ\u0002\u001a\t\u0012\u0004\u0012\u00020y0÷\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bþ\u0002\u0010ù\u0002\u001a\u0006\bÿ\u0002\u0010ü\u0002R\u001e\u0010\u0083\u0003\u001a\t\u0012\u0004\u0012\u00020z0\u0080\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0003\u0010\u0082\u0003R(\u0010\u0085\u0003\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010õ\u00020¼\u00020»\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0084\u0003\u0010À\u0002R\u001f\u0010\u0088\u0003\u001a\n\u0012\u0005\u0012\u00030\u0086\u00030è\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0087\u0003\u0010ê\u0001R\u001f\u0010\u008a\u0003\u001a\n\u0012\u0005\u0012\u00030\u0086\u00030\u0080\u00038\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0089\u0003\u0010\u0082\u0003R\u001f\u0010\u008c\u0003\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u0080\u00038\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008b\u0003\u0010\u0082\u0003R\u001f\u0010\u008e\u0003\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u0080\u00038\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008d\u0003\u0010\u0082\u0003R\u001e\u0010\u0090\u0003\u001a\t\u0012\u0004\u0012\u0002010\u0080\u00038\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008f\u0003\u0010\u0082\u0003R&\u0010\u0094\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0092\u00030\u0091\u00030è\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0093\u0003\u0010ê\u0001¨\u0006\u0095\u0003"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModelImpl;", "Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProvider;", "Lcom/expedia/bookings/affiliate/AffiliateUserState;", "Lcom/expedia/bookings/launch/LaunchTabViewBuilder;", "launchTabViewBuilder", "Lcom/expedia/bookings/itin/utils/UserReviewDialogHelper;", "userReviewDialogHelper", "Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;", "redirectNegativeFeedbackTracking", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;", "launchTabViewModelFactory", "Lcom/expedia/bookings/launch/LaunchTracking;", "launchTracking", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "uisPrimeFetcher", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "snackbarEventProducer", "Lcom/expedia/bookings/launch/launchcompose/HomeScreenTabListener;", "tabLayoutHomeProducer", "tabLayoutEventProducer", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "communicationCenterRepo", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communicationCenterBucketingUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "tripFolderOfflineDataSource", "Landroid/app/NotificationManager;", "notificationMngr", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "homeScreenTabbedPageProvider", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "dashboardRepo", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;", "profileNavigationEventProducer", "Lcom/expedia/bookings/appupdate/AppUpdater;", "appUpdater", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Lkotlin/coroutines/CoroutineContext;", "defaultCoroutineContext", "ioCoroutineContext", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "oneKeyC2CRepo", "Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "geoSoftPromptFlags", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "oneKeyOnboardingFlags", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckProvider", "Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "pushNotificationsTracking", "Ltj0/c0;", "rumTrackerProvider", "tnlTestEvaluator", "Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;", "homeKeyComponents", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "sfmcPushSource", "Lcom/expedia/communications/util/CommunicationCenterChannel;", "communicationCenterChannel", "affiliateUserState", "Landroidx/work/h0;", "workManager", "Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;", "periodicWorkRequestBuilderProvider", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "discoverTabAnimationStateHolder", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lsg3/c;", "refreshController", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lmd0/qo3;", "Lln/a$h;", "destinationCollectionsRepo", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "affiliateShopDeepLinkHandler", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "tripsOfflineUtil", "Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepo;", "affiliateRepo", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "appSessionStore", "<init>", "(Lcom/expedia/bookings/launch/LaunchTabViewBuilder;Lcom/expedia/bookings/itin/utils/UserReviewDialogHelper;Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;Lcom/expedia/bookings/launch/LaunchTracking;Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;Lcom/expedia/bookings/launch/launchcompose/HomeScreenTabListener;Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;Lcom/expedia/communications/inbox/CommunicationCenterRepo;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;Landroid/app/NotificationManager;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProvider;Lcom/expedia/bookings/services/repo/EGResultRepo;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;Lcom/expedia/bookings/appupdate/AppUpdater;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/analytics/tracking/PushNotificationsTracking;Ltj0/c0;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;Lcom/expedia/communications/util/CommunicationCenterChannel;Lcom/expedia/bookings/affiliate/AffiliateUserState;Landroidx/work/h0;Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;Lcom/expedia/analytics/tracking/GrowthTracking;Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lsg3/c;Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;Lcom/expedia/offline/util/OfflineNetworkUtil;Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepo;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;)V", "Lkotlin/Function1;", "", "", "counter", "handleCommunicationCenterExternalBadging", "(Lkotlin/jvm/functions/Function1;)V", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "proceedC2CSignedIn", "(Ljava/lang/String;)V", "startActivityTelemetry", "()V", "updateSharedPreferencesForShowingInAppReviewPrompt", "shouldDisplayShowPrompt", "()Z", "shouldShowVrbexProfile", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "handleTripsAction", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "item", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/launch/widget/LaunchTabView;", "getTabCustomViewByPosition", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Landroid/content/Context;)Lcom/expedia/bookings/launch/widget/LaunchTabView;", "startHomePerformanceTracker", "isAppLaunch", "shouldShowReviewDialog", "(Z)Z", "isInAppReviewFeatureOn", "trackRedirectNegativeFeedbackDialogImpression", "trackRedirectNegativeFeedbackNoClick", "trackRedirectNegativeFeedbackYesClick", "trackRedirectNegativeFeedbackInAppReviewImpression", "isRedirectNegativeFeedbackFeatureOn", "Lkotlin/Function0;", "launchUniversalOnboarding", "showOnboardingIfEligible", "(Lkotlin/jvm/functions/Function0;)V", "tripId", "navigateAfterItinConfirmation", "itinNumber", "navigateToTripsWithItinNumber", "getUserTraceId", "isLocationEnabled", "Landroid/location/Location;", "lastLocation", "trackLaunch", "(ZLandroid/location/Location;)V", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "launcher", "showAppUpdateDialogIfEligible", "(Lf/b;)V", "resumeAppUpdateIfInProgress", "Landroidx/activity/result/ActivityResult;", "result", "handleAppUpdateResult", "(Landroidx/activity/result/ActivityResult;)V", "shouldShowBlockingBanner", "fetchMessages", "handleNotificationInfo", "permissionGranted", "onLocationPermissionResponse", "(Z)V", "clearUnseenMessages", "onCleared", "userHasDeniedOrAllowedPushNotifications", "shouldRequestPushNotificationsPermissionFromSoftPrompt", "shouldRequestPushNotificationsPermissionFromSystemPrompt", "shouldDisplayBadgeNotification", "resetBadgeNotifications", "handleNotificationsClicked", "proceedC2CCode", "trackAppBadgeIndicator", "checkPostNotificationsPermission", "checkLocationPermission", "showSoftPrompt", "callBack", "showSoftPromptAfterOnboarding", "isGeoSoftPromptFeatureOn", "shouldShowWarmStartGeoLocation", "requestLocationAccess", "isPushPermissionSoftPromptFeatureOn", "trackingReferrerId", "trackPushPermissionEvent", "onAcceptPushNotificationsSoftPrompt", "onDeclinePushNotificationsSoftPrompt", "isEnabled", "reactToPushPermissionDecision", "Lcom/expedia/bookings/deeplink/AffiliateDeepLink;", "affiliateDeepLink", "saveAffiliateToken", "(Lcom/expedia/bookings/deeplink/AffiliateDeepLink;Landroid/content/Context;)V", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "deepLink", "handleCommunicationCenterDeepLink", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;)V", "isTripsMultiPaneSupportApplicable", "isTemplateTripListEnabled", "shouldHandleNotificationsClicked", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;)Z", "isAffiliateShopEGTnlEnabled", "trackInviteToYourTripError", "initializeTripsOfflineWorker", "isTokenPresent", "fetchAffiliateToken", "refreshDiscoverTab", "refreshTravelShopCollections", "isBottomNavComposeEnabled", "setDiscoverAnimationOnFinish", "Law3/s0;", "shouldDiscoverAnimationPlay", "()Law3/s0;", "setSelectedTab", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;)V", "setReselectTab", "setUnselectTab", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "setTabIndex", "(I)V", "stopAppStartupTracking", "provideTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "showRecommendedUpdateBanner", "onRecommendedUpdateBannerDismiss", "shouldPerformAccountRefresh", "bottomNavItem", "Lcom/expedia/bookings/launch/page/HomeScreenPage;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "updatePage", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Lcom/expedia/bookings/launch/page/HomeScreenPage;)V", "syncPages", "token", "updateAffiliateTokenState", "Lcom/expedia/bookings/launch/LaunchTabViewBuilder;", "Lcom/expedia/bookings/itin/utils/UserReviewDialogHelper;", "Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;", "Lcom/expedia/bookings/launch/LaunchTracking;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "Lcom/expedia/bookings/launch/launchcompose/HomeScreenTabListener;", "getTabLayoutHomeProducer", "()Lcom/expedia/bookings/launch/launchcompose/HomeScreenTabListener;", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "Landroid/app/NotificationManager;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/appupdate/AppUpdater;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "Ltj0/c0;", "Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "Lcom/expedia/communications/util/CommunicationCenterChannel;", "Lcom/expedia/bookings/affiliate/AffiliateUserState;", "Landroidx/work/h0;", "Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lsg3/c;", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "getAffiliateShopDeepLinkHandler", "()Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepo;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "telemetryEvent", "Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "getTelemetryEvent", "()Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "navigateToTripsTab", "Landroidx/lifecycle/e0;", "getNavigateToTripsTab", "()Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "navigateToProfileTab", "getNavigateToProfileTab", "Law3/d0;", "_goToItin", "Law3/d0;", "Ljava/lang/String;", "userHasSeenInAppReviewPromptKey", "lastInAppReviewPromptShownKey", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "launchShopTabViewModel$delegate", "Lkotlin/Lazy;", "getLaunchShopTabViewModel", "()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "launchShopTabViewModel", "launchSearchTabViewModel$delegate", "getLaunchSearchTabViewModel", "launchSearchTabViewModel", "launchTripsTabViewModel$delegate", "getLaunchTripsTabViewModel", "launchTripsTabViewModel", "launchTabAccountViewModel$delegate", "getLaunchTabAccountViewModel", "launchTabAccountViewModel", "launchInboxTabViewModel$delegate", "getLaunchInboxTabViewModel", "launchInboxTabViewModel", "launchTabCommunicationCenterViewModel$delegate", "getLaunchTabCommunicationCenterViewModel", "launchTabCommunicationCenterViewModel", "launchDiscoverTabViewModel$delegate", "getLaunchDiscoverTabViewModel", "launchDiscoverTabViewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Law3/e0;", "userId", "Law3/e0;", "Lxs3/c;", "c2cLoginDisposable", "Lxs3/c;", "Landroidx/lifecycle/j0;", "_goToSignIn", "Landroidx/lifecycle/j0;", "goToSignIn", "getGoToSignIn", "_showC2CToast", "showC2CToast", "getShowC2CToast", "Le12/d;", "_appUpgradeData", "Ln0/i1;", "_shouldShowBottomNav", "Ln0/i1;", "shouldShowBottomNav", "getShouldShowBottomNav", "()Ln0/i1;", "_viewPagerTabIndex", "viewPagerTabIndex", "getViewPagerTabIndex", "Law3/i0;", "getGoToItin", "()Law3/i0;", "goToItin", "getAppUpgradeData", "appUpgradeData", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "getSelectedTab", "selectedTab", "getOnTabSelected", "onTabSelected", "getOnTabUnselected", "onTabUnselected", "getOnTabReselected", "onTabReselected", "getShowSnackbar", "showSnackbar", "", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPage;", "getTabbedPages", "tabbedPages", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchActivityViewModelImpl extends PhoneLaunchActivityViewModel implements SnackbarEventProducer, TabLayoutEventProducer, HomeScreenTabbedPageProvider, AffiliateUserState {
    public static final int $stable = 8;
    private final /* synthetic */ TabLayoutEventProducer $$delegate_1;
    private final /* synthetic */ HomeScreenTabbedPageProvider $$delegate_2;

    @NotNull
    private final C4103j0<Event<SDUIAppUpgradeData>> _appUpgradeData;

    @NotNull
    private final InterfaceC5595d0<Unit> _goToItin;

    @NotNull
    private final C4103j0<Event<Unit>> _goToSignIn;

    @NotNull
    private final InterfaceC53449i1<Boolean> _shouldShowBottomNav;

    @NotNull
    private final C4103j0<Event<String>> _showC2CToast;

    @NotNull
    private final InterfaceC53449i1<Integer> _viewPagerTabIndex;

    @NotNull
    private final AffiliateRepo affiliateRepo;

    @NotNull
    private final AffiliateShopDeeplinkHandler affiliateShopDeepLinkHandler;

    @NotNull
    private final AffiliateUserState affiliateUserState;

    @NotNull
    private final AppUpgradeSessionStore appSessionStore;

    @NotNull
    private final AppUpdater appUpdater;

    @NotNull
    private final BrandNameProvider brandNameProvider;
    private InterfaceC83962c c2cLoginDisposable;

    @NotNull
    private final CommunicationCenterBucketingUtil communicationCenterBucketingUtil;

    @NotNull
    private final CommunicationCenterChannel communicationCenterChannel;

    @NotNull
    private final CommunicationCenterRepo communicationCenterRepo;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final EGResultRepo<String, Boolean> dashboardRepo;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final CoroutineContext defaultCoroutineContext;

    @NotNull
    private final RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationCollectionsRepo;

    @NotNull
    private final DiscoverTabAnimationStateHolder discoverTabAnimationStateHolder;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfig;

    @NotNull
    private final GeoSoftPromptFlags geoSoftPromptFlags;

    @NotNull
    private final AbstractC4088e0<Event<Unit>> goToSignIn;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final HomeKeyComponents homeKeyComponents;

    @NotNull
    private final CoroutineContext ioCoroutineContext;

    @NotNull
    private final String lastInAppReviewPromptShownKey;

    /* renamed from: launchDiscoverTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchDiscoverTabViewModel;

    /* renamed from: launchInboxTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchInboxTabViewModel;

    /* renamed from: launchSearchTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchSearchTabViewModel;

    /* renamed from: launchShopTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchShopTabViewModel;

    /* renamed from: launchTabAccountViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchTabAccountViewModel;

    /* renamed from: launchTabCommunicationCenterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchTabCommunicationCenterViewModel;

    @NotNull
    private final LaunchTabViewBuilder launchTabViewBuilder;

    @NotNull
    private final LaunchTabViewModelFactory launchTabViewModelFactory;

    @NotNull
    private final LaunchTracking launchTracking;

    /* renamed from: launchTripsTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy launchTripsTabViewModel;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final AbstractC4088e0<Event<ProfileAction>> navigateToProfileTab;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTripsTab;

    @NotNull
    private final NotificationManager notificationMngr;

    @NotNull
    private final OnboardingSplunkLogger onboardingSplunkLogger;

    @NotNull
    private final OneKeyLoyaltyC2CRepo oneKeyC2CRepo;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    @NotNull
    private final PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilderProvider;

    @NotNull
    private final PermissionsCheckSource permissionsCheckProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final PushNotificationsTracking pushNotificationsTracking;

    @NotNull
    private final RedirectNegativeFeedbackTracking redirectNegativeFeedbackTracking;

    @NotNull
    private final C68684c refreshController;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final ScreenDimensionSource screenDimensionSource;

    @NotNull
    private final PushNotificationsBySalesforceSource sfmcPushSource;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final InterfaceC53449i1<Boolean> shouldShowBottomNav;

    @NotNull
    private final AbstractC4088e0<Event<String>> showC2CToast;

    @NotNull
    private final SnackbarSubject snackbarEventProducer;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final HomeScreenTabListener tabLayoutHomeProducer;

    @NotNull
    private final ActivityTelemetryEvent telemetryEvent;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    @NotNull
    private final TripFolderOfflineDataSource tripFolderOfflineDataSource;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final OfflineNetworkUtil tripsOfflineUtil;

    @NotNull
    private final UISPrimeUserTraceIdFetcher uisPrimeFetcher;

    @NotNull
    private final String userHasDeniedOrAllowedPushNotifications;

    @NotNull
    private final String userHasSeenInAppReviewPromptKey;

    @NotNull
    private final InterfaceC5597e0<String> userId;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserReviewDialogHelper userReviewDialogHelper;

    @NotNull
    private final UserState userState;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final InterfaceC53449i1<Integer> viewPagerTabIndex;

    @NotNull
    private final AbstractC4905h0 workManager;

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {423}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$1 */
    public static final class C116271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhoneLaunchActivityViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$1$2", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<EGResult<? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhoneLaunchActivityViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = phoneLaunchActivityViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(EGResult<Boolean> eGResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                EGResult eGResult = (EGResult) this.L$0;
                if (eGResult.isLoadingAndEmpty()) {
                    return Unit.f159932a;
                }
                this.this$0.updatePage(HomeScreenBottomNavItem.PROFILE, Intrinsics.m123810e(eGResult.getData(), Boxing.m123669a(true)) ? HomeScreenPage.PROFILE_ONE_KEY : this.this$0.shouldShowVrbexProfile() ? HomeScreenPage.PROFILE_LEGACY_VRBEX : HomeScreenPage.PROFILE_LEGACY);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(EGResult<? extends Boolean> eGResult, Continuation<? super Unit> continuation) {
                return invoke2((EGResult<Boolean>) eGResult, continuation);
            }
        }

        public C116271(Continuation<? super C116271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116271(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25697k0 = C5608k.m25697k0(PhoneLaunchActivityViewModelImpl.this.userId, new C11626x58b721dd(null, PhoneLaunchActivityViewModelImpl.this.dashboardRepo));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(PhoneLaunchActivityViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25697k0, anonymousClass2, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$2", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {441}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$2 */
    public static final class C116282 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhoneLaunchActivityViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000b\u0010\u0002\u001a\u00070\u0003¢\u0006\u0002\b\u0004H\n"}, m122960d2 = {"<anonymous>", "", "loginLogoutStateFlag", "", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$2$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {444, 446}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhoneLaunchActivityViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = phoneLaunchActivityViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(bool, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
            
                if (r6.getAffiliateToken(r5) == r0) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
            
                if (r6.deleteAffiliateToken(r5) == r0) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r5.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    kotlin.ResultKt.m122984b(r6)
                    goto L5d
                L1b:
                    kotlin.ResultKt.m122984b(r6)
                    java.lang.Object r6 = r5.L$0
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r1 = r5.this$0
                    aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getUserId$p(r1)
                    com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r4 = r5.this$0
                    com.expedia.bookings.platformfeatures.user.UserState r4 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getUserState$p(r4)
                    java.lang.String r4 = r4.getExpediaUserId()
                    if (r4 != 0) goto L36
                    java.lang.String r4 = ""
                L36:
                    r1.setValue(r4)
                    boolean r6 = r6.booleanValue()
                    if (r6 == 0) goto L4e
                    com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r6 = r5.this$0
                    com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepo r6 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getAffiliateRepo$p(r6)
                    r5.label = r3
                    java.lang.Object r5 = r6.getAffiliateToken(r5)
                    if (r5 != r0) goto L5d
                    goto L5c
                L4e:
                    com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r6 = r5.this$0
                    com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepo r6 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getAffiliateRepo$p(r6)
                    r5.label = r2
                    java.lang.Object r5 = r6.deleteAffiliateToken(r5)
                    if (r5 != r0) goto L5d
                L5c:
                    return r0
                L5d:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.C116282.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C116282(Continuation<? super C116282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116282(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM84800b = C28469j.m84800b(PhoneLaunchActivityViewModelImpl.this.userLoginStateChangeListener.getUserLoginStateChanged());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PhoneLaunchActivityViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM84800b, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116282) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {452}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3 */
    public static final class C116293 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C116293(Continuation<? super C116293> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C116293 c116293 = PhoneLaunchActivityViewModelImpl.this.new C116293(continuation);
            c116293.L$0 = obj;
            return c116293;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5625s0<SelectedTab> selectedTab = PhoneLaunchActivityViewModelImpl.this.getSelectedTab();
                final PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl = PhoneLaunchActivityViewModelImpl.this;
                InterfaceC5606j<? super SelectedTab> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.3.1

                    /* compiled from: PhoneLaunchActivityViewModel.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3$1$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {465}, m123677m = "invokeSuspend")
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C893981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                        int label;
                        final /* synthetic */ PhoneLaunchActivityViewModelImpl this$0;

                        /* compiled from: PhoneLaunchActivityViewModel.kt */
                        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m122960d2 = {"<anonymous>", "", "result", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3$1$1$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$3$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C893991 extends SuspendLambda implements Function2<EGResult<? extends Boolean>, Continuation<? super Unit>, Object> {
                            /* synthetic */ Object L$0;
                            int label;
                            final /* synthetic */ PhoneLaunchActivityViewModelImpl this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C893991(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl, Continuation<? super C893991> continuation) {
                                super(2, continuation);
                                this.this$0 = phoneLaunchActivityViewModelImpl;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                C893991 c893991 = new C893991(this.this$0, continuation);
                                c893991.L$0 = obj;
                                return c893991;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final Object invoke2(EGResult<Boolean> eGResult, Continuation<? super Unit> continuation) {
                                return ((C893991) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                C23268a.m68194g();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                                EGResult eGResult = (EGResult) this.L$0;
                                if (eGResult.isLoadingAndEmpty()) {
                                    return Unit.f159932a;
                                }
                                if (Intrinsics.m123810e(eGResult.getData(), Boxing.m123669a(true))) {
                                    this.this$0.updatePage(HomeScreenBottomNavItem.PROFILE, HomeScreenPage.PROFILE_ONE_KEY);
                                } else {
                                    this.this$0.updatePage(HomeScreenBottomNavItem.PROFILE, this.this$0.shouldShowVrbexProfile() ? HomeScreenPage.PROFILE_LEGACY_VRBEX : HomeScreenPage.PROFILE_LEGACY);
                                }
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(EGResult<? extends Boolean> eGResult, Continuation<? super Unit> continuation) {
                                return invoke2((EGResult<Boolean>) eGResult, continuation);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C893981(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl, Continuation<? super C893981> continuation) {
                            super(2, continuation);
                            this.this$0 = phoneLaunchActivityViewModelImpl;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C893981(this.this$0, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.label;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC5604i interfaceC5604iLoad = this.this$0.dashboardRepo.load(this.this$0.userId.getValue());
                                C893991 c893991 = new C893991(this.this$0, null);
                                this.label = 1;
                                if (C5608k.m25696k(interfaceC5604iLoad, c893991, this) == objM68194g) {
                                    return objM68194g;
                                }
                            } else {
                                if (i14 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                            }
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                            return ((C893981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                        }
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SelectedTab) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SelectedTab selectedTab2, Continuation<? super Unit> continuation) {
                        phoneLaunchActivityViewModelImpl.discoverTabAnimationStateHolder.updateAnimationSelectedState(selectedTab2.getItem() == HomeScreenBottomNavItem.DISCOVER);
                        HomeScreenBottomNavItem item = selectedTab2.getItem();
                        HomeScreenBottomNavItem homeScreenBottomNavItem = HomeScreenBottomNavItem.PROFILE;
                        if (item == homeScreenBottomNavItem && phoneLaunchActivityViewModelImpl.userStateManager.isUserAuthenticated() && phoneLaunchActivityViewModelImpl.getTabbedPages().getValue().contains(new HomeScreenTabbedPage(homeScreenBottomNavItem, HomeScreenPage.PROFILE_LEGACY))) {
                            C84086k.m264625d(interfaceC84103o0, null, null, new C893981(phoneLaunchActivityViewModelImpl, null), 3, null);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (selectedTab.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116293) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HomeScreenBottomNavItem.values().length];
            try {
                iArr[HomeScreenBottomNavItem.PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HomeScreenBottomNavItem.TRIPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HomeScreenBottomNavItem.LOYALTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HomeScreenBottomNavItem.INBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HomeScreenBottomNavItem.HOME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HomeScreenBottomNavItem.SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HomeScreenBottomNavItem.NOTIFICATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HomeScreenBottomNavItem.DISCOVER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$fetchAffiliateToken$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {949}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$fetchAffiliateToken$1 */
    public static final class C116311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isTokenPresent;
        int label;
        final /* synthetic */ PhoneLaunchActivityViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116311(boolean z14, PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl, Continuation<? super C116311> continuation) {
            super(2, continuation);
            this.$isTokenPresent = z14;
            this.this$0 = phoneLaunchActivityViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C116311(this.$isTokenPresent, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (!this.$isTokenPresent && this.this$0.userStateManager.isUserAuthenticated()) {
                    AffiliateRepo affiliateRepo = this.this$0.affiliateRepo;
                    this.label = 1;
                    if (affiliateRepo.getAffiliateToken(this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterDeepLink$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {896}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterDeepLink$1 */
    public static final class C116321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommunicationCenterDeepLink $deepLink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116321(CommunicationCenterDeepLink communicationCenterDeepLink, Continuation<? super C116321> continuation) {
            super(2, continuation);
            this.$deepLink = communicationCenterDeepLink;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116321(this.$deepLink, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CommunicationCenterDeepLink communicationCenterDeepLinkCopy$default = PhoneLaunchActivityViewModelImpl.this.communicationCenterBucketingUtil.shouldShowEnhancedInbox() ? this.$deepLink : CommunicationCenterDeepLink.copy$default(this.$deepLink, null, null, null, null, 13, null);
                CommunicationCenterChannel communicationCenterChannel = PhoneLaunchActivityViewModelImpl.this.communicationCenterChannel;
                this.label = 1;
                if (communicationCenterChannel.sendDeepLink(communicationCenterDeepLinkCopy$default, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {662, 671, 676}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1 */
    public static final class C116331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Integer, Unit> $counter;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C116331(Function1<? super Integer, Unit> function1, Continuation<? super C116331> continuation) {
            super(2, continuation);
            this.$counter = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116331(this.$counter, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (aw3.C5608k.m25696k(r9, r1, r8) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
        
            if (aw3.C5608k.m25694j(r9, r8) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
        
            if (aw3.C5608k.m25696k(r9, r1, r8) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                kotlin.ResultKt.m122984b(r9)
                goto L8f
            L1e:
                kotlin.ResultKt.m122984b(r9)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r9 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                com.expedia.communications.inbox.CommunicationCenterBucketingUtil r9 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getCommunicationCenterBucketingUtil$p(r9)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r5 = r8.$counter
                boolean r6 = r9.shouldShowAppBadging()
                r7 = 0
                if (r6 == 0) goto L4f
                r6 = 0
                boolean r6 = com.expedia.communications.inbox.CommunicationCenterBucketingUtil.DefaultImpls.isCommunicationCenterEnabled$default(r9, r6, r4, r7)
                if (r6 != 0) goto L4f
                com.expedia.communications.inbox.CommunicationCenterRepo r9 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getCommunicationCenterRepo$p(r1)
                aw3.s0 r9 = r9.getUnreadMessages()
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$1 r1 = new com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$1
                r1.<init>(r5, r7)
                r8.label = r4
                java.lang.Object r8 = aw3.C5608k.m25696k(r9, r1, r8)
                if (r8 != r0) goto L8f
                goto L8e
            L4f:
                boolean r4 = r9.shouldShowInboxTab()
                if (r4 == 0) goto L73
                com.expedia.communications.inbox.CommunicationCenterRepo r9 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getCommunicationCenterRepo$p(r1)
                aw3.s0 r1 = r9.getUnseenNotifications()
                aw3.s0 r9 = r9.getUnreadMessages()
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$2$1
                r2.<init>(r5, r7)
                aw3.i r9 = aw3.C5608k.m25660K(r1, r9, r2)
                r8.label = r3
                java.lang.Object r8 = aw3.C5608k.m25694j(r9, r8)
                if (r8 != r0) goto L8f
                goto L8e
            L73:
                boolean r9 = r9.shouldShowNotificationsTab()
                if (r9 == 0) goto L8f
                com.expedia.communications.inbox.CommunicationCenterRepo r9 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getCommunicationCenterRepo$p(r1)
                aw3.s0 r9 = r9.getUnseenNotifications()
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$3 r1 = new com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$3
                r1.<init>(r5, r7)
                r8.label = r2
                java.lang.Object r8 = aw3.C5608k.m25696k(r9, r1, r8)
                if (r8 != r0) goto L8f
            L8e:
                return r0
            L8f:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.C116331.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$initializeTripsOfflineWorker$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$initializeTripsOfflineWorker$1 */
    public static final class C116371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116371(Continuation<? super C116371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116371(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00b7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            /*
                r4 = this;
                du3.C23268a.m68194g()
                int r0 = r4.label
                if (r0 != 0) goto Lc9
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getFeatureConfig$p(r5)
                boolean r5 = r5.isOfflineAppFeatureEnabled()
                if (r5 == 0) goto Lb7
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                com.expedia.offline.util.OfflineNetworkUtil r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getTripsOfflineUtil$p(r5)
                java.util.List r5 = r5.getBackgroundRefreshTnLs()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r0 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                boolean r1 = r5 instanceof java.util.Collection
                if (r1 == 0) goto L33
                r1 = r5
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L33
                goto Lb7
            L33:
                java.util.Iterator r5 = r5.iterator()
            L37:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto Lb7
                java.lang.Object r1 = r5.next()
                com.expedia.bookings.data.tnl.TnLMVTValue r1 = (com.expedia.bookings.data.tnl.TnLMVTValue) r1
                com.expedia.bookings.tnl.TnLEvaluator r2 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getTnLEvaluator$p(r0)
                r3 = 1
                boolean r1 = r2.isVariantOne(r1, r3)
                if (r1 == 0) goto L37
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                androidx.work.h0 r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getWorkManager$p(r5)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r0 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                java.lang.String r0 = r0.getTripsUniqueWorkName()
                com.google.common.util.concurrent.o r5 = r5.mo23418l(r0)
                java.lang.Object r5 = r5.get()
                java.util.List r5 = (java.util.List) r5
                r0 = r5
                java.util.Collection r0 = (java.util.Collection) r0
                if (r0 == 0) goto L7e
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L70
                goto L7e
            L70:
                java.lang.Object r5 = kotlin.collections.CollectionsKt.m123361v0(r5)
                androidx.work.g0 r5 = (androidx.work.C4903g0) r5
                androidx.work.g0$c r5 = r5.getState()
                androidx.work.g0$c r0 = androidx.work.C4903g0.c.CANCELLED
                if (r5 != r0) goto Lc6
            L7e:
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                com.expedia.bookings.work.PeriodicWorkRequestBuilderProvider r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getPeriodicWorkRequestBuilderProvider$p(r5)
                r0 = 6
                java.time.Duration r0 = java.time.Duration.ofHours(r0)
                java.lang.String r1 = "ofHours(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                java.lang.Class<com.expedia.bookings.offline.TripsOfflineDataFetchWorker> r1 = com.expedia.bookings.offline.TripsOfflineDataFetchWorker.class
                androidx.work.b0$a r5 = r5.builder(r1, r0)
                androidx.work.e r0 = com.expedia.bookings.offline.TripsOfflineDataFetchConstraintsKt.getBackgroundRefreshConstraints()
                androidx.work.i0$a r5 = r5.m23432j(r0)
                androidx.work.b0$a r5 = (androidx.work.C4893b0.a) r5
                androidx.work.i0 r5 = r5.m23426b()
                androidx.work.b0 r5 = (androidx.work.C4893b0) r5
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r0 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                androidx.work.h0 r0 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getWorkManager$p(r0)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r4 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                java.lang.String r4 = r4.getTripsUniqueWorkName()
                androidx.work.j r1 = androidx.work.EnumC4941j.KEEP
                r0.mo23414g(r4, r1, r5)
                goto Lc6
            Lb7:
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                androidx.work.h0 r5 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.access$getWorkManager$p(r5)
                com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl r4 = com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.this
                java.lang.String r4 = r4.getTripsUniqueWorkName()
                r5.mo23411d(r4)
            Lc6:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            Lc9:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.C116371.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$navigateToTripsWithItinNumber$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {608}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$navigateToTripsWithItinNumber$1 */
    public static final class C116381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $itinNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116381(String str, Continuation<? super C116381> continuation) {
            super(2, continuation);
            this.$itinNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116381(this.$itinNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            boolean z14 = true;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripFolderOfflineDataSource tripFolderOfflineDataSource = PhoneLaunchActivityViewModelImpl.this.tripFolderOfflineDataSource;
                String str = this.$itinNumber;
                this.label = 1;
                obj = tripFolderOfflineDataSource.loadTripFolderFromItinNumber(str, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            TripFolder tripFolder = (TripFolder) obj;
            PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl = PhoneLaunchActivityViewModelImpl.this;
            String tripFolderId = tripFolder != null ? tripFolder.getTripFolderId() : null;
            if (tripFolderId != null && !StringsKt.m130339n0(tripFolderId)) {
                z14 = false;
            }
            String str2 = z14 ? null : tripFolderId;
            if (str2 == null) {
                str2 = this.$itinNumber;
            }
            phoneLaunchActivityViewModelImpl.navigateAfterItinConfirmation(str2);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$onLocationPermissionResponse$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {687}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$onLocationPermissionResponse$1 */
    public static final class C116391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116391(Continuation<? super C116391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116391(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LocationProvider locationProvider = PhoneLaunchActivityViewModelImpl.this.locationProvider;
                this.label = 1;
                if (locationProvider.mo279861fetchLastLocationIoAF18A(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((Result) obj).getValue();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$proceedC2CSignedIn$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {765}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$proceedC2CSignedIn$1 */
    public static final class C116421 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116421(String str, Continuation<? super C116421> continuation) {
            super(2, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116421(this.$code, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo279914loadgIAlus;
            AndroidClickToClaimToastQuery.ClickToClaimToast clickToClaimToast;
            AndroidClickToClaimToastQuery.Toast toast;
            String text;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OneKeyLoyaltyC2CRepo oneKeyLoyaltyC2CRepo = PhoneLaunchActivityViewModelImpl.this.oneKeyC2CRepo;
                String str = this.$code;
                this.label = 1;
                objMo279914loadgIAlus = oneKeyLoyaltyC2CRepo.mo279914loadgIAlus(str, this);
                if (objMo279914loadgIAlus == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                objMo279914loadgIAlus = ((Result) obj).getValue();
            }
            if (Result.m122980h(objMo279914loadgIAlus)) {
                if (Result.m122979g(objMo279914loadgIAlus)) {
                    objMo279914loadgIAlus = null;
                }
                AndroidClickToClaimToastQuery.Data data = (AndroidClickToClaimToastQuery.Data) objMo279914loadgIAlus;
                if (data != null && (clickToClaimToast = data.getClickToClaimToast()) != null && (toast = clickToClaimToast.getToast()) != null && (text = toast.getText()) != null) {
                    PhoneLaunchActivityViewModelImpl.this._showC2CToast.mo18675p(new Event(text));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116421) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$showOnboardingIfEligible$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$showOnboardingIfEligible$1 */
    public static final class C116431 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $launchUniversalOnboarding;
        final /* synthetic */ boolean $onboardingV2Bucketed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116431(boolean z14, Function0<Unit> function0, Continuation<? super C116431> continuation) {
            super(2, continuation);
            this.$onboardingV2Bucketed = z14;
            this.$launchUniversalOnboarding = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116431(this.$onboardingV2Bucketed, this.$launchUniversalOnboarding, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            OnboardingLogger.DefaultImpls.log$default(PhoneLaunchActivityViewModelImpl.this.onboardingSplunkLogger, new OnboardingFromLaunchScreen(), "onboardingV2Bucketed:" + this.$onboardingV2Bucketed, null, 4, null);
            if (this.$onboardingV2Bucketed) {
                this.$launchUniversalOnboarding.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116431) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$showRecommendedUpdateBanner$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {1006}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$showRecommendedUpdateBanner$1 */
    public static final class C116441 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C116441(Continuation<? super C116441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C4103j0 c4103j0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (PhoneLaunchActivityViewModelImpl.this.appUpdater.shouldShowRecommendedUpdate()) {
                    C4103j0 c4103j02 = PhoneLaunchActivityViewModelImpl.this._appUpgradeData;
                    InterfaceC5605i0<SDUIAppUpgradeData> appUpgradeSessionData = PhoneLaunchActivityViewModelImpl.this.appSessionStore.getAppUpgradeSessionData();
                    this.L$0 = c4103j02;
                    this.label = 1;
                    Object objM25653D = C5608k.m25653D(appUpgradeSessionData, this);
                    if (objM25653D == objM68194g) {
                        return objM68194g;
                    }
                    obj = objM25653D;
                    c4103j0 = c4103j02;
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4103j0 = (C4103j0) this.L$0;
            ResultKt.m122984b(obj);
            c4103j0.mo18675p(new Event(obj));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116441) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$startHomePerformanceTracker$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$startHomePerformanceTracker$1 */
    public static final class C116451 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116451(Continuation<? super C116451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivityViewModelImpl.this.new C116451(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC72640c0 interfaceC72640c0 = PhoneLaunchActivityViewModelImpl.this.rumTrackerProvider;
            ScreenId screenId = ScreenId.HOME;
            interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), PhoneLaunchActivityViewModelImpl.this.homeKeyComponents.getKeyComponentsIds(), null, 8, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116451) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PhoneLaunchActivityViewModelImpl(@NotNull LaunchTabViewBuilder launchTabViewBuilder, @NotNull UserReviewDialogHelper userReviewDialogHelper, @NotNull RedirectNegativeFeedbackTracking redirectNegativeFeedbackTracking, @NotNull SharedPreferences sharedPreferences, @NotNull StringSource stringProvider, @NotNull DateTimeSource dateTimeSource, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull LaunchTabViewModelFactory launchTabViewModelFactory, @NotNull LaunchTracking launchTracking, @NotNull UISPrimeUserTraceIdFetcher uisPrimeFetcher, @NotNull SnackbarSubject snackbarEventProducer, @NotNull HomeScreenTabListener tabLayoutHomeProducer, @NotNull TabLayoutEventProducer tabLayoutEventProducer, @NotNull CommunicationCenterRepo communicationCenterRepo, @NotNull CommunicationCenterBucketingUtil communicationCenterBucketingUtil, @NotNull TripFolderOfflineDataSource tripFolderOfflineDataSource, @NotNull NotificationManager notificationMngr, @NotNull UserState userState, @NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator, @NotNull BrandNameProvider brandNameProvider, @NotNull HomeScreenTabbedPageProvider homeScreenTabbedPageProvider, @NotNull EGResultRepo<String, Boolean> dashboardRepo, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IUserStateManager userStateManager, @NotNull ProfileNavigationEventProducer profileNavigationEventProducer, @NotNull AppUpdater appUpdater, @NotNull CommunicationCenterTracking communicationCenterTracking, @BexDispatcher(BexDispatchers.DEFAULT) @NotNull CoroutineContext defaultCoroutineContext, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext ioCoroutineContext, @NotNull LocationProvider locationProvider, @NotNull OneKeyLoyaltyC2CRepo oneKeyC2CRepo, @NotNull GeoSoftPromptFlags geoSoftPromptFlags, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull PermissionsCheckSource permissionsCheckProvider, @NotNull PushNotificationsTracking pushNotificationsTracking, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull TnLEvaluator tnlTestEvaluator, @NotNull HomeKeyComponents homeKeyComponents, @NotNull PushNotificationsBySalesforceSource sfmcPushSource, @NotNull CommunicationCenterChannel communicationCenterChannel, @NotNull AffiliateUserState affiliateUserState, @NotNull AbstractC4905h0 workManager, @NotNull PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilderProvider, @NotNull ScreenDimensionSource screenDimensionSource, @NotNull GrowthTracking growthTracking, @NotNull DiscoverTabAnimationStateHolder discoverTabAnimationStateHolder, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull C68684c refreshController, @NotNull OnboardingSplunkLogger onboardingSplunkLogger, @NotNull RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationCollectionsRepo, @NotNull AffiliateShopDeeplinkHandler affiliateShopDeepLinkHandler, @NotNull OfflineNetworkUtil tripsOfflineUtil, @NotNull AffiliateRepo affiliateRepo, @NotNull BaseFeatureConfigurationInterface featureConfig, @NotNull AppUpgradeSessionStore appSessionStore) {
        Intrinsics.checkNotNullParameter(launchTabViewBuilder, "launchTabViewBuilder");
        Intrinsics.checkNotNullParameter(userReviewDialogHelper, "userReviewDialogHelper");
        Intrinsics.checkNotNullParameter(redirectNegativeFeedbackTracking, "redirectNegativeFeedbackTracking");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(launchTabViewModelFactory, "launchTabViewModelFactory");
        Intrinsics.checkNotNullParameter(launchTracking, "launchTracking");
        Intrinsics.checkNotNullParameter(uisPrimeFetcher, "uisPrimeFetcher");
        Intrinsics.checkNotNullParameter(snackbarEventProducer, "snackbarEventProducer");
        Intrinsics.checkNotNullParameter(tabLayoutHomeProducer, "tabLayoutHomeProducer");
        Intrinsics.checkNotNullParameter(tabLayoutEventProducer, "tabLayoutEventProducer");
        Intrinsics.checkNotNullParameter(communicationCenterRepo, "communicationCenterRepo");
        Intrinsics.checkNotNullParameter(communicationCenterBucketingUtil, "communicationCenterBucketingUtil");
        Intrinsics.checkNotNullParameter(tripFolderOfflineDataSource, "tripFolderOfflineDataSource");
        Intrinsics.checkNotNullParameter(notificationMngr, "notificationMngr");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(homeScreenTabbedPageProvider, "homeScreenTabbedPageProvider");
        Intrinsics.checkNotNullParameter(dashboardRepo, "dashboardRepo");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(profileNavigationEventProducer, "profileNavigationEventProducer");
        Intrinsics.checkNotNullParameter(appUpdater, "appUpdater");
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(defaultCoroutineContext, "defaultCoroutineContext");
        Intrinsics.checkNotNullParameter(ioCoroutineContext, "ioCoroutineContext");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(oneKeyC2CRepo, "oneKeyC2CRepo");
        Intrinsics.checkNotNullParameter(geoSoftPromptFlags, "geoSoftPromptFlags");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(permissionsCheckProvider, "permissionsCheckProvider");
        Intrinsics.checkNotNullParameter(pushNotificationsTracking, "pushNotificationsTracking");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        Intrinsics.checkNotNullParameter(homeKeyComponents, "homeKeyComponents");
        Intrinsics.checkNotNullParameter(sfmcPushSource, "sfmcPushSource");
        Intrinsics.checkNotNullParameter(communicationCenterChannel, "communicationCenterChannel");
        Intrinsics.checkNotNullParameter(affiliateUserState, "affiliateUserState");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(periodicWorkRequestBuilderProvider, "periodicWorkRequestBuilderProvider");
        Intrinsics.checkNotNullParameter(screenDimensionSource, "screenDimensionSource");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        Intrinsics.checkNotNullParameter(discoverTabAnimationStateHolder, "discoverTabAnimationStateHolder");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(refreshController, "refreshController");
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "onboardingSplunkLogger");
        Intrinsics.checkNotNullParameter(destinationCollectionsRepo, "destinationCollectionsRepo");
        Intrinsics.checkNotNullParameter(affiliateShopDeepLinkHandler, "affiliateShopDeepLinkHandler");
        Intrinsics.checkNotNullParameter(tripsOfflineUtil, "tripsOfflineUtil");
        Intrinsics.checkNotNullParameter(affiliateRepo, "affiliateRepo");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(appSessionStore, "appSessionStore");
        this.$$delegate_1 = tabLayoutEventProducer;
        this.$$delegate_2 = homeScreenTabbedPageProvider;
        this.launchTabViewBuilder = launchTabViewBuilder;
        this.userReviewDialogHelper = userReviewDialogHelper;
        this.redirectNegativeFeedbackTracking = redirectNegativeFeedbackTracking;
        this.sharedPreferences = sharedPreferences;
        this.dateTimeSource = dateTimeSource;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.launchTabViewModelFactory = launchTabViewModelFactory;
        this.launchTracking = launchTracking;
        this.uisPrimeFetcher = uisPrimeFetcher;
        this.snackbarEventProducer = snackbarEventProducer;
        this.tabLayoutHomeProducer = tabLayoutHomeProducer;
        this.communicationCenterRepo = communicationCenterRepo;
        this.communicationCenterBucketingUtil = communicationCenterBucketingUtil;
        this.tripFolderOfflineDataSource = tripFolderOfflineDataSource;
        this.notificationMngr = notificationMngr;
        this.userState = userState;
        this.systemEventLogger = systemEventLogger;
        this.tnLEvaluator = tnLEvaluator;
        this.brandNameProvider = brandNameProvider;
        this.dashboardRepo = dashboardRepo;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userStateManager = userStateManager;
        this.appUpdater = appUpdater;
        this.communicationCenterTracking = communicationCenterTracking;
        this.defaultCoroutineContext = defaultCoroutineContext;
        this.ioCoroutineContext = ioCoroutineContext;
        this.locationProvider = locationProvider;
        this.oneKeyC2CRepo = oneKeyC2CRepo;
        this.geoSoftPromptFlags = geoSoftPromptFlags;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.permissionsCheckProvider = permissionsCheckProvider;
        this.pushNotificationsTracking = pushNotificationsTracking;
        this.rumTrackerProvider = rumTrackerProvider;
        this.tnlTestEvaluator = tnlTestEvaluator;
        this.homeKeyComponents = homeKeyComponents;
        this.sfmcPushSource = sfmcPushSource;
        this.communicationCenterChannel = communicationCenterChannel;
        this.affiliateUserState = affiliateUserState;
        this.workManager = workManager;
        this.periodicWorkRequestBuilderProvider = periodicWorkRequestBuilderProvider;
        this.screenDimensionSource = screenDimensionSource;
        this.growthTracking = growthTracking;
        this.discoverTabAnimationStateHolder = discoverTabAnimationStateHolder;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.refreshController = refreshController;
        this.onboardingSplunkLogger = onboardingSplunkLogger;
        this.destinationCollectionsRepo = destinationCollectionsRepo;
        this.affiliateShopDeepLinkHandler = affiliateShopDeepLinkHandler;
        this.tripsOfflineUtil = tripsOfflineUtil;
        this.affiliateRepo = affiliateRepo;
        this.featureConfig = featureConfig;
        this.appSessionStore = appSessionStore;
        this.telemetryEvent = new ActivityTelemetryEvent();
        this.navigateToTripsTab = tripsNavigationEventProducer.getNavigateToTrips();
        this.navigateToProfileTab = profileNavigationEventProducer.getNavigateToProfile();
        this._goToItin = C5609k0.m25715b(0, 0, null, 7, null);
        this.userHasDeniedOrAllowedPushNotifications = stringProvider.fetch(C10001R.string.preference_user_has_denied_or_allowed_notifications);
        this.userHasSeenInAppReviewPromptKey = stringProvider.fetch(C10001R.string.preference_user_has_seen_review_prompt);
        this.lastInAppReviewPromptShownKey = stringProvider.fetch(C10001R.string.preference_date_last_review_prompt_shown);
        this.launchShopTabViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchShopTabViewModel_delegate$lambda$0(this.f48808d);
            }
        });
        this.launchSearchTabViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchSearchTabViewModel_delegate$lambda$1(this.f48809d);
            }
        });
        this.launchTripsTabViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchTripsTabViewModel_delegate$lambda$2(this.f48816d);
            }
        });
        this.launchTabAccountViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchTabAccountViewModel_delegate$lambda$3(this.f48817d);
            }
        });
        this.launchInboxTabViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchInboxTabViewModel_delegate$lambda$4(this.f48818d);
            }
        });
        this.launchTabCommunicationCenterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchTabCommunicationCenterViewModel_delegate$lambda$5(this.f48588d);
            }
        });
        this.launchDiscoverTabViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivityViewModelImpl.launchDiscoverTabViewModel_delegate$lambda$6(this.f48593d);
            }
        });
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        String expediaUserId = userState.getExpediaUserId();
        this.userId = C5629u0.m25784a(expediaUserId == null ? "" : expediaUserId);
        C4103j0<Event<Unit>> c4103j0 = new C4103j0<>();
        this._goToSignIn = c4103j0;
        this.goToSignIn = c4103j0;
        C4103j0<Event<String>> c4103j02 = new C4103j0<>();
        this._showC2CToast = c4103j02;
        this.showC2CToast = c4103j02;
        this._appUpgradeData = new C4103j0<>();
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this._shouldShowBottomNav = interfaceC53449i1M167685f;
        this.shouldShowBottomNav = interfaceC53449i1M167685f;
        InterfaceC53434f1 interfaceC53434f1M167575a = C53473n2.m167575a(0);
        this._viewPagerTabIndex = interfaceC53434f1M167575a;
        this.viewPagerTabIndex = interfaceC53434f1M167575a;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116271(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116282(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116293(null), 3, null);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IUser user = PhoneLaunchActivityViewModelImpl.this.userStateManager.getUserSource().getUser();
                PhoneLaunchActivityViewModelImpl.this.updatePage(HomeScreenBottomNavItem.LOYALTY, (user == null || !user.getOneKeyUserInfo()) ? HomeScreenPage.LOYALTY : HomeScreenPage.LOYALTY_ONEKEY);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final LaunchTabViewModel getLaunchDiscoverTabViewModel() {
        return (LaunchTabViewModel) this.launchDiscoverTabViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchInboxTabViewModel() {
        return (LaunchTabViewModel) this.launchInboxTabViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchSearchTabViewModel() {
        return (LaunchTabViewModel) this.launchSearchTabViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchShopTabViewModel() {
        return (LaunchTabViewModel) this.launchShopTabViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchTabAccountViewModel() {
        return (LaunchTabViewModel) this.launchTabAccountViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchTabCommunicationCenterViewModel() {
        return (LaunchTabViewModel) this.launchTabCommunicationCenterViewModel.getValue();
    }

    private final LaunchTabViewModel getLaunchTripsTabViewModel() {
        return (LaunchTabViewModel) this.launchTripsTabViewModel.getValue();
    }

    private final void handleCommunicationCenterExternalBadging(Function1<? super Integer, Unit> counter) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116331(counter, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchDiscoverTabViewModel_delegate$lambda$6(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createDiscoverTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchInboxTabViewModel_delegate$lambda$4(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createInboxTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchSearchTabViewModel_delegate$lambda$1(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createSearchTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchShopTabViewModel_delegate$lambda$0(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createShopTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchTabAccountViewModel_delegate$lambda$3(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createLaunchAccountTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchTabCommunicationCenterViewModel_delegate$lambda$5(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createCommunicationCenterTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LaunchTabViewModel launchTripsTabViewModel_delegate$lambda$2(PhoneLaunchActivityViewModelImpl phoneLaunchActivityViewModelImpl) {
        return phoneLaunchActivityViewModelImpl.launchTabViewModelFactory.createTripsTabViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceedC2CSignedIn(String code) {
        InterfaceC83962c interfaceC83962c = this.c2cLoginDisposable;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116421(code, null), 3, null);
    }

    private final boolean shouldDisplayShowPrompt() {
        return showSoftPrompt() && isGeoSoftPromptFeatureOn() && this.geoSoftPromptFlags.displaySoftPrompt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowVrbexProfile() {
        return this.userStateManager.isUserAuthenticated() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENABLE_UNIVERSAL_PROFILE, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENABLE_NONOI_WEBVIEW_PROFILE, false, 2, null);
    }

    private final void startActivityTelemetry() {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, getTelemetryEvent(), C41076s.m123584f(TuplesKt.m122991a("eventName", "Start NotificationCenterFragment")), null, 4, null);
    }

    private final void updateSharedPreferencesForShowingInAppReviewPrompt() {
        this.sharedPreferences.edit().putBoolean(this.userHasSeenInAppReviewPromptKey, true).apply();
        this.sharedPreferences.edit().putLong(this.lastInAppReviewPromptShownKey, this.dateTimeSource.now().getMillis()).apply();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean checkLocationPermission() {
        return this.permissionsCheckProvider.checkLocationPermission();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean checkPostNotificationsPermission() {
        return this.permissionsCheckProvider.checkPostNotificationsPermission();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void clearUnseenMessages() {
        this.communicationCenterRepo.clearUnseenNotifications();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void fetchAffiliateToken(boolean isTokenPresent) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116311(isTokenPresent, this, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void fetchMessages() {
        if (this.communicationCenterBucketingUtil.isCommunicationCenterEnabled(true)) {
            this.communicationCenterRepo.updateEntryPoint();
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AffiliateShopDeeplinkHandler getAffiliateShopDeepLinkHandler() {
        return this.affiliateShopDeepLinkHandler;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<SDUIAppUpgradeData>> getAppUpgradeData() {
        return this._appUpgradeData;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public InterfaceC5605i0<Unit> getGoToItin() {
        return this._goToItin;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getGoToSignIn() {
        return this.goToSignIn;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<ProfileAction>> getNavigateToProfileTab() {
        return this.navigateToProfileTab;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getNavigateToTripsTab() {
        return this.navigateToTripsTab;
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabReselected() {
        return this.$$delegate_1.getOnTabReselected();
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<SelectedTab> getOnTabSelected() {
        return this.$$delegate_1.getOnTabSelected();
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabUnselected() {
        return this.$$delegate_1.getOnTabUnselected();
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5625s0<SelectedTab> getSelectedTab() {
        return this.$$delegate_1.getSelectedTab();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public InterfaceC53449i1<Boolean> getShouldShowBottomNav() {
        return this.shouldShowBottomNav;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<String>> getShowC2CToast() {
        return this.showC2CToast;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer
    @NotNull
    public InterfaceC5605i0<String> getShowSnackbar() {
        return this.snackbarEventProducer.getShowSnackbar();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public LaunchTabView getTabCustomViewByPosition(@NotNull HomeScreenBottomNavItem item, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[item.ordinal()]) {
            case 1:
                LaunchTabView launchTabViewBuildLaunchAccountTabView = this.launchTabViewBuilder.buildLaunchAccountTabView(context);
                launchTabViewBuildLaunchAccountTabView.setViewModel(getLaunchTabAccountViewModel());
                return launchTabViewBuildLaunchAccountTabView;
            case 2:
                LaunchTabView launchTabViewBuildLaunchTabView = this.launchTabViewBuilder.buildLaunchTabView(context);
                launchTabViewBuildLaunchTabView.setViewModel(getLaunchTripsTabViewModel());
                return launchTabViewBuildLaunchTabView;
            case 3:
                LaunchTabView launchTabViewBuildLaunchTabView2 = this.launchTabViewBuilder.buildLaunchTabView(context);
                launchTabViewBuildLaunchTabView2.setViewModel(this.launchTabViewModelFactory.createLoyaltyTabViewModel());
                return launchTabViewBuildLaunchTabView2;
            case 4:
                LaunchCommunicationCenterTabView launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView = this.launchTabViewBuilder.buildLaunchCommunicationCenterTabView(context);
                launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView.setViewModel(getLaunchInboxTabViewModel());
                return launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView;
            case 5:
                LaunchTabView launchTabViewBuildLaunchTabView3 = this.launchTabViewBuilder.buildLaunchTabView(context);
                launchTabViewBuildLaunchTabView3.setViewModel(getLaunchShopTabViewModel());
                return launchTabViewBuildLaunchTabView3;
            case 6:
                LaunchTabView launchTabViewBuildLaunchTabView4 = this.launchTabViewBuilder.buildLaunchTabView(context);
                launchTabViewBuildLaunchTabView4.setViewModel(getLaunchSearchTabViewModel());
                return launchTabViewBuildLaunchTabView4;
            case 7:
                LaunchCommunicationCenterTabView launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView2 = this.launchTabViewBuilder.buildLaunchCommunicationCenterTabView(context);
                launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView2.setViewModel(getLaunchTabCommunicationCenterViewModel());
                return launchCommunicationCenterTabViewBuildLaunchCommunicationCenterTabView2;
            case 8:
                LaunchDiscoverTabView launchDiscoverTabViewBuildLaunchDiscoverTabView = this.launchTabViewBuilder.buildLaunchDiscoverTabView(context);
                LaunchTabViewModel launchDiscoverTabViewModel = getLaunchDiscoverTabViewModel();
                Intrinsics.m123813h(launchDiscoverTabViewModel, "null cannot be cast to non-null type com.expedia.bookings.launch.vm.LaunchDiscoverTabViewModel");
                launchDiscoverTabViewBuildLaunchDiscoverTabView.setViewModel((LaunchDiscoverTabViewModel) launchDiscoverTabViewModel);
                return launchDiscoverTabViewBuildLaunchDiscoverTabView;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final HomeScreenTabListener getTabLayoutHomeProducer() {
        return this.tabLayoutHomeProducer;
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    @NotNull
    public InterfaceC5625s0<List<HomeScreenTabbedPage>> getTabbedPages() {
        return this.$$delegate_2.getTabbedPages();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public ActivityTelemetryEvent getTelemetryEvent() {
        return this.telemetryEvent;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void getUserTraceId() {
        this.uisPrimeFetcher.getUserTraceId();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public InterfaceC53449i1<Integer> getViewPagerTabIndex() {
        return this.viewPagerTabIndex;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void handleAppUpdateResult(@NotNull ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.appUpdater.handleUpdateResult(result);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void handleCommunicationCenterDeepLink(@NotNull CommunicationCenterDeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116321(deepLink, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void handleNotificationInfo(@NotNull Function1<? super Integer, Unit> counter) {
        Intrinsics.checkNotNullParameter(counter, "counter");
        if (this.communicationCenterBucketingUtil.isCommunicationCenterEnabled(true)) {
            handleCommunicationCenterExternalBadging(counter);
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void handleNotificationsClicked() {
        this.communicationCenterBucketingUtil.reportCommunicationCenterExposure();
        this.communicationCenterRepo.trackClicks();
        this.communicationCenterRepo.clearUnseenNotifications();
        if (this.userState.isUserAuthenticated()) {
            startActivityTelemetry();
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void handleTripsAction(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.tripsNavigationEventProducer.navigate(action);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void initializeTripsOfflineWorker() {
        C84086k.m264625d(C4089e1.m18680a(this), this.ioCoroutineContext, null, new C116371(null), 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isAffiliateShopEGTnlEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.AFFILIATE_SHOP_ANDROID, false, 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isBottomNavComposeEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.BOTTOM_NAV_BAR_COMPOSE, true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isGeoSoftPromptFeatureOn() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.GEO_SOFT_PROMPT, true) || this.tnLEvaluator.isVariant(TnLMVTValue.HCOM_GEO_SOFT_PROMPT, true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isInAppReviewFeatureOn() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.IN_APP_REVIEW_PROMPT_FEATURE_GATE, false, 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isPushPermissionSoftPromptFeatureOn() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ENHANCED_PUSH_PERMISSION, true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isRedirectNegativeFeedbackFeatureOn() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.REDIRECT_NEGATIVE_FEEDBACK, false, 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isTemplateTripListEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean isTripsMultiPaneSupportApplicable() {
        return this.screenDimensionSource.getDeviceMaxWidth() >= 840;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void navigateAfterItinConfirmation(String tripId) {
        if (tripId == null || StringsKt.m130339n0(tripId)) {
            this.tripsNavigationEventProducer.launchTripList();
        } else {
            this.tripsNavigationEventProducer.launchTripOverview(tripId);
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void navigateToTripsWithItinNumber(@NotNull String itinNumber) {
        Intrinsics.checkNotNullParameter(itinNumber, "itinNumber");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116381(itinNumber, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void onAcceptPushNotificationsSoftPrompt() {
        this.sharedPreferences.edit().putBoolean(this.userHasDeniedOrAllowedPushNotifications, true).apply();
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
        this.rumTrackerProvider.trackEvent(new ViewUnload(ScreenId.HOME.getId(), null, 2, null));
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void onDeclinePushNotificationsSoftPrompt() {
        this.sharedPreferences.edit().putBoolean(this.userHasDeniedOrAllowedPushNotifications, true).apply();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void onLocationPermissionResponse(boolean permissionGranted) {
        C84086k.m264625d(C4089e1.m18680a(this), this.defaultCoroutineContext, null, new C116391(null), 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void onRecommendedUpdateBannerDismiss() {
        this.appUpdater.recommendedUpdateBannerDismissed();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void proceedC2CCode(@NotNull final String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (this.userStateManager.isUserAuthenticated()) {
            proceedC2CSignedIn(code);
            return;
        }
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.proceedC2CCode.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl.proceedC2CCode.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PhoneLaunchActivityViewModelImpl.this.proceedC2CSignedIn(code);
            }
        });
        this.c2cLoginDisposable = interfaceC83962cSubscribe;
        if (interfaceC83962cSubscribe != null) {
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
        this._goToSignIn.mo18675p(new Event<>(Unit.f159932a));
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    /* renamed from: provideTnLEvaluator, reason: from getter */
    public TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void reactToPushPermissionDecision(boolean isEnabled) {
        this.sfmcPushSource.reactToPushPermissionUpdate(isEnabled);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void refreshDiscoverTab() {
        this.refreshController.m214707b();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void refreshTravelShopCollections() {
        this.destinationCollectionsRepo.refresh(qo3.f198520h, true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean requestLocationAccess() {
        return (this.permissionsCheckProvider.checkLocationPermission() || isGeoSoftPromptFeatureOn()) ? false : true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void resetBadgeNotifications() {
        StatusBarNotification statusBarNotification;
        StatusBarNotification[] activeNotifications = this.notificationMngr.getActiveNotifications();
        Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
        int length = activeNotifications.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                statusBarNotification = null;
                break;
            }
            statusBarNotification = activeNotifications[i14];
            if (statusBarNotification.getId() == 32154) {
                break;
            } else {
                i14++;
            }
        }
        if (statusBarNotification != null) {
            this.notificationMngr.cancel(statusBarNotification.getId());
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void resumeAppUpdateIfInProgress(@NotNull AbstractC26144b<IntentSenderRequest> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.appUpdater.resumeUpdateIfInProgress(launcher);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void saveAffiliateToken(@NotNull AffiliateDeepLink affiliateDeepLink, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(affiliateDeepLink, "affiliateDeepLink");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.tnlTestEvaluator.isVariant(TnLMVTValue.AFFILIATE_ANDROID, true)) {
            Intent intent = new Intent(context, (Class<?>) AffiliateActivity.class);
            if (!this.tnlTestEvaluator.isVariant(TnLMVTValue.AFFILIATE_POINT_OF_SALE_ANDROID, true)) {
                intent.putExtra(AffiliateConstantKt.POINT_OF_SALE_ERROR_VIEW, true);
                context.startActivity(intent);
            } else {
                C36771f4 c36771f4 = C36771f4.f141304a;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                c36771f4.m110180k(new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, companion.m146518b(new AffiliatesPartnerContextInput(companion.m146518b(affiliateDeepLink.getToken()))), 15, null)).m110312a());
                context.startActivity(intent);
            }
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void setDiscoverAnimationOnFinish() {
        this.discoverTabAnimationStateHolder.animationComplete();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void setReselectTab(@NotNull HomeScreenBottomNavItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.tabLayoutHomeProducer.onTabReselected(item);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void setSelectedTab(@NotNull HomeScreenBottomNavItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.tabLayoutHomeProducer.onTabSelected(item);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void setTabIndex(int index) {
        this._viewPagerTabIndex.setValue(Integer.valueOf(index));
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void setUnselectTab(@NotNull HomeScreenBottomNavItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.tabLayoutHomeProducer.onTabUnselected(item);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> shouldDiscoverAnimationPlay() {
        return this.discoverTabAnimationStateHolder.getPlaybackState();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldDisplayBadgeNotification() {
        return this.communicationCenterBucketingUtil.isCommunicationCenterEnabled(true);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldHandleNotificationsClicked(@NotNull HomeScreenBottomNavItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item != HomeScreenBottomNavItem.NOTIFICATIONS) {
            return item == HomeScreenBottomNavItem.INBOX && this.communicationCenterBucketingUtil.shouldShowAppBadging();
        }
        return true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldPerformAccountRefresh() {
        return !this.featureConfig.isUniversalLoginEnabled();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldRequestPushNotificationsPermissionFromSoftPrompt() {
        return (!isPushPermissionSoftPromptFeatureOn() || checkPostNotificationsPermission() || userHasDeniedOrAllowedPushNotifications()) ? false : true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldRequestPushNotificationsPermissionFromSystemPrompt() {
        return (isPushPermissionSoftPromptFeatureOn() || checkPostNotificationsPermission() || userHasDeniedOrAllowedPushNotifications()) ? false : true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldShowBlockingBanner() {
        return Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), Constants.HOMEAWAY_FLAVOR) && !getHOMEAWAY_LOCALES().contains(Locale.getDefault().toString()) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.HERITAGE_BRAND_BLOCKINGBANNER, false, 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldShowReviewDialog(boolean isAppLaunch) {
        return this.userReviewDialogHelper.shouldShowUserReviewDialog(isAppLaunch) && !shouldShowBlockingBanner();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean shouldShowWarmStartGeoLocation() {
        return this.productFlavourFeatureConfig.shouldShowWarmStartGeoLocation();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void showAppUpdateDialogIfEligible(@NotNull AbstractC26144b<IntentSenderRequest> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.appUpdater.showUpdateDialogIfEligible(launcher);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void showOnboardingIfEligible(@NotNull Function0<Unit> launchUniversalOnboarding) {
        Intrinsics.checkNotNullParameter(launchUniversalOnboarding, "launchUniversalOnboarding");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116431(TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ONBOARDING_FRAMEWORK, false, 2, null), launchUniversalOnboarding, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void showRecommendedUpdateBanner() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116441(null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean showSoftPrompt() {
        return this.oneKeyOnboardingFlags.hasUserSeenGenericOnboarding() || this.oneKeyOnboardingFlags.hasUserSeenContextualOnboarding();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void showSoftPromptAfterOnboarding(@NotNull Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        callBack.invoke(Boolean.valueOf(shouldDisplayShowPrompt()));
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void startHomePerformanceTracker() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116451(null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void stopAppStartupTracking() {
        this.rumTrackerProvider.trackEvent(new SingleAction(ScreenId.HOME.getId(), EnumC72665t.f293440i, AppStartupListener.ACTION_APP_STARTUP_END, null, 8, null));
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    public void syncPages() {
        this.$$delegate_2.syncPages();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackAppBadgeIndicator() {
        if (this.communicationCenterBucketingUtil.isCommunicationCenterEnabled(true)) {
            this.communicationCenterTracking.trackAppExternalIndicator();
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackInviteToYourTripError() {
        this.growthTracking.trackInviteToYourTripError();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackLaunch(boolean isLocationEnabled, Location lastLocation) {
        this.launchTracking.trackLaunch(isLocationEnabled, lastLocation);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackPushPermissionEvent(@NotNull String trackingReferrerId) {
        Intrinsics.checkNotNullParameter(trackingReferrerId, "trackingReferrerId");
        switch (trackingReferrerId.hashCode()) {
            case -1906915076:
                if (trackingReferrerId.equals("App.Push.Permission.SoftPrompt.Dismiss.Click")) {
                    this.pushNotificationsTracking.trackClick("App.Push.Permission.SoftPrompt.Dismiss.Click");
                    break;
                }
                break;
            case -1795284027:
                if (trackingReferrerId.equals("App.Push.Permission.SoftPrompt.NotNow.Click")) {
                    this.pushNotificationsTracking.trackClick("App.Push.Permission.SoftPrompt.NotNow.Click");
                    break;
                }
                break;
            case -908829376:
                if (trackingReferrerId.equals("App.Push.Permission.SystemPrompt.Allow.Click")) {
                    this.pushNotificationsTracking.trackClick("App.Push.Permission.SystemPrompt.Allow.Click");
                    break;
                }
                break;
            case -660108165:
                if (trackingReferrerId.equals("App.Push.Permission.SoftPrompt.Allow.Click")) {
                    this.pushNotificationsTracking.trackClick("App.Push.Permission.SoftPrompt.Allow.Click");
                    break;
                }
                break;
            case -221553017:
                if (trackingReferrerId.equals("App.Push.Permission.SystemPrompt.NoThanks.Click")) {
                    this.pushNotificationsTracking.trackClick("App.Push.Permission.SystemPrompt.NoThanks.Click");
                    break;
                }
                break;
            case 509899692:
                if (trackingReferrerId.equals("App.Push.Permission.SystemPrompt.Impression")) {
                    this.pushNotificationsTracking.trackImpression("App.Push.Permission.SystemPrompt.Impression");
                    break;
                }
                break;
            case 656470289:
                if (trackingReferrerId.equals("App.Push.Permission.SoftPrompt.Impression")) {
                    this.pushNotificationsTracking.trackImpression("App.Push.Permission.SoftPrompt.Impression");
                    break;
                }
                break;
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackRedirectNegativeFeedbackDialogImpression() {
        this.redirectNegativeFeedbackTracking.trackRNFDialogImpression();
        updateSharedPreferencesForShowingInAppReviewPrompt();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackRedirectNegativeFeedbackInAppReviewImpression() {
        this.redirectNegativeFeedbackTracking.trackRNFInAppReviewPromptImpression();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackRedirectNegativeFeedbackNoClick() {
        this.redirectNegativeFeedbackTracking.trackRNFDialogClickNo();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public void trackRedirectNegativeFeedbackYesClick() {
        this.redirectNegativeFeedbackTracking.trackRNFDialogClickYes();
    }

    @Override // com.expedia.bookings.affiliate.AffiliateUserState
    public void updateAffiliateTokenState(String token) {
        this.affiliateUserState.updateAffiliateTokenState(token);
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    public void updatePage(@NotNull HomeScreenBottomNavItem bottomNavItem, @NotNull HomeScreenPage page) {
        Intrinsics.checkNotNullParameter(bottomNavItem, "bottomNavItem");
        Intrinsics.checkNotNullParameter(page, "page");
        this.$$delegate_2.updatePage(bottomNavItem, page);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchActivityViewModel
    public boolean userHasDeniedOrAllowedPushNotifications() {
        return this.sharedPreferences.getBoolean(this.userHasDeniedOrAllowedPushNotifications, false);
    }
}
