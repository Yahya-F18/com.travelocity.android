package nn1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.StableHeightLayoutKt;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37250l1;
import jm1.C37256n;
import jm1.C37257n0;
import jm1.C37259o;
import jm1.C37276t1;
import jm1.C37282v1;
import jm1.EnumC37216d;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.xx1;
import nn1.C55610r1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import on1.C57968b;
import on1.EnumC57967a;
import org.jetbrains.annotations.NotNull;
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import pn1.C60626r;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: LoyaltySaveYourWayModule.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001as\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Luz2/d;", "Lqh/a$f;", "result", "Lkotlin/Function1;", "", "", "onShowToast", "checkoutSessionId", "Lma/w0;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lnn1/w1;", "loyaltySYWViewModel", "Liz2/c;", "refreshDataAction", "g", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Luz2/d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lma/w0;Lnn1/w1;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "Lkotlin/Function0;", "onModuleRefreshRequested", "l", "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.r1 */
/* loaded from: classes18.dex */
public final class C55610r1 {

    /* compiled from: LoyaltySaveYourWayModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayModuleKt$LoyaltySaveYourWayModule$1$1", m123675f = "LoyaltySaveYourWayModule.kt", m123676l = {80}, m123677m = "invokeSuspend")
    /* renamed from: nn1.r1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220289d;

        /* renamed from: e */
        public final /* synthetic */ C55625w1 f220290e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f220291f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f220292g;

        /* compiled from: LoyaltySaveYourWayModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nn1.r1$a$a, reason: collision with other inner class name */
        public static final class C90007a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<EnumC57967a, Unit> f220293d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f220294e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90007a(Function1<? super EnumC57967a, Unit> function1, Function1<? super String, Unit> function12) {
                this.f220293d = function1;
                this.f220294e = function12;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                this.f220293d.invoke(EnumC57967a.f230527r);
                this.f220294e.invoke(str);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C55625w1 c55625w1, Function1<? super EnumC57967a, Unit> function1, Function1<? super String, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220290e = c55625w1;
            this.f220291f = function1;
            this.f220292g = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220290e, this.f220291f, this.f220292g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220289d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0M173526y3 = this.f220290e.m173526y3();
                C90007a c90007a = new C90007a(this.f220291f, this.f220292g);
                this.f220289d = 1;
                if (interfaceC5605i0M173526y3.collect(c90007a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltySaveYourWayModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayModuleKt$LoyaltySaveYourWayModule$2$1", m123675f = "LoyaltySaveYourWayModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.r1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220295d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f220296e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f220297f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f220298g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f220296e = interfaceC77835d;
            this.f220297f = interfaceC84103o0;
            this.f220298g = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m173488n(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f220296e, this.f220297f, this.f220298g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220295d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f220296e;
            InterfaceC84103o0 interfaceC84103o0 = this.f220297f;
            final InterfaceC35841c interfaceC35841c = this.f220298g;
            C55610r1.m173482l(interfaceC77835d, interfaceC84103o0, new Function0() { // from class: nn1.s1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C55610r1.b.m173488n(interfaceC35841c);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltySaveYourWayModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nn1.r1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> f220299d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f220300e;

        /* renamed from: f */
        public final /* synthetic */ String f220301f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<xx1> f220302g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f220303h;

        /* renamed from: i */
        public final /* synthetic */ C55625w1 f220304i;

        /* renamed from: j */
        public final /* synthetic */ ContextInput f220305j;

        /* renamed from: k */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f220306k;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> abstractC76863d, InterfaceC74589u interfaceC74589u, String str, AbstractC46506w0<? extends xx1> abstractC46506w0, Modifier modifier, C55625w1 c55625w1, ContextInput contextInput, Function1<? super EnumC57967a, Unit> function1) {
            this.f220299d = abstractC76863d;
            this.f220300e = interfaceC74589u;
            this.f220301f = str;
            this.f220302g = abstractC46506w0;
            this.f220303h = modifier;
            this.f220304i = c55625w1;
            this.f220305j = contextInput;
            this.f220306k = function1;
        }

        /* renamed from: a */
        public final void m173489a(InterfaceC3048a interfaceC3048a, int i14) {
            List listM123527n;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(820254522, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayModule.<anonymous> (LoyaltySaveYourWayModule.kt:92)");
            }
            AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> abstractC76863d = this.f220299d;
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-1526128431);
                interfaceC3048a.mo12262r();
                C37256n c37256n = C37256n.f143137a;
                InterfaceC74589u interfaceC74589u = this.f220300e;
                String str = this.f220301f;
                xx1 xx1VarM146515a = this.f220302g.m146515a();
                if (xx1VarM146515a == null) {
                    xx1VarM146515a = xx1.f206408l;
                }
                xx1 xx1Var = xx1VarM146515a;
                List<EGError> listM240754c = ((AbstractC76863d.Error) this.f220299d).m240754c();
                if (listM240754c != null) {
                    List<EGError> list = listM240754c;
                    listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        listM123527n.add(((EGError) it.next()).getMessage());
                    }
                } else {
                    listM123527n = C41063f.m123527n();
                }
                List list2 = listM123527n;
                String message = ((AbstractC76863d.Error) this.f220299d).getThrowable().getMessage();
                if (message == null) {
                    message = "unknown_error";
                }
                C37256n.m111425c(c37256n, interfaceC74589u, new ModuleErrorEvent("LOYALTY_SAVE_YOUR_WAY_MODULE", null, null, str, xx1Var, null, list2, message, 0, null, false, 1830, null), null, 4, null);
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(-1525504246);
                C37257n0.m111430b(C2043r1.m7574i(C2043r1.m7573h(this.f220303h, 0.0f, 1, null), C18518c.f60317a.m48263T4(interfaceC3048a, C18518c.f60318b)), null, interfaceC3048a, 0, 2);
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                    interfaceC3048a.mo12271u(-1711798608);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1525261640);
                C60626r.m189299v(((LoyaltyEarnCalculationDetailsQuery.Data) ((AbstractC76863d.Success) this.f220299d).mo240752a()).getLoyaltyEarnCalculationDetails(), C2043r1.m7573h(this.f220303h, 0.0f, 1, null), this.f220304i, this.f220305j, this.f220301f, this.f220302g, this.f220306k, this.f220300e, interfaceC3048a, 1572864);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173489a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltySaveYourWayModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.r1$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f220307a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143032r.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37216d.f143024j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37216d.f143029o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC37216d.f143028n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC37216d.f143037w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f220307a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m173477g(Modifier modifier, ContextInput contextInput, @NotNull final AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> result, @NotNull final Function1<? super String, Unit> onShowToast, @NotNull final String checkoutSessionId, AbstractC46506w0<? extends xx1> abstractC46506w0, C55625w1 c55625w1, InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ContextInput contextInputM209675E;
        AbstractC46506w0<? extends xx1> abstractC46506w0M146517a;
        C55625w1 c55625w12;
        InterfaceC35841c interfaceC35841c2;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        int i17;
        C55625w1 c55625w13;
        final AbstractC46506w0<? extends xx1> abstractC46506w02;
        int i18;
        C55625w1 c55625w14;
        InterfaceC35841c interfaceC35841c3;
        final Modifier modifier4;
        final InterfaceC35841c interfaceC35841c4;
        final AbstractC46506w0<? extends xx1> abstractC46506w03;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(681155445);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                contextInputM209675E = contextInput;
                int i24 = interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) ? 32 : 16;
                i16 |= i24;
            } else {
                contextInputM209675E = contextInput;
            }
            i16 |= i24;
        } else {
            contextInputM209675E = contextInput;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onShowToast) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            if ((i15 & 32) == 0) {
                abstractC46506w0M146517a = abstractC46506w0;
                int i25 = interfaceC3048aMo12172C.mo12203Q(abstractC46506w0M146517a) ? 131072 : 65536;
                i16 |= i25;
            } else {
                abstractC46506w0M146517a = abstractC46506w0;
            }
            i16 |= i25;
        } else {
            abstractC46506w0M146517a = abstractC46506w0;
        }
        if ((1572864 & i14) == 0) {
            if ((i15 & 64) == 0) {
                c55625w12 = c55625w1;
                int i26 = interfaceC3048aMo12172C.mo12203Q(c55625w12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
                i16 |= i26;
            } else {
                c55625w12 = c55625w1;
            }
            i16 |= i26;
        } else {
            c55625w12 = c55625w1;
        }
        int i27 = i15 & 128;
        if (i27 != 0) {
            i16 |= 12582912;
            interfaceC35841c2 = interfaceC35841c;
        } else {
            interfaceC35841c2 = interfaceC35841c;
            if ((i14 & 12582912) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c2) ? 8388608 : 4194304;
            }
        }
        if ((i16 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            abstractC46506w03 = abstractC46506w0M146517a;
            interfaceC35841c4 = interfaceC35841c2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                modifier3 = i19 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 2) != 0) {
                    contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
                    i16 &= -113;
                }
                if ((i15 & 32) != 0) {
                    abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
                    i16 &= -458753;
                }
                if ((i15 & 64) != 0) {
                    C4095g1.c cVarM173528a = C55625w1.INSTANCE.m173528a();
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    i17 = i27;
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55625w1.class), interfaceC4101i1M258235a, "LOYALTY_SAVE_YOUR_WAY_VIEWMODEL_KEY", cVarM173528a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 384, 0);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12221Z();
                    c55625w13 = (C55625w1) abstractC4086d1M258242e;
                    i16 &= -3670017;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i17 = i27;
                    c55625w13 = c55625w12;
                }
                if (i17 != 0) {
                    C55625w1 c55625w15 = c55625w13;
                    interfaceC35841c3 = C37250l1.f143121a;
                    abstractC46506w02 = abstractC46506w0M146517a;
                    i18 = i16;
                    c55625w14 = c55625w15;
                } else {
                    abstractC46506w02 = abstractC46506w0M146517a;
                    i18 = i16;
                    c55625w14 = c55625w13;
                    interfaceC35841c3 = interfaceC35841c;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                if ((i15 & 32) != 0) {
                    i16 &= -458753;
                }
                if ((i15 & 64) != 0) {
                    i16 &= -3670017;
                }
                interfaceC35841c3 = interfaceC35841c;
                modifier3 = modifier2;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                abstractC46506w02 = abstractC46506w0M146517a;
                i18 = i16;
                c55625w14 = c55625w12;
            }
            interfaceC3048a2.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(681155445, i18, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayModule (LoyaltySaveYourWayModule.kt:58)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a2.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifier5 = modifier3;
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a2.mo12231e(C66903q.m209721T());
            interfaceC3048a2.mo12271u(-981417840);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            ContextInput contextInput2 = contextInputM209675E;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: nn1.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55610r1.m173478h(abstractC46506w02, checkoutSessionId, tracking, (EnumC57967a) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12271u(-981403039);
            AbstractC46506w0<? extends xx1> abstractC46506w04 = abstractC46506w02;
            boolean zMo12203Q = ((i18 & 7168) == 2048) | interfaceC3048a2.mo12203Q(c55625w14);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(c55625w14, function1, onShowToast, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a2, 6);
            interfaceC3048a2.mo12271u(-981395215);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(interfaceC77835d) | interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(interfaceC35841c3);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(interfaceC77835d, coroutineScope, interfaceC35841c3, null);
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048a2, 6);
            interfaceC3048a2.mo12271u(-981389005);
            boolean z14 = (i18 & 896) == 256 || ((i18 & 512) != 0 && interfaceC3048a2.mo12203Q(result));
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: nn1.m1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C55610r1.m173479i(result));
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            contextInputM209675E = contextInput2;
            c55625w12 = c55625w14;
            StableHeightLayoutKt.m35714b((Function0) objMo12199O5, null, C76975c.m241308e(820254522, true, new c(result, interfaceC74589u, checkoutSessionId, abstractC46506w04, modifier5, c55625w14, contextInputM209675E, function1), interfaceC3048a2, 54), interfaceC3048a2, 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier5;
            interfaceC35841c4 = interfaceC35841c3;
            abstractC46506w03 = abstractC46506w04;
        }
        final ContextInput contextInput3 = contextInputM209675E;
        final C55625w1 c55625w16 = c55625w12;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55610r1.m173480j(modifier4, contextInput3, result, onShowToast, checkoutSessionId, abstractC46506w03, c55625w16, interfaceC35841c4, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m173478h(AbstractC46506w0 abstractC46506w0, String str, InterfaceC74590v interfaceC74590v, EnumC57967a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        xx1 xx1Var = (xx1) abstractC46506w0.m146515a();
        String strName = xx1Var != null ? xx1Var.name() : null;
        xx1 xx1Var2 = (xx1) abstractC46506w0.m146515a();
        if (xx1Var2 == null) {
            xx1Var2 = xx1.f206411o;
        }
        InterfaceC74590v.a.m234671e(interfaceC74590v, C57968b.m181277b(event, null, str, xx1Var2, 2, null), strName, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m173479i(AbstractC76863d abstractC76863d) {
        return abstractC76863d instanceof AbstractC76863d.Success;
    }

    /* renamed from: j */
    public static final Unit m173480j(Modifier modifier, ContextInput contextInput, AbstractC76863d abstractC76863d, Function1 function1, String str, AbstractC46506w0 abstractC46506w0, C55625w1 c55625w1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173477g(modifier, contextInput, abstractC76863d, function1, str, abstractC46506w0, c55625w1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m173482l(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Function0<Unit> function0) {
        Function1 function1 = new Function1() { // from class: nn1.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55610r1.m173483m(function0, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        Function1 function12 = new Function1() { // from class: nn1.p1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55610r1.m173484n(function0, (C37282v1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37282v1.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
        Function1 function13 = new Function1() { // from class: nn1.q1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55610r1.m173485o(function0, (C37259o) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37259o.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
    }

    /* renamed from: m */
    public static final Unit m173483m(Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = d.f220307a[signal.getPayload().getSignal().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m173484n(Function0 function0, C37282v1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        String signalUrn = signal.getPayload().getSignalUrn();
        if (Intrinsics.m123810e(signalUrn, "urn:expe:taxo:checkout:signal:financial-adjustment-applied") || Intrinsics.m123810e(signalUrn, "urn:expe:taxo:checkout:signal:financial-adjustment-removed")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m173485o(Function0 function0, C37259o signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
