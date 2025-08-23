package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76930n;
import kotlin.C76936o1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SelectionMagnifier.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "Ld1/g;", "magnifierCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "platformMagnifier", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "targetCalculation", "Ln0/d3;", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ln0/d3;", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/n;", "UnspecifiedAnimationVector2D", "Lv/z1;", "b", "Lv/z1;", "g", "()Lv/z1;", "UnspecifiedSafeOffsetVectorConverter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", PhoneLaunchActivity.TAG, "()J", "OffsetDisplacementThreshold", "Lv/o1;", "Lv/o1;", "e", "()Lv/o1;", "MagnifierSpringSpec", "targetValue", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.g0 */
/* loaded from: classes.dex */
public final class C2605g0 {

    /* renamed from: a */
    @NotNull
    public static final C76930n f13366a = new C76930n(Float.NaN, Float.NaN);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76972z1<C21061g, C76930n> f13367b = C76885b2.m240858a(a.f13370d, b.f13371d);

    /* renamed from: c */
    public static final long f13368c;

    /* renamed from: d */
    @NotNull
    public static final C76936o1<C21061g> f13369d;

    /* compiled from: SelectionMagnifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.g0$a */
    public static final class a extends Lambda implements Function1<C21061g, C76930n> {

        /* renamed from: d */
        public static final a f13370d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m10031a(long j14) {
            return C21062h.m61911c(j14) ? new C76930n(C21061g.m61896m(j14), C21061g.m61897n(j14)) : C2605g0.f13366a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C21061g c21061g) {
            return m10031a(c21061g.getPackedValue());
        }
    }

    /* compiled from: SelectionMagnifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.g0$b */
    public static final class b extends Lambda implements Function1<C76930n, C21061g> {

        /* renamed from: d */
        public static final b f13371d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final long m10032a(@NotNull C76930n c76930n) {
            return C21062h.m61909a(c76930n.getV1(), c76930n.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C21061g invoke(C76930n c76930n) {
            return C21061g.m61887d(m10032a(c76930n));
        }
    }

    /* compiled from: SelectionMagnifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.g0$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<C21061g> f13372d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Function0<C21061g>, Modifier> f13373e;

        /* compiled from: SelectionMagnifier.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.g0$c$a */
        public static final class a extends Lambda implements Function0<C21061g> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<C21061g> f13374d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<C21061g> interfaceC53426d3) {
                super(0);
                this.f13374d = interfaceC53426d3;
            }

            /* renamed from: g */
            public final long m10036g() {
                return c.m10034h(this.f13374d);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C21061g invoke() {
                return C21061g.m61887d(m10036g());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<C21061g> function0, Function1<? super Function0<C21061g>, ? extends Modifier> function1) {
            super(3);
            this.f13372d = function0;
            this.f13373e = function1;
        }

        /* renamed from: h */
        public static final long m10034h(InterfaceC53426d3<C21061g> interfaceC53426d3) {
            return interfaceC53426d3.getValue().getPackedValue();
        }

        @NotNull
        /* renamed from: g */
        public final Modifier m10035g(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(759876635);
            if (C3049b.m12463J()) {
                C3049b.m12472S(759876635, i14, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)");
            }
            InterfaceC53426d3 interfaceC53426d3M10029h = C2605g0.m10029h(this.f13372d, interfaceC3048a, 0);
            Function1<Function0<C21061g>, Modifier> function1 = this.f13373e;
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M10029h);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53426d3M10029h);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierInvoke = function1.invoke((Function0) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierInvoke;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10035g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: SelectionMagnifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", m123675f = "SelectionMagnifier.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.g0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13375d;

        /* renamed from: e */
        public /* synthetic */ Object f13376e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<C21061g> f13377f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<C21061g, C76930n> f13378g;

        /* compiled from: SelectionMagnifier.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.g0$d$a */
        public static final class a extends Lambda implements Function0<C21061g> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<C21061g> f13379d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<C21061g> interfaceC53426d3) {
                super(0);
                this.f13379d = interfaceC53426d3;
            }

            /* renamed from: g */
            public final long m10037g() {
                return C2605g0.m10030i(this.f13379d);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C21061g invoke() {
                return C21061g.m61887d(m10037g());
            }
        }

        /* compiled from: SelectionMagnifier.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.g0$d$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76878a<C21061g, C76930n> f13380d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f13381e;

            /* compiled from: SelectionMagnifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", m123675f = "SelectionMagnifier.kt", m123676l = {100}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.selection.g0$d$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f13382d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<C21061g, C76930n> f13383e;

                /* renamed from: f */
                public final /* synthetic */ long f13384f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C76878a<C21061g, C76930n> c76878a, long j14, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f13383e = c76878a;
                    this.f13384f = j14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f13383e, this.f13384f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f13382d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<C21061g, C76930n> c76878a = this.f13383e;
                        C21061g c21061gM61887d = C21061g.m61887d(this.f13384f);
                        C76936o1<C21061g> c76936o1M10026e = C2605g0.m10026e();
                        this.f13382d = 1;
                        if (C76878a.m240813g(c76878a, c21061gM61887d, c76936o1M10026e, null, null, this, 12, null) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public b(C76878a<C21061g, C76930n> c76878a, InterfaceC84103o0 interfaceC84103o0) {
                this.f13380d = c76878a;
                this.f13381e = interfaceC84103o0;
            }

            /* renamed from: a */
            public final Object m10038a(long j14, @NotNull Continuation<? super Unit> continuation) {
                if (C21062h.m61911c(this.f13380d.m240822n().getPackedValue()) && C21062h.m61911c(j14) && C21061g.m61897n(this.f13380d.m240822n().getPackedValue()) != C21061g.m61897n(j14)) {
                    C84086k.m264625d(this.f13381e, null, null, new a(this.f13380d, j14, null), 3, null);
                    return Unit.f159932a;
                }
                Object objM240829u = this.f13380d.m240829u(C21061g.m61887d(j14), continuation);
                return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m10038a(((C21061g) obj).getPackedValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53426d3<C21061g> interfaceC53426d3, C76878a<C21061g, C76930n> c76878a, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f13377f = interfaceC53426d3;
            this.f13378g = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f13377f, this.f13378g, continuation);
            dVar.f13376e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13375d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f13376e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(this.f13377f));
                b bVar = new b(this.f13378g, interfaceC84103o0);
                this.f13375d = 1;
                if (interfaceC5604iM167632s.collect(bVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    static {
        long jM61909a = C21062h.m61909a(0.01f, 0.01f);
        f13368c = jM61909a;
        f13369d = new C76936o1<>(0.0f, 0.0f, C21061g.m61887d(jM61909a), 3, null);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m10025d(@NotNull Modifier modifier, @NotNull Function0<C21061g> function0, @NotNull Function1<? super Function0<C21061g>, ? extends Modifier> function1) {
        return C3093f.m12880c(modifier, null, new c(function0, function1), 1, null);
    }

    @NotNull
    /* renamed from: e */
    public static final C76936o1<C21061g> m10026e() {
        return f13369d;
    }

    /* renamed from: f */
    public static final long m10027f() {
        return f13368c;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC76972z1<C21061g, C76930n> m10028g() {
        return f13367b;
    }

    /* renamed from: h */
    public static final InterfaceC53426d3<C21061g> m10029h(Function0<C21061g> function0, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1589795249, i14, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53493s2.m167617d(function0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            Object c76878a = new C76878a(C21061g.m61887d(m10030i(interfaceC53426d3)), f13367b, C21061g.m61887d(f13368c), null, 8, null);
            interfaceC3048a.mo12187I(c76878a);
            objMo12199O2 = c76878a;
        }
        C76878a c76878a2 = (C76878a) objMo12199O2;
        Unit unit = Unit.f159932a;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c76878a2);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new d(interfaceC53426d3, c76878a2, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 6);
        InterfaceC53426d3<C21061g> interfaceC53426d3M240816h = c76878a2.m240816h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240816h;
    }

    /* renamed from: i */
    public static final long m10030i(InterfaceC53426d3<C21061g> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getPackedValue();
    }
}
