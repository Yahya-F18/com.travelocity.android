package com.expedia.legacy.search.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSTabs;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.animation.transition.TransitionElement;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.search.BaseSearchPresenter;
import com.expedia.bookings.androidcommon.search.BaseSearchViewModel;
import com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.tooltip.TooltipWidget;
import com.expedia.bookings.androidcommon.util.AnimUtils;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.C14424R;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget;
import com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker;
import com.expedia.hotels.search.suggestion.HotelSuggestionAdapter;
import com.expedia.legacy.deeplink.PackageDeepLinkHandler;
import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.legacy.search.recentSearch.view.RecentSearchWidgetContainer;
import com.expedia.legacy.tracking.PackageSearchClickStreamTracking;
import com.expedia.legacy.utils.PackageUtil;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.packages.C16389R;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.tabs.TabLayout;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: PackageSearchPresenter.kt */
@Metadata(m122959d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0014H\u0016¢\u0006\u0004\b)\u0010\u0016J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u0014H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010(\u001a\u00020\u0014H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u0010\u000eJ\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\u0017\u00109\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\u001b\u0010P\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u0010TR\u001b\u0010X\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010E\u001a\u0004\bW\u0010OR\u001b\u0010]\u001a\u00020Y8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010?\u001a\u0004\b[\u0010\\R\u001b\u0010`\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010E\u001a\u0004\b_\u0010OR#\u0010f\u001a\n b*\u0004\u0018\u00010a0a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010?\u001a\u0004\bd\u0010eR\u001b\u0010i\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010E\u001a\u0004\bh\u0010OR\u001b\u0010n\u001a\u00020j8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010E\u001a\u0004\bl\u0010mR\u001b\u0010q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010E\u001a\u0004\bp\u0010OR\u001b\u0010u\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010?\u001a\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020v8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010?\u001a\u0004\bx\u0010yR\u001b\u0010\u007f\u001a\u00020{8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010?\u001a\u0004\b}\u0010~R\u001e\u0010\u0082\u0001\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010E\u001a\u0005\b\u0081\u0001\u0010OR)\u0010\u0087\u0001\u001a\f b*\u0005\u0018\u00010\u0083\u00010\u0083\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010?\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R3\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u0012\u0005\b\u008f\u0001\u0010\u000e\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R3\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u0012\u0005\b\u0097\u0001\u0010\u000e\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0092\u0001\u001a\u0006\b\u0099\u0001\u0010\u0094\u0001\"\u0006\b\u009a\u0001\u0010\u0096\u0001R(\u0010\u009b\u0001\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010G\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R8\u0010\u00ad\u0001\u001a\u00020\b2\u0007\u0010§\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u001d\n\u0006\b¨\u0001\u0010©\u0001\u0012\u0005\b¬\u0001\u0010\u000e\u001a\u0005\b+\u0010ª\u0001\"\u0005\b«\u0001\u0010\fR'\u0010¯\u0001\u001a\u00030®\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¯\u0001\u0010°\u0001\u0012\u0005\b³\u0001\u0010\u000e\u001a\u0006\b±\u0001\u0010²\u0001R \u0010¸\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010?\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010»\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¹\u0001\u0010?\u001a\u0006\bº\u0001\u0010·\u0001R \u0010À\u0001\u001a\u00030¼\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b½\u0001\u0010?\u001a\u0006\b¾\u0001\u0010¿\u0001R \u0010Å\u0001\u001a\u00030Á\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÂ\u0001\u0010?\u001a\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Æ\u0001"}, m122960d2 = {"Lcom/expedia/legacy/search/view/PackageSearchPresenter;", "Lcom/expedia/bookings/androidcommon/search/BaseTwoLocationSearchPresenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "vm", "", "setUpMultiRoomTravelerSelector", "(Lcom/expedia/legacy/search/vm/PackageSearchViewModel;)V", "setupDriverAgeView", "()V", "showDriverAgeInfoAlertDialog", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", Navigation.CAR_SEARCH_PARAMS, "updateMultiRooms", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "", "showMultipleRooms", "(Z)V", "isTalkbackActive", "(Landroid/content/Context;)Z", "Landroid/view/View;", "view", "setupPartialHotelDuration", "(Landroid/view/View;)V", "initializeToolbarFCTabs", "", "pos", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "getPackageTypeForCurrentTab", "(I)Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "isCurrentTabHC", "()Z", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "inflate", "onFinishInflate", "isOrigin", "requestA11yFocus", "Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "getSearchViewModel", "()Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "getSearchSuggestionAdapter", "(Z)Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "", "getSearchBoxLabelText", "(Z)Ljava/lang/String;", "onDestroy", "Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "packageSearchParamsBuilder", "handleDeepLink", "(Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices$delegate", "Lkotlin/Lazy;", "getSuggestionServices", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lcom/eg/android/ui/components/input/UDSFormField;", "originCardView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getOriginCardView", "()Lcom/eg/android/ui/components/input/UDSFormField;", "originCardView", "multiRoomSelectionCardTextView$delegate", "getMultiRoomSelectionCardTextView", "multiRoomSelectionCardTextView", "Landroid/view/ViewStub;", "travelerMultiRoomCardViewStub$delegate", "getTravelerMultiRoomCardViewStub", "()Landroid/view/ViewStub;", "travelerMultiRoomCardViewStub", "Lcom/expedia/android/design/component/UDSTabs;", "tabs$delegate", "getTabs", "()Lcom/expedia/android/design/component/UDSTabs;", "tabs", "multiRoomTravelerWidgetStub$delegate", "getMultiRoomTravelerWidgetStub", "multiRoomTravelerWidgetStub", "Lcom/expedia/legacy/search/view/PackageMultiRoomTravelerWidget;", "packageMultiRoomTravelerWidget$delegate", "getPackageMultiRoomTravelerWidget", "()Lcom/expedia/legacy/search/view/PackageMultiRoomTravelerWidget;", "packageMultiRoomTravelerWidget", "flightCabinClassStub$delegate", "getFlightCabinClassStub", "flightCabinClassStub", "Lcom/expedia/legacy/search/view/FlightCabinClassWidget;", "kotlin.jvm.PlatformType", "flightCabinClassWidget$delegate", "getFlightCabinClassWidget", "()Lcom/expedia/legacy/search/view/FlightCabinClassWidget;", "flightCabinClassWidget", "widgetTravelerAndCabinClassStub$delegate", "getWidgetTravelerAndCabinClassStub", "widgetTravelerAndCabinClassStub", "Landroid/widget/LinearLayout;", "searchFormContainer$delegate", "getSearchFormContainer", "()Landroid/widget/LinearLayout;", "searchFormContainer", "carDriverAgeStub$delegate", "getCarDriverAgeStub", "carDriverAgeStub", "carDriverAgeView$delegate", "getCarDriverAgeView", "()Landroid/view/View;", "carDriverAgeView", "Lcom/expedia/bookings/androidcommon/tooltip/TooltipWidget;", "mTooltipWidget$delegate", "getMTooltipWidget", "()Lcom/expedia/bookings/androidcommon/tooltip/TooltipWidget;", "mTooltipWidget", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "packageSearchClickStreamTracking$delegate", "getPackageSearchClickStreamTracking", "()Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "packageSearchClickStreamTracking", "recentSearchStub$delegate", "getRecentSearchStub", "recentSearchStub", "Lcom/expedia/legacy/search/recentSearch/view/RecentSearchWidgetContainer;", "recentSearchWidgetContainer$delegate", "getRecentSearchWidgetContainer", "()Lcom/expedia/legacy/search/recentSearch/view/RecentSearchWidgetContainer;", "recentSearchWidgetContainer", "Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "hotelPartialDatesCalendar", "Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "getHotelPartialDatesCalendar", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "setHotelPartialDatesCalendar", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;)V", "getHotelPartialDatesCalendar$annotations", "Landroid/widget/CheckBox;", "hotelPartialDatesCheckbox", "Landroid/widget/CheckBox;", "getHotelPartialDatesCheckbox", "()Landroid/widget/CheckBox;", "setHotelPartialDatesCheckbox", "(Landroid/widget/CheckBox;)V", "getHotelPartialDatesCheckbox$annotations", "carDriverAgeCheckbox", "getCarDriverAgeCheckbox", "setCarDriverAgeCheckbox", "carDriverAge", "Lcom/eg/android/ui/components/input/UDSFormField;", "getCarDriverAge", "setCarDriverAge", "(Lcom/eg/android/ui/components/input/UDSFormField;)V", "Landroid/widget/ImageView;", "carAgeInfoIcon", "Landroid/widget/ImageView;", "getCarAgeInfoIcon", "()Landroid/widget/ImageView;", "setCarAgeInfoIcon", "(Landroid/widget/ImageView;)V", "<set-?>", "searchViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "()Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "setSearchViewModel", "getSearchViewModel$annotations", "searchViewModel", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "multiRoomWidgetTransition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getMultiRoomWidgetTransition", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getMultiRoomWidgetTransition$annotations", "Lcom/expedia/legacy/search/view/PackageSuggestionAdapter;", "originSuggestionAdapter$delegate", "getOriginSuggestionAdapter", "()Lcom/expedia/legacy/search/view/PackageSuggestionAdapter;", "originSuggestionAdapter", "destinationSuggestionAdapter$delegate", "getDestinationSuggestionAdapter", "destinationSuggestionAdapter", "Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapter;", "hotelSuggestionAdapter$delegate", "getHotelSuggestionAdapter", "()Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapter;", "hotelSuggestionAdapter", "Lcom/expedia/legacy/deeplink/PackageDeepLinkHandler;", "deepLinkHandler$delegate", "getDeepLinkHandler", "()Lcom/expedia/legacy/deeplink/PackageDeepLinkHandler;", "deepLinkHandler", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class PackageSearchPresenter extends BaseTwoLocationSearchPresenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "originCardView", "getOriginCardView()Lcom/eg/android/ui/components/input/UDSFormField;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "multiRoomSelectionCardTextView", "getMultiRoomSelectionCardTextView()Lcom/eg/android/ui/components/input/UDSFormField;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "travelerMultiRoomCardViewStub", "getTravelerMultiRoomCardViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "tabs", "getTabs()Lcom/expedia/android/design/component/UDSTabs;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "multiRoomTravelerWidgetStub", "getMultiRoomTravelerWidgetStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "flightCabinClassStub", "getFlightCabinClassStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "widgetTravelerAndCabinClassStub", "getWidgetTravelerAndCabinClassStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "searchFormContainer", "getSearchFormContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "carDriverAgeStub", "getCarDriverAgeStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageSearchPresenter.class, "recentSearchStub", "getRecentSearchStub()Landroid/view/ViewStub;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(PackageSearchPresenter.class, "searchViewModel", "getSearchViewModel()Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", 0))};
    public static final int $stable = 8;
    public ImageView carAgeInfoIcon;
    public UDSFormField carDriverAge;
    public CheckBox carDriverAgeCheckbox;

    /* renamed from: carDriverAgeStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty carDriverAgeStub;

    /* renamed from: carDriverAgeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carDriverAgeView;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: deepLinkHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deepLinkHandler;

    /* renamed from: destinationSuggestionAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy destinationSuggestionAdapter;

    /* renamed from: flightCabinClassStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flightCabinClassStub;

    /* renamed from: flightCabinClassWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightCabinClassWidget;
    private CalendarWidgetV2 hotelPartialDatesCalendar;
    private CheckBox hotelPartialDatesCheckbox;

    /* renamed from: hotelSuggestionAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hotelSuggestionAdapter;

    /* renamed from: mTooltipWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTooltipWidget;

    /* renamed from: multiRoomSelectionCardTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty multiRoomSelectionCardTextView;

    /* renamed from: multiRoomTravelerWidgetStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty multiRoomTravelerWidgetStub;

    @NotNull
    private final Presenter.Transition multiRoomWidgetTransition;

    /* renamed from: originCardView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty originCardView;

    /* renamed from: originSuggestionAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy originSuggestionAdapter;

    /* renamed from: packageMultiRoomTravelerWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy packageMultiRoomTravelerWidget;

    /* renamed from: packageSearchClickStreamTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy packageSearchClickStreamTracking;

    /* renamed from: recentSearchStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recentSearchStub;

    /* renamed from: recentSearchWidgetContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy recentSearchWidgetContainer;

    /* renamed from: searchFormContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchFormContainer;

    /* renamed from: searchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty searchViewModel;

    /* renamed from: suggestionServices$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy suggestionServices;

    /* renamed from: tabs$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabs;

    /* renamed from: travelerMultiRoomCardViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerMultiRoomCardViewStub;

    /* renamed from: widgetTravelerAndCabinClassStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty widgetTravelerAndCabinClassStub;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageSearchPresenter(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.compositeDisposable = new C83961b();
        this.suggestionServices = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.suggestionServices_delegate$lambda$0(this.f53150d);
            }
        });
        this.originCardView = KotterKnifeKt.bindView(this, C16389R.id.origin_card);
        this.multiRoomSelectionCardTextView = KotterKnifeKt.bindView(this, C10001R.id.multi_room_selection_card_text_view);
        this.travelerMultiRoomCardViewStub = KotterKnifeKt.bindView(this, C16389R.id.traveler_multi_room_stub);
        this.tabs = KotterKnifeKt.bindView(this, C16389R.id.tab_layout);
        this.multiRoomTravelerWidgetStub = KotterKnifeKt.bindView(this, C16389R.id.multi_room_traveler_widget_stub);
        this.packageMultiRoomTravelerWidget = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.packageMultiRoomTravelerWidget_delegate$lambda$1(this.f53153d);
            }
        });
        this.flightCabinClassStub = KotterKnifeKt.bindView(this, C16389R.id.flight_cabin_class_stub);
        this.flightCabinClassWidget = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.flightCabinClassWidget_delegate$lambda$2(this.f53154d);
            }
        });
        this.widgetTravelerAndCabinClassStub = KotterKnifeKt.bindView(this, C16389R.id.widget_traveler_and_cabin_clas_stub);
        this.searchFormContainer = KotterKnifeKt.bindView(this, C16389R.id.main_container);
        this.carDriverAgeStub = KotterKnifeKt.bindView(this, C16389R.id.car_driver_age_stub);
        this.carDriverAgeView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.carDriverAgeView_delegate$lambda$3(this.f53155d);
            }
        });
        this.mTooltipWidget = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.mTooltipWidget_delegate$lambda$4(context);
            }
        });
        this.packageSearchClickStreamTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.packageSearchClickStreamTracking_delegate$lambda$5(this.f53138d);
            }
        });
        this.recentSearchStub = KotterKnifeKt.bindView(this, C16389R.id.recent_search_widget_stub);
        this.recentSearchWidgetContainer = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.recentSearchWidgetContainer_delegate$lambda$6(this.f53139d);
            }
        });
        this.searchViewModel = new NotNullObservableProperty<PackageSearchViewModel>() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(PackageSearchViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final PackageSearchViewModel packageSearchViewModel = newValue;
                this.this$0.getToolbar().setToolbarTitle(this.this$0.getResources().getString(PackageUtil.INSTANCE.packageTitle(packageSearchViewModel.getPointOfSaleSource(), packageSearchViewModel.getTnlEvaluator())));
                this.this$0.getCalendarWidgetV2().setViewModel(packageSearchViewModel.getCalendarViewModel());
                this.this$0.getMTooltipWidget().setViewModel(packageSearchViewModel.getTooltipViewModel());
                this.this$0.getRecentSearchWidgetContainer().setViewModel(packageSearchViewModel.getRecentSearchViewModel());
                CalendarWidgetV2 hotelPartialDatesCalendar = this.this$0.getHotelPartialDatesCalendar();
                if (hotelPartialDatesCalendar != null) {
                    hotelPartialDatesCalendar.setViewModel(packageSearchViewModel.getHotelPartialDateCalendarViewModel());
                }
                this.this$0.setUpMultiRoomTravelerSelector(packageSearchViewModel);
                this.this$0.getMultiRoomSelectionCardTextView().setLabel(packageSearchViewModel.getTravelersCardLabel());
                this.this$0.getFlightCabinClassWidget().getFlightCabinClassView().getManager().getFlightCabinClassObservable().subscribe(packageSearchViewModel.getFlightCabinClassObserver());
                C78332b<Pair<Boolean, Boolean>> originDestinationFocusObservable = this.this$0.getOriginDestinationFocusObservable();
                final PackageSearchPresenter packageSearchPresenter = this.this$0;
                originDestinationFocusObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<Boolean, Boolean> pair) {
                        boolean zBooleanValue = pair.m122967a().booleanValue();
                        boolean zBooleanValue2 = pair.m122968b().booleanValue();
                        if (zBooleanValue) {
                            PackageSearchClickStreamTracking packageSearchClickStreamTracking = packageSearchPresenter.getPackageSearchClickStreamTracking();
                            PackageSearchPresenter packageSearchPresenter2 = packageSearchPresenter;
                            packageSearchClickStreamTracking.trackPackageSearchFormFocusedTypeahead(packageSearchPresenter2.getPackageTypeForCurrentTab(packageSearchPresenter2.getTabs().getSelectedTabPosition()), zBooleanValue2 ? "Origin" : "Destination");
                        } else {
                            PackageSearchClickStreamTracking packageSearchClickStreamTracking2 = packageSearchPresenter.getPackageSearchClickStreamTracking();
                            PackageSearchPresenter packageSearchPresenter3 = packageSearchPresenter;
                            packageSearchClickStreamTracking2.trackPackageSearchFormBlurredTypeahead(packageSearchPresenter3.getPackageTypeForCurrentTab(packageSearchPresenter3.getTabs().getSelectedTabPosition()), zBooleanValue2 ? "Origin" : "Destination");
                        }
                    }
                });
                AbstractC78335e<Boolean> hotelPartialDateCheckboxUpdate = packageSearchViewModel.getHotelPartialDateCheckboxUpdate();
                final PackageSearchPresenter packageSearchPresenter2 = this.this$0;
                hotelPartialDateCheckboxUpdate.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        CheckBox hotelPartialDatesCheckbox = packageSearchPresenter2.getHotelPartialDatesCheckbox();
                        if (hotelPartialDatesCheckbox != null) {
                            hotelPartialDatesCheckbox.setChecked(it.booleanValue());
                        }
                    }
                });
                C78332b<String> formattedOriginObservable = packageSearchViewModel.getFormattedOriginObservable();
                final PackageSearchPresenter packageSearchPresenter3 = this.this$0;
                final Context context2 = context;
                formattedOriginObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        packageSearchPresenter3.getOriginCardView().setText(str);
                        packageSearchPresenter3.getOriginCardView().setErrorVisibility(false);
                        packageSearchPresenter3.getOriginCardView().setContentDescription(C37921a.m113651c(context2, C16389R.string.search_enter_origin_cont_desc_TEMPLATE).m113662l("from_destination", str).m113657b().toString());
                    }
                });
                C78332b<String> formattedDestinationObservable = packageSearchViewModel.getFormattedDestinationObservable();
                final PackageSearchPresenter packageSearchPresenter4 = this.this$0;
                final Context context3 = context;
                formattedDestinationObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        Intrinsics.m123812g(str);
                        if (str.length() <= 0) {
                            packageSearchPresenter4.getDestinationCardView().setLabel(packageSearchPresenter4.getSearchBoxLabelText(false));
                            packageSearchPresenter4.getDestinationCardView().setContentDescription(context3.getString(C16389R.string.packages_search_enter_destination_cont_desc));
                            return;
                        }
                        packageSearchPresenter4.getDestinationCardView().setText(str);
                        packageSearchPresenter4.getDestinationCardView().setErrorVisibility(false);
                        packageSearchPresenter4.getDestinationCardView().setContentDescription(C37921a.m113651c(context3, C16389R.string.search_enter_destination_cont_desc_TEMPLATE).m113662l("to_destination", str).m113657b().toString());
                        if (packageSearchPresenter4.getVisibility() != 0 || packageSearchViewModel.startDate() != null || packageSearchPresenter4.isTalkbackActive(context3) || packageSearchViewModel.getIsSearchDateExpired()) {
                            return;
                        }
                        packageSearchPresenter4.getCalendarWidgetV2().showCalendarDialog();
                    }
                });
                C78332b<PackageSearchParams> previousSearchParamsObservable = packageSearchViewModel.getPreviousSearchParamsObservable();
                final PackageSearchPresenter packageSearchPresenter5 = this.this$0;
                previousSearchParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(PackageSearchParams packageSearchParams) {
                        PackageSearchPresenter packageSearchPresenter6 = packageSearchPresenter5;
                        Intrinsics.m123812g(packageSearchParams);
                        packageSearchPresenter6.updateMultiRooms(packageSearchParams);
                    }
                });
                AbstractC78335e<PackageSearchParams> updateMultiRoomObservable = packageSearchViewModel.getUpdateMultiRoomObservable();
                final PackageSearchPresenter packageSearchPresenter6 = this.this$0;
                updateMultiRoomObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(PackageSearchParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        packageSearchPresenter6.updateMultiRooms(params);
                    }
                });
                C78332b<Boolean> searchButtonObservable = packageSearchViewModel.getSearchButtonObservable();
                final PackageSearchPresenter packageSearchPresenter7 = this.this$0;
                final Context context4 = context;
                searchButtonObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (packageSearchPresenter7.isTalkbackActive(context4)) {
                            packageSearchPresenter7.getSearchButton().setEnabled(bool.booleanValue());
                        }
                    }
                });
                C78332b<Unit> errorNoDestinationObservable = packageSearchViewModel.getErrorNoDestinationObservable();
                final PackageSearchPresenter packageSearchPresenter8 = this.this$0;
                errorNoDestinationObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        AnimUtils.doTheHarlemShake(packageSearchPresenter8.getDestinationCardView());
                        packageSearchPresenter8.getDestinationCardView().setErrorVisibility(true);
                    }
                });
                C78332b<Unit> errorNoOriginObservable = packageSearchViewModel.getErrorNoOriginObservable();
                final PackageSearchPresenter packageSearchPresenter9 = this.this$0;
                errorNoOriginObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        AnimUtils.doTheHarlemShake(packageSearchPresenter9.getOriginCardView());
                        packageSearchPresenter9.getOriginCardView().setErrorVisibility(true);
                    }
                });
                C78332b<Unit> errorNoDatesObservable = packageSearchViewModel.getErrorNoDatesObservable();
                final PackageSearchPresenter packageSearchPresenter10 = this.this$0;
                errorNoDatesObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        AnimUtils.doTheHarlemShake(packageSearchPresenter10.getCalendarWidgetV2());
                        packageSearchPresenter10.getCalendarWidgetV2().setErrorVisibility(true);
                    }
                });
                C78332b<Unit> errorUnfilledHotelPartialDatesObservable = packageSearchViewModel.getErrorUnfilledHotelPartialDatesObservable();
                final PackageSearchPresenter packageSearchPresenter11 = this.this$0;
                errorUnfilledHotelPartialDatesObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        CalendarWidgetV2 hotelPartialDatesCalendar2 = packageSearchPresenter11.getHotelPartialDatesCalendar();
                        if (hotelPartialDatesCalendar2 != null) {
                            AnimUtils.doTheHarlemShake(hotelPartialDatesCalendar2);
                            hotelPartialDatesCalendar2.setErrorVisibility(true);
                        }
                    }
                });
                C78332b<String> errorMaxDurationObservable = packageSearchViewModel.getErrorMaxDurationObservable();
                final PackageSearchPresenter packageSearchPresenter12 = this.this$0;
                errorMaxDurationObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        PackageSearchPresenter packageSearchPresenter13 = packageSearchPresenter12;
                        Intrinsics.m123812g(str);
                        packageSearchPresenter13.showErrorDialog(str);
                    }
                });
                C78332b<String> errorMaxRangeObservable = packageSearchViewModel.getErrorMaxRangeObservable();
                final PackageSearchPresenter packageSearchPresenter13 = this.this$0;
                errorMaxRangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        PackageSearchPresenter packageSearchPresenter14 = packageSearchPresenter13;
                        Intrinsics.m123812g(str);
                        packageSearchPresenter14.showErrorDialog(str);
                    }
                });
                C78332b<String> errorOriginSameAsDestinationObservable = packageSearchViewModel.getErrorOriginSameAsDestinationObservable();
                final PackageSearchPresenter packageSearchPresenter14 = this.this$0;
                errorOriginSameAsDestinationObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        PackageSearchPresenter packageSearchPresenter15 = packageSearchPresenter14;
                        Intrinsics.m123812g(str);
                        packageSearchPresenter15.showErrorDialog(str);
                    }
                });
                UDSButton searchButton = this.this$0.getSearchButton();
                final PackageSearchPresenter packageSearchPresenter15 = this.this$0;
                searchButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$15
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (packageSearchPresenter15.getCarDriverAge().hasFocus()) {
                            packageSearchPresenter15.getCarDriverAge().clearFocus();
                        }
                        PackageSearchViewModel packageSearchViewModel2 = packageSearchViewModel;
                        PackageSearchPresenter packageSearchPresenter16 = packageSearchPresenter15;
                        packageSearchViewModel2.setPackageType(packageSearchPresenter16.getPackageTypeForCurrentTab(packageSearchPresenter16.getTabs().getSelectedTabPosition()));
                        packageSearchViewModel.getSearchObserver().onNext(Unit.f159932a);
                    }
                });
                C78332b<Boolean> hasValidDatesObservable = packageSearchViewModel.getHasValidDatesObservable();
                final PackageSearchPresenter packageSearchPresenter16 = this.this$0;
                hasValidDatesObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (bool.booleanValue()) {
                            packageSearchPresenter16.getCalendarWidgetV2().setErrorVisibility(false);
                            return;
                        }
                        CheckBox hotelPartialDatesCheckbox = packageSearchPresenter16.getHotelPartialDatesCheckbox();
                        if (hotelPartialDatesCheckbox != null) {
                            hotelPartialDatesCheckbox.setChecked(false);
                        }
                    }
                });
                C78332b<Boolean> hasValidHotelPartialDatesObservable = packageSearchViewModel.getHasValidHotelPartialDatesObservable();
                final PackageSearchPresenter packageSearchPresenter17 = this.this$0;
                hasValidHotelPartialDatesObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        CalendarWidgetV2 hotelPartialDatesCalendar2;
                        if (!bool.booleanValue() || (hotelPartialDatesCalendar2 = packageSearchPresenter17.getHotelPartialDatesCalendar()) == null) {
                            return;
                        }
                        hotelPartialDatesCalendar2.setErrorVisibility(false);
                    }
                });
                C78332b<PackageSearchParams> savePackageParamsObservable = packageSearchViewModel.getSavePackageParamsObservable();
                final Context context5 = context;
                savePackageParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(PackageSearchParams packageSearchParams) {
                        PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil = packageSearchViewModel.getPackagesSearchParamsHistoryUtil();
                        Context context6 = context5;
                        Intrinsics.m123812g(packageSearchParams);
                        packagesSearchParamsHistoryUtil.savePackageParams(context6, packageSearchParams, (Function1<? super Unit, Unit>) null);
                    }
                });
                C78332b<Unit> resetErrorViewsObservable = packageSearchViewModel.getResetErrorViewsObservable();
                final PackageSearchPresenter packageSearchPresenter18 = this.this$0;
                resetErrorViewsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        packageSearchPresenter18.getDestinationCardView().setErrorVisibility(false);
                        packageSearchPresenter18.getOriginCardView().setErrorVisibility(false);
                        packageSearchPresenter18.getCalendarWidgetV2().setErrorVisibility(false);
                        CalendarWidgetV2 hotelPartialDatesCalendar2 = packageSearchPresenter18.getHotelPartialDatesCalendar();
                        if (hotelPartialDatesCalendar2 != null) {
                            hotelPartialDatesCalendar2.setErrorVisibility(false);
                        }
                        packageSearchPresenter18.getCarDriverAge().setErrorVisibility(false);
                    }
                });
                this.this$0.setOriginSuggestionViewModel(packageSearchViewModel.getOriginSuggestionAdapterViewModel());
                this.this$0.setDestinationSuggestionViewModel(packageSearchViewModel.getDestinationSuggestionAdapterViewModel());
                this.this$0.getOriginCardView().setLabel(this.this$0.getSearchBoxLabelText(true));
                this.this$0.getDestinationCardView().setLabel(this.this$0.getSearchBoxLabelText(false));
                this.this$0.getOriginCardView().setContentDescription(context.getResources().getString(C16389R.string.packages_search_enter_origin_cont_desc));
                this.this$0.getDestinationCardView().setContentDescription(context.getResources().getString(C16389R.string.packages_search_enter_destination_cont_desc));
                if (packageSearchViewModel.multipleTabsEnabled()) {
                    this.this$0.initializeToolbarFCTabs();
                } else {
                    this.this$0.getTabs().setVisibility(8);
                }
                ObservableViewExtensionsKt.subscribeVisibility(packageSearchViewModel.getCabinClassWidgetVisibilityObserver(), this.this$0.getFlightCabinClassWidget());
                AbstractC78335e<Boolean> partialStayVisibilityObserver = packageSearchViewModel.getPartialStayVisibilityObserver();
                final PackageSearchPresenter packageSearchPresenter19 = this.this$0;
                partialStayVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$20
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean shouldShowPartialDates) {
                        Intrinsics.checkNotNullParameter(shouldShowPartialDates, "shouldShowPartialDates");
                        int i14 = 8;
                        if (!shouldShowPartialDates.booleanValue()) {
                            CheckBox hotelPartialDatesCheckbox = packageSearchPresenter19.getHotelPartialDatesCheckbox();
                            if (hotelPartialDatesCheckbox != null) {
                                hotelPartialDatesCheckbox.setVisibility(8);
                            }
                            CalendarWidgetV2 hotelPartialDatesCalendar2 = packageSearchPresenter19.getHotelPartialDatesCalendar();
                            if (hotelPartialDatesCalendar2 != null) {
                                hotelPartialDatesCalendar2.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        CheckBox hotelPartialDatesCheckbox2 = packageSearchPresenter19.getHotelPartialDatesCheckbox();
                        if (hotelPartialDatesCheckbox2 != null) {
                            hotelPartialDatesCheckbox2.setVisibility(0);
                        }
                        CalendarWidgetV2 hotelPartialDatesCalendar3 = packageSearchPresenter19.getHotelPartialDatesCalendar();
                        if (hotelPartialDatesCalendar3 != null) {
                            CheckBox hotelPartialDatesCheckbox3 = packageSearchPresenter19.getHotelPartialDatesCheckbox();
                            if (hotelPartialDatesCheckbox3 != null && hotelPartialDatesCheckbox3.isChecked()) {
                                i14 = 0;
                            }
                            hotelPartialDatesCalendar3.setVisibility(i14);
                        }
                    }
                });
                ObservableViewExtensionsKt.subscribeVisibility(packageSearchViewModel.getOriginCardViewVisibilityObserver(), this.this$0.getOriginCardView());
                AbstractC78335e<Boolean> originCardViewVisibilityObserver = packageSearchViewModel.getOriginCardViewVisibilityObserver();
                final PackageSearchPresenter packageSearchPresenter20 = this.this$0;
                final Context context6 = context;
                originCardViewVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$21
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.booleanValue()) {
                            packageSearchPresenter20.getDestinationCardView().setLabel(packageSearchPresenter20.getSearchBoxLabelText(false));
                            packageSearchPresenter20.getDestinationCardView().setContentDescription(context6.getResources().getString(C10001R.string.packages_search_flying_to_cont_desc));
                            packageSearchPresenter20.getDestinationCardView().setLeftDrawable(C9671R.drawable.packages_search_arrival);
                            packageSearchPresenter20.getSearchViewModel().updateDatesOnTabChanged();
                            packageSearchPresenter20.getCalendarWidgetV2().setLabel(context6.getResources().getString(C16389R.string.select_flight_dates));
                        } else {
                            packageSearchPresenter20.getDestinationCardView().setLabel(context6.getResources().getString(C16389R.string.packages_enter_destination_hint));
                            packageSearchPresenter20.getDestinationCardView().setContentDescription(context6.getResources().getString(C16389R.string.packages_search_enter_destination_cont_desc));
                            packageSearchPresenter20.getDestinationCardView().setLeftDrawable(C18515R.drawable.icon__search);
                            packageSearchPresenter20.getSearchViewModel().updateDatesOnTabChanged();
                            packageSearchPresenter20.getCalendarWidgetV2().setLabel(context6.getResources().getString(C10001R.string.select_dates));
                        }
                        packageSearchPresenter20.getOriginCardView().setText(packageSearchPresenter20.getSearchViewModel().getOriginText());
                        packageSearchPresenter20.getDestinationCardView().setText(packageSearchPresenter20.getSearchViewModel().getDestinationText());
                        if (Intrinsics.m123810e(String.valueOf(packageSearchPresenter20.getCalendarWidgetV2().getText()), context6.getResources().getString(C16389R.string.select_flight_dates))) {
                            packageSearchPresenter20.getCalendarWidgetV2().setText("");
                        }
                    }
                });
                AbstractC78335e<Boolean> showMultipleRoomsObserver = packageSearchViewModel.getShowMultipleRoomsObserver();
                final PackageSearchPresenter packageSearchPresenter21 = this.this$0;
                showMultipleRoomsObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$22
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean shouldShowMultipleRooms) {
                        Intrinsics.checkNotNullParameter(shouldShowMultipleRooms, "shouldShowMultipleRooms");
                        packageSearchPresenter21.showMultipleRooms(shouldShowMultipleRooms.booleanValue());
                    }
                });
                C78332b<Boolean> hotelPartialDateChecboxFocusUpdate = packageSearchViewModel.getHotelPartialDateChecboxFocusUpdate();
                final PackageSearchPresenter packageSearchPresenter22 = this.this$0;
                hotelPartialDateChecboxFocusUpdate.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$23
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        CheckBox hotelPartialDatesCheckbox = packageSearchPresenter22.getHotelPartialDatesCheckbox();
                        if (hotelPartialDatesCheckbox != null) {
                            hotelPartialDatesCheckbox.setImportantForAccessibility(bool.booleanValue() ? 1 : 2);
                        }
                    }
                });
                if (packageSearchViewModel.shouldShowDriverAgeCheckbox()) {
                    ObservableViewExtensionsKt.subscribeVisibility(packageSearchViewModel.getDriverAgeVisibilityObserver(), this.this$0.getCarDriverAgeView());
                    C78332b<String> errorDriverAgeObservable = packageSearchViewModel.getErrorDriverAgeObservable();
                    final PackageSearchPresenter packageSearchPresenter23 = this.this$0;
                    errorDriverAgeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$24
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            UDSFormField carDriverAge = packageSearchPresenter23.getCarDriverAge();
                            packageSearchPresenter23.getCarDriverAge().clearFocus();
                            AnimUtils.doTheHarlemShake(carDriverAge);
                            carDriverAge.setErrorVisibility(true);
                            carDriverAge.setError(true, str);
                        }
                    });
                    AbstractC78335e<Boolean> driverAgeCheckboxUpdateSubject = packageSearchViewModel.getDriverAgeCheckboxUpdateSubject();
                    final PackageSearchPresenter packageSearchPresenter24 = this.this$0;
                    driverAgeCheckboxUpdateSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$25
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean isChecked) {
                            Intrinsics.checkNotNullParameter(isChecked, "isChecked");
                            packageSearchPresenter24.getCarDriverAgeCheckbox().setChecked(isChecked.booleanValue());
                        }
                    });
                    AbstractC78335e<Integer> driverAgeUpdateSubject = packageSearchViewModel.getDriverAgeUpdateSubject();
                    final PackageSearchPresenter packageSearchPresenter25 = this.this$0;
                    driverAgeUpdateSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$searchViewModel$2$26
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Integer age) {
                            Intrinsics.checkNotNullParameter(age, "age");
                            if (age.intValue() == -1) {
                                packageSearchPresenter25.getCarDriverAge().setText("");
                            } else {
                                packageSearchPresenter25.getCarDriverAge().setText(String.valueOf(age.intValue()));
                            }
                        }
                    });
                }
                this.this$0.getBrandDeprecationBanner().setVisibility(8);
            }
        };
        getWidgetTravelerAndCabinClassStub().setLayoutResource(C16389R.layout.packages_widget_traveler_cabin_class_vertical);
        getWidgetTravelerAndCabinClassStub().inflate();
        getTravelerMultiRoomCardViewStub().inflate();
        setupDriverAgeView();
        final Class<BaseSearchPresenter.InputSelectionState> cls = BaseSearchPresenter.InputSelectionState.class;
        final Class<PackageMultiRoomTravelerWidget> cls2 = PackageMultiRoomTravelerWidget.class;
        this.multiRoomWidgetTransition = new Presenter.Transition(cls, cls2) { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$multiRoomWidgetTransition$1
            private final TransitionElement<Float> bgFade = new TransitionElement<>(Float.valueOf(0.0f), Float.valueOf(1.0f));

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                if (forward) {
                    this.this$0.getPackageMultiRoomTravelerWidget().setVisibility(0);
                    this.this$0.getSearchFormContainer().setVisibility(8);
                    AccessibilityUtil.setFocusToToolbarNavigationIcon(this.this$0.getPackageMultiRoomTravelerWidget().getToolbar());
                } else {
                    this.this$0.getPackageMultiRoomTravelerWidget().setVisibility(8);
                    this.this$0.getSearchFormContainer().setVisibility(0);
                    AccessibilityUtil.INSTANCE.setFocusForView(this.this$0.getMultiRoomSelectionCardTextView());
                }
                super.endTransition(forward);
            }

            public final TransitionElement<Float> getBgFade() {
                return this.bgFade;
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                this.this$0.getPackageMultiRoomTravelerWidget().setAlpha(TransitionElement.INSTANCE.calculateStep(this.bgFade.getEnd().floatValue(), this.bgFade.getStart().floatValue(), forward ? 1.0f - f14 : f14));
                super.updateTransition(f14, forward);
            }
        };
        this.originSuggestionAdapter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.originSuggestionAdapter_delegate$lambda$16(this.f53140d);
            }
        });
        this.destinationSuggestionAdapter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.destinationSuggestionAdapter_delegate$lambda$17(this.f53141d);
            }
        });
        this.hotelSuggestionAdapter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.hotelSuggestionAdapter_delegate$lambda$18(this.f53142d);
            }
        });
        this.deepLinkHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchPresenter.deepLinkHandler_delegate$lambda$19(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View carDriverAgeView_delegate$lambda$3(PackageSearchPresenter packageSearchPresenter) {
        return packageSearchPresenter.getCarDriverAgeStub().inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageDeepLinkHandler deepLinkHandler_delegate$lambda$19(Context context, PackageSearchPresenter packageSearchPresenter) {
        return new PackageDeepLinkHandler(context, packageSearchPresenter.getSuggestionServices(), packageSearchPresenter.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageSuggestionAdapter destinationSuggestionAdapter_delegate$lambda$17(PackageSearchPresenter packageSearchPresenter) {
        return new PackageSuggestionAdapter(packageSearchPresenter.getSearchViewModel().getDestinationSuggestionAdapterViewModel(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightCabinClassWidget flightCabinClassWidget_delegate$lambda$2(PackageSearchPresenter packageSearchPresenter) {
        FlightCabinClassWidget flightCabinClassWidget = (FlightCabinClassWidget) packageSearchPresenter.getFlightCabinClassStub().inflate().findViewById(C14424R.id.flight_cabin_class_widget);
        flightCabinClassWidget.initDependencies(packageSearchPresenter.getSearchViewModel().getPackageTracking());
        return flightCabinClassWidget;
    }

    private final ViewStub getCarDriverAgeStub() {
        return (ViewStub) this.carDriverAgeStub.getValue(this, $$delegatedProperties[8]);
    }

    private final PackageSuggestionAdapter getDestinationSuggestionAdapter() {
        return (PackageSuggestionAdapter) this.destinationSuggestionAdapter.getValue();
    }

    private final HotelSuggestionAdapter getHotelSuggestionAdapter() {
        return (HotelSuggestionAdapter) this.hotelSuggestionAdapter.getValue();
    }

    private final PackageSuggestionAdapter getOriginSuggestionAdapter() {
        return (PackageSuggestionAdapter) this.originSuggestionAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageSearchParams.PackageType getPackageTypeForCurrentTab(int pos) {
        return getSearchViewModel().getPackageTypeForCurrentPOS(pos);
    }

    private final ViewStub getRecentSearchStub() {
        return (ViewStub) this.recentSearchStub.getValue(this, $$delegatedProperties[9]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelSuggestionAdapter hotelSuggestionAdapter_delegate$lambda$18(final PackageSearchPresenter packageSearchPresenter) {
        packageSearchPresenter.getSearchViewModel().getPackagesHCSuggestionAdapterViewModel().getSuggestionSelectedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter$hotelSuggestionAdapter$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(SearchSuggestion searchSuggestion) {
                C10637Ui.hideKeyboard(this.this$0);
                this.this$0.getSearchViewModel().getDestinationLocationObserver().onNext(searchSuggestion.getSuggestionV4());
                this.this$0.showDefault();
            }
        });
        return new HotelSuggestionAdapter(packageSearchPresenter.getSearchViewModel().getPackagesHCSuggestionAdapterViewModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeToolbarFCTabs() {
        getTabs().setVisibility(0);
        getTabs().setTabMode(getSearchViewModel().getTabMode());
        getTabs().addAndGetTab(getSearchViewModel().getStringSource().fetch(C14424R.string.nav_hotel_plus_flight));
        if (getSearchViewModel().isPackageFCEnabled()) {
            getTabs().addAndGetTab(getSearchViewModel().getStringSource().fetch(C14424R.string.nav_flight_plus_car));
        }
        if (getSearchViewModel().isHotelPlusCarEnabled()) {
            getTabs().addAndGetTab(getSearchViewModel().getStringSource().fetch(C16389R.string.nav_hotel_plus_car));
        }
        if (getSearchViewModel().isFlightPlusHotelPlusCarEnabled()) {
            getTabs().addAndGetTab(getSearchViewModel().getStringSource().fetch(C16389R.string.nav_flight_plus_hotel_plus_car));
        }
        getTabs().addOnTabSelectedListener(new TabLayout.InterfaceC19043d() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter.initializeToolbarFCTabs.1
            @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
            public void onTabSelected(TabLayout.C19045f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                PackageSearchPresenter.this.getPackageMultiRoomTravelerWidget().getViewModel().setSelectedTabHC(PackageSearchPresenter.this.isCurrentTabHC());
                PackageSearchPresenter.this.getSearchViewModel().selectPackageType(PackageSearchPresenter.this.getPackageTypeForCurrentTab(tab.m51697g()));
            }

            @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
            public void onTabReselected(TabLayout.C19045f tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
            public void onTabUnselected(TabLayout.C19045f tab) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCurrentTabHC() {
        TabLayout.C19045f tabAt = getTabs().getTabAt(getTabs().getSelectedTabPosition());
        return Intrinsics.m123810e(tabAt != null ? tabAt.m51699i() : null, getSearchViewModel().getStringSource().fetch(C16389R.string.nav_hotel_plus_car));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTalkbackActive(Context context) {
        return AccessibilityUtil.isTalkBackEnabled(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TooltipWidget mTooltipWidget_delegate$lambda$4(Context context) {
        return new TooltipWidget(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageSuggestionAdapter originSuggestionAdapter_delegate$lambda$16(PackageSearchPresenter packageSearchPresenter) {
        return new PackageSuggestionAdapter(packageSearchPresenter.getSearchViewModel().getOriginSuggestionAdapterViewModel(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageMultiRoomTravelerWidget packageMultiRoomTravelerWidget_delegate$lambda$1(PackageSearchPresenter packageSearchPresenter) {
        View viewInflate = packageSearchPresenter.getMultiRoomTravelerWidgetStub().inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget");
        return (PackageMultiRoomTravelerWidget) viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageSearchClickStreamTracking packageSearchClickStreamTracking_delegate$lambda$5(PackageSearchPresenter packageSearchPresenter) {
        return packageSearchPresenter.getSearchViewModel().getPackageSearchClickStreamTracking();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecentSearchWidgetContainer recentSearchWidgetContainer_delegate$lambda$6(PackageSearchPresenter packageSearchPresenter) {
        RecentSearchWidgetContainer recentSearchWidgetContainer = (RecentSearchWidgetContainer) packageSearchPresenter.getRecentSearchStub().inflate().findViewById(C14424R.id.recent_searches_widget);
        recentSearchWidgetContainer.setViewModel(packageSearchPresenter.getSearchViewModel().getRecentSearchViewModel());
        recentSearchWidgetContainer.setup();
        return recentSearchWidgetContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpMultiRoomTravelerSelector(final PackageSearchViewModel vm4) {
        getPackageMultiRoomTravelerWidget().setViewModel(vm4.getPackageMultiRoomTravelerWidgetViewModel());
        getPackageMultiRoomTravelerWidget().initializeWidget();
        getPackageMultiRoomTravelerWidget().getViewModel().getRoomsAndTravelerStringSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter.setUpMultiRoomTravelerSelector.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                PackageSearchPresenter.this.getMultiRoomSelectionCardTextView().setText(str);
                UDSFormField multiRoomSelectionCardTextView = PackageSearchPresenter.this.getMultiRoomSelectionCardTextView();
                PackageSearchViewModel packageSearchViewModel = vm4;
                Intrinsics.m123812g(str);
                multiRoomSelectionCardTextView.setContentDescription(packageSearchViewModel.getMultiRoomSelectionCardContDescription(str));
            }
        });
        getMultiRoomSelectionCardTextView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.search.view.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PackageSearchPresenter.setUpMultiRoomTravelerSelector$lambda$8(this.f53148d, vm4, view);
            }
        });
        getPackageMultiRoomTravelerWidget().getShouldSaveChangesWhenClosingWidget().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter.setUpMultiRoomTravelerSelector.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                PackageSearchPresenter.this.show(new BaseSearchPresenter.InputSelectionState(), 67108864);
            }
        });
        getPackageMultiRoomTravelerWidget().getInfantSelectionView().getManager().isInfantInLapObservable().subscribe(vm4.isInfantInLapObserver());
        getPackageMultiRoomTravelerWidget().getViewModel().getAdultTravelersPerRoom().subscribe(vm4.getMultiRoomAdultTravelerObserver());
        getPackageMultiRoomTravelerWidget().getViewModel().getChildTravelerAgesPerRoom().subscribe(vm4.getMultiRoomChildrenAgesTravelerObserver());
        BaseMultiRoomTravelerWidget.addRooms$default(getPackageMultiRoomTravelerWidget(), 1, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpMultiRoomTravelerSelector$lambda$8(PackageSearchPresenter packageSearchPresenter, PackageSearchViewModel packageSearchViewModel, View view) {
        packageSearchPresenter.show(packageSearchPresenter.getPackageMultiRoomTravelerWidget());
        packageSearchViewModel.onMultiRoomCardClick();
    }

    private final void setupDriverAgeView() {
        setCarDriverAgeCheckbox((CheckBox) getCarDriverAgeView().findViewById(C10001R.id.car_driver_age_checkbox));
        setCarDriverAge((UDSFormField) getCarDriverAgeView().findViewById(C10001R.id.driver_age));
        getCarDriverAgeCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.legacy.search.view.r
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                PackageSearchPresenter.setupDriverAgeView$lambda$9(this.f53145a, compoundButton, z14);
            }
        });
        CheckBox carDriverAgeCheckbox = getCarDriverAgeCheckbox();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        carDriverAgeCheckbox.setTypeface(new AbstractC18527l.d(context).getTypeface());
        getCarDriverAge().addTextWatcher(new TextWatcher() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter.setupDriverAgeView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s14) {
                PackageSearchPresenter.this.getSearchViewModel().verifyAndUpdateCarDriverAge(String.valueOf(PackageSearchPresenter.this.getCarDriverAge().getText()));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s14, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s14, int start, int before, int count) {
            }
        });
        getCarDriverAge().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.expedia.legacy.search.view.s
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                PackageSearchPresenter.setupDriverAgeView$lambda$10(this.f53146d, view, z14);
            }
        });
        setCarAgeInfoIcon((ImageView) getCarDriverAgeView().findViewById(C10001R.id.car_age_info_icon));
        getCarAgeInfoIcon().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.search.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53147d.showDriverAgeInfoAlertDialog();
            }
        });
        getCarDriverAgeView().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDriverAgeView$lambda$10(PackageSearchPresenter packageSearchPresenter, View view, boolean z14) {
        if (z14) {
            packageSearchPresenter.getCarDriverAge().setErrorVisibility(false);
        } else {
            C10637Ui.hideKeyboard(packageSearchPresenter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDriverAgeView$lambda$9(PackageSearchPresenter packageSearchPresenter, CompoundButton compoundButton, boolean z14) {
        if (z14) {
            packageSearchPresenter.getCarDriverAge().setVisibility(8);
        } else {
            packageSearchPresenter.getCarDriverAge().setVisibility(0);
        }
        packageSearchPresenter.getSearchViewModel().setDriverCheckboxEnabledFlagValue(z14);
    }

    private final void setupPartialHotelDuration(View view) {
        getCalendarWidgetV2().setLabel(getContext().getString(C16389R.string.select_flight_dates));
        View viewInflate = ((ViewStub) view.findViewById(C16389R.id.hotel_partial_dates_stub)).inflate();
        this.hotelPartialDatesCheckbox = (CheckBox) viewInflate.findViewById(C16389R.id.hotel_partial_dates_checkbox);
        this.hotelPartialDatesCalendar = (CalendarWidgetV2) viewInflate.findViewById(C16389R.id.hotel_partial_calendar_card);
        CheckBox checkBox = this.hotelPartialDatesCheckbox;
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.legacy.search.view.p
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                    PackageSearchPresenter.setupPartialHotelDuration$lambda$14(this.f53143a, compoundButton, z14);
                }
            });
        }
        CheckBox checkBox2 = this.hotelPartialDatesCheckbox;
        if (checkBox2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            checkBox2.setTypeface(new AbstractC18527l.d(context).getTypeface());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPartialHotelDuration$lambda$14(PackageSearchPresenter packageSearchPresenter, CompoundButton compoundButton, boolean z14) {
        if (packageSearchPresenter.getSearchViewModel().getPackageParamsBuilder().hasStartAndEndDates()) {
            CalendarWidgetV2 calendarWidgetV2 = packageSearchPresenter.hotelPartialDatesCalendar;
            if (calendarWidgetV2 != null) {
                calendarWidgetV2.setVisibility(z14 ? 0 : 8);
            }
            packageSearchPresenter.getSearchViewModel().getHotelPartialDateCheckbox().onNext(Boolean.valueOf(z14));
            return;
        }
        if (z14) {
            CheckBox checkBox = packageSearchPresenter.hotelPartialDatesCheckbox;
            if (checkBox != null) {
                checkBox.setChecked(!z14);
            }
            packageSearchPresenter.getSearchViewModel().getErrorNoDatesObservable().onNext(Unit.f159932a);
            return;
        }
        CalendarWidgetV2 calendarWidgetV22 = packageSearchPresenter.hotelPartialDatesCalendar;
        if (calendarWidgetV22 != null) {
            calendarWidgetV22.setVisibility(8);
        }
        packageSearchPresenter.getSearchViewModel().getHotelPartialDateCheckbox().onNext(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDriverAgeInfoAlertDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setTitle((CharSequence) getSearchViewModel().getCarDriverAgeInfoTitle());
        uDSAlertDialogBuilder.setMessage((CharSequence) getSearchViewModel().getCarDriverAgeInfoMessage());
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C10001R.string.close_dialog, new DialogInterface.OnClickListener() { // from class: com.expedia.legacy.search.view.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMultipleRooms(boolean showMultipleRooms) {
        int childCount = getPackageMultiRoomTravelerWidget().getRoomsSelectionContainer().getChildCount();
        getPackageMultiRoomTravelerWidget().getAddRoomLabel().setVisibility((!showMultipleRooms || childCount >= getPackageMultiRoomTravelerWidget().getMaxRooms()) ? 8 : 0);
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getPackageMultiRoomTravelerWidget().getRoomsSelectionContainer().getChildAt(i14);
            if (childAt instanceof BaseMultiRoomPicker) {
                ((BaseMultiRoomPicker) childAt).getRoomCountLabel().setVisibility(showMultipleRooms ? 0 : 8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISuggestionV4Services suggestionServices_delegate$lambda$0(PackageSearchPresenter packageSearchPresenter) {
        return packageSearchPresenter.getSearchViewModel().getSuggestionServices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMultiRooms(PackageSearchParams params) {
        int numberOfRoomsForMultiRoom = params.getNumberOfRoomsForMultiRoom();
        ArrayList arrayList = new ArrayList();
        if (numberOfRoomsForMultiRoom == 0) {
            arrayList.add(new TravelerParams(params.getAdults(), params.getChildren(), C41063f.m123527n(), C41063f.m123527n()));
            numberOfRoomsForMultiRoom = 1;
        } else if (1 <= numberOfRoomsForMultiRoom) {
            int i14 = 1;
            while (true) {
                Integer num = params.getMultiRoomAdults().get(Integer.valueOf(i14));
                int iIntValue = num != null ? num.intValue() : 0;
                List<Integer> listM123527n = params.getMultiRoomChildren().get(Integer.valueOf(i14));
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                arrayList.add(new TravelerParams(iIntValue, listM123527n, C41063f.m123527n(), C41063f.m123527n()));
                if (i14 == numberOfRoomsForMultiRoom) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        List listM123538A = C41064g.m123538A(params.getMultiRoomChildren().values());
        if (!(listM123538A instanceof Collection) || !listM123538A.isEmpty()) {
            Iterator it = listM123538A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Number) it.next()).intValue() < 2) {
                    getPackageMultiRoomTravelerWidget().getInfantSelectionView().getManager().getInfantInSeatObservable().onNext(Boolean.valueOf(true ^ params.getInfantSeatingInLap()));
                    getPackageMultiRoomTravelerWidget().getViewModel().setOldInfantPreferenceInLap(params.getInfantSeatingInLap());
                    break;
                }
            }
        }
        getPackageMultiRoomTravelerWidget().addRooms(numberOfRoomsForMultiRoom, arrayList);
        String flightCabinClass = params.getFlightCabinClass();
        if (flightCabinClass != null) {
            if (!params.getIsFromDeepLink()) {
                getFlightCabinClassWidget().getFlightCabinClassView().getManager().getFlightCabinClassObservable().onNext(FlightServiceClassType.getCabinCodeForFlights(flightCabinClass));
                return;
            }
            C78331a<FlightServiceClassType.CabinCode> flightCabinClassObservable = getFlightCabinClassWidget().getFlightCabinClassView().getManager().getFlightCabinClassObservable();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = flightCabinClass.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            flightCabinClassObservable.onNext(FlightServiceClassType.getCabinCodeForFlights(lowerCase));
        }
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter, com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        if (!Intrinsics.m123810e(PackageMultiRoomTravelerWidget.class.getName(), getCurrentState())) {
            return super.back();
        }
        getPackageMultiRoomTravelerWidget().getShouldSaveChangesWhenClosingWidget().onNext(Boolean.FALSE);
        return true;
    }

    @NotNull
    public final ImageView getCarAgeInfoIcon() {
        ImageView imageView = this.carAgeInfoIcon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m123828w("carAgeInfoIcon");
        return null;
    }

    @NotNull
    public final UDSFormField getCarDriverAge() {
        UDSFormField uDSFormField = this.carDriverAge;
        if (uDSFormField != null) {
            return uDSFormField;
        }
        Intrinsics.m123828w("carDriverAge");
        return null;
    }

    @NotNull
    public final CheckBox getCarDriverAgeCheckbox() {
        CheckBox checkBox = this.carDriverAgeCheckbox;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.m123828w("carDriverAgeCheckbox");
        return null;
    }

    @NotNull
    public final View getCarDriverAgeView() {
        Object value = this.carDriverAgeView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final PackageDeepLinkHandler getDeepLinkHandler() {
        return (PackageDeepLinkHandler) this.deepLinkHandler.getValue();
    }

    @NotNull
    public final ViewStub getFlightCabinClassStub() {
        return (ViewStub) this.flightCabinClassStub.getValue(this, $$delegatedProperties[5]);
    }

    public final FlightCabinClassWidget getFlightCabinClassWidget() {
        return (FlightCabinClassWidget) this.flightCabinClassWidget.getValue();
    }

    public final CalendarWidgetV2 getHotelPartialDatesCalendar() {
        return this.hotelPartialDatesCalendar;
    }

    public final CheckBox getHotelPartialDatesCheckbox() {
        return this.hotelPartialDatesCheckbox;
    }

    @NotNull
    public final TooltipWidget getMTooltipWidget() {
        return (TooltipWidget) this.mTooltipWidget.getValue();
    }

    @NotNull
    public final UDSFormField getMultiRoomSelectionCardTextView() {
        return (UDSFormField) this.multiRoomSelectionCardTextView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ViewStub getMultiRoomTravelerWidgetStub() {
        return (ViewStub) this.multiRoomTravelerWidgetStub.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final Presenter.Transition getMultiRoomWidgetTransition() {
        return this.multiRoomWidgetTransition;
    }

    @NotNull
    public final UDSFormField getOriginCardView() {
        return (UDSFormField) this.originCardView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final PackageMultiRoomTravelerWidget getPackageMultiRoomTravelerWidget() {
        return (PackageMultiRoomTravelerWidget) this.packageMultiRoomTravelerWidget.getValue();
    }

    @NotNull
    public final PackageSearchClickStreamTracking getPackageSearchClickStreamTracking() {
        return (PackageSearchClickStreamTracking) this.packageSearchClickStreamTracking.getValue();
    }

    public final RecentSearchWidgetContainer getRecentSearchWidgetContainer() {
        return (RecentSearchWidgetContainer) this.recentSearchWidgetContainer.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    @NotNull
    public String getSearchBoxLabelText(boolean isOrigin) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(isOrigin ? C16389R.string.packages_enter_origin_hint : C16389R.string.packages_enter_destination_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final LinearLayout getSearchFormContainer() {
        return (LinearLayout) this.searchFormContainer.getValue(this, $$delegatedProperties[7]);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    @NotNull
    public BaseSuggestionAdapter getSearchSuggestionAdapter(boolean isOrigin) {
        return isCurrentTabHC() ? getHotelSuggestionAdapter() : isOrigin ? getOriginSuggestionAdapter() : getDestinationSuggestionAdapter();
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    @NotNull
    public final PackageSearchViewModel getSearchViewModel() {
        return (PackageSearchViewModel) this.searchViewModel.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final ISuggestionV4Services getSuggestionServices() {
        return (ISuggestionV4Services) this.suggestionServices.getValue();
    }

    @NotNull
    public final UDSTabs getTabs() {
        return (UDSTabs) this.tabs.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ViewStub getTravelerMultiRoomCardViewStub() {
        return (ViewStub) this.travelerMultiRoomCardViewStub.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ViewStub getWidgetTravelerAndCabinClassStub() {
        return (ViewStub) this.widgetTravelerAndCabinClassStub.getValue(this, $$delegatedProperties[6]);
    }

    public final void handleDeepLink(@NotNull final PackageSearchParams.Builder packageSearchParamsBuilder) {
        Intrinsics.checkNotNullParameter(packageSearchParamsBuilder, "packageSearchParamsBuilder");
        this.compositeDisposable.mo25118a(getDeepLinkHandler().getOriginDestinationResolverObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageSearchPresenter.handleDeepLink.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                packageSearchParamsBuilder.origin(packageSearchParams.getOrigin());
                packageSearchParamsBuilder.destination(packageSearchParams.getDestination());
                this.getSearchViewModel().handleParamsViaDeepLink(packageSearchParamsBuilder);
            }
        }));
        getDeepLinkHandler().handleNavigationViaDeepLink(packageSearchParamsBuilder.build(), getSearchViewModel().getPosInfoProvider());
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    public void inflate() {
        View viewInflate = View.inflate(getContext(), C16389R.layout.widget_base_packages_search, this);
        Intrinsics.m123812g(viewInflate);
        setupPartialHotelDuration(viewInflate);
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
        getPackageMultiRoomTravelerWidget().onDestroy();
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        getOriginCardView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.search.view.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53144d.showSuggestionState(true);
            }
        });
        addTransition(this.multiRoomWidgetTransition);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    public void requestA11yFocus(boolean isOrigin) {
        (isOrigin ? getOriginCardView() : getDestinationCardView()).sendAccessibilityEvent(128);
    }

    public final void setCarAgeInfoIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.carAgeInfoIcon = imageView;
    }

    public final void setCarDriverAge(@NotNull UDSFormField uDSFormField) {
        Intrinsics.checkNotNullParameter(uDSFormField, "<set-?>");
        this.carDriverAge = uDSFormField;
    }

    public final void setCarDriverAgeCheckbox(@NotNull CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.carDriverAgeCheckbox = checkBox;
    }

    public final void setHotelPartialDatesCalendar(CalendarWidgetV2 calendarWidgetV2) {
        this.hotelPartialDatesCalendar = calendarWidgetV2;
    }

    public final void setHotelPartialDatesCheckbox(CheckBox checkBox) {
        this.hotelPartialDatesCheckbox = checkBox;
    }

    public final void setSearchViewModel(@NotNull PackageSearchViewModel packageSearchViewModel) {
        Intrinsics.checkNotNullParameter(packageSearchViewModel, "<set-?>");
        this.searchViewModel.setValue(this, $$delegatedProperties[10], packageSearchViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchPresenter
    @NotNull
    public BaseSearchViewModel getSearchViewModel() {
        return getSearchViewModel();
    }

    public static /* synthetic */ void getHotelPartialDatesCalendar$annotations() {
    }

    public static /* synthetic */ void getHotelPartialDatesCheckbox$annotations() {
    }

    public static /* synthetic */ void getMultiRoomWidgetTransition$annotations() {
    }

    public static /* synthetic */ void getSearchViewModel$annotations() {
    }
}
