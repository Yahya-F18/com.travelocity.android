package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59294q;

/* compiled from: OnGloballyPositionedModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/layout/u0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/q;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "d", "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.u0 */
/* loaded from: classes.dex */
public final class C3345u0 extends Modifier.AbstractC3066a implements InterfaceC59294q {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC3348w, Unit> callback;

    public C3345u0(@NotNull Function1<? super InterfaceC3348w, Unit> function1) {
        this.callback = function1;
    }

    /* renamed from: H1 */
    public final void m14152H1(@NotNull Function1<? super InterfaceC3348w, Unit> function1) {
        this.callback = function1;
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.callback.invoke(coordinates);
    }
}
