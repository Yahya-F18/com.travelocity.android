package com.expedia.bookings.account;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SyncResult;
import android.os.Bundle;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.SignInResponse;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.server.SignInResponseHandler;
import com.expedia.bookings.services.AccountSignInService;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.offline.events.ConstantsKt;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.Response;

/* compiled from: AccountSyncAdapter.kt */
@Metadata(m122959d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006*\u0001\u001d\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001f !B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\r\u0010\u001c\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/account/AccountSyncAdapter;", "Landroid/content/AbstractThreadedSyncAdapter;", "context", "Landroid/content/Context;", "signInService", "Lcom/expedia/bookings/services/AccountSignInService;", "responseHandler", "Lcom/expedia/bookings/server/SignInResponseHandler;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "logger", "Lcom/expedia/bookings/services/NonFatalLogger;", "eventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/services/AccountSignInService;Lcom/expedia/bookings/server/SignInResponseHandler;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "onPerformSync", "", ClickstreamConstants.ACCOUNT_CATEGORY, "Landroid/accounts/Account;", "extras", "Landroid/os/Bundle;", "authority", "", "provider", "Landroid/content/ContentProviderClient;", "syncResult", "Landroid/content/SyncResult;", "getSignInResponseObserver", "com/expedia/bookings/account/AccountSyncAdapter$getSignInResponseObserver$1", "()Lcom/expedia/bookings/account/AccountSyncAdapter$getSignInResponseObserver$1;", "Companion", ConstantsKt.STATUS, "SyncAdapterSystemEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccountSyncAdapter extends AbstractThreadedSyncAdapter {

    @NotNull
    private static final String REASON = "REASON";

    @NotNull
    private static final String STATUS = "STATUS";

    @NotNull
    private final SystemEventLogger eventLogger;

    @NotNull
    private final NonFatalLogger logger;

    @NotNull
    private final SignInResponseHandler responseHandler;

    @NotNull
    private final AccountSignInService signInService;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AccountSyncAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/account/AccountSyncAdapter$Companion;", "", "<init>", "()V", AccountSyncAdapter.STATUS, "", AccountSyncAdapter.REASON, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AccountSyncAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/account/AccountSyncAdapter$Status;", "", "<init>", "(Ljava/lang/String;I)V", "RESPONSEERROR", "RXERROR", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status RESPONSEERROR = new Status("RESPONSEERROR", 0);
        public static final Status RXERROR = new Status("RXERROR", 1);
        public static final Status SUCCESS = new Status(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{RESPONSEERROR, RXERROR, SUCCESS};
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

    /* compiled from: AccountSyncAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/account/AccountSyncAdapter$SyncAdapterSystemEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SyncAdapterSystemEvent implements SystemEvent {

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSyncAdapter(@NotNull Context context, @NotNull AccountSignInService signInService, @NotNull SignInResponseHandler responseHandler, @NotNull IUserStateManager userStateManager, @NotNull NonFatalLogger logger, @NotNull SystemEventLogger eventLogger) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signInService, "signInService");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.signInService = signInService;
        this.responseHandler = responseHandler;
        this.userStateManager = userStateManager;
        this.logger = logger;
        this.eventLogger = eventLogger;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.bookings.account.AccountSyncAdapter$getSignInResponseObserver$1] */
    private final C98711 getSignInResponseObserver() {
        return new AbstractC35179c<Response<JSONObject>>() { // from class: com.expedia.bookings.account.AccountSyncAdapter.getSignInResponseObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                AccountSyncAdapter.this.logger.log("Services.signIn has failed in onPerformSync. No data will be updated.");
                SystemEventLogger systemEventLogger = AccountSyncAdapter.this.eventLogger;
                SyncAdapterSystemEvent syncAdapterSystemEvent = new SyncAdapterSystemEvent();
                Pair pairM122991a = TuplesKt.m122991a(AccountSyncAdapter.STATUS, "RXERROR");
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                SystemEventLogger.DefaultImpls.log$default(systemEventLogger, syncAdapterSystemEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a(AccountSyncAdapter.REASON, message)), null, 4, null);
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Response<JSONObject> response) {
                SignInResponse signInResponseHandleJson;
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObjectBody = response.body();
                if (jSONObjectBody == null || !response.isSuccessful() || (signInResponseHandleJson = AccountSyncAdapter.this.responseHandler.handleJson(jSONObjectBody)) == null || signInResponseHandleJson.hasErrors()) {
                    AccountSyncAdapter.this.logger.log("Services.signIn has failed in onPerformSync. No data will be updated.");
                    SystemEventLogger.DefaultImpls.log$default(AccountSyncAdapter.this.eventLogger, new SyncAdapterSystemEvent(), C41076s.m123584f(TuplesKt.m122991a(AccountSyncAdapter.STATUS, "RESPONSEERROR")), null, 4, null);
                } else {
                    AccountSyncAdapter.this.userStateManager.getUserSource().setUser(signInResponseHandleJson.getUser());
                    AccountSyncAdapter.this.logger.log("AccountSyncAdapter.onPerformSync has completed successfully, updating the User object in Db.");
                    SystemEventLogger.DefaultImpls.log$default(AccountSyncAdapter.this.eventLogger, new SyncAdapterSystemEvent(), C41076s.m123584f(TuplesKt.m122991a(AccountSyncAdapter.STATUS, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS)), null, 4, null);
                }
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @Override // android.content.AbstractThreadedSyncAdapter
    public void onPerformSync(@NotNull Account account, @NotNull Bundle extras, @NotNull String authority, @NotNull ContentProviderClient provider, @NotNull SyncResult syncResult) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(syncResult, "syncResult");
        if (this.userStateManager.isUserAuthenticated()) {
            this.signInService.signInWithCookies(getSignInResponseObserver());
        }
    }
}
