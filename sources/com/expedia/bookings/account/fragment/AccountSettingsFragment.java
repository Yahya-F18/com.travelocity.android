package com.expedia.bookings.account.fragment;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4126q;
import com.expedia.account.user.IUserStateManager;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.account.AppThemeSelectorView;
import com.expedia.bookings.account.AppThemeSelectorViewModel;
import com.expedia.bookings.account.ClearRecentSearchesDialogFragment;
import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.fragments.AboutSectionFragment;
import com.expedia.bookings.androidcommon.fragments.CopyrightFragment;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.HtmlUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.dialog.ClearPrivateDataDialog;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.fragment.AboutSectionWithCustomLayoutFragment;
import com.expedia.bookings.fragment.AccountLoyaltySectionFragment;
import com.expedia.bookings.fragment.AccountLoyaltySectionNewFragment;
import com.expedia.bookings.fragment.FragmentDependencyInjector;
import com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment;
import com.expedia.bookings.launch.directword.AccountDirectWordViewModel;
import com.expedia.bookings.launch.directword.AccountDirectWordViewModelFactory;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.platformfeatures.user.Traveler;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity;
import com.expedia.bookings.profile.ProfileAccountSettingsUtil;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.loyalty.LoyaltyManualAdjustmentSummary;
import com.expedia.bookings.services.loyalty.LoyaltyService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.bookings.utils.DebugMenu;
import com.expedia.bookings.utils.DebugMenuFactory;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookings.widget.POSView;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expedia.p148vm.AccountSettingsFragmentViewModel;
import com.expedia.p148vm.POSViewModel;
import com.expedia.profile.C17494R;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import hz2.C33416e;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.C53513x2;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import vt3.C78332b;
import vv1.C78440j;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: AccountSettingsFragment.kt */
@Metadata(m122959d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Á\u00012\u00020\u00012\u00020\u0002:\nÂ\u0001Ã\u0001Ä\u0001Å\u0001Á\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u0019\u0010!\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u001f\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00012\u0006\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u00100J#\u00103\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u0010\u0019J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010\u0019J\u000f\u0010;\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010\u0019J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010)J\u0017\u0010?\u001a\u00020\u00052\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J-\u0010F\u001a\u0004\u0018\u00010\u000e2\u0006\u0010B\u001a\u00020A2\b\u00102\u001a\u0004\u0018\u00010C2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010\u0004J!\u0010I\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000e2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0005H\u0016¢\u0006\u0004\bK\u0010\u0004J\u000f\u0010L\u001a\u00020\u0005H\u0016¢\u0006\u0004\bL\u0010\u0004J\u000f\u0010M\u001a\u00020\u0005H\u0016¢\u0006\u0004\bM\u0010\u0004J\u000f\u0010N\u001a\u00020\u0005H\u0016¢\u0006\u0004\bN\u0010\u0004J\r\u0010O\u001a\u00020\u0005¢\u0006\u0004\bO\u0010\u0004J\r\u0010P\u001a\u00020\u0005¢\u0006\u0004\bP\u0010\u0004J\u000f\u0010Q\u001a\u00020\u0013H\u0007¢\u0006\u0004\bQ\u0010\u001cJ\u0015\u0010R\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\bR\u0010)J\u0015\u0010S\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\bS\u0010)J\u0015\u0010T\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020\u00172\u0006\u0010X\u001a\u000201¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0005¢\u0006\u0004\b[\u0010\u0004J\r\u0010\\\u001a\u00020\u0005¢\u0006\u0004\b\\\u0010\u0004R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010bR\u0018\u0010h\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010bR\u0018\u0010i\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010bR\u001b\u0010o\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010l\u001a\u0004\br\u0010sR\u001b\u0010w\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010l\u001a\u0004\bv\u0010sR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010l\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010l\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0086\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010l\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u0089\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010l\u001a\u0006\b\u0088\u0001\u0010\u0085\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R1\u0010\u0096\u0001\u001a\u00020\u00172\u0007\u0010\u0091\u0001\u001a\u00020\u00178B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010\u0019\"\u0005\b\u0095\u0001\u0010)R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R*\u0010¦\u0001\u001a\u00030¥\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R,\u0010¸\u0001\u001a\u0012\u0012\r\u0012\u000b ·\u0001*\u0004\u0018\u000107070¶\u00018\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R!\u0010¼\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001¨\u0006Æ\u0001"}, m122960d2 = {"Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "<init>", "()V", "", "showDebugAlertDialog", "showAppThemeDialog", "Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", "appThemeViewModel", "updateRowTextAndApplyThemeSelection", "(Lcom/expedia/bookings/account/AppThemeSelectorViewModel;)V", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "getAlertDialogWithListView", "(Landroid/app/Activity;)Landroid/view/View;", "setupClickstreamEventDebuggerSheet", "setUpNotificationBanner", "", "link", "handleLinkClick", "(Ljava/lang/String;)V", "", "isDoNotSellMyPersonalInformationEnabled", "()Z", "showCountrySelector", "getCountryDescription", "()Ljava/lang/String;", "getCopyrightString", "adjustLoggedInViews", "Lcom/expedia/bookings/fragment/AccountLoyaltySectionFragment;", "freshAccountLoyaltySectionFragment", "subscribeToFragmentViewCreatedState", "(Lcom/expedia/bookings/fragment/AccountLoyaltySectionFragment;)V", "updateLoyaltySectionData", "isUserAuthenticated", "isNewAccountSectionEnabled", "changeAccountSectionVisibility", "(ZZ)V", "setupAccountSectionRowForNewAccountSectionDesign", "(Z)V", "view", "setupCurrencyAndPOS", "(Landroid/view/View;)V", "fragment", "show", "changeFragmentVisibility", "(Landroidx/fragment/app/Fragment;Z)V", "", "container", "replaceFragment", "(Landroidx/fragment/app/Fragment;I)V", "getIfShouldShowNewAccountSectionDesign", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/services/loyalty/LoyaltyManualAdjustmentSummary;", "createLoyaltyObserver", "()Lio/reactivex/rxjava3/observers/c;", "shouldShowAccountCoupons", "shouldShowClassicAccountPagesInSettings", "updateDeleteButtonUI", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDetach", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onUserAccountRefreshed", "onUserAccountRefreshFailed", "doLogout", "onPrivateDataCleared", "getPOSSpecificWebsiteSupportString", "adjustToolBar", "loadAccountLoyaltySectionFragment", "doesLoyaltyFragmentNeedToBeUpdated", "(Z)Z", "getNewLoyaltyFragment", "(Z)Lcom/expedia/bookings/fragment/AccountLoyaltySectionFragment;", "id", "onAboutRowClicked", "(I)Z", "smoothScrollToTop", "onCopyrightLogoClick", "Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment;", "accountFragment", "Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment;", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment;", "appSettingsFragment", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment;", "supportFragment", "Lcom/expedia/bookings/androidcommon/fragments/CopyrightFragment;", "copyrightFragment", "Lcom/expedia/bookings/androidcommon/fragments/CopyrightFragment;", "legalFragment", "debugFragment", "communicateFragment", "Landroid/widget/ScrollView;", "scrollContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getScrollContainer", "()Landroid/widget/ScrollView;", "scrollContainer", "Lcom/expedia/android/design/component/UDSButton;", "signInButton$delegate", "getSignInButton", "()Lcom/expedia/android/design/component/UDSButton;", "signInButton", "signOutButton$delegate", "getSignOutButton", "signOutButton", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroid/widget/FrameLayout;", "deleteButtonContainer$delegate", "getDeleteButtonContainer", "()Landroid/widget/FrameLayout;", "deleteButtonContainer", "Landroidx/compose/ui/platform/ComposeView;", "bannerComposeView$delegate", "getBannerComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "bannerComposeView", "clickstreamDebuggerSheetComposeView$delegate", "getClickstreamDebuggerSheetComposeView", "clickstreamDebuggerSheetComposeView", "accountLoyaltySectionFragment", "Lcom/expedia/bookings/fragment/AccountLoyaltySectionFragment;", "shouldShowNewAccountDesign", "Z", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "<set-?>", "showClickstreamDebugger$delegate", "Ln0/i1;", "getShowClickstreamDebugger", "setShowClickstreamDebugger", "showClickstreamDebugger", "Lcom/expedia/bookings/utils/AboutUtils;", "aboutUtils", "Lcom/expedia/bookings/utils/AboutUtils;", "getAboutUtils", "()Lcom/expedia/bookings/utils/AboutUtils;", "setAboutUtils", "(Lcom/expedia/bookings/utils/AboutUtils;)V", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "profileAccountSettingsUtil", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "getProfileAccountSettingsUtil", "()Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "setProfileAccountSettingsUtil", "(Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;)V", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "dependencies", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "getDependencies", "()Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "setDependencies", "(Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;)V", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "webViewCookieHandler", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "getWebViewCookieHandler", "()Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "setWebViewCookieHandler", "(Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;)V", "Lcom/expedia/bookings/utils/DebugMenu;", "debugMenu", "Lcom/expedia/bookings/utils/DebugMenu;", "Lvt3/b;", "kotlin.jvm.PlatformType", "loyaltyManualAdjustmentSummarySubject", "Lvt3/b;", "getLoyaltyManualAdjustmentSummarySubject", "()Lvt3/b;", "loyaltyExtensionObserver", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModel;", "directWordViewModel", "Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModel;", "Companion", "Dependencies", "Injector", "AccountFragmentListener", "CountryChangeListener", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AccountSettingsFragment extends Fragment implements IUserAccountRefreshListener {
    private static final int INSTALL_SHORTCUTS = 14;

    @NotNull
    private static final String PAGE_ID = "page.profile";

    @NotNull
    private static final String RAF_ACCOUNTS_PAGE_LOCATION = "ACCOUNT";
    private static final int ROW_ACCESSIBILITY_POLICY = 38;
    private static final int ROW_ACCOUNT_COUPONS = 20;
    private static final int ROW_ACCOUNT_SETTINGS = 28;
    private static final int ROW_ATOL_INFO = 6;
    private static final int ROW_BOOKING_SUPPORT = 1;
    private static final int ROW_CLEAR_PRIVATE_DATA = 9;
    private static final int ROW_CLEAR_SEARCH_HISTORY = 18;
    private static final int ROW_CLICKSTREAM_DEBUGGER = 36;
    private static final int ROW_COUNTRY = 11;
    private static final int ROW_CREDIT_CARD = 32;
    private static final int ROW_CREDIT_CARD_PILLAR_PAGE = 35;
    private static final int ROW_CURRENCY_AND_COUNTRY = 17;
    private static final int ROW_DARK_MODE = 21;
    private static final int ROW_DIRECT_WORD = 23;
    private static final int ROW_DO_NOT_SELL_MY_PERSONAL_INFORMATION = 33;
    private static final int ROW_EDIT_ACCOUNT = 16;
    private static final int ROW_EXPEDIA_WEBSITE = 2;
    private static final int ROW_FLIGHT_PREFERENCES = 26;
    private static final int ROW_FREQUENT_FLYER = 27;
    private static final int ROW_INVITE_FRIEND = 19;
    private static final int ROW_LEGAL_INFORMATION = 37;
    private static final int ROW_MANAGE_PRIVACY_SETTINGS = 8;
    private static final int ROW_OPEN_SOURCE_LICENSES = 7;
    private static final int ROW_PASSPORT = 31;
    private static final int ROW_PAYMENT_CARDS = 29;
    private static final int ROW_PERSONAL_INFO = 25;
    private static final int ROW_PRIVACY_POLICY = 4;
    private static final int ROW_RATE_APP = 10;
    private static final int ROW_REVIEWS = 30;
    private static final int ROW_SETTINGS = 12;
    private static final int ROW_SORT_ORDER = 34;
    private static final int ROW_TERMS_AND_CONDITIONS = 5;
    private static final int ROW_TEST_SCREEN = 13;
    private static final int ROW_TSA_INFO = 24;
    private static final int ROW_VRBO_TERMS_AND_CONDITIONS = 22;

    @NotNull
    private static final String TAG_ACCOUNT = "TAG_ACCOUNT";

    @NotNull
    private static final String TAG_APP_SETTINGS = "TAG_APP_SETTINGS";

    @NotNull
    private static final String TAG_COMMUNICATE = "TAG_COMMUNICATE";

    @NotNull
    private static final String TAG_COPYRIGHT = "TAG_COPYRIGHT";

    @NotNull
    private static final String TAG_DEBUG_SETTINGS = "TAG_DEBUG_SETTINGS";

    @NotNull
    private static final String TAG_LEGAL = "TAG_LEGAL";

    @NotNull
    private static final String TAG_SEARCH_HISTORY = "TAG_SEARCH_HISTORY";

    @NotNull
    private static final String TAG_SUPPORT = "TAG_SUPPORT";
    public AboutUtils aboutUtils;
    private AboutSectionWithCustomLayoutFragment accountFragment;
    private AccountLoyaltySectionFragment accountLoyaltySectionFragment;
    private AboutSectionFragment appSettingsFragment;
    private AboutSectionFragment communicateFragment;
    private CopyrightFragment copyrightFragment;
    private AboutSectionFragment debugFragment;
    private DebugMenu debugMenu;
    public Dependencies dependencies;
    private AccountDirectWordViewModel directWordViewModel;
    private AboutSectionFragment legalFragment;
    private AbstractC35179c<LoyaltyManualAdjustmentSummary> loyaltyExtensionObserver;

    @NotNull
    private final C78332b<LoyaltyManualAdjustmentSummary> loyaltyManualAdjustmentSummarySubject;
    public ProfileAccountSettingsUtil profileAccountSettingsUtil;
    private boolean shouldShowNewAccountDesign;
    private AboutSectionFragment supportFragment;
    public WebViewCookieHandler webViewCookieHandler;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "scrollContainer", "getScrollContainer()Landroid/widget/ScrollView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "signInButton", "getSignInButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "signOutButton", "getSignOutButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "deleteButtonContainer", "getDeleteButtonContainer()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "bannerComposeView", "getBannerComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountSettingsFragment.class, "clickstreamDebuggerSheetComposeView", "getClickstreamDebuggerSheetComposeView()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;

    /* renamed from: scrollContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty scrollContainer = KotterKnifeKt.bindView(this, C9869R.id.scroll_container);

    /* renamed from: signInButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty signInButton = KotterKnifeKt.bindView(this, C9869R.id.account_sign_in);

    /* renamed from: signOutButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty signOutButton = KotterKnifeKt.bindView(this, C9869R.id.sign_out_button);

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C9869R.id.account_toolbar);

    /* renamed from: deleteButtonContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty deleteButtonContainer = KotterKnifeKt.bindView(this, C9869R.id.section_delete_account);

    /* renamed from: bannerComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bannerComposeView = KotterKnifeKt.bindView(this, C9869R.id.inline_notification_banner);

    /* renamed from: clickstreamDebuggerSheetComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty clickstreamDebuggerSheetComposeView = KotterKnifeKt.bindView(this, C9869R.id.clickstream_debugger_sheet_compose_view);

    @NotNull
    private C83961b compositeDisposable = new C83961b();

    /* renamed from: showClickstreamDebugger$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 showClickstreamDebugger = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$AccountFragmentListener;", "", "onAccountFragmentAttached", "", "frag", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface AccountFragmentListener {
        void onAccountFragmentAttached(@NotNull AccountSettingsFragment frag);
    }

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$CountryChangeListener;", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;)V", "onClick", "", "view", "Landroid/view/View;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class CountryChangeListener implements View.OnClickListener {
        public CountryChangeListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            AccountSettingsFragment.this.showCountrySelector();
        }
    }

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\b\u0007\u0018\u00002\u00020\u0001BÑ\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020/\u0012\u0006\u00100\u001a\u000201\u0012\u0006\u00102\u001a\u000203¢\u0006\u0004\b4\u00105R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\bf\u0010g¨\u0006h"}, m122960d2 = {"Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "", "accountSettingsViewModel", "Lcom/expedia/vm/AccountSettingsFragmentViewModel;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "launchListLogic", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "uisPrimeUserTraceIdFetcher", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "currencyCodeProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "featureConfiguration", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "userConfiguration", "Lcom/expedia/account/user/ProductFlavourUserConfig;", "userAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "friendReferralOmnitureTracking", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "loyaltyService", "Lcom/expedia/bookings/services/loyalty/LoyaltyService;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "friendReferralLauncher", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "directWordViewModelFactory", "Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModelFactory;", "communicationCenterRepo", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "webViewCookieHandler", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "profileAccountSettingsUtil", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "clickstreamComponent", "Lcom/eg/clickstream/dagger/components/ClickstreamComponent;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/vm/AccountSettingsFragmentViewModel;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/launch/widget/LaunchListLogic;Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/account/user/ProductFlavourUserConfig;Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;Lcom/expedia/bookings/services/loyalty/LoyaltyService;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModelFactory;Lcom/expedia/communications/inbox/CommunicationCenterRepo;Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;Lcom/eg/clickstream/dagger/components/ClickstreamComponent;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getAccountSettingsViewModel", "()Lcom/expedia/vm/AccountSettingsFragmentViewModel;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getLaunchListLogic", "()Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "getUisPrimeUserTraceIdFetcher", "()Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "getCurrencyCodeProvider", "()Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "getFeatureConfiguration", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getUserConfiguration", "()Lcom/expedia/account/user/ProductFlavourUserConfig;", "getUserAccountRefresher", "()Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getFriendReferralOmnitureTracking", "()Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "getLoyaltyService", "()Lcom/expedia/bookings/services/loyalty/LoyaltyService;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getFriendReferralLauncher", "()Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "getDirectWordViewModelFactory", "()Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModelFactory;", "getCommunicationCenterRepo", "()Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "getWebViewCookieHandler", "()Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "getProfileAccountSettingsUtil", "()Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "getClickstreamComponent", "()Lcom/eg/clickstream/dagger/components/ClickstreamComponent;", "getWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Dependencies {
        public static final int $stable = 8;

        @NotNull
        private final ABTestEvaluator abTestEvaluator;

        @NotNull
        private final AccountSettingsFragmentViewModel accountSettingsViewModel;

        @NotNull
        private final BuildConfigProvider buildConfigProvider;

        @NotNull
        private final ClickstreamComponent clickstreamComponent;

        @NotNull
        private final CommunicationCenterRepo communicationCenterRepo;

        @NotNull
        private final CurrencyCodeProvider currencyCodeProvider;

        @NotNull
        private final AccountDirectWordViewModelFactory directWordViewModelFactory;

        @NotNull
        private final EndpointProviderInterface endpointProvider;

        @NotNull
        private final ProductFlavourFeatureConfig featureConfiguration;

        @NotNull
        private final FeatureSource featureSource;

        @NotNull
        private final FriendReferralLauncher friendReferralLauncher;

        @NotNull
        private final FriendReferralOmnitureTracking friendReferralOmnitureTracking;

        @NotNull
        private final LaunchListLogic launchListLogic;

        @NotNull
        private final LoyaltyService loyaltyService;

        @NotNull
        private final PointOfSaleSource pointOfSaleSource;

        @NotNull
        private final ProfileAccountSettingsUtil profileAccountSettingsUtil;

        @NotNull
        private final StringSource stringSource;

        @NotNull
        private final TnLEvaluator tnLEvaluator;

        @NotNull
        private final UISPrimeUserTraceIdFetcher uisPrimeUserTraceIdFetcher;

        @NotNull
        private final IUserAccountRefresher userAccountRefresher;

        @NotNull
        private final ProductFlavourUserConfig userConfiguration;

        @NotNull
        private final UserLoginStateChangeListener userLoginStateChangeListener;

        @NotNull
        private final IUserStateManager userStateManager;

        @NotNull
        private final WebViewCookieHandler webViewCookieHandler;

        @NotNull
        private final EGWebViewLauncher webViewLauncher;

        public Dependencies(@NotNull AccountSettingsFragmentViewModel accountSettingsViewModel, @NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull LaunchListLogic launchListLogic, @NotNull UISPrimeUserTraceIdFetcher uisPrimeUserTraceIdFetcher, @NotNull EndpointProviderInterface endpointProvider, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull ProductFlavourFeatureConfig featureConfiguration, @NotNull ProductFlavourUserConfig userConfiguration, @NotNull IUserAccountRefresher userAccountRefresher, @NotNull ABTestEvaluator abTestEvaluator, @NotNull FriendReferralOmnitureTracking friendReferralOmnitureTracking, @NotNull LoyaltyService loyaltyService, @NotNull StringSource stringSource, @NotNull FeatureSource featureSource, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull FriendReferralLauncher friendReferralLauncher, @NotNull AccountDirectWordViewModelFactory directWordViewModelFactory, @NotNull CommunicationCenterRepo communicationCenterRepo, @NotNull WebViewCookieHandler webViewCookieHandler, @NotNull ProfileAccountSettingsUtil profileAccountSettingsUtil, @NotNull ClickstreamComponent clickstreamComponent, @NotNull EGWebViewLauncher webViewLauncher, @NotNull BuildConfigProvider buildConfigProvider, @NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(accountSettingsViewModel, "accountSettingsViewModel");
            Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
            Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
            Intrinsics.checkNotNullParameter(launchListLogic, "launchListLogic");
            Intrinsics.checkNotNullParameter(uisPrimeUserTraceIdFetcher, "uisPrimeUserTraceIdFetcher");
            Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
            Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
            Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
            Intrinsics.checkNotNullParameter(userConfiguration, "userConfiguration");
            Intrinsics.checkNotNullParameter(userAccountRefresher, "userAccountRefresher");
            Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
            Intrinsics.checkNotNullParameter(friendReferralOmnitureTracking, "friendReferralOmnitureTracking");
            Intrinsics.checkNotNullParameter(loyaltyService, "loyaltyService");
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(featureSource, "featureSource");
            Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
            Intrinsics.checkNotNullParameter(friendReferralLauncher, "friendReferralLauncher");
            Intrinsics.checkNotNullParameter(directWordViewModelFactory, "directWordViewModelFactory");
            Intrinsics.checkNotNullParameter(communicationCenterRepo, "communicationCenterRepo");
            Intrinsics.checkNotNullParameter(webViewCookieHandler, "webViewCookieHandler");
            Intrinsics.checkNotNullParameter(profileAccountSettingsUtil, "profileAccountSettingsUtil");
            Intrinsics.checkNotNullParameter(clickstreamComponent, "clickstreamComponent");
            Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
            Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            this.accountSettingsViewModel = accountSettingsViewModel;
            this.userStateManager = userStateManager;
            this.pointOfSaleSource = pointOfSaleSource;
            this.launchListLogic = launchListLogic;
            this.uisPrimeUserTraceIdFetcher = uisPrimeUserTraceIdFetcher;
            this.endpointProvider = endpointProvider;
            this.currencyCodeProvider = currencyCodeProvider;
            this.featureConfiguration = featureConfiguration;
            this.userConfiguration = userConfiguration;
            this.userAccountRefresher = userAccountRefresher;
            this.abTestEvaluator = abTestEvaluator;
            this.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
            this.loyaltyService = loyaltyService;
            this.stringSource = stringSource;
            this.featureSource = featureSource;
            this.userLoginStateChangeListener = userLoginStateChangeListener;
            this.friendReferralLauncher = friendReferralLauncher;
            this.directWordViewModelFactory = directWordViewModelFactory;
            this.communicationCenterRepo = communicationCenterRepo;
            this.webViewCookieHandler = webViewCookieHandler;
            this.profileAccountSettingsUtil = profileAccountSettingsUtil;
            this.clickstreamComponent = clickstreamComponent;
            this.webViewLauncher = webViewLauncher;
            this.buildConfigProvider = buildConfigProvider;
            this.tnLEvaluator = tnLEvaluator;
        }

        @NotNull
        public final ABTestEvaluator getAbTestEvaluator() {
            return this.abTestEvaluator;
        }

        @NotNull
        public final AccountSettingsFragmentViewModel getAccountSettingsViewModel() {
            return this.accountSettingsViewModel;
        }

        @NotNull
        public final BuildConfigProvider getBuildConfigProvider() {
            return this.buildConfigProvider;
        }

        @NotNull
        public final ClickstreamComponent getClickstreamComponent() {
            return this.clickstreamComponent;
        }

        @NotNull
        public final CommunicationCenterRepo getCommunicationCenterRepo() {
            return this.communicationCenterRepo;
        }

        @NotNull
        public final CurrencyCodeProvider getCurrencyCodeProvider() {
            return this.currencyCodeProvider;
        }

        @NotNull
        public final AccountDirectWordViewModelFactory getDirectWordViewModelFactory() {
            return this.directWordViewModelFactory;
        }

        @NotNull
        public final EndpointProviderInterface getEndpointProvider() {
            return this.endpointProvider;
        }

        @NotNull
        public final ProductFlavourFeatureConfig getFeatureConfiguration() {
            return this.featureConfiguration;
        }

        @NotNull
        public final FeatureSource getFeatureSource() {
            return this.featureSource;
        }

        @NotNull
        public final FriendReferralLauncher getFriendReferralLauncher() {
            return this.friendReferralLauncher;
        }

        @NotNull
        public final FriendReferralOmnitureTracking getFriendReferralOmnitureTracking() {
            return this.friendReferralOmnitureTracking;
        }

        @NotNull
        public final LaunchListLogic getLaunchListLogic() {
            return this.launchListLogic;
        }

        @NotNull
        public final LoyaltyService getLoyaltyService() {
            return this.loyaltyService;
        }

        @NotNull
        public final PointOfSaleSource getPointOfSaleSource() {
            return this.pointOfSaleSource;
        }

        @NotNull
        public final ProfileAccountSettingsUtil getProfileAccountSettingsUtil() {
            return this.profileAccountSettingsUtil;
        }

        @NotNull
        public final StringSource getStringSource() {
            return this.stringSource;
        }

        @NotNull
        public final TnLEvaluator getTnLEvaluator() {
            return this.tnLEvaluator;
        }

        @NotNull
        public final UISPrimeUserTraceIdFetcher getUisPrimeUserTraceIdFetcher() {
            return this.uisPrimeUserTraceIdFetcher;
        }

        @NotNull
        public final IUserAccountRefresher getUserAccountRefresher() {
            return this.userAccountRefresher;
        }

        @NotNull
        public final ProductFlavourUserConfig getUserConfiguration() {
            return this.userConfiguration;
        }

        @NotNull
        public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
            return this.userLoginStateChangeListener;
        }

        @NotNull
        public final IUserStateManager getUserStateManager() {
            return this.userStateManager;
        }

        @NotNull
        public final WebViewCookieHandler getWebViewCookieHandler() {
            return this.webViewCookieHandler;
        }

        @NotNull
        public final EGWebViewLauncher getWebViewLauncher() {
            return this.webViewLauncher;
        }
    }

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Injector;", "Lcom/expedia/bookings/fragment/FragmentDependencyInjector;", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment;", "dependencies", "Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "<init>", "(Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;)V", "getDependencies", "()Lcom/expedia/bookings/account/fragment/AccountSettingsFragment$Dependencies;", "fragmentClass", "Ljava/lang/Class;", "getFragmentClass", "()Ljava/lang/Class;", "inject", "", "fragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Injector extends FragmentDependencyInjector<AccountSettingsFragment> {
        public static final int $stable = 8;

        @NotNull
        private final Dependencies dependencies;

        @NotNull
        private final Class<AccountSettingsFragment> fragmentClass;

        public Injector(@NotNull Dependencies dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "dependencies");
            this.dependencies = dependencies;
            this.fragmentClass = AccountSettingsFragment.class;
        }

        @NotNull
        public final Dependencies getDependencies() {
            return this.dependencies;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        @NotNull
        public Class<AccountSettingsFragment> getFragmentClass() {
            return this.fragmentClass;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        public void inject(@NotNull AccountSettingsFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            fragment.setAboutUtils(new AboutUtils(fragment.getActivity(), this.dependencies.getPointOfSaleSource(), this.dependencies.getFeatureConfiguration(), this.dependencies.getEndpointProvider()));
            fragment.setDependencies(this.dependencies);
            fragment.directWordViewModel = this.dependencies.getDirectWordViewModelFactory().getViewModel();
            fragment.setWebViewCookieHandler(this.dependencies.getWebViewCookieHandler());
            fragment.setProfileAccountSettingsUtil(this.dependencies.getProfileAccountSettingsUtil());
        }
    }

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.account.fragment.AccountSettingsFragment$onAttach$1 */
    public static final class C98791<T> implements InterfaceC88517g {
        public C98791() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$0(AccountSettingsFragment accountSettingsFragment) {
            if (accountSettingsFragment.getLifecycle().getState().m18755b(AbstractC4126q.b.RESUMED)) {
                accountSettingsFragment.adjustLoggedInViews();
            }
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Boolean it) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(it, "it");
            if (!AccountSettingsFragment.this.isAdded() || (activity = AccountSettingsFragment.this.getActivity()) == null) {
                return;
            }
            final AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
            activity.runOnUiThread(new Runnable() { // from class: com.expedia.bookings.account.fragment.i
                @Override // java.lang.Runnable
                public final void run() {
                    AccountSettingsFragment.C98791.accept$lambda$0(accountSettingsFragment);
                }
            });
        }
    }

    public AccountSettingsFragment() {
        C78332b<LoyaltyManualAdjustmentSummary> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.loyaltyManualAdjustmentSummarySubject = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustLoggedInViews() {
        AboutSectionFragment aboutSectionFragment;
        boolean zIsUserAuthenticated = getDependencies().getUserStateManager().isUserAuthenticated();
        adjustToolBar(this.shouldShowNewAccountDesign);
        loadAccountLoyaltySectionFragment(this.shouldShowNewAccountDesign);
        changeFragmentVisibility(this.accountLoyaltySectionFragment, zIsUserAuthenticated);
        changeAccountSectionVisibility(zIsUserAuthenticated, this.shouldShowNewAccountDesign);
        int i14 = zIsUserAuthenticated ? 8 : 0;
        AboutSectionFragment aboutSectionFragment2 = this.appSettingsFragment;
        if (aboutSectionFragment2 != null) {
            aboutSectionFragment2.setRowVisibility(11, i14);
        }
        updateDeleteButtonUI(zIsUserAuthenticated);
        if (zIsUserAuthenticated) {
            getSignInButton().setVisibility(8);
            getSignOutButton().setVisibility(0);
            ABTestEvaluator abTestEvaluator = getDependencies().getAbTestEvaluator();
            ABTest CometLoyaltyExtension = AbacusUtils.CometLoyaltyExtension;
            Intrinsics.checkNotNullExpressionValue(CometLoyaltyExtension, "CometLoyaltyExtension");
            if (abTestEvaluator.isVariant1(CometLoyaltyExtension)) {
                AbstractC35179c<LoyaltyManualAdjustmentSummary> abstractC35179c = this.loyaltyExtensionObserver;
                if (abstractC35179c != null) {
                    abstractC35179c.dispose();
                }
                AbstractC35179c<LoyaltyManualAdjustmentSummary> abstractC35179cCreateLoyaltyObserver = createLoyaltyObserver();
                String tuidString = getDependencies().getUserStateManager().getTuidString();
                if (tuidString != null) {
                    getDependencies().getLoyaltyService().fetchLoyaltyManualAdjustmentSummary(tuidString, abstractC35179cCreateLoyaltyObserver);
                }
                this.loyaltyExtensionObserver = abstractC35179cCreateLoyaltyObserver;
            }
            updateLoyaltySectionData();
            setupAccountSectionRowForNewAccountSectionDesign(this.shouldShowNewAccountDesign);
            ABTestEvaluator abTestEvaluator2 = getDependencies().getAbTestEvaluator();
            ABTest HomeScreenFriendReferralCard = AbacusUtils.HomeScreenFriendReferralCard;
            Intrinsics.checkNotNullExpressionValue(HomeScreenFriendReferralCard, "HomeScreenFriendReferralCard");
            if (abTestEvaluator2.isVariant1(HomeScreenFriendReferralCard) && (aboutSectionFragment = this.communicateFragment) != null) {
                aboutSectionFragment.setRowVisibility(19, 0);
            }
        } else {
            getSignInButton().setVisibility(0);
            getSignOutButton().setVisibility(8);
            AboutSectionFragment aboutSectionFragment3 = this.communicateFragment;
            if (aboutSectionFragment3 != null) {
                aboutSectionFragment3.setRowVisibility(19, 8);
            }
        }
        setUpNotificationBanner();
    }

    private final void changeAccountSectionVisibility(boolean isUserAuthenticated, boolean isNewAccountSectionEnabled) {
        AboutSectionWithCustomLayoutFragment aboutSectionWithCustomLayoutFragment = this.accountFragment;
        if (aboutSectionWithCustomLayoutFragment != null) {
            aboutSectionWithCustomLayoutFragment.setRowVisibility(17, isNewAccountSectionEnabled ? 0 : 8);
        }
        changeFragmentVisibility(this.accountFragment, isUserAuthenticated);
    }

    private final void changeFragmentVisibility(Fragment fragment, boolean show) {
        if (fragment == null || !isAdded()) {
            return;
        }
        if (show) {
            getChildFragmentManager().m18184r().mo18260z(fragment).mo18251j();
        } else {
            getChildFragmentManager().m18184r().mo18255o(fragment).mo18251j();
        }
    }

    private final AbstractC35179c<LoyaltyManualAdjustmentSummary> createLoyaltyObserver() {
        return new AbstractC35179c<LoyaltyManualAdjustmentSummary>() { // from class: com.expedia.bookings.account.fragment.AccountSettingsFragment.createLoyaltyObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                AccountSettingsFragment.this.getLoyaltyManualAdjustmentSummarySubject().onNext(new LoyaltyManualAdjustmentSummary(false, false));
                Log.m40552d("AccountSettingFragment", String.valueOf(e14.getMessage()));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(LoyaltyManualAdjustmentSummary summary) {
                Intrinsics.checkNotNullParameter(summary, "summary");
                AccountSettingsFragment.this.getLoyaltyManualAdjustmentSummarySubject().onNext(summary);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @SuppressLint({"InflateParams"})
    private final View getAlertDialogWithListView(Activity activity) {
        View viewInflate = activity.getLayoutInflater().inflate(C9867R.layout.alert_dialog_with_list, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    private final ComposeView getBannerComposeView() {
        return (ComposeView) this.bannerComposeView.getValue(this, $$delegatedProperties[5]);
    }

    private final ComposeView getClickstreamDebuggerSheetComposeView() {
        return (ComposeView) this.clickstreamDebuggerSheetComposeView.getValue(this, $$delegatedProperties[6]);
    }

    private final String getCopyrightString() {
        return C37921a.m113651c(getContext(), C9869R.string.copyright_TEMPLATE).m113662l("legal_entity", getResources().getString(C9869R.string.legal_entity)).m113661k("year", Calendar.getInstance().get(1)).m113657b().toString();
    }

    private final String getCountryDescription() {
        String string = getString(getDependencies().getPointOfSaleSource().getPointOfSale().getCountryNameResId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string + " - " + getDependencies().getEndpointProvider().getDomainUrl();
    }

    private final FrameLayout getDeleteButtonContainer() {
        return (FrameLayout) this.deleteButtonContainer.getValue(this, $$delegatedProperties[4]);
    }

    private final boolean getIfShouldShowNewAccountSectionDesign() {
        return getDependencies().getUserConfiguration().isAccountLoyaltyDetailsEnabledForBrand(getDependencies().getUserStateManager());
    }

    private final ScrollView getScrollContainer() {
        return (ScrollView) this.scrollContainer.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowClickstreamDebugger() {
        return ((Boolean) this.showClickstreamDebugger.getValue()).booleanValue();
    }

    private final UDSButton getSignInButton() {
        return (UDSButton) this.signInButton.getValue(this, $$delegatedProperties[1]);
    }

    private final UDSButton getSignOutButton() {
        return (UDSButton) this.signOutButton.getValue(this, $$delegatedProperties[2]);
    }

    private final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLinkClick(String link) {
        Context context = getContext();
        if (context != null) {
            EGWebViewLauncher.DefaultImpls.launchWebViewActivity$default(getDependencies().getWebViewLauncher(), context, C9869R.string.brand_name, link, null, true, false, false, false, 224, null);
        }
    }

    private final boolean isDoNotSellMyPersonalInformationEnabled() {
        String doNotSellMyPersonalInformationUrl;
        return (!getDependencies().getPointOfSaleSource().getPointOfSale().showDoNotSellMyPersonalInformation() || (doNotSellMyPersonalInformationUrl = getDependencies().getPointOfSaleSource().getPointOfSale().getDoNotSellMyPersonalInformationUrl()) == null || StringsKt.m130339n0(doNotSellMyPersonalInformationUrl)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$10(FragmentActivity fragmentActivity, View view) {
        OmnitureTracking.trackAccountScreenSignOutButtonClicked();
        new LoginConfirmLogoutDialogFragment().show(fragmentActivity.getSupportFragmentManager(), LoginConfirmLogoutDialogFragment.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$9(AccountSettingsFragment accountSettingsFragment, FragmentActivity fragmentActivity, View view) {
        OmnitureTracking.trackAccountScreenSignInButtonClicked();
        accountSettingsFragment.getDependencies().getUserStateManager().signIn(fragmentActivity, AccountLibActivity.createArgumentsBundle(AccountTab.SIGN_IN));
    }

    private final void replaceFragment(Fragment fragment, int container) {
        if (fragment == null || fragment.isAdded() || !isAdded()) {
            return;
        }
        getChildFragmentManager().m18184r().m18387r(container, fragment).mo18253l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowClickstreamDebugger(boolean z14) {
        this.showClickstreamDebugger.setValue(Boolean.valueOf(z14));
    }

    private final void setUpNotificationBanner() {
        if (!getDependencies().getAccountSettingsViewModel().shouldShowOneKeyPreAnnouncementBanner()) {
            getBannerComposeView().setVisibility(8);
        } else {
            getBannerComposeView().setVisibility(0);
            getBannerComposeView().setContent(C76975c.m241306c(-154948307, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.account.fragment.AccountSettingsFragment.setUpNotificationBanner.1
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
                        C3049b.m12472S(-154948307, i14, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.setUpNotificationBanner.<anonymous> (AccountSettingsFragment.kt:736)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                    c33416e.m99020b(C76975c.m241308e(-2128238459, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.account.fragment.AccountSettingsFragment.setUpNotificationBanner.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-2128238459, i15, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.setUpNotificationBanner.<anonymous>.<anonymous> (AccountSettingsFragment.kt:737)");
                            }
                            zl2 zl2Var = zl2.f207724t;
                            xx1 xx1Var = xx1.f206411o;
                            af2 af2Var = af2.f187794g;
                            NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                            AbstractC46506w0.Present present = new AbstractC46506w0.Present(AccountSettingsFragment.PAGE_ID);
                            Modifier modifierM7351n = C1998d1.m7351n(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a2, 0), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a2, 0), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a2, 0), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a2, 0));
                            AccountSettingsFragment accountSettingsFragment2 = accountSettingsFragment;
                            interfaceC3048a2.mo12271u(1554734885);
                            boolean zMo12203Q = interfaceC3048a2.mo12203Q(accountSettingsFragment2);
                            Object objMo12199O = interfaceC3048a2.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new AccountSettingsFragment$setUpNotificationBanner$1$1$1$1(accountSettingsFragment2);
                                interfaceC3048a2.mo12187I(objMo12199O);
                            }
                            interfaceC3048a2.mo12262r();
                            C78440j.m246308b(null, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, present, null, null, null, false, null, null, null, null, modifierM7351n, (Function1) ((KFunction) objMo12199O), interfaceC3048a2, 3504, 0, 16321);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final void setupAccountSectionRowForNewAccountSectionDesign(boolean isNewAccountSectionEnabled) {
        AboutSectionWithCustomLayoutFragment aboutSectionWithCustomLayoutFragment;
        if (!isNewAccountSectionEnabled || (aboutSectionWithCustomLayoutFragment = this.accountFragment) == null) {
            return;
        }
        aboutSectionWithCustomLayoutFragment.setupCustomViewIfAdded(C9869R.id.currency_section_root, new Function1() { // from class: com.expedia.bookings.account.fragment.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccountSettingsFragment.setupAccountSectionRowForNewAccountSectionDesign$lambda$15(this.f46964d, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupAccountSectionRowForNewAccountSectionDesign$lambda$15(AccountSettingsFragment accountSettingsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        accountSettingsFragment.setupCurrencyAndPOS(it);
        return Unit.f159932a;
    }

    private final void setupCurrencyAndPOS(View view) {
        TextView textView = (TextView) view.findViewById(C9869R.id.currency);
        if (textView != null) {
            textView.setText(getDependencies().getCurrencyCodeProvider().currencyForLocale(getDependencies().getPointOfSaleSource().getPointOfSale().getThreeLetterCountryCode()));
        }
        POSView pOSView = (POSView) view.findViewById(C9869R.id.second_row_country);
        if (pOSView != null) {
            Context context = pOSView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pOSView.setPOSData(new POSViewModel(new StringProvider(context), getDependencies().getPointOfSaleSource().getPointOfSale(), PointOfSale.getAllPointsOfSale(getContext()).size()));
            pOSView.setOnClickListener(new CountryChangeListener());
        }
    }

    private final boolean shouldShowAccountCoupons() {
        return getDependencies().getFeatureConfiguration().shouldShowAccountCoupons();
    }

    private final boolean shouldShowClassicAccountPagesInSettings() {
        return getDependencies().getFeatureConfiguration().isHcomBrand();
    }

    private final void showAppThemeDialog() {
        final AppThemeSelectorViewModel appThemeSelectorViewModel = getDependencies().getAccountSettingsViewModel().getAppThemeSelectorViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AppThemeSelectorView appThemeSelectorView = new AppThemeSelectorView(contextRequireContext);
        appThemeSelectorView.setViewModel(appThemeSelectorViewModel);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        new UDSAlertDialogBuilder(contextRequireContext2).setView((View) appThemeSelectorView).setPositiveButton(C10001R.string.done, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.account.fragment.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.bookings.account.fragment.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f46960d.updateRowTextAndApplyThemeSelection(appThemeSelectorViewModel);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.expedia.bookings.account.fragment.e
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f46962d.updateRowTextAndApplyThemeSelection(appThemeSelectorViewModel);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCountrySelector() {
        FragmentManager supportFragmentManager;
        if (PointOfSale.getAllPointsOfSale(getContext()).size() > 1) {
            OmnitureTracking.trackClickCountrySetting();
            AboutUtils.CountrySelectDialog countrySelectDialogNewInstance = AboutUtils.CountrySelectDialog.newInstance(getDependencies().getUserStateManager().isUserAuthenticated());
            FragmentActivity activity = getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            countrySelectDialogNewInstance.show(supportFragmentManager, "selectCountryDialog");
        }
    }

    private final void showDebugAlertDialog() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        View alertDialogWithListView = getAlertDialogWithListView(fragmentActivityRequireActivity);
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(fragmentActivityRequireActivity);
        uDSAlertDialogBuilder.setView(alertDialogWithListView);
        uDSAlertDialogBuilder.setIcon(C9869R.mipmap.ic_launcher);
        uDSAlertDialogBuilder.setTitle(C9869R.string.debug_screens_sub_menu);
        uDSAlertDialogBuilder.setPositiveButton(C10001R.string.button_text_ok, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.account.fragment.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        final DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "with(...)");
        Button buttonM5032b = dialogInterfaceC1561cCreate.m5032b(-1);
        if (buttonM5032b != null) {
            buttonM5032b.setTextColor(C0149a.getColor(fragmentActivityRequireActivity, C9869R.color.launch_alert_dialog_button_color));
        }
        dialogInterfaceC1561cCreate.show();
        final DebugMenu debugMenuNewInstance = DebugMenuFactory.newInstance(requireActivity());
        ListView listView = (ListView) alertDialogWithListView.findViewById(C9867R.id.listView);
        final List<DebugMenu.DebugActivityInfo> debugActivityInfoList = debugMenuNewInstance.getDebugActivityInfoList();
        Intrinsics.m123812g(debugActivityInfoList);
        List<DebugMenu.DebugActivityInfo> list = debugActivityInfoList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DebugMenu.DebugActivityInfo) it.next()).displayName);
        }
        listView.setAdapter((ListAdapter) new ArrayAdapter(fragmentActivityRequireActivity, R.layout.simple_list_item_1, arrayList));
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.expedia.bookings.account.fragment.h
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i14, long j14) {
                AccountSettingsFragment.showDebugAlertDialog$lambda$3$lambda$2(debugMenuNewInstance, debugActivityInfoList, dialogInterfaceC1561cCreate, adapterView, view, i14, j14);
            }
        });
        this.debugMenu = debugMenuNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDebugAlertDialog$lambda$3$lambda$2(DebugMenu debugMenu, List list, DialogInterfaceC1561c dialogInterfaceC1561c, AdapterView adapterView, View view, int i14, long j14) {
        debugMenu.startTestActivity(((DebugMenu.DebugActivityInfo) list.get(i14)).className);
        dialogInterfaceC1561c.dismiss();
    }

    private final void subscribeToFragmentViewCreatedState(AccountLoyaltySectionFragment freshAccountLoyaltySectionFragment) {
        if (freshAccountLoyaltySectionFragment != null) {
            freshAccountLoyaltySectionFragment.subscribeToFragmentViewCreatedState(new AbstractC35179c<AccountLoyaltySectionFragment>() { // from class: com.expedia.bookings.account.fragment.AccountSettingsFragment.subscribeToFragmentViewCreatedState.1
                @Override // ws3.InterfaceC80856x
                public void onError(Throwable e14) {
                    Intrinsics.checkNotNullParameter(e14, "e");
                }

                @Override // ws3.InterfaceC80856x
                public void onNext(AccountLoyaltySectionFragment initializedFragment) {
                    Intrinsics.checkNotNullParameter(initializedFragment, "initializedFragment");
                    initializedFragment.setupClickListeners(AccountSettingsFragment.this.new CountryChangeListener());
                }

                @Override // ws3.InterfaceC80856x
                public void onComplete() {
                }
            });
        }
    }

    private final void updateDeleteButtonUI(boolean isUserAuthenticated) {
        if (!isUserAuthenticated) {
            getDeleteButtonContainer().removeAllViewsInLayout();
            return;
        }
        Context context = getDeleteButtonContainer().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(36494863, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.account.fragment.AccountSettingsFragment$updateDeleteButtonUI$view$1$1

            /* compiled from: AccountSettingsFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.account.fragment.AccountSettingsFragment$updateDeleteButtonUI$view$1$1$1 */
            public static final class C98831 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ AccountSettingsFragment this$0;

                public C98831(AccountSettingsFragment accountSettingsFragment) {
                    this.this$0 = accountSettingsFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(AccountSettingsFragment accountSettingsFragment) {
                    ProfileAccountSettingsUtil profileAccountSettingsUtil = accountSettingsFragment.getProfileAccountSettingsUtil();
                    FragmentActivity fragmentActivityRequireActivity = accountSettingsFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    profileAccountSettingsUtil.openDeleteAccount(fragmentActivityRequireActivity);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-100044348, i14, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.updateDeleteButtonUI.<anonymous>.<anonymous>.<anonymous> (AccountSettingsFragment.kt:1259)");
                    }
                    String strM223057b = C71330i.m223057b(C9869R.string.delete_account, interfaceC3048a, 0);
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, strM223057b, false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(344397082);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                    final AccountSettingsFragment accountSettingsFragment = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005f: CONSTRUCTOR (r2v5 'objMo12199O' java.lang.Object) = (r0v1 'accountSettingsFragment' com.expedia.bookings.account.fragment.AccountSettingsFragment A[DONT_INLINE]) A[MD:(com.expedia.bookings.account.fragment.AccountSettingsFragment):void (m)] (LINE:11) call: com.expedia.bookings.account.fragment.k.<init>(com.expedia.bookings.account.fragment.AccountSettingsFragment):void type: CONSTRUCTOR in method: com.expedia.bookings.account.fragment.AccountSettingsFragment$updateDeleteButtonUI$view$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.account.fragment.k, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r16
                            r4 = r17
                            r1 = r18
                            r2 = r1 & 3
                            r3 = 2
                            if (r2 != r3) goto L16
                            boolean r2 = r4.mo12229d()
                            if (r2 != 0) goto L12
                            goto L16
                        L12:
                            r4.mo12256p()
                            return
                        L16:
                            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                            if (r2 == 0) goto L25
                            r2 = -1
                            java.lang.String r5 = "com.expedia.bookings.account.fragment.AccountSettingsFragment.updateDeleteButtonUI.<anonymous>.<anonymous>.<anonymous> (AccountSettingsFragment.kt:1259)"
                            r6 = -100044348(0xfffffffffa0971c4, float:-1.7841303E35)
                            androidx.compose.runtime.C3049b.m12472S(r6, r1, r2, r5)
                        L25:
                            int r1 = com.expedia.bookings.C9869R.string.delete_account
                            r2 = 0
                            java.lang.String r8 = p607t1.C71330i.m223057b(r1, r4, r2)
                            xb3.a r5 = new xb3.a
                            xb3.k$j r6 = new xb3.k$j
                            xb3.h r1 = xb3.EnumC82438h.f340253g
                            r2 = 0
                            r6.<init>(r1, r2, r3, r2)
                            r13 = 122(0x7a, float:1.71E-43)
                            r14 = 0
                            r7 = 0
                            r9 = 0
                            r10 = 0
                            r11 = 0
                            r12 = 0
                            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
                            r1 = 344397082(0x1487151a, float:1.363984E-26)
                            r4.mo12271u(r1)
                            com.expedia.bookings.account.fragment.AccountSettingsFragment r1 = r0.this$0
                            boolean r1 = r4.mo12203Q(r1)
                            com.expedia.bookings.account.fragment.AccountSettingsFragment r0 = r0.this$0
                            java.lang.Object r2 = r4.mo12199O()
                            if (r1 != 0) goto L5d
                            androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r1 = r1.m12453a()
                            if (r2 != r1) goto L65
                        L5d:
                            com.expedia.bookings.account.fragment.k r2 = new com.expedia.bookings.account.fragment.k
                            r2.<init>(r0)
                            r4.mo12187I(r2)
                        L65:
                            r1 = r2
                            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                            r4.mo12262r()
                            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.p019ui.Modifier.INSTANCE
                            com.expediagroup.egds.tokens.c r0 = com.expediagroup.egds.tokens.C18518c.f60317a
                            int r2 = com.expediagroup.egds.tokens.C18518c.f60318b
                            float r11 = r0.m48295X4(r4, r2)
                            float r13 = r0.m48444q4(r4, r2)
                            r14 = 5
                            r15 = 0
                            r10 = 0
                            r12 = 0
                            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.C1998d1.m7352o(r9, r10, r11, r12, r13, r14, r15)
                            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r0, r8)
                            r0 = r5
                            r5 = 0
                            r6 = 8
                            r3 = 0
                            com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45617f(r0, r1, r2, r3, r4, r5, r6)
                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                            if (r0 == 0) goto L96
                            androidx.compose.runtime.C3049b.m12471R()
                        L96:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.account.fragment.AccountSettingsFragment$updateDeleteButtonUI$view$1$1.C98831.invoke(androidx.compose.runtime.a, int):void");
                    }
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
                        C3049b.m12472S(36494863, i14, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.updateDeleteButtonUI.<anonymous>.<anonymous> (AccountSettingsFragment.kt:1258)");
                    }
                    Function0.m31514c(C76975c.m241308e(-100044348, true, new C98831(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            getDeleteButtonContainer().addView(composeView);
        }

        private final void updateLoyaltySectionData() {
            AccountLoyaltySectionFragment accountLoyaltySectionFragment = this.accountLoyaltySectionFragment;
            if (accountLoyaltySectionFragment != null) {
                accountLoyaltySectionFragment.adjustLoggedInViews(getDependencies().getUserStateManager(), getDependencies().getPointOfSaleSource(), getDependencies().getCurrencyCodeProvider(), this.loyaltyManualAdjustmentSummarySubject, getDependencies().getFeatureSource(), getDependencies().getFeatureConfiguration());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateRowTextAndApplyThemeSelection(AppThemeSelectorViewModel appThemeViewModel) {
            AboutSectionFragment aboutSectionFragment = this.appSettingsFragment;
            if (aboutSectionFragment != null) {
                aboutSectionFragment.updateRowDescription(21, appThemeViewModel.getAppThemeSettingText());
            }
            appThemeViewModel.applyThemeSetting(getContext());
        }

        public final void adjustToolBar(boolean isNewAccountSectionEnabled) {
            if (isNewAccountSectionEnabled && getDependencies().getUserStateManager().isUserAuthenticated()) {
                IUser user = getDependencies().getUserStateManager().getUserSource().getUser();
                Traveler primaryTraveler = user != null ? user.getPrimaryTraveler() : null;
                getToolbar().setToolbarTitle(primaryTraveler != null ? primaryTraveler.getFullName() : null);
                getToolbar().setToolbarSubtitle(primaryTraveler != null ? primaryTraveler.getEmail() : null);
                return;
            }
            UDSToolbar toolbar = getToolbar();
            Context context = getContext();
            toolbar.setToolbarTitle(context != null ? context.getString(C9869R.string.account_settings_menu_label) : null);
            getToolbar().setToolbarSubtitle("");
        }

        public final void doLogout() {
            getDependencies().getUserStateManager().signOut("AccountSettingsFragment doLogout");
            getScrollContainer().smoothScrollTo(0, 0);
            adjustLoggedInViews();
            getDependencies().getCommunicationCenterRepo().updateEntryPoint();
        }

        public final boolean doesLoyaltyFragmentNeedToBeUpdated(boolean isNewAccountSectionEnabled) {
            AccountLoyaltySectionFragment accountLoyaltySectionFragment = this.accountLoyaltySectionFragment;
            if (accountLoyaltySectionFragment == null) {
                return true;
            }
            if (isNewAccountSectionEnabled && (accountLoyaltySectionFragment instanceof AccountLoyaltySectionNewFragment)) {
                return false;
            }
            return isNewAccountSectionEnabled || (accountLoyaltySectionFragment instanceof AccountLoyaltySectionNewFragment);
        }

        @NotNull
        public final AboutUtils getAboutUtils() {
            AboutUtils aboutUtils = this.aboutUtils;
            if (aboutUtils != null) {
                return aboutUtils;
            }
            Intrinsics.m123828w("aboutUtils");
            return null;
        }

        @NotNull
        public final Dependencies getDependencies() {
            Dependencies dependencies = this.dependencies;
            if (dependencies != null) {
                return dependencies;
            }
            Intrinsics.m123828w("dependencies");
            return null;
        }

        @NotNull
        public final C78332b<LoyaltyManualAdjustmentSummary> getLoyaltyManualAdjustmentSummarySubject() {
            return this.loyaltyManualAdjustmentSummarySubject;
        }

        @NotNull
        public final AccountLoyaltySectionFragment getNewLoyaltyFragment(boolean isNewAccountSectionEnabled) {
            return isNewAccountSectionEnabled ? new AccountLoyaltySectionNewFragment() : new AccountLoyaltySectionFragment();
        }

        @NotNull
        public final String getPOSSpecificWebsiteSupportString() {
            return C37921a.m113651c(getContext(), C9869R.string.visit_website_TEMPLATE).m113662l("brand_url", Strings.capitalize(Intrinsics.m123810e(getDependencies().getBuildConfigProvider().getFlavor(), "hcom") ? CollectionsKt.m123302E0(CollectionsKt.m123338j1(StringsKt.split$default(getDependencies().getEndpointProvider().getDomainUrl(), new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null), 2), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null) : getDependencies().getEndpointProvider().getDomainUrl(), Locale.getDefault())).m113657b().toString();
        }

        @NotNull
        public final ProfileAccountSettingsUtil getProfileAccountSettingsUtil() {
            ProfileAccountSettingsUtil profileAccountSettingsUtil = this.profileAccountSettingsUtil;
            if (profileAccountSettingsUtil != null) {
                return profileAccountSettingsUtil;
            }
            Intrinsics.m123828w("profileAccountSettingsUtil");
            return null;
        }

        @NotNull
        public final WebViewCookieHandler getWebViewCookieHandler() {
            WebViewCookieHandler webViewCookieHandler = this.webViewCookieHandler;
            if (webViewCookieHandler != null) {
                return webViewCookieHandler;
            }
            Intrinsics.m123828w("webViewCookieHandler");
            return null;
        }

        public final void loadAccountLoyaltySectionFragment(boolean isNewAccountSectionEnabled) {
            if (doesLoyaltyFragmentNeedToBeUpdated(isNewAccountSectionEnabled)) {
                this.accountLoyaltySectionFragment = getNewLoyaltyFragment(isNewAccountSectionEnabled);
            }
            subscribeToFragmentViewCreatedState(this.accountLoyaltySectionFragment);
            replaceFragment(this.accountLoyaltySectionFragment, C9869R.id.fragment_view_group_container);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final boolean onAboutRowClicked(int id4) {
            FragmentManager supportFragmentManager;
            FragmentManager supportFragmentManager2;
            FragmentActivity activity;
            FragmentManager supportFragmentManager3;
            switch (id4) {
                case 1:
                    if (!getDependencies().getLaunchListLogic().shouldShowCustomerFirstGuarantee()) {
                        OmnitureTracking.trackClickSupportBooking();
                        DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017lCreateContactExpediaDialog = getAboutUtils().createContactExpediaDialog();
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                            dialogInterfaceOnCancelListenerC4017lCreateContactExpediaDialog.show(supportFragmentManager, "contactExpediaDialog");
                            break;
                        }
                    } else {
                        OmnitureTracking.trackCustomerFirstAccountLinkClick();
                        NavUtils.goToCustomerFirstSupportActivity(getContext());
                        break;
                    }
                    break;
                case 2:
                    getAboutUtils().openExpediaWebsite();
                    break;
                case 4:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openPrivacyPolicy();
                    break;
                case 5:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openTermsAndConditions();
                    break;
                case 6:
                    OmnitureTracking.trackClickAtolInformation();
                    WebViewActivity.IntentBuilder intentBuilder = new WebViewActivity.IntentBuilder(getContext());
                    String string = getString(C9869R.string.lawyer_label_atol_long_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    intentBuilder.setHtmlData(HtmlUtils.wrapInHeadAndBody(string));
                    startActivity(intentBuilder.getIntent());
                    break;
                case 7:
                    getAboutUtils().openOpenSourceLicenses();
                    break;
                case 8:
                    GdprPrivacySettingsActivity.Companion intentFactory = GdprPrivacySettingsActivity.INSTANCE;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    String string2 = getString(C17494R.string.manage_privacy_save_button);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    startActivity(intentFactory.createIntent(contextRequireContext, string2, "Account", "Accounts"));
                    break;
                case 9:
                    OmnitureTracking.trackClickClearPrivateData();
                    ClearPrivateDataDialog clearPrivateDataDialogNewInstance = ClearPrivateDataDialog.newInstance(getDependencies().getUserStateManager().isUserAuthenticated());
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null && (supportFragmentManager2 = activity3.getSupportFragmentManager()) != null) {
                        clearPrivateDataDialogNewInstance.show(supportFragmentManager2, "clearPrivateDataDialog");
                        break;
                    }
                    break;
                case 10:
                    getAboutUtils().rateApp();
                    break;
                case 11:
                    showCountrySelector();
                    break;
                case 12:
                    if (this.debugMenu == null) {
                        this.debugMenu = DebugMenuFactory.newInstance(requireActivity());
                    }
                    DebugMenu debugMenu = this.debugMenu;
                    if (debugMenu != null && (activity = getActivity()) != null) {
                        activity.startActivity(debugMenu.getSettingActivityIntent());
                        break;
                    }
                    break;
                case 13:
                    getContext();
                    break;
                case 16:
                    getAboutUtils().openAccountPage(getResources().getString(C9869R.string.account_settings_edit_webview_label));
                    break;
                case 18:
                    ClearRecentSearchesDialogFragment clearRecentSearchesDialogFragment = new ClearRecentSearchesDialogFragment();
                    FragmentActivity activity4 = getActivity();
                    if (activity4 != null && (supportFragmentManager3 = activity4.getSupportFragmentManager()) != null) {
                        clearRecentSearchesDialogFragment.show(supportFragmentManager3, "clearRecentSearchesDialog");
                        break;
                    }
                    break;
                case 19:
                    OmnitureTracking.trackCustomerFirstAccountLinkClick();
                    getDependencies().getFriendReferralOmnitureTracking().trackInviteFriendClickInAccountFrg();
                    FriendReferralLauncher friendReferralLauncher = getDependencies().getFriendReferralLauncher();
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    friendReferralLauncher.goToInviteActivity(contextRequireContext2, RAF_ACCOUNTS_PAGE_LOCATION);
                    break;
                case 20:
                    getAboutUtils().openCouponsAndCreditsPage(getResources().getString(C9869R.string.account_settings_edit_webview_label));
                    break;
                case 21:
                    showAppThemeDialog();
                    getDependencies().getAccountSettingsViewModel().getAppThemeSelectorViewModel().trackDialogShown();
                    break;
                case 22:
                    getAboutUtils().openVrboTermsAndCondition();
                    break;
                case 23:
                    AccountDirectWordViewModel accountDirectWordViewModel = this.directWordViewModel;
                    if (accountDirectWordViewModel != null) {
                        Context contextRequireContext3 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        accountDirectWordViewModel.onClick(contextRequireContext3);
                        break;
                    }
                    break;
                case 24:
                    getAboutUtils().openTSAInfoNativePage();
                    break;
                case 25:
                    getAboutUtils().openPersonalInfoPage();
                    break;
                case 26:
                    if (getActivity() != null) {
                        ProfileAccountSettingsUtil profileAccountSettingsUtil = getProfileAccountSettingsUtil();
                        FragmentActivity fragmentActivityRequireActivity = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        profileAccountSettingsUtil.openFlightPreferencesPage(fragmentActivityRequireActivity);
                        break;
                    }
                    break;
                case ROW_FREQUENT_FLYER /* 27 */:
                    ProfileAccountSettingsUtil profileAccountSettingsUtil2 = getProfileAccountSettingsUtil();
                    FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    profileAccountSettingsUtil2.openFFM(fragmentActivityRequireActivity2);
                    break;
                case 28:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openAccountSettingsPage(getResources().getString(C10001R.string.account_settings_account_update));
                    break;
                case ROW_PAYMENT_CARDS /* 29 */:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openPaymentCardsPage(getResources().getString(C10001R.string.account_settings_payment_cards));
                    break;
                case 30:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openReviewsPage(getResources().getString(C10001R.string.account_settings_your_reviews));
                    break;
                case ROW_PASSPORT /* 31 */:
                    if (getActivity() != null) {
                        ProfileAccountSettingsUtil profileAccountSettingsUtil3 = getProfileAccountSettingsUtil();
                        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                        profileAccountSettingsUtil3.openPassport(fragmentActivityRequireActivity3);
                        break;
                    }
                    break;
                case 32:
                    WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
                    getAboutUtils().openHcomCreditCardMenu(getResources().getString(C9869R.string.hotels_credit_card_menu));
                    break;
                case 33:
                    if (getDependencies().getFeatureConfiguration().shouldNotLoadNativeAppCookieToCookieManager()) {
                        getWebViewCookieHandler().loadNativeAppCookieToCookieManagerIfEnabled(false);
                    }
                    getAboutUtils().openDoNotSellMyPersonalInformation();
                    break;
                case 34:
                    getAboutUtils().openSortOrderDisclosure();
                    break;
                case 35:
                    getAboutUtils().openCreditCardPillarPage();
                    break;
                case 37:
                    getAboutUtils().openLegalInformation(requireContext(), getString(C9869R.string.legal_information_label));
                    break;
                case ROW_ACCESSIBILITY_POLICY /* 38 */:
                    getAboutUtils().openAccessibilityPolicy(requireContext(), getString(C9869R.string.accessibility_label));
                    break;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.Fragment
        public void onAttach(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.onAttach(context);
            getDependencies().getUserAccountRefresher().addUserAccountRefreshListener(this);
            if (context instanceof AccountFragmentListener) {
                ((AccountFragmentListener) context).onAccountFragmentAttached(this);
            }
            InterfaceC83962c interfaceC83962cSubscribe = getDependencies().getUserLoginStateChangeListener().getUserLoginStateChanged().subscribe(new C98791());
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }

        public final void onCopyrightLogoClick() {
            getAboutUtils().openExpediaLogoWebsite();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            return inflater.inflate(C9869R.layout.fragment_account_settings, container, false);
        }

        @Override // androidx.fragment.app.Fragment
        public void onDetach() {
            super.onDetach();
            this.accountFragment = null;
            this.appSettingsFragment = null;
            this.supportFragment = null;
            this.copyrightFragment = null;
            this.legalFragment = null;
            this.debugFragment = null;
            this.communicateFragment = null;
            this.accountLoyaltySectionFragment = null;
            this.debugMenu = null;
            getSignInButton().setOnClickListener(null);
            getSignOutButton().setOnClickListener(null);
            getScrollContainer().setOnScrollChangeListener(null);
            getDependencies().getUserAccountRefresher().removeUserAccountRefreshListener(this);
            this.compositeDisposable.m264282e();
        }

        public final void onPrivateDataCleared() {
            getDependencies().getUisPrimeUserTraceIdFetcher().getUserTraceId();
            adjustLoggedInViews();
            Toast.makeText(getContext(), C9869R.string.toast_private_data_cleared, 1).show();
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            this.shouldShowNewAccountDesign = getIfShouldShowNewAccountSectionDesign();
            adjustLoggedInViews();
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            super.onStart();
            getSignInButton().setVisibility(8);
        }

        @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
        public void onUserAccountRefreshFailed() {
            adjustLoggedInViews();
        }

        @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
        public void onUserAccountRefreshed() {
            adjustLoggedInViews();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            final FragmentActivity activity;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            AbstractC4020m0 abstractC4020m0M18184r = getChildFragmentManager().m18184r();
            Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction(...)");
            Context context = getContext();
            if (context == null || (activity = getActivity()) == null) {
                return;
            }
            setUpNotificationBanner();
            AboutSectionWithCustomLayoutFragment aboutSectionWithCustomLayoutFragmentBuild = (AboutSectionWithCustomLayoutFragment) C10637Ui.findSupportFragment(this, TAG_ACCOUNT);
            if (aboutSectionWithCustomLayoutFragmentBuild == null) {
                AboutSectionWithCustomLayoutFragment.Builder builder = new AboutSectionWithCustomLayoutFragment.Builder(context);
                builder.setTitle(C9869R.string.account_settings_menu_label);
                if (shouldShowClassicAccountPagesInSettings()) {
                    AboutSectionFragment.RowDescriptor rowDescriptor = new AboutSectionFragment.RowDescriptor();
                    rowDescriptor.clickTag = 28;
                    rowDescriptor.title = getString(C10001R.string.account_settings_account_update);
                    builder.addRow(rowDescriptor);
                    AboutSectionFragment.RowDescriptor rowDescriptor2 = new AboutSectionFragment.RowDescriptor();
                    rowDescriptor2.clickTag = ROW_PAYMENT_CARDS;
                    rowDescriptor2.title = getString(C10001R.string.account_settings_payment_cards);
                    builder.addRow(rowDescriptor2);
                    AboutSectionFragment.RowDescriptor rowDescriptor3 = new AboutSectionFragment.RowDescriptor();
                    rowDescriptor3.clickTag = 30;
                    rowDescriptor3.title = getString(C10001R.string.account_settings_your_reviews);
                    builder.addRow(rowDescriptor3);
                } else {
                    builder.addCustomViewRow(C9869R.layout.account_currency_section, 0, 17);
                    builder.addTwoLineRow(16, C10001R.string.account_settings_account_slim_card_label, C10001R.string.account_settings_account_slim_card_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_account_slim_card_subheading)).m113657b().toString());
                    builder.addTwoLineRow(25, C10001R.string.account_settings_personal_info_label, C10001R.string.account_settings_personal_info_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_personal_info_subheading)).m113657b().toString());
                    builder.addTwoLineRow(26, C10001R.string.account_settings_flight_preferences_label, C10001R.string.account_settings_flight_preferences_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_flight_preferences_subheading)).m113657b().toString());
                    builder.addTwoLineRow(ROW_PASSPORT, C10001R.string.account_settings_passport_label, C10001R.string.account_settings_passport_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_passport_subheading)).m113657b().toString());
                    builder.addTwoLineRow(24, C10001R.string.account_settings_tsa_info_label, C10001R.string.account_settings_tsa_info_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_tsa_info_subheading)).m113657b().toString());
                    builder.addTwoLineRow(ROW_FREQUENT_FLYER, C10001R.string.account_settings_frequent_flyer_label, C10001R.string.account_settings_frequent_flyer_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_frequent_flyer_subheading)).m113657b().toString());
                    if (shouldShowAccountCoupons()) {
                        builder.addTwoLineRow(20, C9869R.string.account_view_coupons_and_credits_label, C10001R.string.account_settings_coupons_slim_card_subheading, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C10001R.string.account_settings_coupons_slim_card_subheading)).m113657b().toString());
                    }
                }
                aboutSectionWithCustomLayoutFragmentBuild = builder.build();
                abstractC4020m0M18184r.m18380c(C9869R.id.section_account, aboutSectionWithCustomLayoutFragmentBuild, TAG_ACCOUNT);
                if (!getDependencies().getUserStateManager().isUserAuthenticated()) {
                    abstractC4020m0M18184r.mo18255o(aboutSectionWithCustomLayoutFragmentBuild);
                }
            }
            this.accountFragment = aboutSectionWithCustomLayoutFragmentBuild;
            getToolbar().setOnScrollChangeElevationListener(getScrollContainer());
            AboutSectionFragment aboutSectionFragmentBuild = (AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_APP_SETTINGS);
            if (aboutSectionFragmentBuild == null) {
                AboutSectionFragment.Builder builder2 = new AboutSectionFragment.Builder(context);
                builder2.setTitle(C9869R.string.about_section_app_settings);
                AppThemeSelectorViewModel appThemeSelectorViewModel = getDependencies().getAccountSettingsViewModel().getAppThemeSelectorViewModel();
                appThemeSelectorViewModel.trackImpression();
                if (!getDependencies().getFeatureConfiguration().shouldDisableNightMode()) {
                    AboutSectionFragment.RowDescriptor rowDescriptor4 = new AboutSectionFragment.RowDescriptor();
                    rowDescriptor4.clickTag = 21;
                    rowDescriptor4.title = getString(C9869R.string.choose_a_theme);
                    rowDescriptor4.description = appThemeSelectorViewModel.getAppThemeSettingText();
                    rowDescriptor4.contentDescription = C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", rowDescriptor4.title + TypeaheadConstants.DOT_VALUE + rowDescriptor4.description).m113657b().toString();
                    builder2.addRow(rowDescriptor4);
                }
                if (getDependencies().getFeatureConfiguration().isRegionSwitchingEnabled()) {
                    AboutSectionFragment.RowDescriptor rowDescriptor5 = new AboutSectionFragment.RowDescriptor();
                    rowDescriptor5.clickTag = 11;
                    rowDescriptor5.title = getString(C9869R.string.preference_point_of_sale_title_region);
                    rowDescriptor5.description = getCountryDescription();
                    rowDescriptor5.contentDescription = C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", rowDescriptor5.title + ". " + rowDescriptor5.description).m113657b().toString();
                    builder2.addRow(rowDescriptor5);
                }
                if (builder2.getRowSize() > 0) {
                    aboutSectionFragmentBuild = builder2.build();
                    abstractC4020m0M18184r.m18380c(C9869R.id.section_app_settings, aboutSectionFragmentBuild, TAG_APP_SETTINGS);
                }
            }
            this.appSettingsFragment = aboutSectionFragmentBuild;
            AboutSectionFragment aboutSectionFragmentBuild2 = (AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_SUPPORT);
            if (aboutSectionFragmentBuild2 == null) {
                AboutSectionFragment.Builder builder3 = new AboutSectionFragment.Builder(context);
                builder3.setTitle(C9869R.string.about_section_support);
                if (!getDependencies().getLaunchListLogic().shouldShowCustomerFirstGuarantee()) {
                    if (getDependencies().getPointOfSaleSource().getPointOfSale().getContactUsSupportArticleUrl() != null) {
                        builder3.addTwoLineRow(1, C9869R.string.italy_booking_support_title, C9869R.string.italy_booking_support_description, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.italy_booking_support_description)).m113657b().toString());
                    } else if (getDependencies().getFeatureConfiguration().shouldHandleForCarRentals()) {
                        Unit unit = Unit.f159932a;
                    } else {
                        builder3.addTwoLineRow(1, C9869R.string.booking_support_title, C9869R.string.booking_support_description, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.booking_support_description)).m113657b().toString());
                    }
                }
                AccountDirectWordViewModel accountDirectWordViewModel = this.directWordViewModel;
                if (accountDirectWordViewModel != null) {
                    builder3.addTwoLineRow(23, accountDirectWordViewModel.getTitle(), accountDirectWordViewModel.getSubtitle(), accountDirectWordViewModel.getContentDesc());
                }
                builder3.addRow(2, getPOSSpecificWebsiteSupportString(), C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getPOSSpecificWebsiteSupportString()).m113657b().toString());
                if (getDependencies().getPointOfSaleSource().getPointOfSale().getPointOfSaleId() == PointOfSaleId.HCOM_UNITED_STATES) {
                    ABTestEvaluator abTestEvaluator = getDependencies().getAbTestEvaluator();
                    ABTest HcomCreditCardLink = AbacusUtils.HcomCreditCardLink;
                    Intrinsics.checkNotNullExpressionValue(HcomCreditCardLink, "HcomCreditCardLink");
                    if (abTestEvaluator.isVariant1(HcomCreditCardLink)) {
                        int i14 = C9869R.string.hotels_credit_card_menu;
                        builder3.addRow(32, i14, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113661k("description", i14).m113657b().toString());
                    }
                }
                aboutSectionFragmentBuild2 = builder3.build();
                abstractC4020m0M18184r.m18380c(C9869R.id.section_contact_us, aboutSectionFragmentBuild2, TAG_SUPPORT);
            }
            this.supportFragment = aboutSectionFragmentBuild2;
            AboutSectionFragment aboutSectionFragmentBuild3 = (AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_COMMUNICATE);
            if (aboutSectionFragmentBuild3 == null && getDependencies().getFeatureConfiguration().isCommunicateSectionEnabled()) {
                AboutSectionFragment.Builder builder4 = new AboutSectionFragment.Builder(context);
                builder4.setTitle(C9869R.string.about_section_communicate);
                if (getDependencies().getFeatureConfiguration().isRateOurAppEnabled()) {
                    builder4.addRow(10, C9869R.string.rate_our_app, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.rate_our_app)).m113657b().toString());
                }
                ABTestEvaluator abTestEvaluator2 = getDependencies().getAbTestEvaluator();
                ABTest HomeScreenFriendReferralCard = AbacusUtils.HomeScreenFriendReferralCard;
                Intrinsics.checkNotNullExpressionValue(HomeScreenFriendReferralCard, "HomeScreenFriendReferralCard");
                if (abTestEvaluator2.isVariant1(HomeScreenFriendReferralCard)) {
                    builder4.addRow(19, C9869R.string.invite_friend, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.invite_friend)).m113657b().toString());
                }
                aboutSectionFragmentBuild3 = builder4.build();
                abstractC4020m0M18184r.m18380c(C9869R.id.section_communicate, aboutSectionFragmentBuild3, TAG_COMMUNICATE);
            }
            this.communicateFragment = aboutSectionFragmentBuild3;
            if (((AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_SEARCH_HISTORY)) == null) {
                AboutSectionFragment.Builder builder5 = new AboutSectionFragment.Builder(context);
                builder5.setTitle(C9869R.string.about_section_search_history);
                builder5.addRow(18, C9869R.string.clear_recent_searches, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.clear_recent_searches)).m113657b().toString());
                abstractC4020m0M18184r.m18380c(C9869R.id.section_search_history, builder5.build(), TAG_SEARCH_HISTORY);
            }
            AboutSectionFragment aboutSectionFragmentBuild4 = (AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_LEGAL);
            if (aboutSectionFragmentBuild4 == null) {
                AboutSectionFragment.Builder builder6 = new AboutSectionFragment.Builder(context);
                builder6.setTitle(C9869R.string.legal_information);
                String hotelsResultsSortFaqUrl = getDependencies().getPointOfSaleSource().getPointOfSale().getHotelsResultsSortFaqUrl();
                if (hotelsResultsSortFaqUrl != null && !StringsKt.m130339n0(hotelsResultsSortFaqUrl)) {
                    builder6.addRow(34, C9869R.string.how_we_determine_sort_order, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.how_we_determine_sort_order)).m113657b().toString());
                }
                if (getDependencies().getPointOfSaleSource().getPointOfSale().isGdprEnabled()) {
                    builder6.addRow(C9869R.string.manage_privacy_settings, 8);
                }
                builder6.addRow(9, C9869R.string.clear_private_data, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.clear_private_data)).m113657b().toString());
                String vrboTermsAndConditionsURL = getDependencies().getPointOfSaleSource().getPointOfSale().getVrboTermsAndConditionsURL();
                if (vrboTermsAndConditionsURL == null || vrboTermsAndConditionsURL.length() == 0) {
                    String termsAndConditionsUrl = getDependencies().getPointOfSaleSource().getPointOfSale().getTermsAndConditionsUrl();
                    if (termsAndConditionsUrl != null && termsAndConditionsUrl.length() != 0) {
                        builder6.addRow(5, C9869R.string.info_label_terms_conditions, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.info_label_terms_conditions)).m113657b().toString());
                    }
                } else {
                    builder6.addRow(5, C9869R.string.clover_non_vrbo_terms_conditions, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.clover_non_vrbo_terms_conditions)).m113657b().toString());
                    builder6.addRow(22, C9869R.string.clover_vrbo_terms_conditions, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.clover_vrbo_terms_conditions)).m113657b().toString());
                }
                builder6.addRow(4, C9869R.string.info_label_privacy_policy, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.info_label_privacy_policy)).m113657b().toString());
                if (isDoNotSellMyPersonalInformationEnabled()) {
                    builder6.addRow(33, C9869R.string.do_not_sell_my_personal_information, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.do_not_sell_my_personal_information)).m113657b().toString());
                }
                if (getDependencies().getPointOfSaleSource().getPointOfSale().showAtolInfo()) {
                    builder6.addRow(6, C9869R.string.lawyer_label_atol_information, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.lawyer_label_atol_information)).m113657b().toString());
                }
                builder6.addRow(7, C9869R.string.open_source_software_licenses, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.open_source_software_licenses)).m113657b().toString());
                if (getDependencies().getPointOfSaleSource().getPointOfSale().getLegalInformationUrl() != null) {
                    builder6.addRow(37, C9869R.string.legal_information_label, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.legal_information_label)).m113657b().toString());
                }
                if (getDependencies().getPointOfSaleSource().getPointOfSale().getAccessibilityPolicyUrl() != null) {
                    builder6.addRow(ROW_ACCESSIBILITY_POLICY, C9869R.string.accessibility_label, C37921a.m113651c(context, C10001R.string.a11y_button_TEMPLATE).m113662l("description", getString(C9869R.string.accessibility_label)).m113657b().toString());
                }
                aboutSectionFragmentBuild4 = builder6.build();
                abstractC4020m0M18184r.m18380c(C9869R.id.section_legal, aboutSectionFragmentBuild4, TAG_LEGAL);
            }
            this.legalFragment = aboutSectionFragmentBuild4;
            AboutSectionFragment aboutSectionFragment = (AboutSectionFragment) C10637Ui.findSupportFragment(this, TAG_DEBUG_SETTINGS);
            setupClickstreamEventDebuggerSheet();
            this.debugFragment = aboutSectionFragment;
            CopyrightFragment copyrightFragmentBuild = (CopyrightFragment) C10637Ui.findSupportFragment(this, TAG_COPYRIGHT);
            if (copyrightFragmentBuild == null) {
                CopyrightFragment.Builder builder7 = new CopyrightFragment.Builder();
                builder7.setAppName(C9869R.string.app_copyright_name);
                builder7.setCopyright(getCopyrightString());
                builder7.setLogo(getDependencies().getAccountSettingsViewModel().getIcon());
                copyrightFragmentBuild = builder7.build();
                abstractC4020m0M18184r.m18380c(C9869R.id.section_copyright, copyrightFragmentBuild, TAG_COPYRIGHT);
            }
            this.copyrightFragment = copyrightFragmentBuild;
            abstractC4020m0M18184r.mo18250i();
            String string = context.getString(C9869R.string.brand_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            getSignInButton().setText(C37921a.m113651c(context, C9869R.string.Sign_in_with_TEMPLATE).m113664n("brand", string).m113657b().toString());
            getSignInButton().setContentDescription(C37921a.m113651c(getContext(), C9869R.string.Sign_in_with_cont_desc_TEMPLATE).m113662l("brand", string).m113657b());
            getSignInButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.account.fragment.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AccountSettingsFragment.onViewCreated$lambda$9(this.f46957d, activity, view2);
                }
            });
            getSignOutButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.account.fragment.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AccountSettingsFragment.onViewCreated$lambda$10(activity, view2);
                }
            });
        }

        public final void setAboutUtils(@NotNull AboutUtils aboutUtils) {
            Intrinsics.checkNotNullParameter(aboutUtils, "<set-?>");
            this.aboutUtils = aboutUtils;
        }

        public final void setDependencies(@NotNull Dependencies dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "<set-?>");
            this.dependencies = dependencies;
        }

        public final void setProfileAccountSettingsUtil(@NotNull ProfileAccountSettingsUtil profileAccountSettingsUtil) {
            Intrinsics.checkNotNullParameter(profileAccountSettingsUtil, "<set-?>");
            this.profileAccountSettingsUtil = profileAccountSettingsUtil;
        }

        public final void setWebViewCookieHandler(@NotNull WebViewCookieHandler webViewCookieHandler) {
            Intrinsics.checkNotNullParameter(webViewCookieHandler, "<set-?>");
            this.webViewCookieHandler = webViewCookieHandler;
        }

        public final void smoothScrollToTop() {
            getScrollContainer().smoothScrollTo(0, 0);
        }

        private final void setupClickstreamEventDebuggerSheet() {
        }
    }
