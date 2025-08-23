package ap1;

import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ap1.C5031h;
import cd3.AbstractC7990d;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import du3.C23268a;
import iz2.InterfaceC35841c;
import jm1.C37264p1;
import jm1.C37270r1;
import jm1.C37273s1;
import jm1.C37276t1;
import jm1.ConflictBottomSheetData;
import jm1.EnumC37216d;
import jm1.PaymentConflictSignalPayload;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import p287hd.PaymentConflictingSheetQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yo1.C85797b;
import za3.C87004d;

/* compiled from: PaymentMethodConflictBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e²\u0006\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lhd/a$d;", "result", "Lap1/s;", "bottomSheetViewModel", "Liz2/c;", "refreshDataAction", "", "k", "(Luz2/d;Lap1/s;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lcq1/j;", "bottomSheetDialogHelper", "", "isPaymentMethodSelected", "Lkotlin/Function0;", "updateOnPaymentMethodSelected", "y", "(Lcq1/j;Lap1/s;ZLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function1;", "onPaymentOptionSelected", "z", "(Landroidx/compose/material/f2;Lcq1/j;Lap1/s;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ljm1/b0;", "data", "g", "(Ljm1/b0;Lxv3/o0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap1.h */
/* loaded from: classes18.dex */
public final class C5031h {

    /* compiled from: PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.PaymentMethodConflictBottomSheetKt$PaymentMethodConflictBottomSheet$1$1", m123675f = "PaymentMethodConflictBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ap1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f27345d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<PaymentConflictingSheetQuery.Data> f27346e;

        /* renamed from: f */
        public final /* synthetic */ C5042s f27347f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC76863d<PaymentConflictingSheetQuery.Data> abstractC76863d, C5042s c5042s, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27346e = abstractC76863d;
            this.f27347f = c5042s;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f27346e, this.f27347f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f27345d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d<PaymentConflictingSheetQuery.Data> abstractC76863d = this.f27346e;
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                this.f27347f.m23830A3(C85797b.f353854a.m269397a());
            } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f27347f.m23830A3((PaymentConflictingSheetQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.PaymentMethodConflictBottomSheetKt$PaymentMethodConflictBottomSheet$2$1", m123675f = "PaymentMethodConflictBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ap1.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f27348d;

        /* renamed from: e */
        public /* synthetic */ Object f27349e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f27350f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f27351g;

        /* renamed from: h */
        public final /* synthetic */ C5042s f27352h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f27353i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f27354j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC35841c f27355k;

        /* compiled from: PaymentMethodConflictBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.PaymentMethodConflictBottomSheetKt$PaymentMethodConflictBottomSheet$2$1$1$1", m123675f = "PaymentMethodConflictBottomSheet.kt", m123676l = {92}, m123677m = "invokeSuspend")
        /* renamed from: ap1.h$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f27356d;

            /* renamed from: e */
            public final /* synthetic */ C5042s f27357e;

            /* renamed from: f */
            public final /* synthetic */ C37264p1 f27358f;

            /* renamed from: g */
            public final /* synthetic */ C2738f2 f27359g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f27360h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C5042s c5042s, C37264p1 c37264p1, C2738f2 c2738f2, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f27357e = c5042s;
                this.f27358f = c37264p1;
                this.f27359g = c2738f2;
                this.f27360h = interfaceC53449i1;
            }

            /* renamed from: n */
            public static final Unit m23817n(C37264p1 c37264p1) {
                Function0<Unit> function0M111447a;
                PaymentConflictSignalPayload payload = c37264p1.getPayload();
                if (payload != null && (function0M111447a = payload.m111447a()) != null) {
                    function0M111447a.invoke();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f27357e, this.f27358f, this.f27359g, this.f27360h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Function0<Unit> function0M111447a;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f27356d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (this.f27357e.m23832q3(this.f27358f.getModuleName())) {
                        C2738f2 c2738f2 = this.f27359g;
                        this.f27356d = 1;
                        if (c2738f2.m10814n(this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        PaymentConflictSignalPayload payload = this.f27358f.getPayload();
                        if (payload != null && (function0M111447a = payload.m111447a()) != null) {
                            function0M111447a.invoke();
                        }
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                InterfaceC53449i1<Function0<Unit>> interfaceC53449i1 = this.f27360h;
                final C37264p1 c37264p1 = this.f27358f;
                C5031h.m23796o(interfaceC53449i1, new Function0() { // from class: ap1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5031h.b.a.m23817n(c37264p1);
                    }
                });
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PaymentMethodConflictBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ap1.h$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C89280b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f27361a;

            static {
                int[] iArr = new int[EnumC37216d.values().length];
                try {
                    iArr[EnumC37216d.f143037w.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f27361a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, C5042s c5042s, C2738f2 c2738f2, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, InterfaceC35841c interfaceC35841c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f27350f = interfaceC77835d;
            this.f27351g = interfaceC84103o0;
            this.f27352h = c5042s;
            this.f27353i = c2738f2;
            this.f27354j = interfaceC53449i1;
            this.f27355k = interfaceC35841c;
        }

        /* renamed from: C */
        public static final Unit m23808C(C5042s c5042s, C37270r1 c37270r1) {
            c5042s.m23831B3(c37270r1.getModuleName(), false);
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m23809D(C5042s c5042s, C37273s1 c37273s1) {
            c5042s.m23831B3(c37273s1.getModuleName(), true);
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m23810E(InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            if (C89280b.f27361a[c37276t1.getPayload().getSignal().ordinal()] == 1) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m23815y(InterfaceC84103o0 interfaceC84103o0, C5042s c5042s, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1, C37264p1 c37264p1) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c5042s, c37264p1, c2738f2, interfaceC53449i1, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f27350f, this.f27351g, this.f27352h, this.f27353i, this.f27354j, this.f27355k, continuation);
            bVar.f27349e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f27348d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f27349e;
            InterfaceC77835d interfaceC77835d = this.f27350f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f27351g;
            final C5042s c5042s = this.f27352h;
            final C2738f2 c2738f2 = this.f27353i;
            final InterfaceC53449i1<Function0<Unit>> interfaceC53449i1 = this.f27354j;
            Function1 function1 = new Function1() { // from class: ap1.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C5031h.b.m23815y(interfaceC84103o02, c5042s, c2738f2, interfaceC53449i1, (C37264p1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37264p1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f27350f;
            final C5042s c5042s2 = this.f27352h;
            Function1 function12 = new Function1() { // from class: ap1.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C5031h.b.m23808C(c5042s2, (C37270r1) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37270r1.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d3 = this.f27350f;
            final C5042s c5042s3 = this.f27352h;
            Function1 function13 = new Function1() { // from class: ap1.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C5031h.b.m23809D(c5042s3, (C37273s1) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37273s1.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
            InterfaceC77835d interfaceC77835d4 = this.f27350f;
            final InterfaceC35841c interfaceC35841c = this.f27355k;
            Function1 function14 = new Function1() { // from class: ap1.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C5031h.b.m23810E(interfaceC35841c, (C37276t1) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.PaymentMethodConflictBottomSheetKt$PaymentMethodConflictBottomSheet$3$1", m123675f = "PaymentMethodConflictBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ap1.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f27362d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f27363e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f27364f;

        /* renamed from: g */
        public final /* synthetic */ C5042s f27365g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f27366h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f27367i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f27368j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, C20475j c20475j, C5042s c5042s, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f27363e = c2738f2;
            this.f27364f = c20475j;
            this.f27365g = c5042s;
            this.f27366h = interfaceC84103o0;
            this.f27367i = interfaceC53449i1;
            this.f27368j = interfaceC53449i12;
        }

        /* renamed from: w */
        public static final Unit m23820w(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            C5031h.m23798q(interfaceC53449i1, z14);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m23821x(InterfaceC53449i1 interfaceC53449i1) {
            C5031h.m23798q(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f27363e, this.f27364f, this.f27365g, this.f27366h, this.f27367i, this.f27368j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f27362d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f27363e.m10812l()) {
                Function0 function0M23795n = C5031h.m23795n(this.f27367i);
                C2738f2 c2738f2 = this.f27363e;
                C20475j c20475j = this.f27364f;
                C5042s c5042s = this.f27365g;
                InterfaceC84103o0 interfaceC84103o0 = this.f27366h;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f27368j;
                C5031h.m23807z(c2738f2, c20475j, c5042s, interfaceC84103o0, new Function1() { // from class: ap1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C5031h.c.m23820w(interfaceC53449i1, ((Boolean) obj2).booleanValue());
                    }
                }, function0M23795n);
            } else {
                C20475j c20475j2 = this.f27364f;
                C5042s c5042s2 = this.f27365g;
                boolean zM23797p = C5031h.m23797p(this.f27368j);
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f27368j;
                C5031h.m23806y(c20475j2, c5042s2, zM23797p, new Function0() { // from class: ap1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5031h.c.m23821x(interfaceC53449i12);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap1.h$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f27369d;

        /* renamed from: e */
        public final /* synthetic */ C5042s f27370e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f27371f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f27372g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f27373h;

        /* compiled from: PaymentMethodConflictBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ap1.h$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C5042s f27374d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f27375e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f27376f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f27377g;

            /* renamed from: h */
            public final /* synthetic */ Function1<Boolean, Unit> f27378h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C5042s c5042s, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0<Unit> function0, Function1<? super Boolean, Unit> function1) {
                this.f27374d = c5042s;
                this.f27375e = interfaceC84103o0;
                this.f27376f = c2738f2;
                this.f27377g = function0;
                this.f27378h = function1;
            }

            /* renamed from: h */
            public static final Unit m23824h(Function0 function0, Function1 function1) {
                function0.invoke();
                function1.invoke(Boolean.TRUE);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m23825g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2096380115, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.showConflictBottomSheet.<anonymous>.<anonymous> (PaymentMethodConflictBottomSheet.kt:186)");
                }
                ConflictBottomSheetData value = this.f27374d.m23834u3().getValue();
                if (value != null) {
                    InterfaceC84103o0 interfaceC84103o0 = this.f27375e;
                    C2738f2 c2738f2 = this.f27376f;
                    final Function0<Unit> function0 = this.f27377g;
                    final Function1<Boolean, Unit> function1 = this.f27378h;
                    interfaceC3048a.mo12271u(-1346765620);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12268t(function1);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ap1.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C5031h.d.a.m23824h(function0, function1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C5031h.m23788g(value, interfaceC84103o0, c2738f2, (Function0) objMo12199O, interfaceC3048a, C2738f2.f14586e << 6);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m23825g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(C2738f2 c2738f2, C5042s c5042s, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, Function1<? super Boolean, Unit> function1) {
            this.f27369d = c2738f2;
            this.f27370e = c5042s;
            this.f27371f = interfaceC84103o0;
            this.f27372g = function0;
            this.f27373h = function1;
        }

        /* renamed from: a */
        public final void m23822a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-767261704, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.showConflictBottomSheet.<anonymous> (PaymentMethodConflictBottomSheet.kt:181)");
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-2096380115, true, new a(this.f27370e, this.f27371f, this.f27369d, this.f27372g, this.f27373h), interfaceC3048a, 54)), C3519q2.m15206a(Modifier.INSTANCE, "ConflictBottomSheet"), this.f27369d, false, false, false, null, interfaceC3048a, 221232 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23822a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m23781A(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0287  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23788g(final jm1.ConflictBottomSheetData r34, final xv3.InterfaceC84103o0 r35, final androidx.compose.material.C2738f2 r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ap1.C5031h.m23788g(jm1.b0, xv3.o0, androidx.compose.material.f2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: h */
    public static final Unit m23789h(Function0 function0, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        function0.invoke();
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m23790i(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m23791j(ConflictBottomSheetData conflictBottomSheetData, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23788g(conflictBottomSheetData, interfaceC84103o0, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e7  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23792k(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p287hd.PaymentConflictingSheetQuery.Data> r25, ap1.C5042s r26, iz2.InterfaceC35841c r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ap1.C5031h.m23792k(uz2.d, ap1.s, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m23793l(AbstractC76863d abstractC76863d, C5042s c5042s, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23792k(abstractC76863d, c5042s, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m23794m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Function0<Unit> m23795n(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final void m23796o(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, Function0<Unit> function0) {
        interfaceC53449i1.setValue(function0);
    }

    /* renamed from: p */
    public static final boolean m23797p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m23798q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final void m23806y(C20475j c20475j, C5042s c5042s, boolean z14, Function0<Unit> function0) {
        c20475j.m59708g();
        if (!z14) {
            c5042s.m23835v3().setValue(Boolean.FALSE);
        }
        function0.invoke();
    }

    /* renamed from: z */
    public static final void m23807z(final C2738f2 c2738f2, C20475j c20475j, C5042s c5042s, final InterfaceC84103o0 interfaceC84103o0, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        if (c2738f2.m10812l()) {
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: ap1.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5031h.m23781A(interfaceC84103o0, c2738f2);
                }
            }, C76975c.m241306c(-767261704, true, new d(c2738f2, c5042s, interfaceC84103o0, function0, function1)), 0, 4, null), false, false, 6, null);
        }
    }
}
