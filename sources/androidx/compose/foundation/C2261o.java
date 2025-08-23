package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;
import p659v1.C77024i;

/* compiled from: Clickable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0012\u001a\u00020\r*\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013JN\u0010\u0014\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/o;", "Landroidx/compose/foundation/a;", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "", "enabled", "", "onClickLabel", "Lv1/i;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lm1/e0;", "O1", "(Lm1/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b2", "(La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.o */
/* loaded from: classes.dex */
public class C2261o extends AbstractC1865a {

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "offset", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.ClickableNode$clickPointerInput$2", m123675f = "Clickable.kt", m123676l = {636}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.o$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11345d;

        /* renamed from: e */
        public /* synthetic */ Object f11346e;

        /* renamed from: f */
        public /* synthetic */ long f11347f;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m279742invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m279742invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
            a aVar = C2261o.this.new a(continuation);
            aVar.f11346e = interfaceC1908d0;
            aVar.f11347f = j14;
            return aVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11345d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f11346e;
                long j14 = this.f11347f;
                if (C2261o.this.getEnabled()) {
                    C2261o c2261o = C2261o.this;
                    this.f11345d = 1;
                    if (c2261o.m6703V1(interfaceC1908d0, j14, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.o$b */
    public static final class b extends Lambda implements Function1<C21061g, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m8489a(long j14) {
            if (C2261o.this.getEnabled()) {
                C2261o.this.m6702U1().invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m8489a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2261o(InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str, C77024i c77024i, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0016l, interfaceC2265p0, z14, str, c77024i, function0);
    }

    /* renamed from: a2 */
    public static /* synthetic */ Object m8487a2(C2261o c2261o, InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
        Object objM7067h = C1934q0.m7067h(interfaceC45853e0, c2261o.new a(null), c2261o.new b(), continuation);
        return objM7067h == C23268a.m68194g() ? objM7067h : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.AbstractC1865a
    /* renamed from: O1 */
    public Object mo6695O1(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation) {
        return m8487a2(this, interfaceC45853e0, continuation);
    }

    /* renamed from: b2 */
    public final void m8488b2(InterfaceC0016l interactionSource, InterfaceC2265p0 indicationNodeFactory, boolean enabled, String onClickLabel, C77024i role, @NotNull Function0<Unit> onClick) {
        m6708Z1(interactionSource, indicationNodeFactory, enabled, onClickLabel, role, onClick);
    }

    public C2261o(InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str, C77024i c77024i, Function0<Unit> function0) {
        super(interfaceC0016l, interfaceC2265p0, z14, str, c77024i, function0, null);
    }
}
