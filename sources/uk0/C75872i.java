package uk0;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nk0.C55361h;
import org.jetbrains.annotations.NotNull;
import rk0.C65648c;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: CheckoutConfirmationViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J(\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Luk0/i;", "Landroidx/lifecycle/d1;", "Ltj0/c0;", "rumTrackerProvider", "Lnk0/h;", "publishInteractionUseCase", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ltj0/c0;Lnk0/h;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "result", "o3", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Ljava/lang/String;", "", "r3", "()V", "s3", "orderId", "sessionId", "Lyk0/f;", "logger", "p3", "(Ljava/lang/String;Ljava/lang/String;Lyk0/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "q3", "()Z", "d", "Ltj0/c0;", "e", "Lnk0/h;", PhoneLaunchActivity.TAG, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uk0.i */
/* loaded from: classes17.dex */
public final class C75872i extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C55361h publishInteractionUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* compiled from: CheckoutConfirmationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.confirmation.CheckoutConfirmationViewModel", m123675f = "CheckoutConfirmationViewModel.kt", m123676l = {59, 67}, m123677m = "publishInteractionEventConfirmation")
    /* renamed from: uk0.i$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f307312d;

        /* renamed from: e */
        public Object f307313e;

        /* renamed from: f */
        public Object f307314f;

        /* renamed from: g */
        public Object f307315g;

        /* renamed from: h */
        public /* synthetic */ Object f307316h;

        /* renamed from: j */
        public int f307318j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f307316h = obj;
            this.f307318j |= Integer.MIN_VALUE;
            return C75872i.this.m237680p3(null, null, null, this);
        }
    }

    public C75872i(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull C55361h publishInteractionUseCase, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(publishInteractionUseCase, "publishInteractionUseCase");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.rumTrackerProvider = rumTrackerProvider;
        this.publishInteractionUseCase = publishInteractionUseCase;
        this.tnLEvaluator = tnLEvaluator;
    }

    /* renamed from: o3 */
    private final String m237679o3(EGResult<String> result) {
        if (result instanceof EGResult.Success) {
            return (String) ((EGResult.Success) result).getData();
        }
        if (result instanceof EGResult.Error) {
            return ((EGResult.Error) result).getThrowable().getMessage();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        if (r4.m269095e(r0, r6, r2) == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: p3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m237680p3(@org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull yk0.C85666f r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            r19 = this;
            r0 = r19
            r1 = r23
            boolean r2 = r1 instanceof uk0.C75872i.a
            if (r2 == 0) goto L17
            r2 = r1
            uk0.i$a r2 = (uk0.C75872i.a) r2
            int r3 = r2.f307318j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f307318j = r3
            goto L1c
        L17:
            uk0.i$a r2 = new uk0.i$a
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f307316h
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.f307318j
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L52
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.m122984b(r1)
            goto Lb5
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            java.lang.Object r0 = r2.f307315g
            yk0.f r0 = (yk0.C85666f) r0
            java.lang.Object r4 = r2.f307314f
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r2.f307313e
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r2.f307312d
            uk0.i r7 = (uk0.C75872i) r7
            kotlin.ResultKt.m122984b(r1)
            r9 = r4
            r4 = r0
            r0 = r7
            r7 = r9
            r9 = r6
            goto L7e
        L52:
            kotlin.ResultKt.m122984b(r1)
            nk0.h r1 = r0.publishInteractionUseCase
            com.expedia.bookings.apollographql.type.InteractionEventName r9 = com.expedia.bookings.apollographql.type.InteractionEventName.CONFIRMATION_PAGE_LOAD
            kk0.c r7 = new kk0.c
            r14 = 48
            r15 = 0
            java.lang.String r10 = "App.Checkout.Confirmation,H,70"
            r12 = 0
            r13 = 0
            r11 = r20
            r8 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r2.f307312d = r0
            r2.f307313e = r11
            r2.f307314f = r8
            r4 = r22
            r2.f307315g = r4
            r2.f307318j = r6
            java.lang.Object r1 = r1.m172449b(r7, r2)
            if (r1 != r3) goto L7c
            goto Lb4
        L7c:
            r7 = r8
            r9 = r11
        L7e:
            com.expedia.bookings.platformfeatures.result.EGResult r1 = (com.expedia.bookings.platformfeatures.result.EGResult) r1
            boolean r12 = r1 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
            if (r12 == 0) goto L87
            com.expedia.android.foundation.remotelogger.model.Log$Level r6 = com.expedia.android.foundation.remotelogger.model.Log.Level.INFO
            goto L89
        L87:
            com.expedia.android.foundation.remotelogger.model.Log$Level r6 = com.expedia.android.foundation.remotelogger.model.Log.Level.ERROR
        L89:
            com.expedia.bookings.apollographql.type.InteractionEventName r8 = com.expedia.bookings.apollographql.type.InteractionEventName.CONFIRMATION_PAGE_LOAD
            java.lang.String r10 = r8.toString()
            java.lang.String r11 = r0.m237679o3(r1)
            r0 = r6
            com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$PublishInteractionMutationEvent r6 = new com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$PublishInteractionMutationEvent
            r17 = 66
            r18 = 0
            r8 = 0
            r13 = 0
            r14 = 1
            r15 = 0
            java.lang.String r16 = "LODGING"
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = 0
            r2.f307312d = r1
            r2.f307313e = r1
            r2.f307314f = r1
            r2.f307315g = r1
            r2.f307318j = r5
            java.lang.Object r0 = r4.m269095e(r0, r6, r2)
            if (r0 != r3) goto Lb5
        Lb4:
            return r3
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uk0.C75872i.m237680p3(java.lang.String, java.lang.String, yk0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q3 */
    public final boolean m237681q3() {
        return EvaluationDataExtensionsKt.isVariant(this.tnLEvaluator.evaluateAndLog(TnLMVTValue.HCOM_NATIVE_CONFIRMATION.getExperimentId()));
    }

    /* renamed from: r3 */
    public final void m237682r3() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.CHECKOUT_NATIVE_CONFIRMATION;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), C65648c.m205270a(), null, 8, null));
    }

    /* renamed from: s3 */
    public final void m237683s3() {
        Iterator<T> it = C65648c.m205270a().iterator();
        while (it.hasNext()) {
            this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(ScreenId.CHECKOUT_NATIVE_CONFIRMATION.getId(), (String) it.next(), 0, null, 12, null));
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.CHECKOUT_NATIVE_CONFIRMATION.getId(), null, 2, null));
    }
}
