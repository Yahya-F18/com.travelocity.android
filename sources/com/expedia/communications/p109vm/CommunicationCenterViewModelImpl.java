package com.expedia.communications.p109vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.data.CommunicationCenterScreenUiState;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterActionHandlerImpl;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.CommunicationCenterChannel;
import com.expedia.communications.util.GenericUtilKt;
import com.expedia.communications.util.OptionalContextInputSource;
import com.expedia.communications.util.PushNotificationsEnableChecker;
import cs1.EnumC20611u;
import du3.C23268a;
import hz2.C33416e;
import jg1.CommunicationCenterQuery;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.CommunicationCenterNotifications;
import lg1.EmptyState;
import ls1.C45141e;
import ma.C46469e;
import md0.OptionalContextInput;
import md0.ss0;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import ur1.InterfaceC76256c;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zr1.CommunicationCenterSharedData;
import zr1.InterfaceC88459f;
import zv3.InterfaceC88748g;

/* compiled from: CommunicationCenterViewModel.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bi\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010\"J\u000f\u0010'\u001a\u00020\u001dH\u0000¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010\u001fJ\u000f\u0010,\u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010-\u001a\u00020\u001dH\u0016¢\u0006\u0004\b-\u0010\u001fJ\u000f\u0010.\u001a\u00020\u001dH\u0016¢\u0006\u0004\b.\u0010\u001fJ\u000f\u0010/\u001a\u00020\u001dH\u0016¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001dH\u0016¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00106\u001a\u00020 H\u0016¢\u0006\u0004\b6\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00109R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010>R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010?R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010@R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010AR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR \u0010H\u001a\b\u0012\u0004\u0012\u00020D0G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020L0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010FR \u0010N\u001a\b\u0012\u0004\u0012\u00020L0G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010KR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020T0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020 0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010SR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020 0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010FR \u0010X\u001a\b\u0012\u0004\u0012\u00020 0G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020 0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010FR \u0010[\u001a\b\u0012\u0004\u0012\u00020 0G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010I\u001a\u0004\b\\\u0010KR\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020Q0c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020T0c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020 0c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010eR\u0014\u0010s\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, m122960d2 = {"Lcom/expedia/communications/vm/CommunicationCenterViewModelImpl;", "Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/communications/util/CommunicationCenterChannel;", AppsFlyerProperties.CHANNEL, "Lur1/c;", "actionHandler", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "appContextSource", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "pushNotificationsEnableChecker", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "ccPersistenceSource", "Lsz2/a;", "notifPermissionHelper", "Lcom/expedia/communications/util/OptionalContextInputSource;", "optionalContextInputProvider", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communicationCenterBucketingUtil", "Lcom/expedia/communications/CommunicationCenterService;", "service", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandlerImpl", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "<init>", "(Lcom/expedia/communications/util/CommunicationCenterChannel;Lur1/c;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;Lcom/expedia/communications/util/PushNotificationsEnableChecker;Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;Lsz2/a;Lcom/expedia/communications/util/OptionalContextInputSource;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/communications/CommunicationCenterService;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "", "subscribeToSignals", "()V", "", "shouldDisplayPushOptInReminder", "()Z", "collectOnErrorTryAgain", "refreshView", "isPushPermissionDisabled", "updateStateAccordingTNLValues$communications_release", "updateStateAccordingTNLValues", "Lur1/d;", "clickProvider", "()Lur1/d;", "verifyShowPushOptIn", "onResume", "onDestroy", "refreshUserAuthenticationStatus", "clearForceSwipeToMessages", "clearConversationId", "", "id", "updateConversationId", "(Ljava/lang/String;)V", "getArgumentsFromDeepLink", "shouldOpenVrboConversationDetail", "Lcom/expedia/communications/util/CommunicationCenterChannel;", "Lur1/c;", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Lsz2/a;", "Lcom/expedia/communications/util/OptionalContextInputSource;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/communications/CommunicationCenterService;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Law3/e0;", "Lzr1/e;", "_sharedData", "Law3/e0;", "Law3/s0;", "sharedData", "Law3/s0;", "getSharedData", "()Law3/s0;", "Lcom/expedia/communications/data/CommunicationCenterScreenUiState;", "_uiState", "uiState", "getUiState", "Ln0/i1;", "Lur1/e;", "_communicationCenterAppContext", "Ln0/i1;", "Lmd0/cj2;", "_optionalContextInput", "_refreshView", "_userLogged", "userLogged", "getUserLogged", "_displayPushOptIn", "displayPushOptIn", "getDisplayPushOptIn", "Lvj0/d;", "sharedUiSignalProvider$delegate", "Lkotlin/Lazy;", "getSharedUiSignalProvider", "()Lvj0/d;", "sharedUiSignalProvider", "Ln0/d3;", "getCommunicationCenterAppContext", "()Ln0/d3;", "communicationCenterAppContext", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "getNotificationPermissionHelper", "()Lsz2/a;", "notificationPermissionHelper", "getOptionalContextInput", "optionalContextInput", "getRefreshView", "getConversationDetailActionHandler", "()Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandler", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterViewModelImpl extends AbstractC4086d1 implements CommunicationCenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53449i1<CommunicationCenterAppContext> _communicationCenterAppContext;

    @NotNull
    private final InterfaceC5597e0<Boolean> _displayPushOptIn;

    @NotNull
    private final InterfaceC53449i1<OptionalContextInput> _optionalContextInput;

    @NotNull
    private final InterfaceC53449i1<Boolean> _refreshView;

    @NotNull
    private final InterfaceC5597e0<CommunicationCenterSharedData> _sharedData;

    @NotNull
    private final InterfaceC5597e0<CommunicationCenterScreenUiState> _uiState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _userLogged;

    @NotNull
    private final InterfaceC76256c actionHandler;

    @NotNull
    private final CommunicationCenterAppContextSource appContextSource;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final PushNotificationPersistenceSource ccPersistenceSource;

    @NotNull
    private final CommunicationCenterChannel channel;

    @NotNull
    private final CommunicationCenterBucketingUtil communicationCenterBucketingUtil;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final CommunicationCenterConversationActionHandler conversationDetailActionHandlerImpl;

    @NotNull
    private final InterfaceC5625s0<Boolean> displayPushOptIn;

    @NotNull
    private final InterfaceC71247a notifPermissionHelper;

    @NotNull
    private final OptionalContextInputSource optionalContextInputProvider;

    @NotNull
    private final PushNotificationsEnableChecker pushNotificationsEnableChecker;

    @NotNull
    private final CommunicationCenterService service;

    @NotNull
    private final InterfaceC5625s0<CommunicationCenterSharedData> sharedData;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider;

    @NotNull
    private final InterfaceC5625s0<CommunicationCenterScreenUiState> uiState;

    @NotNull
    private final InterfaceC5625s0<Boolean> userLogged;

    /* compiled from: CommunicationCenterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterViewModelImpl$collectOnErrorTryAgain$1", m123675f = "CommunicationCenterViewModel.kt", m123676l = {214}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.CommunicationCenterViewModelImpl$collectOnErrorTryAgain$1 */
    public static final class C142261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CommunicationCenterViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterViewModelImpl$collectOnErrorTryAgain$1$1", m123675f = "CommunicationCenterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.communications.vm.CommunicationCenterViewModelImpl$collectOnErrorTryAgain$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CommunicationCenterViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CommunicationCenterViewModelImpl communicationCenterViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = communicationCenterViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                this.this$0._refreshView.setValue(Boxing.m123669a(!((Boolean) this.this$0._refreshView.getValue()).booleanValue()));
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C142261(Continuation<? super C142261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterViewModelImpl.this.new C142261(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC76256c interfaceC76256c = CommunicationCenterViewModelImpl.this.actionHandler;
                Intrinsics.m123813h(interfaceC76256c, "null cannot be cast to non-null type com.expedia.communications.util.CommunicationCenterActionHandlerImpl");
                InterfaceC5625s0<Boolean> errorRecomposition = ((CommunicationCenterActionHandlerImpl) interfaceC76256c).getErrorRecomposition();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CommunicationCenterViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(errorRecomposition, anonymousClass1, this) == objM68194g) {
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
            return ((C142261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterViewModelImpl$getArgumentsFromDeepLink$1", m123675f = "CommunicationCenterViewModel.kt", m123676l = {248}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.communications.vm.CommunicationCenterViewModelImpl$getArgumentsFromDeepLink$1 */
    public static final class C142271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142271(Continuation<? super C142271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterViewModelImpl.this.new C142271(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g<CommunicationCenterDeepLink> deepLink = CommunicationCenterViewModelImpl.this.channel.getDeepLink();
                this.label = 1;
                obj = deepLink.mo278843e(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            CommunicationCenterDeepLink communicationCenterDeepLink = (CommunicationCenterDeepLink) obj;
            if (communicationCenterDeepLink.getConversationId() != null) {
                InterfaceC5597e0 interfaceC5597e0 = CommunicationCenterViewModelImpl.this._uiState;
                do {
                    value2 = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value2, CommunicationCenterScreenUiState.copy$default((CommunicationCenterScreenUiState) value2, null, communicationCenterDeepLink.getConversationId(), false, false, 13, null)));
            }
            if (communicationCenterDeepLink.getTabSelected() != null) {
                CommunicationCenterDeepLink.Tab tabSelected = communicationCenterDeepLink.getTabSelected();
                EnumC20611u inboxTabType = tabSelected != null ? GenericUtilKt.toInboxTabType(tabSelected) : null;
                InterfaceC5597e0 interfaceC5597e02 = CommunicationCenterViewModelImpl.this._sharedData;
                do {
                    value = interfaceC5597e02.getValue();
                } while (!interfaceC5597e02.compareAndSet(value, ((CommunicationCenterSharedData) value).m278251a(inboxTabType == EnumC20611u.f71112d ? 0 : 1, inboxTabType)));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterViewModelImpl$refreshUserAuthenticationStatus$1", m123675f = "CommunicationCenterViewModel.kt", m123676l = {201}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.communications.vm.CommunicationCenterViewModelImpl$refreshUserAuthenticationStatus$1 */
    public static final class C142281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142281(Continuation<? super C142281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterViewModelImpl.this.new C142281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            CommunicationCenterQuery.Data data;
            CommunicationCenterQuery.CommunicationCenter communicationCenter;
            CommunicationCenterQuery.CommunicationCenterNotifications communicationCenterNotifications;
            CommunicationCenterNotifications communicationCenterNotifications2;
            CommunicationCenterNotifications.EmptyState cVarM138204c;
            EmptyState emptyStateM138216a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<C46469e<CommunicationCenterQuery.Data>> interfaceC5604iFetchCommunicationCenter = CommunicationCenterViewModelImpl.this.service.fetchCommunicationCenter();
                    this.label = 1;
                    obj = C5608k.m25655F(interfaceC5604iFetchCommunicationCenter, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                C46469e c46469e = (C46469e) obj;
                boolean z14 = ((c46469e == null || (data = (CommunicationCenterQuery.Data) c46469e.data) == null || (communicationCenter = data.getCommunicationCenter()) == null || (communicationCenterNotifications = communicationCenter.getCommunicationCenterNotifications()) == null || (communicationCenterNotifications2 = communicationCenterNotifications.getCommunicationCenterNotifications()) == null || (cVarM138204c = communicationCenterNotifications2.getEmptyState()) == null || (emptyStateM138216a = cVarM138204c.getEmptyState()) == null) ? null : emptyStateM138216a.getEmptyStateType()) == ss0.f201016i;
                InterfaceC5597e0 interfaceC5597e0 = CommunicationCenterViewModelImpl.this._userLogged;
                do {
                    value = interfaceC5597e0.getValue();
                    ((Boolean) value).getClass();
                } while (!interfaceC5597e0.compareAndSet(value, Boxing.m123669a(!z14)));
            } catch (Exception unused) {
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterViewModelImpl(@NotNull CommunicationCenterChannel channel, @NotNull InterfaceC76256c actionHandler, @NotNull CommunicationCenterAppContextSource appContextSource, @NotNull PushNotificationsEnableChecker pushNotificationsEnableChecker, @NotNull PushNotificationPersistenceSource ccPersistenceSource, @NotNull InterfaceC71247a notifPermissionHelper, @NotNull OptionalContextInputSource optionalContextInputProvider, @NotNull CommunicationCenterTracking communicationCenterTracking, @NotNull CommunicationCenterBucketingUtil communicationCenterBucketingUtil, @NotNull CommunicationCenterService service, @NotNull CommunicationCenterConversationActionHandler conversationDetailActionHandlerImpl, @NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(appContextSource, "appContextSource");
        Intrinsics.checkNotNullParameter(pushNotificationsEnableChecker, "pushNotificationsEnableChecker");
        Intrinsics.checkNotNullParameter(ccPersistenceSource, "ccPersistenceSource");
        Intrinsics.checkNotNullParameter(notifPermissionHelper, "notifPermissionHelper");
        Intrinsics.checkNotNullParameter(optionalContextInputProvider, "optionalContextInputProvider");
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(communicationCenterBucketingUtil, "communicationCenterBucketingUtil");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationDetailActionHandlerImpl, "conversationDetailActionHandlerImpl");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        this.channel = channel;
        this.actionHandler = actionHandler;
        this.appContextSource = appContextSource;
        this.pushNotificationsEnableChecker = pushNotificationsEnableChecker;
        this.ccPersistenceSource = ccPersistenceSource;
        this.notifPermissionHelper = notifPermissionHelper;
        this.optionalContextInputProvider = optionalContextInputProvider;
        this.communicationCenterTracking = communicationCenterTracking;
        this.communicationCenterBucketingUtil = communicationCenterBucketingUtil;
        this.service = service;
        this.conversationDetailActionHandlerImpl = conversationDetailActionHandlerImpl;
        this.brandNameSource = brandNameSource;
        InterfaceC5597e0<CommunicationCenterSharedData> interfaceC5597e0M25784a = C5629u0.m25784a(new CommunicationCenterSharedData(0, null, 3, null));
        this._sharedData = interfaceC5597e0M25784a;
        this.sharedData = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new CommunicationCenterScreenUiState(null, null, false, false, 15, null));
        this._uiState = interfaceC5597e0M25784a2;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this._communicationCenterAppContext = C53513x2.m167685f(appContextSource.provideAppContext(), null, 2, null);
        this._optionalContextInput = C53513x2.m167685f(optionalContextInputProvider.provideOptionalContextInput(), null, 2, null);
        Boolean bool = Boolean.FALSE;
        this._refreshView = C53513x2.m167685f(bool, null, 2, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.TRUE);
        this._userLogged = interfaceC5597e0M25784a3;
        this.userLogged = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(bool);
        this._displayPushOptIn = interfaceC5597e0M25784a4;
        this.displayPushOptIn = interfaceC5597e0M25784a4;
        this.sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.communications.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommunicationCenterViewModelImpl.sharedUiSignalProvider_delegate$lambda$1();
            }
        });
        collectOnErrorTryAgain();
        subscribeToSignals();
    }

    private final void collectOnErrorTryAgain() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142261(null), 3, null);
    }

    private final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    private final boolean isPushPermissionDisabled() {
        return !this.pushNotificationsEnableChecker.arePushNotificationsEnabled();
    }

    private final void refreshView() {
        this._refreshView.setValue(Boolean.valueOf(!r1.getValue().booleanValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$1() {
        return C33416e.f126056a.m99023f();
    }

    private final boolean shouldDisplayPushOptInReminder() {
        return isPushPermissionDisabled() && this.ccPersistenceSource.shouldShowBanner();
    }

    private final void subscribeToSignals() {
        InterfaceC77835d sharedUiSignalProvider = getSharedUiSignalProvider();
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        Function1 function1 = new Function1() { // from class: com.expedia.communications.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommunicationCenterViewModelImpl.subscribeToSignals$lambda$3(this.f51528d, (C45141e) obj);
            }
        };
        sharedUiSignalProvider.subscribe(Reflection.m123839c(C45141e.class), interfaceC84103o0M18680a, C84060e1.m264496c(), null, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit subscribeToSignals$lambda$3(CommunicationCenterViewModelImpl communicationCenterViewModelImpl, C45141e it) {
        CommunicationCenterScreenUiState value;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0 = communicationCenterViewModelImpl._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CommunicationCenterScreenUiState.copy$default(value, null, null, true, false, 11, null)));
        return Unit.f159932a;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void clearConversationId() {
        CommunicationCenterScreenUiState value;
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CommunicationCenterScreenUiState.copy$default(value, null, null, false, false, 13, null)));
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void clearForceSwipeToMessages() {
        CommunicationCenterSharedData value;
        InterfaceC5597e0<CommunicationCenterSharedData> interfaceC5597e0 = this._sharedData;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, value.m278251a(0, null)));
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public C76257d clickProvider() {
        return new C76257d(this.actionHandler);
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void getArgumentsFromDeepLink() {
        updateStateAccordingTNLValues$communications_release();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142271(null), 3, null);
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC53426d3<CommunicationCenterAppContext> getCommunicationCenterAppContext() {
        return this._communicationCenterAppContext;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    /* renamed from: getConversationDetailActionHandler, reason: from getter */
    public CommunicationCenterConversationActionHandler getConversationDetailActionHandlerImpl() {
        return this.conversationDetailActionHandlerImpl;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getDisplayPushOptIn() {
        return this.displayPushOptIn;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC74591w getLocalTracking() {
        return this.communicationCenterTracking;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    /* renamed from: getNotificationPermissionHelper, reason: from getter */
    public InterfaceC71247a getNotifPermissionHelper() {
        return this.notifPermissionHelper;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC53426d3<OptionalContextInput> getOptionalContextInput() {
        return this._optionalContextInput;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC53426d3<Boolean> getRefreshView() {
        return this._refreshView;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC5625s0<CommunicationCenterSharedData> getSharedData() {
        return this.sharedData;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC5625s0<CommunicationCenterScreenUiState> getUiState() {
        return this.uiState;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getUserLogged() {
        return this.userLogged;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void onDestroy() {
        CommunicationCenterScreenUiState value;
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CommunicationCenterScreenUiState.copy$default(value, null, null, false, false, 11, null)));
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void onResume() {
        this._optionalContextInput.setValue(this.optionalContextInputProvider.provideOptionalContextInput());
        this._communicationCenterAppContext.setValue(this.appContextSource.provideAppContext());
        refreshView();
        refreshUserAuthenticationStatus();
        verifyShowPushOptIn();
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void refreshUserAuthenticationStatus() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142281(null), 3, null);
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public boolean shouldOpenVrboConversationDetail() {
        return Intrinsics.m123810e(this.brandNameSource.getBrandName(), "Vrbo");
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void updateConversationId(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0 = this._uiState;
        while (true) {
            CommunicationCenterScreenUiState value = interfaceC5597e0.getValue();
            String str = id4;
            if (interfaceC5597e0.compareAndSet(value, CommunicationCenterScreenUiState.copy$default(value, null, str, false, false, 13, null))) {
                return;
            } else {
                id4 = str;
            }
        }
    }

    public final void updateStateAccordingTNLValues$communications_release() {
        CommunicationCenterScreenUiState value;
        InterfaceC88459f interfaceC88459f = this.communicationCenterBucketingUtil.shouldShowInboxTab() ? InterfaceC88459f.a.f366165a : InterfaceC88459f.b.f366166a;
        boolean zShouldShowMPChatInbox = this.communicationCenterBucketingUtil.shouldShowMPChatInbox();
        InterfaceC5597e0<CommunicationCenterScreenUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CommunicationCenterScreenUiState.copy$default(value, interfaceC88459f, null, false, zShouldShowMPChatInbox, 6, null)));
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterViewModel
    public void verifyShowPushOptIn() {
        Boolean value;
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._displayPushOptIn;
        do {
            value = interfaceC5597e0.getValue();
            value.getClass();
        } while (!interfaceC5597e0.compareAndSet(value, Boolean.valueOf(shouldDisplayPushOptInReminder())));
    }
}
