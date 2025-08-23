package androidx.compose.material;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p396l2.C42759h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FloatingActionButton.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/material/m0;", "Landroidx/compose/material/m1;", "Ll2/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "La0/j;", "interactionSource", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/j;Landroidx/compose/runtime/a;I)Ln0/d3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.m0 */
/* loaded from: classes.dex */
public final class C2776m0 implements InterfaceC2777m1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final float defaultElevation;

    /* renamed from: b, reason: from kotlin metadata */
    public final float pressedElevation;

    /* renamed from: c, reason: from kotlin metadata */
    public final float hoveredElevation;

    /* renamed from: d, reason: from kotlin metadata */
    public final float focusedElevation;

    /* compiled from: FloatingActionButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", m123675f = "FloatingActionButton.kt", m123676l = {283}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.m0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15085d;

        /* renamed from: e */
        public final /* synthetic */ C2782n1 f15086e;

        /* renamed from: f */
        public final /* synthetic */ C2776m0 f15087f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2782n1 c2782n1, C2776m0 c2776m0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15086e = c2782n1;
            this.f15087f = c2776m0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f15086e, this.f15087f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f15085d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2782n1 c2782n1 = this.f15086e;
                float f14 = this.f15087f.defaultElevation;
                float f15 = this.f15087f.pressedElevation;
                float f16 = this.f15087f.hoveredElevation;
                float f17 = this.f15087f.focusedElevation;
                this.f15085d = 1;
                if (c2782n1.m11028f(f14, f15, f16, f17, this) == objM68194g) {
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

    /* compiled from: FloatingActionButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", m123675f = "FloatingActionButton.kt", m123676l = {293}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.m0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15088d;

        /* renamed from: e */
        public /* synthetic */ Object f15089e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0014j f15090f;

        /* renamed from: g */
        public final /* synthetic */ C2782n1 f15091g;

        /* compiled from: FloatingActionButton.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.m0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ List<InterfaceC0013i> f15092d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f15093e;

            /* renamed from: f */
            public final /* synthetic */ C2782n1 f15094f;

            /* compiled from: FloatingActionButton.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", m123675f = "FloatingActionButton.kt", m123676l = {319}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.m0$b$a$a, reason: collision with other inner class name */
            public static final class C89181a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f15095d;

                /* renamed from: e */
                public final /* synthetic */ C2782n1 f15096e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC0013i f15097f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89181a(C2782n1 c2782n1, InterfaceC0013i interfaceC0013i, Continuation<? super C89181a> continuation) {
                    super(2, continuation);
                    this.f15096e = c2782n1;
                    this.f15097f = interfaceC0013i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89181a(this.f15096e, this.f15097f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f15095d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2782n1 c2782n1 = this.f15096e;
                        InterfaceC0013i interfaceC0013i = this.f15097f;
                        this.f15095d = 1;
                        if (c2782n1.m11024b(interfaceC0013i, this) == objM68194g) {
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
                    return ((C89181a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(List<InterfaceC0013i> list, InterfaceC84103o0 interfaceC84103o0, C2782n1 c2782n1) {
                this.f15092d = list;
                this.f15093e = interfaceC84103o0;
                this.f15094f = c2782n1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof C0010f) {
                    this.f15092d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof C0011g) {
                    this.f15092d.remove(((C0011g) interfaceC0013i).getEnter());
                } else if (interfaceC0013i instanceof C0007c) {
                    this.f15092d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof C0008d) {
                    this.f15092d.remove(((C0008d) interfaceC0013i).getFocus());
                } else if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f15092d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    this.f15092d.remove(((InterfaceC0018n.c) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    this.f15092d.remove(((InterfaceC0018n.a) interfaceC0013i).getPress());
                }
                C84086k.m264625d(this.f15093e, null, null, new C89181a(this.f15094f, (InterfaceC0013i) CollectionsKt.m123306I0(this.f15092d), null), 3, null);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0014j interfaceC0014j, C2782n1 c2782n1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15090f = interfaceC0014j;
            this.f15091g = c2782n1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f15090f, this.f15091g, continuation);
            bVar.f15089e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f15088d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f15089e;
                ArrayList arrayList = new ArrayList();
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f15090f.mo15c();
                a aVar = new a(arrayList, interfaceC84103o0, this.f15091g);
                this.f15088d = 1;
                if (interfaceC5604iMo15c.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C2776m0(float f14, float f15, float f16, float f17, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17);
    }

    @Override // androidx.compose.material.InterfaceC2777m1
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<C42759h> mo11014a(@NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-478475335);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-478475335, i14, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:271)");
        }
        int i15 = i14 & 14;
        int i16 = i15 ^ 6;
        boolean z14 = (i16 > 4 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object c2782n1 = new C2782n1(this.defaultElevation, this.pressedElevation, this.hoveredElevation, this.focusedElevation, null);
            interfaceC3048a.mo12187I(c2782n1);
            objMo12199O = c2782n1;
        }
        C2782n1 c2782n12 = (C2782n1) objMo12199O;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c2782n12) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(this)) || (i14 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new a(c2782n12, this, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167427g(this, (Function2) objMo12199O2, interfaceC3048a, (i14 >> 3) & 14);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c2782n12) | ((i16 > 4 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 6) == 4);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new b(interfaceC0014j, c2782n12, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167427g(interfaceC0014j, (Function2) objMo12199O3, interfaceC3048a, i15);
        InterfaceC53426d3<C42759h> interfaceC53426d3M11025c = c2782n12.m11025c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M11025c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2776m0)) {
            return false;
        }
        C2776m0 c2776m0 = (C2776m0) other;
        if (C42759h.m134764r(this.defaultElevation, c2776m0.defaultElevation) && C42759h.m134764r(this.pressedElevation, c2776m0.pressedElevation) && C42759h.m134764r(this.hoveredElevation, c2776m0.hoveredElevation)) {
            return C42759h.m134764r(this.focusedElevation, c2776m0.focusedElevation);
        }
        return false;
    }

    public int hashCode() {
        return (((((C42759h.m134765t(this.defaultElevation) * 31) + C42759h.m134765t(this.pressedElevation)) * 31) + C42759h.m134765t(this.hoveredElevation)) * 31) + C42759h.m134765t(this.focusedElevation);
    }

    public C2776m0(float f14, float f15, float f16, float f17) {
        this.defaultElevation = f14;
        this.pressedElevation = f15;
        this.hoveredElevation = f16;
        this.focusedElevation = f17;
    }
}
