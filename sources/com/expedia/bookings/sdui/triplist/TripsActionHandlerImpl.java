package com.expedia.bookings.sdui.triplist;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.C4044y0;
import androidx.fragment.app.Fragment;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.TripsFormInputValue;
import com.expedia.bookings.sdui.TripsHomeFragment;
import com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment;
import com.expedia.bookings.sdui.bottomSheet.TripsComposableDrawerFragment;
import com.expedia.bookings.sdui.factory.SDUIUriIntentFactory;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.trips.legacy.AbstractLegacyTripsFragment;
import com.expedia.trips.template.TripsTemplateViewFragment;
import i33.C33582f;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C33745n0;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p397l3.C42822e;
import vt3.C78332b;

/* compiled from: TripsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 \u0080\u00012\u00020\u0001:\u0004\u0080\u0001\u0081\u0001B\u0095\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020'*\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u0010.J\u0013\u00102\u001a\u000201*\u000200H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00106\u001a\n 5*\u0004\u0018\u00010404*\u000201H\u0002¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\u000200*\u000204H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020'2\u0006\u0010;\u001a\u00020:2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010=J%\u0010@\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0004\u0012\u00020'0>2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010F\u001a\u00020'2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020'2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bH\u0010GJ\u0013\u0010K\u001a\u00020J*\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ)\u0010P\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0O2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020I0MH\u0002¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\u00020J2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020I0MH\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020'2\u0006\u0010;\u001a\u00020T2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020J2\u0006\u0010;\u001a\u00020TH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020JH\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020JH\u0002¢\u0006\u0004\b[\u0010ZJ\u000f\u0010\\\u001a\u00020JH\u0002¢\u0006\u0004\b\\\u0010ZJ\u001f\u0010]\u001a\u00020'2\u0006\u0010;\u001a\u00020T2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\b]\u0010VJ\u001f\u0010_\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\u0006\u0010^\u001a\u00020IH\u0002¢\u0006\u0004\b_\u0010`J3\u0010e\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\u0006\u0010;\u001a\u00020a2\b\u0010c\u001a\u0004\u0018\u00010b2\b\u0010d\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bh\u0010iJ'\u0010k\u001a\u00020'2\u0006\u0010;\u001a\u00020a2\u0006\u0010j\u001a\u00020,2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bk\u0010lJ\u0015\u0010m\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010pR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010qR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010rR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010sR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010tR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010uR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010vR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010wR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010xR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010yR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010zR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010{R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010|R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010}R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010~R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u007f¨\u0006\u0082\u0001"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsActionHandlerImpl;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "router", "Lcom/expedia/bookings/sdui/triplist/TripsObserverEvent;", "observerEvent", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "tripsClickStreamTracking", "Lcom/expedia/bookings/sdui/factory/SDUIUriIntentFactory;", "uriIntentFactory", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "formInputHolder", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "navEventProducer", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "referFriendHelper", "Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "referAFriendTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "offlineNetworkUtil", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/androidcommon/utils/ClipboardManager;", "clipboardManager", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;Lcom/expedia/bookings/sdui/triplist/TripsObserverEvent;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;Lcom/expedia/bookings/sdui/factory/SDUIUriIntentFactory;Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/raf/ReferFriendHelper;Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/offline/util/OfflineNetworkUtil;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/ClipboardManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "", "fireClickstreamAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)V", "Landroid/view/View;", "view", "Li7/p;", "safeHandleNavController", "(Landroid/view/View;)Li7/p;", "safeFindNavController", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "", "toTimeDateLong", "(Lcom/expedia/bookings/data/sdui/SDUIDate;)J", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "toLocalDate", "(J)Ljava/time/LocalDate;", "toSDUIDate", "(Ljava/time/LocalDate;)Lcom/expedia/bookings/data/sdui/SDUIDate;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenChangeDatesDatePickerAction;", "action", "showCalendar", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenChangeDatesDatePickerAction;Landroid/view/View;)V", "Lkotlin/Function1;", "", "changeItemDatesClickListener", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenChangeDatesDatePickerAction;)Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CancelUrlParams.intent, "launchUriIntent", "(Landroid/content/Context;Landroid/content/Intent;)V", "launchExternalIntent", "", "", "hasHttpStart", "(Ljava/lang/String;)Z", "", "inputs", "", "getFormFieldInputs", "(Ljava/util/List;)Ljava/util/Map;", "hasValidationErrorOnAction", "(Ljava/util/List;)Z", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$UILink;", "handleUILinkNavigation", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$UILink;Landroid/content/Context;)V", "shouldHandleCreateConversationNavigation", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$UILink;)Z", "isEnhancedInboxEnabled", "()Z", "isInboxTnlEnabled", "isEnhancedTnlInboxEnabled", "handleCreateConversationNavigation", GrowthMobileProviderImpl.MESSAGE, "showSnackbarToast", "(Landroid/view/View;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "enabledForOfflineView", "onClick", "(Landroid/view/View;Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/Boolean;)V", "Landroidx/fragment/app/Fragment;", "safeFindFragment", "(Landroid/view/View;)Landroidx/fragment/app/Fragment;", "navController", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Li7/p;Landroid/content/Context;)V", "showOfflineDialog", "(Landroid/view/View;)V", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "Lcom/expedia/bookings/sdui/triplist/TripsObserverEvent;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "Lcom/expedia/bookings/sdui/factory/SDUIUriIntentFactory;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/androidcommon/utils/ClipboardManager;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Companion", "TripsActionHandlerEvent", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsActionHandlerImpl implements TripsActionHandler {

    @NotNull
    public static final String CHECKIN_CHECKOUT_INSTRUCTIONS_SELECTED = "checkin_checkout_instructions.selected";

    @NotNull
    public static final String RAF_TRIPS_LIST_PAGE_LOCATION = "TL";

    @NotNull
    public static final String RECOMMENDATIONS_MODULE_SELECTED = "recommendations_module.selected";

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final CalendarTracking calendarTracking;

    @NotNull
    private final ClipboardManager clipboardManager;

    @NotNull
    private final TripsFormInputHolder formInputHolder;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final TripsObserverEvent observerEvent;

    @NotNull
    private final OfflineNetworkUtil offlineNetworkUtil;

    @NotNull
    private final ReferAFriendTracking referAFriendTracking;

    @NotNull
    private final ReferFriendHelper referFriendHelper;

    @NotNull
    private final TripsRouter router;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripsClickStreamTracking tripsClickStreamTracking;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final SDUIUriIntentFactory uriIntentFactory;
    public static final int $stable = 8;

    /* compiled from: TripsActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsActionHandlerImpl$TripsActionHandlerEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TripsActionHandlerEvent implements SystemEvent {

        @NotNull
        public static final TripsActionHandlerEvent INSTANCE = new TripsActionHandlerEvent();

        @NotNull
        private static final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        private TripsActionHandlerEvent() {
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public TripsActionHandlerImpl(@NotNull TripsRouter router, @NotNull TripsObserverEvent observerEvent, @NotNull AnalyticsLogger analyticsLogger, @NotNull TripsClickStreamTracking tripsClickStreamTracking, @NotNull SDUIUriIntentFactory uriIntentFactory, @NotNull TripsFormInputHolder formInputHolder, @NotNull TripsNavigationEventProducer navEventProducer, @NotNull CalendarTracking calendarTracking, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull SystemEventLogger systemEventLogger, @NotNull ReferFriendHelper referFriendHelper, @NotNull ReferAFriendTracking referAFriendTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull OfflineNetworkUtil offlineNetworkUtil, @NotNull INavUtilsWrapper navUtils, @NotNull ClipboardManager clipboardManager, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(observerEvent, "observerEvent");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(tripsClickStreamTracking, "tripsClickStreamTracking");
        Intrinsics.checkNotNullParameter(uriIntentFactory, "uriIntentFactory");
        Intrinsics.checkNotNullParameter(formInputHolder, "formInputHolder");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(referFriendHelper, "referFriendHelper");
        Intrinsics.checkNotNullParameter(referAFriendTracking, "referAFriendTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(offlineNetworkUtil, "offlineNetworkUtil");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.router = router;
        this.observerEvent = observerEvent;
        this.analyticsLogger = analyticsLogger;
        this.tripsClickStreamTracking = tripsClickStreamTracking;
        this.uriIntentFactory = uriIntentFactory;
        this.formInputHolder = formInputHolder;
        this.navEventProducer = navEventProducer;
        this.calendarTracking = calendarTracking;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.systemEventLogger = systemEventLogger;
        this.referFriendHelper = referFriendHelper;
        this.referAFriendTracking = referAFriendTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.offlineNetworkUtil = offlineNetworkUtil;
        this.navUtils = navUtils;
        this.clipboardManager = clipboardManager;
        this.stringSource = stringSource;
    }

    private final Function1<Object, Unit> changeItemDatesClickListener(final TripsAction.OpenChangeDatesDatePickerAction action) {
        return new Function1() { // from class: com.expedia.bookings.sdui.triplist.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsActionHandlerImpl.changeItemDatesClickListener$lambda$11(this.f49073d, action, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit changeItemDatesClickListener$lambda$11(TripsActionHandlerImpl tripsActionHandlerImpl, TripsAction.OpenChangeDatesDatePickerAction openChangeDatesDatePickerAction, Object obj) {
        SDUIDate sDUIDate;
        LocalDate localDate;
        LocalDate localDate2;
        SDUIDate sDUIDate2 = null;
        C42822e c42822e = obj instanceof C42822e ? (C42822e) obj : null;
        if (c42822e != null && ((Long) c42822e.f170659a) != null) {
            Long l14 = (Long) c42822e.f170659a;
            if (l14 != null && (localDate2 = tripsActionHandlerImpl.toLocalDate(l14.longValue())) != null) {
                sDUIDate2 = tripsActionHandlerImpl.toSDUIDate(localDate2);
            }
            Intrinsics.m123812g(sDUIDate2);
            Long l15 = (Long) c42822e.f170660b;
            if (l15 == null || (localDate = tripsActionHandlerImpl.toLocalDate(l15.longValue())) == null || (sDUIDate = tripsActionHandlerImpl.toSDUIDate(localDate)) == null) {
                F f14 = c42822e.f170659a;
                Intrinsics.m123812g(f14);
                LocalDate localDatePlusDays = tripsActionHandlerImpl.toLocalDate(((Number) f14).longValue()).plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                sDUIDate = tripsActionHandlerImpl.toSDUIDate(localDatePlusDays);
            }
            tripsActionHandlerImpl.observerEvent.emit(new TripsAction.ChangeItemDatesAction(openChangeDatesDatePickerAction.getAction().getItem().getItemId(), openChangeDatesDatePickerAction.getAction().getItem().getViewId(), openChangeDatesDatePickerAction.getAction().getItem().getFilter(), openChangeDatesDatePickerAction.getAction().getTripEntity(), new SDUIDateRange(sDUIDate2, sDUIDate)));
        }
        return Unit.f159932a;
    }

    private final void fireClickstreamAnalytics(SDUIClickstreamAnalytics sDUIClickstreamAnalytics) {
        if (sDUIClickstreamAnalytics != null) {
            String eventName = sDUIClickstreamAnalytics.getEvent().getEventName();
            if (Intrinsics.m123810e(eventName, RECOMMENDATIONS_MODULE_SELECTED)) {
                this.tripsClickStreamTracking.trackTripsRecommendationModuleSelected(sDUIClickstreamAnalytics);
            } else if (Intrinsics.m123810e(eventName, CHECKIN_CHECKOUT_INSTRUCTIONS_SELECTED)) {
                this.tripsClickStreamTracking.trackTripsCheckinCheckOutInstructionsSelected(sDUIClickstreamAnalytics);
            }
        }
    }

    private final Map<String, String> getFormFieldInputs(List<String> inputs) {
        String value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = inputs;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (String str : list) {
            TripsFormInputValue input = this.formInputHolder.getInput(str);
            if (input == null || (value = input.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put(str, value);
            arrayList.add(Unit.f159932a);
        }
        return linkedHashMap;
    }

    private final void handleCreateConversationNavigation(TripsAction.UILink action, Context context) throws Exception {
        String strF1 = StringsKt.m130324f1(action.getUri().getValue(), '/', "");
        if (StringsKt.m130339n0(strF1) || C41404j.m130396m(strF1) == null) {
            throw new Exception("missing itinerary number");
        }
        this.navUtils.goToCommunicationCenterScreenFullTakeOver(context, strF1, null, null);
    }

    private final void handleUILinkNavigation(TripsAction.UILink action, Context context) {
        Intent intentCreate = this.uriIntentFactory.create(action.getUri(), context, action.getOpenExternally());
        if (action.getOpenExternally()) {
            launchExternalIntent(context, intentCreate);
        } else {
            launchUriIntent(context, intentCreate);
        }
    }

    private final boolean hasHttpStart(String str) {
        return C41405k.m130413P(str, "http://", false, 2, null) || C41405k.m130413P(str, Constants.HTTPS_PREFIX, false, 2, null);
    }

    private final boolean hasValidationErrorOnAction(List<String> inputs) {
        C78332b<String> listener;
        Iterator<T> it = inputs.iterator();
        while (it.hasNext()) {
            TripsFormInputValue input = this.formInputHolder.getInput((String) it.next());
            if (input != null) {
                String strMo99712a = C33582f.m99718c().mo99712a(input.getValue(), input.getValidations());
                if (input.getHasError()) {
                    if (strMo99712a.length() > 0 && (listener = input.getListener()) != null) {
                        listener.onNext(strMo99712a);
                    }
                    return true;
                }
                if (strMo99712a.length() > 0) {
                    C78332b<String> listener2 = input.getListener();
                    if (listener2 != null) {
                        listener2.onNext(strMo99712a);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isEnhancedInboxEnabled() {
        return isInboxTnlEnabled() && isEnhancedTnlInboxEnabled();
    }

    private final boolean isEnhancedTnlInboxEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS, true) || this.tnLEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS_HCOM, true);
    }

    private final boolean isInboxTnlEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_BEX, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_HCOM, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_VRBO, false, 2, null);
    }

    private final void launchExternalIntent(Context context, Intent intent) {
        String dataString;
        if (!Intrinsics.m123810e(intent.getAction(), "android.intent.action.VIEW") || intent.getData() == null || (dataString = intent.getDataString()) == null || !hasHttpStart(dataString)) {
            return;
        }
        context.startActivity(intent);
    }

    private final void launchUriIntent(Context context, Intent intent) {
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            intent.putExtra(Constants.SHOW_CLOSE_BUTTON, true);
            intent.putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, true);
            context.startActivity(intent);
        }
    }

    private final C33747p safeFindNavController(View view) {
        try {
            return C33745n0.m100229a(view);
        } catch (IllegalStateException e14) {
            this.systemEventLogger.log(TripsActionHandlerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("project", "EGTrips"), TuplesKt.m122991a("Issue", "Cannot find controller")), e14);
            return null;
        }
    }

    private final C33747p safeHandleNavController(View view) {
        C33747p c33747pSafeFindNavController = safeFindNavController(view);
        if (c33747pSafeFindNavController != null) {
            return c33747pSafeFindNavController;
        }
        Fragment fragmentSafeFindFragment = safeFindFragment(view);
        if (fragmentSafeFindFragment instanceof TripsTemplateViewFragment) {
            ((TripsTemplateViewFragment) fragmentSafeFindFragment).handleNavigationError();
        } else if (fragmentSafeFindFragment instanceof TripsComposableDrawerFragment) {
            ((TripsComposableDrawerFragment) fragmentSafeFindFragment).handleError();
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, TripsActionHandlerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("project", "EGTrips"), TuplesKt.m122991a("FragmentId", String.valueOf(fragmentSafeFindFragment != null ? Integer.valueOf(fragmentSafeFindFragment.getId()) : null)), TuplesKt.m122991a("FragmentIsDetached", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isDetached()) : null)), TuplesKt.m122991a("FragmentIsVisible", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isVisible()) : null)), TuplesKt.m122991a("FragmentIsAdded", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isAdded()) : null)), TuplesKt.m122991a("FragmentIsDetached", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isDetached()) : null)), TuplesKt.m122991a("FragmentIsHidden", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isHidden()) : null)), TuplesKt.m122991a("FragmentIsRemoving", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isRemoving()) : null)), TuplesKt.m122991a("FragmentIsInLayout", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isInLayout()) : null)), TuplesKt.m122991a("FragmentIsResumed", String.valueOf(fragmentSafeFindFragment != null ? Boolean.valueOf(fragmentSafeFindFragment.isResumed()) : null)), TuplesKt.m122991a("ViewIsAttachedToWindow", String.valueOf(view.isAttachedToWindow())), TuplesKt.m122991a("ViewIsActivated", String.valueOf(view.isActivated())), TuplesKt.m122991a("ViewIsEnabled", String.valueOf(view.isEnabled())), TuplesKt.m122991a("ViewIsInLayout", String.valueOf(view.isInLayout())), TuplesKt.m122991a("ViewIsFocused", String.valueOf(view.isFocused()))), null, 4, null);
        return null;
    }

    private final boolean shouldHandleCreateConversationNavigation(TripsAction.UILink action) {
        return StringsKt.m130301U(action.getUri().getValue(), "inbox/create-chats", false, 2, null) && isEnhancedInboxEnabled();
    }

    private final void showCalendar(TripsAction.OpenChangeDatesDatePickerAction action, View view) {
        SDUIDate end;
        SDUIDate start;
        UDSDatePickerFactory uDSDatePickerFactory = this.udsDatePickerFactory;
        SDUIDateRange itemDates = action.getAttributes().getItemDates();
        Long lValueOf = null;
        Long lValueOf2 = (itemDates == null || (start = itemDates.getStart()) == null) ? null : Long.valueOf(toTimeDateLong(start));
        SDUIDateRange itemDates2 = action.getAttributes().getItemDates();
        if (itemDates2 != null && (end = itemDates2.getEnd()) != null) {
            lValueOf = Long.valueOf(toTimeDateLong(end));
        }
        UDSDatePicker uDSDatePickerCreate$default = UDSDatePickerFactory.DefaultImpls.create$default(uDSDatePickerFactory, lValueOf2, lValueOf, action.getAttributes().getButtonText(), new CalendarRules(action.getAttributes().getMaxDateRange(), action.getAttributes().getDaysBookableInAdvance(), action.getAttributes().getMinDateRange() == 0, false, false, null, 32, null), null, this.calendarTracking, 0, 0, changeItemDatesClickListener(action), 192, null);
        this.router.closeBottomMenuIfOpen(C33745n0.m100229a(view));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        uDSDatePickerCreate$default.show(ContextExtensionsKt.getParentActivity(context).getSupportFragmentManager(), Constants.TAG_CALENDAR_DIALOG);
    }

    private final void showSnackbarToast(View view, String message) {
        Fragment fragmentSafeFindFragment = safeFindFragment(view);
        if (fragmentSafeFindFragment instanceof AbstractLegacyTripsFragment) {
            ((AbstractLegacyTripsFragment) fragmentSafeFindFragment).showSnackbar(new SnackbarViewModel(message, null, 0, null, null, null, 62, null));
        }
    }

    private final LocalDate toLocalDate(long j14) {
        return Instant.ofEpochMilli(j14).atZone(ZoneId.ofOffset("UTC", ZoneOffset.UTC)).toLocalDate();
    }

    private final SDUIDate toSDUIDate(LocalDate localDate) {
        return new SDUIDate(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear());
    }

    private final long toTimeDateLong(SDUIDate sDUIDate) {
        return LocalDate.of(sDUIDate.getYear(), sDUIDate.getMonth(), sDUIDate.getDay()).atStartOfDay(ZoneId.ofOffset("UTC", ZoneOffset.UTC)).toInstant().toEpochMilli();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsActionHandler
    public void navigate(@NotNull TripsAction action, @NotNull C33747p navController, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(context, "context");
        if (action instanceof TripsAction.UILink) {
            TripsAction.UILink uILink = (TripsAction.UILink) action;
            if (shouldHandleCreateConversationNavigation(uILink)) {
                try {
                    handleCreateConversationNavigation((TripsAction.UILink) action, context);
                } catch (Exception unused) {
                    handleUILinkNavigation(uILink, context);
                }
            } else {
                handleUILinkNavigation(uILink, context);
            }
            this.router.closeBottomMenuIfOpen(navController);
            return;
        }
        if (action instanceof TripsAction.RafBannerAction) {
            this.referFriendHelper.goToReferFriendActivityTripsList(context, "TL");
            this.referAFriendTracking.onClickRafBannerTripList();
            return;
        }
        if (!(action instanceof TripsAction.TripsViewAction)) {
            this.router.navigate(action, navController, context, true);
            return;
        }
        TripsAction.TripsViewAction tripsViewAction = (TripsAction.TripsViewAction) action;
        if (tripsViewAction.getArgs() instanceof TripsViewArgs.SearchBookingResult) {
            TripsViewArgs args = tripsViewAction.getArgs();
            Intrinsics.m123813h(args, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.SearchBookingResult");
            TripsViewArgs.SearchBookingResult searchBookingResult = (TripsViewArgs.SearchBookingResult) args;
            if (hasValidationErrorOnAction(searchBookingResult.getInputIds())) {
                return;
            } else {
                searchBookingResult.setSearchInput(getFormFieldInputs(searchBookingResult.getInputIds()));
            }
        } else if (tripsViewAction.getArgs() instanceof TripsViewArgs.FindItinNumberResult) {
            TripsViewArgs args2 = tripsViewAction.getArgs();
            Intrinsics.m123813h(args2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.FindItinNumberResult");
            TripsViewArgs.FindItinNumberResult findItinNumberResult = (TripsViewArgs.FindItinNumberResult) args2;
            if (hasValidationErrorOnAction(findItinNumberResult.getInputIds())) {
                return;
            } else {
                findItinNumberResult.setInputs(getFormFieldInputs(findItinNumberResult.getInputIds()));
            }
        }
        if (!tripsViewAction.getOpenModalContainer()) {
            this.router.navigate(action, navController, context, true);
        } else {
            this.navEventProducer.navigate(action);
            this.observerEvent.emit(action);
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsActionHandler
    public void onClick(@NotNull View view, @NotNull TripsAction action, SDUIAnalytics analytics, Boolean enabledForOfflineView) {
        SDUIAnalytics impressionTracking;
        String primary;
        C33747p c33747pSafeHandleNavController;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        Fragment fragmentSafeFindFragment = safeFindFragment(view);
        if (this.offlineNetworkUtil.isOfflineDialogEnabled(enabledForOfflineView, fragmentSafeFindFragment instanceof TripsHomeFragment, (fragmentSafeFindFragment instanceof AbstractLegacyTripsFragment) || (fragmentSafeFindFragment instanceof TripsBottomSheetFragment))) {
            showOfflineDialog(view);
            return;
        }
        if (analytics != null && (!(action instanceof TripsAction.TripsInviteAction) || !hasValidationErrorOnAction(((TripsAction.TripsInviteAction) action).getInputs()))) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, analytics, null, 2, null);
        }
        fireClickstreamAnalytics(analytics != null ? analytics.getClickstreamAnalytics() : null);
        if (this.observerEvent.isObserveEvent(action)) {
            if (((action instanceof TripsAction.PriceAlertAction) || (action instanceof TripsAction.TripsAddToWalletAction) || (action instanceof TripsAction.TripsAddToCalendarAction) || (action instanceof TripsAction.TripsOpenInviteTripItemDrawerAction)) && (c33747pSafeHandleNavController = safeHandleNavController(view)) != null) {
                this.router.closeBottomMenuIfOpen(c33747pSafeHandleNavController);
            }
            this.observerEvent.emit(action);
            return;
        }
        if (action instanceof TripsAction.OpenChangeDatesDatePickerAction) {
            showCalendar((TripsAction.OpenChangeDatesDatePickerAction) action, view);
            return;
        }
        if (!(action instanceof TripsAction.CopyToClipboardAction)) {
            C33747p c33747pSafeHandleNavController2 = safeHandleNavController(view);
            if (c33747pSafeHandleNavController2 != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                navigate(action, c33747pSafeHandleNavController2, context);
                return;
            }
            return;
        }
        TripsAction.CopyToClipboardAction copyToClipboardAction = (TripsAction.CopyToClipboardAction) action;
        this.clipboardManager.setText(copyToClipboardAction.getValue());
        SDUIToast.SDUIInfoToast toast = copyToClipboardAction.getToast();
        if (toast == null || (primary = toast.getPrimary()) == null) {
            showSnackbarToast(view, this.stringSource.fetch(C10001R.string.toast_copied_to_clipboard));
        } else {
            showSnackbarToast(view, primary);
        }
        SDUIToast.SDUIInfoToast toast2 = copyToClipboardAction.getToast();
        if (toast2 == null || (impressionTracking = toast2.getImpressionTracking()) == null) {
            return;
        }
        this.analyticsLogger.logImpression(impressionTracking);
    }

    public final Fragment safeFindFragment(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            return C4044y0.m18525a(view);
        } catch (IllegalStateException e14) {
            this.systemEventLogger.log(TripsActionHandlerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("project", "EGTrips"), TuplesKt.m122991a("Issue", "Cannot find fragment")), e14);
            return null;
        }
    }

    public final void showOfflineDialog(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragmentSafeFindFragment = safeFindFragment(view);
        if (fragmentSafeFindFragment instanceof TripsHomeFragment) {
            ((TripsHomeFragment) fragmentSafeFindFragment).setupOfflineDialog();
        } else if (fragmentSafeFindFragment instanceof AbstractLegacyTripsFragment) {
            ((AbstractLegacyTripsFragment) fragmentSafeFindFragment).setupOfflineDialog();
        } else if (fragmentSafeFindFragment instanceof TripsBottomSheetFragment) {
            ((TripsBottomSheetFragment) fragmentSafeFindFragment).setupOfflineDialog();
        }
    }
}
