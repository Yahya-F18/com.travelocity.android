package androidx.compose.foundation.selection;

import androidx.compose.foundation.C2261o;
import androidx.compose.foundation.InterfaceC2265p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p501p1.C59271h1;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;

/* compiled from: Toggleable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/selection/f;", "Landroidx/compose/foundation/o;", "Lw1/a;", "state", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "", "enabled", "Lv1/i;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lw1/a;La0/l;Landroidx/compose/foundation/p0;ZLv1/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c2", "(Lw1/a;La0/l;Landroidx/compose/foundation/p0;ZLv1/i;Lkotlin/jvm/functions/Function0;)V", "Lv1/w;", "N1", "(Lv1/w;)V", "x", "Lw1/a;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.selection.f */
/* loaded from: classes.dex */
public final class C2324f extends C2261o {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public EnumC78664a state;

    public /* synthetic */ C2324f(EnumC78664a enumC78664a, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, C77024i c77024i, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC78664a, interfaceC0016l, interfaceC2265p0, z14, c77024i, function0);
    }

    @Override // androidx.compose.foundation.AbstractC1865a
    /* renamed from: N1 */
    public void mo6694N1(@NotNull InterfaceC77038w interfaceC77038w) {
        C77035t.m241596C0(interfaceC77038w, this.state);
    }

    /* renamed from: c2 */
    public final void m8702c2(@NotNull EnumC78664a state, InterfaceC0016l interactionSource, InterfaceC2265p0 indicationNodeFactory, boolean enabled, C77024i role, @NotNull Function0<Unit> onClick) {
        if (this.state != state) {
            this.state = state;
            C59271h1.m185274b(this);
        }
        super.m8488b2(interactionSource, indicationNodeFactory, enabled, null, role, onClick);
    }

    public C2324f(EnumC78664a enumC78664a, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, C77024i c77024i, Function0<Unit> function0) {
        super(interfaceC0016l, interfaceC2265p0, z14, null, c77024i, function0, null);
        this.state = enumC78664a;
    }
}
