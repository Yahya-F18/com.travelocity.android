package rv1;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.Event;
import cu1.InterfaceC20688b;
import dt1.EnumC23119b;
import du3.C23268a;
import eu1.EnumC25704c;
import ft1.C28002a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import md0.CreditCardPrefillSendTextInput;
import md0.ja0;
import md0.pa0;
import nu1.TextInputFieldState;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot1.InterfaceC58334a;
import p699wb.CreditCardApplicationPrefillScreenQuery;
import p699wb.CreditCardPrefillSendTextMutation;
import pu1.ApplicationPrefillState;
import pu1.InterfaceC61003c;
import pv1.AbstractC61170a;
import re.CreditCardApplicationFormError;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import wt1.InterfaceC80865a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001cB/\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020-H\u0002¢\u0006\u0004\b0\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010G\u001a\b\u0012\u0004\u0012\u00020>0B8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010K\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010/R\u001a\u0010Q\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020S0W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a¨\u0006d"}, m122960d2 = {"Lrv1/b;", "Lpv1/a;", "Lwb/s$c;", "data", "Ltz2/v;", "tracking", "Lwt1/a;", "prefillRepository", "Lot1/a;", "inputFieldStateFactory", "<init>", "(Lwb/s$c;Ltz2/v;Lwt1/a;Lot1/a;)V", "", "Lre/gl$b;", "serverValidationFormError", "", "T3", "(Ljava/util/List;)V", "Lke/h3;", "uiBanner", "S3", "(Lke/h3;)V", "O3", "()V", "u3", "", "isLoading", "R3", "(Z)V", "Ldt1/b;", "event", "Lcom/eg/clickstream/Event;", "q3", "(Ldt1/b;)Lcom/eg/clickstream/Event;", "N3", "Q3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/d0$c;", "L3", "(Lwb/d0$c;)V", "Lwb/d0$b;", "M3", "(Lwb/d0$b;)V", "U3", "()Z", "", "H3", "()Ljava/lang/String;", "J3", "j", "Lwb/s$c;", "getData", "()Lwb/s$c;", "k", "Ltz2/v;", "getTracking", "()Ltz2/v;", "l", "Lwt1/a;", "getPrefillRepository", "()Lwt1/a;", "Law3/e0;", "Lpu1/a;", "m", "Law3/e0;", "_uiState", "Law3/s0;", "n", "Law3/s0;", "K3", "()Law3/s0;", "uiState", "o", "Ljava/lang/String;", "E3", "acquisitionId", "Lmd0/pa0;", "p", "Lmd0/pa0;", "F3", "()Lmd0/pa0;", "cardType", "Law3/d0;", "Leu1/c;", "q", "Law3/d0;", "_focusEvent", "Law3/i0;", "r", "Law3/i0;", "G3", "()Law3/i0;", "focusEvent", "Lmd0/v90;", "s", "Lkotlin/Lazy;", "I3", "()Lmd0/v90;", "prefillDataInput", "b", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rv1.b */
/* loaded from: classes18.dex */
public final class C66082b extends AbstractC61170a {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen data;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC80865a prefillRepository;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ApplicationPrefillState> _uiState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ApplicationPrefillState> uiState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String acquisitionId;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final pa0 cardType;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<EnumC25704c> _focusEvent;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<EnumC25704c> focusEvent;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy prefillDataInput;

    /* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv1.b$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public a(Object obj) {
            super(1, obj, C66082b.class, "submitPrefillData", "submitPrefillData(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C66082b) this.receiver).m207297Q3(continuation);
        }
    }

    /* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lrv1/b$b;", "", "Lwb/s$c;", "data", "Lwt1/a;", "prefillRepository", "Ltz2/v;", "tracking", "Lrv1/b;", "create", "(Lwb/s$c;Lwt1/a;Ltz2/v;)Lrv1/b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv1.b$b */
    public interface b {
        @NotNull
        C66082b create(@NotNull CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen data, @NotNull InterfaceC80865a prefillRepository, @NotNull InterfaceC74590v tracking);
    }

    /* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.savetime.OKCCSaveTimeWithPrefillViewModel$moveFocusToFirstInputFieldError$1", m123675f = "OKCCSaveTimeWithPrefillViewModel.kt", m123676l = {201, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: rv1.b$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265389d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C66082b.this.new c(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f265389d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L8f
            L1c:
                kotlin.ResultKt.m122984b(r5)
                rv1.b r5 = rv1.C66082b.this
                aw3.e0 r5 = rv1.C66082b.m207278A3(r5)
                java.lang.Object r5 = r5.getValue()
                pu1.a r5 = (pu1.ApplicationPrefillState) r5
                nu1.b r5 = r5.getPhoneNumberInputState()
                if (r5 == 0) goto L57
                n0.i1 r5 = r5.getErrorMessage()
                if (r5 == 0) goto L57
                java.lang.Object r5 = r5.getValue()
                java.lang.String r5 = (java.lang.String) r5
                if (r5 == 0) goto L57
                boolean r5 = kotlin.text.StringsKt.m130339n0(r5)
                r5 = r5 ^ r3
                if (r5 != r3) goto L57
                rv1.b r5 = rv1.C66082b.this
                aw3.d0 r5 = rv1.C66082b.m207285z3(r5)
                eu1.c r1 = eu1.EnumC25704c.f92925d
                r4.f265389d = r3
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L8f
                goto L8e
            L57:
                rv1.b r5 = rv1.C66082b.this
                aw3.e0 r5 = rv1.C66082b.m207278A3(r5)
                java.lang.Object r5 = r5.getValue()
                pu1.a r5 = (pu1.ApplicationPrefillState) r5
                nu1.b r5 = r5.getSsnLastFourInputState()
                if (r5 == 0) goto L8f
                n0.i1 r5 = r5.getErrorMessage()
                if (r5 == 0) goto L8f
                java.lang.Object r5 = r5.getValue()
                java.lang.String r5 = (java.lang.String) r5
                if (r5 == 0) goto L8f
                boolean r5 = kotlin.text.StringsKt.m130339n0(r5)
                r5 = r5 ^ r3
                if (r5 != r3) goto L8f
                rv1.b r5 = rv1.C66082b.this
                aw3.d0 r5 = rv1.C66082b.m207285z3(r5)
                eu1.c r1 = eu1.EnumC25704c.f92926e
                r4.f265389d = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L8f
            L8e:
                return r0
            L8f:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: rv1.C66082b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.savetime.OKCCSaveTimeWithPrefillViewModel", m123675f = "OKCCSaveTimeWithPrefillViewModel.kt", m123676l = {90, 91}, m123677m = "submitPrefillData")
    /* renamed from: rv1.b$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f265391d;

        /* renamed from: e */
        public /* synthetic */ Object f265392e;

        /* renamed from: g */
        public int f265394g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f265392e = obj;
            this.f265394g |= Integer.MIN_VALUE;
            return C66082b.this.m207297Q3(this);
        }
    }

    /* compiled from: OKCCSaveTimeWithPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwb/d0$d;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.savetime.OKCCSaveTimeWithPrefillViewModel$submitPrefillData$2", m123675f = "OKCCSaveTimeWithPrefillViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rv1.b$e */
    public static final class e extends SuspendLambda implements Function2<AbstractC76863d<? extends CreditCardPrefillSendTextMutation.Data>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265395d;

        /* renamed from: e */
        public /* synthetic */ Object f265396e;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = C66082b.this.new e(continuation);
            eVar.f265396e = obj;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends CreditCardPrefillSendTextMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<CreditCardPrefillSendTextMutation.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f265395d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f265396e;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                C66082b.this.m207298R3(false);
                C66082b.this.m207293L3(((CreditCardPrefillSendTextMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getCreditCardPrefillSendText());
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                C66082b.this.m207298R3(false);
                C66082b.this.m191095s3(InterfaceC20688b.c.f71365a);
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                C66082b.this.m207298R3(true);
            }
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<CreditCardPrefillSendTextMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((e) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66082b(@NotNull CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen data, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC80865a prefillRepository, @NotNull InterfaceC58334a inputFieldStateFactory) {
        super(tracking);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(prefillRepository, "prefillRepository");
        Intrinsics.checkNotNullParameter(inputFieldStateFactory, "inputFieldStateFactory");
        this.data = data;
        this.tracking = tracking;
        this.prefillRepository = prefillRepository;
        InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0M25784a = C5629u0.m25784a(new ApplicationPrefillState(false, false, null, null, null, 31, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.acquisitionId = data.getAcquisitionId();
        this.cardType = data.getCardType();
        InterfaceC5595d0<EnumC25704c> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._focusEvent = interfaceC5595d0M25715b;
        this.focusEvent = interfaceC5595d0M25715b;
        this.prefillDataInput = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: rv1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66082b.m207282P3(this.f265378d);
            }
        });
        InterfaceC42177a interfaceC42177aM182570a = InterfaceC58334a.a.m182570a(inputFieldStateFactory, data.getPhoneNumber().get__typename(), data.getPhoneNumber().getCreditCardApplicationFormMaskedNumberInputField(), null, 4, null);
        TextInputFieldState textInputFieldState = interfaceC42177aM182570a instanceof TextInputFieldState ? (TextInputFieldState) interfaceC42177aM182570a : null;
        InterfaceC42177a interfaceC42177aM182570a2 = InterfaceC58334a.a.m182570a(inputFieldStateFactory, data.getSsnItinInputField().get__typename(), null, data.getSsnItinInputField().getEgdsCreditCardApplicationNumberInputField(), 2, null);
        TextInputFieldState textInputFieldState2 = interfaceC42177aM182570a2 instanceof TextInputFieldState ? (TextInputFieldState) interfaceC42177aM182570a2 : null;
        while (true) {
            ApplicationPrefillState value = interfaceC5597e0M25784a.getValue();
            TextInputFieldState textInputFieldState3 = textInputFieldState;
            if (interfaceC5597e0M25784a.compareAndSet(value, ApplicationPrefillState.m190564b(value, false, false, textInputFieldState3, textInputFieldState2, null, 19, null))) {
                m191094r3(TuplesKt.m122991a(InterfaceC61003c.b.f242758a, new a(this)));
                return;
            }
            textInputFieldState = textInputFieldState3;
        }
    }

    /* renamed from: P3 */
    public static final CreditCardPrefillSendTextInput m207282P3(C66082b c66082b) {
        return new CreditCardPrefillSendTextInput(c66082b.acquisitionId, c66082b.m207289H3(), c66082b.m207291J3());
    }

    /* renamed from: T3 */
    private final void m207283T3(List<CreditCardApplicationFormError.FieldError> serverValidationFormError) {
        ApplicationPrefillState value;
        ApplicationPrefillState applicationPrefillStateM190564b;
        for (CreditCardApplicationFormError.FieldError fieldError : serverValidationFormError) {
            InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0 = this._uiState;
            do {
                value = interfaceC5597e0.getValue();
                applicationPrefillStateM190564b = value;
                String fieldIdentifier = fieldError.getFieldIdentifier();
                TextInputFieldState phoneNumberInputState = this._uiState.getValue().getPhoneNumberInputState();
                TextInputFieldState textInputFieldStateM175270D = null;
                if (Intrinsics.m123810e(fieldIdentifier, phoneNumberInputState != null ? phoneNumberInputState.getId() : null)) {
                    TextInputFieldState phoneNumberInputState2 = applicationPrefillStateM190564b.getPhoneNumberInputState();
                    if (phoneNumberInputState2 != null) {
                        String errorMessage = fieldError.getErrorMessage();
                        textInputFieldStateM175270D = phoneNumberInputState2.m175270D((65471 & 1) != 0 ? phoneNumberInputState2.id : null, (65471 & 2) != 0 ? phoneNumberInputState2.initialValue : null, (65471 & 4) != 0 ? phoneNumberInputState2.label : null, (65471 & 8) != 0 ? phoneNumberInputState2.placeholder : null, (65471 & 16) != 0 ? phoneNumberInputState2.required : false, (65471 & 32) != 0 ? phoneNumberInputState2.readOnly : false, (65471 & 64) != 0 ? phoneNumberInputState2.errorMessage : C53513x2.m167685f(errorMessage != null ? errorMessage : "", null, 2, null), (65471 & 128) != 0 ? phoneNumberInputState2.enabled : false, (65471 & 256) != 0 ? phoneNumberInputState2.inputType : null, (65471 & 512) != 0 ? phoneNumberInputState2.instructions : null, (65471 & 1024) != 0 ? phoneNumberInputState2.mask : null, (65471 & 2048) != 0 ? phoneNumberInputState2.constraintHandler : null, (65471 & 4096) != 0 ? phoneNumberInputState2.fieldValidationHandler : null, (65471 & Segment.SIZE) != 0 ? phoneNumberInputState2.remoteValidationType : null, (65471 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? phoneNumberInputState2.trailingIcon : null, (65471 & 32768) != 0 ? phoneNumberInputState2.leadingIcon : null);
                    }
                    applicationPrefillStateM190564b = ApplicationPrefillState.m190564b(applicationPrefillStateM190564b, false, false, textInputFieldStateM175270D, null, null, 27, null);
                } else {
                    TextInputFieldState ssnLastFourInputState = this._uiState.getValue().getSsnLastFourInputState();
                    if (Intrinsics.m123810e(fieldIdentifier, ssnLastFourInputState != null ? ssnLastFourInputState.getId() : null)) {
                        TextInputFieldState ssnLastFourInputState2 = applicationPrefillStateM190564b.getSsnLastFourInputState();
                        if (ssnLastFourInputState2 != null) {
                            String errorMessage2 = fieldError.getErrorMessage();
                            textInputFieldStateM175270D = ssnLastFourInputState2.m175270D((65471 & 1) != 0 ? ssnLastFourInputState2.id : null, (65471 & 2) != 0 ? ssnLastFourInputState2.initialValue : null, (65471 & 4) != 0 ? ssnLastFourInputState2.label : null, (65471 & 8) != 0 ? ssnLastFourInputState2.placeholder : null, (65471 & 16) != 0 ? ssnLastFourInputState2.required : false, (65471 & 32) != 0 ? ssnLastFourInputState2.readOnly : false, (65471 & 64) != 0 ? ssnLastFourInputState2.errorMessage : C53513x2.m167685f(errorMessage2 != null ? errorMessage2 : "", null, 2, null), (65471 & 128) != 0 ? ssnLastFourInputState2.enabled : false, (65471 & 256) != 0 ? ssnLastFourInputState2.inputType : null, (65471 & 512) != 0 ? ssnLastFourInputState2.instructions : null, (65471 & 1024) != 0 ? ssnLastFourInputState2.mask : null, (65471 & 2048) != 0 ? ssnLastFourInputState2.constraintHandler : null, (65471 & 4096) != 0 ? ssnLastFourInputState2.fieldValidationHandler : null, (65471 & Segment.SIZE) != 0 ? ssnLastFourInputState2.remoteValidationType : null, (65471 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? ssnLastFourInputState2.trailingIcon : null, (65471 & 32768) != 0 ? ssnLastFourInputState2.leadingIcon : null);
                        }
                        applicationPrefillStateM190564b = ApplicationPrefillState.m190564b(applicationPrefillStateM190564b, false, false, null, textInputFieldStateM175270D, null, 23, null);
                    }
                }
            } while (!interfaceC5597e0.compareAndSet(value, applicationPrefillStateM190564b));
        }
    }

    @NotNull
    /* renamed from: E3, reason: from getter */
    public final String getAcquisitionId() {
        return this.acquisitionId;
    }

    @NotNull
    /* renamed from: F3, reason: from getter */
    public final pa0 getCardType() {
        return this.cardType;
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC5605i0<EnumC25704c> m207288G3() {
        return this.focusEvent;
    }

    /* renamed from: H3 */
    public final String m207289H3() {
        TextInputFieldState phoneNumberInputState = this._uiState.getValue().getPhoneNumberInputState();
        String value = phoneNumberInputState != null ? phoneNumberInputState.getValue() : null;
        return value == null ? "" : value;
    }

    /* renamed from: I3 */
    public final CreditCardPrefillSendTextInput m207290I3() {
        return (CreditCardPrefillSendTextInput) this.prefillDataInput.getValue();
    }

    /* renamed from: J3 */
    public final String m207291J3() {
        TextInputFieldState ssnLastFourInputState = this._uiState.getValue().getSsnLastFourInputState();
        String value = ssnLastFourInputState != null ? ssnLastFourInputState.getValue() : null;
        return value == null ? "" : value;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC5625s0<ApplicationPrefillState> m207292K3() {
        return this.uiState;
    }

    /* renamed from: L3 */
    public final void m207293L3(CreditCardPrefillSendTextMutation.CreditCardPrefillSendText data) {
        if (data.getCreditCardApplicationFormError() != null) {
            m207294M3(data.getCreditCardApplicationFormError());
            return;
        }
        if (data.getNextScreen() == null) {
            m191095s3(InterfaceC20688b.c.f71365a);
        } else if (data.getNextScreen() == ja0.f193528m) {
            m191095s3(new InterfaceC20688b.NavigateToConfirmIdentityScreen(m207289H3(), null, 2, null));
        } else {
            m191095s3(InterfaceC20688b.c.f71365a);
        }
    }

    /* renamed from: M3 */
    public final void m207294M3(CreditCardPrefillSendTextMutation.CreditCardApplicationFormError serverValidationFormError) {
        CreditCardApplicationFormError creditCardApplicationFormError = serverValidationFormError.getCreditCardApplicationFormError();
        CreditCardApplicationFormError.ErrorBanner errorBanner = creditCardApplicationFormError.getErrorBanner();
        m207299S3(errorBanner != null ? errorBanner.getUiBanner() : null);
        m207283T3(creditCardApplicationFormError.m200532b());
    }

    /* renamed from: N3 */
    public final void m207295N3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
    }

    /* renamed from: O3 */
    public void m207296O3() {
        ApplicationPrefillState value;
        InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, ApplicationPrefillState.m190564b(value, !r1.getIsEarlyExitDialogVisible(), false, null, null, null, 30, null)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r6, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: Q3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m207297Q3(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof rv1.C66082b.d
            if (r0 == 0) goto L13
            r0 = r6
            rv1.b$d r0 = (rv1.C66082b.d) r0
            int r1 = r0.f265394g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f265394g = r1
            goto L18
        L13:
            rv1.b$d r0 = new rv1.b$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f265392e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f265394g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            goto L6c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f265391d
            rv1.b r5 = (rv1.C66082b) r5
            kotlin.ResultKt.m122984b(r6)
            goto L59
        L3c:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5.m207300U3()
            if (r6 == 0) goto L6f
            r5.m207298R3(r4)
            wt1.a r6 = r5.prefillRepository
            md0.v90 r2 = r5.m207290I3()
            r0.f265391d = r5
            r0.f265394g = r4
            java.lang.Object r6 = r6.mo113986a(r2, r0)
            if (r6 != r1) goto L59
            goto L6b
        L59:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            rv1.b$e r2 = new rv1.b$e
            r4 = 0
            r2.<init>(r4)
            r0.f265391d = r4
            r0.f265394g = r3
            java.lang.Object r5 = aw3.C5608k.m25696k(r6, r2, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L6f:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rv1.C66082b.m207297Q3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: R3 */
    public void m207298R3(boolean isLoading) {
        InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0 = this._uiState;
        while (true) {
            ApplicationPrefillState value = interfaceC5597e0.getValue();
            boolean z14 = isLoading;
            if (interfaceC5597e0.compareAndSet(value, ApplicationPrefillState.m190564b(value, false, z14, null, null, null, 29, null))) {
                return;
            } else {
                isLoading = z14;
            }
        }
    }

    /* renamed from: S3 */
    public final void m207299S3(UiBanner uiBanner) {
        if (uiBanner == null) {
            return;
        }
        InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0 = this._uiState;
        while (true) {
            ApplicationPrefillState value = interfaceC5597e0.getValue();
            UiBanner uiBanner2 = uiBanner;
            if (interfaceC5597e0.compareAndSet(value, ApplicationPrefillState.m190564b(value, false, false, null, null, uiBanner2, 15, null))) {
                return;
            } else {
                uiBanner = uiBanner2;
            }
        }
    }

    /* renamed from: U3 */
    public final boolean m207300U3() {
        TextInputFieldState phoneNumberInputState = this._uiState.getValue().getPhoneNumberInputState();
        Boolean boolValueOf = Boolean.valueOf(phoneNumberInputState != null ? phoneNumberInputState.validate() : true);
        TextInputFieldState ssnLastFourInputState = this._uiState.getValue().getSsnLastFourInputState();
        List listM123530q = C41063f.m123530q(boolValueOf, Boolean.valueOf(ssnLastFourInputState != null ? ssnLastFourInputState.validate() : true));
        if ((listM123530q instanceof Collection) && listM123530q.isEmpty()) {
            return true;
        }
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            if (!((Boolean) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // pv1.AbstractC61170a
    /* renamed from: q3 */
    public Event mo191093q3(@NotNull EnumC23119b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C28002a.f103803a.m83416a(event);
    }

    @Override // pv1.AbstractC61170a
    /* renamed from: u3 */
    public void mo191097u3() {
        ApplicationPrefillState value;
        InterfaceC5597e0<ApplicationPrefillState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, ApplicationPrefillState.m190564b(value, false, false, null, null, null, 30, null)));
    }
}
