package com.expedia.profile.action.handlers;

import android.content.Intent;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.profile.SDUIDeleteAccountAction;
import com.expedia.bookings.data.sdui.profile.SDUIProfileUri;
import com.expedia.bookings.data.sdui.profile.SDUISignOutAction;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.navigation.SDUIProfileUriIntentFactory;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.ActivityFlowProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AccountDeleteFormActionHandler.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/profile/action/handlers/AccountDeleteFormActionHandler;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "Lcom/expedia/profile/utils/ActivityFlowProvider;", "activityFlowProvider", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userSignOutManager", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "Lxv3/k0;", "mainCoroutineDispatcher", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;", "uriIntentFactory", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "<init>", "(Lcom/expedia/profile/utils/ActivityFlowProvider;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;Lxv3/k0;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "action", "", "handle", "(Lcom/expedia/bookings/data/sdui/SDUIAction;)V", "Lcom/expedia/profile/utils/ActivityFlowProvider;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountDeleteFormActionHandler implements ActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final ActivityFlowProvider activityFlowProvider;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final SDUIProfileUriIntentFactory uriIntentFactory;

    @NotNull
    private final IBaseUserStateManager userSignOutManager;

    /* compiled from: AccountDeleteFormActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.action.handlers.AccountDeleteFormActionHandler$handle$1", m123675f = "AccountDeleteFormActionHandler.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.action.handlers.AccountDeleteFormActionHandler$handle$1 */
    public static final class C175151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C175151(Continuation<? super C175151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountDeleteFormActionHandler.this.new C175151(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<ActivityEvent> flow = AccountDeleteFormActionHandler.this.activityFlowProvider.getFlow();
                ActivityEvent.Finish finish = ActivityEvent.Finish.INSTANCE;
                this.label = 1;
                if (flow.emit(finish, this) == objM68194g) {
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
            return ((C175151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountDeleteFormActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.action.handlers.AccountDeleteFormActionHandler$handle$2", m123675f = "AccountDeleteFormActionHandler.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.action.handlers.AccountDeleteFormActionHandler$handle$2 */
    public static final class C175162 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C175162(Continuation<? super C175162> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountDeleteFormActionHandler.this.new C175162(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityEvent home;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Intent intentCreate = AccountDeleteFormActionHandler.this.uriIntentFactory.create(new SDUIProfileUri(AccountDeleteFormActionHandler.this.endPointProvider.getE3EndpointAsHttpUrl().getUrl()), false);
                if (intentCreate != null) {
                    intentCreate.putExtra("buildNewTask", true);
                    intentCreate.putExtra("shouldPlayAnimation", false);
                    intentCreate.putExtra("isInternalDeepLink", true);
                    home = new ActivityEvent.Home(intentCreate);
                } else {
                    home = ActivityEvent.Finish.INSTANCE;
                }
                InterfaceC5595d0<ActivityEvent> flow = AccountDeleteFormActionHandler.this.activityFlowProvider.getFlow();
                this.label = 1;
                if (flow.emit(home, this) == objM68194g) {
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
            return ((C175162) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AccountDeleteFormActionHandler(@NotNull ActivityFlowProvider activityFlowProvider, @NotNull IBaseUserStateManager userSignOutManager, @NotNull ProfileAnalyticsLogger analyticsLogger, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull CoroutineHelper coroutineHelper, @NotNull SDUIProfileUriIntentFactory uriIntentFactory, @NotNull EndpointProviderInterface endPointProvider) {
        Intrinsics.checkNotNullParameter(activityFlowProvider, "activityFlowProvider");
        Intrinsics.checkNotNullParameter(userSignOutManager, "userSignOutManager");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(uriIntentFactory, "uriIntentFactory");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        this.activityFlowProvider = activityFlowProvider;
        this.userSignOutManager = userSignOutManager;
        this.analyticsLogger = analyticsLogger;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.coroutineHelper = coroutineHelper;
        this.uriIntentFactory = uriIntentFactory;
        this.endPointProvider = endPointProvider;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.ActionHandler
    public void handle(@NotNull SDUIAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof SDUIDeleteAccountAction) {
            this.analyticsLogger.logEvent(((SDUIDeleteAccountAction) action).getAnalytics());
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.mainCoroutineDispatcher, null, 2, null), null, null, new C175151(null), 3, null);
        }
        if (action instanceof SDUISignOutAction) {
            this.analyticsLogger.logEvent(((SDUISignOutAction) action).getAnalytics());
            this.userSignOutManager.signOut("AccountDeleteFormActionHandler SDUISignOutAction");
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.mainCoroutineDispatcher, null, 2, null), null, null, new C175162(null), 3, null);
        }
    }
}
