package com.expedia.packages.hotels.details;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelKt;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import com.expedia.hotels.infosite.HotelDetailPresenterViewModel;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.content.HotelDetailContentView;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.packages.C16389R;
import com.expedia.packages.hotels.details.PackagesHotelDetailsFragment;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.utils.PackagesInBoundFlightGreedyResultsHelper;
import com.expediagroup.egds.tokens.C18516a;
import hz2.C33416e;
import java.io.Serializable;
import js2.AbstractC37958f;
import k23.C38631d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p497oy.TrackingInfo;
import p658v0.C76975c;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xt3.InterfaceC83974a;
import yr2.C85994d;
import yr2.InterstitialAdVariants;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: PackagesHotelDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010#\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010H\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001¨\u0006Ñ\u0001"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "", "initializeProgressBarAnimation", "initViewsAndSubscriptions", "setUpHotelDetailPresenter", "setUpDetailViewModelSubscriptions", "makeHotelInfoCall", "makeStepIndicatorAndReviewsCall", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ShowInterstitialAd", "(Landroidx/compose/runtime/a;I)V", "handleNullSponsoredContent", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "multiItemSessionInfo", "multiSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "roomResponse", "goToNextScreen$packages_release", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)V", "goToNextScreen", "onResume", "onDestroy", "", "onBackPressed", "()Z", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/packages/hotels/details/PackageHotelDetailsFragmentViewModel;", "viewModelProvider", "Lxt3/a;", "getViewModelProvider", "()Lxt3/a;", "setViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "detailPresenter", "Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "getDetailPresenter", "()Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "setDetailPresenter", "(Lcom/expedia/hotels/infosite/HotelDetailPresenter;)V", "detailView", "Landroid/view/View;", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "floatingLoader", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/packages/hotels/details/PackageHotelDetailsFragmentViewModel;", "viewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Landroidx/compose/ui/platform/ComposeView;", "interstitialAdView", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomAreaContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/expedia/android/design/component/UDSLoader;", "progressIndicator", "Lcom/expedia/android/design/component/UDSLoader;", "Lk23/d;", "progressBarAnimator", "Lk23/d;", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "getNonFatalLogger", "()Lcom/expedia/bookings/services/NonFatalLogger;", "setNonFatalLogger", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packageSharedVM", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getPackageSharedVM", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "setPackageSharedVM", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "hotelDetailPresenterViewModel", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "getHotelDetailPresenterViewModel", "()Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "setHotelDetailPresenterViewModel", "(Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;)V", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getProductFlavourFeatureConfig", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "setProductFlavourFeatureConfig", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "setBrandNameSource", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "toolbarDuetSurveyImpl", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "getToolbarDuetSurveyImpl", "()Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "setToolbarDuetSurveyImpl", "(Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;)V", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "setHotelLauncher", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "setTripsViewDataHandler", "(Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtrics", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtrics", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtrics", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "baseHotelDetailViewModel", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "getBaseHotelDetailViewModel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setBaseHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "hotelMapViewModel", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "getHotelMapViewModel", "()Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "setHotelMapViewModel", "(Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;)V", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "setHotelTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)V", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "getLogger", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "setLogger", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "getEgMapMemoryLogger", "()Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "setEgMapMemoryLogger", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesHotelDetailsFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public BaseHotelDetailViewModel baseHotelDetailViewModel;
    private ConstraintLayout bottomAreaContainer;
    public BrandNameSource brandNameSource;
    public BuildConfigProvider buildConfigProvider;
    public HotelDetailPresenter detailPresenter;
    private View detailView;
    public EGMapMemoryLogger egMapMemoryLogger;
    private UDSFloatingLoader floatingLoader;
    public HotelDetailPresenterViewModel hotelDetailPresenterViewModel;
    public HotelLauncher hotelLauncher;
    public BaseHotelMapViewModel hotelMapViewModel;
    public HotelTracking hotelTracking;
    private ComposeView interstitialAdView;
    public FirebaseCrashlyticsLogger logger;
    public NonFatalLogger nonFatalLogger;
    public PackagesSharedViewModel packageSharedVM;
    public ProductFlavourFeatureConfig productFlavourFeatureConfig;
    private UDSLoader progressIndicator;
    public QualtricsSurvey qualtrics;
    public TnLEvaluator tnLEvaluator;
    public ToolbarDuetSurveyImpl toolbarDuetSurveyImpl;
    public TripsViewDataHandler tripsViewDataHandler;
    public UserState userState;
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<PackageHotelDetailsFragmentViewModel> viewModelProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.hotels.details.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PackagesHotelDetailsFragment.viewModel_delegate$lambda$0(this.f53486d);
        }
    });

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    @NotNull
    private C38631d progressBarAnimator = new C38631d();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowInterstitialAd$lambda$1(PackagesHotelDetailsFragment packagesHotelDetailsFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesHotelDetailsFragment.ShowInterstitialAd(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageHotelDetailsFragmentViewModel getViewModel() {
        return (PackageHotelDetailsFragmentViewModel) this.viewModel.getValue();
    }

    private final void initViewsAndSubscriptions() {
        setUpHotelDetailPresenter();
        setUpDetailViewModelSubscriptions();
        if (getViewModel().getMultiItemSessionInfo() != null) {
            makeHotelInfoCall();
        } else {
            getDetailPresenter().getLoadingOverLaySubject().onNext(Unit.f159932a);
        }
        C78332b<Boolean> floatingLoaderSubject = getViewModel().getFloatingLoaderSubject();
        UDSFloatingLoader uDSFloatingLoader = this.floatingLoader;
        ComposeView composeView = null;
        if (uDSFloatingLoader == null) {
            Intrinsics.m123828w("floatingLoader");
            uDSFloatingLoader = null;
        }
        ObservableViewExtensionsKt.subscribeVisibility(floatingLoaderSubject, uDSFloatingLoader);
        getDetailPresenter().setVisibility(0);
        getDetailPresenter().showDefault();
        PackagesInBoundFlightGreedyResultsHelper.INSTANCE.getLiveData().m18669j(getViewLifecycleOwner(), new PackagesHotelDetailsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.hotels.details.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesHotelDetailsFragment.initViewsAndSubscriptions$lambda$2(this.f53487d, (MultiItemSessionInfo) obj);
            }
        }));
        if (getViewModel().isInterstitialAdEnabled()) {
            ComposeView composeView2 = this.interstitialAdView;
            if (composeView2 == null) {
                Intrinsics.m123828w("interstitialAdView");
                composeView2 = null;
            }
            composeView2.setVisibility(0);
            getDetailPresenter().getViewModel().getHideScreenLoader().onNext(Boolean.FALSE);
            ConstraintLayout constraintLayout = this.bottomAreaContainer;
            if (constraintLayout == null) {
                Intrinsics.m123828w("bottomAreaContainer");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
            UDSLoader uDSLoader = this.progressIndicator;
            if (uDSLoader == null) {
                Intrinsics.m123828w("progressIndicator");
                uDSLoader = null;
            }
            uDSLoader.setVisibility(0);
            initializeProgressBarAnimation();
            ComposeView composeView3 = this.interstitialAdView;
            if (composeView3 == null) {
                Intrinsics.m123828w("interstitialAdView");
            } else {
                composeView = composeView3;
            }
            composeView.setContent(C76975c.m241306c(-1247200696, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.initViewsAndSubscriptions.2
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
                        C3049b.m12472S(-1247200696, i14, -1, "com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.initViewsAndSubscriptions.<anonymous> (PackagesHotelDetailsFragment.kt:217)");
                    }
                    PackagesHotelDetailsFragment.this.ShowInterstitialAd(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewsAndSubscriptions$lambda$2(PackagesHotelDetailsFragment packagesHotelDetailsFragment, MultiItemSessionInfo multiItemSessionInfo) {
        packagesHotelDetailsFragment.multiSessionInfo(multiItemSessionInfo);
        return Unit.f159932a;
    }

    private final void initializeProgressBarAnimation() {
        C38631d c38631d = this.progressBarAnimator;
        UDSLoader uDSLoader = this.progressIndicator;
        if (uDSLoader == null) {
            Intrinsics.m123828w("progressIndicator");
            uDSLoader = null;
        }
        c38631d.m115513c(uDSLoader, 12000L, 500.0f, true, Float.valueOf(0.0f), (32 & 32) != 0 ? new Function0() { // from class: k23.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38631d.m115511e();
            }
        } : null);
    }

    private final void makeHotelInfoCall() {
        TrackingInfo propertyTrackingInfo;
        C78332b<Hotel> hotelSelectedObservable = getDetailPresenter().getHotelDetailView().getViewmodel().getHotelSelectedObservable();
        Hotel hotel = new Hotel();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("hotelId") : null;
        if (string == null) {
            string = "";
        }
        hotel.setHotelId(string);
        hotelSelectedObservable.onNext(hotel);
        C78332b<String> titleObservable = getDetailPresenter().getHotelDetailView().getViewmodel().getHotelInfoToolbarViewModel().getTitleObservable();
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(Constants.HOTEL_FILTER_HOTEL_NAME) : null;
        if (string2 == null) {
            string2 = "";
        }
        titleObservable.onNext(string2);
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        ((HotelDetailViewModel) viewmodel).setMultiItemSession(getViewModel().getMultiItemSessionInfo());
        Bundle arguments3 = getArguments();
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("TravelAdTrackingInfo") : null;
        HotelTrackingInfo hotelTrackingInfo = serializable instanceof HotelTrackingInfo ? (HotelTrackingInfo) serializable : null;
        if (hotelTrackingInfo != null && (propertyTrackingInfo = HotelKt.toPropertyTrackingInfo(hotelTrackingInfo)) != null) {
            getViewModel().getHotelSearchParams().setAdTrackingInfo(propertyTrackingInfo);
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                arguments4.remove("TravelAdTrackingInfo");
            }
        }
        BaseHotelDetailViewModel viewmodel2 = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel2, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel2;
        HotelSearchParams hotelSearchParams = getViewModel().getHotelSearchParams();
        Bundle arguments5 = getArguments();
        String string3 = arguments5 != null ? arguments5.getString("hotelId") : null;
        String str = string3 == null ? "" : string3;
        Bundle arguments6 = getArguments();
        HotelFeeType hotelFeeType = (HotelFeeType) (arguments6 != null ? arguments6.getSerializable("HotelFeeType") : null);
        Bundle arguments7 = getArguments();
        hotelDetailViewModel.fetchOffers(hotelSearchParams, str, null, hotelFeeType, (SearchOfferData) (arguments7 != null ? arguments7.getSerializable("SearchOfferData") : null));
        BaseHotelDetailViewModel viewmodel3 = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel3, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        InterfaceC83962c interfaceC83962cSubscribe = ((HotelDetailViewModel) viewmodel3).getRetryReviewAndStepIndicatorCallSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.makeHotelInfoCall.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                PackagesHotelDetailsFragment.this.makeStepIndicatorAndReviewsCall();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        makeStepIndicatorAndReviewsCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeStepIndicatorAndReviewsCall() {
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        ((HotelDetailViewModel) viewmodel).makeStepIndicatorCall();
    }

    private final void setUpDetailViewModelSubscriptions() {
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        InterfaceC83962c interfaceC83962cSubscribe = hotelDetailViewModel.getFetchInProgressSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$fetchInProgressDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getDetailPresenter().getViewModel().getShowScreenLoader().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelDetailViewModel.getFetchCancelledSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$fetchCancelledDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader().onNext(Boolean.FALSE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe3 = hotelDetailViewModel.getStopLoadingDetailSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$stopLoadingDetailDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader().onNext(Boolean.FALSE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe4 = getDetailPresenter().getHotelDetailView().getViewmodel().getHotelOffersSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$hotelOfferDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                if (hotelOffersResponse.sessionInfo != null) {
                    C78332b<MultiItemSessionInfo> sessionInfoSubject = this.this$0.getViewModel().getSessionInfoSubject();
                    MultiItemSessionInfo multiItemSessionInfo = hotelOffersResponse.sessionInfo;
                    Intrinsics.m123813h(multiItemSessionInfo, "null cannot be cast to non-null type com.expedia.bookings.data.packages.MultiItemSessionInfo");
                    sessionInfoSubject.onNext(multiItemSessionInfo);
                    BaseHotelDetailViewModel viewmodel2 = this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel();
                    Intrinsics.m123813h(viewmodel2, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
                    ((HotelDetailViewModel) viewmodel2).setMultiItemSession(hotelOffersResponse.sessionInfo);
                }
                ComposeView composeView = this.this$0.interstitialAdView;
                ConstraintLayout constraintLayout = null;
                if (composeView == null) {
                    Intrinsics.m123828w("interstitialAdView");
                    composeView = null;
                }
                ViewParent parent = composeView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    ComposeView composeView2 = this.this$0.interstitialAdView;
                    if (composeView2 == null) {
                        Intrinsics.m123828w("interstitialAdView");
                        composeView2 = null;
                    }
                    viewGroup.removeView(composeView2);
                }
                C38631d c38631d = this.this$0.progressBarAnimator;
                UDSLoader uDSLoader = this.this$0.progressIndicator;
                if (uDSLoader == null) {
                    Intrinsics.m123828w("progressIndicator");
                    uDSLoader = null;
                }
                c38631d.m115512b(uDSLoader);
                ConstraintLayout constraintLayout2 = this.this$0.bottomAreaContainer;
                if (constraintLayout2 == null) {
                    Intrinsics.m123828w("bottomAreaContainer");
                } else {
                    constraintLayout = constraintLayout2;
                }
                constraintLayout.setVisibility(0);
                this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader().onNext(Boolean.FALSE);
                this.this$0.getDetailPresenter().animationFinalize(true);
                this.this$0.getDetailPresenter().getHotelDetailView().refresh();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe5 = getDetailPresenter().getHotelDetailView().getViewmodel().getRoomPriceOptionSelectedSubject().map(new InterfaceC88525o() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$roomSelectedDisposable$1
            @Override // zs3.InterfaceC88525o
            public final HotelOffersResponse.HotelRoomResponse apply(Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
                return pair.m122970e();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$setUpDetailViewModelSubscriptions$roomSelectedDisposable$2
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse.HotelRoomResponse roomResponse) {
                Intrinsics.checkNotNullParameter(roomResponse, "roomResponse");
                this.this$0.goToNextScreen$packages_release(roomResponse);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        this.compositeDisposable.m264281d(interfaceC83962cSubscribe, interfaceC83962cSubscribe2, interfaceC83962cSubscribe3, interfaceC83962cSubscribe4, interfaceC83962cSubscribe5);
    }

    private final void setUpHotelDetailPresenter() {
        getDetailPresenter().initHotelDetailPresenter(getHotelDetailPresenterViewModel(), getProductFlavourFeatureConfig(), getBrandNameSource(), getToolbarDuetSurveyImpl(), getTnLEvaluator(), getHotelLauncher(), getTripsViewDataHandler(), getQualtrics(), getUserState(), getBaseHotelDetailViewModel(), getHotelMapViewModel(), getHotelTracking(), getLogger(), getEgMapMemoryLogger(), getBuildConfigProvider());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageHotelDetailsFragmentViewModel viewModel_delegate$lambda$0(PackagesHotelDetailsFragment packagesHotelDetailsFragment) {
        return (PackageHotelDetailsFragmentViewModel) packagesHotelDetailsFragment.getViewModelFactory().newViewModel((Fragment) packagesHotelDetailsFragment, (InterfaceC83974a) packagesHotelDetailsFragment.getViewModelProvider());
    }

    public final void ShowInterstitialAd(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(425509021);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(425509021, i15, -1, "com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.ShowInterstitialAd (PackagesHotelDetailsFragment.kt:154)");
            }
            final SponsoredContentContextInput sponsoredContentContext = getViewModel().getSponsoredContentContext();
            kotlin.Function0.m31514c(C76975c.m241308e(1701333768, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.ShowInterstitialAd.1

                /* compiled from: PackagesHotelDetailsFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$ShowInterstitialAd$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ SponsoredContentContextInput $sponsoredContentContextInput;
                    final /* synthetic */ PackagesHotelDetailsFragment this$0;

                    public AnonymousClass1(SponsoredContentContextInput sponsoredContentContextInput, PackagesHotelDetailsFragment packagesHotelDetailsFragment) {
                        this.$sponsoredContentContextInput = sponsoredContentContextInput;
                        this.this$0 = packagesHotelDetailsFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(PackagesHotelDetailsFragment packagesHotelDetailsFragment, AbstractC37958f action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        packagesHotelDetailsFragment.getViewModel().handleSponsoredContentAction(action);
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
                            C3049b.m12472S(95792304, i14, -1, "com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.ShowInterstitialAd.<anonymous>.<anonymous> (PackagesHotelDetailsFragment.kt:159)");
                        }
                        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null);
                        SponsoredContentContextInput sponsoredContentContextInput = this.$sponsoredContentContextInput;
                        final PackagesHotelDetailsFragment packagesHotelDetailsFragment = this.this$0;
                        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                        if (interfaceC3048a.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a.mo12250n();
                        if (interfaceC3048a.getInserting()) {
                            interfaceC3048a.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048a.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2024l c2024l = C2024l.f10204a;
                        InterstitialAdVariants interstitialAdVariants = new InterstitialAdVariants(true);
                        interfaceC3048a.mo12271u(-890186745);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(packagesHotelDetailsFragment);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.packages.hotels.details.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PackagesHotelDetailsFragment.C165061.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(packagesHotelDetailsFragment, (AbstractC37958f) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C85994d.m270074b(null, sponsoredContentContextInput, null, null, null, false, null, null, null, interstitialAdVariants, (Function1) objMo12199O, C76975c.m241308e(-1435224074, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.hotels.details.PackagesHotelDetailsFragment$ShowInterstitialAd$1$1$1$2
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
                                    C3049b.m12472S(-1435224074, i15, -1, "com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.ShowInterstitialAd.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesHotelDetailsFragment.kt:170)");
                                }
                                packagesHotelDetailsFragment.handleNullSponsoredContent();
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, InterstitialAdVariants.f354756b << 27, 48, 509);
                        interfaceC3048a.mo12244l();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1701333768, i16, -1, "com.expedia.packages.hotels.details.PackagesHotelDetailsFragment.ShowInterstitialAd.<anonymous> (PackagesHotelDetailsFragment.kt:158)");
                    }
                    C33416e.f126056a.m99020b(C76975c.m241308e(95792304, true, new AnonymousClass1(sponsoredContentContext, this), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.hotels.details.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesHotelDetailsFragment.ShowInterstitialAd$lambda$1(this.f53484d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final BaseHotelDetailViewModel getBaseHotelDetailViewModel() {
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.baseHotelDetailViewModel;
        if (baseHotelDetailViewModel != null) {
            return baseHotelDetailViewModel;
        }
        Intrinsics.m123828w("baseHotelDetailViewModel");
        return null;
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
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final HotelDetailPresenter getDetailPresenter() {
        HotelDetailPresenter hotelDetailPresenter = this.detailPresenter;
        if (hotelDetailPresenter != null) {
            return hotelDetailPresenter;
        }
        Intrinsics.m123828w("detailPresenter");
        return null;
    }

    @NotNull
    public final EGMapMemoryLogger getEgMapMemoryLogger() {
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger != null) {
            return eGMapMemoryLogger;
        }
        Intrinsics.m123828w("egMapMemoryLogger");
        return null;
    }

    @NotNull
    public final HotelDetailPresenterViewModel getHotelDetailPresenterViewModel() {
        HotelDetailPresenterViewModel hotelDetailPresenterViewModel = this.hotelDetailPresenterViewModel;
        if (hotelDetailPresenterViewModel != null) {
            return hotelDetailPresenterViewModel;
        }
        Intrinsics.m123828w("hotelDetailPresenterViewModel");
        return null;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        HotelLauncher hotelLauncher = this.hotelLauncher;
        if (hotelLauncher != null) {
            return hotelLauncher;
        }
        Intrinsics.m123828w("hotelLauncher");
        return null;
    }

    @NotNull
    public final BaseHotelMapViewModel getHotelMapViewModel() {
        BaseHotelMapViewModel baseHotelMapViewModel = this.hotelMapViewModel;
        if (baseHotelMapViewModel != null) {
            return baseHotelMapViewModel;
        }
        Intrinsics.m123828w("hotelMapViewModel");
        return null;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        HotelTracking hotelTracking = this.hotelTracking;
        if (hotelTracking != null) {
            return hotelTracking;
        }
        Intrinsics.m123828w("hotelTracking");
        return null;
    }

    @NotNull
    public final FirebaseCrashlyticsLogger getLogger() {
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.logger;
        if (firebaseCrashlyticsLogger != null) {
            return firebaseCrashlyticsLogger;
        }
        Intrinsics.m123828w("logger");
        return null;
    }

    @NotNull
    public final NonFatalLogger getNonFatalLogger() {
        NonFatalLogger nonFatalLogger = this.nonFatalLogger;
        if (nonFatalLogger != null) {
            return nonFatalLogger;
        }
        Intrinsics.m123828w("nonFatalLogger");
        return null;
    }

    @NotNull
    public final PackagesSharedViewModel getPackageSharedVM() {
        PackagesSharedViewModel packagesSharedViewModel = this.packageSharedVM;
        if (packagesSharedViewModel != null) {
            return packagesSharedViewModel;
        }
        Intrinsics.m123828w("packageSharedVM");
        return null;
    }

    @NotNull
    public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig() {
        ProductFlavourFeatureConfig productFlavourFeatureConfig = this.productFlavourFeatureConfig;
        if (productFlavourFeatureConfig != null) {
            return productFlavourFeatureConfig;
        }
        Intrinsics.m123828w("productFlavourFeatureConfig");
        return null;
    }

    @NotNull
    public final QualtricsSurvey getQualtrics() {
        QualtricsSurvey qualtricsSurvey = this.qualtrics;
        if (qualtricsSurvey != null) {
            return qualtricsSurvey;
        }
        Intrinsics.m123828w("qualtrics");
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
    public final ToolbarDuetSurveyImpl getToolbarDuetSurveyImpl() {
        ToolbarDuetSurveyImpl toolbarDuetSurveyImpl = this.toolbarDuetSurveyImpl;
        if (toolbarDuetSurveyImpl != null) {
            return toolbarDuetSurveyImpl;
        }
        Intrinsics.m123828w("toolbarDuetSurveyImpl");
        return null;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        TripsViewDataHandler tripsViewDataHandler = this.tripsViewDataHandler;
        if (tripsViewDataHandler != null) {
            return tripsViewDataHandler;
        }
        Intrinsics.m123828w("tripsViewDataHandler");
        return null;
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
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<PackageHotelDetailsFragmentViewModel> getViewModelProvider() {
        InterfaceC83974a<PackageHotelDetailsFragmentViewModel> interfaceC83974a = this.viewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    public final void goToNextScreen$packages_release(@NotNull HotelOffersResponse.HotelRoomResponse roomResponse) {
        Intrinsics.checkNotNullParameter(roomResponse, "roomResponse");
        if (getPackageSharedVM().getSearchParams() == null) {
            getNonFatalLogger().log("Search params are null which navigating to FSR from Packages");
        }
        getViewModel().goToNextScreen(roomResponse.dealMarker, roomResponse.multiItemPriceToken, roomResponse.propertyNaturalKeys, roomResponse.packageOfferId);
    }

    public final void handleNullSponsoredContent() {
        C38631d c38631d = this.progressBarAnimator;
        UDSLoader uDSLoader = this.progressIndicator;
        ConstraintLayout constraintLayout = null;
        if (uDSLoader == null) {
            Intrinsics.m123828w("progressIndicator");
            uDSLoader = null;
        }
        c38631d.m115512b(uDSLoader);
        ComposeView composeView = this.interstitialAdView;
        if (composeView == null) {
            Intrinsics.m123828w("interstitialAdView");
            composeView = null;
        }
        composeView.setVisibility(8);
        ConstraintLayout constraintLayout2 = this.bottomAreaContainer;
        if (constraintLayout2 == null) {
            Intrinsics.m123828w("bottomAreaContainer");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setVisibility(0);
    }

    public final void multiSessionInfo(MultiItemSessionInfo multiItemSessionInfo) {
        if (multiItemSessionInfo != null) {
            getViewModel().setMultiItemSessionInfo(multiItemSessionInfo);
            BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
            Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
            ((HotelDetailViewModel) viewmodel).setMultiItemSession(getViewModel().getMultiItemSessionInfo());
            BaseHotelDetailViewModel viewmodel2 = getDetailPresenter().getHotelDetailView().getViewmodel();
            Intrinsics.m123813h(viewmodel2, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
            ((HotelDetailViewModel) viewmodel2).makeStepIndicatorCall();
            makeHotelInfoCall();
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        boolean zBack = getDetailPresenter().back();
        if (!zBack) {
            this.compositeDisposable.dispose();
        }
        C4041x.m18522b(this, FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_ACTION_REQUEST_KEY, C33545c.m99648b(TuplesKt.m122991a("fromPDP", Boolean.TRUE)));
        return !zBack;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = this.detailView;
        if (view != null) {
            if (view != null) {
                return view;
            }
            Intrinsics.m123828w("detailView");
            return null;
        }
        View viewInflate = inflater.inflate(C16389R.layout.package_hotel_details_fragment, container, false);
        this.detailView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.m123828w("detailView");
            viewInflate = null;
        }
        setDetailPresenter((HotelDetailPresenter) viewInflate.findViewById(C16389R.id.widget_hotel_detail));
        View view2 = this.detailView;
        if (view2 == null) {
            Intrinsics.m123828w("detailView");
            view2 = null;
        }
        this.floatingLoader = (UDSFloatingLoader) view2.findViewById(C16389R.id.hotelDetailsFloatingLoader);
        View view3 = this.detailView;
        if (view3 == null) {
            Intrinsics.m123828w("detailView");
            view3 = null;
        }
        this.interstitialAdView = (ComposeView) view3.findViewById(C15181R.id.interstitialAdView);
        View view4 = this.detailView;
        if (view4 == null) {
            Intrinsics.m123828w("detailView");
            view4 = null;
        }
        this.bottomAreaContainer = (ConstraintLayout) view4.findViewById(C15181R.id.bottom_area_container);
        View view5 = this.detailView;
        if (view5 == null) {
            Intrinsics.m123828w("detailView");
            view5 = null;
        }
        this.progressIndicator = (UDSLoader) view5.findViewById(C16389R.id.progress_bar);
        initViewsAndSubscriptions();
        View view6 = this.detailView;
        if (view6 != null) {
            return view6;
        }
        Intrinsics.m123828w("detailView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        getDetailPresenter().onDestroy();
        super.onDestroy();
        this.compositeDisposable.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        C10637Ui.setFullScreen(getContext(), true);
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HotelDetailContentView contentView = getDetailPresenter().getHotelDetailView().getContentView();
        contentView.getPropertySummaryComposeView().disposeComposition();
        contentView.getPropertyOffersComposeView().disposeComposition();
        contentView.getPropertyContentComposeView().disposeComposition();
        contentView.getPropertyReportingComposeView().disposeComposition();
        contentView.getAbsSharedUIView().disposeComposition();
        contentView.getSimilarPropertiesView().disposeComposition();
        getDetailPresenter().getHotelDetailView().getPdpToolbarComposeView().disposeComposition();
        getDetailPresenter().getHotelDetailView().getProductCarousel().disposeComposition();
        getDetailPresenter().getHotelDetailView().getBottomPriceBarComposeView().disposeComposition();
    }

    public final void setBaseHotelDetailViewModel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
        this.baseHotelDetailViewModel = baseHotelDetailViewModel;
    }

    public final void setBrandNameSource(@NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(brandNameSource, "<set-?>");
        this.brandNameSource = brandNameSource;
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setDetailPresenter(@NotNull HotelDetailPresenter hotelDetailPresenter) {
        Intrinsics.checkNotNullParameter(hotelDetailPresenter, "<set-?>");
        this.detailPresenter = hotelDetailPresenter;
    }

    public final void setEgMapMemoryLogger(@NotNull EGMapMemoryLogger eGMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(eGMapMemoryLogger, "<set-?>");
        this.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public final void setHotelDetailPresenterViewModel(@NotNull HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        Intrinsics.checkNotNullParameter(hotelDetailPresenterViewModel, "<set-?>");
        this.hotelDetailPresenterViewModel = hotelDetailPresenterViewModel;
    }

    public final void setHotelLauncher(@NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "<set-?>");
        this.hotelLauncher = hotelLauncher;
    }

    public final void setHotelMapViewModel(@NotNull BaseHotelMapViewModel baseHotelMapViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelMapViewModel, "<set-?>");
        this.hotelMapViewModel = baseHotelMapViewModel;
    }

    public final void setHotelTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "<set-?>");
        this.hotelTracking = hotelTracking;
    }

    public final void setLogger(@NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "<set-?>");
        this.logger = firebaseCrashlyticsLogger;
    }

    public final void setNonFatalLogger(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "<set-?>");
        this.nonFatalLogger = nonFatalLogger;
    }

    public final void setPackageSharedVM(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "<set-?>");
        this.packageSharedVM = packagesSharedViewModel;
    }

    public final void setProductFlavourFeatureConfig(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "<set-?>");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    public final void setQualtrics(@NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
        this.qualtrics = qualtricsSurvey;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setToolbarDuetSurveyImpl(@NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl) {
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "<set-?>");
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
    }

    public final void setTripsViewDataHandler(@NotNull TripsViewDataHandler tripsViewDataHandler) {
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "<set-?>");
        this.tripsViewDataHandler = tripsViewDataHandler;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setViewModelProvider(@NotNull InterfaceC83974a<PackageHotelDetailsFragmentViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.viewModelProvider = interfaceC83974a;
    }
}
