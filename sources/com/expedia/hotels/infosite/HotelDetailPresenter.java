package com.expedia.hotels.infosite;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.view.ComponentActivity;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.animation.transition.TransitionElement;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.reviews.view.ReviewsActivity;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.HotelDetailView;
import com.expedia.hotels.infosite.details.content.roomOffers.information.RoomInformationWidget;
import com.expedia.hotels.infosite.details.content.roomOffers.information.RoomInformationWidgetViewModel;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView;
import com.expedia.hotels.infosite.details.roomoffers.HotelRoomCardView;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.infosite.details.vipinfo.VIPAccessInfoWidget;
import com.expedia.hotels.infosite.paylater.view.PayLaterInfoWidget;
import com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModelImpl;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.widget.SpecialNoticeWidget;
import com.google.android.gms.maps.model.LatLng;
import java.util.Iterator;
import java.util.List;
import kb2.TripsSaveItemVM;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailPresenter.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0004*\u0004\u0091\u0001¡\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\nJ\u0085\u0001\u0010,\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\nJ\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\nJ\u0015\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105J\u0085\u0001\u00106\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b6\u0010-J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010\nJ\u0017\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00109\u001a\u000208¢\u0006\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010?\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010?\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010?\u001a\u0004\bY\u0010ZR!\u0010a\u001a\u00020\\8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b]\u0010?\u0012\u0004\b`\u0010\n\u001a\u0004\b^\u0010_R$\u0010c\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010nR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010oR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010pR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010qR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010rR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010sR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010tR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010uR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010vR\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010wR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010xR\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010yR\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010zR\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010{R'\u0010~\u001a\u0010\u0012\f\u0012\n }*\u0004\u0018\u00010\b0\b0|8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010\u0082\u0001\u001a\u0010\u0012\f\u0012\n }*\u0004\u0018\u00010\b0\b0|8\u0006¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010\u007f\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R\u001f\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001d\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001d\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001d\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0096\u0001\u001a\u0006\b\u009a\u0001\u0010\u0098\u0001R\u001d\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0096\u0001\u001a\u0006\b\u009c\u0001\u0010\u0098\u0001R\u001d\u0010\u009d\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0096\u0001\u001a\u0006\b\u009e\u0001\u0010\u0098\u0001R\u001d\u0010\u009f\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0096\u0001\u001a\u0006\b \u0001\u0010\u0098\u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006¤\u0001"}, m122960d2 = {"Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupStatusBar", "()V", "setDetailsMap", "initDetailViewModel", "onFinishInflate", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "toolbarDuetSurveyImpl", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtrics", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "baseHotelDetailViewModel", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "hotelMapViewModel", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "initHotelDetailPresenter", "(Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/survey/QualtricsSurvey;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "onDestroy", "showDefault", "", "forward", "animationFinalize", "(Z)V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "setUp", "subscribeObservers", "", "hotelId", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "makeSaveTripSnackBar", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "Lcom/expedia/hotels/infosite/details/HotelDetailView;", "hotelDetailView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHotelDetailView", "()Lcom/expedia/hotels/infosite/details/HotelDetailView;", "hotelDetailView", "Lcom/expedia/hotels/widget/SpecialNoticeWidget;", "hotelRenovationDesc$delegate", "getHotelRenovationDesc", "()Lcom/expedia/hotels/widget/SpecialNoticeWidget;", "hotelRenovationDesc", "Lcom/expedia/hotels/infosite/paylater/view/PayLaterInfoWidget;", "hotelPayLaterInfo$delegate", "getHotelPayLaterInfo", "()Lcom/expedia/hotels/infosite/paylater/view/PayLaterInfoWidget;", "hotelPayLaterInfo", "Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidget;", "roomInformationWidget$delegate", "getRoomInformationWidget", "()Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidget;", "roomInformationWidget", "Lcom/expedia/hotels/infosite/details/map/HotelDetailSharedUIMapView;", "sharedUIHotelMapView$delegate", "getSharedUIHotelMapView", "()Lcom/expedia/hotels/infosite/details/map/HotelDetailSharedUIMapView;", "sharedUIHotelMapView", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "searchSuggestionPresenter$delegate", "getSearchSuggestionPresenter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "searchSuggestionPresenter", "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverLay$delegate", "getLoadingOverLay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "getLoadingOverLay$annotations", "loadingOverLay", "Landroidx/appcompat/app/c;", "errorDialog", "Landroidx/appcompat/app/c;", "getErrorDialog", "()Landroidx/appcompat/app/c;", "setErrorDialog", "(Landroidx/appcompat/app/c;)V", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "getViewModel", "()Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "setViewModel", "(Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;)V", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lvt3/b;", "kotlin.jvm.PlatformType", "loadingOverLaySubject", "Lvt3/b;", "getLoadingOverLaySubject", "()Lvt3/b;", "hotelDetailsSearchLocationSubject", "getHotelDetailsSearchLocationSubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "roomInfoWidgetDisposable", "Lws3/x;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "reviewsOfferObserver", "Lws3/x;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "default", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "getDefault", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "com/expedia/hotels/infosite/HotelDetailPresenter$detailToSharedUiMap$1", "detailToSharedUiMap", "Lcom/expedia/hotels/infosite/HotelDetailPresenter$detailToSharedUiMap$1;", "Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "detailToDescription", "Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "getDetailToDescription", "()Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "detailToVIPAccessInfo", "getDetailToVIPAccessInfo", "detailToPayLaterInfo", "getDetailToPayLaterInfo", "detailToRoomInfo", "getDetailToRoomInfo", "payLaterInfoToSharedUIMap", "getPayLaterInfoToSharedUIMap", "com/expedia/hotels/infosite/HotelDetailPresenter$detailToSuggestionTransition$1", "detailToSuggestionTransition", "Lcom/expedia/hotels/infosite/HotelDetailPresenter$detailToSuggestionTransition$1;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailPresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "hotelDetailView", "getHotelDetailView()Lcom/expedia/hotels/infosite/details/HotelDetailView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "hotelRenovationDesc", "getHotelRenovationDesc()Lcom/expedia/hotels/widget/SpecialNoticeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "hotelPayLaterInfo", "getHotelPayLaterInfo()Lcom/expedia/hotels/infosite/paylater/view/PayLaterInfoWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "roomInformationWidget", "getRoomInformationWidget()Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "sharedUIHotelMapView", "getSharedUIHotelMapView()Lcom/expedia/hotels/infosite/details/map/HotelDetailSharedUIMapView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "searchSuggestionPresenter", "getSearchSuggestionPresenter()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailPresenter.class, "loadingOverLay", "getLoadingOverLay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0))};
    public static final int $stable = 8;
    private BaseHotelDetailViewModel baseHotelDetailViewModel;
    private BrandNameSource brandNameSource;
    private BuildConfigProvider buildConfigProvider;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final Presenter.DefaultTransition default;

    @NotNull
    private final ScaleTransition detailToDescription;

    @NotNull
    private final ScaleTransition detailToPayLaterInfo;

    @NotNull
    private final ScaleTransition detailToRoomInfo;

    @NotNull
    private final HotelDetailPresenter$detailToSharedUiMap$1 detailToSharedUiMap;

    @NotNull
    private final HotelDetailPresenter$detailToSuggestionTransition$1 detailToSuggestionTransition;

    @NotNull
    private final ScaleTransition detailToVIPAccessInfo;
    private EGMapMemoryLogger egMapMemoryLogger;
    private DialogInterfaceC1561c errorDialog;

    /* renamed from: hotelDetailView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelDetailView;

    @NotNull
    private final C78332b<Unit> hotelDetailsSearchLocationSubject;
    private HotelLauncher hotelLauncher;
    private BaseHotelMapViewModel hotelMapViewModel;

    /* renamed from: hotelPayLaterInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelPayLaterInfo;

    /* renamed from: hotelRenovationDesc$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelRenovationDesc;
    private HotelTracking hotelTracking;

    /* renamed from: loadingOverLay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverLay;

    @NotNull
    private final C78332b<Unit> loadingOverLaySubject;
    private FirebaseCrashlyticsLogger logger;

    @NotNull
    private final ScaleTransition payLaterInfoToSharedUIMap;
    private ProductFlavourFeatureConfig productFlavourFeatureConfig;
    private QualtricsSurvey qualtrics;

    @NotNull
    private final InterfaceC80856x<HotelOffersResponse> reviewsOfferObserver;

    @NotNull
    private final C83961b roomInfoWidgetDisposable;

    /* renamed from: roomInformationWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomInformationWidget;

    /* renamed from: searchSuggestionPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchSuggestionPresenter;

    /* renamed from: sharedUIHotelMapView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty sharedUIHotelMapView;
    private TnLEvaluator tnLEvaluator;
    private ToolbarDuetSurveyImpl toolbarDuetSurveyImpl;
    private TripsViewDataHandler tripsViewDataHandler;
    private UserState userState;
    public HotelDetailPresenterViewModel viewModel;

    /* compiled from: HotelDetailPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.hotels.infosite.HotelDetailPresenter$initDetailViewModel$2 */
    public static final class C151992<T> implements InterfaceC88517g {
        public C151992() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$0(HotelDetailPresenter hotelDetailPresenter, Pair pair) {
            hotelDetailPresenter.setErrorDialog(null);
            ((Function0) pair.m122970e()).invoke();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$1(HotelDetailPresenter hotelDetailPresenter, Pair pair) {
            hotelDetailPresenter.setErrorDialog(null);
            ((Function0) pair.m122971f()).invoke();
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(final Pair<? extends Function0<Unit>, ? extends Function0<Unit>> pair) {
            if (HotelDetailPresenter.this.getErrorDialog() == null) {
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                DialogFactory.Companion companion = DialogFactory.INSTANCE;
                Context context = hotelDetailPresenter.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final HotelDetailPresenter hotelDetailPresenter2 = HotelDetailPresenter.this;
                Function0<Unit> function0 = new Function0() { // from class: com.expedia.hotels.infosite.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailPresenter.C151992.accept$lambda$0(hotelDetailPresenter2, pair);
                    }
                };
                final HotelDetailPresenter hotelDetailPresenter3 = HotelDetailPresenter.this;
                hotelDetailPresenter.setErrorDialog(companion.showNoInternetRetryDialog(context, function0, new Function0() { // from class: com.expedia.hotels.infosite.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailPresenter.C151992.accept$lambda$1(hotelDetailPresenter3, pair);
                    }
                }));
            }
        }
    }

    /* compiled from: HotelDetailPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.hotels.infosite.HotelDetailPresenter$initDetailViewModel$3 */
    public static final class C152003<T> implements InterfaceC88517g {
        public C152003() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$0(HotelDetailPresenter hotelDetailPresenter, Pair pair) {
            hotelDetailPresenter.setErrorDialog(null);
            ((Function0) pair.m122970e()).invoke();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$1(HotelDetailPresenter hotelDetailPresenter, Pair pair) {
            hotelDetailPresenter.setErrorDialog(null);
            ((Function0) pair.m122971f()).invoke();
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(final Pair<? extends Function0<Unit>, ? extends Function0<Unit>> pair) {
            if (HotelDetailPresenter.this.getErrorDialog() == null) {
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                DialogFactory.Companion companion = DialogFactory.INSTANCE;
                Context context = hotelDetailPresenter.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BrandNameSource brandNameSource = HotelDetailPresenter.this.brandNameSource;
                if (brandNameSource == null) {
                    Intrinsics.m123828w("brandNameSource");
                    brandNameSource = null;
                }
                final HotelDetailPresenter hotelDetailPresenter2 = HotelDetailPresenter.this;
                Function0<Unit> function0 = new Function0() { // from class: com.expedia.hotels.infosite.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailPresenter.C152003.accept$lambda$0(hotelDetailPresenter2, pair);
                    }
                };
                final HotelDetailPresenter hotelDetailPresenter3 = HotelDetailPresenter.this;
                hotelDetailPresenter.setErrorDialog(companion.showTimeoutDialog(context, brandNameSource, function0, new Function0() { // from class: com.expedia.hotels.infosite.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailPresenter.C152003.accept$lambda$1(hotelDetailPresenter3, pair);
                    }
                }));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.expedia.hotels.infosite.HotelDetailPresenter$detailToSuggestionTransition$1] */
    /* JADX WARN: Type inference failed for: r5v23, types: [com.expedia.hotels.infosite.HotelDetailPresenter$detailToSharedUiMap$1] */
    public HotelDetailPresenter(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.hotelDetailView = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail);
        this.hotelRenovationDesc = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_desc);
        this.hotelPayLaterInfo = KotterKnifeKt.bindView(this, C15181R.id.hotel_pay_later_info);
        this.roomInformationWidget = KotterKnifeKt.bindView(this, C15181R.id.room_info);
        this.sharedUIHotelMapView = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_map_view);
        this.searchSuggestionPresenter = KotterKnifeKt.bindView(this, C15181R.id.search_suggestion_presenter);
        this.loadingOverLay = KotterKnifeKt.bindView(this, C15181R.id.hotel_details_loading_overlay);
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.loadingOverLaySubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelDetailsSearchLocationSubject = c78332bM246056c2;
        this.compositeDisposable = new C83961b();
        this.roomInfoWidgetDisposable = new C83961b();
        this.reviewsOfferObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.infosite.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelDetailPresenter.reviewsOfferObserver$lambda$0(context, this, (HotelOffersResponse) obj);
            }
        });
        View.inflate(context, C15181R.layout.widget_hotel_detail_presenter, this);
        final Class<HotelDetailView> cls = HotelDetailView.class;
        final String name = HotelDetailView.class.getName();
        this.default = new Presenter.DefaultTransition(name) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$default$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getHotelDetailView().setVisibility(0);
                this.this$0.getHotelRenovationDesc().setVisibility(8);
                this.this$0.getHotelPayLaterInfo().setVisibility(8);
                this.this$0.getSharedUIHotelMapView().setVisibility(8);
            }
        };
        final Class<HotelDetailSharedUIMapView> cls2 = HotelDetailSharedUIMapView.class;
        this.detailToSharedUiMap = new ScaleTransition(cls, cls2) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToSharedUiMap$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getHotelDetailView().setVisibility(forward ? 8 : 0);
                this.this$0.getSharedUIHotelMapView().setVisibility(forward ? 0 : 8);
            }
        };
        final Class<SpecialNoticeWidget> cls3 = SpecialNoticeWidget.class;
        this.detailToDescription = new ScaleTransition(cls, cls3) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToDescription$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getHotelRenovationDesc().setVisibility(forward ? 0 : 8);
                this.this$0.getHotelDetailView().setVisibility(forward ? 8 : 0);
            }
        };
        final Class<VIPAccessInfoWidget> cls4 = VIPAccessInfoWidget.class;
        this.detailToVIPAccessInfo = new ScaleTransition(cls, cls4) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToVIPAccessInfo$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getHotelDetailView().setVisibility(forward ? 8 : 0);
            }
        };
        final Class<PayLaterInfoWidget> cls5 = PayLaterInfoWidget.class;
        this.detailToPayLaterInfo = new ScaleTransition(cls, cls5) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToPayLaterInfo$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getHotelPayLaterInfo().setVisibility(forward ? 0 : 8);
                if (forward) {
                    AccessibilityUtil.setFocusToToolbarNavigationIcon(this.this$0.getHotelPayLaterInfo().getToolbar());
                }
                this.this$0.getHotelDetailView().setVisibility(forward ? 8 : 0);
            }
        };
        final Class<RoomInformationWidget> cls6 = RoomInformationWidget.class;
        this.detailToRoomInfo = new ScaleTransition(cls, cls6) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToRoomInfo$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                if (!forward) {
                    this.this$0.roomInfoWidgetDisposable.m264282e();
                }
                this.this$0.getRoomInformationWidget().setVisibility(forward ? 0 : 8);
                this.this$0.getHotelDetailView().setVisibility(forward ? 8 : 0);
            }
        };
        this.payLaterInfoToSharedUIMap = new ScaleTransition(this, cls5, cls2) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$payLaterInfoToSharedUIMap$1
        };
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        final Class<SearchSuggestionPresenter> cls7 = SearchSuggestionPresenter.class;
        this.detailToSuggestionTransition = new Presenter.Transition(cls, cls7, accelerateDecelerateInterpolator) { // from class: com.expedia.hotels.infosite.HotelDetailPresenter$detailToSuggestionTransition$1
            private final TransitionElement<Float> bgFade = new TransitionElement<>(Float.valueOf(0.0f), Float.valueOf(1.0f));

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                this.this$0.getSearchSuggestionPresenter().getNavIcon().setParameter(0.0f);
                ViewExtensionsKt.setVisibility(this.this$0.getSearchSuggestionPresenter(), forward);
                this.this$0.getSearchSuggestionPresenter().setAlpha(1.0f);
                super.endTransition(forward);
            }

            public final TransitionElement<Float> getBgFade() {
                return this.bgFade;
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                if (forward) {
                    this.this$0.getSearchSuggestionPresenter().setVisibility(0);
                } else {
                    C10637Ui.hideKeyboard(this.this$0.getSearchSuggestionPresenter());
                }
                super.startTransition(forward);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float factor, boolean forward) {
                float f14 = forward ? 1.0f - factor : factor;
                this.this$0.getSearchSuggestionPresenter().getNavIcon().setParameter(f14);
                this.this$0.getSearchSuggestionPresenter().setAlpha(TransitionElement.INSTANCE.calculateStep(this.bgFade.getEnd().floatValue(), this.bgFade.getStart().floatValue(), f14));
                super.updateTransition(factor, forward);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PayLaterInfoWidget getHotelPayLaterInfo() {
        return (PayLaterInfoWidget) this.hotelPayLaterInfo.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpecialNoticeWidget getHotelRenovationDesc() {
        return (SpecialNoticeWidget) this.hotelRenovationDesc.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RoomInformationWidget getRoomInformationWidget() {
        return (RoomInformationWidget) this.roomInformationWidget.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SearchSuggestionPresenter getSearchSuggestionPresenter() {
        return (SearchSuggestionPresenter) this.searchSuggestionPresenter.getValue(this, $$delegatedProperties[5]);
    }

    private final void initDetailViewModel() {
        BaseHotelDetailViewModel viewmodel = getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        if (hotelDetailViewModel.shouldAddStatusBarToPDP()) {
            setupStatusBar();
        }
        InterfaceC83962c interfaceC83962cSubscribe = hotelDetailViewModel.getShowInfositeApiErrorSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initDetailViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (HotelDetailPresenter.this.getErrorDialog() == null) {
                    HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                    Context context = HotelDetailPresenter.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
                    Intrinsics.m123812g(str);
                    if (str.length() == 0) {
                        uDSAlertDialogBuilder.setTitle(C15181R.string.hotel_infosite_api_error_title);
                        uDSAlertDialogBuilder.setMessage(C15181R.string.hotel_infosite_api_error_message);
                    } else {
                        uDSAlertDialogBuilder.setMessage((CharSequence) str);
                    }
                    hotelDetailPresenter.setErrorDialog(uDSAlertDialogBuilder.setPositiveButton(C10001R.string.button_text_ok, (DialogInterface.OnClickListener) null).create());
                    DialogInterfaceC1561c errorDialog = HotelDetailPresenter.this.getErrorDialog();
                    if (errorDialog != null) {
                        errorDialog.show();
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getViewModel().getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelDetailViewModel.getNoInternetErrorSubject().subscribe(new C151992());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getViewModel().getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe3 = hotelDetailViewModel.getTimeoutErrorSubject().subscribe(new C152003());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getViewModel().getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe4 = getHotelDetailView().getViewmodel().getHotelOffersSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initDetailViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                HotelDetailPresenter.this.getSharedUIHotelMapView().getHotelMapViewModel().getHotelOffersObserver().onNext(hotelOffersResponse);
                GooglePlacesApiQueryParams googlePlacesApiQueryParams = HotelDetailPresenter.this.getViewModel().getGooglePlacesApiQueryParams();
                if (googlePlacesApiQueryParams != null) {
                    googlePlacesApiQueryParams.setOrigin(new LatLng(hotelOffersResponse.latitude, hotelOffersResponse.longitude));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getViewModel().getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reviewsOfferObserver$lambda$0(Context context, HotelDetailPresenter hotelDetailPresenter, HotelOffersResponse offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intent intent = new Intent(context, (Class<?>) ReviewsActivity.class);
        intent.putExtra(Codes.PRODUCT_ID, offer.hotelId);
        intent.putExtra(Codes.REVIEWS_SCREEN_TYPE, hotelDetailPresenter.getViewModel().getLOBForReviewsScreenActivityCode());
        context.startActivity(intent);
        return Unit.f159932a;
    }

    private final void setDetailsMap() {
        BaseHotelDetailViewModel baseHotelDetailViewModel;
        BaseHotelMapViewModel baseHotelMapViewModel;
        HotelDetailSharedUIMapView sharedUIHotelMapView = getSharedUIHotelMapView();
        BaseHotelDetailViewModel baseHotelDetailViewModel2 = this.baseHotelDetailViewModel;
        if (baseHotelDetailViewModel2 == null) {
            Intrinsics.m123828w("baseHotelDetailViewModel");
            baseHotelDetailViewModel2 = null;
        }
        HotelTracking hotelTracking = this.hotelTracking;
        if (hotelTracking == null) {
            Intrinsics.m123828w("hotelTracking");
            hotelTracking = null;
        }
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger == null) {
            Intrinsics.m123828w("egMapMemoryLogger");
            eGMapMemoryLogger = null;
        }
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.logger;
        if (firebaseCrashlyticsLogger == null) {
            Intrinsics.m123828w("logger");
            firebaseCrashlyticsLogger = null;
        }
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider == null) {
            Intrinsics.m123828w("buildConfigProvider");
            buildConfigProvider = null;
        }
        BaseHotelMapViewModel baseHotelMapViewModel2 = this.hotelMapViewModel;
        if (baseHotelMapViewModel2 == null) {
            Intrinsics.m123828w("hotelMapViewModel");
            baseHotelDetailViewModel = baseHotelDetailViewModel2;
            baseHotelMapViewModel = null;
        } else {
            baseHotelDetailViewModel = baseHotelDetailViewModel2;
            baseHotelMapViewModel = baseHotelMapViewModel2;
        }
        sharedUIHotelMapView.setUp(baseHotelMapViewModel, baseHotelDetailViewModel, hotelTracking, eGMapMemoryLogger, firebaseCrashlyticsLogger, buildConfigProvider);
    }

    private final void setupStatusBar() {
        if (Build.VERSION.SDK_INT > 29 || C10637Ui.getStatusBarHeight(getContext()) <= 0) {
            return;
        }
        addView(C10637Ui.setUpStatusBar(getContext(), getHotelDetailView().getPdpToolbarComposeView(), null));
    }

    public final void animationFinalize(boolean forward) {
        getHotelDetailView().getPdpToolbarComposeView().setVisibility(0);
        if (forward) {
            getHotelDetailView().getViewmodel().addViewsAfterTransition();
        }
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        boolean zBack = super.back();
        if (!zBack) {
            getSharedUIHotelMapView().onDestroy();
        }
        getViewModel().publishCompareOnboardingSignal$hotels_release();
        return zBack;
    }

    @NotNull
    public final Presenter.DefaultTransition getDefault() {
        return this.default;
    }

    @NotNull
    public final ScaleTransition getDetailToDescription() {
        return this.detailToDescription;
    }

    @NotNull
    public final ScaleTransition getDetailToPayLaterInfo() {
        return this.detailToPayLaterInfo;
    }

    @NotNull
    public final ScaleTransition getDetailToRoomInfo() {
        return this.detailToRoomInfo;
    }

    @NotNull
    public final ScaleTransition getDetailToVIPAccessInfo() {
        return this.detailToVIPAccessInfo;
    }

    public final DialogInterfaceC1561c getErrorDialog() {
        return this.errorDialog;
    }

    @NotNull
    public final HotelDetailView getHotelDetailView() {
        return (HotelDetailView) this.hotelDetailView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Unit> getHotelDetailsSearchLocationSubject() {
        return this.hotelDetailsSearchLocationSubject;
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverLay() {
        return (LoadingOverlayWidget) this.loadingOverLay.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final C78332b<Unit> getLoadingOverLaySubject() {
        return this.loadingOverLaySubject;
    }

    @NotNull
    public final ScaleTransition getPayLaterInfoToSharedUIMap() {
        return this.payLaterInfoToSharedUIMap;
    }

    @NotNull
    public final HotelDetailSharedUIMapView getSharedUIHotelMapView() {
        return (HotelDetailSharedUIMapView) this.sharedUIHotelMapView.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final HotelDetailPresenterViewModel getViewModel() {
        HotelDetailPresenterViewModel hotelDetailPresenterViewModel = this.viewModel;
        if (hotelDetailPresenterViewModel != null) {
            return hotelDetailPresenterViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void initHotelDetailPresenter(@NotNull final HotelDetailPresenterViewModel viewModel, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull BrandNameSource brandNameSource, @NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl, @NotNull TnLEvaluator tnLEvaluator, @NotNull HotelLauncher hotelLauncher, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull QualtricsSurvey qualtrics, @NotNull UserState userState, @NotNull BaseHotelDetailViewModel baseHotelDetailViewModel, @NotNull BaseHotelMapViewModel hotelMapViewModel, @NotNull HotelTracking hotelTracking, @NotNull FirebaseCrashlyticsLogger logger, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "toolbarDuetSurveyImpl");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "baseHotelDetailViewModel");
        Intrinsics.checkNotNullParameter(hotelMapViewModel, "hotelMapViewModel");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        setUp(viewModel, productFlavourFeatureConfig, brandNameSource, toolbarDuetSurveyImpl, tnLEvaluator, hotelLauncher, tripsViewDataHandler, qualtrics, userState, baseHotelDetailViewModel, hotelMapViewModel, hotelTracking, logger, egMapMemoryLogger, buildConfigProvider);
        getHotelDetailView().setUp(toolbarDuetSurveyImpl, tnLEvaluator, hotelLauncher, tripsViewDataHandler, qualtrics, userState, baseHotelDetailViewModel);
        setDetailsMap();
        initDetailViewModel();
        if (getHotelDetailView().getViewmodel().isPackageHotel()) {
            getHotelDetailView().getViewmodel().logPackagesPdpAATest();
        }
        InterfaceC83962c interfaceC83962cSubscribe = getHotelDetailView().getViewmodel().getReviewsDataObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                HotelDetailPresenter.this.reviewsOfferObserver.onNext(hotelOffersResponse);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getHotelDetailView().getViewmodel().getHotelRenovationObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                viewModel.getHotelRenovationObserver().onNext(pair);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getHotelDetailView().getViewmodel().getHotelPayLaterInfoObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, ? extends List<? extends HotelOffersResponse.HotelRoomResponse>> pair) {
                Intrinsics.checkNotNullParameter(pair, "pair");
                viewModel.getHotelPayLaterInfoObserver().onNext(pair);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = getHotelDetailView().getViewmodel().getSharedUiMapClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.4
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertyMapQuery.Map eVar) {
                viewModel.getSharedUiHotelEmbeddedMapClickObserver().onNext(eVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe5 = getHotelDetailView().getViewmodel().getSearchLocationsClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailPresenter.this.getHotelDetailsSearchLocationSubject().onNext(unit);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe6 = getHotelDetailView().getViewmodel().getShareSheetCloseSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.6
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                Intrinsics.m123812g(str);
                SnackbarViewModel snackbarViewModelMakeSaveTripSnackBar = hotelDetailPresenter.makeSaveTripSnackBar(str);
                if (snackbarViewModelMakeSaveTripSnackBar != null) {
                    HotelDetailPresenter hotelDetailPresenter2 = HotelDetailPresenter.this;
                    hotelDetailPresenter2.getHotelDetailView().getViewmodel().showSnackBar(hotelDetailPresenter2, snackbarViewModelMakeSaveTripSnackBar);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe7 = getHotelDetailView().getViewmodel().getRoomInformationStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.7
            @Override // zs3.InterfaceC88517g
            public final void accept(List<? extends HotelOffersResponse.HotelRoomResponse> list) {
                int i14 = 0;
                final HotelOffersResponse.HotelRoomResponse hotelRoomResponse = list.get(0);
                HotelDetailPresenter.this.getRoomInformationWidget().bindViewModel(new RoomInformationWidgetViewModel(hotelRoomResponse));
                C78332b<Unit> galleryImageClickedSubject = HotelDetailPresenter.this.getRoomInformationWidget().getGallery().getGalleryImageClickedSubject();
                final HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                AbstractC80849q<Unit> abstractC80849qDoOnSubscribe = galleryImageClickedSubject.doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.7.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(InterfaceC83962c it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        hotelDetailPresenter.roomInfoWidgetDisposable.mo25118a(it);
                    }
                });
                final HotelDetailPresenter hotelDetailPresenter2 = HotelDetailPresenter.this;
                InterfaceC83962c interfaceC83962cSubscribe8 = abstractC80849qDoOnSubscribe.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.7.2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        HotelDetailView hotelDetailView = hotelDetailPresenter2.getHotelDetailView();
                        String strRoomGroupingKey = hotelRoomResponse.roomGroupingKey();
                        Intrinsics.checkNotNullExpressionValue(strRoomGroupingKey, "roomGroupingKey(...)");
                        hotelDetailView.openFullscreenGallery(strRoomGroupingKey, hotelDetailPresenter2.getRoomInformationWidget().getGallery().getCurrentIndex(), true);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, HotelDetailPresenter.this.compositeDisposable);
                C78332b<Unit> seeAllOverlayClickedSubject = HotelDetailPresenter.this.getRoomInformationWidget().getGallery().getSeeAllOverlayClickedSubject();
                final HotelDetailPresenter hotelDetailPresenter3 = HotelDetailPresenter.this;
                AbstractC80849q<Unit> abstractC80849qDoOnSubscribe2 = seeAllOverlayClickedSubject.doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.7.3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(InterfaceC83962c it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        hotelDetailPresenter3.roomInfoWidgetDisposable.mo25118a(it);
                    }
                });
                final HotelDetailPresenter hotelDetailPresenter4 = HotelDetailPresenter.this;
                InterfaceC83962c interfaceC83962cSubscribe9 = abstractC80849qDoOnSubscribe2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.initHotelDetailPresenter.7.4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        HotelDetailView hotelDetailView = hotelDetailPresenter4.getHotelDetailView();
                        String strRoomGroupingKey = hotelRoomResponse.roomGroupingKey();
                        Intrinsics.checkNotNullExpressionValue(strRoomGroupingKey, "roomGroupingKey(...)");
                        hotelDetailView.openGalleryGrid(strRoomGroupingKey, hotelDetailPresenter4.getRoomInformationWidget().getGallery().getCurrentIndex(), true);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, HotelDetailPresenter.this.compositeDisposable);
                HotelDetailPresenter.this.getRoomInformationWidget().getRoomContainer().removeAllViews();
                HotelRoomCardView hotelRoomCardView = (HotelRoomCardView) C10637Ui.inflate(C15181R.layout.hotel_room_card_view, HotelDetailPresenter.this.getRoomInformationWidget().getRoomContainer(), false);
                int i15 = list.size() > 1 ? 0 : -1;
                Iterator<? extends HotelOffersResponse.HotelRoomResponse> it = list.iterator();
                while (it.hasNext()) {
                    hotelRoomCardView.addViewToContainer(HotelDetailPresenter.this.getHotelDetailView().getContentView().getRoomDetailView(it.next(), i14, i15, true));
                    i14++;
                    i15++;
                }
                HotelDetailPresenter.this.getRoomInformationWidget().getRoomContainer().addView(hotelRoomCardView);
                HotelDetailPresenter hotelDetailPresenter5 = HotelDetailPresenter.this;
                hotelDetailPresenter5.show(hotelDetailPresenter5.getRoomInformationWidget());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.compositeDisposable);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.propertyComparePrefsCheck$hotels_release(context);
    }

    public final SnackbarViewModel makeSaveTripSnackBar(@NotNull String hotelId) {
        TripsFavouriteIcon tripsFavouriteIcon;
        TripsSaveItemVM saveItem;
        InterfaceC53449i1<Boolean> interfaceC53449i1M116839f;
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getHotelDetailView().getHotelDetailsLodgingToolbar();
        Boolean value = (hotelDetailsLodgingToolbar == null || (tripsFavouriteIcon = hotelDetailsLodgingToolbar.getTripsFavouriteIcon()) == null || (saveItem = tripsFavouriteIcon.getSaveItem()) == null || (interfaceC53449i1M116839f = saveItem.m116839f()) == null) ? null : interfaceC53449i1M116839f.getValue();
        if (!Intrinsics.m123810e(value, Boolean.FALSE)) {
            value = null;
        }
        if (value != null) {
            return getViewModel().makeSaveTripSnackBar(hotelId, getHotelDetailView().getSnackbarAnchorView());
        }
        return null;
    }

    public final void onDestroy() {
        getHotelDetailView().onDestroy();
        getSharedUIHotelMapView().onDestroy();
        this.compositeDisposable.m264282e();
        getViewModel().onDestroy();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addTransition(this.detailToDescription);
        addTransition(this.detailToPayLaterInfo);
        addTransition(this.detailToVIPAccessInfo);
        addTransition(this.detailToSharedUiMap);
        addTransition(this.detailToRoomInfo);
        addTransition(this.payLaterInfoToSharedUIMap);
        addTransition(this.detailToSuggestionTransition);
        show(getHotelDetailView());
        addDefaultTransition(this.default);
    }

    public final void setErrorDialog(DialogInterfaceC1561c dialogInterfaceC1561c) {
        this.errorDialog = dialogInterfaceC1561c;
    }

    public final void setUp(@NotNull HotelDetailPresenterViewModel viewModel, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull BrandNameSource brandNameSource, @NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl, @NotNull TnLEvaluator tnLEvaluator, @NotNull HotelLauncher hotelLauncher, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull QualtricsSurvey qualtrics, @NotNull UserState userState, @NotNull BaseHotelDetailViewModel baseHotelDetailViewModel, @NotNull BaseHotelMapViewModel hotelMapViewModel, @NotNull HotelTracking hotelTracking, @NotNull FirebaseCrashlyticsLogger logger, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "toolbarDuetSurveyImpl");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "baseHotelDetailViewModel");
        Intrinsics.checkNotNullParameter(hotelMapViewModel, "hotelMapViewModel");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        setViewModel(viewModel);
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.brandNameSource = brandNameSource;
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
        this.tnLEvaluator = tnLEvaluator;
        this.hotelLauncher = hotelLauncher;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.qualtrics = qualtrics;
        this.userState = userState;
        this.baseHotelDetailViewModel = baseHotelDetailViewModel;
        this.hotelMapViewModel = hotelMapViewModel;
        this.hotelTracking = hotelTracking;
        this.logger = logger;
        this.egMapMemoryLogger = egMapMemoryLogger;
        this.buildConfigProvider = buildConfigProvider;
        subscribeObservers();
    }

    public final void setViewModel(@NotNull HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        Intrinsics.checkNotNullParameter(hotelDetailPresenterViewModel, "<set-?>");
        this.viewModel = hotelDetailPresenterViewModel;
    }

    public final void showDefault() {
        show(getHotelDetailView());
    }

    public final void subscribeObservers() {
        InterfaceC83962c interfaceC83962cSubscribe = this.loadingOverLaySubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailPresenter.this.getLoadingOverLay().setVisibility(0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getHotelRenovationObserver().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                HotelDetailPresenter.this.getHotelRenovationDesc().setText(pair.m122970e(), pair.m122971f());
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                hotelDetailPresenter.show(hotelDetailPresenter.getHotelRenovationDesc());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getViewModel().getSharedUiHotelEmbeddedMapClickObserver().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.3
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertyMapQuery.Map eVar) {
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                hotelDetailPresenter.show(hotelDetailPresenter.getSharedUIHotelMapView());
                HotelDetailSharedUIMapView sharedUIHotelMapView = HotelDetailPresenter.this.getSharedUIHotelMapView();
                Intrinsics.m123812g(eVar);
                sharedUIHotelMapView.showPropertyMap(eVar);
                HotelDetailPresenter.this.getHotelDetailView().getViewmodel().trackSharedUIPDPMapExposure();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = getViewModel().getHotelPayLaterViewModelObserver().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.4
            @Override // zs3.InterfaceC88517g
            public final void accept(PayLaterInfoViewModelImpl payLaterInfoViewModelImpl) {
                PayLaterInfoWidget hotelPayLaterInfo = HotelDetailPresenter.this.getHotelPayLaterInfo();
                Intrinsics.m123812g(payLaterInfoViewModelImpl);
                hotelPayLaterInfo.bindViewModel(payLaterInfoViewModelImpl);
                HotelDetailPresenter hotelDetailPresenter = HotelDetailPresenter.this;
                hotelDetailPresenter.show(hotelDetailPresenter.getHotelPayLaterInfo());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe5 = getViewModel().getHideScreenLoader().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                HotelDetailPresenter.this.getLoadingOverLay().setVisibility(8);
                if (bool.booleanValue() && (HotelDetailPresenter.this.getContext() instanceof Activity)) {
                    Context context = HotelDetailPresenter.this.getContext();
                    ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
                    if (componentActivity != null) {
                        componentActivity.onBackPressed();
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe6 = getViewModel().getShowScreenLoader().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenter.subscribeObservers.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailPresenter.this.getLoadingOverLay().setVisibility(0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.compositeDisposable);
    }

    public static /* synthetic */ void getLoadingOverLay$annotations() {
    }
}
