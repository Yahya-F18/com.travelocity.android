package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.account.AccountService;
import com.expedia.account.data.FacebookLinkResponse;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.authrefresh.AuthRefreshManager;
import com.expedia.bookings.data.ServerError;
import com.expedia.bookings.data.SignInResponse;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.data.user.User;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.server.SignInResponseHandler;
import com.expedia.bookings.services.AccountSignInService;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.offline.events.ConstantsKt;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.Response;

/* compiled from: UserAccountRefresher.kt */
@Metadata(m122959d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b*\u0001*\b\u0007\u0018\u0000 32\u00020\u0001:\u00043456BY\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\u001c\u0010!\u001a\u00020\u001c2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001c0#H\u0016J\b\u0010%\u001a\u00020\u001cH\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(H\u0002J\u001d\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0002J$\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u001f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001c0#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/utils/UserAccountRefresher;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "context", "Landroid/content/Context;", "responseHandler", "Lcom/expedia/bookings/server/SignInResponseHandler;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "accountService", "Lcom/expedia/account/AccountService;", "accountSignInService", "Lcom/expedia/bookings/services/AccountSignInService;", "authRefreshManager", "Lcom/expedia/bookings/authrefresh/AuthRefreshManager;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/server/SignInResponseHandler;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/account/AccountService;Lcom/expedia/bookings/services/AccountSignInService;Lcom/expedia/bookings/authrefresh/AuthRefreshManager;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "userAccountRefreshListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "addUserAccountRefreshListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeUserAccountRefreshListener", "", "fetchAccountInfo", "performAuthRefresh", "refreshStatusCallback", "Lkotlin/Function1;", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "forceAccountRefresh", "onSuccessfulUserAuthentication", "results", "Lcom/expedia/bookings/data/SignInResponse;", "getSignInResponseObserver", "com/expedia/bookings/utils/UserAccountRefresher$getSignInResponseObserver$1", "trackingString", "", "exceptionMessage", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/utils/UserAccountRefresher$getSignInResponseObserver$1;", "isAuthenticationError", "fetchFacebookUserInfo", "isAuthRefresh", "callback", "Companion", ConstantsKt.STATUS, RumPerformanceTrackerConstants.EVENT, "UserObjectEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UserAccountRefresher implements IUserAccountRefresher {

    @NotNull
    private static final String ENTRYPOINT = "ENTRYPOINT";

    @NotNull
    private static final String EVENT = "EVENT";

    @NotNull
    private static final String FB_REFRESH_TRACKING_STRING = "FACEBOOK_REFRESH:NOT_AUTHENTICATED";

    @NotNull
    private static final String IS_AUTH_REFRESH = "IS_AUTH_REFRESH";

    @NotNull
    private static final String NATIVE_REFRESH_TRACKING_STRING = "NATIVE_REFRESH:NOT_AUTHENTICATED";

    @NotNull
    private static final String REASON = "REASON";

    @NotNull
    private static final String STATUS = "STATUS";

    @NotNull
    private final AccountService accountService;

    @NotNull
    private final AccountSignInService accountSignInService;

    @NotNull
    private final AuthRefreshManager authRefreshManager;

    @NotNull
    private final Context context;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final SignInResponseHandler responseHandler;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final CopyOnWriteArrayList<IUserAccountRefreshListener> userAccountRefreshListeners;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: UserAccountRefresher.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/UserAccountRefresher$Companion;", "", "<init>", "()V", UserAccountRefresher.STATUS, "", "EVENT", UserAccountRefresher.REASON, UserAccountRefresher.IS_AUTH_REFRESH, UserAccountRefresher.ENTRYPOINT, "FB_REFRESH_TRACKING_STRING", "NATIVE_REFRESH_TRACKING_STRING", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserAccountRefresher.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/utils/UserAccountRefresher$Event;", "", "<init>", "(Ljava/lang/String;I)V", "FACEBOOK_SIGNIN", "ACCOUNT_INFO_REFRESH", "USER_FETCH_EVENT", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Event {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Event[] $VALUES;
        public static final Event FACEBOOK_SIGNIN = new Event("FACEBOOK_SIGNIN", 0);
        public static final Event ACCOUNT_INFO_REFRESH = new Event("ACCOUNT_INFO_REFRESH", 1);
        public static final Event USER_FETCH_EVENT = new Event("USER_FETCH_EVENT", 2);

        private static final /* synthetic */ Event[] $values() {
            return new Event[]{FACEBOOK_SIGNIN, ACCOUNT_INFO_REFRESH, USER_FETCH_EVENT};
        }

        static {
            Event[] eventArr$values = $values();
            $VALUES = eventArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(eventArr$values);
        }

        private Event(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UserAccountRefresher.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/UserAccountRefresher$Status;", "", "<init>", "(Ljava/lang/String;I)V", "START", "RESPONSEERROR", "RXERROR", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status START = new Status("START", 0);
        public static final Status RESPONSEERROR = new Status("RESPONSEERROR", 1);
        public static final Status RXERROR = new Status("RXERROR", 2);
        public static final Status SUCCESS = new Status(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 3);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{START, RESPONSEERROR, RXERROR, SUCCESS};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(statusArr$values);
        }

        private Status(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    /* compiled from: UserAccountRefresher.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/UserAccountRefresher$UserObjectEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UserObjectEvent implements SystemEvent {

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public UserAccountRefresher(@NotNull Context context, @NotNull SignInResponseHandler responseHandler, @NotNull IUserStateManager userStateManager, @NotNull NonFatalLogger nonFatalLogger, @NotNull AccountService accountService, @NotNull AccountSignInService accountSignInService, @NotNull AuthRefreshManager authRefreshManager, @NotNull SystemEventLogger systemEventLogger, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(accountService, "accountService");
        Intrinsics.checkNotNullParameter(accountSignInService, "accountSignInService");
        Intrinsics.checkNotNullParameter(authRefreshManager, "authRefreshManager");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.context = context;
        this.responseHandler = responseHandler;
        this.userStateManager = userStateManager;
        this.nonFatalLogger = nonFatalLogger;
        this.accountService = accountService;
        this.accountSignInService = accountSignInService;
        this.authRefreshManager = authRefreshManager;
        this.systemEventLogger = systemEventLogger;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.tnLEvaluator = tnLEvaluator;
        this.userAccountRefreshListeners = new CopyOnWriteArrayList<>();
    }

    private final void fetchFacebookUserInfo(final boolean isAuthRefresh, final Function1<? super AuthRefreshStatus, Unit> callback) {
        Log.m40551d("FB: fetchFacebookUserInfo");
        this.accountService.facebookReauth(this.context).subscribe(new AbstractC35179c<FacebookLinkResponse>() { // from class: com.expedia.bookings.utils.UserAccountRefresher.fetchFacebookUserInfo.1
            private final void failure() {
                Log.m40551d("FB: Autologin failed");
                if (isAuthRefresh) {
                    UserAccountRefresher.this.authRefreshManager.refresh(callback);
                    return;
                }
                Iterator it = UserAccountRefresher.this.userAccountRefreshListeners.iterator();
                while (it.hasNext()) {
                    ((IUserAccountRefreshListener) it.next()).onUserAccountRefreshed();
                }
            }

            private final void success() {
                Log.m40551d("FB: Autologin success");
                SystemEventLogger.DefaultImpls.log$default(UserAccountRefresher.this.systemEventLogger, new UserAccountRefresherEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a("EVENT", "FACEBOOK_SIGNIN"), TuplesKt.m122991a(UserAccountRefresher.STATUS, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS), TuplesKt.m122991a(UserAccountRefresher.IS_AUTH_REFRESH, String.valueOf(isAuthRefresh))), null, 4, null);
                if (isAuthRefresh) {
                    UserAccountRefresher.this.authRefreshManager.refresh(callback);
                } else {
                    UserAccountRefresher.this.accountSignInService.signInWithCookies(UserAccountRefresher.this.getSignInResponseObserver(UserAccountRefresher.FB_REFRESH_TRACKING_STRING, "Forced logout on webview refresh"));
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                if (UserAccountRefresher.this.userStateManager.isUserAuthenticated()) {
                    UserAccountRefresher.this.nonFatalLogger.logException(new Throwable("Facebook reauth error: " + e14.getClass().getName() + ": " + e14.getMessage()));
                }
                SystemEventLogger systemEventLogger = UserAccountRefresher.this.systemEventLogger;
                UserAccountRefresherEvent userAccountRefresherEvent = new UserAccountRefresherEvent(null, 1, null);
                Pair pairM122991a = TuplesKt.m122991a("EVENT", "FACEBOOK_SIGNIN");
                Pair pairM122991a2 = TuplesKt.m122991a(UserAccountRefresher.STATUS, "RXERROR");
                Pair pairM122991a3 = TuplesKt.m122991a(UserAccountRefresher.IS_AUTH_REFRESH, String.valueOf(isAuthRefresh));
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                SystemEventLogger.DefaultImpls.log$default(systemEventLogger, userAccountRefresherEvent, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a(UserAccountRefresher.REASON, message)), null, 4, null);
                failure();
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(FacebookLinkResponse facebookLinkResponse) {
                Intrinsics.checkNotNullParameter(facebookLinkResponse, "facebookLinkResponse");
                if (facebookLinkResponse.isSuccess()) {
                    success();
                    return;
                }
                if (UserAccountRefresher.this.userStateManager.isUserAuthenticated()) {
                    UserAccountRefresher.this.nonFatalLogger.logException(new Throwable("Forced logout on facebook refresh"));
                    SystemEventLogger.DefaultImpls.log$default(UserAccountRefresher.this.systemEventLogger, new UserAccountRefresherEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a("EVENT", "FACEBOOK_SIGNIN"), TuplesKt.m122991a(UserAccountRefresher.STATUS, "RESPONSEERROR"), TuplesKt.m122991a(UserAccountRefresher.REASON, facebookLinkResponse.getStatus().name()), TuplesKt.m122991a(UserAccountRefresher.IS_AUTH_REFRESH, String.valueOf(isAuthRefresh))), null, 4, null);
                }
                failure();
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    private final void forceAccountRefresh() {
        Log.m40551d("Refreshing user profile...");
        if (!this.productFlavourFeatureConfig.isVrBrand() && this.accountService.isFacebookSignedIn(this.context) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.REMOVE_AUTOLOGIN_FROM_UL, false, 2, null)) {
            fetchFacebookUserInfo(false, new Function1() { // from class: com.expedia.bookings.utils.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserAccountRefresher.forceAccountRefresh$lambda$0((AuthRefreshStatus) obj);
                }
            });
        } else {
            this.accountSignInService.signInWithCookies(getSignInResponseObserver(NATIVE_REFRESH_TRACKING_STRING, "Forced logout on native refresh"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit forceAccountRefresh$lambda$0(AuthRefreshStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.bookings.utils.UserAccountRefresher$getSignInResponseObserver$1] */
    public final C128911 getSignInResponseObserver(final String trackingString, final String exceptionMessage) {
        return new AbstractC35179c<Response<JSONObject>>() { // from class: com.expedia.bookings.utils.UserAccountRefresher.getSignInResponseObserver.1
            private final void logSignInResponseError() {
                UserAccountRefresher.this.nonFatalLogger.logException(new Throwable(exceptionMessage));
                OmnitureTracking.trackForcedLogout(trackingString);
                UserAccountRefresher.this.systemEventLogger.log(new UserAccountRefresherEvent(SystemEventLogLevel.ERROR), C41077t.m123594n(TuplesKt.m122991a("EVENT", "ACCOUNT_INFO_REFRESH"), TuplesKt.m122991a(UserAccountRefresher.STATUS, "RESPONSEERROR"), TuplesKt.m122991a(UserAccountRefresher.IS_AUTH_REFRESH, String.valueOf(Intrinsics.m123810e(trackingString, UserAccountRefresher.NATIVE_REFRESH_TRACKING_STRING))), TuplesKt.m122991a(UserAccountRefresher.ENTRYPOINT, trackingString)), new Throwable(exceptionMessage));
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                UserAccountRefresherEvent userAccountRefresherEvent = new UserAccountRefresherEvent(SystemEventLogLevel.ERROR);
                boolean zIsUserAuthenticated = UserAccountRefresher.this.userStateManager.isUserAuthenticated();
                UserAccountRefresher.this.systemEventLogger.log(userAccountRefresherEvent, C41077t.m123594n(TuplesKt.m122991a("EVENT", (zIsUserAuthenticated ? Event.ACCOUNT_INFO_REFRESH : Event.USER_FETCH_EVENT).name()), TuplesKt.m122991a(UserAccountRefresher.STATUS, "RXERROR"), TuplesKt.m122991a(UserAccountRefresher.IS_AUTH_REFRESH, String.valueOf(zIsUserAuthenticated)), TuplesKt.m122991a(UserAccountRefresher.ENTRYPOINT, trackingString)), e14);
                Iterator it = UserAccountRefresher.this.userAccountRefreshListeners.iterator();
                while (it.hasNext()) {
                    ((IUserAccountRefreshListener) it.next()).onUserAccountRefreshFailed();
                }
                OmnitureTracking.trackForcedLogout(trackingString);
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Response<JSONObject> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObjectBody = response.body();
                if (jSONObjectBody != null) {
                    SignInResponse signInResponseHandleJson = UserAccountRefresher.this.responseHandler.handleJson(jSONObjectBody);
                    if (signInResponseHandleJson == null) {
                        SystemEventLogger.DefaultImpls.log$default(UserAccountRefresher.this.systemEventLogger, new UserAccountRefresherEvent(SystemEventLogLevel.ERROR), C41077t.m123594n(TuplesKt.m122991a("EVENT", "ACCOUNT_INFO_REFRESH"), TuplesKt.m122991a(UserAccountRefresher.STATUS, "RESPONSEERROR"), TuplesKt.m122991a(UserAccountRefresher.REASON, "SignInResponse parse failure"), TuplesKt.m122991a(UserAccountRefresher.ENTRYPOINT, trackingString)), null, 4, null);
                    } else {
                        if (!signInResponseHandleJson.hasErrors()) {
                            UserAccountRefresher.this.onSuccessfulUserAuthentication(signInResponseHandleJson);
                            Iterator it = UserAccountRefresher.this.userAccountRefreshListeners.iterator();
                            while (it.hasNext()) {
                                ((IUserAccountRefreshListener) it.next()).onUserAccountRefreshed();
                            }
                            return;
                        }
                        if (UserAccountRefresher.this.userStateManager.isUserAuthenticated() && UserAccountRefresher.this.isAuthenticationError(signInResponseHandleJson)) {
                            logSignInResponseError();
                        }
                    }
                    Iterator it4 = UserAccountRefresher.this.userAccountRefreshListeners.iterator();
                    while (it4.hasNext()) {
                        ((IUserAccountRefreshListener) it4.next()).onUserAccountRefreshFailed();
                    }
                } else {
                    SystemEventLogger.DefaultImpls.log$default(UserAccountRefresher.this.systemEventLogger, new UserAccountRefresherEvent(SystemEventLogLevel.ERROR), C41077t.m123594n(TuplesKt.m122991a("EVENT", "ACCOUNT_INFO_REFRESH"), TuplesKt.m122991a(UserAccountRefresher.STATUS, "RESPONSEERROR"), TuplesKt.m122991a(UserAccountRefresher.REASON, "Response body is null"), TuplesKt.m122991a(UserAccountRefresher.ENTRYPOINT, trackingString)), null, 4, null);
                    Iterator it5 = UserAccountRefresher.this.userAccountRefreshListeners.iterator();
                    while (it5.hasNext()) {
                        ((IUserAccountRefreshListener) it5.next()).onUserAccountRefreshFailed();
                    }
                }
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAuthenticationError(SignInResponse results) {
        return results.getErrors().get(0).getErrorCode() == ServerError.ErrorCode.NOT_AUTHENTICATED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccessfulUserAuthentication(SignInResponse results) {
        this.userStateManager.getUserSource().setUser(results.getUser());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User user = results.getUser();
        String tuidString = user != null ? user.getTuidString() : null;
        User user2 = results.getUser();
        String expediaUserId = user2 != null ? user2.getExpediaUserId() : null;
        if (Intrinsics.m123810e(tuidString, "0") || tuidString == null || tuidString.length() == 0) {
            if (tuidString == null) {
                tuidString = "";
            }
            linkedHashMap.put("tuid", tuidString);
        }
        if (Intrinsics.m123810e(expediaUserId, "0") || expediaUserId == null || expediaUserId.length() == 0) {
            if (expediaUserId == null) {
                expediaUserId = "";
            }
            linkedHashMap.put("expUserId", expediaUserId);
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new UserObjectEvent(), linkedHashMap, null, 4, null);
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefresher
    public void addUserAccountRefreshListener(@NotNull IUserAccountRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.userAccountRefreshListeners.add(listener);
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefresher
    public void fetchAccountInfo() {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new UserAccountRefresherEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a("EVENT", "ACCOUNT_INFO_REFRESH"), TuplesKt.m122991a(STATUS, "START")), null, 4, null);
        forceAccountRefresh();
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefresher
    public void performAuthRefresh(@NotNull Function1<? super AuthRefreshStatus, Unit> refreshStatusCallback) {
        Intrinsics.checkNotNullParameter(refreshStatusCallback, "refreshStatusCallback");
        if (this.productFlavourFeatureConfig.isVrBrand() || !this.accountService.isFacebookSignedIn(this.context)) {
            this.authRefreshManager.refresh(refreshStatusCallback);
        } else {
            fetchFacebookUserInfo(true, refreshStatusCallback);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefresher
    public boolean removeUserAccountRefreshListener(@NotNull IUserAccountRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.userAccountRefreshListeners.remove(listener);
    }
}
