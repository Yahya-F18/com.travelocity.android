package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusEventModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\nR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\b¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/focus/i;", "Landroidx/compose/ui/focus/g;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/f0;", "", "onFocusEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "focusState", "(Landroidx/compose/ui/focus/f0;)V", "d", "Lkotlin/jvm/functions/Function1;", "getOnFocusEvent", "()Lkotlin/jvm/functions/Function1;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.i */
/* loaded from: classes.dex */
public final class C3119i extends Modifier.AbstractC3066a implements InterfaceC3115g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC3114f0, Unit> onFocusEvent;

    public C3119i(@NotNull Function1<? super InterfaceC3114f0, Unit> function1) {
        this.onFocusEvent = function1;
    }

    /* renamed from: H1 */
    public final void m12978H1(@NotNull Function1<? super InterfaceC3114f0, Unit> function1) {
        this.onFocusEvent = function1;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        this.onFocusEvent.invoke(focusState);
    }
}
