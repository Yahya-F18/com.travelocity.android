package androidx.compose.foundation;

import android.graphics.Rect;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p500p0.C59138b;

/* compiled from: SystemGestureExclusion.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/z;", "Landroidx/compose/foundation/l1;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "Ld1/i;", "rect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lp0/b;", "Landroid/graphics/Rect;", "I1", "()Lp0/b;", "rects", "", "N1", "(Lp0/b;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.z */
/* loaded from: classes.dex */
public final class C2664z extends AbstractC1967l1 {
    public C2664z(Function1<? super InterfaceC3348w, C21063i> function1) {
        super(function1);
    }

    @Override // androidx.compose.foundation.AbstractC1967l1
    @NotNull
    /* renamed from: I1 */
    public C59138b<Rect> mo7181I1() {
        C59138b<Rect> c59138b = new C59138b<>(new Rect[16], 0);
        c59138b.m185069e(c59138b.getSize(), m7197K1().getSystemGestureExclusionRects());
        return c59138b;
    }

    @Override // androidx.compose.foundation.AbstractC1967l1
    /* renamed from: N1 */
    public void mo7182N1(@NotNull C59138b<Rect> rects) {
        m7197K1().setSystemGestureExclusionRects(rects.m185072j());
    }
}
