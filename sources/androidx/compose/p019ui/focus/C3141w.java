package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusProperties.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/focus/w;", "Landroidx/compose/ui/focus/u;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/focus/x;", "focusPropertiesScope", "<init>", "(Landroidx/compose/ui/focus/x;)V", "Landroidx/compose/ui/focus/r;", "focusProperties", "", "h1", "(Landroidx/compose/ui/focus/r;)V", "d", "Landroidx/compose/ui/focus/x;", "getFocusPropertiesScope", "()Landroidx/compose/ui/focus/x;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.w */
/* loaded from: classes.dex */
public final class C3141w extends Modifier.AbstractC3066a implements InterfaceC3139u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3142x focusPropertiesScope;

    public C3141w(@NotNull InterfaceC3142x interfaceC3142x) {
        this.focusPropertiesScope = interfaceC3142x;
    }

    /* renamed from: H1 */
    public final void m13088H1(@NotNull InterfaceC3142x interfaceC3142x) {
        this.focusPropertiesScope = interfaceC3142x;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        this.focusPropertiesScope.mo13086a(focusProperties);
    }
}
