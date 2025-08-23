package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.constraintlayout.compose.InterfaceC3687u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DslConstraintSet.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B,\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/compose/u;", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/s;", "", "Lkotlin/ExtensionFunctionType;", "description", "Landroidx/constraintlayout/compose/n;", "extendFrom", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/constraintlayout/compose/n;)V", "Landroidx/constraintlayout/compose/n0;", "state", "g", "(Landroidx/constraintlayout/compose/n0;)V", "d", "Lkotlin/jvm/functions/Function1;", "getDescription", "()Lkotlin/jvm/functions/Function1;", "e", "Landroidx/constraintlayout/compose/n;", "()Landroidx/constraintlayout/compose/n;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.a0 */
/* loaded from: classes.dex */
public final class C3651a0 implements InterfaceC3687u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3685s, Unit> description;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC3676n extendFrom;

    /* JADX WARN: Multi-variable type inference failed */
    public C3651a0(@NotNull Function1<? super C3685s, Unit> description, InterfaceC3676n interfaceC3676n) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.description = description;
        this.extendFrom = interfaceC3676n;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3687u, androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: a */
    public void mo15608a(@NotNull C3677n0 c3677n0, @NotNull List<? extends InterfaceC3318j0> list) {
        InterfaceC3687u.a.m15779a(this, c3677n0, list);
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: c */
    public boolean mo15609c(@NotNull List<? extends InterfaceC3318j0> list) {
        return InterfaceC3687u.a.m15780b(this, list);
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3687u
    /* renamed from: d, reason: from getter */
    public InterfaceC3676n getExtendFrom() {
        return this.extendFrom;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3687u
    /* renamed from: g */
    public void mo15611g(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C3685s c3685s = new C3685s();
        this.description.invoke(c3685s);
        c3685s.m15672a(state);
    }

    public /* synthetic */ C3651a0(Function1 function1, InterfaceC3676n interfaceC3676n, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i14 & 2) != 0 ? null : interfaceC3676n);
    }
}
