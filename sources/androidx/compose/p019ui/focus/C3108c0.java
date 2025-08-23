package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusRequesterModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/focus/c0;", "Landroidx/compose/ui/focus/a0;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/focus/y;", "focusRequester", "<init>", "(Landroidx/compose/ui/focus/y;)V", "", "onAttach", "()V", "onDetach", "d", "Landroidx/compose/ui/focus/y;", "getFocusRequester", "()Landroidx/compose/ui/focus/y;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.c0 */
/* loaded from: classes.dex */
public final class C3108c0 extends Modifier.AbstractC3066a implements InterfaceC3104a0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C3143y focusRequester;

    public C3108c0(@NotNull C3143y c3143y) {
        this.focusRequester = c3143y;
    }

    /* renamed from: H1 */
    public final void m12937H1(@NotNull C3143y c3143y) {
        this.focusRequester = c3143y;
    }

    @NotNull
    public final C3143y getFocusRequester() {
        return this.focusRequester;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        this.focusRequester.m13094f().m185067c(this);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.focusRequester.m13094f().m185085w(this);
        super.onDetach();
    }
}
