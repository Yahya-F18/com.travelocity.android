package com.expedia.trips.legacy;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.EGClickListener;
import com.expedia.bookings.sdui.TripsSlimCardViewModel;
import com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider;
import com.expedia.bookings.sdui.triplist.SDUIRequestNotificationPermissionViewModel;
import com.expedia.bookings.sdui.triplist.TripsFragmentViewModel;
import com.expedia.bookings.survey.SurveyAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.offline.toast.TripsOfflineAppViewModel;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l43.InterfaceViewOnClickListenerC42988c;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sw3.AbstractC70099b;
import tz2.AbstractC74583o;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AbstractLegacyTripsFragment.kt */
@Metadata(m122959d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 ©\u00012\u00020\u0001:\u0002©\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0003J\u0019\u0010)\u001a\u00020\t2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*JZ\u00102\u001a\u00020\u00002K\u00101\u001aG\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0+¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\t2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u0010\u0003R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00040q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0016\u0010{\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|Rg\u0010~\u001aM\u0012I\u0012G\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0+0}8\u0004X\u0084\u0004¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008b\u0001\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0084\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R!\u0010\u0090\u0001\u001a\u00030\u008c\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0084\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0095\u0001\u001a\u00030\u0091\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0084\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R \u0010\u0099\u0001\u001a\u00020'8DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0084\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001a\u0010 \u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010\u009f\u0001R\u001a\u0010¡\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010\u009f\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001¨\u0006ª\u0001"}, m122960d2 = {"Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "isPullRefreshing", "Lcom/expedia/trips/legacy/LegacyTripTemplateLoadingState;", "getSwipeUpLoadingState", "(Z)Lcom/expedia/trips/legacy/LegacyTripTemplateLoadingState;", "", "observerShareData", "observeToolbarChanges", "setUpSnackbarJobs", "showDuet", "trackHotMip", "", "tokenUrl", "launchWalletToken", "(Ljava/lang/String;)V", "onStart", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbarViewModel", "showSnackbar", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "sduiPageInfo", "showDuetSurvey", "(Lcom/expedia/bookings/data/sdui/SDUIPageInfo;)V", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "ss", "setSnackbarShower", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;)V", "onDestroyView", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgsPara", "refresh", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "id", "loadingState", "required", "onChange", "addLoadingStateChangeListener", "(Lkotlin/jvm/functions/Function3;)Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "showToolbar", "updateToolBarState", "(Z)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "launchShareSheet", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "setupOfflineDialog", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lvj0/d;", "egSignalProvider", "Lvj0/d;", "getEgSignalProvider", "()Lvj0/d;", "setEgSignalProvider", "(Lvj0/d;)V", "Ltz2/o;", "experimentProvider", "Ltz2/o;", "getExperimentProvider", "()Ltz2/o;", "setExperimentProvider", "(Ltz2/o;)V", "Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "surveyAdapterProvider", "Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "getSurveyAdapterProvider", "()Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "setSurveyAdapterProvider", "(Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "networkUtil", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "getNetworkUtil", "()Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "setNetworkUtil", "(Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;)V", "Law3/e0;", "showToolBarDataFlow", "Law3/e0;", "Law3/s0;", "showToolbarData", "Law3/s0;", "Lcom/expedia/bookings/survey/SurveyAdapter;", "surveyAdapter", "Lcom/expedia/bookings/survey/SurveyAdapter;", "getSurveyAdapter", "()Lcom/expedia/bookings/survey/SurveyAdapter;", "setSurveyAdapter", "(Lcom/expedia/bookings/survey/SurveyAdapter;)V", "snackbarShower", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "", "onChangeListeners", "Ljava/util/List;", "getOnChangeListeners", "()Ljava/util/List;", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "state$delegate", "Lkotlin/Lazy;", "getState", "()Lcom/expedia/trips/legacy/TripTemplateBlockState;", "state", "legacyTripsFragmentBlockId$delegate", "getLegacyTripsFragmentBlockId", "()Ljava/lang/String;", "legacyTripsFragmentBlockId", "Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "offlineAppViewModel$delegate", "getOfflineAppViewModel", "()Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "offlineAppViewModel", "Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "viewModel", "tripsViewArgs$delegate", "getTripsViewArgs", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "Ln0/i1;", "showDialogState", "Ln0/i1;", "Lxv3/b2;", "snackbarJob", "Lxv3/b2;", "snackbarMessageJob", "snackbarOfflineMessageJob", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "setShareUtil", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class AbstractLegacyTripsFragment extends Fragment {

    @NotNull
    public static final String FER_ID_HOT_MIP_IMPRESSION = "App.TO.HOT.TripsTierModBannerPresented";

    /* renamed from: ID */
    @NotNull
    public static final String f55073ID = "id";

    @NotNull
    public static final String REF_ID_HOT_MIP_SELECTED = "App.TO.HOT.SR-Select.MIP";

    @NotNull
    public static final String STATE = "state";
    public InterfaceC77835d egSignalProvider;
    public AbstractC74583o experimentProvider;

    /* renamed from: legacyTripsFragmentBlockId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legacyTripsFragmentBlockId;
    public NetworkUtil networkUtil;

    /* renamed from: offlineAppViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offlineAppViewModel;

    @NotNull
    private final List<Function3<String, LegacyTripTemplateLoadingState, Boolean, Unit>> onChangeListeners;
    public IShareUtils shareUtil;

    @NotNull
    private final InterfaceC53449i1<Boolean> showDialogState;

    @NotNull
    private final InterfaceC5597e0<Boolean> showToolBarDataFlow;

    @NotNull
    private InterfaceC5625s0<Boolean> showToolbarData;
    private InterfaceC84046b2 snackbarJob;
    private InterfaceC84046b2 snackbarMessageJob;
    private InterfaceC84046b2 snackbarOfflineMessageJob;
    private SnackbarShower snackbarShower;

    /* renamed from: state$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy state;
    public SurveyAdapter surveyAdapter;
    public SurveyAdapterProvider surveyAdapterProvider;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: tripsViewArgs$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripsViewArgs;
    public UserState userState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;
    public static final int $stable = 8;

    /* compiled from: AbstractLegacyTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$observeToolbarChanges$1", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {217}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$observeToolbarChanges$1 */
    public static final class C180101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AbstractLegacyTripsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "show", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$observeToolbarChanges$1$1", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$observeToolbarChanges$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ AbstractLegacyTripsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AbstractLegacyTripsFragment abstractLegacyTripsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = abstractLegacyTripsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.getViewModel().setToolbarTitleState(this.Z$0);
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C180101(Continuation<? super C180101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractLegacyTripsFragment.this.new C180101(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 interfaceC5625s0 = AbstractLegacyTripsFragment.this.showToolbarData;
                if (interfaceC5625s0 != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(AbstractLegacyTripsFragment.this, null);
                    this.label = 1;
                    if (C5608k.m25696k(interfaceC5625s0, anonymousClass1, this) == objM68194g) {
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
            return ((C180101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractLegacyTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$observerShareData$1", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$observerShareData$1 */
    public static final class C180111 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180111(Continuation<? super C180111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractLegacyTripsFragment.this.new C180111(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<StateShareParams> inviteToTrip = AbstractLegacyTripsFragment.this.getViewModel().getInviteToTrip();
                final AbstractLegacyTripsFragment abstractLegacyTripsFragment = AbstractLegacyTripsFragment.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment.observerShareData.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                        ShareParams shareParams = stateShareParams.getShareParams();
                        if (shareParams != null) {
                            abstractLegacyTripsFragment.launchShareSheet(shareParams);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (inviteToTrip.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180111) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractLegacyTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$1", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {225}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$1 */
    public static final class C180121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180121(Continuation<? super C180121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractLegacyTripsFragment.this.new C180121(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Integer> displaySnackbar = AbstractLegacyTripsFragment.this.getViewModel().getDisplaySnackbar();
                final AbstractLegacyTripsFragment abstractLegacyTripsFragment = AbstractLegacyTripsFragment.this;
                InterfaceC5606j<? super Integer> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment.setUpSnackbarJobs.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(int i15, Continuation<? super Unit> continuation) {
                        abstractLegacyTripsFragment.showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(i15), 0, null, null, null, 61, null));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractLegacyTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$2", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {230}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$2 */
    public static final class C180132 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180132(Continuation<? super C180132> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractLegacyTripsFragment.this.new C180132(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SnackbarViewModel> displaySnackbarMessage = AbstractLegacyTripsFragment.this.getViewModel().getDisplaySnackbarMessage();
                final AbstractLegacyTripsFragment abstractLegacyTripsFragment = AbstractLegacyTripsFragment.this;
                InterfaceC5606j<? super SnackbarViewModel> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment.setUpSnackbarJobs.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SnackbarViewModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SnackbarViewModel snackbarViewModel, Continuation<? super Unit> continuation) {
                        abstractLegacyTripsFragment.showSnackbar(snackbarViewModel);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbarMessage.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180132) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractLegacyTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$4", m123675f = "AbstractLegacyTripsFragment.kt", m123676l = {238}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.AbstractLegacyTripsFragment$setUpSnackbarJobs$4 */
    public static final class C180144 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180144(Continuation<? super C180144> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractLegacyTripsFragment.this.new C180144(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> displaySnackbarOfflineMessage = AbstractLegacyTripsFragment.this.getOfflineAppViewModel().getDisplaySnackbarOfflineMessage();
                final AbstractLegacyTripsFragment abstractLegacyTripsFragment = AbstractLegacyTripsFragment.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment.setUpSnackbarJobs.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        abstractLegacyTripsFragment.showSnackbar(new SnackbarViewModel(str, null, 0, null, null, null, 62, null));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbarOfflineMessage.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180144) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractLegacyTripsFragment() {
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this.showToolBarDataFlow = interfaceC5597e0M25784a;
        this.showToolbarData = interfaceC5597e0M25784a;
        this.onChangeListeners = new ArrayList();
        this.state = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.legacy.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractLegacyTripsFragment.state_delegate$lambda$2(this.f55103d);
            }
        });
        this.legacyTripsFragmentBlockId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.legacy.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractLegacyTripsFragment.legacyTripsFragmentBlockId_delegate$lambda$3(this.f55105d);
            }
        });
        final Function0 function0 = null;
        this.offlineAppViewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsOfflineAppViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.trips.legacy.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f55078d.getViewModelFactory();
            }
        });
        Function0 function02 = new Function0() { // from class: com.expedia.trips.legacy.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f55080d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function03.invoke();
            }
        });
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.trips.legacy.AbstractLegacyTripsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function02);
        this.tripsViewArgs = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.legacy.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractLegacyTripsFragment.tripsViewArgs_delegate$lambda$6(this.f55083d);
            }
        });
        this.showDialogState = C53513x2.m167685f(bool, null, 2, null);
    }

    private final LegacyTripTemplateLoadingState getSwipeUpLoadingState(boolean isPullRefreshing) {
        List<AbstractC36062d<?>> listM18665f;
        List<AbstractC36062d<?>> listM18665f2;
        return (!isPullRefreshing || (listM18665f2 = getViewModel().getListItems().m18665f()) == null || listM18665f2.isEmpty() || getNetworkUtil().isOnline()) ? (!isPullRefreshing || (listM18665f = getViewModel().getListItems().m18665f()) == null || listM18665f.isEmpty()) ? isPullRefreshing ? LegacyTripTemplateLoadingState.LOADING : LegacyTripTemplateLoadingState.SUCCESS : LegacyTripTemplateLoadingState.REFRESHING : LegacyTripTemplateLoadingState.SUCCESS;
    }

    private final void launchWalletToken(String tokenUrl) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(tokenUrl)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String legacyTripsFragmentBlockId_delegate$lambda$3(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        String string;
        Bundle arguments = abstractLegacyTripsFragment.getArguments();
        return (arguments == null || (string = arguments.getString("id")) == null) ? TripsTemplateBlockType.UNKNOWN.getType() : string;
    }

    private final void observeToolbarChanges() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180101(null), 3, null);
    }

    private final void observerShareData() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180111(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(AbstractLegacyTripsFragment abstractLegacyTripsFragment, Boolean bool) {
        List<AbstractC36062d<?>> listM18665f;
        Iterator<T> it = abstractLegacyTripsFragment.onChangeListeners.iterator();
        while (it.hasNext()) {
            ((Function3) it.next()).invoke(abstractLegacyTripsFragment.getLegacyTripsFragmentBlockId(), !abstractLegacyTripsFragment.getNetworkUtil().isOnline() ? LegacyTripTemplateLoadingState.SUCCESS : (!bool.booleanValue() || (listM18665f = abstractLegacyTripsFragment.getViewModel().getListItems().m18665f()) == null || listM18665f.isEmpty()) ? bool.booleanValue() ? LegacyTripTemplateLoadingState.LOADING : abstractLegacyTripsFragment.getViewModel().getDisplayError().m18665f() instanceof DisplayError.Visible ? LegacyTripTemplateLoadingState.ERROR : LegacyTripTemplateLoadingState.SUCCESS : LegacyTripTemplateLoadingState.REFRESHING, Boolean.valueOf(abstractLegacyTripsFragment.getState().getRequired()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$12(AbstractLegacyTripsFragment abstractLegacyTripsFragment, DisplayError displayError) {
        if (displayError instanceof DisplayError.Visible) {
            Iterator<T> it = abstractLegacyTripsFragment.onChangeListeners.iterator();
            while (it.hasNext()) {
                ((Function3) it.next()).invoke(abstractLegacyTripsFragment.getLegacyTripsFragmentBlockId(), LegacyTripTemplateLoadingState.ERROR, Boolean.valueOf(abstractLegacyTripsFragment.getState().getRequired()));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14(AbstractLegacyTripsFragment abstractLegacyTripsFragment, String str) {
        Intrinsics.m123812g(str);
        abstractLegacyTripsFragment.launchWalletToken(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8(AbstractLegacyTripsFragment abstractLegacyTripsFragment, Boolean bool) {
        Intrinsics.m123812g(bool);
        LegacyTripTemplateLoadingState swipeUpLoadingState = abstractLegacyTripsFragment.getSwipeUpLoadingState(bool.booleanValue());
        Iterator<T> it = abstractLegacyTripsFragment.onChangeListeners.iterator();
        while (it.hasNext()) {
            ((Function3) it.next()).invoke(abstractLegacyTripsFragment.getLegacyTripsFragmentBlockId(), swipeUpLoadingState, Boolean.valueOf(abstractLegacyTripsFragment.getState().getRequired()));
        }
        return Unit.f159932a;
    }

    public static /* synthetic */ void refresh$default(AbstractLegacyTripsFragment abstractLegacyTripsFragment, TripsViewArgs tripsViewArgs, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
        if ((i14 & 1) != 0) {
            tripsViewArgs = null;
        }
        abstractLegacyTripsFragment.refresh(tripsViewArgs);
    }

    private final void setUpSnackbarJobs() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.snackbarJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180121(null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.snackbarMessageJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C180132(null), 3, null);
        getViewModel().getTimeStamp().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.setUpSnackbarJobs$lambda$15(this.f55098d, (Long) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        this.snackbarOfflineMessageJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner3), null, null, new C180144(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpSnackbarJobs$lambda$15(AbstractLegacyTripsFragment abstractLegacyTripsFragment, Long l14) {
        TripsOfflineAppViewModel offlineAppViewModel = abstractLegacyTripsFragment.getOfflineAppViewModel();
        Intrinsics.m123812g(l14);
        offlineAppViewModel.setDateTime(l14.longValue());
        return Unit.f159932a;
    }

    private final void showDuet() {
        getViewModel().getInvokeQualtrics().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.showDuet$lambda$17(this.f55074d, (SDUIPageInfo) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDuet$lambda$17(final AbstractLegacyTripsFragment abstractLegacyTripsFragment, final SDUIPageInfo sDUIPageInfo) {
        if ((abstractLegacyTripsFragment.getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) && sDUIPageInfo != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.expedia.trips.legacy.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55100d.showDuetSurvey(sDUIPageInfo);
                }
            }, 5000L);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripTemplateBlockState state_delegate$lambda$2(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        Bundle arguments = abstractLegacyTripsFragment.getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString("state") : null;
        if (string != null && string.length() != 0) {
            str = string;
        }
        if (str != null) {
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            TripTemplateBlockState tripTemplateBlockState = (TripTemplateBlockState) companion.mo175548b(C58471a.m182808u(TripTemplateBlockState.INSTANCE.serializer()), str);
            if (tripTemplateBlockState != null) {
                return tripTemplateBlockState;
            }
        }
        throw new RuntimeException("No overview query arguments provided.");
    }

    private final void trackHotMip() {
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.trackHotMip$lambda$20(this.f55085d, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackHotMip$lambda$20(AbstractLegacyTripsFragment abstractLegacyTripsFragment, List list) {
        Object next;
        SDUIImpressionAnalytics tag;
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics;
        SDUIAnalytics analytics;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AbstractC36062d abstractC36062d = (AbstractC36062d) next;
                if (abstractC36062d instanceof AbstractC36062d.SlimCard) {
                    AbstractC36062d.SlimCard slimCard = (AbstractC36062d.SlimCard) abstractC36062d;
                    InterfaceViewOnClickListenerC42988c interfaceViewOnClickListenerC42988cMo107865b = slimCard.mo107865b();
                    TripsSlimCardViewModel tripsSlimCardViewModel = interfaceViewOnClickListenerC42988cMo107865b instanceof TripsSlimCardViewModel ? (TripsSlimCardViewModel) interfaceViewOnClickListenerC42988cMo107865b : null;
                    EGClickListener clickListener = tripsSlimCardViewModel != null ? tripsSlimCardViewModel.getClickListener() : null;
                    EGClickListener.ActionHandler actionHandler = clickListener instanceof EGClickListener.ActionHandler ? (EGClickListener.ActionHandler) clickListener : null;
                    if (Intrinsics.m123810e((actionHandler == null || (analytics = actionHandler.getAnalytics()) == null) ? null : analytics.getRefId(), REF_ID_HOT_MIP_SELECTED)) {
                        break;
                    }
                    InterfaceViewOnClickListenerC42988c interfaceViewOnClickListenerC42988cMo107865b2 = slimCard.mo107865b();
                    TripsSlimCardViewModel tripsSlimCardViewModel2 = interfaceViewOnClickListenerC42988cMo107865b2 instanceof TripsSlimCardViewModel ? (TripsSlimCardViewModel) interfaceViewOnClickListenerC42988cMo107865b2 : null;
                    if (Intrinsics.m123810e((tripsSlimCardViewModel2 == null || (tag = tripsSlimCardViewModel2.getTag()) == null || (uisPrimeAnalytics = tag.getUisPrimeAnalytics()) == null) ? null : uisPrimeAnalytics.getReferrerId(), FER_ID_HOT_MIP_IMPRESSION)) {
                        break;
                    }
                }
            }
            AbstractC36062d abstractC36062d2 = (AbstractC36062d) next;
            if (abstractC36062d2 != null) {
                TripsFragmentViewModel viewModel = abstractLegacyTripsFragment.getViewModel();
                View view = abstractLegacyTripsFragment.getView();
                int id4 = view != null ? view.getId() : 0;
                Object objMo107865b = abstractC36062d2.getViewModel();
                TripsSlimCardViewModel tripsSlimCardViewModel3 = objMo107865b instanceof TripsSlimCardViewModel ? (TripsSlimCardViewModel) objMo107865b : null;
                viewModel.logTag(id4, tripsSlimCardViewModel3 != null ? tripsSlimCardViewModel3.getTag() : null);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsViewArgs tripsViewArgs_delegate$lambda$6(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        return abstractLegacyTripsFragment.getState().getTripsViewArgs();
    }

    @NotNull
    public final AbstractLegacyTripsFragment addLoadingStateChangeListener(@NotNull Function3<? super String, ? super LegacyTripTemplateLoadingState, ? super Boolean, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.onChangeListeners.add(onChange);
        return this;
    }

    @NotNull
    public final InterfaceC77835d getEgSignalProvider() {
        InterfaceC77835d interfaceC77835d = this.egSignalProvider;
        if (interfaceC77835d != null) {
            return interfaceC77835d;
        }
        Intrinsics.m123828w("egSignalProvider");
        return null;
    }

    @NotNull
    public final AbstractC74583o getExperimentProvider() {
        AbstractC74583o abstractC74583o = this.experimentProvider;
        if (abstractC74583o != null) {
            return abstractC74583o;
        }
        Intrinsics.m123828w("experimentProvider");
        return null;
    }

    @NotNull
    public final String getLegacyTripsFragmentBlockId() {
        return (String) this.legacyTripsFragmentBlockId.getValue();
    }

    @NotNull
    public final NetworkUtil getNetworkUtil() {
        NetworkUtil networkUtil = this.networkUtil;
        if (networkUtil != null) {
            return networkUtil;
        }
        Intrinsics.m123828w("networkUtil");
        return null;
    }

    @NotNull
    public final TripsOfflineAppViewModel getOfflineAppViewModel() {
        return (TripsOfflineAppViewModel) this.offlineAppViewModel.getValue();
    }

    @NotNull
    public final List<Function3<String, LegacyTripTemplateLoadingState, Boolean, Unit>> getOnChangeListeners() {
        return this.onChangeListeners;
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
    public final TripTemplateBlockState getState() {
        return (TripTemplateBlockState) this.state.getValue();
    }

    @NotNull
    public final SurveyAdapter getSurveyAdapter() {
        SurveyAdapter surveyAdapter = this.surveyAdapter;
        if (surveyAdapter != null) {
            return surveyAdapter;
        }
        Intrinsics.m123828w("surveyAdapter");
        return null;
    }

    @NotNull
    public final SurveyAdapterProvider getSurveyAdapterProvider() {
        SurveyAdapterProvider surveyAdapterProvider = this.surveyAdapterProvider;
        if (surveyAdapterProvider != null) {
            return surveyAdapterProvider;
        }
        Intrinsics.m123828w("surveyAdapterProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final TripsViewArgs getTripsViewArgs() {
        return (TripsViewArgs) this.tripsViewArgs.getValue();
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
        return null;
    }

    @NotNull
    public final TripsFragmentViewModel getViewModel() {
        return (TripsFragmentViewModel) this.viewModel.getValue();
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

    public final void launchShareSheet(@NotNull ShareParams shareParams) {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(GrowthConstants.TID_TRIP_SHARE_PREFIX);
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(getViewModel().getTripShareLobInfo());
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(StringsKt.m130301U(getViewModel().getTripShareRefIdInfo(), GrowthConstants.TID_TRIP_SHARE_MENU, false, 2, null) ? GrowthConstants.TID_TRIP_SHARE_MENU_POSTFIX : GrowthConstants.TID_TRIP_SHARE_POSTFIX);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IShareUtils shareUtil = getShareUtil();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intent growthShareIntent = shareUtil.getGrowthShareIntent(contextRequireContext, shareParams, string);
        if (growthShareIntent != null) {
            growthShareIntent.setFlags(268435456);
        }
        if (growthShareIntent != null) {
            startActivity(growthShareIntent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getViewModel().onDestroyView();
        InterfaceC84046b2 interfaceC84046b2 = this.snackbarJob;
        if (interfaceC84046b2 == null) {
            Intrinsics.m123828w("snackbarJob");
            interfaceC84046b2 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        InterfaceC84046b2 interfaceC84046b22 = this.snackbarMessageJob;
        if (interfaceC84046b22 == null) {
            Intrinsics.m123828w("snackbarMessageJob");
            interfaceC84046b22 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        InterfaceC84046b2 interfaceC84046b23 = this.snackbarOfflineMessageJob;
        if (interfaceC84046b23 == null) {
            Intrinsics.m123828w("snackbarOfflineMessageJob");
            interfaceC84046b23 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        TripsFragmentViewModel.refresh$default(getViewModel(), getTripsViewArgs(), false, 2, null);
        getOfflineAppViewModel().checkNetworkAndShowError();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        TripsFragmentViewModel viewModel = getViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewModel.setRequestPermissionVM$trips_release(new SDUIRequestNotificationPermissionViewModel(getEgSignalProvider(), contextRequireContext, null, 4, null));
        getViewModel().getDisplaySwipeUpLoading().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.onViewCreated$lambda$8(this.f55087d, (Boolean) obj);
            }
        }));
        getViewModel().getDisplayLoading().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.onViewCreated$lambda$10(this.f55090d, (Boolean) obj);
            }
        }));
        getViewModel().getDisplayError().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.onViewCreated$lambda$12(this.f55092d, (DisplayError) obj);
            }
        }));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext2, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(1731735500, true, new AbstractLegacyTripsFragment$onViewCreated$offlineDialogView$1$1(this)));
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.addView(composeView, new ViewGroup.LayoutParams(-1, -1));
        }
        trackHotMip();
        setUpSnackbarJobs();
        getViewModel().getOpenWalletApp().m18669j(getViewLifecycleOwner(), new AbstractLegacyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractLegacyTripsFragment.onViewCreated$lambda$14(this.f55094d, (String) obj);
            }
        }));
        showDuet();
        observeToolbarChanges();
        observerShareData();
    }

    public final void refresh(TripsViewArgs tripsViewArgsPara) {
        TripsFragmentViewModel viewModel = getViewModel();
        if (tripsViewArgsPara == null) {
            tripsViewArgsPara = getTripsViewArgs();
        }
        viewModel.refresh(tripsViewArgsPara, true);
        getOfflineAppViewModel().checkNetworkAndShowError();
    }

    public final void setEgSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
        this.egSignalProvider = interfaceC77835d;
    }

    public final void setExperimentProvider(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<set-?>");
        this.experimentProvider = abstractC74583o;
    }

    public final void setNetworkUtil(@NotNull NetworkUtil networkUtil) {
        Intrinsics.checkNotNullParameter(networkUtil, "<set-?>");
        this.networkUtil = networkUtil;
    }

    public final void setShareUtil(@NotNull IShareUtils iShareUtils) {
        Intrinsics.checkNotNullParameter(iShareUtils, "<set-?>");
        this.shareUtil = iShareUtils;
    }

    public final void setSnackbarShower(@NotNull SnackbarShower ss4) {
        Intrinsics.checkNotNullParameter(ss4, "ss");
        this.snackbarShower = ss4;
    }

    public final void setSurveyAdapter(@NotNull SurveyAdapter surveyAdapter) {
        Intrinsics.checkNotNullParameter(surveyAdapter, "<set-?>");
        this.surveyAdapter = surveyAdapter;
    }

    public final void setSurveyAdapterProvider(@NotNull SurveyAdapterProvider surveyAdapterProvider) {
        Intrinsics.checkNotNullParameter(surveyAdapterProvider, "<set-?>");
        this.surveyAdapterProvider = surveyAdapterProvider;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setupOfflineDialog() {
        this.showDialogState.setValue(Boolean.TRUE);
    }

    public final void showDuetSurvey(@NotNull SDUIPageInfo sduiPageInfo) {
        Intrinsics.checkNotNullParameter(sduiPageInfo, "sduiPageInfo");
        if ((getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) && isAdded() && getContext() != null) {
            SurveyAdapterProvider surveyAdapterProvider = getSurveyAdapterProvider();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            setSurveyAdapter(surveyAdapterProvider.create(contextRequireContext, sduiPageInfo));
            String str = null;
            if (Intrinsics.m123810e(sduiPageInfo.getBrand(), "expedia") && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_EXPEDIA, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_EXPEDIA;
            } else if (Intrinsics.m123810e(sduiPageInfo.getBrand(), HotelErrorTrackingConstantsKt.HOTELV2_LOB) && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_HCOM, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_HCOM;
            } else if (Intrinsics.m123810e(sduiPageInfo.getBrand(), "vrbo") && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_VRBO, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_VRBO;
            }
            if (str != null) {
                SurveyAdapter surveyAdapter = getSurveyAdapter();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                surveyAdapter.showSurvey(contextRequireContext2, str);
            }
        }
    }

    public final void showSnackbar(@NotNull SnackbarViewModel snackbarViewModel) {
        Intrinsics.checkNotNullParameter(snackbarViewModel, "snackbarViewModel");
        SnackbarShower snackbarShower = this.snackbarShower;
        if (snackbarShower == null) {
            Intrinsics.m123828w("snackbarShower");
            snackbarShower = null;
        }
        snackbarShower.showSnackbar(snackbarViewModel);
    }

    public final void updateToolBarState(boolean showToolbar) {
        this.showToolBarDataFlow.setValue(Boolean.valueOf(showToolbar));
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
