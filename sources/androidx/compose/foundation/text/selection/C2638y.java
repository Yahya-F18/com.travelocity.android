package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2385h;
import androidx.compose.foundation.text.C2652z;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.Function;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.EnumC33518i;
import p367k1.InterfaceC38595a;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p723x0.C81225c;

/* compiled from: SelectionContainer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/text/selection/q;", "selection", "Lkotlin/Function1;", "onSelectionChange", "children", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.y */
/* loaded from: classes.dex */
public final class C2638y {

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/q;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.y$a */
    public static final class a extends Lambda implements Function1<Selection, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Selection> f13592d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Selection> interfaceC53449i1) {
            super(1);
            this.f13592d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m10367a(Selection selection) {
            C2638y.m10365d(this.f13592d, selection);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection) {
            m10367a(selection);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.y$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f13593d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13594e;

        /* renamed from: f */
        public final /* synthetic */ int f13595f;

        /* renamed from: g */
        public final /* synthetic */ int f13596g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f13593d = modifier;
            this.f13594e = function2;
            this.f13595f = i14;
            this.f13596g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2638y.m10363b(this.f13593d, this.f13594e, interfaceC3048a, C53512x1.m167679a(this.f13595f | 1), this.f13596g);
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.y$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2617m0 f13597d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f13598e;

        /* renamed from: f */
        public final /* synthetic */ C2607h0 f13599f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13600g;

        /* compiled from: SelectionContainer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.y$c$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f13601d;

            /* renamed from: e */
            public final /* synthetic */ C2607h0 f13602e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13603f;

            /* compiled from: SelectionContainer.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.text.selection.y$c$a$a, reason: collision with other inner class name */
            public static final class C89150a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13604d;

                /* renamed from: e */
                public final /* synthetic */ C2607h0 f13605e;

                /* compiled from: SelectionContainer.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1", m123675f = "SelectionContainer.kt", m123676l = {140}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.text.selection.y$c$a$a$a, reason: collision with other inner class name */
                public static final class C89151a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f13606d;

                    /* renamed from: e */
                    public /* synthetic */ Object f13607e;

                    /* renamed from: f */
                    public final /* synthetic */ InterfaceC2395i0 f13608f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89151a(InterfaceC2395i0 interfaceC2395i0, Continuation<? super C89151a> continuation) {
                        super(2, continuation);
                        this.f13608f = interfaceC2395i0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        C89151a c89151a = new C89151a(this.f13608f, continuation);
                        c89151a.f13607e = obj;
                        return c89151a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f13606d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13607e;
                            InterfaceC2395i0 interfaceC2395i0 = this.f13608f;
                            this.f13606d = 1;
                            if (C2652z.m10471c(interfaceC45853e0, interfaceC2395i0, this) == objM68194g) {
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
                    public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                        return ((C89151a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: SelectionContainer.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.foundation.text.selection.y$c$a$a$b */
                public static final class b extends Lambda implements Function0<C21061g> {

                    /* renamed from: d */
                    public final /* synthetic */ C2607h0 f13609d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C2607h0 c2607h0) {
                        super(0);
                        this.f13609d = c2607h0;
                    }

                    /* renamed from: g */
                    public final long m10368g() {
                        C21061g c21061gM10064G = this.f13609d.m10064G();
                        return c21061gM10064G != null ? c21061gM10064G.getPackedValue() : C21061g.INSTANCE.m61907b();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ C21061g invoke() {
                        return C21061g.m61887d(m10368g());
                    }
                }

                /* compiled from: SelectionContainer.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.foundation.text.selection.y$c$a$a$c, reason: collision with other inner class name */
                public static final class C89152c extends Lambda implements Function0<C21061g> {

                    /* renamed from: d */
                    public final /* synthetic */ C2607h0 f13610d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89152c(C2607h0 c2607h0) {
                        super(0);
                        this.f13610d = c2607h0;
                    }

                    /* renamed from: g */
                    public final long m10369g() {
                        C21061g c21061gM10108x = this.f13610d.m10108x();
                        return c21061gM10108x != null ? c21061gM10108x.getPackedValue() : C21061g.INSTANCE.m61907b();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ C21061g invoke() {
                        return C21061g.m61887d(m10369g());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89150a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C2607h0 c2607h0) {
                    super(2);
                    this.f13604d = function2;
                    this.f13605e = c2607h0;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1375295262, i14, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous>.<anonymous> (SelectionContainer.kt:108)");
                    }
                    this.f13604d.invoke(interfaceC3048a, 0);
                    if (this.f13605e.m10067J() && this.f13605e.m10110z() && !this.f13605e.m10069L()) {
                        interfaceC3048a.mo12271u(-882227523);
                        Selection selectionM10061D = this.f13605e.m10061D();
                        if (selectionM10061D == null) {
                            interfaceC3048a.mo12271u(-882188681);
                        } else {
                            interfaceC3048a.mo12271u(-882188680);
                            C2607h0 c2607h0 = this.f13605e;
                            interfaceC3048a.mo12271u(1495564482);
                            List listM123530q = C41063f.m123530q(Boolean.TRUE, Boolean.FALSE);
                            int size = listM123530q.size();
                            for (int i15 = 0; i15 < size; i15++) {
                                boolean zBooleanValue = ((Boolean) listM123530q.get(i15)).booleanValue();
                                boolean zMo12274v = interfaceC3048a.mo12274v(zBooleanValue);
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = c2607h0.m10065H(zBooleanValue);
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                InterfaceC2395i0 interfaceC2395i0 = (InterfaceC2395i0) objMo12199O;
                                boolean zMo12274v2 = interfaceC3048a.mo12274v(zBooleanValue);
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12274v2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = zBooleanValue ? new b(c2607h0) : new C89152c(c2607h0);
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                Function0 function0 = (Function0) objMo12199O2;
                                EnumC33518i direction = zBooleanValue ? selectionM10061D.getStart().getDirection() : selectionM10061D.getEnd().getDirection();
                                g gVar = new g(function0);
                                boolean handlesCrossed = selectionM10061D.getHandlesCrossed();
                                Modifier.Companion companion = Modifier.INSTANCE;
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC2395i0);
                                Object objMo12199O3 = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O3 = new C89151a(interfaceC2395i0, null);
                                    interfaceC3048a.mo12187I(objMo12199O3);
                                }
                                C2592a.m9922b(gVar, zBooleanValue, direction, handlesCrossed, 0L, C45869m0.m144485d(companion, interfaceC2395i0, (Function2) objMo12199O3), interfaceC3048a, 0, 16);
                            }
                            interfaceC3048a.mo12262r();
                        }
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-880741817);
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Modifier modifier, C2607h0 c2607h0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f13601d = modifier;
                this.f13602e = c2607h0;
                this.f13603f = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(935424596, i14, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous> (SelectionContainer.kt:107)");
                }
                SimpleLayoutKt.m9916a(this.f13601d.then(this.f13602e.m10058A()), C76975c.m241308e(1375295262, true, new C89150a(this.f13603f, this.f13602e), interfaceC3048a, 54), interfaceC3048a, 48, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C2617m0 c2617m0, Modifier modifier, C2607h0 c2607h0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f13597d = c2617m0;
            this.f13598e = modifier;
            this.f13599f = c2607h0;
            this.f13600g = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-123806316, i14, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous> (SelectionContainer.kt:104)");
            }
            C53482q.m167585a(C2619n0.m10205a().m167645d(this.f13597d), C76975c.m241308e(935424596, true, new a(this.f13598e, this.f13599f, this.f13600g), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.y$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C2607h0 f13611d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/selection/y$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.y$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2607h0 f13612a;

            public a(C2607h0 c2607h0) {
                this.f13612a = c2607h0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f13612a.m10071N();
                this.f13612a.m10084a0(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2607h0 c2607h0) {
            super(1);
            this.f13611d = c2607h0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f13611d);
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.y$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f13613d;

        /* renamed from: e */
        public final /* synthetic */ Selection f13614e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Selection, Unit> f13615f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13616g;

        /* renamed from: h */
        public final /* synthetic */ int f13617h;

        /* renamed from: i */
        public final /* synthetic */ int f13618i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, Selection selection, Function1<? super Selection, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f13613d = modifier;
            this.f13614e = selection;
            this.f13615f = function1;
            this.f13616g = function2;
            this.f13617h = i14;
            this.f13618i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2638y.m10362a(this.f13613d, this.f13614e, this.f13615f, this.f13616g, interfaceC3048a, C53512x1.m167679a(this.f13617h | 1), this.f13618i);
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/m0;", "g", "()Landroidx/compose/foundation/text/selection/m0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.y$f */
    public static final class f extends Lambda implements Function0<C2617m0> {

        /* renamed from: d */
        public static final f f13619d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2617m0 invoke() {
            return new C2617m0();
        }
    }

    /* compiled from: SelectionContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.y$g */
    public static final class g implements InterfaceC2618n, FunctionAdapter {

        /* renamed from: d */
        public final /* synthetic */ Function0 f13620d;

        public g(Function0 function0) {
            this.f13620d = function0;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final /* synthetic */ long mo8796a() {
            return ((C21061g) this.f13620d.invoke()).getPackedValue();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC2618n) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f13620d;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: a */
    public static final void m10362a(Modifier modifier, Selection selection, @NotNull Function1<? super Selection, Unit> function1, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2078139907);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selection) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2078139907, i16, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:90)");
            }
            C2617m0 c2617m0 = (C2617m0) C81225c.m256795d(new Object[0], C2617m0.INSTANCE.m10203a(), null, f.f13619d, interfaceC3048aMo12172C, 3072, 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2607h0(c2617m0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2607h0 c2607h0 = (C2607h0) objMo12199O;
            c2607h0.m10083Z((InterfaceC38595a) interfaceC3048aMo12172C.mo12231e(C3448c1.m14930k()));
            c2607h0.m10076S((InterfaceC3438a1) interfaceC3048aMo12172C.mo12231e(C3448c1.m14925f()));
            c2607h0.m10090g0((InterfaceC3528s2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14937r()));
            c2607h0.m10086c0(function1);
            c2607h0.m10087d0(selection);
            C2385h.m9009b(c2607h0, C76975c.m241308e(-123806316, true, new c(c2617m0, modifier, c2607h0, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2607h0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new d(c2607h0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C90423g0.m167423c(c2607h0, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier2, selection, function1, function2, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m10363b(Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1075498320);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function22 = function2;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1075498320, i16, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:48)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            int i18 = i16;
            Selection selectionM10364c = m10364c(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            int i19 = (i18 & 14) | 384 | ((i18 << 6) & 7168);
            Modifier modifier2 = modifier;
            function22 = function2;
            m10362a(modifier2, selectionM10364c, (Function1) objMo12199O2, function22, interfaceC3048aMo12172C, i19, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier, function22, i14, i15));
        }
    }

    /* renamed from: c */
    public static final Selection m10364c(InterfaceC53449i1<Selection> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m10365d(InterfaceC53449i1<Selection> interfaceC53449i1, Selection selection) {
        interfaceC53449i1.setValue(selection);
    }
}
