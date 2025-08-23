package androidx.compose.foundation.draganddrop;

import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p050c1.C7333f;
import p050c1.InterfaceC7331d;
import p226f1.InterfaceC26244f;
import p396l2.C42769r;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p501p1.AbstractC59275j;
import p501p1.InterfaceC59306w;

/* compiled from: DragAndDropSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019RC\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/draganddrop/b;", "Lp1/j;", "Lp1/w;", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/c;", "Lkotlin/coroutines/Continuation;", "", "dragAndDropSourceHandler", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Ll2/r;", "size", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "d", "Lkotlin/jvm/functions/Function1;", "getDrawDragDecoration", "()Lkotlin/jvm/functions/Function1;", "J1", "(Lkotlin/jvm/functions/Function1;)V", "e", "Lkotlin/jvm/functions/Function2;", "H1", "()Lkotlin/jvm/functions/Function2;", "I1", "(Lkotlin/jvm/functions/Function2;)V", PhoneLaunchActivity.TAG, "J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.draganddrop.b */
/* loaded from: classes.dex */
public final class C1878b extends AbstractC59275j implements InterfaceC59306w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC26244f, Unit> drawDragDecoration;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> dragAndDropSourceHandler;

    /* renamed from: f, reason: from kotlin metadata */
    public long size = C42769r.INSTANCE.m134850a();

    /* compiled from: DragAndDropSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", m123675f = "DragAndDropSource.kt", m123676l = {113}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.draganddrop.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9157d;

        /* renamed from: e */
        public /* synthetic */ Object f9158e;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC7331d f9160g;

        /* compiled from: DragAndDropSource.kt */
        @Metadata(m122959d1 = {"\u0000_\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J?\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00032'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\bH\u0096A¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\f*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\f*\u00020\rH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u0015*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u0015*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\u001a*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010!\u001a\u00020\u0010*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u0010*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010\"R\u0014\u0010&\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b'\u0010%R\u001a\u0010,\u001a\u00020)8\u0016X\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, m122960d2 = {"androidx/compose/foundation/draganddrop/b$a$a", "Landroidx/compose/foundation/draganddrop/c;", "Lm1/e0;", "R", "Lkotlin/Function2;", "Lm1/c;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "F0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll2/h;", "", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "getDensity", "()F", "density", "t1", "fontScale", "Ll2/r;", "b", "()J", "size", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.draganddrop.b$a$a, reason: collision with other inner class name */
        public static final class C89071a implements InterfaceC1879c, InterfaceC45853e0 {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC45853e0 f9161d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC7331d f9162e;

            /* renamed from: f */
            public final /* synthetic */ C1878b f9163f;

            public C89071a(InterfaceC45853e0 interfaceC45853e0, InterfaceC7331d interfaceC7331d, C1878b c1878b) {
                this.f9162e = interfaceC7331d;
                this.f9163f = c1878b;
                this.f9161d = interfaceC45853e0;
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: A */
            public long mo6753A(long j14) {
                return this.f9161d.mo6753A(j14);
            }

            @Override // p396l2.InterfaceC42763l
            /* renamed from: B */
            public long mo6754B(float f14) {
                return this.f9161d.mo6754B(f14);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: B1 */
            public int mo6755B1(long j14) {
                return this.f9161d.mo6755B1(j14);
            }

            @Override // p421m1.InterfaceC45853e0
            /* renamed from: F0 */
            public <R> Object mo6756F0(@NotNull Function2<? super InterfaceC45848c, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
                return this.f9161d.mo6756F0(function2, continuation);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: S0 */
            public int mo6757S0(float f14) {
                return this.f9161d.mo6757S0(f14);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: X0 */
            public float mo6758X0(long j14) {
                return this.f9161d.mo6758X0(j14);
            }

            @Override // p421m1.InterfaceC45853e0
            /* renamed from: b */
            public long getBoundsSize() {
                return this.f9161d.getBoundsSize();
            }

            @Override // p396l2.InterfaceC42755d
            public float getDensity() {
                return this.f9161d.getDensity();
            }

            @Override // p421m1.InterfaceC45853e0
            @NotNull
            public InterfaceC3450c3 getViewConfiguration() {
                return this.f9161d.getViewConfiguration();
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: n */
            public long mo6760n(long j14) {
                return this.f9161d.mo6760n(j14);
            }

            @Override // p396l2.InterfaceC42763l
            /* renamed from: o */
            public float mo6761o(long j14) {
                return this.f9161d.mo6761o(j14);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: q */
            public long mo6762q(float f14) {
                return this.f9161d.mo6762q(f14);
            }

            @Override // p396l2.InterfaceC42763l
            /* renamed from: t1 */
            public float getFontScale() {
                return this.f9161d.getFontScale();
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: w */
            public float mo6764w(int i14) {
                return this.f9161d.mo6764w(i14);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: w1 */
            public float mo6765w1(float f14) {
                return this.f9161d.mo6765w1(f14);
            }

            @Override // p396l2.InterfaceC42755d
            /* renamed from: x */
            public float mo6766x(float f14) {
                return this.f9161d.mo6766x(f14);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7331d interfaceC7331d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9160g = interfaceC7331d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C1878b.this.new a(this.f9160g, continuation);
            aVar.f9158e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9157d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f9158e;
                Function2<InterfaceC1879c, Continuation<? super Unit>, Object> function2M6750H1 = C1878b.this.m6750H1();
                C89071a c89071a = new C89071a(interfaceC45853e0, this.f9160g, C1878b.this);
                this.f9157d = 1;
                if (function2M6750H1.invoke(c89071a, this) == objM68194g) {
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
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1878b(@NotNull Function1<? super InterfaceC26244f, Unit> function1, @NotNull Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.drawDragDecoration = function1;
        this.dragAndDropSourceHandler = function2;
        delegate(C45869m0.m144482a(new a((InterfaceC7331d) delegate(C7333f.m30893a()), null)));
    }

    @NotNull
    /* renamed from: H1 */
    public final Function2<InterfaceC1879c, Continuation<? super Unit>, Object> m6750H1() {
        return this.dragAndDropSourceHandler;
    }

    /* renamed from: I1 */
    public final void m6751I1(@NotNull Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.dragAndDropSourceHandler = function2;
    }

    /* renamed from: J1 */
    public final void m6752J1(@NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        this.drawDragDecoration = function1;
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public void mo279716onRemeasuredozmzZPI(long size) {
        this.size = size;
    }
}
