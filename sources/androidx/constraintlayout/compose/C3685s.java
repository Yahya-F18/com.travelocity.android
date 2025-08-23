package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/constraintlayout/compose/s;", "Landroidx/constraintlayout/compose/j;", "<init>", "()V", "", "id", "Landroidx/constraintlayout/compose/g;", "p", "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/g;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/f;", "", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "o", "(Landroidx/constraintlayout/compose/g;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/f;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.s */
/* loaded from: classes.dex */
public final class C3685s extends AbstractC3668j {
    @NotNull
    /* renamed from: o */
    public final C3660f m15777o(@NotNull C3662g ref, @NotNull Function1<? super C3660f, Unit> constrainBlock) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
        C3660f c3660f = new C3660f(ref.getId());
        constrainBlock.invoke(c3660f);
        m15682l().addAll(c3660f.m15647k());
        return c3660f;
    }

    @NotNull
    /* renamed from: p */
    public final C3662g m15778p(@NotNull Object id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new C3662g(id4);
    }
}
