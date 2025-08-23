package com.expedia.bookings.lodging;

import android.content.Context;
import aw3.C5589a0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import du3.C23268a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.n22;
import md0.r22;
import org.jetbrains.annotations.NotNull;
import vb2.InterfaceC77553f;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingPriceAlertsActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R,\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00120\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R,\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00120#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R2\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00120&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/lodging/LodgingPriceAlertsActionHandlerImpl;", "Lvb2/f;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;", "permissionsCheckProvider", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lkotlin/coroutines/CoroutineContext;)V", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "Lmd0/r22;", "Lmd0/n22;", "", "completion", "onSubscriptionAction", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lkotlin/coroutines/CoroutineContext;", "Law3/d0;", "", "userLoggedInCheck", "Law3/d0;", "notificationPermissionCheck", "completionFlow", "Law3/i;", "combinedFlow", "Law3/i;", "Law3/i0;", "onCompleteAction", "Law3/i0;", "getOnCompleteAction", "()Law3/i0;", "isAbleToProceed", "()Law3/i;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LodgingPriceAlertsActionHandlerImpl implements InterfaceC77553f {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<Function2<r22, n22, Unit>> combinedFlow;

    @NotNull
    private final InterfaceC5595d0<Function2<r22, n22, Unit>> completionFlow;

    @NotNull
    private final CoroutineContext dispatcher;

    @NotNull
    private final InterfaceC5604i<Boolean> isAbleToProceed;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final InterfaceC5595d0<Boolean> notificationPermissionCheck;

    @NotNull
    private final InterfaceC5605i0<Function2<r22, n22, Unit>> onCompleteAction;

    @NotNull
    private final PermissionsCheckProvider permissionsCheckProvider;

    @NotNull
    private final InterfaceC5595d0<Boolean> userLoggedInCheck;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    /* compiled from: LodgingPriceAlertsActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "isUserLoggedIn", "notificationsEnabled"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$isAbleToProceed$1", m123675f = "LodgingPriceAlertsActionHandlerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$isAbleToProceed$1 */
    public static final class C119191 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C119191(Continuation<? super C119191> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(this.Z$0 && this.Z$1);
        }

        public final Object invoke(boolean z14, boolean z15, Continuation<? super Boolean> continuation) {
            C119191 c119191 = new C119191(continuation);
            c119191.Z$0 = z14;
            c119191.Z$1 = z15;
            return c119191.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$onSubscriptionAction$1", m123675f = "LodgingPriceAlertsActionHandlerImpl.kt", m123676l = {97, 98, 99}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$onSubscriptionAction$1 */
    public static final class C119201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<r22, n22, Unit> $completion;
        final /* synthetic */ boolean $isUserLoggedIn;
        final /* synthetic */ boolean $permissionEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C119201(boolean z14, boolean z15, Function2<? super r22, ? super n22, Unit> function2, Continuation<? super C119201> continuation) {
            super(2, continuation);
            this.$isUserLoggedIn = z14;
            this.$permissionEnabled = z15;
            this.$completion = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LodgingPriceAlertsActionHandlerImpl.this.new C119201(this.$isUserLoggedIn, this.$permissionEnabled, this.$completion, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.m122984b(r6)
                goto L65
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                kotlin.ResultKt.m122984b(r6)
                goto L52
            L21:
                kotlin.ResultKt.m122984b(r6)
                goto L3d
            L25:
                kotlin.ResultKt.m122984b(r6)
                com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl r6 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.this
                aw3.d0 r6 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.access$getUserLoggedInCheck$p(r6)
                boolean r1 = r5.$isUserLoggedIn
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                r5.label = r4
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L3d
                goto L64
            L3d:
                com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl r6 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.this
                aw3.d0 r6 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.access$getNotificationPermissionCheck$p(r6)
                boolean r1 = r5.$permissionEnabled
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                r5.label = r3
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L52
                goto L64
            L52:
                kotlin.jvm.functions.Function2<md0.r22, md0.n22, kotlin.Unit> r6 = r5.$completion
                if (r6 == 0) goto L65
                com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl r1 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.this
                aw3.d0 r1 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.access$getCompletionFlow$p(r1)
                r5.label = r2
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.C119201.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C119201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LodgingPriceAlertsActionHandlerImpl(@NotNull PermissionsCheckProvider permissionsCheckProvider, @NotNull IBaseUserStateManager userStateManager, @NotNull INavUtilsWrapper navUtils, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(permissionsCheckProvider, "permissionsCheckProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.permissionsCheckProvider = permissionsCheckProvider;
        this.userStateManager = userStateManager;
        this.navUtils = navUtils;
        this.dispatcher = dispatcher;
        InterfaceC5595d0<Boolean> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this.userLoggedInCheck = interfaceC5595d0M25715b;
        InterfaceC5595d0<Boolean> interfaceC5595d0M25715b2 = C5609k0.m25715b(1, 0, null, 6, null);
        this.notificationPermissionCheck = interfaceC5595d0M25715b2;
        InterfaceC5595d0<Function2<r22, n22, Unit>> interfaceC5595d0M25715b3 = C5609k0.m25715b(1, 0, null, 6, null);
        this.completionFlow = interfaceC5595d0M25715b3;
        InterfaceC5604i<Function2<r22, n22, Unit>> interfaceC5604iM25663N = C5608k.m25663N(C5608k.m25686f(C5608k.m25652C(C5608k.m25701n(C5608k.m25707t(interfaceC5595d0M25715b), C5608k.m25707t(interfaceC5595d0M25715b2), interfaceC5595d0M25715b3, new LodgingPriceAlertsActionHandlerImpl$combinedFlow$1(null)))), dispatcher);
        this.combinedFlow = interfaceC5604iM25663N;
        this.onCompleteAction = C5589a0.m25584g(interfaceC5604iM25663N, C84107p0.m264714a(dispatcher), InterfaceC5617o0.INSTANCE.m25749d(), 0, 4, null);
        this.isAbleToProceed = C5608k.m25663N(C5608k.m25686f(C5608k.m25702o(interfaceC5595d0M25715b, interfaceC5595d0M25715b2, new C119191(null))), dispatcher);
        final InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(permissionsCheckSource.observeNotificationsEnabled()));
        C5608k.m25664O(new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2 */
            public static final class C119172<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ LodgingPriceAlertsActionHandlerImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2", m123675f = "LodgingPriceAlertsActionHandlerImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C119172.this.emit(null, this);
                    }
                }

                public C119172(InterfaceC5606j interfaceC5606j, LodgingPriceAlertsActionHandlerImpl lodgingPriceAlertsActionHandlerImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = lodgingPriceAlertsActionHandlerImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1.C119172.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1.C119172.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L57
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        com.expedia.bookings.androidcommon.utils.NotificationsEnabled r5 = (com.expedia.bookings.androidcommon.utils.NotificationsEnabled) r5
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl r4 = r4.this$0
                        aw3.d0 r4 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.access$getNotificationPermissionCheck$p(r4)
                        boolean r5 = r5.getValue()
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                        boolean r4 = r4.mo25601h(r5)
                        java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L57
                        return r1
                    L57:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$1.C119172.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25707t.collect(new C119172(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(dispatcher));
        final InterfaceC5604i interfaceC5604iM25707t2 = C5608k.m25707t(C28469j.m84800b(userLoginStateChangeListener.getUserLoginStateChanged()));
        C5608k.m25664O(new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2 */
            public static final class C119182<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ LodgingPriceAlertsActionHandlerImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2", m123675f = "LodgingPriceAlertsActionHandlerImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C119182.this.emit(null, this);
                    }
                }

                public C119182(InterfaceC5606j interfaceC5606j, LodgingPriceAlertsActionHandlerImpl lodgingPriceAlertsActionHandlerImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = lodgingPriceAlertsActionHandlerImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2.C119182.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2$1 r0 = (com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2.C119182.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2$1 r0 = new com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L52
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl r4 = r4.this$0
                        aw3.d0 r4 = com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl.access$getUserLoggedInCheck$p(r4)
                        kotlin.jvm.internal.Intrinsics.m123812g(r5)
                        boolean r4 = r4.mo25601h(r5)
                        java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L52
                        return r1
                    L52:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl$special$$inlined$map$2.C119182.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25707t2.collect(new C119182(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(dispatcher));
    }

    @Override // vb2.InterfaceC77553f
    @NotNull
    public InterfaceC5605i0<Function2<r22, n22, Unit>> getOnCompleteAction() {
        return this.onCompleteAction;
    }

    @Override // vb2.InterfaceC77553f
    @NotNull
    public InterfaceC5604i<Boolean> isAbleToProceed() {
        return this.isAbleToProceed;
    }

    @Override // vb2.InterfaceC77553f
    public void onSubscriptionAction(@NotNull Context context, Function2<? super r22, ? super n22, Unit> completion) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsUserAuthenticated = this.userStateManager.isUserAuthenticated();
        boolean zCheckPostNotificationsPermission = this.permissionsCheckProvider.checkPostNotificationsPermission();
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C119201(zIsUserAuthenticated, zCheckPostNotificationsPermission, completion, null), 3, null);
        if (!zIsUserAuthenticated) {
            this.navUtils.showAccountSignIn(context);
        } else {
            if (!zIsUserAuthenticated || zCheckPostNotificationsPermission) {
                return;
            }
            this.navUtils.goToPushNotificationsPermissionsSettings(context);
        }
    }
}
