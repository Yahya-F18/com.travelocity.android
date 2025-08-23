package com.expedia.bookings.itin.confirmation.common;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4117m;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.utils.navigation.IntentableItinConfirmation;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider;
import com.expedia.bookings.services.AcceptOrderData;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sb3.AbstractC68185j;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ItinConfirmationActivity.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u008e\u00012\u00020\u00012\u00020\u0002:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001d\u0010\u0017\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001f\u0010\u0004JI\u0010*\u001a\u00020\f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#H\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010.\u001a\u00020\f2\u0006\u0010+\u001a\u00020\bH\u0000¢\u0006\u0004\b,\u0010-R(\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0004\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@R'\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150C0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010FR\u001b\u0010M\u001a\u00020H8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010J\u001a\u0004\bZ\u0010[R\u001b\u0010_\u001a\u00020X8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010J\u001a\u0004\b^\u0010[R\u001b\u0010b\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010J\u001a\u0004\ba\u0010[R*\u0010e\u001a\u00020c2\u0006\u0010d\u001a\u00020c8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010l\u001a\u00020k2\u0006\u0010d\u001a\u00020k8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR*\u0010s\u001a\u00020r2\u0006\u0010d\u001a\u00020r8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR*\u0010z\u001a\u00020y2\u0006\u0010d\u001a\u00020y8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR3\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0007\u0010d\u001a\u00030\u0080\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R3\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010d\u001a\u00030\u0087\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0090\u0001²\u0006\u000f\u0010\u008f\u0001\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivity;", "<init>", "()V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapter;", "createRecyclerViewAdapter", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapter;", "", "tripId", "Landroid/content/Context;", "context", "", "screenshotSharing", "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "showShareBanner", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;Landroid/content/Context;)V", "viewItinerary", "", "", "list", "observeTripAttachSavingsCard", "(Ljava/util/List;)V", "setupDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onBackPressed", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "state", "Ln0/i1;", "", "showErrorDialog", "showLoading", "dismissClicked", "stateHandler$trips_release", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Ln0/i1;Ln0/i1;Ln0/i1;)V", "stateHandler", "tokenUrl", "launchWalletToken$trips_release", "(Ljava/lang/String;)V", "launchWalletToken", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationBannersViewModel;", "bannersViewModel$delegate", "Lkotlin/Lazy;", "getBannersViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationBannersViewModel;", "bannersViewModel", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "tripsSavingsViewModel$delegate", "getTripsSavingsViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "tripsSavingsViewModel", "Law3/i;", "", "confirmationBanners$delegate", "getConfirmationBanners", "()Law3/i;", "confirmationBanners", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/expedia/android/design/component/UDSButton;", "viewItineraryButton$delegate", "getViewItineraryButton", "()Lcom/expedia/android/design/component/UDSButton;", "viewItineraryButton", "Lcom/expedia/bookings/itin/confirmation/common/support/view/ItinConfirmBottomSheetWrapperView;", "bottomSheetWrapperView$delegate", "getBottomSheetWrapperView", "()Lcom/expedia/bookings/itin/confirmation/common/support/view/ItinConfirmBottomSheetWrapperView;", "bottomSheetWrapperView", "Landroidx/compose/ui/platform/ComposeView;", "consentSheetView$delegate", "getConsentSheetView", "()Landroidx/compose/ui/platform/ComposeView;", "consentSheetView", "shareBanner$delegate", "getShareBanner", "shareBanner", "composeContainer$delegate", "getComposeContainer", "composeContainer", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "value", "viewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/itin/confirmation/common/RedirectMorNavigator;", "redirectMorNavigator", "Lcom/expedia/bookings/itin/confirmation/common/RedirectMorNavigator;", "getRedirectMorNavigator", "()Lcom/expedia/bookings/itin/confirmation/common/RedirectMorNavigator;", "setRedirectMorNavigator", "(Lcom/expedia/bookings/itin/confirmation/common/RedirectMorNavigator;)V", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "screenShotTripsProvider", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "getScreenShotTripsProvider", "()Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "setScreenShotTripsProvider", "(Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationScreenshotSharingHelper;", "itinConfirmationScreenshotSharingHelper", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationScreenshotSharingHelper;", "getItinConfirmationScreenshotSharingHelper", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationScreenshotSharingHelper;", "setItinConfirmationScreenshotSharingHelper", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationScreenshotSharingHelper;)V", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "getItinCheckoutUtil", "()Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "setItinCheckoutUtil", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "Companion", "shouldShowConsentView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationActivity extends AbstractAppCompatActivity implements ItinActivity {

    /* renamed from: bannersViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bannersViewModel;
    public ItinCheckoutUtil itinCheckoutUtil;
    public ItinConfirmationScreenshotSharingHelper itinConfirmationScreenshotSharingHelper;
    public RedirectMorNavigator redirectMorNavigator;
    public ScreenShotTripsProvider screenShotTripsProvider;
    public TnLEvaluator tnlEvaluator;

    /* renamed from: tripsSavingsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripsSavingsViewModel;
    public ItinConfirmationViewModel viewModel;
    public C4095g1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "viewItineraryButton", "getViewItineraryButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "bottomSheetWrapperView", "getBottomSheetWrapperView()Lcom/expedia/bookings/itin/confirmation/common/support/view/ItinConfirmBottomSheetWrapperView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "consentSheetView", "getConsentSheetView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "shareBanner", "getShareBanner()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationActivity.class, "composeContainer", "getComposeContainer()Landroidx/compose/ui/platform/ComposeView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: confirmationBanners$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy confirmationBanners = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItinConfirmationActivity.confirmationBanners_delegate$lambda$2(this.f48479d);
        }
    });

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView = KotterKnifeKt.bindView(this, C9867R.id.itin_confirmation_recycler_view);

    /* renamed from: viewItineraryButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewItineraryButton = KotterKnifeKt.bindView(this, C9867R.id.view_itinerary_button);

    /* renamed from: bottomSheetWrapperView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomSheetWrapperView = KotterKnifeKt.bindView(this, C9867R.id.bottomSheet);

    /* renamed from: consentSheetView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty consentSheetView = KotterKnifeKt.bindView(this, C9867R.id.customerConsentSheet);

    /* renamed from: shareBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty shareBanner = KotterKnifeKt.bindView(this, C9867R.id.itin_confimation_share_banner);

    /* renamed from: composeContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty composeContainer = KotterKnifeKt.bindView(this, C9867R.id.itin_compose_container);

    /* compiled from: ItinConfirmationActivity.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0017¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationActivity$Companion;", "Lcom/expedia/bookings/itin/utils/navigation/IntentableItinConfirmation;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "itinErrorId", "", "totalPrice", "isBookingFlipped", "", "orderId", "tripId", "checkoutHotelUpsellData", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion implements IntentableItinConfirmation {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.expedia.bookings.itin.utils.navigation.IntentableItinConfirmation
        @JvmStatic
        @NotNull
        public Intent createIntent(@NotNull Context context, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinConfirmationType itinConfirmationType, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser, String itinErrorId, String totalPrice, boolean isBookingFlipped, @NotNull String orderId, @NotNull String tripId, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
            Intrinsics.checkNotNullParameter(itinConfirmationType, "itinConfirmationType");
            Intrinsics.checkNotNullParameter(itinIdentifierGsonParser, "itinIdentifierGsonParser");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            Intrinsics.checkNotNullParameter(checkoutHotelUpsellData, "checkoutHotelUpsellData");
            Intent intent = new Intent(context, (Class<?>) ItinConfirmationActivity.class);
            intent.putExtra("ITIN_IDENTIFIER", itinIdentifierGsonParser.toJson(itinIdentifier));
            intent.putExtra("ITIN_CONFIRMATION_TYPE", itinConfirmationType);
            intent.putExtra("ITIN_ERROR_ID", itinErrorId);
            intent.putExtra("TOTAL_PRICE", totalPrice);
            intent.putExtra("BOOKING_FLIPPED", isBookingFlipped);
            intent.putExtra("ORDER_ID", orderId);
            intent.putExtra("TRIP_ID", tripId);
            intent.putExtra("HOTEL_UPSELL_DATA", checkoutHotelUpsellData);
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: ItinConfirmationActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$observeTripAttachSavingsCard$2 */
    public /* synthetic */ class C113982 extends FunctionReferenceImpl implements Function0<Unit> {
        public C113982(Object obj) {
            super(0, obj, ItinConfirmationActivity.class, "viewItinerary", "viewItinerary()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ItinConfirmationActivity) this.receiver).viewItinerary();
        }
    }

    /* compiled from: ItinConfirmationActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$4", m123675f = "ItinConfirmationActivity.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$4 */
    public static final class C114004 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $baseSize;
        final /* synthetic */ List<Object> $list;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114004(List<? extends Object> list, int i14, Continuation<? super C114004> continuation) {
            super(2, continuation);
            this.$list = list;
            this.$baseSize = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationActivity.this.new C114004(this.$list, this.$baseSize, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i confirmationBanners = ItinConfirmationActivity.this.getConfirmationBanners();
                final ItinConfirmationActivity itinConfirmationActivity = ItinConfirmationActivity.this;
                final List<Object> list = this.$list;
                final int i15 = this.$baseSize;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.onCreate.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<Object>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<Object> list2, Continuation<? super Unit> continuation) {
                        itinConfirmationActivity.getViewModel().getAdapterViewModel().getUpdateListItems().invoke(CollectionsKt.m123319V0(CollectionsKt.m123336i1(list, i15), list2));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (confirmationBanners.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C114004) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinConfirmationActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$1", m123675f = "ItinConfirmationActivity.kt", m123676l = {235}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$1 */
    public static final class C114011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripId;
        int label;

        /* compiled from: ItinConfirmationActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$1$1", m123675f = "ItinConfirmationActivity.kt", m123676l = {236}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $tripId;
            int label;
            final /* synthetic */ ItinConfirmationActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ItinConfirmationActivity itinConfirmationActivity, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = itinConfirmationActivity;
                this.$tripId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$tripId, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Uri> uriScreenshot = this.this$0.getScreenShotTripsProvider().getScreenshotDetector().getUriScreenshot();
                    final ItinConfirmationActivity itinConfirmationActivity = this.this$0;
                    final String str = this.$tripId;
                    InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.screenshotSharing.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                            if (uri != null) {
                                ItinConfirmationActivity itinConfirmationActivity2 = itinConfirmationActivity;
                                String str2 = str;
                                ScreenShotTripsProvider screenShotTripsProvider = itinConfirmationActivity2.getScreenShotTripsProvider();
                                if (str2 == null) {
                                    str2 = "";
                                }
                                Object objCallCreateTripInviteService = screenShotTripsProvider.callCreateTripInviteService(str2, Constants.PAGE_NAME_ITIN_CONFIRMATION, itinConfirmationActivity2.getItinConfirmationScreenshotSharingHelper().getCustomerPlacementId(), continuation);
                                if (objCallCreateTripInviteService == C23268a.m68194g()) {
                                    return objCallCreateTripInviteService;
                                }
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (uriScreenshot.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114011(String str, Continuation<? super C114011> continuation) {
            super(2, continuation);
            this.$tripId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationActivity.this.new C114011(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ItinConfirmationActivity itinConfirmationActivity = ItinConfirmationActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(itinConfirmationActivity, this.$tripId, null);
                this.label = 1;
                if (C4124p0.m18742b(itinConfirmationActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C114011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinConfirmationActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$2", m123675f = "ItinConfirmationActivity.kt", m123676l = {249}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$2 */
    public static final class C114022 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* compiled from: ItinConfirmationActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$2$1", m123675f = "ItinConfirmationActivity.kt", m123676l = {Constants.SWIPE_THRESHOLD_VELOCITY}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$screenshotSharing$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ItinConfirmationActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ItinConfirmationActivity itinConfirmationActivity, Context context, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = itinConfirmationActivity;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$context, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                    InterfaceC5605i0<StateShareParams> tripsShareData = this.this$0.getScreenShotTripsProvider().getTripInviteProvider().getTripsShareData();
                    final ItinConfirmationActivity itinConfirmationActivity = this.this$0;
                    final Context context = this.$context;
                    InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.screenshotSharing.2.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                            String string;
                            ShareParams shareParams = stateShareParams.getShareParams();
                            if (shareParams != null) {
                                ItinConfirmationActivity itinConfirmationActivity2 = itinConfirmationActivity;
                                Context context2 = context;
                                if (itinConfirmationActivity2.getItinConfirmationScreenshotSharingHelper().isVariant1()) {
                                    itinConfirmationActivity2.getScreenShotTripsProvider().showIntentWithText(context2, shareParams, itinConfirmationActivity2.getItinConfirmationScreenshotSharingHelper().getLob());
                                } else if (itinConfirmationActivity2.getItinConfirmationScreenshotSharingHelper().isVariant2()) {
                                    itinConfirmationActivity2.showShareBanner(shareParams, context2);
                                }
                            } else {
                                Context context3 = context;
                                ItinConfirmationActivity itinConfirmationActivity3 = itinConfirmationActivity;
                                Exception error = stateShareParams.getError();
                                if (error == null || (string = error.getMessage()) == null) {
                                    string = context3 != null ? context3.getString(C9867R.string.sdui_snackbar_error_default) : null;
                                    if (string == null) {
                                        string = "";
                                    }
                                }
                                itinConfirmationActivity3.getScreenShotTripsProvider().showInfoSnackBar(string, context3);
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (tripsShareData.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114022(Context context, Continuation<? super C114022> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationActivity.this.new C114022(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ItinConfirmationActivity itinConfirmationActivity = ItinConfirmationActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(itinConfirmationActivity, this.$context, null);
                this.label = 1;
                if (C4124p0.m18742b(itinConfirmationActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C114022) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ItinConfirmationActivity() {
        final Function0 function0 = null;
        this.bannersViewModel = new C4092f1(Reflection.m123839c(ItinConfirmationBannersViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48477d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$special$$inlined$viewModels$default$3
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
        this.tripsSavingsViewModel = new C4092f1(Reflection.m123839c(TripsAttachSavingsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48478d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$special$$inlined$viewModels$default$6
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC5604i confirmationBanners_delegate$lambda$2(ItinConfirmationActivity itinConfirmationActivity) {
        return C5608k.m25660K(itinConfirmationActivity.getBannersViewModel().getCombinedSharedUiDataItemsFlow(), C4117m.m18717a(itinConfirmationActivity.getTripsSavingsViewModel().getTripsAttachLodgingBanner()), new ItinConfirmationActivity$confirmationBanners$2$1(null));
    }

    @JvmStatic
    @NotNull
    public static Intent createIntent(@NotNull Context context, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinConfirmationType itinConfirmationType, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface, String str, String str2, boolean z14, @NotNull String str3, @NotNull String str4, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData) {
        return INSTANCE.createIntent(context, itinIdentifier, itinConfirmationType, itinIdentifierGsonParserInterface, str, str2, z14, str3, str4, checkoutHotelUpsellData);
    }

    private final ItinConfirmationRecyclerViewAdapter createRecyclerViewAdapter() {
        return new ItinConfirmationRecyclerViewAdapter(getViewModel().getAdapterViewModel());
    }

    private final ItinConfirmationBannersViewModel getBannersViewModel() {
        return (ItinConfirmationBannersViewModel) this.bannersViewModel.getValue();
    }

    private final ComposeView getComposeContainer() {
        return (ComposeView) this.composeContainer.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5604i<List<Object>> getConfirmationBanners() {
        return (InterfaceC5604i) this.confirmationBanners.getValue();
    }

    private final TripsAttachSavingsViewModel getTripsSavingsViewModel() {
        return (TripsAttachSavingsViewModel) this.tripsSavingsViewModel.getValue();
    }

    private final void observeTripAttachSavingsCard(final List<? extends Object> list) {
        getTripsSavingsViewModel().getTripAttachSavingsBanners().m18669j(this, new ItinConfirmationActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItinConfirmationActivity.observeTripAttachSavingsCard$lambda$8(this.f48480d, list, (List) obj);
            }
        }));
        getBottomSheetWrapperView().setUpBottomSheetWrapperView(getTripsSavingsViewModel(), this, new C113982(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeTripAttachSavingsCard$lambda$8(ItinConfirmationActivity itinConfirmationActivity, List list, List list2) {
        Function1<List<? extends Object>, Unit> updateListItems = itinConfirmationActivity.getViewModel().getAdapterViewModel().getUpdateListItems();
        Intrinsics.m123812g(list2);
        updateListItems.invoke(CollectionsKt.m123319V0(list, list2));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6(ItinConfirmationActivity itinConfirmationActivity) {
        itinConfirmationActivity.finish();
        return Unit.f159932a;
    }

    private final void screenshotSharing(String tripId, Context context) {
        if (getItinConfirmationScreenshotSharingHelper().isEnableScreenshotSharing()) {
            ScreenShotTripsProvider screenShotTripsProvider = getScreenShotTripsProvider();
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            screenShotTripsProvider.startScreenshotDetector(contentResolver, context);
            C84086k.m264625d(C4151y.m18797a(this), null, null, new C114011(tripId, null), 3, null);
            C84086k.m264625d(C4151y.m18797a(this), null, null, new C114022(context, null), 3, null);
        }
    }

    private final void setupDialog() {
        ComposeView composeContainer = getComposeContainer();
        composeContainer.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeContainer.setContent(C76975c.m241306c(-1649296936, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$setupDialog$1$1

            /* compiled from: ItinConfirmationActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$setupDialog$1$1$1 */
            public static final class C114031 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ ItinConfirmationActivity this$0;

                public C114031(ItinConfirmationActivity itinConfirmationActivity) {
                    this.this$0 = itinConfirmationActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$clickDismiss(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    interfaceC53449i1.setValue(Boolean.TRUE);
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
                        C3049b.m12472S(-1954812797, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.setupDialog.<anonymous>.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:319)");
                    }
                    InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(this.this$0.getViewModel().getWalletFLow(), null, null, interfaceC3048a, 48, 2);
                    interfaceC3048a.mo12271u(1299878981);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    InterfaceC53449i1<Boolean> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1299881317);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    InterfaceC53449i1<Boolean> interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1299883749);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    InterfaceC53449i1<Boolean> interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
                    interfaceC3048a.mo12262r();
                    this.this$0.stateHandler$trips_release((EGResult) interfaceC53426d3M167614a.getValue(), interfaceC53449i1, interfaceC53449i12, interfaceC53449i13);
                    interfaceC3048a.mo12271u(1299892375);
                    if (interfaceC53449i12.getValue().booleanValue()) {
                        C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048a, AbstractC68185j.c.f272778j, 6);
                    }
                    interfaceC3048a.mo12262r();
                    if (interfaceC53449i1.getValue().booleanValue() && !interfaceC53449i13.getValue().booleanValue()) {
                        interfaceC3048a.mo12271u(1299901713);
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new ItinConfirmationActivity$setupDialog$1$1$1$1$1(interfaceC53449i13);
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        WalletErrorDialogKt.WalletErrorDialog((Function0) ((KFunction) objMo12199O4), interfaceC3048a, 6);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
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
                    C3049b.m12472S(-1649296936, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.setupDialog.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:318)");
                }
                AppThemeKt.AppTheme(C76975c.m241308e(-1954812797, true, new C114031(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareBanner(final ShareParams shareParams, final Context context) {
        getShareBanner().setVisibility(0);
        getItinConfirmationScreenshotSharingHelper().setShareBannerVisible();
        getItinConfirmationScreenshotSharingHelper().trackShareBannerImpressionEvent();
        ComposeView shareBanner = getShareBanner();
        shareBanner.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        shareBanner.setContent(C76975c.m241306c(2127024253, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$showShareBanner$1$1

            /* compiled from: ItinConfirmationActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$showShareBanner$1$1$1 */
            public static final class C114041 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ Context $context;
                final /* synthetic */ ShareParams $shareParams;
                final /* synthetic */ ItinConfirmationActivity this$0;

                public C114041(ItinConfirmationActivity itinConfirmationActivity, Context context, ShareParams shareParams) {
                    this.this$0 = itinConfirmationActivity;
                    this.$context = context;
                    this.$shareParams = shareParams;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(ItinConfirmationActivity itinConfirmationActivity, Context context, ShareParams shareParams) {
                    itinConfirmationActivity.getScreenShotTripsProvider().showIntentWithText(context, shareParams, itinConfirmationActivity.getItinConfirmationScreenshotSharingHelper().getLob());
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
                        C3049b.m12472S(1353698674, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.showShareBanner.<anonymous>.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:277)");
                    }
                    ShareBannerData shareBannerData = this.this$0.getItinConfirmationScreenshotSharingHelper().getShareBannerData();
                    ShareBannerViewModel shareBannerViewModel = this.this$0.getItinConfirmationScreenshotSharingHelper().getShareBannerViewModel();
                    String lob = this.this$0.getItinConfirmationScreenshotSharingHelper().getLob();
                    interfaceC3048a.mo12271u(-229450775);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.$shareParams);
                    final ItinConfirmationActivity itinConfirmationActivity = this.this$0;
                    final Context context = this.$context;
                    final ShareParams shareParams = this.$shareParams;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006d: CONSTRUCTOR (r4v1 'objMo12199O' java.lang.Object) = 
                              (r2v4 'itinConfirmationActivity' com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity A[DONT_INLINE])
                              (r3v0 'context' android.content.Context A[DONT_INLINE])
                              (r12v1 'shareParams' com.expedia.bookings.androidcommon.socialshare.ShareParams A[DONT_INLINE])
                             A[MD:(com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity, android.content.Context, com.expedia.bookings.androidcommon.socialshare.ShareParams):void (m)] (LINE:11) call: com.expedia.bookings.itin.confirmation.common.j.<init>(com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity, android.content.Context, com.expedia.bookings.androidcommon.socialshare.ShareParams):void type: CONSTRUCTOR in method: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$showShareBanner$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes4.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.itin.confirmation.common.j, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r14 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r13.mo12229d()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r13.mo12256p()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.showShareBanner.<anonymous>.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:277)"
                            r2 = 1353698674(0x50afcd72, float:2.35958149E10)
                            androidx.compose.runtime.C3049b.m12472S(r2, r14, r0, r1)
                        L1f:
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity r14 = r12.this$0
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationScreenshotSharingHelper r14 = r14.getItinConfirmationScreenshotSharingHelper()
                            oq2.a r0 = r14.getShareBannerData()
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity r14 = r12.this$0
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationScreenshotSharingHelper r14 = r14.getItinConfirmationScreenshotSharingHelper()
                            com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel r1 = r14.getShareBannerViewModel()
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity r14 = r12.this$0
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationScreenshotSharingHelper r14 = r14.getItinConfirmationScreenshotSharingHelper()
                            java.lang.String r6 = r14.getLob()
                            r14 = -229450775(0xfffffffff252dbe9, float:-4.1764933E30)
                            r13.mo12271u(r14)
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity r14 = r12.this$0
                            boolean r14 = r13.mo12203Q(r14)
                            android.content.Context r2 = r12.$context
                            boolean r2 = r13.mo12203Q(r2)
                            r14 = r14 | r2
                            com.expedia.bookings.androidcommon.socialshare.ShareParams r2 = r12.$shareParams
                            boolean r2 = r13.mo12203Q(r2)
                            r14 = r14 | r2
                            com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity r2 = r12.this$0
                            android.content.Context r3 = r12.$context
                            com.expedia.bookings.androidcommon.socialshare.ShareParams r12 = r12.$shareParams
                            java.lang.Object r4 = r13.mo12199O()
                            if (r14 != 0) goto L6b
                            androidx.compose.runtime.a$a r14 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r14 = r14.m12453a()
                            if (r4 != r14) goto L73
                        L6b:
                            com.expedia.bookings.itin.confirmation.common.j r4 = new com.expedia.bookings.itin.confirmation.common.j
                            r4.<init>(r2, r3, r12)
                            r13.mo12187I(r4)
                        L73:
                            r8 = r4
                            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
                            r13.mo12262r()
                            int r12 = oq2.ShareBannerData.f231588e
                            r10 = r12 | 384(0x180, float:5.38E-43)
                            r11 = 184(0xb8, float:2.58E-43)
                            java.lang.String r2 = "CONF"
                            r3 = 0
                            r4 = 0
                            r5 = 0
                            r7 = 0
                            r9 = r13
                            com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt.ShareBannerComponent(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                            boolean r12 = androidx.compose.runtime.C3049b.m12463J()
                            if (r12 == 0) goto L92
                            androidx.compose.runtime.C3049b.m12471R()
                        L92:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$showShareBanner$1$1.C114041.invoke(androidx.compose.runtime.a, int):void");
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
                        C3049b.m12472S(2127024253, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.showShareBanner.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:276)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(1353698674, true, new C114041(this.this$0, context, shareParams), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void viewItinerary() {
            getViewModel().viewItinerary(this);
            getViewModel().trackViewItineraryClick();
        }

        @NotNull
        public final ItinConfirmBottomSheetWrapperView getBottomSheetWrapperView() {
            return (ItinConfirmBottomSheetWrapperView) this.bottomSheetWrapperView.getValue(this, $$delegatedProperties[2]);
        }

        @NotNull
        public final ComposeView getConsentSheetView() {
            return (ComposeView) this.consentSheetView.getValue(this, $$delegatedProperties[3]);
        }

        @NotNull
        public final ItinCheckoutUtil getItinCheckoutUtil() {
            ItinCheckoutUtil itinCheckoutUtil = this.itinCheckoutUtil;
            if (itinCheckoutUtil != null) {
                return itinCheckoutUtil;
            }
            Intrinsics.m123828w("itinCheckoutUtil");
            return null;
        }

        @NotNull
        public final ItinConfirmationScreenshotSharingHelper getItinConfirmationScreenshotSharingHelper() {
            ItinConfirmationScreenshotSharingHelper itinConfirmationScreenshotSharingHelper = this.itinConfirmationScreenshotSharingHelper;
            if (itinConfirmationScreenshotSharingHelper != null) {
                return itinConfirmationScreenshotSharingHelper;
            }
            Intrinsics.m123828w("itinConfirmationScreenshotSharingHelper");
            return null;
        }

        @NotNull
        public final RecyclerView getRecyclerView() {
            return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final RedirectMorNavigator getRedirectMorNavigator() {
            RedirectMorNavigator redirectMorNavigator = this.redirectMorNavigator;
            if (redirectMorNavigator != null) {
                return redirectMorNavigator;
            }
            Intrinsics.m123828w("redirectMorNavigator");
            return null;
        }

        @NotNull
        public final ScreenShotTripsProvider getScreenShotTripsProvider() {
            ScreenShotTripsProvider screenShotTripsProvider = this.screenShotTripsProvider;
            if (screenShotTripsProvider != null) {
                return screenShotTripsProvider;
            }
            Intrinsics.m123828w("screenShotTripsProvider");
            return null;
        }

        @NotNull
        public final ComposeView getShareBanner() {
            return (ComposeView) this.shareBanner.getValue(this, $$delegatedProperties[4]);
        }

        @NotNull
        public final TnLEvaluator getTnlEvaluator() {
            TnLEvaluator tnLEvaluator = this.tnlEvaluator;
            if (tnLEvaluator != null) {
                return tnLEvaluator;
            }
            Intrinsics.m123828w("tnlEvaluator");
            return null;
        }

        @NotNull
        public final UDSButton getViewItineraryButton() {
            return (UDSButton) this.viewItineraryButton.getValue(this, $$delegatedProperties[1]);
        }

        @NotNull
        public final ItinConfirmationViewModel getViewModel() {
            ItinConfirmationViewModel itinConfirmationViewModel = this.viewModel;
            if (itinConfirmationViewModel != null) {
                return itinConfirmationViewModel;
            }
            Intrinsics.m123828w("viewModel");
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

        public final void launchWalletToken$trips_release(@NotNull String tokenUrl) {
            Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(tokenUrl)));
        }

        @Override // androidx.view.ComponentActivity, android.app.Activity
        @Deprecated
        @SuppressLint({"MissingSuperCall"})
        public void onBackPressed() {
            if (getBottomSheetWrapperView().dismissBottomSheet()) {
                return;
            }
            getViewModel().viewItinerary(this);
        }

        @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(C9867R.layout.itin_confirmation_activity);
            final String stringExtra = getIntent().getStringExtra("TOTAL_PRICE");
            String stringExtra2 = getIntent().getStringExtra("ORDER_ID");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            final String str = stringExtra2;
            final String stringExtra3 = getIntent().getStringExtra("TRIP_ID");
            CheckoutHotelUpsellData checkoutHotelUpsellData = Build.VERSION.SDK_INT >= 33 ? (CheckoutHotelUpsellData) getIntent().getParcelableExtra("HOTEL_UPSELL_DATA", CheckoutHotelUpsellData.class) : (CheckoutHotelUpsellData) getIntent().getParcelableExtra("HOTEL_UPSELL_DATA");
            CheckoutHotelUpsellData checkoutHotelUpsellData2 = checkoutHotelUpsellData == null ? new CheckoutHotelUpsellData(false, 0L, false, 0L, false, false, 63, null) : checkoutHotelUpsellData;
            final boolean booleanExtra = getIntent().getBooleanExtra("BOOKING_FLIPPED", false);
            final ComposeView consentSheetView = getConsentSheetView();
            consentSheetView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
            consentSheetView.setContent(C76975c.m241306c(-261833156, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$1$1

                /* compiled from: ItinConfirmationActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$1$1$1 */
                public static final class C113991 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ String $orderId;
                    final /* synthetic */ boolean $redirectMorFeatureEnabled;
                    final /* synthetic */ ComposeView $this_apply;
                    final /* synthetic */ String $totalPrice;
                    final /* synthetic */ String $tripId;
                    final /* synthetic */ ItinConfirmationActivity this$0;

                    public C113991(ItinConfirmationActivity itinConfirmationActivity, String str, String str2, String str3, ComposeView composeView, boolean z14) {
                        this.this$0 = itinConfirmationActivity;
                        this.$totalPrice = str;
                        this.$tripId = str2;
                        this.$orderId = str3;
                        this.$this_apply = composeView;
                        this.$redirectMorFeatureEnabled = z14;
                    }

                    private static final boolean invoke$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                        return interfaceC53449i1.getValue().booleanValue();
                    }

                    private static final void invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                        interfaceC53449i1.setValue(Boolean.valueOf(z14));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(ItinConfirmationActivity itinConfirmationActivity, String str, String str2, InterfaceC53449i1 interfaceC53449i1) {
                        itinConfirmationActivity.getItinCheckoutUtil().acceptBookingOrder(new AcceptOrderData(null, str, str2, "accept"));
                        invoke$lambda$2(interfaceC53449i1, false);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(ItinConfirmationActivity itinConfirmationActivity, ComposeView composeView) {
                        RedirectMorNavigator redirectMorNavigator = itinConfirmationActivity.getRedirectMorNavigator();
                        Context context = composeView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        redirectMorNavigator.navigateToDeeplink$trips_release("/home", context, true);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$8$lambda$7(ItinConfirmationActivity itinConfirmationActivity, String str, String str2) {
                        itinConfirmationActivity.getItinCheckoutUtil().acceptBookingOrder(new AcceptOrderData(null, str, str2, "reject"));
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
                            C3049b.m12472S(-849147983, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:149)");
                        }
                        interfaceC3048a.mo12271u(459406777);
                        boolean z14 = this.$redirectMorFeatureEnabled;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion.m12453a()) {
                            objMo12199O = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        if (TnLEvaluator.DefaultImpls.isVariant$default(this.this$0.getTnlEvaluator(), TnLMVTValue.NATIVE_CONFIRMATION_FLIP_BOOKING, false, 2, null) && invoke$lambda$1(interfaceC53449i1)) {
                            String str = this.$totalPrice;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = str;
                            interfaceC3048a.mo12271u(459421172);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$tripId) | interfaceC3048a.mo12268t(this.$orderId);
                            final ItinConfirmationActivity itinConfirmationActivity = this.this$0;
                            final String str3 = this.$tripId;
                            final String str4 = this.$orderId;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008e: CONSTRUCTOR (r6v1 'objMo12199O2' java.lang.Object) = 
                                      (r1v5 'itinConfirmationActivity' com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity A[DONT_INLINE])
                                      (r4v1 'str3' java.lang.String A[DONT_INLINE])
                                      (r5v1 'str4' java.lang.String A[DONT_INLINE])
                                      (r0v4 'interfaceC53449i1' n0.i1 A[DONT_INLINE])
                                     A[MD:(com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity, java.lang.String, java.lang.String, n0.i1):void (m)] (LINE:16) call: com.expedia.bookings.itin.confirmation.common.g.<init>(com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity, java.lang.String, java.lang.String, n0.i1):void type: CONSTRUCTOR in method: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes4.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.itin.confirmation.common.g, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 31 more
                                    */
                                /*
                                    Method dump skipped, instructions count: 279
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$onCreate$1$1.C113991.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(-261833156, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity.onCreate.<anonymous>.<anonymous> (ItinConfirmationActivity.kt:148)");
                            }
                            AppThemeKt.AppTheme(C76975c.m241308e(-849147983, true, new C113991(this.this$0, stringExtra, stringExtra3, str, consentSheetView, booleanExtra), interfaceC3048a, 54), interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                    setupDialog();
                    getViewModel().markPageLoadStarted();
                    RecyclerView recyclerView = getRecyclerView();
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    recyclerView.setAdapter(createRecyclerViewAdapter());
                    getViewItineraryButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.confirmation.common.e
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f48482d.viewItinerary();
                        }
                    });
                    getViewModel().updateAdapter();
                    List<Object> list = getViewModel().getAdapterViewModel().getList();
                    int size = list.size();
                    getTripsSavingsViewModel().fetchLodgingAttachBannerData(getViewModel().getItinObject());
                    getBannersViewModel().fetchBanners(getViewModel().getItinObject());
                    C84086k.m264625d(C4151y.m18797a(this), null, null, new C114004(list, size, null), 3, null);
                    observeTripAttachSavingsCard(list);
                    getViewModel().trackPageLoadComplete(checkoutHotelUpsellData2);
                    getViewModel().setFinishActivityCallback(new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ItinConfirmationActivity.onCreate$lambda$6(this.f48483d);
                        }
                    });
                    screenshotSharing(stringExtra3, this);
                }

                @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
                public void onDestroy() {
                    super.onDestroy();
                    if (getItinConfirmationScreenshotSharingHelper().isEnableScreenshotSharing()) {
                        getScreenShotTripsProvider().clearObservers();
                    }
                }

                public final void setItinCheckoutUtil(@NotNull ItinCheckoutUtil itinCheckoutUtil) {
                    Intrinsics.checkNotNullParameter(itinCheckoutUtil, "<set-?>");
                    this.itinCheckoutUtil = itinCheckoutUtil;
                }

                public final void setItinConfirmationScreenshotSharingHelper(@NotNull ItinConfirmationScreenshotSharingHelper itinConfirmationScreenshotSharingHelper) {
                    Intrinsics.checkNotNullParameter(itinConfirmationScreenshotSharingHelper, "<set-?>");
                    this.itinConfirmationScreenshotSharingHelper = itinConfirmationScreenshotSharingHelper;
                }

                public final void setRedirectMorNavigator(@NotNull RedirectMorNavigator redirectMorNavigator) {
                    Intrinsics.checkNotNullParameter(redirectMorNavigator, "<set-?>");
                    this.redirectMorNavigator = redirectMorNavigator;
                }

                public final void setScreenShotTripsProvider(@NotNull ScreenShotTripsProvider screenShotTripsProvider) {
                    Intrinsics.checkNotNullParameter(screenShotTripsProvider, "<set-?>");
                    this.screenShotTripsProvider = screenShotTripsProvider;
                }

                public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
                    Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
                    this.tnlEvaluator = tnLEvaluator;
                }

                public final void setViewModel(@NotNull ItinConfirmationViewModel itinConfirmationViewModel) {
                    Intrinsics.checkNotNullParameter(itinConfirmationViewModel, "<set-?>");
                    this.viewModel = itinConfirmationViewModel;
                }

                public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    this.viewModelFactory = cVar;
                }

                public final void stateHandler$trips_release(EGResult<WalletResponse> state, @NotNull InterfaceC53449i1<Boolean> showErrorDialog, @NotNull InterfaceC53449i1<Boolean> showLoading, @NotNull InterfaceC53449i1<Boolean> dismissClicked) {
                    Intrinsics.checkNotNullParameter(showErrorDialog, "showErrorDialog");
                    Intrinsics.checkNotNullParameter(showLoading, "showLoading");
                    Intrinsics.checkNotNullParameter(dismissClicked, "dismissClicked");
                    if (state instanceof EGResult.Loading) {
                        getComposeContainer().setVisibility(0);
                        Boolean bool = Boolean.FALSE;
                        showErrorDialog.setValue(bool);
                        dismissClicked.setValue(bool);
                        showLoading.setValue(Boolean.TRUE);
                        return;
                    }
                    if (!(state instanceof EGResult.Success)) {
                        if (state instanceof EGResult.Error) {
                            getComposeContainer().setVisibility(0);
                            showErrorDialog.setValue(Boolean.TRUE);
                            showLoading.setValue(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    getComposeContainer().setVisibility(8);
                    Boolean bool2 = Boolean.FALSE;
                    showErrorDialog.setValue(bool2);
                    showLoading.setValue(bool2);
                    String walletUrl = ((WalletResponse) ((EGResult.Success) state).getData()).getWalletUrl();
                    if (walletUrl != null) {
                        launchWalletToken$trips_release(walletUrl);
                    }
                }

                public static /* synthetic */ void getViewModelFactory$annotations() {
                }
            }
