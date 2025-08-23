package qv1;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import cu1.InterfaceC20688b;
import dt1.EnumC23119b;
import du3.C23268a;
import et1.C25618a;
import java.util.ArrayList;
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
import kotlin.collections.C41064g;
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
import md0.CreditCardConfirmIdentityRequestCodeInput;
import md0.CreditCardConfirmIdentitySendCodeInput;
import md0.GraphQLPairInput;
import md0.ja0;
import nu1.TextInputFieldState;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot1.InterfaceC58334a;
import p699wb.CreditCardApplicationConfirmIdentityScreenQuery;
import p699wb.CreditCardConfirmIdentityRequestCodeMutation;
import p699wb.CreditCardConfirmIdentitySendCodeMutation;
import pu1.ConfirmIdentityState;
import pu1.InterfaceC61003c;
import pv1.AbstractC61170a;
import re.CreditCardApplicationFormError;
import re.CreditCardConfirmIdentitySendCodeResponse;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vt1.InterfaceC78321a;

/* compiled from: OKCCConfirmIdentityViewModel.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001aB9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010 *\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020$¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u00103J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u00020$H\u0016¢\u0006\u0004\b6\u00101J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR \u0010V\u001a\b\u0012\u0004\u0012\u00020M0Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006b"}, m122960d2 = {"Lqv1/b;", "Lpv1/a;", "Lwb/q$c;", "data", "Ltz2/v;", "tracking", "", "acquisitionId", "Lvt1/a;", "confirmIdentityRepository", "Lot1/a;", "inputFieldStateFactory", "<init>", "(Lwb/q$c;Ltz2/v;Ljava/lang/String;Lvt1/a;Lot1/a;)V", "", "Q3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P3", "Lwb/y$b;", "K3", "(Lwb/y$b;)V", "Lwb/z$b;", "L3", "(Lwb/z$b;)V", "Lre/gl;", "serverValidationFormError", "M3", "(Lre/gl;)V", "Lmd0/ja0;", "nextScreen", "J3", "(Lmd0/ja0;)V", "", "Lre/gl$b;", "U3", "(Ljava/util/List;)V", "", "V3", "()Z", "Lre/en;", "Lmd0/df1;", "F3", "(Lre/en;)Ljava/util/List;", "Lke/h3;", "uiBanner", "T3", "(Lke/h3;)V", "isVisible", "R3", "(Z)V", "N3", "()V", "u3", "isLoading", "S3", "Ldt1/b;", "event", "Lcom/eg/clickstream/Event;", "q3", "(Ldt1/b;)Lcom/eg/clickstream/Event;", "j", "Lwb/q$c;", "getData", "()Lwb/q$c;", "k", "Ltz2/v;", "getTracking", "()Ltz2/v;", "l", "Ljava/lang/String;", "getAcquisitionId", "()Ljava/lang/String;", "m", "Lvt1/a;", "getConfirmIdentityRepository", "()Lvt1/a;", "Law3/e0;", "Lpu1/b;", "n", "Law3/e0;", "_uiState", "Law3/s0;", "o", "Law3/s0;", "I3", "()Law3/s0;", "uiState", "Lmd0/s80;", "p", "Lkotlin/Lazy;", "G3", "()Lmd0/s80;", "requestNewCodeInput", "Lmd0/v80;", "H3", "()Lmd0/v80;", "sendCodeDataInput", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qv1.b */
/* loaded from: classes18.dex */
public final class C63242b extends AbstractC61170a {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen data;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String acquisitionId;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC78321a confirmIdentityRepository;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ConfirmIdentityState> _uiState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ConfirmIdentityState> uiState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy requestNewCodeInput;

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qv1.b$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public a(Object obj) {
            super(1, obj, C63242b.class, "submitSecurityCode", "submitSecurityCode(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C63242b) this.receiver).m196655Q3(continuation);
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qv1.b$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public b(Object obj) {
            super(1, obj, C63242b.class, "requestNewSecurityCode", "requestNewSecurityCode(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C63242b) this.receiver).m196654P3(continuation);
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lqv1/b$c;", "", "Lwb/q$c;", "data", "Ltz2/v;", "tracking", "", "acquisitionId", "Lvt1/a;", "confirmIdentityRepository", "Lqv1/b;", "create", "(Lwb/q$c;Ltz2/v;Ljava/lang/String;Lvt1/a;)Lqv1/b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qv1.b$c */
    public interface c {
        @NotNull
        C63242b create(@NotNull CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen data, @NotNull InterfaceC74590v tracking, @NotNull String acquisitionId, @NotNull InterfaceC78321a confirmIdentityRepository);
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qv1.b$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f252214a;

        static {
            int[] iArr = new int[ja0.values().length];
            try {
                iArr[ja0.f193522g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ja0.f193523h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ja0.f193528m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f252214a = iArr;
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.confirmidentity.OKCCConfirmIdentityViewModel", m123675f = "OKCCConfirmIdentityViewModel.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE, TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "requestNewSecurityCode")
    /* renamed from: qv1.b$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f252215d;

        /* renamed from: e */
        public /* synthetic */ Object f252216e;

        /* renamed from: g */
        public int f252218g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f252216e = obj;
            this.f252218g |= Integer.MIN_VALUE;
            return C63242b.this.m196654P3(this);
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwb/y$c;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.confirmidentity.OKCCConfirmIdentityViewModel$requestNewSecurityCode$2", m123675f = "OKCCConfirmIdentityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qv1.b$f */
    public static final class f extends SuspendLambda implements Function2<AbstractC76863d<? extends CreditCardConfirmIdentityRequestCodeMutation.Data>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f252219d;

        /* renamed from: e */
        public /* synthetic */ Object f252220e;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = C63242b.this.new f(continuation);
            fVar.f252220e = obj;
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends CreditCardConfirmIdentityRequestCodeMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<CreditCardConfirmIdentityRequestCodeMutation.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CreditCardConfirmIdentityRequestCodeMutation.CreditCardConfirmIdentityRequestCode creditCardConfirmIdentityRequestCode;
            CreditCardApplicationFormError creditCardApplicationFormError;
            C23268a.m68194g();
            if (this.f252219d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f252220e;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                C63242b.this.m196657S3(false);
                C63242b.this.m196651K3(((CreditCardConfirmIdentityRequestCodeMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getCreditCardConfirmIdentityRequestCode());
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                C63242b.this.m196657S3(false);
                CreditCardConfirmIdentityRequestCodeMutation.Data data = (CreditCardConfirmIdentityRequestCodeMutation.Data) ((AbstractC76863d.Error) abstractC76863d).mo240752a();
                if (data != null && (creditCardConfirmIdentityRequestCode = data.getCreditCardConfirmIdentityRequestCode()) != null && (creditCardApplicationFormError = creditCardConfirmIdentityRequestCode.getCreditCardApplicationFormError()) != null) {
                    C63242b.this.m196641M3(creditCardApplicationFormError);
                }
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                C63242b.this.m196657S3(true);
            }
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<CreditCardConfirmIdentityRequestCodeMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((f) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.confirmidentity.OKCCConfirmIdentityViewModel", m123675f = "OKCCConfirmIdentityViewModel.kt", m123676l = {75, 75}, m123677m = "submitSecurityCode")
    /* renamed from: qv1.b$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f252222d;

        /* renamed from: e */
        public /* synthetic */ Object f252223e;

        /* renamed from: g */
        public int f252225g;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f252223e = obj;
            this.f252225g |= Integer.MIN_VALUE;
            return C63242b.this.m196655Q3(this);
        }
    }

    /* compiled from: OKCCConfirmIdentityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwb/z$c;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.confirmidentity.OKCCConfirmIdentityViewModel$submitSecurityCode$2", m123675f = "OKCCConfirmIdentityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qv1.b$h */
    public static final class h extends SuspendLambda implements Function2<AbstractC76863d<? extends CreditCardConfirmIdentitySendCodeMutation.Data>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f252226d;

        /* renamed from: e */
        public /* synthetic */ Object f252227e;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = C63242b.this.new h(continuation);
            hVar.f252227e = obj;
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends CreditCardConfirmIdentitySendCodeMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<CreditCardConfirmIdentitySendCodeMutation.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f252226d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f252227e;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                C63242b.this.m196657S3(false);
                C63242b.this.m196652L3(((CreditCardConfirmIdentitySendCodeMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getCreditCardConfirmIdentitySendCode());
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                C63242b.this.m196657S3(false);
                C63242b.this.m191095s3(InterfaceC20688b.c.f71365a);
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                C63242b.this.m196657S3(true);
            }
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<CreditCardConfirmIdentitySendCodeMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((h) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63242b(@NotNull CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen data, @NotNull InterfaceC74590v tracking, @NotNull String acquisitionId, @NotNull InterfaceC78321a confirmIdentityRepository, @NotNull InterfaceC58334a inputFieldStateFactory) {
        ConfirmIdentityState value;
        super(tracking);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(confirmIdentityRepository, "confirmIdentityRepository");
        Intrinsics.checkNotNullParameter(inputFieldStateFactory, "inputFieldStateFactory");
        this.data = data;
        this.tracking = tracking;
        this.acquisitionId = acquisitionId;
        this.confirmIdentityRepository = confirmIdentityRepository;
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0M25784a = C5629u0.m25784a(new ConfirmIdentityState(false, false, false, null, null, 31, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.requestNewCodeInput = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: qv1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C63242b.m196642O3(this.f252206d);
            }
        });
        InterfaceC42177a interfaceC42177aM182570a = InterfaceC58334a.a.m182570a(inputFieldStateFactory, data.getSecurityCode().get__typename(), null, data.getSecurityCode().getEgdsCreditCardApplicationNumberInputField(), 2, null);
        TextInputFieldState textInputFieldState = interfaceC42177aM182570a instanceof TextInputFieldState ? (TextInputFieldState) interfaceC42177aM182570a : null;
        do {
            value = interfaceC5597e0M25784a.getValue();
        } while (!interfaceC5597e0M25784a.compareAndSet(value, ConfirmIdentityState.m190571b(value, false, false, false, textInputFieldState, null, 23, null)));
        m191094r3(TuplesKt.m122991a(InterfaceC61003c.b.f242758a, new a(this)), TuplesKt.m122991a(InterfaceC61003c.a.f242757a, new b(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M3 */
    public final void m196641M3(CreditCardApplicationFormError serverValidationFormError) {
        CreditCardApplicationFormError.ErrorBanner errorBanner = serverValidationFormError.getErrorBanner();
        m196658T3(errorBanner != null ? errorBanner.getUiBanner() : null);
        m196643U3(serverValidationFormError.m200532b());
        m191100x3(EnumC23119b.f80541o);
    }

    /* renamed from: O3 */
    public static final CreditCardConfirmIdentityRequestCodeInput m196642O3(C63242b c63242b) {
        return new CreditCardConfirmIdentityRequestCodeInput(c63242b.acquisitionId);
    }

    /* renamed from: U3 */
    private final void m196643U3(List<CreditCardApplicationFormError.FieldError> serverValidationFormError) {
        ConfirmIdentityState value;
        ConfirmIdentityState confirmIdentityStateM190571b;
        for (CreditCardApplicationFormError.FieldError fieldError : serverValidationFormError) {
            InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
            do {
                value = interfaceC5597e0.getValue();
                confirmIdentityStateM190571b = value;
                String fieldIdentifier = fieldError.getFieldIdentifier();
                TextInputFieldState securityCodeInputState = this._uiState.getValue().getSecurityCodeInputState();
                TextInputFieldState textInputFieldStateM175270D = null;
                if (Intrinsics.m123810e(fieldIdentifier, securityCodeInputState != null ? securityCodeInputState.getId() : null)) {
                    TextInputFieldState securityCodeInputState2 = confirmIdentityStateM190571b.getSecurityCodeInputState();
                    if (securityCodeInputState2 != null) {
                        String errorMessage = fieldError.getErrorMessage();
                        if (errorMessage == null) {
                            errorMessage = "";
                        }
                        textInputFieldStateM175270D = securityCodeInputState2.m175270D((65471 & 1) != 0 ? securityCodeInputState2.id : null, (65471 & 2) != 0 ? securityCodeInputState2.initialValue : null, (65471 & 4) != 0 ? securityCodeInputState2.label : null, (65471 & 8) != 0 ? securityCodeInputState2.placeholder : null, (65471 & 16) != 0 ? securityCodeInputState2.required : false, (65471 & 32) != 0 ? securityCodeInputState2.readOnly : false, (65471 & 64) != 0 ? securityCodeInputState2.errorMessage : C53513x2.m167685f(errorMessage, null, 2, null), (65471 & 128) != 0 ? securityCodeInputState2.enabled : false, (65471 & 256) != 0 ? securityCodeInputState2.inputType : null, (65471 & 512) != 0 ? securityCodeInputState2.instructions : null, (65471 & 1024) != 0 ? securityCodeInputState2.mask : null, (65471 & 2048) != 0 ? securityCodeInputState2.constraintHandler : null, (65471 & 4096) != 0 ? securityCodeInputState2.fieldValidationHandler : null, (65471 & Segment.SIZE) != 0 ? securityCodeInputState2.remoteValidationType : null, (65471 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? securityCodeInputState2.trailingIcon : null, (65471 & 32768) != 0 ? securityCodeInputState2.leadingIcon : null);
                    }
                    confirmIdentityStateM190571b = ConfirmIdentityState.m190571b(confirmIdentityStateM190571b, false, false, false, textInputFieldStateM175270D, null, 23, null);
                }
            } while (!interfaceC5597e0.compareAndSet(value, confirmIdentityStateM190571b));
        }
    }

    /* renamed from: F3 */
    public final List<GraphQLPairInput> m196646F3(CreditCardConfirmIdentitySendCodeResponse creditCardConfirmIdentitySendCodeResponse) {
        List<CreditCardConfirmIdentitySendCodeResponse.ApplicationFormPrefillInfo> listM200166a = creditCardConfirmIdentitySendCodeResponse.m200166a();
        if (listM200166a == null) {
            return null;
        }
        List<CreditCardConfirmIdentitySendCodeResponse.ApplicationFormPrefillInfo> list = listM200166a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CreditCardConfirmIdentitySendCodeResponse.ApplicationFormPrefillInfo applicationFormPrefillInfo : list) {
            arrayList.add(new GraphQLPairInput(applicationFormPrefillInfo.getOnGraphQLPair().getKey(), applicationFormPrefillInfo.getOnGraphQLPair().getValue()));
        }
        return arrayList;
    }

    /* renamed from: G3 */
    public final CreditCardConfirmIdentityRequestCodeInput m196647G3() {
        return (CreditCardConfirmIdentityRequestCodeInput) this.requestNewCodeInput.getValue();
    }

    /* renamed from: H3 */
    public final CreditCardConfirmIdentitySendCodeInput m196648H3() {
        String str = this.acquisitionId;
        TextInputFieldState securityCodeInputState = this._uiState.getValue().getSecurityCodeInputState();
        String value = securityCodeInputState != null ? securityCodeInputState.getValue() : null;
        if (value == null) {
            value = "";
        }
        return new CreditCardConfirmIdentitySendCodeInput(str, value);
    }

    @NotNull
    /* renamed from: I3 */
    public final InterfaceC5625s0<ConfirmIdentityState> m196649I3() {
        return this.uiState;
    }

    /* renamed from: J3 */
    public final void m196650J3(ja0 nextScreen) {
        int i14 = nextScreen == null ? -1 : d.f252214a[nextScreen.ordinal()];
        if (i14 == 1) {
            m191095s3(new InterfaceC20688b.NavigateToApplicationFormScreen(null, 1, null));
        } else if (i14 == 2) {
            m191095s3(InterfaceC20688b.c.f71365a);
        } else {
            if (i14 != 3) {
                return;
            }
            m196656R3(true);
        }
    }

    /* renamed from: K3 */
    public final void m196651K3(CreditCardConfirmIdentityRequestCodeMutation.CreditCardConfirmIdentityRequestCode data) {
        if (data.getCreditCardConfirmIdentityRequestCodeResponse() != null) {
            m196650J3(data.getCreditCardConfirmIdentityRequestCodeResponse().getNextScreen());
        } else if (data.getCreditCardApplicationFormError() != null) {
            m196641M3(data.getCreditCardApplicationFormError());
        }
    }

    /* renamed from: L3 */
    public final void m196652L3(CreditCardConfirmIdentitySendCodeMutation.CreditCardConfirmIdentitySendCode data) {
        if (data.getCreditCardConfirmIdentitySendCodeResponse() != null) {
            m191095s3(new InterfaceC20688b.NavigateToApplicationFormScreen(m196646F3(data.getCreditCardConfirmIdentitySendCodeResponse())));
        } else if (data.getCreditCardApplicationFormError() != null) {
            m196641M3(data.getCreditCardApplicationFormError());
        }
    }

    /* renamed from: N3 */
    public void m196653N3() {
        ConfirmIdentityState value;
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, ConfirmIdentityState.m190571b(value, !r1.getIsEarlyExitDialogVisible(), false, false, null, null, 30, null)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r6, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: P3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m196654P3(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof qv1.C63242b.e
            if (r0 == 0) goto L13
            r0 = r6
            qv1.b$e r0 = (qv1.C63242b.e) r0
            int r1 = r0.f252218g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f252218g = r1
            goto L18
        L13:
            qv1.b$e r0 = new qv1.b$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f252216e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f252218g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            goto L66
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f252215d
            qv1.b r5 = (qv1.C63242b) r5
            kotlin.ResultKt.m122984b(r6)
            goto L53
        L3c:
            kotlin.ResultKt.m122984b(r6)
            r5.m196657S3(r4)
            vt1.a r6 = r5.confirmIdentityRepository
            md0.s80 r2 = r5.m196647G3()
            r0.f252215d = r5
            r0.f252218g = r4
            java.lang.Object r6 = r6.mo106112b(r2, r0)
            if (r6 != r1) goto L53
            goto L65
        L53:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            qv1.b$f r2 = new qv1.b$f
            r4 = 0
            r2.<init>(r4)
            r0.f252215d = r4
            r0.f252218g = r3
            java.lang.Object r5 = aw3.C5608k.m25696k(r6, r2, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: qv1.C63242b.m196654P3(kotlin.coroutines.Continuation):java.lang.Object");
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
    public final java.lang.Object m196655Q3(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof qv1.C63242b.g
            if (r0 == 0) goto L13
            r0 = r6
            qv1.b$g r0 = (qv1.C63242b.g) r0
            int r1 = r0.f252225g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f252225g = r1
            goto L18
        L13:
            qv1.b$g r0 = new qv1.b$g
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f252223e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f252225g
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
            java.lang.Object r5 = r0.f252222d
            qv1.b r5 = (qv1.C63242b) r5
            kotlin.ResultKt.m122984b(r6)
            goto L59
        L3c:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5.m196659V3()
            if (r6 == 0) goto L6f
            r5.m196657S3(r4)
            vt1.a r6 = r5.confirmIdentityRepository
            md0.v80 r2 = r5.m196648H3()
            r0.f252222d = r5
            r0.f252225g = r4
            java.lang.Object r6 = r6.mo106111a(r2, r0)
            if (r6 != r1) goto L59
            goto L6b
        L59:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            qv1.b$h r2 = new qv1.b$h
            r4 = 0
            r2.<init>(r4)
            r0.f252222d = r4
            r0.f252225g = r3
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
        throw new UnsupportedOperationException("Method not decompiled: qv1.C63242b.m196655Q3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: R3 */
    public final void m196656R3(boolean isVisible) {
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
        while (true) {
            ConfirmIdentityState value = interfaceC5597e0.getValue();
            boolean z14 = isVisible;
            if (interfaceC5597e0.compareAndSet(value, ConfirmIdentityState.m190571b(value, false, false, z14, null, null, 27, null))) {
                return;
            } else {
                isVisible = z14;
            }
        }
    }

    /* renamed from: S3 */
    public void m196657S3(boolean isLoading) {
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
        while (true) {
            ConfirmIdentityState value = interfaceC5597e0.getValue();
            boolean z14 = isLoading;
            if (interfaceC5597e0.compareAndSet(value, ConfirmIdentityState.m190571b(value, false, z14, false, null, null, 29, null))) {
                return;
            } else {
                isLoading = z14;
            }
        }
    }

    /* renamed from: T3 */
    public final void m196658T3(UiBanner uiBanner) {
        if (uiBanner == null) {
            return;
        }
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
        while (true) {
            ConfirmIdentityState value = interfaceC5597e0.getValue();
            UiBanner uiBanner2 = uiBanner;
            if (interfaceC5597e0.compareAndSet(value, ConfirmIdentityState.m190571b(value, false, false, false, null, uiBanner2, 15, null))) {
                return;
            } else {
                uiBanner = uiBanner2;
            }
        }
    }

    /* renamed from: V3 */
    public final boolean m196659V3() {
        TextInputFieldState securityCodeInputState = this._uiState.getValue().getSecurityCodeInputState();
        if (securityCodeInputState != null) {
            return securityCodeInputState.validate();
        }
        return true;
    }

    @Override // pv1.AbstractC61170a
    /* renamed from: q3 */
    public Event mo191093q3(@NotNull EnumC23119b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C25618a.f92617a.m76176a(event);
    }

    @Override // pv1.AbstractC61170a
    /* renamed from: u3 */
    public void mo191097u3() {
        ConfirmIdentityState value;
        InterfaceC5597e0<ConfirmIdentityState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, ConfirmIdentityState.m190571b(value, false, false, false, null, null, 30, null)));
    }
}
