package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import cu3.C20692c;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p500p0.C59138b;
import p501p1.C59272i;
import p501p1.InterfaceC59294q;

/* compiled from: RectListNode.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\bR\u0018\u0010#\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Landroidx/compose/foundation/l1;", "Landroidx/compose/ui/Modifier$a;", "Lp1/q;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "Ld1/i;", "rect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "coordinates", "", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "onDetach", "()V", "Lp0/b;", "Landroid/graphics/Rect;", "I1", "()Lp0/b;", "rects", "N1", "(Lp0/b;)V", "newRect", "L1", "(Landroid/graphics/Rect;)V", "layoutCoordinates", "H1", "(Landroidx/compose/ui/layout/w;Ld1/i;)Landroid/graphics/Rect;", "d", "Lkotlin/jvm/functions/Function1;", "J1", "()Lkotlin/jvm/functions/Function1;", "M1", "e", "Landroid/graphics/Rect;", "androidRect", "Landroid/view/View;", "K1", "()Landroid/view/View;", "view", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.l1 */
/* loaded from: classes.dex */
public abstract class AbstractC1967l1 extends Modifier.AbstractC3066a implements InterfaceC59294q {

    /* renamed from: d, reason: from kotlin metadata */
    public Function1<? super InterfaceC3348w, C21063i> rect;

    /* renamed from: e, reason: from kotlin metadata */
    public Rect androidRect;

    public AbstractC1967l1(Function1<? super InterfaceC3348w, C21063i> function1) {
        this.rect = function1;
    }

    /* renamed from: H1 */
    public final Rect m7195H1(InterfaceC3348w layoutCoordinates, C21063i rect) {
        InterfaceC3348w interfaceC3348wM14159d = C3350x.m14159d(layoutCoordinates);
        long jMo14058s0 = interfaceC3348wM14159d.mo14058s0(layoutCoordinates, rect.m61935t());
        long jMo14058s02 = interfaceC3348wM14159d.mo14058s0(layoutCoordinates, rect.m61936u());
        long jMo14058s03 = interfaceC3348wM14159d.mo14058s0(layoutCoordinates, rect.m61926k());
        long jMo14058s04 = interfaceC3348wM14159d.mo14058s0(layoutCoordinates, rect.m61927l());
        return new Rect(C38171b.m114355d(C20692c.m60638k(C21061g.m61896m(jMo14058s0), C21061g.m61896m(jMo14058s02), C21061g.m61896m(jMo14058s03), C21061g.m61896m(jMo14058s04))), C38171b.m114355d(C20692c.m60638k(C21061g.m61897n(jMo14058s0), C21061g.m61897n(jMo14058s02), C21061g.m61897n(jMo14058s03), C21061g.m61897n(jMo14058s04))), C38171b.m114355d(C20692c.m60635h(C21061g.m61896m(jMo14058s0), C21061g.m61896m(jMo14058s02), C21061g.m61896m(jMo14058s03), C21061g.m61896m(jMo14058s04))), C38171b.m114355d(C20692c.m60635h(C21061g.m61897n(jMo14058s0), C21061g.m61897n(jMo14058s02), C21061g.m61897n(jMo14058s03), C21061g.m61897n(jMo14058s04))));
    }

    @NotNull
    /* renamed from: I1 */
    public abstract C59138b<Rect> mo7181I1();

    /* renamed from: J1 */
    public Function1<InterfaceC3348w, C21063i> m7196J1() {
        return this.rect;
    }

    @NotNull
    /* renamed from: K1 */
    public final View m7197K1() {
        return C59272i.m185276a(this);
    }

    /* renamed from: L1 */
    public final void m7198L1(Rect newRect) {
        C59138b<Rect> c59138bMo7181I1 = mo7181I1();
        Rect rect = this.androidRect;
        if (rect != null) {
            c59138bMo7181I1.m185085w(rect);
        }
        if (newRect != null && !newRect.isEmpty()) {
            c59138bMo7181I1.m185067c(newRect);
        }
        mo7182N1(c59138bMo7181I1);
        this.androidRect = newRect;
    }

    /* renamed from: M1 */
    public void m7199M1(Function1<? super InterfaceC3348w, C21063i> function1) {
        this.rect = function1;
    }

    /* renamed from: N1 */
    public abstract void mo7182N1(@NotNull C59138b<Rect> rects);

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        super.onDetach();
        m7198L1(null);
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        Rect rectM7195H1;
        if (m7196J1() == null) {
            C21063i c21063iM14157b = C3350x.m14157b(coordinates);
            rectM7195H1 = new Rect(C38171b.m114355d(c21063iM14157b.m61930o()), C38171b.m114355d(c21063iM14157b.m61933r()), C38171b.m114355d(c21063iM14157b.m61931p()), C38171b.m114355d(c21063iM14157b.m61924i()));
        } else {
            Function1<InterfaceC3348w, C21063i> function1M7196J1 = m7196J1();
            Intrinsics.m123812g(function1M7196J1);
            rectM7195H1 = m7195H1(coordinates, function1M7196J1.invoke(coordinates));
        }
        m7198L1(rectM7195H1);
    }
}
