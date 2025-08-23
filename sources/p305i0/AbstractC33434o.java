package p305i0;

import androidx.collection.C1764l0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p501p1.C59269h;
import p501p1.C59292p;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59306w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0014*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u0014*\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ*\u0010%\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\"2\u0006\u0010$\u001a\u00020#H&ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u00142\u0006\u0010!\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010B\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\bA\u00107R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00109R*\u0010M\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"8\u0004@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00105R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020)0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0017\u0010V\u001a\u00020T8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u0010L\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, m122960d2 = {"Li0/o;", "Landroidx/compose/ui/Modifier$a;", "Lp1/e;", "Lp1/o;", "Lp1/w;", "La0/j;", "interactionSource", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "color", "Lkotlin/Function0;", "Li0/g;", "rippleAlpha", "<init>", "(La0/j;ZFLandroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/r;", "size", "", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "onAttach", "()V", "Lf1/c;", "draw", "(Lf1/c;)V", "Lf1/f;", "N1", "(Lf1/f;)V", "La0/n$b;", "interaction", "Ld1/m;", "", "targetRadius", "M1", "(La0/n$b;JF)V", "T1", "(La0/n$b;)V", "La0/n;", "pressInteraction", "S1", "(La0/n;)V", "La0/i;", "Lxv3/o0;", "scope", "U1", "(La0/i;Lxv3/o0;)V", "d", "La0/j;", "e", "Z", "O1", "()Z", PhoneLaunchActivity.TAG, "F", "g", "Landroidx/compose/ui/graphics/n0;", "h", "Lkotlin/jvm/functions/Function0;", "P1", "()Lkotlin/jvm/functions/Function0;", "i", "getShouldAutoInvalidate", "shouldAutoInvalidate", "Li0/s;", "j", "Li0/s;", "stateLayer", "k", "<set-?>", "l", "J", "R1", "()J", "rippleSize", "m", "hasValidSize", "Landroidx/collection/l0;", "n", "Landroidx/collection/l0;", "pendingInteractions", "Landroidx/compose/ui/graphics/Color;", "Q1", "rippleColor", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.o */
/* loaded from: classes.dex */
public abstract class AbstractC33434o extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC59290o, InterfaceC59306w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0014j interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: f, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3202n0 color;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<RippleAlpha> rippleAlpha;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: j, reason: from kotlin metadata */
    public C33438s stateLayer;

    /* renamed from: k, reason: from kotlin metadata */
    public float targetRadius;

    /* renamed from: l, reason: from kotlin metadata */
    public long rippleSize;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hasValidSize;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C1764l0<InterfaceC0018n> pendingInteractions;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleNode$onAttach$1", m123675f = "Ripple.kt", m123676l = {378}, m123677m = "invokeSuspend")
    /* renamed from: i0.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126151d;

        /* renamed from: e */
        public /* synthetic */ Object f126152e;

        /* compiled from: Ripple.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: i0.o$a$a, reason: collision with other inner class name */
        public static final class C89775a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ AbstractC33434o f126154d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f126155e;

            public C89775a(AbstractC33434o abstractC33434o, InterfaceC84103o0 interfaceC84103o0) {
                this.f126154d = abstractC33434o;
                this.f126155e = interfaceC84103o0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (!(interfaceC0013i instanceof InterfaceC0018n)) {
                    this.f126154d.m99090U1(interfaceC0013i, this.f126155e);
                } else if (this.f126154d.hasValidSize) {
                    this.f126154d.m99089S1((InterfaceC0018n) interfaceC0013i);
                } else {
                    this.f126154d.pendingInteractions.m6144e(interfaceC0013i);
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = AbstractC33434o.this.new a(continuation);
            aVar.f126152e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126151d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f126152e;
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = AbstractC33434o.this.interactionSource.mo15c();
                C89775a c89775a = new C89775a(AbstractC33434o.this, interfaceC84103o0);
                this.f126151d = 1;
                if (interfaceC5604iMo15c.collect(c89775a, this) == objM68194g) {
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

    public /* synthetic */ AbstractC33434o(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0014j, z14, f14, interfaceC3202n0, function0);
    }

    /* renamed from: M1 */
    public abstract void mo99041M1(@NotNull InterfaceC0018n.b interaction, long size, float targetRadius);

    /* renamed from: N1 */
    public abstract void mo99042N1(@NotNull InterfaceC26244f interfaceC26244f);

    /* renamed from: O1, reason: from getter */
    public final boolean getBounded() {
        return this.bounded;
    }

    @NotNull
    /* renamed from: P1 */
    public final Function0<RippleAlpha> m99086P1() {
        return this.rippleAlpha;
    }

    /* renamed from: Q1 */
    public final long m99087Q1() {
        return this.color.mo10608a();
    }

    /* renamed from: R1, reason: from getter */
    public final long getRippleSize() {
        return this.rippleSize;
    }

    /* renamed from: S1 */
    public final void m99089S1(InterfaceC0018n pressInteraction) {
        if (pressInteraction instanceof InterfaceC0018n.b) {
            mo99041M1((InterfaceC0018n.b) pressInteraction, this.rippleSize, this.targetRadius);
        } else if (pressInteraction instanceof InterfaceC0018n.c) {
            mo99043T1(((InterfaceC0018n.c) pressInteraction).getPress());
        } else if (pressInteraction instanceof InterfaceC0018n.a) {
            mo99043T1(((InterfaceC0018n.a) pressInteraction).getPress());
        }
    }

    /* renamed from: T1 */
    public abstract void mo99043T1(@NotNull InterfaceC0018n.b interaction);

    /* renamed from: U1 */
    public final void m99090U1(InterfaceC0013i interaction, InterfaceC84103o0 scope) {
        C33438s c33438s = this.stateLayer;
        if (c33438s == null) {
            c33438s = new C33438s(this.bounded, this.rippleAlpha);
            C59292p.m185386a(this);
            this.stateLayer = c33438s;
        }
        c33438s.m99106c(interaction, scope);
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        interfaceC26241c.mo77875z0();
        C33438s c33438s = this.stateLayer;
        if (c33438s != null) {
            c33438s.m99105b(interfaceC26241c, this.targetRadius, m99087Q1());
        }
        mo99042N1(interfaceC26241c);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        C84086k.m264625d(getCoroutineScope(), null, null, new a(null), 3, null);
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo279716onRemeasuredozmzZPI(long size) {
        this.hasValidSize = true;
        InterfaceC42755d interfaceC42755dM185267i = C59269h.m185267i(this);
        this.rippleSize = C42770s.m134855e(size);
        this.targetRadius = Float.isNaN(this.radius) ? C33428i.m99065a(interfaceC42755dM185267i, this.bounded, this.rippleSize) : interfaceC42755dM185267i.mo6765w1(this.radius);
        C1764l0<InterfaceC0018n> c1764l0 = this.pendingInteractions;
        Object[] objArr = c1764l0.content;
        int i14 = c1764l0._size;
        for (int i15 = 0; i15 < i14; i15++) {
            m99089S1((InterfaceC0018n) objArr[i15]);
        }
        this.pendingInteractions.m6145f();
    }

    public AbstractC33434o(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0<RippleAlpha> function0) {
        this.interactionSource = interfaceC0014j;
        this.bounded = z14;
        this.radius = f14;
        this.color = interfaceC3202n0;
        this.rippleAlpha = function0;
        this.rippleSize = C21067m.INSTANCE.m61975b();
        this.pendingInteractions = new C1764l0<>(0, 1, null);
    }
}
