package p501p1;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InnerNodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lp1/j1;", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "onAttach", "onDetach", "", "d", "Z", "H1", "()Z", "setAttachHasBeenRun", "(Z)V", "attachHasBeenRun", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.j1 */
/* loaded from: classes.dex */
public final class C59277j1 extends Modifier.AbstractC3066a {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean attachHasBeenRun;

    public C59277j1() {
        setAggregateChildKindSet$ui_release(0);
    }

    /* renamed from: H1, reason: from getter */
    public final boolean getAttachHasBeenRun() {
        return this.attachHasBeenRun;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        this.attachHasBeenRun = true;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.attachHasBeenRun = false;
    }

    @NotNull
    public String toString() {
        return "<tail>";
    }
}
