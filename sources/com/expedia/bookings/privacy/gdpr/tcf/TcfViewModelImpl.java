package com.expedia.bookings.privacy.gdpr.tcf;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.privacy.gdpr.GdprComponentId;
import com.expedia.performance.tracker.model.ScreenId;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TcfViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001f\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfViewModelImpl;", "Lcom/expedia/bookings/privacy/gdpr/tcf/TcfViewModel;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Law3/i0;", "Lcom/expedia/bookings/privacy/gdpr/tcf/TcfEvent;", "Lkotlin/jvm/JvmSuppressWildcards;", "eventFlow", "Ltj0/c0;", "rumTracker", "<init>", "(Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Law3/i0;Ltj0/c0;)V", "", "checkShouldShowBanner", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Law3/i0;", "Ltj0/c0;", "Law3/d0;", "_showBanner", "Law3/d0;", "_navigate", "getShowBanner", "()Law3/i0;", "showBanner", "getNavigate", "navigate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TcfViewModelImpl extends TcfViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _navigate;

    @NotNull
    private final InterfaceC5595d0<Unit> _showBanner;

    @NotNull
    private final InterfaceC5605i0<TcfEvent> eventFlow;

    @NotNull
    private final GdprConsentManager gdprConsentManager;

    @NotNull
    private final InterfaceC72640c0 rumTracker;

    /* compiled from: TcfViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$1", m123675f = "TcfViewModel.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$1 */
    public static final class C121231 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C121231(Continuation<? super C121231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TcfViewModelImpl.this.new C121231(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = TcfViewModelImpl.this.eventFlow;
                final TcfViewModelImpl tcfViewModelImpl = TcfViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TcfEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TcfEvent tcfEvent, Continuation<? super Unit> continuation) {
                        if (tcfEvent != TcfEvent.ALL_SDK_VIEWS_DISMISSED) {
                            return Unit.f159932a;
                        }
                        InterfaceC5595d0 interfaceC5595d0 = tcfViewModelImpl._navigate;
                        Unit unit = Unit.f159932a;
                        Object objEmit = interfaceC5595d0.emit(unit, continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : unit;
                    }
                };
                this.label = 1;
                if (interfaceC5605i0.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121231) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TcfViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl", m123675f = "TcfViewModel.kt", m123676l = {58, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 67}, m123677m = "checkShouldShowBanner")
    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$checkShouldShowBanner$1 */
    public static final class C121241 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C121241(Continuation<? super C121241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TcfViewModelImpl.this.checkShouldShowBanner(this);
        }
    }

    public TcfViewModelImpl(@NotNull GdprConsentManager gdprConsentManager, @NotNull InterfaceC5605i0<TcfEvent> eventFlow, @NotNull InterfaceC72640c0 rumTracker) {
        Intrinsics.checkNotNullParameter(gdprConsentManager, "gdprConsentManager");
        Intrinsics.checkNotNullParameter(eventFlow, "eventFlow");
        Intrinsics.checkNotNullParameter(rumTracker, "rumTracker");
        this.gdprConsentManager = gdprConsentManager;
        this.eventFlow = eventFlow;
        this.rumTracker = rumTracker;
        this._showBanner = C5609k0.m25715b(0, 0, null, 7, null);
        this._navigate = C5609k0.m25715b(0, 0, null, 7, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C121231(null), 3, null);
        ScreenId screenId = ScreenId.GDPR_CONSENT;
        String id4 = screenId.getId();
        String id5 = screenId.getId();
        EnumEntries<GdprComponentId> entries = GdprComponentId.getEntries();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(entries, 10));
        Iterator<GdprComponentId> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        rumTracker.trackEvent(new ViewInit(id4, id5, arrayList, null, 8, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0083, code lost:
    
        if (r12.emit(r13, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        if (r12.emit(r13, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.privacy.gdpr.tcf.TcfViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object checkShouldShowBanner(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl.C121241
            if (r0 == 0) goto L13
            r0 = r13
            com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$checkShouldShowBanner$1 r0 = (com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl.C121241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$checkShouldShowBanner$1 r0 = new com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl$checkShouldShowBanner$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.m122984b(r13)
            goto L98
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            kotlin.ResultKt.m122984b(r13)
            goto L86
        L3b:
            java.lang.Object r12 = r0.L$0
            com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl r12 = (com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl) r12
            kotlin.ResultKt.m122984b(r13)
            goto L53
        L43:
            kotlin.ResultKt.m122984b(r13)
            com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager r13 = r12.gdprConsentManager
            r0.L$0 = r12
            r0.label = r5
            java.lang.Object r13 = r13.shouldShowBanner(r0)
            if (r13 != r1) goto L53
            goto L97
        L53:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r2 = 0
            if (r13 == 0) goto L89
            tj0.c0 r13 = r12.rumTracker
            tj0.f r5 = new tj0.f
            com.expedia.performance.tracker.model.ScreenId r3 = com.expedia.performance.tracker.model.ScreenId.GDPR_CONSENT
            java.lang.String r6 = r3.getId()
            com.expedia.bookings.privacy.gdpr.GdprComponentId r3 = com.expedia.bookings.privacy.gdpr.GdprComponentId.ONE_TRUST_SDK
            java.lang.String r7 = r3.getId()
            r10 = 12
            r11 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r13.trackEvent(r5)
            aw3.d0<kotlin.Unit> r12 = r12._showBanner
            kotlin.Unit r13 = kotlin.Unit.f159932a
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r12 = r12.emit(r13, r0)
            if (r12 != r1) goto L86
            goto L97
        L86:
            kotlin.Unit r12 = kotlin.Unit.f159932a
            return r12
        L89:
            aw3.d0<kotlin.Unit> r12 = r12._navigate
            kotlin.Unit r13 = kotlin.Unit.f159932a
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r12 = r12.emit(r13, r0)
            if (r12 != r1) goto L98
        L97:
            return r1
        L98:
            kotlin.Unit r12 = kotlin.Unit.f159932a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.tcf.TcfViewModelImpl.checkShouldShowBanner(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.privacy.gdpr.tcf.TcfViewModel
    @NotNull
    public InterfaceC5605i0<Unit> getNavigate() {
        return this._navigate;
    }

    @Override // com.expedia.bookings.privacy.gdpr.tcf.TcfViewModel
    @NotNull
    public InterfaceC5605i0<Unit> getShowBanner() {
        return this._showBanner;
    }
}
