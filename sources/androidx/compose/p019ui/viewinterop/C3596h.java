package androidx.compose.p019ui.viewinterop;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusGroupNode.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/viewinterop/h;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/focus/u;", "<init>", "()V", "Landroidx/compose/ui/focus/r;", "focusProperties", "", "h1", "(Landroidx/compose/ui/focus/r;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.viewinterop.h */
/* loaded from: classes.dex */
public final class C3596h extends Modifier.AbstractC3066a implements InterfaceC3139u {
    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        focusProperties.mo13073r(getNode().getIsAttached() && C3594f.m15477g(this).hasFocusable());
    }
}
