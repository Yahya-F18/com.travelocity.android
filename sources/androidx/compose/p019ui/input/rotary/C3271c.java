package androidx.compose.p019ui.input.rotary;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: RotaryInputModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/input/rotary/c;", "Landroidx/compose/ui/input/rotary/b;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/rotary/d;", "", "onEvent", "onPreEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "event", "m1", "(Landroidx/compose/ui/input/rotary/d;)Z", "I0", "d", "Lkotlin/jvm/functions/Function1;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "H1", "(Lkotlin/jvm/functions/Function1;)V", "e", "getOnPreEvent", "I1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.rotary.c */
/* loaded from: classes.dex */
public final class C3271c extends Modifier.AbstractC3066a implements InterfaceC3270b {

    /* renamed from: d, reason: from kotlin metadata */
    public Function1<? super RotaryScrollEvent, Boolean> onEvent;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super RotaryScrollEvent, Boolean> onPreEvent;

    public C3271c(Function1<? super RotaryScrollEvent, Boolean> function1, Function1<? super RotaryScrollEvent, Boolean> function12) {
        this.onEvent = function1;
        this.onPreEvent = function12;
    }

    /* renamed from: H1 */
    public final void m13884H1(Function1<? super RotaryScrollEvent, Boolean> function1) {
        this.onEvent = function1;
    }

    @Override // androidx.compose.p019ui.input.rotary.InterfaceC3270b
    /* renamed from: I0 */
    public boolean mo13882I0(@NotNull RotaryScrollEvent event) {
        Function1<? super RotaryScrollEvent, Boolean> function1 = this.onPreEvent;
        if (function1 != null) {
            return function1.invoke(event).booleanValue();
        }
        return false;
    }

    /* renamed from: I1 */
    public final void m13885I1(Function1<? super RotaryScrollEvent, Boolean> function1) {
        this.onPreEvent = function1;
    }

    @Override // androidx.compose.p019ui.input.rotary.InterfaceC3270b
    /* renamed from: m1 */
    public boolean mo13883m1(@NotNull RotaryScrollEvent event) {
        Function1<? super RotaryScrollEvent, Boolean> function1 = this.onEvent;
        if (function1 != null) {
            return function1.invoke(event).booleanValue();
        }
        return false;
    }
}
