package p421m1;

import androidx.collection.C1764l0;
import androidx.collection.C1789y;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p436n1.C53533b;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59293p0;
import p501p1.InterfaceC59256c1;

/* compiled from: HitPathTracker.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0016\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001a\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\u001b\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00104R\u0018\u00108\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0016\u0010=\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010:¨\u0006>"}, m122960d2 = {"Lm1/j;", "Lm1/k;", "Landroidx/compose/ui/Modifier$a;", "modifierNode", "<init>", "(Landroidx/compose/ui/Modifier$a;)V", "", "pointerIdValue", "Landroidx/collection/l0;", "hitNodes", "", "i", "(JLandroidx/collection/l0;)V", "Landroidx/collection/y;", "Lm1/x;", "changes", "Landroidx/compose/ui/layout/w;", "parentCoordinates", "Lm1/g;", "internalPointerEvent", "", "isInBounds", PhoneLaunchActivity.TAG, "(Landroidx/collection/y;Landroidx/compose/ui/layout/w;Lm1/g;Z)Z", "e", "(Lm1/g;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "()V", "n", "b", "(Lm1/g;)V", "", "toString", "()Ljava/lang/String;", "Lm1/m;", "oldEvent", "newEvent", "m", "(Lm1/m;Lm1/m;)Z", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/Modifier$a;", "k", "()Landroidx/compose/ui/Modifier$a;", "Ln1/b;", "Ln1/b;", "l", "()Ln1/b;", "pointerIds", "Landroidx/collection/y;", "relevantChanges", "Landroidx/compose/ui/layout/w;", "coordinates", "g", "Lm1/m;", "pointerEvent", "h", "Z", "wasIn", "isIn", "hasExited", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.j, reason: from toString */
/* loaded from: classes.dex */
public final class Node extends C45864k {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier.AbstractC3066a pointerInputFilter;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC3348w coordinates;

    /* renamed from: g, reason: from kotlin metadata */
    public C45868m pointerEvent;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean wasIn;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C53533b pointerIds = new C53533b();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1789y<PointerInputChange> relevantChanges = new C1789y<>(2);

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isIn = true;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean hasExited = true;

    public Node(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        this.pointerInputFilter = abstractC3066a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0235  */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @Override // p421m1.C45864k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo144455a(@org.jetbrains.annotations.NotNull androidx.collection.C1789y<p421m1.PointerInputChange> r38, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.layout.InterfaceC3348w r39, @org.jetbrains.annotations.NotNull p421m1.C45856g r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p421m1.Node.mo144455a(androidx.collection.y, androidx.compose.ui.layout.w, m1.g, boolean):boolean");
    }

    @Override // p421m1.C45864k
    /* renamed from: b */
    public void mo144456b(@NotNull C45856g internalPointerEvent) {
        super.mo144456b(internalPointerEvent);
        C45868m c45868m = this.pointerEvent;
        if (c45868m == null) {
            return;
        }
        this.wasIn = this.isIn;
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        for (int i14 = 0; i14 < size; i14++) {
            PointerInputChange pointerInputChange = listM144477c.get(i14);
            boolean pressed = pointerInputChange.getPressed();
            boolean zM144417a = internalPointerEvent.m144417a(pointerInputChange.getId());
            boolean z14 = this.isIn;
            if ((!pressed && !zM144417a) || (!pressed && !z14)) {
                this.pointerIds.m167747i(pointerInputChange.getId());
            }
        }
        this.isIn = false;
        this.hasExited = C45874p.m144509i(c45868m.getType(), C45874p.INSTANCE.m144511b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p421m1.C45864k
    /* renamed from: d */
    public void mo144457d() {
        C59138b<Node> c59138bM144467g = m144467g();
        int size = c59138bM144467g.getSize();
        if (size > 0) {
            Node[] nodeArrM185078p = c59138bM144467g.m185078p();
            int i14 = 0;
            do {
                nodeArrM185078p[i14].mo144457d();
                i14++;
            } while (i14 < size);
        }
        AbstractC59275j abstractC59275jM185265g = this.pointerInputFilter;
        int iM185387a = C59293p0.m185387a(16);
        C59138b c59138b = null;
        while (abstractC59275jM185265g != 0) {
            if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                ((InterfaceC59256c1) abstractC59275jM185265g).mo6710m0();
            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                int i15 = 0;
                abstractC59275jM185265g = abstractC59275jM185265g;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM185387a) != 0) {
                        i15++;
                        if (i15 == 1) {
                            abstractC59275jM185265g = delegate;
                        } else {
                            if (c59138b == null) {
                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                            }
                            if (abstractC59275jM185265g != 0) {
                                c59138b.m185067c(abstractC59275jM185265g);
                                abstractC59275jM185265g = 0;
                            }
                            c59138b.m185067c(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    abstractC59275jM185265g = abstractC59275jM185265g;
                }
                if (i15 == 1) {
                }
            }
            abstractC59275jM185265g = C59269h.m185265g(c59138b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // p421m1.C45864k
    /* renamed from: e */
    public boolean mo144458e(@NotNull C45856g internalPointerEvent) {
        C59138b<Node> c59138bM144467g;
        int size;
        boolean z14 = false;
        int i14 = 0;
        z14 = false;
        if (!this.relevantChanges.m6286g() && this.pointerInputFilter.getIsAttached()) {
            C45868m c45868m = this.pointerEvent;
            Intrinsics.m123812g(c45868m);
            InterfaceC3348w interfaceC3348w = this.coordinates;
            Intrinsics.m123812g(interfaceC3348w);
            long jMo14052b = interfaceC3348w.mo14052b();
            AbstractC59275j abstractC59275jM185265g = this.pointerInputFilter;
            int iM185387a = C59293p0.m185387a(16);
            C59138b c59138b = null;
            while (abstractC59275jM185265g != 0) {
                if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                    ((InterfaceC59256c1) abstractC59275jM185265g).mo6698R0(c45868m, EnumC45872o.Final, jMo14052b);
                } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                    int i15 = 0;
                    abstractC59275jM185265g = abstractC59275jM185265g;
                    while (delegate != null) {
                        if ((delegate.getKindSet() & iM185387a) != 0) {
                            i15++;
                            if (i15 == 1) {
                                abstractC59275jM185265g = delegate;
                            } else {
                                if (c59138b == null) {
                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (abstractC59275jM185265g != 0) {
                                    c59138b.m185067c(abstractC59275jM185265g);
                                    abstractC59275jM185265g = 0;
                                }
                                c59138b.m185067c(delegate);
                            }
                        }
                        delegate = delegate.getChild();
                        abstractC59275jM185265g = abstractC59275jM185265g;
                    }
                    if (i15 == 1) {
                    }
                }
                abstractC59275jM185265g = C59269h.m185265g(c59138b);
            }
            if (this.pointerInputFilter.getIsAttached() && (size = (c59138bM144467g = m144467g()).getSize()) > 0) {
                Node[] nodeArrM185078p = c59138bM144467g.m185078p();
                do {
                    nodeArrM185078p[i14].mo144458e(internalPointerEvent);
                    i14++;
                } while (i14 < size);
            }
            z14 = true;
        }
        mo144456b(internalPointerEvent);
        m144461j();
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    @Override // p421m1.C45864k
    /* renamed from: f */
    public boolean mo144459f(@NotNull C1789y<PointerInputChange> changes, @NotNull InterfaceC3348w parentCoordinates, @NotNull C45856g internalPointerEvent, boolean isInBounds) {
        C59138b<Node> c59138bM144467g;
        int size;
        if (this.relevantChanges.m6286g() || !this.pointerInputFilter.getIsAttached()) {
            return false;
        }
        C45868m c45868m = this.pointerEvent;
        Intrinsics.m123812g(c45868m);
        InterfaceC3348w interfaceC3348w = this.coordinates;
        Intrinsics.m123812g(interfaceC3348w);
        long jMo14052b = interfaceC3348w.mo14052b();
        AbstractC59275j abstractC59275jM185265g = this.pointerInputFilter;
        int iM185387a = C59293p0.m185387a(16);
        C59138b c59138b = null;
        while (abstractC59275jM185265g != 0) {
            if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                ((InterfaceC59256c1) abstractC59275jM185265g).mo6698R0(c45868m, EnumC45872o.Initial, jMo14052b);
            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                int i14 = 0;
                abstractC59275jM185265g = abstractC59275jM185265g;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM185387a) != 0) {
                        i14++;
                        if (i14 == 1) {
                            abstractC59275jM185265g = delegate;
                        } else {
                            if (c59138b == null) {
                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                            }
                            if (abstractC59275jM185265g != 0) {
                                c59138b.m185067c(abstractC59275jM185265g);
                                abstractC59275jM185265g = 0;
                            }
                            c59138b.m185067c(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    abstractC59275jM185265g = abstractC59275jM185265g;
                }
                if (i14 == 1) {
                }
            }
            abstractC59275jM185265g = C59269h.m185265g(c59138b);
        }
        if (this.pointerInputFilter.getIsAttached() && (size = (c59138bM144467g = m144467g()).getSize()) > 0) {
            Node[] nodeArrM185078p = c59138bM144467g.m185078p();
            int i15 = 0;
            do {
                Node node = nodeArrM185078p[i15];
                C1789y<PointerInputChange> c1789y = this.relevantChanges;
                InterfaceC3348w interfaceC3348w2 = this.coordinates;
                Intrinsics.m123812g(interfaceC3348w2);
                node.mo144459f(c1789y, interfaceC3348w2, internalPointerEvent, isInBounds);
                i15++;
            } while (i15 < size);
        }
        if (this.pointerInputFilter.getIsAttached()) {
            AbstractC59275j abstractC59275jM185265g2 = this.pointerInputFilter;
            int iM185387a2 = C59293p0.m185387a(16);
            C59138b c59138b2 = null;
            while (abstractC59275jM185265g2 != 0) {
                if (abstractC59275jM185265g2 instanceof InterfaceC59256c1) {
                    ((InterfaceC59256c1) abstractC59275jM185265g2).mo6698R0(c45868m, EnumC45872o.Main, jMo14052b);
                } else if ((abstractC59275jM185265g2.getKindSet() & iM185387a2) != 0 && (abstractC59275jM185265g2 instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate2 = abstractC59275jM185265g2.getDelegate();
                    int i16 = 0;
                    abstractC59275jM185265g2 = abstractC59275jM185265g2;
                    while (delegate2 != null) {
                        if ((delegate2.getKindSet() & iM185387a2) != 0) {
                            i16++;
                            if (i16 == 1) {
                                abstractC59275jM185265g2 = delegate2;
                            } else {
                                if (c59138b2 == null) {
                                    c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (abstractC59275jM185265g2 != 0) {
                                    c59138b2.m185067c(abstractC59275jM185265g2);
                                    abstractC59275jM185265g2 = 0;
                                }
                                c59138b2.m185067c(delegate2);
                            }
                        }
                        delegate2 = delegate2.getChild();
                        abstractC59275jM185265g2 = abstractC59275jM185265g2;
                    }
                    if (i16 == 1) {
                    }
                }
                abstractC59275jM185265g2 = C59269h.m185265g(c59138b2);
            }
        }
        return true;
    }

    @Override // p421m1.C45864k
    /* renamed from: i */
    public void mo144460i(long pointerIdValue, @NotNull C1764l0<Node> hitNodes) {
        if (this.pointerIds.m167742d(pointerIdValue) && !hitNodes.m6238a(this)) {
            this.pointerIds.m167746h(pointerIdValue);
            this.relevantChanges.m6289j(pointerIdValue);
        }
        C59138b<Node> c59138bM144467g = m144467g();
        int size = c59138bM144467g.getSize();
        if (size > 0) {
            Node[] nodeArrM185078p = c59138bM144467g.m185078p();
            int i14 = 0;
            do {
                nodeArrM185078p[i14].mo144460i(pointerIdValue, hitNodes);
                i14++;
            } while (i14 < size);
        }
    }

    /* renamed from: j */
    public final void m144461j() {
        this.relevantChanges.m6281a();
        this.coordinates = null;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final Modifier.AbstractC3066a getPointerInputFilter() {
        return this.pointerInputFilter;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final C53533b getPointerIds() {
        return this.pointerIds;
    }

    /* renamed from: m */
    public final boolean m144464m(C45868m oldEvent, C45868m newEvent) {
        if (oldEvent == null || oldEvent.m144477c().size() != newEvent.m144477c().size()) {
            return true;
        }
        int size = newEvent.m144477c().size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!C21061g.m61893j(oldEvent.m144477c().get(i14).getPosition(), newEvent.m144477c().get(i14).getPosition())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public final void m144465n() {
        this.isIn = true;
    }

    @NotNull
    public String toString() {
        return "Node(pointerInputFilter=" + this.pointerInputFilter + ", children=" + m144467g() + ", pointerIds=" + this.pointerIds + ')';
    }
}
