package androidx.compose.p019ui;

import androidx.compose.p019ui.Modifier;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.C59269h;

/* compiled from: ComposedModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/g;", "Landroidx/compose/ui/Modifier$a;", "Ln0/r;", "map", "<init>", "(Ln0/r;)V", "", "onAttach", "()V", "value", "d", "Ln0/r;", "getMap", "()Ln0/r;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.g */
/* loaded from: classes.dex */
public final class C3145g extends Modifier.AbstractC3066a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53486r map;

    public C3145g(@NotNull InterfaceC53486r interfaceC53486r) {
        this.map = interfaceC53486r;
    }

    /* renamed from: H1 */
    public final void m13103H1(@NotNull InterfaceC53486r interfaceC53486r) {
        this.map = interfaceC53486r;
        C59269h.m185271m(this).mo14283i(interfaceC53486r);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        C59269h.m185271m(this).mo14283i(this.map);
    }
}
