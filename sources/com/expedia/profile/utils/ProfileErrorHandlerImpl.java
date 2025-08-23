package com.expedia.profile.utils;

import android.accounts.NetworkErrorException;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.ProfileErrorScreenBuilder;
import com.expedia.profile.utils.NetworkDialogState;
import com.expedia.profile.utils.ProfileException;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileErrorHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112(\u0010\u0019\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00170\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileErrorHandlerImpl;", "Lcom/expedia/profile/utils/ProfileErrorHandler;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "elementConsumer", "Lxv3/k0;", "ioCoroutineDispatcher", "mainCoroutineDispatcher", "Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;", "profileErrorScreenBuilder", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "Lcom/expedia/profile/utils/NetworkDialogFlowProvider;", "networkDialogFlowProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;Lxv3/k0;Lxv3/k0;Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;Lcom/expedia/profile/utils/NetworkDialogFlowProvider;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;", "Lma/m0;", "result", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "call", "", "handleError", "(Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "Lxv3/k0;", "Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Lcom/expedia/profile/utils/NetworkDialogFlowProvider;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileErrorHandlerImpl implements ProfileErrorHandler {
    public static final int $stable = 8;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final SDUIElementConsumer elementConsumer;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final NetworkDialogFlowProvider networkDialogFlowProvider;

    @NotNull
    private final ProfileErrorScreenBuilder profileErrorScreenBuilder;

    /* compiled from: ProfileErrorHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$1", m123675f = "ProfileErrorHandlerImpl.kt", m123676l = {36}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$1 */
    public static final class C178211 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> $call;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C178211(Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> function1, Continuation<? super C178211> continuation) {
            super(2, continuation);
            this.$call = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileErrorHandlerImpl.this.new C178211(this.$call, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<NetworkDialogState> flow = ProfileErrorHandlerImpl.this.networkDialogFlowProvider.getFlow();
                NetworkDialogState.Open open = new NetworkDialogState.Open(this.$call);
                this.label = 1;
                if (flow.emit(open, this) == objM68194g) {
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
            return ((C178211) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProfileErrorHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$2", m123675f = "ProfileErrorHandlerImpl.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$2 */
    public static final class C178222 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIElement $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178222(SDUIElement sDUIElement, Continuation<? super C178222> continuation) {
            super(2, continuation);
            this.$container = sDUIElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileErrorHandlerImpl.this.new C178222(this.$container, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SDUIElementConsumer sDUIElementConsumer = ProfileErrorHandlerImpl.this.elementConsumer;
                SDUIProfileElement.VerticalComponent verticalComponent = new SDUIProfileElement.VerticalComponent(C41062e.m123518e(this.$container), null, C41063f.m123527n());
                this.label = 1;
                if (sDUIElementConsumer.handle(verticalComponent, this) == objM68194g) {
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
            return ((C178222) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProfileErrorHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$3", m123675f = "ProfileErrorHandlerImpl.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.utils.ProfileErrorHandlerImpl$handleError$3 */
    public static final class C178233 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIElement $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178233(SDUIElement sDUIElement, Continuation<? super C178233> continuation) {
            super(2, continuation);
            this.$container = sDUIElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileErrorHandlerImpl.this.new C178233(this.$container, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SDUIElementConsumer sDUIElementConsumer = ProfileErrorHandlerImpl.this.elementConsumer;
                SDUIElement sDUIElement = this.$container;
                this.label = 1;
                if (sDUIElementConsumer.handle(sDUIElement, this) == objM68194g) {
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
            return ((C178233) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileErrorHandlerImpl(@NotNull CoroutineHelper coroutineHelper, @NotNull SDUIElementConsumer elementConsumer, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull ProfileErrorScreenBuilder profileErrorScreenBuilder, @NotNull ProfileAnalyticsLogger analyticsLogger, @NotNull NetworkDialogFlowProvider networkDialogFlowProvider) {
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(elementConsumer, "elementConsumer");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(profileErrorScreenBuilder, "profileErrorScreenBuilder");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(networkDialogFlowProvider, "networkDialogFlowProvider");
        this.coroutineHelper = coroutineHelper;
        this.elementConsumer = elementConsumer;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.profileErrorScreenBuilder = profileErrorScreenBuilder;
        this.analyticsLogger = analyticsLogger;
        this.networkDialogFlowProvider = networkDialogFlowProvider;
    }

    @Override // com.expedia.profile.utils.ProfileErrorHandler
    public void handleError(@NotNull EGResult.Error<? extends InterfaceC46486m0> result, @NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(call, "call");
        this.analyticsLogger.logClientError();
        Throwable throwable = result.getThrowable();
        if (throwable instanceof NetworkErrorException) {
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.mainCoroutineDispatcher, null, 2, null), null, null, new C178211(call, null), 3, null);
            return;
        }
        if ((throwable instanceof ProfileException) && ((ProfileException) throwable).getErrorScreenType() == ProfileException.ShowErrorScreenType.FULL) {
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C178222(this.profileErrorScreenBuilder.build(), null), 3, null);
        } else {
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C178233(this.profileErrorScreenBuilder.build(), null), 3, null);
        }
    }
}
