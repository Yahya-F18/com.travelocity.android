package androidx.compose.p019ui.input.key;

import android.view.KeyEvent;
import androidx.compose.p019ui.Modifier;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SoftwareKeyboardInterceptionModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/input/key/a;", "Landroidx/compose/ui/input/key/j;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/c;", "", "onEvent", "onPreEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "event", "M", "(Landroid/view/KeyEvent;)Z", Defaults.ABLY_VERSION_PARAM, "d", "Lkotlin/jvm/functions/Function1;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "H1", "(Lkotlin/jvm/functions/Function1;)V", "e", "getOnPreEvent", "I1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.key.a */
/* loaded from: classes.dex */
public final class C3251a extends Modifier.AbstractC3066a implements InterfaceC3260j {

    /* renamed from: d, reason: from kotlin metadata */
    public Function1<? super C3253c, Boolean> onEvent;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super C3253c, Boolean> onPreEvent;

    public C3251a(Function1<? super C3253c, Boolean> function1, Function1<? super C3253c, Boolean> function12) {
        this.onEvent = function1;
        this.onPreEvent = function12;
    }

    /* renamed from: H1 */
    public final void m13774H1(Function1<? super C3253c, Boolean> function1) {
        this.onEvent = function1;
    }

    /* renamed from: I1 */
    public final void m13775I1(Function1<? super C3253c, Boolean> function1) {
        this.onPreEvent = function1;
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3260j
    /* renamed from: M */
    public boolean mo13776M(@NotNull KeyEvent event) {
        Function1<? super C3253c, Boolean> function1 = this.onEvent;
        if (function1 != null) {
            return function1.invoke(C3253c.m13809a(event)).booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3260j
    /* renamed from: v */
    public boolean mo13777v(@NotNull KeyEvent event) {
        Function1<? super C3253c, Boolean> function1 = this.onPreEvent;
        if (function1 != null) {
            return function1.invoke(C3253c.m13809a(event)).booleanValue();
        }
        return false;
    }
}
