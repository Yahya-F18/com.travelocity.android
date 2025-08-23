package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusChangedModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/focus/d;", "Landroidx/compose/ui/focus/g;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/f0;", "", "onFocusChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "d", "Lkotlin/jvm/functions/Function1;", "getOnFocusChanged", "()Lkotlin/jvm/functions/Function1;", "H1", "e", "Landroidx/compose/ui/focus/f0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.d */
/* loaded from: classes.dex */
public final class C3109d extends Modifier.AbstractC3066a implements InterfaceC3115g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC3114f0, Unit> onFocusChanged;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC3114f0 focusState;

    public C3109d(@NotNull Function1<? super InterfaceC3114f0, Unit> function1) {
        this.onFocusChanged = function1;
    }

    /* renamed from: H1 */
    public final void m12938H1(@NotNull Function1<? super InterfaceC3114f0, Unit> function1) {
        this.onFocusChanged = function1;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        if (Intrinsics.m123810e(this.focusState, focusState)) {
            return;
        }
        this.focusState = focusState;
        this.onFocusChanged.invoke(focusState);
    }
}
