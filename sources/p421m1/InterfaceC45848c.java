package p421m1;

import androidx.compose.p019ui.platform.InterfaceC3450c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.InterfaceC42755d;

/* compiled from: SuspendingPointerInputFilter.kt */
@RestrictsSuspension
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00128&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00168VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, m122960d2 = {"Lm1/c;", "Ll2/d;", "Lm1/o;", "pass", "Lm1/m;", "b0", "(Lm1/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "J0", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X", "Ll2/r;", "b", "()J", "size", "Ld1/m;", "O0", "extendedTouchPadding", "b1", "()Lm1/m;", "currentEvent", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.c */
/* loaded from: classes.dex */
public interface InterfaceC45848c extends InterfaceC42755d {
    /* renamed from: G0 */
    static /* synthetic */ Object m144389G0(InterfaceC45848c interfaceC45848c, EnumC45872o enumC45872o, Continuation continuation, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i14 & 1) != 0) {
            enumC45872o = EnumC45872o.Main;
        }
        return interfaceC45848c.mo144396b0(enumC45872o, continuation);
    }

    /* renamed from: c0 */
    static /* synthetic */ <T> Object m144390c0(InterfaceC45848c interfaceC45848c, long j14, Function2<? super InterfaceC45848c, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return function2.invoke(interfaceC45848c, continuation);
    }

    /* renamed from: u0 */
    static /* synthetic */ <T> Object m144391u0(InterfaceC45848c interfaceC45848c, long j14, Function2<? super InterfaceC45848c, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return function2.invoke(interfaceC45848c, continuation);
    }

    /* renamed from: J0 */
    default <T> Object mo144392J0(long j14, @NotNull Function2<? super InterfaceC45848c, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return m144391u0(this, j14, function2, continuation);
    }

    /* renamed from: O0 */
    default long mo144393O0() {
        return C21067m.INSTANCE.m61975b();
    }

    /* renamed from: X */
    default <T> Object mo144394X(long j14, @NotNull Function2<? super InterfaceC45848c, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return m144390c0(this, j14, function2, continuation);
    }

    /* renamed from: b */
    long mo144395b();

    /* renamed from: b0 */
    Object mo144396b0(@NotNull EnumC45872o enumC45872o, @NotNull Continuation<? super C45868m> continuation);

    @NotNull
    /* renamed from: b1 */
    C45868m mo144397b1();

    @NotNull
    InterfaceC3450c3 getViewConfiguration();
}
