package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p501p1.InterfaceC59290o;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/draw/i;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "onDraw", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lf1/c;", "draw", "(Lf1/c;)V", "d", "Lkotlin/jvm/functions/Function1;", "getOnDraw", "()Lkotlin/jvm/functions/Function1;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.draw.i */
/* loaded from: classes.dex */
public final class C3081i extends Modifier.AbstractC3066a implements InterfaceC59290o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC26244f, Unit> onDraw;

    public C3081i(@NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        this.onDraw = function1;
    }

    /* renamed from: H1 */
    public final void m12845H1(@NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        this.onDraw = function1;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        this.onDraw.invoke(interfaceC26241c);
        interfaceC26241c.mo77875z0();
    }
}
