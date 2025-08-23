package com.expedia.bookings.launch;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AbstractC1559a;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C1527v;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4106k0;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import androidx.viewpager2.widget.ViewPager2;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.fragments.AboutSectionFragment;
import com.expedia.bookings.androidcommon.fragments.BlockingBannerDialogFragmentFactory;
import com.expedia.bookings.androidcommon.fragments.CopyrightFragment;
import com.expedia.bookings.androidcommon.fragments.UserReviewRatingDialogFragmentFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialogKt;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.trips.TripsShareDialogListener;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.data.user.UserLoyaltyMembershipInfoImpl;
import com.expedia.bookings.deeplink.AffiliateDeepLink;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.dialog.ClearPrivateDataDialog;
import com.expedia.bookings.dialog.GooglePlayServicesDialog;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment;
import com.expedia.bookings.inbox.InboxVrboFragment;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.PhoneLaunchFragment;
import com.expedia.bookings.launch.appupgrade.AppRecommendedUpdateBannerKt;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentFactory;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.launch.geosoftprompt.GeoSoftPromptFlags;
import com.expedia.bookings.launch.geosoftprompt.ShowGeoLocationSoftPromptKt;
import com.expedia.bookings.launch.interfaces.UserHasSuccessfullyJoinedBonusPlus;
import com.expedia.bookings.launch.interfaces.UserHasSuccessfullyJoinedRewards;
import com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt;
import com.expedia.bookings.launch.notificationssoftprompt.PushNotificationsPermissionPromptKt;
import com.expedia.bookings.launch.page.HomeScreenTabbedPage;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModel;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import com.expedia.bookings.sdui.navigation.TripsNavHostDeepLinkEventObserver;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tracking.AccountLoyaltySectionNewTracking;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment;
import com.expedia.communications.p109vm.MessagePreviewsViewModel;
import com.expedia.hotels.searchresults.HotelPresenter;
import com.expedia.legacy.utils.PackageUtil;
import com.expedia.profile.account.AccountFragmentSharedViewModel;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseActivity;
import com.expedia.search.utils.SearchBottomNavigationBarVisibilityListener;
import com.expedia.trips.common.navigation.TripsBottomNavigationBarVisibilityListener;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.C19049b;
import com.google.android.material.tabs.TabLayout;
import com.google.android.play.core.review.InterfaceC19173a;
import com.google.android.play.core.review.ReviewInfo;
import du3.C23268a;
import e12.SDUIAppUpgradeData;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.AffiliatesClientContextInputConfig;
import kotlin.C33747p;
import kotlin.C36771f4;
import kotlin.C36823j8;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import ma.AbstractC46506w0;
import md0.AffiliatesPartnerContextInput;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import p255g.C28659n;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sw3.AbstractC70099b;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PhoneLaunchActivity.kt */
@Metadata(m122959d1 = {"\u0000Â\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ö\u00032\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f:\u0004ö\u0003÷\u0003B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0019\u0010\u0019\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010\u0011J%\u0010*\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u0010\u0011J\u000f\u00101\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u0010\u0011J\u0017\u00103\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b3\u0010\u001aJ\u000f\u00104\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u0010\u0011J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u0010\u0011J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\u0011J\u000f\u00107\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b8\u0010\u0011J\u000f\u00109\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010\u0011J\u000f\u0010:\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u0010\u0011J\u000f\u0010;\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010\u0011J\u0017\u0010<\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010\u001aJ\u0017\u0010=\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b=\u0010\u001aJ\u0017\u0010>\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010\u001aJ\u0017\u0010?\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b?\u0010\u001aJ\u000f\u0010@\u001a\u00020\u0012H\u0002¢\u0006\u0004\b@\u0010\u0011J\u000f\u0010A\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010\u0011J\u000f\u0010B\u001a\u00020\u0012H\u0002¢\u0006\u0004\bB\u0010\u0011J\u000f\u0010C\u001a\u00020\u0012H\u0002¢\u0006\u0004\bC\u0010\u0011J\u000f\u0010D\u001a\u00020\u0012H\u0002¢\u0006\u0004\bD\u0010\u0011J!\u0010G\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00172\b\u0010F\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0002¢\u0006\u0004\bI\u0010\u0011J\u0017\u0010L\u001a\u00020\u00122\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ!\u0010Q\u001a\u0004\u0018\u00010\u001d2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020JH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bS\u0010\u0011J\u001f\u0010X\u001a\u00020V2\u0006\u0010U\u001a\u00020T2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ'\u0010]\u001a\u00020\u00122\u0006\u0010U\u001a\u00020T2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\\\u001a\u00020VH\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0012H\u0002¢\u0006\u0004\b_\u0010\u0011J\u0017\u0010b\u001a\u00020\u00122\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u00122\u0006\u0010e\u001a\u00020dH\u0014¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00122\u0006\u0010h\u001a\u00020dH\u0014¢\u0006\u0004\bi\u0010gJ\u0019\u0010j\u001a\u00020\u00122\b\u0010e\u001a\u0004\u0018\u00010dH\u0014¢\u0006\u0004\bj\u0010gJ\u000f\u0010k\u001a\u00020\u0012H\u0007¢\u0006\u0004\bk\u0010\u0011J\u000f\u0010l\u001a\u00020\u0012H\u0014¢\u0006\u0004\bl\u0010\u0011J-\u0010p\u001a\u00020\u00122\u0006\u0010m\u001a\u00020V2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0017H\u0014¢\u0006\u0004\br\u0010\u001aJ\u0017\u0010t\u001a\u00020\u00122\u0006\u0010s\u001a\u00020\u001dH\u0007¢\u0006\u0004\bt\u0010 J)\u0010w\u001a\u00020\u00122\u0006\u0010m\u001a\u00020V2\u0006\u0010u\u001a\u00020V2\b\u0010v\u001a\u0004\u0018\u00010\u0017H\u0015¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0012H\u0014¢\u0006\u0004\by\u0010\u0011J\u0019\u0010|\u001a\u0004\u0018\u00010{2\u0006\u0010z\u001a\u00020VH\u0007¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020\u0012H\u0014¢\u0006\u0004\b~\u0010\u0011J\u000f\u0010\u007f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u007f\u0010\u0011J\u0011\u0010\u0080\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b\u0080\u0001\u0010\u0011J\u0011\u0010\u0081\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0011J\u001b\u0010\u0083\u0001\u001a\u00020\u001d2\u0007\u0010\u0082\u0001\u001a\u00020VH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0085\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0011J\u001b\u0010\u0087\u0001\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020VH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008b\u0001\u001a\u00020\u00122\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001c\u0010\u008e\u0001\u001a\u00020\u00122\b\u0010\u008a\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u0011J\u0011\u0010\u0091\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0011J\u0011\u0010\u0092\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b\u0092\u0001\u0010/J\u001c\u0010\u0095\u0001\u001a\u00020\u00122\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0011J\u0011\u0010\u0098\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u0011J\u0011\u0010\u0099\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u0011JC\u0010\u009f\u0001\u001a\u00020\u00122\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\u0006\u0010F\u001a\u00020(2\u0007\u0010\u009c\u0001\u001a\u00020(2\u0007\u0010\u009d\u0001\u001a\u00020(2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J(\u0010£\u0001\u001a\u00020\u00122\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J&\u0010¥\u0001\u001a\u00020\u00122\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J(\u0010§\u0001\u001a\u00020\u00122\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¤\u0001J\u001a\u0010©\u0001\u001a\u00020\u00122\u0007\u0010¨\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b©\u0001\u0010 J\u000f\u0010ª\u0001\u001a\u00020\u0012¢\u0006\u0005\bª\u0001\u0010\u0011R4\u0010\u00ad\u0001\u001a\u00030«\u00012\b\u0010¬\u0001\u001a\u00030«\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R1\u0010´\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b´\u0001\u0010µ\u0001\u0012\u0005\bº\u0001\u0010\u0011\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R!\u0010À\u0001\u001a\u00030»\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R!\u0010Å\u0001\u001a\u00030Á\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010½\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R!\u0010Ê\u0001\u001a\u00030Æ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R!\u0010Ï\u0001\u001a\u00030Ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010½\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R4\u0010Ñ\u0001\u001a\u00030Ð\u00012\b\u0010¬\u0001\u001a\u00030Ð\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R*\u0010Ø\u0001\u001a\u00030×\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R*\u0010ß\u0001\u001a\u00030Þ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R*\u0010í\u0001\u001a\u00030ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R*\u0010ô\u0001\u001a\u00030ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R*\u0010û\u0001\u001a\u00030ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R*\u0010\u0082\u0002\u001a\u00030\u0081\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002\"\u0006\b\u0086\u0002\u0010\u0087\u0002R)\u0010\u008b\u0002\u001a\u0014\u0012\u000f\u0012\r \u008a\u0002*\u0005\u0018\u00010\u0089\u00020\u0089\u00020\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R'\u0010\u008d\u0002\u001a\u0012\u0012\r\u0012\u000b \u008a\u0002*\u0004\u0018\u00010\u00170\u00170\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008c\u0002R*\u0010\u008f\u0002\u001a\u00030\u008e\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R*\u0010\u0096\u0002\u001a\u00030\u0095\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010\u0097\u0002\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R*\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R*\u0010¨\u0002\u001a\u00030§\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R!\u0010±\u0002\u001a\u00030§\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010«\u0002R!\u0010¶\u0002\u001a\u00030²\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0002\u0010¯\u0002\u001a\u0006\b´\u0002\u0010µ\u0002R!\u0010»\u0002\u001a\u00030·\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0002\u0010¯\u0002\u001a\u0006\b¹\u0002\u0010º\u0002R!\u0010À\u0002\u001a\u00030¼\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010¯\u0002\u001a\u0006\b¾\u0002\u0010¿\u0002R!\u0010Å\u0002\u001a\u00030Á\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0002\u0010¯\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002R!\u0010È\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0002\u0010¯\u0002\u001a\u0006\bÇ\u0002\u0010º\u0002R!\u0010Ë\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0002\u0010¯\u0002\u001a\u0006\bÊ\u0002\u0010º\u0002R!\u0010Î\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0002\u0010¯\u0002\u001a\u0006\bÍ\u0002\u0010º\u0002R!\u0010Ñ\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÏ\u0002\u0010¯\u0002\u001a\u0006\bÐ\u0002\u0010º\u0002R!\u0010Ô\u0002\u001a\u00030·\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÒ\u0002\u0010¯\u0002\u001a\u0006\bÓ\u0002\u0010º\u0002R*\u0010Ö\u0002\u001a\u00030Õ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÖ\u0002\u0010×\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002\"\u0006\bÚ\u0002\u0010Û\u0002R*\u0010Ý\u0002\u001a\u00030Ü\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÝ\u0002\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002\"\u0006\bá\u0002\u0010â\u0002R*\u0010ä\u0002\u001a\u00030ã\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0002\u0010å\u0002\u001a\u0006\bæ\u0002\u0010ç\u0002\"\u0006\bè\u0002\u0010é\u0002R*\u0010ë\u0002\u001a\u00030ê\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bë\u0002\u0010ì\u0002\u001a\u0006\bí\u0002\u0010î\u0002\"\u0006\bï\u0002\u0010ð\u0002R,\u0010ò\u0002\u001a\u0005\u0018\u00010ñ\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bò\u0002\u0010ó\u0002\u001a\u0006\bô\u0002\u0010õ\u0002\"\u0006\bö\u0002\u0010÷\u0002R\u001a\u0010ù\u0002\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bù\u0002\u0010ú\u0002R*\u0010ü\u0002\u001a\u00030û\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bü\u0002\u0010ý\u0002\u001a\u0006\bþ\u0002\u0010ÿ\u0002\"\u0006\b\u0080\u0003\u0010\u0081\u0003R*\u0010\u0083\u0003\u001a\u00030\u0082\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0003\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003\"\u0006\b\u0087\u0003\u0010\u0088\u0003R*\u0010\u008a\u0003\u001a\u00030\u0089\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0003\u0010\u008b\u0003\u001a\u0006\b\u008c\u0003\u0010\u008d\u0003\"\u0006\b\u008e\u0003\u0010\u008f\u0003R*\u0010\u0091\u0003\u001a\u00030\u0090\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0003\u0010\u0092\u0003\u001a\u0006\b\u0093\u0003\u0010\u0094\u0003\"\u0006\b\u0095\u0003\u0010\u0096\u0003R*\u0010\u0098\u0003\u001a\u00030\u0097\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0098\u0003\u0010\u0099\u0003\u001a\u0006\b\u009a\u0003\u0010\u009b\u0003\"\u0006\b\u009c\u0003\u0010\u009d\u0003R*\u0010\u009f\u0003\u001a\u00030\u009e\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0003\u0010 \u0003\u001a\u0006\b¡\u0003\u0010¢\u0003\"\u0006\b£\u0003\u0010¤\u0003R*\u0010¦\u0003\u001a\u00030¥\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0003\u0010§\u0003\u001a\u0006\b¨\u0003\u0010©\u0003\"\u0006\bª\u0003\u0010«\u0003R*\u0010\u00ad\u0003\u001a\u00030¬\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u00ad\u0003\u0010®\u0003\u001a\u0006\b¯\u0003\u0010°\u0003\"\u0006\b±\u0003\u0010²\u0003R*\u0010´\u0003\u001a\u00030³\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0003\u0010µ\u0003\u001a\u0006\b¶\u0003\u0010·\u0003\"\u0006\b¸\u0003\u0010¹\u0003R*\u0010»\u0003\u001a\u00030º\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b»\u0003\u0010¼\u0003\u001a\u0006\b½\u0003\u0010¾\u0003\"\u0006\b¿\u0003\u0010À\u0003R*\u0010Â\u0003\u001a\u00030Á\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÂ\u0003\u0010Ã\u0003\u001a\u0006\bÄ\u0003\u0010Å\u0003\"\u0006\bÆ\u0003\u0010Ç\u0003R*\u0010É\u0003\u001a\u00030È\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÉ\u0003\u0010Ê\u0003\u001a\u0006\bË\u0003\u0010Ì\u0003\"\u0006\bÍ\u0003\u0010Î\u0003R*\u0010Ð\u0003\u001a\u00030Ï\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÐ\u0003\u0010Ñ\u0003\u001a\u0006\bÒ\u0003\u0010Ó\u0003\"\u0006\bÔ\u0003\u0010Õ\u0003R*\u0010×\u0003\u001a\u00030Ö\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b×\u0003\u0010Ø\u0003\u001a\u0006\bÙ\u0003\u0010Ú\u0003\"\u0006\bÛ\u0003\u0010Ü\u0003R\u001a\u0010Ý\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÝ\u0003\u0010ú\u0002R\u001a\u0010Þ\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0003\u0010ú\u0002R\u001a\u0010ß\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bß\u0003\u0010ú\u0002R\u001a\u0010à\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0003\u0010ú\u0002R\u001a\u0010á\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bá\u0003\u0010ú\u0002R\u001a\u0010â\u0003\u001a\u00030ø\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bâ\u0003\u0010ú\u0002R*\u0010ä\u0003\u001a\u00030ã\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0003\u0010å\u0003\u001a\u0006\bæ\u0003\u0010ç\u0003\"\u0006\bè\u0003\u0010é\u0003R#\u0010î\u0003\u001a\u0005\u0018\u00010ê\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bë\u0003\u0010½\u0001\u001a\u0006\bì\u0003\u0010í\u0003R2\u0010ï\u0003\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bï\u0003\u0010ð\u0003\u0012\u0005\bõ\u0003\u0010\u0011\u001a\u0006\bñ\u0003\u0010ò\u0003\"\u0006\bó\u0003\u0010ô\u0003¨\u0006ø\u0003"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/launch/PhoneLaunchFragment$LaunchFragmentListener;", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$AccountFragmentListener;", "Lcom/expedia/bookings/fragment/LoginConfirmLogoutDialogFragment$DoLogoutListener;", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment$AboutSectionFragmentListener;", "Lcom/expedia/bookings/utils/AboutUtils$CountrySelectDialogListener;", "Lcom/expedia/bookings/dialog/ClearPrivateDataDialog$ClearPrivateDataDialogListener;", "Lcom/expedia/bookings/androidcommon/fragments/CopyrightFragment$CopyrightFragmentListener;", "Lcom/expedia/bookings/launch/interfaces/UserHasSuccessfullyJoinedRewards;", "Lcom/expedia/bookings/launch/interfaces/UserHasSuccessfullyJoinedBonusPlus;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "Lcom/expedia/bookings/androidcommon/chatbot/ChatBotDialogListener;", "Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", "Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "Lcom/expedia/search/utils/SearchBottomNavigationBarVisibilityListener;", "<init>", "()V", "", "showRecommendedUpdateBanner", "setLegacyView", "setComposeView", "updateBadgeStatus", "Landroid/content/Intent;", "receivedIntent", "handleAffiliateShopDeepLink", "(Landroid/content/Intent;)V", "showEnhancedPushPermissionPrompt", "onPushPermissionSoftPromptAccepted", "", "declined", "onPushPermissionSoftPromptDismissed", "(Z)V", "isAppLaunch", "shouldShowRedirectPrompt", "showReviewDialogIfApplicable", "(ZZ)V", "showBlockingBannerIfApplicable", "hasPermission", "", "", "permissions", "shouldSetPermissionCounterAndNavigate", "(Z[Ljava/lang/String;)Z", "savePermissionDeniedCountOrNavigateToAppInfo", "setUserSawPermissionsPrompt", "hasUserSeenPermissionPromptBefore", "()Z", "navigateToAppInfo", "checkLocationPermissionResult", CancelUrlParams.intent, "handleCommunicationCenterDeepLink", "showRedirectNegativeFeedbackDialog", "showAndTrackInAppReviewPromptFromRedirectDialog", "showInAppReviewPrompt", "showAndTrackDirectWordFromRedirectDialog", "resolveWhichGeolocationPromptToDisplay", "initGeoSoftPrompt", "showProfileCompletenessDialog", "openCreditCardErrorDialog", "handleItinNumberExtra", "handleC2CCode", "handleAffiliateDeepLink", "handleTripsDeepLinkActionExtra", "addOnBackPressedCallback", "setupBottomTabs", "gotoItineraries", "gotoAccount", "goToInbox", "oldIntent", "url", "goToHelpCenter", "(Landroid/content/Intent;Ljava/lang/String;)V", "refreshAccount", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "tab", "handleFetchMessages", "(Lcom/expedia/bookings/androidcommon/tab/SelectedTab;)V", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "tabUnselected", "tabSelected", "fromTripsToHomeTab", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Lcom/expedia/bookings/androidcommon/tab/SelectedTab;)Ljava/lang/Boolean;", "initLiveData", "Landroid/content/Context;", "context", "", "dp", "getDptoInt", "(Landroid/content/Context;I)I", "", "errorMessage", "confirmButtonResourceId", "showLOBNotSupportedAlertMessage", "(Landroid/content/Context;Ljava/lang/CharSequence;I)V", "goToTripListFromSharedTrip", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "launchShareSheet", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "Landroid/os/Bundle;", "savedInstanceState", "onRestoreInstanceState", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onCreate", "setContentView", "onStart", "requestCode", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onNewIntent", "geoSoft", "geoSoftPromptConfig", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "pos", "Landroidx/fragment/app/Fragment;", "getFragment", "(I)Landroidx/fragment/app/Fragment;", "onStop", "onPause", "onDestroy", "doLogout", "tag", "onAboutRowClicked", "(I)Z", "onPrivateDataCleared", "pointOfSaleId", "onNewCountrySelected", "(I)V", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;", "frag", "onAccountFragmentAttached", "(Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;)V", "Lcom/expedia/bookings/launch/PhoneLaunchFragment;", "onLaunchFragmentAttached", "(Lcom/expedia/bookings/launch/PhoneLaunchFragment;)V", "requestLocation", "onLogoClick", "onLogoLongClick", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbar", "showSnackbar", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;)V", "onDialogCancel", "onJoinRewardsSuccess", "onJoinBonusPlusSuccess", "Landroid/content/DialogInterface;", "dialog", "title", "pageName", "trackingPageName", "onChatBotUrlLoaded", "(Landroid/content/DialogInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "t", "onError", "(Landroid/content/DialogInterface;Ljava/lang/Throwable;)V", "onTripsInviteFetched", "(Landroid/content/DialogInterface;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "onTripsError", "shouldShow", "showBottomNavigationBar", "setAffiliatesClientContextInput", "Lcom/expedia/account/user/IUserStateManager;", "value", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;", "viewModel", "Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "messagePreviewsViewModel$delegate", "getMessagePreviewsViewModel", "()Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "messagePreviewsViewModel", "Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "accountFragmentSharedViewModel$delegate", "getAccountFragmentSharedViewModel", "()Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "accountFragmentSharedViewModel", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "profileCompletenessDialogViewModel$delegate", "getProfileCompletenessDialogViewModel", "()Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "profileCompletenessDialogViewModel", "Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;", "accountLoyaltySectionTracking", "Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;", "getAccountLoyaltySectionTracking", "()Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;", "setAccountLoyaltySectionTracking", "(Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;)V", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "getTripsTracking", "()Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "setTripsTracking", "(Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;)V", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "chatBotWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "getChatBotWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "setChatBotWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;)V", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "inAppReviewFactory", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "getInAppReviewFactory", "()Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "setInAppReviewFactory", "(Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;)V", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "tripsRouter", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "getTripsRouter", "()Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "setTripsRouter", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;)V", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "chatBotUrlDialogFragmentFactory", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "getChatBotUrlDialogFragmentFactory", "()Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "setChatBotUrlDialogFragmentFactory", "(Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;)V", "Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "userReviewRatingDialogFragmentFactory", "Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "getUserReviewRatingDialogFragmentFactory", "()Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "setUserReviewRatingDialogFragmentFactory", "(Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;)V", "Lcom/expedia/bookings/androidcommon/fragments/BlockingBannerDialogFragmentFactory;", "blockingBannerDialogFragmentFactory", "Lcom/expedia/bookings/androidcommon/fragments/BlockingBannerDialogFragmentFactory;", "getBlockingBannerDialogFragmentFactory", "()Lcom/expedia/bookings/androidcommon/fragments/BlockingBannerDialogFragmentFactory;", "setBlockingBannerDialogFragmentFactory", "(Lcom/expedia/bookings/androidcommon/fragments/BlockingBannerDialogFragmentFactory;)V", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "kotlin.jvm.PlatformType", "appUpdateLauncher", "Lf/b;", "locationPermissionLauncher", "Lcom/google/android/material/tabs/TabLayout$d;", "tabSelectedListener", "Lcom/google/android/material/tabs/TabLayout$d;", "getTabSelectedListener", "()Lcom/google/android/material/tabs/TabLayout$d;", "setTabSelectedListener", "(Lcom/google/android/material/tabs/TabLayout$d;)V", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackbarProvider", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "getSnackbarProvider", "()Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "setSnackbarProvider", "(Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "accountFragment", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;", "phoneLaunchFragment", "Lcom/expedia/bookings/launch/PhoneLaunchFragment;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "setViewPager", "(Landroidx/viewpager2/widget/ViewPager2;)V", "viewPagerLegacy$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getViewPagerLegacy", "viewPagerLegacy", "Landroid/widget/FrameLayout;", "rootLayout$delegate", "getRootLayout", "()Landroid/widget/FrameLayout;", "rootLayout", "Landroidx/compose/ui/platform/ComposeView;", "composeView$delegate", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lcom/google/android/material/tabs/TabLayout;", "bottomTabLayout$delegate", "getBottomTabLayout", "()Lcom/google/android/material/tabs/TabLayout;", "bottomTabLayout", "Landroid/widget/LinearLayout;", "tabLayoutContainer$delegate", "getTabLayoutContainer", "()Landroid/widget/LinearLayout;", "tabLayoutContainer", "geoLocationSoftPrompt$delegate", "getGeoLocationSoftPrompt", "geoLocationSoftPrompt", "pushPermissionView$delegate", "getPushPermissionView", "pushPermissionView", "redirectNegativeFeedbackDialog$delegate", "getRedirectNegativeFeedbackDialog", "redirectNegativeFeedbackDialog", "profileCompletenessDialogView$delegate", "getProfileCompletenessDialogView", "profileCompletenessDialogView", "recommendedUpdateBanner$delegate", "getRecommendedUpdateBanner", "recommendedUpdateBanner", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "setFeatureSource", "(Lcom/expedia/bookings/features/FeatureSource;)V", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "bottomNavHelper", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "getBottomNavHelper", "()Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "setBottomNavHelper", "(Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;)V", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "userAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "getUserAccountRefresher", "()Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "setUserAccountRefresher", "(Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;)V", "Lcom/expedia/bookings/launch/StorefrontPagerAdapter;", "pagerAdapter", "Lcom/expedia/bookings/launch/StorefrontPagerAdapter;", "getPagerAdapter", "()Lcom/expedia/bookings/launch/StorefrontPagerAdapter;", "setPagerAdapter", "(Lcom/expedia/bookings/launch/StorefrontPagerAdapter;)V", "Lxv3/b2;", "snackbarJob", "Lxv3/b2;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "setConnectivityManager", "(Landroid/net/ConnectivityManager;)V", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "getNetworkCallback", "()Landroid/net/ConnectivityManager$NetworkCallback;", "setNetworkCallback", "(Landroid/net/ConnectivityManager$NetworkCallback;)V", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "getLocationProvider", "()Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "setLocationProvider", "(Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "setBrandNameSource", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "directWordLauncher", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "getDirectWordLauncher", "()Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "setDirectWordLauncher", "(Lcom/expedia/bookings/launch/directword/DirectWordLauncher;)V", "Lcom/expedia/bookings/launch/BadgeHelper;", "badgeHelper", "Lcom/expedia/bookings/launch/BadgeHelper;", "getBadgeHelper", "()Lcom/expedia/bookings/launch/BadgeHelper;", "setBadgeHelper", "(Lcom/expedia/bookings/launch/BadgeHelper;)V", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "setShareUtil", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "geoSoftPromptFlags", "Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "getGeoSoftPromptFlags", "()Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "setGeoSoftPromptFlags", "(Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;)V", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "settingUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "getSettingUtilsWrapper", "()Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "setSettingUtilsWrapper", "(Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;)V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnboardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnboardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "getNetworkConnectivity", "()Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "setNetworkConnectivity", "(Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "goToItinJob", "onTabSelectedJob", "tabSelectedJob", "onTabUnselectedJob", "onTabReselectedJob", "onTabChangedJob", "Li7/p;", "navController", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "Landroidx/viewpager2/widget/ViewPager2$i;", "onPageChangeCallback$delegate", "getOnPageChangeCallback", "()Landroidx/viewpager2/widget/ViewPager2$i;", "onPageChangeCallback", "testFragment", "Landroidx/fragment/app/Fragment;", "getTestFragment", "()Landroidx/fragment/app/Fragment;", "setTestFragment", "(Landroidx/fragment/app/Fragment;)V", "getTestFragment$annotations", "Companion", "RequestCodeConstants", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchActivity extends Hilt_PhoneLaunchActivity implements PhoneLaunchFragment.LaunchFragmentListener, AccountSettingsFragment.AccountFragmentListener, LoginConfirmLogoutDialogFragment.DoLogoutListener, AboutSectionFragment.AboutSectionFragmentListener, AboutUtils.CountrySelectDialogListener, ClearPrivateDataDialog.ClearPrivateDataDialogListener, CopyrightFragment.CopyrightFragmentListener, UserHasSuccessfullyJoinedRewards, UserHasSuccessfullyJoinedBonusPlus, SnackbarShower, ChatBotDialogListener, TripsShareDialogListener, TripsBottomNavigationBarVisibilityListener, SearchBottomNavigationBarVisibilityListener {

    @NotNull
    public static final String AFFILIATE_TOKEN = "AFFILIATE_TOKEN";
    public static final long ANIMATION_DURATION = 300;

    @NotNull
    public static final String ARG_C2C_CODE = "ARG_C2C_CODE";

    @NotNull
    public static final String ARG_COMMUNICATION_CENTER_ID = "ARG_COMMUNICATION_CENTER_ID";

    @NotNull
    public static final String ARG_EXTERNAL_NOTIFICATION = "ARG_EXTERNAL_NOTIFICATION";

    @NotNull
    public static final String ARG_FORCE_SHOW_ACCOUNT = "ARG_FORCE_SHOW_ACCOUNT";

    @NotNull
    public static final String ARG_FORCE_SHOW_ITIN = "ARG_FORCE_SHOW_ITIN";

    @NotNull
    public static final String ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP = "ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP";

    @NotNull
    public static final String ARG_FORCE_SHOW_SHOP = "ARG_FORCE_SHOW_SHOP";

    @NotNull
    public static final String ARG_IS_FROM_CONFIRMATION = "ARG_IS_FROM_CONFIRMATION";

    @NotNull
    public static final String ARG_ITIN_NUM = "ARG_ITIN_NUM";

    @NotNull
    public static final String ARG_TRIPS_DEEP_LINK_ACTION = "ARG_TRIPS_SDUI_DEEP_LINK";

    @NotNull
    public static final String ARG_TRIP_ID = "ARG_TRIP_ID";

    @NotNull
    public static final String CREDIT_CARD_ERROR_DIALOG = "CREDIT_CARD_ERROR_DIALOG";

    @NotNull
    public static final String LAST_TAB_INDEX_ITEM = "LAST_TAB_INDEX";

    @NotNull
    public static final String TAG = "f";
    public ABTestEvaluator abTestEvaluator;
    private AccountSettingsFragment accountFragment;

    /* renamed from: accountFragmentSharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accountFragmentSharedViewModel;
    public AccountLoyaltySectionNewTracking accountLoyaltySectionTracking;
    public AffiliateTokenSource affiliateTokenSource;

    @NotNull
    private final AbstractC26144b<IntentSenderRequest> appUpdateLauncher;
    public BadgeHelper badgeHelper;
    public BlockingBannerDialogFragmentFactory blockingBannerDialogFragmentFactory;
    public HomeScreenBottomNavHelper bottomNavHelper;

    /* renamed from: bottomTabLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomTabLayout;
    public BrandNameSource brandNameSource;
    public ChatBotUrlDialogFragmentFactory chatBotUrlDialogFragmentFactory;
    public ChatBotWebViewLauncher chatBotWebViewLauncher;

    /* renamed from: composeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty composeView;
    public ConnectivityManager connectivityManager;
    public DirectWordLauncher directWordLauncher;
    public FeatureSource featureSource;

    /* renamed from: geoLocationSoftPrompt$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty geoLocationSoftPrompt;
    public GeoSoftPromptFlags geoSoftPromptFlags;
    private InterfaceC84046b2 goToItinJob;
    public InAppReviewFactory inAppReviewFactory;

    @NotNull
    private final AbstractC26144b<Intent> locationPermissionLauncher;
    public LocationProvider locationProvider;

    /* renamed from: messagePreviewsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy messagePreviewsViewModel;
    public C33747p navController;
    public ConnectivityManager.NetworkCallback networkCallback;
    public NetworkConnectivity networkConnectivity;

    /* renamed from: onPageChangeCallback$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy onPageChangeCallback;
    private InterfaceC84046b2 onTabChangedJob;
    private InterfaceC84046b2 onTabReselectedJob;
    private InterfaceC84046b2 onTabSelectedJob;
    private InterfaceC84046b2 onTabUnselectedJob;
    public OnboardingController onboardingController;
    private StorefrontPagerAdapter pagerAdapter;
    private PhoneLaunchFragment phoneLaunchFragment;

    /* renamed from: profileCompletenessDialogView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty profileCompletenessDialogView;

    /* renamed from: profileCompletenessDialogViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy profileCompletenessDialogViewModel;

    /* renamed from: pushPermissionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pushPermissionView;

    /* renamed from: recommendedUpdateBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recommendedUpdateBanner;

    /* renamed from: redirectNegativeFeedbackDialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redirectNegativeFeedbackDialog;

    /* renamed from: rootLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rootLayout;
    public SettingUtilsWrapper settingUtilsWrapper;
    public IShareUtils shareUtil;
    public SignInLauncher signInLauncher;
    private InterfaceC84046b2 snackbarJob;
    public SnackbarProvider snackbarProvider;
    public StringSource stringSource;

    /* renamed from: tabLayoutContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabLayoutContainer;
    private InterfaceC84046b2 tabSelectedJob;
    public TabLayout.InterfaceC19043d tabSelectedListener;
    private Fragment testFragment;
    public TripsRouter tripsRouter;
    public ITripsTracking tripsTracking;
    public UniversalProfileContextProvider upContextProvider;
    public IUserAccountRefresher userAccountRefresher;
    public UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory;
    public IUserStateManager userStateManager;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;
    public ViewPager2 viewPager;

    /* renamed from: viewPagerLegacy$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewPagerLegacy;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "viewPagerLegacy", "getViewPagerLegacy()Landroidx/viewpager2/widget/ViewPager2;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "rootLayout", "getRootLayout()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "composeView", "getComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "bottomTabLayout", "getBottomTabLayout()Lcom/google/android/material/tabs/TabLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "tabLayoutContainer", "getTabLayoutContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "geoLocationSoftPrompt", "getGeoLocationSoftPrompt()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "pushPermissionView", "getPushPermissionView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "redirectNegativeFeedbackDialog", "getRedirectNegativeFeedbackDialog()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "profileCompletenessDialogView", "getProfileCompletenessDialogView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PhoneLaunchActivity.class, "recommendedUpdateBanner", "getRecommendedUpdateBanner()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchActivity$RequestCodeConstants;", "", "<init>", "()V", "LOYALTY_HISTORY_REQUEST_CODE", "", "LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RequestCodeConstants {
        public static final int $stable = 0;

        @NotNull
        public static final RequestCodeConstants INSTANCE = new RequestCodeConstants();
        public static final int LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE = 220;
        public static final int LOYALTY_HISTORY_REQUEST_CODE = 219;

        private RequestCodeConstants() {
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.f48938LX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HomeScreenBottomNavItem.values().length];
            try {
                iArr2[HomeScreenBottomNavItem.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HomeScreenBottomNavItem.SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HomeScreenBottomNavItem.NOTIFICATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HomeScreenBottomNavItem.PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$geoSoftPromptConfig$1 */
    public static final class C116121 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C116121() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PhoneLaunchActivity phoneLaunchActivity) {
            PermissionsUtils.INSTANCE.requestLocationPermission(phoneLaunchActivity);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-873602336, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.geoSoftPromptConfig.<anonymous> (PhoneLaunchActivity.kt:858)");
            }
            interfaceC3048a.mo12271u(978050540);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(PhoneLaunchActivity.this);
            final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneLaunchActivity.C116121.invoke$lambda$1$lambda$0(phoneLaunchActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ShowGeoLocationSoftPromptKt.ShowGeoLocationScreen((Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$1", m123675f = "PhoneLaunchActivity.kt", m123676l = {1017}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$1 */
    public static final class C116131 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116131(Continuation<? super C116131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116131(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<SelectedTab> selectedTab = PhoneLaunchActivity.this.getViewModel().getSelectedTab();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super SelectedTab> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onResume.1.1

                    /* compiled from: PhoneLaunchActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$1$1$WhenMappings */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[HomeScreenBottomNavItem.values().length];
                            try {
                                iArr[HomeScreenBottomNavItem.PROFILE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[HomeScreenBottomNavItem.INBOX.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SelectedTab) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SelectedTab selectedTab2, Continuation<? super Unit> continuation) {
                        phoneLaunchActivity.getViewPager().setPageTransformer(new HomePageTransformer());
                        C10637Ui.hideKeyboard(phoneLaunchActivity.getRootLayout(), 0);
                        phoneLaunchActivity.getViewPager().announceForAccessibility(phoneLaunchActivity.getResources().getString(C9869R.string.tab_selected_announcement));
                        phoneLaunchActivity.handleFetchMessages(selectedTab2);
                        int i15 = WhenMappings.$EnumSwitchMapping$0[selectedTab2.getItem().ordinal()];
                        if (i15 == 1) {
                            phoneLaunchActivity.refreshAccount();
                            OmnitureTracking.trackAccountPageLoad();
                        } else if (i15 == 2) {
                            PhoneLaunchActivity phoneLaunchActivity2 = phoneLaunchActivity;
                            if (phoneLaunchActivity2.getFragment(phoneLaunchActivity2.getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.INBOX)) instanceof CommunicationCenterMessagePreviewsFragment) {
                                phoneLaunchActivity.getMessagePreviewsViewModel().refreshPage();
                            }
                        }
                        OmnitureTracking.trackGlobalNavigation(selectedTab2.getItem());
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
            return ((C116131) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$2", m123675f = "PhoneLaunchActivity.kt", m123676l = {1039}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$2 */
    public static final class C116142 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116142(Continuation<? super C116142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116142(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SelectedTab> onTabSelected = PhoneLaunchActivity.this.getViewModel().getOnTabSelected();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super SelectedTab> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onResume.2.1

                    /* compiled from: PhoneLaunchActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$2$1$WhenMappings */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[HomeScreenBottomNavItem.values().length];
                            try {
                                iArr[HomeScreenBottomNavItem.TRIPS.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[HomeScreenBottomNavItem.DISCOVER.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[HomeScreenBottomNavItem.HOME.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[HomeScreenBottomNavItem.PROFILE.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SelectedTab) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SelectedTab selectedTab, Continuation<? super Unit> continuation) {
                        int i15 = WhenMappings.$EnumSwitchMapping$0[selectedTab.getItem().ordinal()];
                        if (i15 == 1) {
                            phoneLaunchActivity.getTripsTracking().trackTripsTabClick();
                        } else if (i15 == 2) {
                            phoneLaunchActivity.getViewModel().refreshDiscoverTab();
                        } else if (i15 == 3) {
                            phoneLaunchActivity.getViewModel().refreshTravelShopCollections();
                        } else if (i15 == 4) {
                            phoneLaunchActivity.getAccountFragmentSharedViewModel().forceAccountRefresh();
                        }
                        if (phoneLaunchActivity.getViewModel().shouldHandleNotificationsClicked(selectedTab.getItem())) {
                            phoneLaunchActivity.getViewModel().handleNotificationsClicked();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onTabSelected.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116142) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$3", m123675f = "PhoneLaunchActivity.kt", m123676l = {1065}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$3 */
    public static final class C116153 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116153(Continuation<? super C116153> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116153(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<HomeScreenBottomNavItem> onTabUnselected = PhoneLaunchActivity.this.getViewModel().getOnTabUnselected();
                InterfaceC5606j<? super HomeScreenBottomNavItem> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onResume.3.1
                    public final Object emit(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super Unit> continuation) {
                        return Unit.f159932a;
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeScreenBottomNavItem) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (onTabUnselected.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116153) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$4", m123675f = "PhoneLaunchActivity.kt", m123676l = {1068}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$4 */
    public static final class C116164 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116164(Continuation<? super C116164> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116164(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<HomeScreenBottomNavItem> onTabReselected = PhoneLaunchActivity.this.getViewModel().getOnTabReselected();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super HomeScreenBottomNavItem> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onResume.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeScreenBottomNavItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super Unit> continuation) {
                        if (homeScreenBottomNavItem == HomeScreenBottomNavItem.TRIPS) {
                            phoneLaunchActivity.getViewModel().handleTripsAction(TripsAction.ReturnToTripsHomeScreenAction.INSTANCE);
                        } else if (homeScreenBottomNavItem == HomeScreenBottomNavItem.PROFILE) {
                            AccountSettingsFragment accountSettingsFragment = phoneLaunchActivity.accountFragment;
                            if (accountSettingsFragment != null) {
                                accountSettingsFragment.smoothScrollToTop();
                            }
                            phoneLaunchActivity.getAccountFragmentSharedViewModel().forceAccountRefresh();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onTabReselected.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116164) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5", m123675f = "PhoneLaunchActivity.kt", m123676l = {1081}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5 */
    public static final class C116175 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhoneLaunchActivity.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m122960d2 = {"<anonymous>", "", "tabUnselected", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "tabSelected", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5$1", m123675f = "PhoneLaunchActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<HomeScreenBottomNavItem, SelectedTab, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ PhoneLaunchActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PhoneLaunchActivity phoneLaunchActivity, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.this$0 = phoneLaunchActivity;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(HomeScreenBottomNavItem homeScreenBottomNavItem, SelectedTab selectedTab, Continuation<? super Boolean> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = homeScreenBottomNavItem;
                anonymousClass1.L$1 = selectedTab;
                return anonymousClass1.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return this.this$0.fromTripsToHomeTab((HomeScreenBottomNavItem) this.L$0, (SelectedTab) this.L$1);
            }
        }

        /* compiled from: PhoneLaunchActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "shouldShowRedirectNegativePrompt", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5$2", m123675f = "PhoneLaunchActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onResume$5$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhoneLaunchActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PhoneLaunchActivity phoneLaunchActivity, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = phoneLaunchActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(bool, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                Boolean bool = (Boolean) this.L$0;
                if (bool != null) {
                    this.this$0.showReviewDialogIfApplicable(false, bool.booleanValue());
                }
                return Unit.f159932a;
            }
        }

        public C116175(Continuation<? super C116175> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116175(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25660K = C5608k.m25660K(PhoneLaunchActivity.this.getViewModel().getOnTabUnselected(), PhoneLaunchActivity.this.getViewModel().getOnTabSelected(), new AnonymousClass1(PhoneLaunchActivity.this, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(PhoneLaunchActivity.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25660K, anonymousClass2, this) == objM68194g) {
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
            return ((C116175) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onStart$1", m123675f = "PhoneLaunchActivity.kt", m123676l = {643}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onStart$1 */
    public static final class C116181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116181(Continuation<? super C116181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116181(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> goToItin = PhoneLaunchActivity.this.getViewModel().getGoToItin();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onStart.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        phoneLaunchActivity.gotoItineraries();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (goToItin.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$onStart$2", m123675f = "PhoneLaunchActivity.kt", m123676l = {649}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$onStart$2 */
    public static final class C116192 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116192(Continuation<? super C116192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116192(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> showSnackbar = PhoneLaunchActivity.this.getViewModel().getShowSnackbar();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.onStart.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        phoneLaunchActivity.showSnackbar(new SnackbarViewModel(str, null, 0, null, null, null, 62, null));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (showSnackbar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116192) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$setLegacyView$2", m123675f = "PhoneLaunchActivity.kt", m123676l = {522}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$setLegacyView$2 */
    public static final class C116222 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116222(Continuation<? super C116222> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116222(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<List<HomeScreenTabbedPage>> tabbedPages = PhoneLaunchActivity.this.getViewModel().getTabbedPages();
                final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                InterfaceC5606j<? super List<HomeScreenTabbedPage>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.setLegacyView.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<HomeScreenTabbedPage>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<HomeScreenTabbedPage> list, Continuation<? super Unit> continuation) {
                        StorefrontPagerAdapter pagerAdapter = phoneLaunchActivity.getPagerAdapter();
                        if (pagerAdapter != null) {
                            pagerAdapter.submitItems(list);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (tabbedPages.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C116222) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$showProfileCompletenessDialog$1", m123675f = "PhoneLaunchActivity.kt", m123676l = {870, 872}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$showProfileCompletenessDialog$1 */
    public static final class C116241 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116241(Continuation<? super C116241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchActivity.this.new C116241(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L16:
                kotlin.ResultKt.m122984b(r5)
                goto L4a
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.launch.PhoneLaunchActivity r5 = com.expedia.bookings.launch.PhoneLaunchActivity.this
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModel r5 = com.expedia.bookings.launch.PhoneLaunchActivity.access$getProfileCompletenessDialogViewModel(r5)
                r4.label = r3
                java.lang.Object r5 = r5.fetchData(r4)
                if (r5 != r0) goto L30
                goto L49
            L30:
                com.expedia.bookings.launch.PhoneLaunchActivity r5 = com.expedia.bookings.launch.PhoneLaunchActivity.this
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModel r5 = com.expedia.bookings.launch.PhoneLaunchActivity.access$getProfileCompletenessDialogViewModel(r5)
                aw3.e0 r5 = r5.getProfileCompletenessBottomSheetData()
                com.expedia.bookings.launch.PhoneLaunchActivity$showProfileCompletenessDialog$1$1 r1 = new com.expedia.bookings.launch.PhoneLaunchActivity$showProfileCompletenessDialog$1$1
                com.expedia.bookings.launch.PhoneLaunchActivity r3 = com.expedia.bookings.launch.PhoneLaunchActivity.this
                r1.<init>()
                r4.label = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivity.C116241.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116241) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchActivity$showRedirectNegativeFeedbackDialog$1 */
    public static final class C116251 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C116251() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PhoneLaunchActivity phoneLaunchActivity) {
            phoneLaunchActivity.showAndTrackInAppReviewPromptFromRedirectDialog();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(PhoneLaunchActivity phoneLaunchActivity) {
            phoneLaunchActivity.showAndTrackDirectWordFromRedirectDialog();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-397885100, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.showRedirectNegativeFeedbackDialog.<anonymous> (PhoneLaunchActivity.kt:812)");
            }
            StringSource stringSource = PhoneLaunchActivity.this.getStringSource();
            BrandNameSource brandNameSource = PhoneLaunchActivity.this.getBrandNameSource();
            String url = PhoneLaunchActivity.this.getDirectWordLauncher().getURL();
            interfaceC3048a.mo12271u(701210491);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(PhoneLaunchActivity.this);
            final PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneLaunchActivity.C116251.invoke$lambda$1$lambda$0(phoneLaunchActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(701213428);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(PhoneLaunchActivity.this);
            final PhoneLaunchActivity phoneLaunchActivity2 = PhoneLaunchActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneLaunchActivity.C116251.invoke$lambda$3$lambda$2(phoneLaunchActivity2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog(stringSource, brandNameSource, url, function0, (Function0) objMo12199O2, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public PhoneLaunchActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(PhoneLaunchActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48617d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        this.messagePreviewsViewModel = new C4092f1(Reflection.m123839c(MessagePreviewsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48618d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        this.accountFragmentSharedViewModel = new C4092f1(Reflection.m123839c(AccountFragmentSharedViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48619d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        this.profileCompletenessDialogViewModel = new C4092f1(Reflection.m123839c(ProfileCompletenessDialogViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48682d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$special$$inlined$viewModels$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        AbstractC26144b<IntentSenderRequest> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28659n(), new InterfaceC26143a() { // from class: com.expedia.bookings.launch.n
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                PhoneLaunchActivity.appUpdateLauncher$lambda$4(this.f48683a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.appUpdateLauncher = abstractC26144bRegisterForActivityResult;
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult2 = registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.bookings.launch.o
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                this.f48695a.checkLocationPermissionResult();
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult2, "registerForActivityResult(...)");
        this.locationPermissionLauncher = abstractC26144bRegisterForActivityResult2;
        this.viewPagerLegacy = KotterKnifeKt.bindView(this, C9869R.id.viewpager);
        this.rootLayout = KotterKnifeKt.bindView(this, C9869R.id.root_linear_layout);
        this.composeView = KotterKnifeKt.bindView(this, C9869R.id.compose_root_view);
        this.bottomTabLayout = KotterKnifeKt.bindView(this, C9869R.id.bottom_tab_layout);
        this.tabLayoutContainer = KotterKnifeKt.bindView(this, C9869R.id.tab_layout_container);
        this.geoLocationSoftPrompt = KotterKnifeKt.bindView(this, C9869R.id.geo_location_soft_prompt);
        this.pushPermissionView = KotterKnifeKt.bindView(this, C9869R.id.enhanced_push_permission_prompt);
        this.redirectNegativeFeedbackDialog = KotterKnifeKt.bindView(this, C9869R.id.redirect_negative_feedback_dialog);
        this.profileCompletenessDialogView = KotterKnifeKt.bindView(this, C9869R.id.profile_completeness_dialog);
        this.recommendedUpdateBanner = KotterKnifeKt.bindView(this, C9869R.id.recommended_update_banner);
        this.onPageChangeCallback = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchActivity.onPageChangeCallback_delegate$lambda$6(this.f48696d);
            }
        });
    }

    private final void addOnBackPressedCallback() {
        C1525t onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        C1527v.m4823b(onBackPressedDispatcher, this, false, new Function1() { // from class: com.expedia.bookings.launch.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneLaunchActivity.addOnBackPressedCallback$lambda$26(this.f48594d, (AbstractC1524s) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit addOnBackPressedCallback$lambda$26(com.expedia.bookings.launch.PhoneLaunchActivity r4, androidx.view.AbstractC1524s r5) {
        /*
            java.lang.String r0 = "$this$addCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.expedia.bookings.launch.HomeScreenBottomNavHelper r0 = r4.getBottomNavHelper()
            java.util.List r0 = r0.getItems()
            com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem r1 = com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem.HOME
            int r0 = r0.indexOf(r1)
            com.expedia.bookings.launch.HomeScreenBottomNavHelper r1 = r4.getBottomNavHelper()
            java.util.List r1 = r1.getItems()
            com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem r2 = com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem.INBOX
            int r1 = r1.indexOf(r2)
            androidx.viewpager2.widget.ViewPager2 r2 = r4.getViewPager()
            int r2 = r2.getCurrentItem()
            r3 = 0
            if (r2 != r1) goto L5f
            androidx.fragment.app.Fragment r5 = r4.getFragment(r1)
            boolean r1 = r5 instanceof com.expedia.bookings.inbox.InboxVrboFragment
            if (r1 == 0) goto L41
            r1 = r5
            com.expedia.bookings.inbox.InboxVrboFragment r1 = (com.expedia.bookings.inbox.InboxVrboFragment) r1
            boolean r2 = r1.canGoBack()
            if (r2 == 0) goto L41
            r1.goBack()
            goto L77
        L41:
            boolean r5 = r5 instanceof com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment
            if (r5 == 0) goto L4d
            androidx.viewpager2.widget.ViewPager2 r4 = r4.getViewPager()
            r4.m23192j(r0, r3)
            goto L77
        L4d:
            androidx.viewpager2.widget.ViewPager2 r5 = r4.getViewPager()
            androidx.viewpager2.widget.ViewPager2 r4 = r4.getViewPager()
            int r4 = r4.getCurrentItem()
            int r4 = r4 + (-1)
            r5.m23192j(r4, r3)
            goto L77
        L5f:
            androidx.viewpager2.widget.ViewPager2 r1 = r4.getViewPager()
            int r1 = r1.getCurrentItem()
            if (r1 != r0) goto L70
            r5.remove()
            r4.onBackPressed()
            goto L77
        L70:
            androidx.viewpager2.widget.ViewPager2 r4 = r4.getViewPager()
            r4.m23192j(r0, r3)
        L77:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivity.addOnBackPressedCallback$lambda$26(com.expedia.bookings.launch.PhoneLaunchActivity, androidx.activity.s):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void appUpdateLauncher$lambda$4(PhoneLaunchActivity phoneLaunchActivity, ActivityResult activityResult) {
        PhoneLaunchActivityViewModel viewModel = phoneLaunchActivity.getViewModel();
        Intrinsics.m123812g(activityResult);
        viewModel.handleAppUpdateResult(activityResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkLocationPermissionResult() {
        if (getViewModel().checkLocationPermission()) {
            SettingUtils.save((Context) this, getString(C10001R.string.navigate_user_to_app_info), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean fromTripsToHomeTab(HomeScreenBottomNavItem tabUnselected, SelectedTab tabSelected) {
        if (tabUnselected != HomeScreenBottomNavItem.TRIPS) {
            return null;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$1[tabSelected.getItem().ordinal()];
        if (i14 == 1) {
            return Boolean.TRUE;
        }
        if (i14 == 2) {
            return Boolean.FALSE;
        }
        if (i14 == 3) {
            return Boolean.FALSE;
        }
        if (i14 != 4) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountFragmentSharedViewModel getAccountFragmentSharedViewModel() {
        return (AccountFragmentSharedViewModel) this.accountFragmentSharedViewModel.getValue();
    }

    private final int getDptoInt(Context context, int dp4) {
        return (int) TypedValue.applyDimension(1, dp4, context.getResources().getDisplayMetrics());
    }

    private final ComposeView getGeoLocationSoftPrompt() {
        return (ComposeView) this.geoLocationSoftPrompt.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePreviewsViewModel getMessagePreviewsViewModel() {
        return (MessagePreviewsViewModel) this.messagePreviewsViewModel.getValue();
    }

    private final ViewPager2.AbstractC4859i getOnPageChangeCallback() {
        return (ViewPager2.AbstractC4859i) this.onPageChangeCallback.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getProfileCompletenessDialogView() {
        return (ComposeView) this.profileCompletenessDialogView.getValue(this, $$delegatedProperties[8]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileCompletenessDialogViewModel getProfileCompletenessDialogViewModel() {
        return (ProfileCompletenessDialogViewModel) this.profileCompletenessDialogViewModel.getValue();
    }

    private final ComposeView getPushPermissionView() {
        return (ComposeView) this.pushPermissionView.getValue(this, $$delegatedProperties[6]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getRecommendedUpdateBanner() {
        return (ComposeView) this.recommendedUpdateBanner.getValue(this, $$delegatedProperties[9]);
    }

    private final ComposeView getRedirectNegativeFeedbackDialog() {
        return (ComposeView) this.redirectNegativeFeedbackDialog.getValue(this, $$delegatedProperties[7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getRootLayout() {
        return (FrameLayout) this.rootLayout.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneLaunchActivityViewModel getViewModel() {
        return (PhoneLaunchActivityViewModel) this.viewModel.getValue();
    }

    private final ViewPager2 getViewPagerLegacy() {
        return (ViewPager2) this.viewPagerLegacy.getValue(this, $$delegatedProperties[0]);
    }

    private final void goToHelpCenter(Intent oldIntent, String url) {
        gotoAccount();
        Intent intent = new Intent(oldIntent.setClass(this, HelpFeedbackBaseActivity.class));
        intent.setFlags(603979776);
        intent.putExtra(HelpFeedbackBaseActivity.ARG_IS_HELP_CENTER, true);
        intent.putExtra(HelpFeedbackBaseActivity.ARG_HELP_CENTER_DEEP_LINK, url);
        startActivity(intent);
    }

    private final void goToInbox() {
        Object next;
        refreshAccount();
        Iterator<T> it = getBottomNavHelper().getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            HomeScreenBottomNavItem homeScreenBottomNavItem = (HomeScreenBottomNavItem) next;
            if (homeScreenBottomNavItem == HomeScreenBottomNavItem.INBOX || homeScreenBottomNavItem == HomeScreenBottomNavItem.NOTIFICATIONS) {
                break;
            }
        }
        HomeScreenBottomNavItem homeScreenBottomNavItem2 = (HomeScreenBottomNavItem) next;
        if (homeScreenBottomNavItem2 != null) {
            getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(homeScreenBottomNavItem2), false);
        }
    }

    private final void goToTripListFromSharedTrip() {
        getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.TRIPS), false);
        getIntent().removeExtra(ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gotoAccount() {
        refreshAccount();
        getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.PROFILE), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gotoItineraries() {
        getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.TRIPS), false);
        getTripsTracking().trackTripsTabClick();
    }

    private final void handleAffiliateDeepLink(Intent intent) {
        AffiliateDeepLink affiliateDeepLink;
        if (Build.VERSION.SDK_INT >= 33) {
            affiliateDeepLink = (AffiliateDeepLink) intent.getParcelableExtra("AFFILIATE_TOKEN", AffiliateDeepLink.class);
        } else {
            Serializable serializableExtra = intent.getSerializableExtra("AFFILIATE_TOKEN");
            Intrinsics.m123813h(serializableExtra, "null cannot be cast to non-null type com.expedia.bookings.deeplink.AffiliateDeepLink");
            affiliateDeepLink = (AffiliateDeepLink) serializableExtra;
        }
        if (affiliateDeepLink != null) {
            getViewModel().saveAffiliateToken(affiliateDeepLink, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleAffiliateShopDeepLink(android.content.Intent r5) {
        /*
            r4 = this;
            com.expedia.bookings.launch.PhoneLaunchActivityViewModel r0 = r4.getViewModel()
            boolean r0 = r0.isAffiliateShopEGTnlEnabled()
            if (r0 == 0) goto L6a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            java.lang.String r2 = "ARG_AFFILIATE_SHOP_DEEPLINK"
            r3 = 0
            if (r0 < r1) goto L20
            if (r5 == 0) goto L1e
            java.lang.Class<com.expedia.bookings.deeplink.AffiliateShopDeepLink> r0 = com.expedia.bookings.deeplink.AffiliateShopDeepLink.class
            java.io.Serializable r5 = com.expedia.android.design.extensions.C9736a.m37416a(r5, r2, r0)
            com.expedia.bookings.deeplink.AffiliateShopDeepLink r5 = (com.expedia.bookings.deeplink.AffiliateShopDeepLink) r5
            goto L2e
        L1e:
            r5 = r3
            goto L2e
        L20:
            if (r5 == 0) goto L27
            java.io.Serializable r5 = r5.getSerializableExtra(r2)
            goto L28
        L27:
            r5 = r3
        L28:
            boolean r0 = r5 instanceof com.expedia.bookings.deeplink.AffiliateShopDeepLink
            if (r0 == 0) goto L1e
            com.expedia.bookings.deeplink.AffiliateShopDeepLink r5 = (com.expedia.bookings.deeplink.AffiliateShopDeepLink) r5
        L2e:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity> r1 = com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.class
            r0.<init>(r4, r1)
            if (r5 == 0) goto L3c
            java.lang.String r1 = r5.getShopName()
            goto L3d
        L3c:
            r1 = r3
        L3d:
            java.lang.String r2 = "ARG_AFFILIATE_SHOP_NAME"
            r0.putExtra(r2, r1)
            if (r5 == 0) goto L49
            java.lang.String r1 = r5.getCollectionName()
            goto L4a
        L49:
            r1 = r3
        L4a:
            java.lang.String r2 = "ARG_AFFILIATE_SHOP_COLLECTION_NAME"
            r0.putExtra(r2, r1)
            if (r5 == 0) goto L56
            java.lang.String r1 = r5.getVideoId()
            goto L57
        L56:
            r1 = r3
        L57:
            java.lang.String r2 = "ARG_AFFILIATE_SHOP_VIDEO_ID"
            r0.putExtra(r2, r1)
            if (r5 == 0) goto L62
            java.lang.String r3 = r5.getCuratedTripHandle()
        L62:
            java.lang.String r5 = "ARG_AFFILIATE_CURATED_TRIP_HANDLE"
            r0.putExtra(r5, r3)
            r4.startActivity(r0)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchActivity.handleAffiliateShopDeepLink(android.content.Intent):void");
    }

    private final void handleC2CCode(Intent intent) {
        String stringExtra = intent.getStringExtra(ARG_C2C_CODE);
        if (stringExtra != null) {
            intent.removeExtra(ARG_C2C_CODE);
            getViewModel().proceedC2CCode(stringExtra);
        }
    }

    private final void handleCommunicationCenterDeepLink(Intent intent) {
        String stringExtra = intent.getStringExtra(ARG_COMMUNICATION_CENTER_ID);
        if (stringExtra == null) {
            return;
        }
        intent.removeExtra(ARG_COMMUNICATION_CENTER_ID);
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        aVar.getSerializersModule();
        getViewModel().handleCommunicationCenterDeepLink((CommunicationCenterDeepLink) aVar.mo175548b(CommunicationCenterDeepLink.INSTANCE.serializer(), stringExtra));
        getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.NOTIFICATIONS), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFetchMessages(SelectedTab tab) {
        if (tab.getItem() == HomeScreenBottomNavItem.NOTIFICATIONS || tab.getItem() == HomeScreenBottomNavItem.INBOX) {
            return;
        }
        getViewModel().fetchMessages();
    }

    private final void handleItinNumberExtra(Intent intent) {
        String stringExtra = intent.getStringExtra(ARG_ITIN_NUM);
        if (stringExtra != null) {
            intent.removeExtra(ARG_ITIN_NUM);
            getViewModel().navigateToTripsWithItinNumber(stringExtra);
        }
    }

    private final void handleTripsDeepLinkActionExtra(Intent intent) {
        String stringExtra = intent.getStringExtra(ARG_TRIPS_DEEP_LINK_ACTION);
        if (stringExtra == null) {
            return;
        }
        intent.removeExtra(ARG_TRIPS_DEEP_LINK_ACTION);
        PhoneLaunchActivityViewModel viewModel = getViewModel();
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        aVar.getSerializersModule();
        viewModel.handleTripsAction((TripsAction) aVar.mo175548b(TripsAction.DeepLinkAction.INSTANCE.serializer(), stringExtra));
    }

    private final boolean hasUserSeenPermissionPromptBefore() {
        SettingUtilsWrapper settingUtilsWrapper = getSettingUtilsWrapper();
        String string = getString(C10001R.string.navigate_user_to_app_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return settingUtilsWrapper.get(string, false);
    }

    private final void initGeoSoftPrompt() {
        getViewModel().showSoftPromptAfterOnboarding(new Function1() { // from class: com.expedia.bookings.launch.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneLaunchActivity.initGeoSoftPrompt$lambda$21(this.f48606d, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initGeoSoftPrompt$lambda$21(PhoneLaunchActivity phoneLaunchActivity, boolean z14) {
        phoneLaunchActivity.geoSoftPromptConfig(z14);
        return Unit.f159932a;
    }

    private final void initLiveData() {
        getViewModel().handleNotificationInfo(new Function1() { // from class: com.expedia.bookings.launch.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneLaunchActivity.initLiveData$lambda$30(this.f48604d, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initLiveData$lambda$30(PhoneLaunchActivity phoneLaunchActivity, int i14) {
        if (i14 > 0) {
            phoneLaunchActivity.getViewModel().trackAppBadgeIndicator();
            phoneLaunchActivity.getBadgeHelper().showBadge(phoneLaunchActivity, i14);
        } else {
            phoneLaunchActivity.getViewModel().resetBadgeNotifications();
        }
        return Unit.f159932a;
    }

    private final void launchShareSheet(ShareParams shareParams) {
        IShareUtils shareUtil = getShareUtil();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intent growthShareIntent$default = IShareUtils.DefaultImpls.getGrowthShareIntent$default(shareUtil, applicationContext, shareParams, null, 4, null);
        if (growthShareIntent$default != null) {
            growthShareIntent$default.setFlags(268435456);
        }
        if (growthShareIntent$default != null) {
            startActivity(growthShareIntent$default);
        }
    }

    private final void navigateToAppInfo() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        this.locationPermissionLauncher.m77483a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNewIntent$lambda$19(PhoneLaunchActivity phoneLaunchActivity) {
        phoneLaunchActivity.getOnboardingController().launchOnboarding(phoneLaunchActivity);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.expedia.bookings.launch.PhoneLaunchActivity$onPageChangeCallback$2$1] */
    public static final PhoneLaunchActivity$onPageChangeCallback$2$1 onPageChangeCallback_delegate$lambda$6(final PhoneLaunchActivity phoneLaunchActivity) {
        if (phoneLaunchActivity.getViewModel().isBottomNavComposeEnabled()) {
            return new ViewPager2.AbstractC4859i() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$onPageChangeCallback$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    this.this$0.getViewModel().setTabIndex(position);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPushPermissionSoftPromptAccepted() {
        getViewModel().onAcceptPushNotificationsSoftPrompt();
        getViewModel().trackPushPermissionEvent("App.Push.Permission.SoftPrompt.Allow.Click");
        PermissionsUtils.INSTANCE.requestPostNotificationsPermission(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPushPermissionSoftPromptDismissed(boolean declined) {
        if (declined) {
            getViewModel().onDeclinePushNotificationsSoftPrompt();
            getViewModel().trackPushPermissionEvent("App.Push.Permission.SoftPrompt.NotNow.Click");
        } else {
            getViewModel().trackPushPermissionEvent("App.Push.Permission.SoftPrompt.Dismiss.Click");
        }
        resolveWhichGeolocationPromptToDisplay();
    }

    private final void openCreditCardErrorDialog() throws Resources.NotFoundException {
        String string = getResources().getString(C9869R.string.credit_card_error_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DialogFactory.INSTANCE.createErrorDialog(this, new Function0() { // from class: com.expedia.bookings.launch.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        }, string).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshAccount() {
        if (getViewModel().shouldPerformAccountRefresh() && getUserStateManager().isUserAuthenticated()) {
            getUserAccountRefresher().fetchAccountInfo();
        }
    }

    private final void resolveWhichGeolocationPromptToDisplay() {
        if (getViewModel().isGeoSoftPromptFeatureOn()) {
            initGeoSoftPrompt();
        } else if (getViewModel().requestLocationAccess()) {
            requestLocation();
        }
    }

    private final void savePermissionDeniedCountOrNavigateToAppInfo() {
        if (hasUserSeenPermissionPromptBefore()) {
            navigateToAppInfo();
        } else {
            setUserSawPermissionsPrompt();
        }
    }

    private final void setComposeView() {
        getViewPagerLegacy().setVisibility(8);
        getBottomTabLayout().setVisibility(8);
        getTabLayoutContainer().setVisibility(8);
        ViewPager2 viewPager2 = new ViewPager2(this);
        viewPager2.setOffscreenPageLimit(getBottomNavHelper().getItems().size() - 1);
        viewPager2.setAdapter(this.pagerAdapter);
        viewPager2.setUserInputEnabled(false);
        ViewPager2.AbstractC4859i onPageChangeCallback = getOnPageChangeCallback();
        if (onPageChangeCallback != null) {
            viewPager2.m23189g(onPageChangeCallback);
        }
        C84086k.m264625d(C4151y.m18797a(this), null, null, new PhoneLaunchActivity$setComposeView$1$2(this, null), 3, null);
        setViewPager(viewPager2);
        getComposeView().setContent(C76975c.m241306c(-1927492023, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.setComposeView.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1927492023, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.setComposeView.<anonymous> (PhoneLaunchActivity.kt:545)");
                }
                PhoneLaunchComposeKt.PhoneLaunchCompose(PhoneLaunchActivity.this.getBottomNavHelper(), PhoneLaunchActivity.this.getViewModel(), PhoneLaunchActivity.this.getViewPager(), PhoneLaunchActivity.this.getViewModel().getShouldShowBottomNav(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void setLegacyView() {
        getComposeView().setVisibility(8);
        setViewPager(getViewPagerLegacy());
        getViewPager().post(new Runnable() { // from class: com.expedia.bookings.launch.a
            @Override // java.lang.Runnable
            public final void run() {
                PhoneLaunchActivity.setLegacyView$lambda$14(this.f48587d);
            }
        });
        getViewPager().setOffscreenPageLimit(getBottomNavHelper().getItems().size() - 1);
        getViewPager().setAdapter(this.pagerAdapter);
        getViewPager().setUserInputEnabled(false);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C116222(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLegacyView$lambda$14(PhoneLaunchActivity phoneLaunchActivity) {
        ViewPager2 viewPager = phoneLaunchActivity.getViewPager();
        viewPager.setPadding(viewPager.getPaddingLeft(), viewPager.getPaddingTop(), viewPager.getPaddingRight(), phoneLaunchActivity.getTabLayoutContainer().getHeight());
    }

    private final void setUserSawPermissionsPrompt() {
        SettingUtilsWrapper settingUtilsWrapper = getSettingUtilsWrapper();
        String string = getString(C10001R.string.navigate_user_to_app_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        settingUtilsWrapper.save(string, true);
    }

    private final void setupBottomTabs() {
        new C19049b(getBottomTabLayout(), getViewPager(), true, false, new C19049b.b() { // from class: com.expedia.bookings.launch.b
            @Override // com.google.android.material.tabs.C19049b.b
            /* renamed from: a */
            public final void mo41260a(TabLayout.C19045f c19045f, int i14) {
                PhoneLaunchActivity.setupBottomTabs$lambda$27(this.f48592a, c19045f, i14);
            }
        }).m51714a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBottomTabs$lambda$27(PhoneLaunchActivity phoneLaunchActivity, TabLayout.C19045f tab, int i14) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        List<HomeScreenBottomNavItem> items = phoneLaunchActivity.getBottomNavHelper().getItems();
        if (items.size() <= i14) {
            phoneLaunchActivity.getViewModel().syncPages();
        } else {
            tab.m51705o(phoneLaunchActivity.getViewModel().getTabCustomViewByPosition(items.get(i14), phoneLaunchActivity));
        }
    }

    private final boolean shouldSetPermissionCounterAndNavigate(boolean hasPermission, String[] permissions) {
        Object obj;
        if (!hasPermission && getViewModel().shouldShowWarmStartGeoLocation()) {
            ArrayList arrayList = new ArrayList(permissions.length);
            for (String str : permissions) {
                arrayList.add(Boolean.valueOf(true ^ shouldShowRequestPermissionRationale(str)));
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                while (it.hasNext()) {
                    next = Boolean.valueOf(((Boolean) next).booleanValue() || ((Boolean) it.next()).booleanValue());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (BoolExtensionsKt.orFalse((Boolean) obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAndTrackDirectWordFromRedirectDialog() {
        getViewModel().trackRedirectNegativeFeedbackNoClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAndTrackInAppReviewPromptFromRedirectDialog() {
        getViewModel().trackRedirectNegativeFeedbackYesClick();
        showInAppReviewPrompt();
    }

    private final void showBlockingBannerIfApplicable() {
        if (getViewModel().shouldShowBlockingBanner()) {
            getBlockingBannerDialogFragmentFactory().create().show(getSupportFragmentManager(), "BLOCKING_BANNER_DIALOG");
        }
    }

    private final void showEnhancedPushPermissionPrompt() {
        getViewModel().trackPushPermissionEvent("App.Push.Permission.SoftPrompt.Impression");
        getPushPermissionView().setContent(C76975c.m241306c(-1108191948, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity.showEnhancedPushPermissionPrompt.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1108191948, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.showEnhancedPushPermissionPrompt.<anonymous> (PhoneLaunchActivity.kt:588)");
                }
                PhoneLaunchActivity phoneLaunchActivity = PhoneLaunchActivity.this;
                interfaceC3048a.mo12271u(211397455);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(phoneLaunchActivity);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new PhoneLaunchActivity$showEnhancedPushPermissionPrompt$1$1$1(phoneLaunchActivity);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Function0 function0 = (Function0) ((KFunction) objMo12199O);
                PhoneLaunchActivity phoneLaunchActivity2 = PhoneLaunchActivity.this;
                interfaceC3048a.mo12271u(211399568);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(phoneLaunchActivity2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new PhoneLaunchActivity$showEnhancedPushPermissionPrompt$1$2$1(phoneLaunchActivity2);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                PushNotificationsPermissionPromptKt.ShowPushNotificationsPermissionPrompt(function0, (Function1) ((KFunction) objMo12199O2), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void showInAppReviewPrompt() {
        getInAppReviewFactory().create(new Function2() { // from class: com.expedia.bookings.launch.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PhoneLaunchActivity.showInAppReviewPrompt$lambda$20(this.f48598d, (InterfaceC19173a) obj, (ReviewInfo) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInAppReviewPrompt$lambda$20(PhoneLaunchActivity phoneLaunchActivity, InterfaceC19173a reviewManager, ReviewInfo reviewInfo) {
        Intrinsics.checkNotNullParameter(reviewManager, "reviewManager");
        Intrinsics.checkNotNullParameter(reviewInfo, "reviewInfo");
        phoneLaunchActivity.getViewModel().trackRedirectNegativeFeedbackInAppReviewImpression();
        reviewManager.mo52212b(phoneLaunchActivity, reviewInfo);
        return Unit.f159932a;
    }

    private final void showLOBNotSupportedAlertMessage(Context context, CharSequence errorMessage, int confirmButtonResourceId) {
        new UDSAlertDialogBuilder(context).setMessage(errorMessage).setPositiveButton(confirmButtonResourceId, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.launch.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false).show();
    }

    private final void showProfileCompletenessDialog() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C116241(null), 3, null);
    }

    private final void showRecommendedUpdateBanner() {
        getViewModel().showRecommendedUpdateBanner();
        getViewModel().getAppUpgradeData().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$showRecommendedUpdateBanner$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    final SDUIAppUpgradeData sDUIAppUpgradeData = (SDUIAppUpgradeData) contentIfNotHandled;
                    ComposeView recommendedUpdateBanner = this.this$0.getRecommendedUpdateBanner();
                    final PhoneLaunchActivity phoneLaunchActivity = this.this$0;
                    recommendedUpdateBanner.setContent(C76975c.m241306c(-305844299, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$showRecommendedUpdateBanner$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-305844299, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.showRecommendedUpdateBanner.<anonymous>.<anonymous> (PhoneLaunchActivity.kt:503)");
                            }
                            SDUIAppUpgradeData sDUIAppUpgradeData2 = sDUIAppUpgradeData;
                            interfaceC3048a.mo12271u(-642842175);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(phoneLaunchActivity);
                            final PhoneLaunchActivity phoneLaunchActivity2 = phoneLaunchActivity;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0<Unit>() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$showRecommendedUpdateBanner$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.f159932a;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        phoneLaunchActivity2.getViewModel().onRecommendedUpdateBannerDismiss();
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            AppRecommendedUpdateBannerKt.AppRecommendedUpdateBanner(sDUIAppUpgradeData2, (Function0) objMo12199O, interfaceC3048a, SDUIAppUpgradeData.f83604c);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                }
            }
        });
    }

    private final void showRedirectNegativeFeedbackDialog() {
        if (!getViewModel().isRedirectNegativeFeedbackFeatureOn()) {
            showInAppReviewPrompt();
        } else {
            getViewModel().trackRedirectNegativeFeedbackDialogImpression();
            getRedirectNegativeFeedbackDialog().setContent(C76975c.m241306c(-397885100, true, new C116251()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showReviewDialogIfApplicable(boolean isAppLaunch, boolean shouldShowRedirectPrompt) {
        if (getViewModel().shouldShowReviewDialog(isAppLaunch)) {
            if (!getViewModel().isInAppReviewFeatureOn()) {
                getUserReviewRatingDialogFragmentFactory().create().show(getSupportFragmentManager(), "USER_REVIEW_DIALOG");
            } else if (shouldShowRedirectPrompt) {
                showRedirectNegativeFeedbackDialog();
            } else {
                showInAppReviewPrompt();
            }
        }
    }

    public static /* synthetic */ void showReviewDialogIfApplicable$default(PhoneLaunchActivity phoneLaunchActivity, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        phoneLaunchActivity.showReviewDialogIfApplicable(z14, z15);
    }

    private final void updateBadgeStatus() {
        if (getViewModel().shouldDisplayBadgeNotification()) {
            initLiveData();
        } else {
            getViewModel().resetBadgeNotifications();
        }
    }

    @Override // com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment.DoLogoutListener
    public void doLogout() {
        AccountSettingsFragment accountSettingsFragment;
        if (C10637Ui.isAdded(this.accountFragment) && (accountSettingsFragment = this.accountFragment) != null) {
            accountSettingsFragment.doLogout();
        }
        List<HomeScreenBottomNavItem> items = getBottomNavHelper().getItems();
        HomeScreenBottomNavItem homeScreenBottomNavItem = HomeScreenBottomNavItem.INBOX;
        if (items.contains(homeScreenBottomNavItem)) {
            Fragment fragment = getFragment(getBottomNavHelper().getItems().indexOf(homeScreenBottomNavItem));
            InboxVrboFragment inboxVrboFragment = fragment instanceof InboxVrboFragment ? (InboxVrboFragment) fragment : null;
            if (inboxVrboFragment != null) {
                inboxVrboFragment.onUserAccountRefreshed();
            }
        }
    }

    public final void geoSoftPromptConfig(boolean geoSoft) {
        if (geoSoft && !getViewModel().checkLocationPermission()) {
            getGeoSoftPromptFlags().incrementCountGeoSoftPrompt();
            getGeoLocationSoftPrompt().setContent(C76975c.m241306c(-873602336, true, new C116121()));
        } else if (getViewModel().showSoftPrompt()) {
            getGeoSoftPromptFlags().incrementCountGeoSoftPrompt();
        }
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        if (aBTestEvaluator != null) {
            return aBTestEvaluator;
        }
        Intrinsics.m123828w("abTestEvaluator");
        return null;
    }

    @NotNull
    public final AccountLoyaltySectionNewTracking getAccountLoyaltySectionTracking() {
        AccountLoyaltySectionNewTracking accountLoyaltySectionNewTracking = this.accountLoyaltySectionTracking;
        if (accountLoyaltySectionNewTracking != null) {
            return accountLoyaltySectionNewTracking;
        }
        Intrinsics.m123828w("accountLoyaltySectionTracking");
        return null;
    }

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        AffiliateTokenSource affiliateTokenSource = this.affiliateTokenSource;
        if (affiliateTokenSource != null) {
            return affiliateTokenSource;
        }
        Intrinsics.m123828w("affiliateTokenSource");
        return null;
    }

    @NotNull
    public final BadgeHelper getBadgeHelper() {
        BadgeHelper badgeHelper = this.badgeHelper;
        if (badgeHelper != null) {
            return badgeHelper;
        }
        Intrinsics.m123828w("badgeHelper");
        return null;
    }

    @NotNull
    public final BlockingBannerDialogFragmentFactory getBlockingBannerDialogFragmentFactory() {
        BlockingBannerDialogFragmentFactory blockingBannerDialogFragmentFactory = this.blockingBannerDialogFragmentFactory;
        if (blockingBannerDialogFragmentFactory != null) {
            return blockingBannerDialogFragmentFactory;
        }
        Intrinsics.m123828w("blockingBannerDialogFragmentFactory");
        return null;
    }

    @NotNull
    public final HomeScreenBottomNavHelper getBottomNavHelper() {
        HomeScreenBottomNavHelper homeScreenBottomNavHelper = this.bottomNavHelper;
        if (homeScreenBottomNavHelper != null) {
            return homeScreenBottomNavHelper;
        }
        Intrinsics.m123828w("bottomNavHelper");
        return null;
    }

    @NotNull
    public final TabLayout getBottomTabLayout() {
        return (TabLayout) this.bottomTabLayout.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        BrandNameSource brandNameSource = this.brandNameSource;
        if (brandNameSource != null) {
            return brandNameSource;
        }
        Intrinsics.m123828w("brandNameSource");
        return null;
    }

    @NotNull
    public final ChatBotUrlDialogFragmentFactory getChatBotUrlDialogFragmentFactory() {
        ChatBotUrlDialogFragmentFactory chatBotUrlDialogFragmentFactory = this.chatBotUrlDialogFragmentFactory;
        if (chatBotUrlDialogFragmentFactory != null) {
            return chatBotUrlDialogFragmentFactory;
        }
        Intrinsics.m123828w("chatBotUrlDialogFragmentFactory");
        return null;
    }

    @NotNull
    public final ChatBotWebViewLauncher getChatBotWebViewLauncher() {
        ChatBotWebViewLauncher chatBotWebViewLauncher = this.chatBotWebViewLauncher;
        if (chatBotWebViewLauncher != null) {
            return chatBotWebViewLauncher;
        }
        Intrinsics.m123828w("chatBotWebViewLauncher");
        return null;
    }

    @NotNull
    public final ComposeView getComposeView() {
        return (ComposeView) this.composeView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ConnectivityManager getConnectivityManager() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        Intrinsics.m123828w("connectivityManager");
        return null;
    }

    @NotNull
    public final DirectWordLauncher getDirectWordLauncher() {
        DirectWordLauncher directWordLauncher = this.directWordLauncher;
        if (directWordLauncher != null) {
            return directWordLauncher;
        }
        Intrinsics.m123828w("directWordLauncher");
        return null;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        FeatureSource featureSource = this.featureSource;
        if (featureSource != null) {
            return featureSource;
        }
        Intrinsics.m123828w("featureSource");
        return null;
    }

    @NoTestCoverageGenerated
    public final Fragment getFragment(int pos) {
        Fragment fragment = this.testFragment;
        if (fragment != null) {
            return fragment;
        }
        StorefrontPagerAdapter storefrontPagerAdapter = this.pagerAdapter;
        Long lValueOf = storefrontPagerAdapter != null ? Long.valueOf(storefrontPagerAdapter.getItemId(pos)) : null;
        if (lValueOf == null) {
            return null;
        }
        return getSupportFragmentManager().m18177o0(TAG + lValueOf);
    }

    @NotNull
    public final GeoSoftPromptFlags getGeoSoftPromptFlags() {
        GeoSoftPromptFlags geoSoftPromptFlags = this.geoSoftPromptFlags;
        if (geoSoftPromptFlags != null) {
            return geoSoftPromptFlags;
        }
        Intrinsics.m123828w("geoSoftPromptFlags");
        return null;
    }

    @NotNull
    public final InAppReviewFactory getInAppReviewFactory() {
        InAppReviewFactory inAppReviewFactory = this.inAppReviewFactory;
        if (inAppReviewFactory != null) {
            return inAppReviewFactory;
        }
        Intrinsics.m123828w("inAppReviewFactory");
        return null;
    }

    @NotNull
    public final LocationProvider getLocationProvider() {
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider != null) {
            return locationProvider;
        }
        Intrinsics.m123828w("locationProvider");
        return null;
    }

    @NotNull
    public final C33747p getNavController() {
        C33747p c33747p = this.navController;
        if (c33747p != null) {
            return c33747p;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final ConnectivityManager.NetworkCallback getNetworkCallback() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            return networkCallback;
        }
        Intrinsics.m123828w("networkCallback");
        return null;
    }

    @NotNull
    public final NetworkConnectivity getNetworkConnectivity() {
        NetworkConnectivity networkConnectivity = this.networkConnectivity;
        if (networkConnectivity != null) {
            return networkConnectivity;
        }
        Intrinsics.m123828w("networkConnectivity");
        return null;
    }

    @NotNull
    public final OnboardingController getOnboardingController() {
        OnboardingController onboardingController = this.onboardingController;
        if (onboardingController != null) {
            return onboardingController;
        }
        Intrinsics.m123828w("onboardingController");
        return null;
    }

    public final StorefrontPagerAdapter getPagerAdapter() {
        return this.pagerAdapter;
    }

    @NotNull
    public final SettingUtilsWrapper getSettingUtilsWrapper() {
        SettingUtilsWrapper settingUtilsWrapper = this.settingUtilsWrapper;
        if (settingUtilsWrapper != null) {
            return settingUtilsWrapper;
        }
        Intrinsics.m123828w("settingUtilsWrapper");
        return null;
    }

    @NotNull
    public final IShareUtils getShareUtil() {
        IShareUtils iShareUtils = this.shareUtil;
        if (iShareUtils != null) {
            return iShareUtils;
        }
        Intrinsics.m123828w("shareUtil");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final SnackbarProvider getSnackbarProvider() {
        SnackbarProvider snackbarProvider = this.snackbarProvider;
        if (snackbarProvider != null) {
            return snackbarProvider;
        }
        Intrinsics.m123828w("snackbarProvider");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final LinearLayout getTabLayoutContainer() {
        return (LinearLayout) this.tabLayoutContainer.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TabLayout.InterfaceC19043d getTabSelectedListener() {
        TabLayout.InterfaceC19043d interfaceC19043d = this.tabSelectedListener;
        if (interfaceC19043d != null) {
            return interfaceC19043d;
        }
        Intrinsics.m123828w("tabSelectedListener");
        return null;
    }

    public final Fragment getTestFragment() {
        return this.testFragment;
    }

    @NotNull
    public final TripsRouter getTripsRouter() {
        TripsRouter tripsRouter = this.tripsRouter;
        if (tripsRouter != null) {
            return tripsRouter;
        }
        Intrinsics.m123828w("tripsRouter");
        return null;
    }

    @NotNull
    public final ITripsTracking getTripsTracking() {
        ITripsTracking iTripsTracking = this.tripsTracking;
        if (iTripsTracking != null) {
            return iTripsTracking;
        }
        Intrinsics.m123828w("tripsTracking");
        return null;
    }

    @NotNull
    public final UniversalProfileContextProvider getUpContextProvider() {
        UniversalProfileContextProvider universalProfileContextProvider = this.upContextProvider;
        if (universalProfileContextProvider != null) {
            return universalProfileContextProvider;
        }
        Intrinsics.m123828w("upContextProvider");
        return null;
    }

    @NotNull
    public final IUserAccountRefresher getUserAccountRefresher() {
        IUserAccountRefresher iUserAccountRefresher = this.userAccountRefresher;
        if (iUserAccountRefresher != null) {
            return iUserAccountRefresher;
        }
        Intrinsics.m123828w("userAccountRefresher");
        return null;
    }

    @NotNull
    public final UserReviewRatingDialogFragmentFactory getUserReviewRatingDialogFragmentFactory() {
        UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory = this.userReviewRatingDialogFragmentFactory;
        if (userReviewRatingDialogFragmentFactory != null) {
            return userReviewRatingDialogFragmentFactory;
        }
        Intrinsics.m123828w("userReviewRatingDialogFragmentFactory");
        return null;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        IUserStateManager iUserStateManager = this.userStateManager;
        if (iUserStateManager != null) {
            return iUserStateManager;
        }
        Intrinsics.m123828w("userStateManager");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final ViewPager2 getViewPager() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            return viewPager2;
        }
        Intrinsics.m123828w("viewPager");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.fragments.AboutSectionFragment.AboutSectionFragmentListener
    public boolean onAboutRowClicked(int tag) {
        AccountSettingsFragment accountSettingsFragment = this.accountFragment;
        if (accountSettingsFragment != null) {
            return accountSettingsFragment.onAboutRowClicked(tag);
        }
        return false;
    }

    @Override // com.expedia.bookings.account.fragment.AccountSettingsFragment.AccountFragmentListener
    public void onAccountFragmentAttached(@NotNull AccountSettingsFragment frag) {
        Intrinsics.checkNotNullParameter(frag, "frag");
        this.accountFragment = frag;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 219) {
            getAccountLoyaltySectionTracking().trackAccountLoyaltyHistoryClose();
        } else {
            if (requestCode != 220) {
                return;
            }
            getAccountLoyaltySectionTracking().trackAccountLearnMoreClose();
        }
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener
    public void onChatBotUrlLoaded(DialogInterface dialog, @NotNull String url, @NotNull String title, @NotNull String pageName, String trackingPageName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (dialog != null) {
            dialog.dismiss();
        }
        getChatBotWebViewLauncher().launchChatBotWebView(this, url, title, pageName, null);
    }

    @Override // com.expedia.bookings.launch.Hilt_PhoneLaunchActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        Object serializableExtra;
        Window window;
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.activity_phone_launch);
        setAffiliatesClientContextInput();
        getViewModel().startHomePerformanceTracker();
        showBlockingBannerIfApplicable();
        StorefrontPagerAdapter storefrontPagerAdapter = new StorefrontPagerAdapter(this, false ? 1 : 0, 2, false ? 1 : 0);
        storefrontPagerAdapter.setMultipaneSupportEnabled(getViewModel().isTripsMultiPaneSupportApplicable());
        storefrontPagerAdapter.setTemplateTripListEnabled(getViewModel().isTemplateTripListEnabled());
        this.pagerAdapter = storefrontPagerAdapter;
        setContentView();
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo5022w(0.0f);
        }
        boolean z14 = savedInstanceState != null && savedInstanceState.getBoolean(Constants.TRAVEL_SHOP_FLAG, false);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(Codes.LOB_NOT_SUPPORTED, LineOfBusiness.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(Codes.LOB_NOT_SUPPORTED);
            if (!(serializableExtra2 instanceof LineOfBusiness)) {
                serializableExtra2 = null;
            }
            serializableExtra = (LineOfBusiness) serializableExtra2;
        }
        LineOfBusiness lineOfBusiness = (LineOfBusiness) serializableExtra;
        if (getIntent().hasExtra(CREDIT_CARD_ERROR_DIALOG)) {
            openCreditCardErrorDialog();
        } else if (!getIntent().getBooleanExtra(ARG_FORCE_SHOW_SHOP, false)) {
            if (getIntent().getBooleanExtra(ARG_FORCE_SHOW_ACCOUNT, false)) {
                gotoAccount();
            } else if (getIntent().getBooleanExtra(Constants.IS_INBOX_SCREEN, false)) {
                goToInbox();
            } else if (getIntent().hasExtra(ARG_TRIPS_DEEP_LINK_ACTION)) {
                Intent intent2 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                handleTripsDeepLinkActionExtra(intent2);
            } else if (lineOfBusiness != null) {
                int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
                String string = i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? "" : getString(PackageUtil.INSTANCE.packageTitle(new PointOfSaleProvider(this), getViewModel().provideTnLEvaluator())) : getString(C9867R.string.Flight) : getString(C9867R.string.Activity) : getString(C9867R.string.Car);
                Intrinsics.m123812g(string);
                CharSequence charSequenceM113657b = C37921a.m113651c(this, C9869R.string.lob_not_supported_error_message).m113662l("lob", string).m113657b();
                Intrinsics.m123812g(charSequenceM113657b);
                showLOBNotSupportedAlertMessage(this, charSequenceM113657b, C10001R.string.button_text_ok);
            } else if (getIntent().hasExtra(ARG_ITIN_NUM)) {
                Intent intent3 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                handleItinNumberExtra(intent3);
            } else if (getIntent().hasExtra(ARG_C2C_CODE)) {
                Intent intent4 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
                handleC2CCode(intent4);
            } else if (getIntent().hasExtra(ARG_EXTERNAL_NOTIFICATION)) {
                getViewModel().clearUnseenMessages();
                goToInbox();
            } else if (getIntent().hasExtra(ARG_COMMUNICATION_CENTER_ID)) {
                Intent intent5 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent5, "getIntent(...)");
                handleCommunicationCenterDeepLink(intent5);
            } else if (getIntent().hasExtra(HelpFeedbackBaseActivity.ARG_IS_HELP_CENTER)) {
                Intent intent6 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent6, "getIntent(...)");
                goToHelpCenter(intent6, getIntent().getStringExtra(HelpFeedbackBaseActivity.ARG_HELP_CENTER_DEEP_LINK));
            }
        }
        if (getIntent().hasExtra("AFFILIATE_TOKEN")) {
            Intent intent7 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent7, "getIntent(...)");
            handleAffiliateDeepLink(intent7);
        }
        if (getIntent().hasExtra(Constants.ARG_AFFILIATE_SHOP_DEEPLINK) && !z14) {
            handleAffiliateShopDeepLink(getIntent());
        }
        if (getIntent().hasExtra(Constants.ARG_AFFILIATE_VIEW_MORE_SHOPS_DEEPLINK)) {
            getViewModel().getAffiliateShopDeepLinkHandler().handleAffiliateViewMoreShopsDeepLink(this);
        }
        new GooglePlayServicesDialog(this).startChecking();
        addOnBackPressedCallback();
        if (getProfileCompletenessDialogViewModel().shouldShowProfileCompletenessDialog()) {
            showProfileCompletenessDialog();
        }
        if (getViewModel().shouldRequestPushNotificationsPermissionFromSoftPrompt()) {
            showEnhancedPushPermissionPrompt();
        } else if (getViewModel().shouldRequestPushNotificationsPermissionFromSystemPrompt()) {
            PermissionsUtils.INSTANCE.requestPostNotificationsPermission(this);
        } else {
            resolveWhichGeolocationPromptToDisplay();
        }
        getViewModel().trackLaunch(getViewModel().checkLocationPermission(), getLocationProvider().getLastLocation().getValue());
        showReviewDialogIfApplicable(true, true);
        setupBottomTabs();
        getViewModel().getUserTraceId();
        updateBadgeStatus();
        showRecommendedUpdateBanner();
        getViewModel().getNavigateToTripsTab().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$onCreate$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                    StorefrontPagerAdapter pagerAdapter = this.this$0.getPagerAdapter();
                    if (pagerAdapter != null) {
                        pagerAdapter.addLifecycleObserver(new TripsNavHostDeepLinkEventObserver(this.this$0.getUserStateManager(), this.this$0.getSignInLauncher(), this.this$0.getTripsRouter(), tripsAction, new WeakReference(this.this$0)));
                    }
                    this.this$0.gotoItineraries();
                }
            }
        });
        getViewModel().getNavigateToProfileTab().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$onCreate$$inlined$observeEvent$2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.gotoAccount();
                }
            }
        });
        getViewModel().initializeTripsOfflineWorker();
        getViewModel().getGoToSignIn().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$onCreate$$inlined$observeEvent$3
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.getSignInLauncher().goToSignIn(this.this$0, new SignInOptions(false, false, null, false, null, null, 54, null));
                }
            }
        });
        getViewModel().getShowC2CToast().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$onCreate$$inlined$observeEvent$4
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    String str = (String) contentIfNotHandled;
                    PhoneLaunchFragment phoneLaunchFragment = this.this$0.phoneLaunchFragment;
                    if (phoneLaunchFragment != null) {
                        phoneLaunchFragment.refreshState();
                    }
                    this.this$0.showSnackbar(new SnackbarViewModel(str, null, 0, null, null, null, 62, null));
                }
            }
        });
        getViewModel().showAppUpdateDialogIfEligible(this.appUpdateLauncher);
        Object applicationContext = getApplicationContext();
        BuildConfigProvider buildConfigProvider = applicationContext instanceof BuildConfigProvider ? (BuildConfigProvider) applicationContext : null;
        if (buildConfigProvider != null) {
            if ((DebugUtils.isLegacyBrand(buildConfigProvider) || DebugUtils.isVrboBrand(buildConfigProvider)) && (window = getWindow()) != null) {
                window.setSoftInputMode(16);
            }
        }
    }

    @Override // com.expedia.bookings.launch.Hilt_PhoneLaunchActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        PhoneLaunchFragment.INSTANCE.setHomePageIsLoaded(false);
        HotelPresenter.INSTANCE.setPdpIsLoaded(false);
        PicassoHelper.numImages = 0;
        this.accountFragment = null;
        this.phoneLaunchFragment = null;
        getViewPager().setAdapter(null);
        StorefrontPagerAdapter storefrontPagerAdapter = this.pagerAdapter;
        if (storefrontPagerAdapter != null) {
            storefrontPagerAdapter.onDestroy();
            this.pagerAdapter = null;
        }
        super.onDestroy();
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener
    public void onError(DialogInterface dialog, @NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        if (dialog != null) {
            dialog.dismiss();
        }
        showSnackbar(new SnackbarViewModel(null, Integer.valueOf(C9867R.string.sdui_snackbar_error_default), 0, null, null, null, 61, null));
    }

    @Override // com.expedia.bookings.launch.interfaces.UserHasSuccessfullyJoinedBonusPlus
    public void onJoinBonusPlusSuccess() {
        if (C10637Ui.isAdded(this.phoneLaunchFragment)) {
            UserLoyaltyMembershipInfoImpl userLoyaltyMembershipInfoImpl = new UserLoyaltyMembershipInfoImpl();
            userLoyaltyMembershipInfoImpl.setLoyaltyMembershipTier(LoyaltyMembershipTier.BASE);
            IUser user = getUserStateManager().getUserSource().getUser();
            if (user != null) {
                user.setLoyaltyMembershipInformation(userLoyaltyMembershipInfoImpl);
            }
            PhoneLaunchFragment phoneLaunchFragment = this.phoneLaunchFragment;
            if (phoneLaunchFragment != null) {
                phoneLaunchFragment.refreshState();
            }
        }
    }

    @Override // com.expedia.bookings.launch.interfaces.UserHasSuccessfullyJoinedRewards
    public void onJoinRewardsSuccess() {
        if (C10637Ui.isAdded(this.phoneLaunchFragment)) {
            UserLoyaltyMembershipInfoImpl userLoyaltyMembershipInfoImpl = new UserLoyaltyMembershipInfoImpl();
            userLoyaltyMembershipInfoImpl.setLoyaltyMembershipTier(LoyaltyMembershipTier.BASE);
            IUser user = getUserStateManager().getUserSource().getUser();
            if (user != null) {
                user.setLoyaltyMembershipInformation(userLoyaltyMembershipInfoImpl);
            }
            PhoneLaunchFragment phoneLaunchFragment = this.phoneLaunchFragment;
            if (phoneLaunchFragment != null) {
                phoneLaunchFragment.refreshState();
            }
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragment.LaunchFragmentListener
    public void onLaunchFragmentAttached(@NotNull PhoneLaunchFragment frag) {
        Intrinsics.checkNotNullParameter(frag, "frag");
        this.phoneLaunchFragment = frag;
    }

    @Override // com.expedia.bookings.androidcommon.fragments.CopyrightFragment.CopyrightFragmentListener
    public void onLogoClick() {
        AccountSettingsFragment accountSettingsFragment = this.accountFragment;
        if (accountSettingsFragment != null) {
            accountSettingsFragment.onCopyrightLogoClick();
        }
    }

    @Override // com.expedia.bookings.androidcommon.fragments.CopyrightFragment.CopyrightFragmentListener
    public boolean onLogoLongClick() {
        return false;
    }

    @Override // com.expedia.bookings.utils.AboutUtils.CountrySelectDialogListener
    public void onNewCountrySelected(int pointOfSaleId) {
        if (getBottomNavHelper().getItems().get(getViewPager().getCurrentItem()) == HomeScreenBottomNavItem.TRIPS) {
            getTripsTracking().trackItinChangePOS();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (intent.hasExtra(ARG_EXTERNAL_NOTIFICATION)) {
            getViewModel().clearUnseenMessages();
            goToInbox();
            return;
        }
        if (intent.hasExtra(ARG_COMMUNICATION_CENTER_ID)) {
            handleCommunicationCenterDeepLink(intent);
            return;
        }
        if (intent.hasExtra(CREDIT_CARD_ERROR_DIALOG)) {
            openCreditCardErrorDialog();
            return;
        }
        if (intent.getBooleanExtra(ARG_FORCE_SHOW_SHOP, false)) {
            getViewPager().m23192j(getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.HOME), false);
            return;
        }
        if (intent.hasExtra(ARG_TRIPS_DEEP_LINK_ACTION)) {
            handleTripsDeepLinkActionExtra(intent);
            return;
        }
        if (intent.getBooleanExtra(ARG_FORCE_SHOW_ITIN, false)) {
            if (intent.getBooleanExtra(ARG_IS_FROM_CONFIRMATION, false)) {
                getViewModel().showOnboardingIfEligible(new Function0() { // from class: com.expedia.bookings.launch.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneLaunchActivity.onNewIntent$lambda$19(this.f48602d);
                    }
                });
                if (intent.hasExtra(ARG_ITIN_NUM)) {
                    handleItinNumberExtra(intent);
                    return;
                } else {
                    getViewModel().navigateAfterItinConfirmation(intent.getStringExtra(ARG_TRIP_ID));
                    showReviewDialogIfApplicable(false, false);
                    return;
                }
            }
            return;
        }
        if (intent.getBooleanExtra(ARG_FORCE_SHOW_ACCOUNT, false)) {
            gotoAccount();
            return;
        }
        String stringExtra = intent.getStringExtra(ARG_FORCE_SHOW_ITIN_FROM_SHARED_TRIP);
        if (stringExtra != null && stringExtra.length() != 0) {
            goToTripListFromSharedTrip();
            return;
        }
        if (intent.hasExtra(ARG_C2C_CODE)) {
            handleC2CCode(intent);
            return;
        }
        if (intent.hasExtra("AFFILIATE_TOKEN")) {
            handleAffiliateDeepLink(intent);
            return;
        }
        if (intent.hasExtra(Constants.ARG_AFFILIATE_SHOP_DEEPLINK)) {
            handleAffiliateShopDeepLink(intent);
            return;
        }
        if (intent.hasExtra(Constants.ARG_AFFILIATE_VIEW_MORE_SHOPS_DEEPLINK)) {
            getViewModel().getAffiliateShopDeepLinkHandler().handleAffiliateViewMoreShopsDeepLink(this);
        } else if (intent.hasExtra(HelpFeedbackBaseActivity.ARG_IS_HELP_CENTER)) {
            goToHelpCenter(intent, intent.getStringExtra(HelpFeedbackBaseActivity.ARG_HELP_CENTER_DEEP_LINK));
        } else if (intent.getBooleanExtra(Constants.IS_INBOX_SCREEN, false)) {
            goToInbox();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        InterfaceC84046b2 interfaceC84046b2 = this.tabSelectedJob;
        if (interfaceC84046b2 == null) {
            Intrinsics.m123828w("tabSelectedJob");
            interfaceC84046b2 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        InterfaceC84046b2 interfaceC84046b22 = this.onTabSelectedJob;
        if (interfaceC84046b22 == null) {
            Intrinsics.m123828w("onTabSelectedJob");
            interfaceC84046b22 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        InterfaceC84046b2 interfaceC84046b23 = this.onTabUnselectedJob;
        if (interfaceC84046b23 == null) {
            Intrinsics.m123828w("onTabUnselectedJob");
            interfaceC84046b23 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
        InterfaceC84046b2 interfaceC84046b24 = this.onTabReselectedJob;
        if (interfaceC84046b24 == null) {
            Intrinsics.m123828w("onTabReselectedJob");
            interfaceC84046b24 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b24, null, 1, null);
        InterfaceC84046b2 interfaceC84046b25 = this.onTabChangedJob;
        if (interfaceC84046b25 == null) {
            Intrinsics.m123828w("onTabChangedJob");
            interfaceC84046b25 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b25, null, 1, null);
    }

    @Override // com.expedia.bookings.dialog.ClearPrivateDataDialog.ClearPrivateDataDialogListener
    public void onPrivateDataCleared() {
        AccountSettingsFragment accountSettingsFragment = this.accountFragment;
        if (accountSettingsFragment != null) {
            accountSettingsFragment.onPrivateDataCleared();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        boolean z14 = false;
        if (requestCode == 7) {
            Integer numM123237W = ArraysKt___ArraysKt.m123237W(grantResults);
            if (numM123237W != null && numM123237W.intValue() == 0) {
                z14 = true;
            }
            getViewModel().onLocationPermissionResponse(z14);
            OmnitureTracking.trackLocationNativePrompt(z14);
            if (shouldSetPermissionCounterAndNavigate(z14, permissions)) {
                savePermissionDeniedCountOrNavigateToAppInfo();
                return;
            }
            return;
        }
        if (requestCode != 308) {
            return;
        }
        getViewModel().trackPushPermissionEvent("App.Push.Permission.SystemPrompt.Impression");
        Integer numM123237W2 = ArraysKt___ArraysKt.m123237W(grantResults);
        if (numM123237W2 != null && numM123237W2.intValue() == 0) {
            z14 = true;
        }
        getViewModel().reactToPushPermissionDecision(z14);
        if (z14) {
            getViewModel().trackPushPermissionEvent("App.Push.Permission.SystemPrompt.Allow.Click");
        } else {
            getViewModel().trackPushPermissionEvent("App.Push.Permission.SystemPrompt.NoThanks.Click");
        }
        resolveWhichGeolocationPromptToDisplay();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        int iIndexOf = getBottomNavHelper().getItems().indexOf(HomeScreenBottomNavItem.TRIPS);
        if (iIndexOf != -1) {
            StorefrontPagerAdapter storefrontPagerAdapter = this.pagerAdapter;
            if (storefrontPagerAdapter != null) {
                Fragment fragment = getFragment(iIndexOf);
                storefrontPagerAdapter.setNavHostFragment(fragment instanceof NavHostFragment ? (NavHostFragment) fragment : null);
            }
            StorefrontPagerAdapter storefrontPagerAdapter2 = this.pagerAdapter;
            if (storefrontPagerAdapter2 != null) {
                storefrontPagerAdapter2.setTripsNavHostFragment(getFragment(iIndexOf));
            }
        }
        if (getViewModel().isBottomNavComposeEnabled()) {
            getViewModel().setTabIndex(savedInstanceState.getInt(LAST_TAB_INDEX_ITEM));
            getViewPager().m23192j(getViewModel().getViewPagerTabIndex().getValue().intValue(), false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getViewModel().stopAppStartupTracking();
        this.tabSelectedJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116131(null), 3, null);
        this.onTabSelectedJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116142(null), 3, null);
        this.onTabUnselectedJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116153(null), 3, null);
        this.onTabReselectedJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116164(null), 3, null);
        this.onTabChangedJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116175(null), 3, null);
        getViewModel().resumeAppUpdateIfInProgress(this.appUpdateLauncher);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (getViewModel().isBottomNavComposeEnabled()) {
            outState.putInt(LAST_TAB_INDEX_ITEM, getViewModel().getViewPagerTabIndex().getValue().intValue());
        }
        outState.putBoolean(Constants.TRAVEL_SHOP_FLAG, true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        getBottomTabLayout().m51637h(getTabSelectedListener());
        this.goToItinJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116181(null), 3, null);
        refreshAccount();
        getConnectivityManager().registerDefaultNetworkCallback(getNetworkCallback());
        this.snackbarJob = C84086k.m264625d(C4151y.m18797a(this), null, null, new C116192(null), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getBottomTabLayout().m51620K(getTabSelectedListener());
        InterfaceC84046b2 interfaceC84046b2 = this.goToItinJob;
        if (interfaceC84046b2 == null) {
            Intrinsics.m123828w("goToItinJob");
            interfaceC84046b2 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        try {
            getConnectivityManager().unregisterNetworkCallback(getNetworkCallback());
        } catch (Exception unused) {
        }
        InterfaceC84046b2 interfaceC84046b22 = this.snackbarJob;
        if (interfaceC84046b22 == null) {
            Intrinsics.m123828w("snackbarJob");
            interfaceC84046b22 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsShareDialogListener
    public void onTripsError(DialogInterface dialog, @NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        if (dialog != null) {
            dialog.dismiss();
        }
        showSnackbar(new SnackbarViewModel(null, Integer.valueOf(C9867R.string.sdui_snackbar_error_default), 0, null, null, null, 61, null));
        getViewModel().trackInviteToYourTripError();
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsShareDialogListener
    public void onTripsInviteFetched(DialogInterface dialog, @NotNull ShareParams shareParams) {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        if (dialog != null) {
            dialog.dismiss();
        }
        launchShareSheet(shareParams);
    }

    @Override // com.expedia.bookings.androidcommon.location.LocationRequester
    public void requestLocation() {
        PermissionsUtils.INSTANCE.requestLocationPermission(this);
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setAccountLoyaltySectionTracking(@NotNull AccountLoyaltySectionNewTracking accountLoyaltySectionNewTracking) {
        Intrinsics.checkNotNullParameter(accountLoyaltySectionNewTracking, "<set-?>");
        this.accountLoyaltySectionTracking = accountLoyaltySectionNewTracking;
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }

    public final void setAffiliatesClientContextInput() {
        PhoneLaunchActivityViewModel viewModel = getViewModel();
        String token = getAffiliateTokenSource().getToken();
        viewModel.fetchAffiliateToken(!(token == null || token.length() == 0));
        String token2 = getAffiliateTokenSource().getToken();
        if (token2 == null || token2.length() == 0) {
            return;
        }
        C36771f4 c36771f4 = C36771f4.f141304a;
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        c36771f4.m110180k(new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, bVar.m146518b(new AffiliatesPartnerContextInput(bVar.m146518b(getAffiliateTokenSource().getToken()))), 15, null)).m110312a());
    }

    public final void setBadgeHelper(@NotNull BadgeHelper badgeHelper) {
        Intrinsics.checkNotNullParameter(badgeHelper, "<set-?>");
        this.badgeHelper = badgeHelper;
    }

    public final void setBlockingBannerDialogFragmentFactory(@NotNull BlockingBannerDialogFragmentFactory blockingBannerDialogFragmentFactory) {
        Intrinsics.checkNotNullParameter(blockingBannerDialogFragmentFactory, "<set-?>");
        this.blockingBannerDialogFragmentFactory = blockingBannerDialogFragmentFactory;
    }

    public final void setBottomNavHelper(@NotNull HomeScreenBottomNavHelper homeScreenBottomNavHelper) {
        Intrinsics.checkNotNullParameter(homeScreenBottomNavHelper, "<set-?>");
        this.bottomNavHelper = homeScreenBottomNavHelper;
    }

    public final void setBrandNameSource(@NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(brandNameSource, "<set-?>");
        this.brandNameSource = brandNameSource;
    }

    public final void setChatBotUrlDialogFragmentFactory(@NotNull ChatBotUrlDialogFragmentFactory chatBotUrlDialogFragmentFactory) {
        Intrinsics.checkNotNullParameter(chatBotUrlDialogFragmentFactory, "<set-?>");
        this.chatBotUrlDialogFragmentFactory = chatBotUrlDialogFragmentFactory;
    }

    public final void setChatBotWebViewLauncher(@NotNull ChatBotWebViewLauncher chatBotWebViewLauncher) {
        Intrinsics.checkNotNullParameter(chatBotWebViewLauncher, "<set-?>");
        this.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }

    public final void setConnectivityManager(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<set-?>");
        this.connectivityManager = connectivityManager;
    }

    public final void setContentView() {
        if (getViewModel().isBottomNavComposeEnabled()) {
            setComposeView();
        } else {
            setLegacyView();
        }
    }

    public final void setDirectWordLauncher(@NotNull DirectWordLauncher directWordLauncher) {
        Intrinsics.checkNotNullParameter(directWordLauncher, "<set-?>");
        this.directWordLauncher = directWordLauncher;
    }

    public final void setFeatureSource(@NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(featureSource, "<set-?>");
        this.featureSource = featureSource;
    }

    public final void setGeoSoftPromptFlags(@NotNull GeoSoftPromptFlags geoSoftPromptFlags) {
        Intrinsics.checkNotNullParameter(geoSoftPromptFlags, "<set-?>");
        this.geoSoftPromptFlags = geoSoftPromptFlags;
    }

    public final void setInAppReviewFactory(@NotNull InAppReviewFactory inAppReviewFactory) {
        Intrinsics.checkNotNullParameter(inAppReviewFactory, "<set-?>");
        this.inAppReviewFactory = inAppReviewFactory;
    }

    public final void setLocationProvider(@NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(locationProvider, "<set-?>");
        this.locationProvider = locationProvider;
    }

    public final void setNavController(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<set-?>");
        this.navController = c33747p;
    }

    public final void setNetworkCallback(@NotNull ConnectivityManager.NetworkCallback networkCallback) {
        Intrinsics.checkNotNullParameter(networkCallback, "<set-?>");
        this.networkCallback = networkCallback;
    }

    public final void setNetworkConnectivity(@NotNull NetworkConnectivity networkConnectivity) {
        Intrinsics.checkNotNullParameter(networkConnectivity, "<set-?>");
        this.networkConnectivity = networkConnectivity;
    }

    public final void setOnboardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onboardingController = onboardingController;
    }

    public final void setPagerAdapter(StorefrontPagerAdapter storefrontPagerAdapter) {
        this.pagerAdapter = storefrontPagerAdapter;
    }

    public final void setSettingUtilsWrapper(@NotNull SettingUtilsWrapper settingUtilsWrapper) {
        Intrinsics.checkNotNullParameter(settingUtilsWrapper, "<set-?>");
        this.settingUtilsWrapper = settingUtilsWrapper;
    }

    public final void setShareUtil(@NotNull IShareUtils iShareUtils) {
        Intrinsics.checkNotNullParameter(iShareUtils, "<set-?>");
        this.shareUtil = iShareUtils;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }

    public final void setSnackbarProvider(@NotNull SnackbarProvider snackbarProvider) {
        Intrinsics.checkNotNullParameter(snackbarProvider, "<set-?>");
        this.snackbarProvider = snackbarProvider;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setTabSelectedListener(@NotNull TabLayout.InterfaceC19043d interfaceC19043d) {
        Intrinsics.checkNotNullParameter(interfaceC19043d, "<set-?>");
        this.tabSelectedListener = interfaceC19043d;
    }

    public final void setTestFragment(Fragment fragment) {
        this.testFragment = fragment;
    }

    public final void setTripsRouter(@NotNull TripsRouter tripsRouter) {
        Intrinsics.checkNotNullParameter(tripsRouter, "<set-?>");
        this.tripsRouter = tripsRouter;
    }

    public final void setTripsTracking(@NotNull ITripsTracking iTripsTracking) {
        Intrinsics.checkNotNullParameter(iTripsTracking, "<set-?>");
        this.tripsTracking = iTripsTracking;
    }

    public final void setUpContextProvider(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "<set-?>");
        this.upContextProvider = universalProfileContextProvider;
    }

    public final void setUserAccountRefresher(@NotNull IUserAccountRefresher iUserAccountRefresher) {
        Intrinsics.checkNotNullParameter(iUserAccountRefresher, "<set-?>");
        this.userAccountRefresher = iUserAccountRefresher;
    }

    public final void setUserReviewRatingDialogFragmentFactory(@NotNull UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory) {
        Intrinsics.checkNotNullParameter(userReviewRatingDialogFragmentFactory, "<set-?>");
        this.userReviewRatingDialogFragmentFactory = userReviewRatingDialogFragmentFactory;
    }

    public final void setUserStateManager(@NotNull IUserStateManager iUserStateManager) {
        Intrinsics.checkNotNullParameter(iUserStateManager, "<set-?>");
        this.userStateManager = iUserStateManager;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setViewPager(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "<set-?>");
        this.viewPager = viewPager2;
    }

    @Override // com.expedia.trips.common.navigation.TripsBottomNavigationBarVisibilityListener, com.expedia.search.utils.SearchBottomNavigationBarVisibilityListener
    public void showBottomNavigationBar(boolean shouldShow) {
        if (getViewModel().isBottomNavComposeEnabled()) {
            if (shouldShow == getViewModel().getShouldShowBottomNav().getValue().booleanValue()) {
                return;
            }
            getViewModel().getShouldShowBottomNav().setValue(Boolean.valueOf(shouldShow));
        } else {
            if (shouldShow == (getTabLayoutContainer().getVisibility() == 0)) {
                return;
            }
            ViewPager2 viewPager = getViewPager();
            viewPager.setPadding(viewPager.getPaddingLeft(), viewPager.getPaddingTop(), viewPager.getPaddingRight(), shouldShow ? getTabLayoutContainer().getHeight() : 0);
            ViewAnimationsKt.animateVisibility(getTabLayoutContainer(), shouldShow);
        }
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarShower
    public void showSnackbar(@NotNull SnackbarViewModel snackbar) {
        View viewM51527J;
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        if (snackbar.getAnchorView() == null) {
            snackbar = getViewModel().isBottomNavComposeEnabled() ? SnackbarViewModel.copy$default(snackbar, null, null, 0, getComposeView().getChildAt(1), null, null, 55, null) : SnackbarViewModel.copy$default(snackbar, null, null, 0, getBottomTabLayout(), null, null, 55, null);
        }
        Snackbar snackbarMake = getSnackbarProvider().make(getRootLayout(), snackbar);
        if (getViewModel().isBottomNavComposeEnabled()) {
            ViewGroup.LayoutParams layoutParams = (snackbarMake == null || (viewM51527J = snackbarMake.m51527J()) == null) ? null : viewM51527J.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.setMargins(16, 0, 16, getDptoInt(this, 70));
            snackbarMake.m51527J().setLayoutParams(layoutParams2);
        }
        if (snackbarMake != null) {
            snackbarMake.mo51544a0();
        }
    }

    public static /* synthetic */ void getTestFragment$annotations() {
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }

    @Override // com.expedia.bookings.dialog.ClearPrivateDataDialog.ClearPrivateDataDialogListener
    public void onDialogCancel() {
    }
}
