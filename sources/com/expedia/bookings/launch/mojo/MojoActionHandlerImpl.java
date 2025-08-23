package com.expedia.bookings.launch.mojo;

import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.mojo.MojoRemoteDataSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Action;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.NavigateAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.WebAddress;
import com.p063eg.clickstream.Tracker;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoActionHandler.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0096@¢\u0006\u0002\u0010\u0011J,\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002J2\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0082@¢\u0006\u0002\u0010\u0017J2\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0082@¢\u0006\u0002\u0010\u001aJ2\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0082@¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0082@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/launch/mojo/MojoActionHandlerImpl;", "Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "clickstreamTracker", "Lcom/eg/clickstream/Tracker;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "mojoRemoteDataSource", "Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;", "<init>", "(Lcom/eg/clickstream/Tracker;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;)V", "handleMojoAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/MojoAction;", "handleAction", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "(Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleNavigateAction", "mojoAction", "Lcom/expediagroup/ui/platform/mojo/protocol/model/NavigateAction;", "handleTrackingAction", "Lcom/expediagroup/ui/platform/mojo/protocol/model/UisPrimeTrackingAction;", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/UisPrimeTrackingAction;Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleLocalStateUpdateAction", "Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStateUpdateAction;", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStateUpdateAction;Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/TrackingAction;", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TrackingAction;Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleGraphQLAction", "Lcom/expediagroup/ui/platform/mojo/protocol/model/GraphQLAction;", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/GraphQLAction;Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class MojoActionHandlerImpl implements MojoActionHandler {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickstreamTracker;

    @NotNull
    private final MojoRemoteDataSource mojoRemoteDataSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: MojoActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.mojo.MojoActionHandlerImpl", m123675f = "MojoActionHandler.kt", m123676l = {140, 143, 145, 148}, m123677m = "handleGraphQLAction")
    /* renamed from: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl$handleGraphQLAction$1 */
    public static final class C117731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C117731(Continuation<? super C117731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MojoActionHandlerImpl.this.handleGraphQLAction(null, null, null, this);
        }
    }

    /* compiled from: MojoActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.mojo.MojoActionHandlerImpl", m123675f = "MojoActionHandler.kt", m123676l = {87, 89}, m123677m = "handleLocalStateUpdateAction")
    /* renamed from: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl$handleLocalStateUpdateAction$1 */
    public static final class C117741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C117741(Continuation<? super C117741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MojoActionHandlerImpl.this.handleLocalStateUpdateAction(null, null, null, this);
        }
    }

    /* compiled from: MojoActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.mojo.MojoActionHandlerImpl", m123675f = "MojoActionHandler.kt", m123676l = {72, 74}, m123677m = "handleTrackingAction")
    /* renamed from: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl$handleTrackingAction$1 */
    public static final class C117751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C117751(Continuation<? super C117751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MojoActionHandlerImpl.this.handleTrackingAction((UisPrimeTrackingAction) null, (MojoAction) null, (Function1<? super StorefrontAction, Unit>) null, this);
        }
    }

    /* compiled from: MojoActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.mojo.MojoActionHandlerImpl", m123675f = "MojoActionHandler.kt", m123676l = {110, 117}, m123677m = "handleTrackingAction")
    /* renamed from: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl$handleTrackingAction$4 */
    public static final class C117764 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C117764(Continuation<? super C117764> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MojoActionHandlerImpl.this.handleTrackingAction((TrackingAction) null, (MojoAction) null, (Function1<? super StorefrontAction, Unit>) null, this);
        }
    }

    public MojoActionHandlerImpl(@NotNull Tracker clickstreamTracker, @NotNull SystemEventLogger systemEventLogger, @NotNull MojoRemoteDataSource mojoRemoteDataSource) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(mojoRemoteDataSource, "mojoRemoteDataSource");
        this.clickstreamTracker = clickstreamTracker;
        this.systemEventLogger = systemEventLogger;
        this.mojoRemoteDataSource = mojoRemoteDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0117 A[Catch: Exception -> 0x0192, TryCatch #5 {Exception -> 0x0192, blocks: (B:53:0x0111, B:55:0x0117, B:61:0x0152, B:63:0x0158, B:45:0x00f6, B:47:0x00fe, B:50:0x0105, B:52:0x010b, B:58:0x0146, B:60:0x014c, B:42:0x00ea, B:69:0x018f), top: B:94:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c A[Catch: Exception -> 0x0192, TryCatch #5 {Exception -> 0x0192, blocks: (B:53:0x0111, B:55:0x0117, B:61:0x0152, B:63:0x0158, B:45:0x00f6, B:47:0x00fe, B:50:0x0105, B:52:0x010b, B:58:0x0146, B:60:0x014c, B:42:0x00ea, B:69:0x018f), top: B:94:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0158 A[Catch: Exception -> 0x0192, TryCatch #5 {Exception -> 0x0192, blocks: (B:53:0x0111, B:55:0x0117, B:61:0x0152, B:63:0x0158, B:45:0x00f6, B:47:0x00fe, B:50:0x0105, B:52:0x010b, B:58:0x0146, B:60:0x014c, B:42:0x00ea, B:69:0x018f), top: B:94:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleGraphQLAction(com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction r22, com.expedia.bookings.androidcommon.action.MojoAction r23, kotlin.jvm.functions.Function1<? super com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl.handleGraphQLAction(com.expediagroup.ui.platform.mojo.protocol.model.GraphQLAction, com.expedia.bookings.androidcommon.action.MojoAction, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: Exception -> 0x00d7, TRY_LEAVE, TryCatch #2 {Exception -> 0x00d7, blocks: (B:32:0x00a5, B:34:0x00ab), top: B:52:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleLocalStateUpdateAction(com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction r18, com.expedia.bookings.androidcommon.action.MojoAction r19, kotlin.jvm.functions.Function1<? super com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl.handleLocalStateUpdateAction(com.expediagroup.ui.platform.mojo.protocol.model.LocalStateUpdateAction, com.expedia.bookings.androidcommon.action.MojoAction, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void handleNavigateAction(NavigateAction mojoAction, MojoAction action, Function1<? super StorefrontAction, Unit> handleAction) {
        WebAddress webTarget = mojoAction.getWebTarget();
        String url = webTarget != null ? webTarget.getUrl() : null;
        if (url == null) {
            url = "";
        }
        handleAction.invoke(new DeepLinkAction(url, new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)));
        String templateComponentId = action.getTemplateComponentId();
        if (templateComponentId != null) {
            handleAction.invoke(new TemplateComponentAdaptexSuccessAction(templateComponentId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3 A[Catch: Exception -> 0x00e8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e8, blocks: (B:34:0x00ad, B:36:0x00b3), top: B:57:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleTrackingAction(com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction r18, com.expedia.bookings.androidcommon.action.MojoAction r19, kotlin.jvm.functions.Function1<? super com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl.handleTrackingAction(com.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction, com.expedia.bookings.androidcommon.action.MojoAction, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.launch.mojo.MojoActionHandler
    public Object handleMojoAction(@NotNull MojoAction mojoAction, @NotNull Function1<? super StorefrontAction, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Action action = mojoAction.getAction();
        if (action instanceof NavigateAction) {
            handleNavigateAction((NavigateAction) action, mojoAction, function1);
        } else {
            if (action instanceof UisPrimeTrackingAction) {
                Object objHandleTrackingAction = handleTrackingAction((UisPrimeTrackingAction) action, mojoAction, function1, continuation);
                return objHandleTrackingAction == C23268a.m68194g() ? objHandleTrackingAction : Unit.f159932a;
            }
            if (action instanceof LocalStateUpdateAction) {
                Object objHandleLocalStateUpdateAction = handleLocalStateUpdateAction((LocalStateUpdateAction) action, mojoAction, function1, continuation);
                return objHandleLocalStateUpdateAction == C23268a.m68194g() ? objHandleLocalStateUpdateAction : Unit.f159932a;
            }
            if (action instanceof TrackingAction) {
                Object objHandleTrackingAction2 = handleTrackingAction((TrackingAction) action, mojoAction, function1, continuation);
                return objHandleTrackingAction2 == C23268a.m68194g() ? objHandleTrackingAction2 : Unit.f159932a;
            }
            if (action instanceof GraphQLAction) {
                Object objHandleGraphQLAction = handleGraphQLAction((GraphQLAction) action, mojoAction, function1, continuation);
                return objHandleGraphQLAction == C23268a.m68194g() ? objHandleGraphQLAction : Unit.f159932a;
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be A[Catch: Exception -> 0x00ea, TRY_LEAVE, TryCatch #2 {Exception -> 0x00ea, blocks: (B:30:0x00b8, B:32:0x00be), top: B:52:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleTrackingAction(com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction r18, com.expedia.bookings.androidcommon.action.MojoAction r19, kotlin.jvm.functions.Function1<? super com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.mojo.MojoActionHandlerImpl.handleTrackingAction(com.expediagroup.ui.platform.mojo.protocol.model.TrackingAction, com.expedia.bookings.androidcommon.action.MojoAction, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
