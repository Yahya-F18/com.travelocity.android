package androidx.compose.foundation.gestures;

import androidx.compose.foundation.C2659w0;
import androidx.compose.foundation.EnumC2657v0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: Draggable.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/gestures/k;", "Landroidx/compose/foundation/gestures/y;", "Lkotlin/Function1;", "", "", "onDelta", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/r;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "drag", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/foundation/gestures/r;", "dragScope", "Landroidx/compose/foundation/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/w0;", "scrollMutex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.k */
/* loaded from: classes.dex */
public final class C1921k implements InterfaceC1949y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Unit> onDelta;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1935r dragScope = new b();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 scrollMutex = new C2659w0();

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultDraggableState$drag$2", m123675f = "Draggable.kt", m123676l = {626}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9371d;

        /* renamed from: f */
        public final /* synthetic */ EnumC2657v0 f9373f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC1935r, Continuation<? super Unit>, Object> f9374g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC2657v0 enumC2657v0, Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9373f = enumC2657v0;
            this.f9374g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1921k.this.new a(this.f9373f, this.f9374g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9371d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2659w0 c2659w0 = C1921k.this.scrollMutex;
                InterfaceC1935r interfaceC1935r = C1921k.this.dragScope;
                EnumC2657v0 enumC2657v0 = this.f9373f;
                Function2<InterfaceC1935r, Continuation<? super Unit>, Object> function2 = this.f9374g;
                this.f9371d = 1;
                if (c2659w0.m10492f(interfaceC1935r, enumC2657v0, function2, this) == objM68194g) {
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

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/gestures/k$b", "Landroidx/compose/foundation/gestures/r;", "", "pixels", "", "dragBy", "(F)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.k$b */
    public static final class b implements InterfaceC1935r {
        public b() {
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1935r
        public void dragBy(float pixels) {
            C1921k.this.m6928d().invoke(Float.valueOf(pixels));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1921k(@NotNull Function1<? super Float, Unit> function1) {
        this.onDelta = function1;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Float, Unit> m6928d() {
        return this.onDelta;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1949y
    public Object drag(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(enumC2657v0, function2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }
}
