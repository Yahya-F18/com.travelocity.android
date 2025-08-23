package p659v1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsNode.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\r\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", "mergingEnabled", "Lv1/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Z)Lv1/n;", "Lkotlin/Function1;", "selector", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "", "e", "(Lv1/n;)I", "i", "Lp1/g1;", "g", "(Landroidx/compose/ui/node/LayoutNode;)Lp1/g1;", "outerMergingSemantics", "Lv1/i;", "h", "(Lv1/n;)Lv1/i;", "role", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v1.o */
/* loaded from: classes.dex */
public final class C77030o {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a A[EDGE_INSN: B:41:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p659v1.C77029n m241532a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.node.LayoutNode r10, boolean r11) {
        /*
            p1.m0 r0 = r10.getNodes()
            r1 = 8
            int r1 = p501p1.C59293p0.m185387a(r1)
            int r2 = p501p1.C59285m0.m185330c(r0)
            r2 = r2 & r1
            r3 = 0
            if (r2 == 0) goto L7a
            androidx.compose.ui.Modifier$a r0 = r0.getHead()
        L16:
            if (r0 == 0) goto L7a
            int r2 = r0.getKindSet()
            r2 = r2 & r1
            if (r2 == 0) goto L6e
            r2 = r0
            r4 = r3
        L21:
            if (r2 == 0) goto L6e
            boolean r5 = r2 instanceof p501p1.InterfaceC59268g1
            if (r5 == 0) goto L29
            r3 = r2
            goto L7a
        L29:
            int r5 = r2.getKindSet()
            r5 = r5 & r1
            if (r5 == 0) goto L69
            boolean r5 = r2 instanceof p501p1.AbstractC59275j
            if (r5 == 0) goto L69
            r5 = r2
            p1.j r5 = (p501p1.AbstractC59275j) r5
            androidx.compose.ui.Modifier$a r5 = r5.getDelegate()
            r6 = 0
            r7 = r6
        L3d:
            r8 = 1
            if (r5 == 0) goto L66
            int r9 = r5.getKindSet()
            r9 = r9 & r1
            if (r9 == 0) goto L61
            int r7 = r7 + 1
            if (r7 != r8) goto L4d
            r2 = r5
            goto L61
        L4d:
            if (r4 != 0) goto L58
            p0.b r4 = new p0.b
            r8 = 16
            androidx.compose.ui.Modifier$a[] r8 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r8]
            r4.<init>(r8, r6)
        L58:
            if (r2 == 0) goto L5e
            r4.m185067c(r2)
            r2 = r3
        L5e:
            r4.m185067c(r5)
        L61:
            androidx.compose.ui.Modifier$a r5 = r5.getChild()
            goto L3d
        L66:
            if (r7 != r8) goto L69
            goto L21
        L69:
            androidx.compose.ui.Modifier$a r2 = p501p1.C59269h.m185260b(r4)
            goto L21
        L6e:
            int r2 = r0.getAggregateChildKindSet()
            r2 = r2 & r1
            if (r2 == 0) goto L7a
            androidx.compose.ui.Modifier$a r0 = r0.getChild()
            goto L16
        L7a:
            kotlin.jvm.internal.Intrinsics.m123812g(r3)
            p1.g1 r3 = (p501p1.InterfaceC59268g1) r3
            androidx.compose.ui.Modifier$a r0 = r3.getNode()
            v1.k r1 = r10.m14222I()
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
            v1.n r2 = new v1.n
            r2.<init>(r0, r11, r10, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p659v1.C77030o.m241532a(androidx.compose.ui.node.LayoutNode, boolean):v1.n");
    }

    /* renamed from: e */
    public static final int m241536e(C77029n c77029n) {
        return c77029n.getId() + 2000000000;
    }

    /* renamed from: f */
    public static final LayoutNode m241537f(@NotNull LayoutNode layoutNode, @NotNull Function1<? super LayoutNode, Boolean> function1) {
        for (LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0(); layoutNodeM14301q0 != null; layoutNodeM14301q0 = layoutNodeM14301q0.m14301q0()) {
            if (function1.invoke(layoutNodeM14301q0).booleanValue()) {
                return layoutNodeM14301q0;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007e A[LOOP:0: B:5:0x0016->B:38:0x007e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083 A[EDGE_INSN: B:43:0x0083->B:39:0x0083 BREAK  A[LOOP:0: B:5:0x0016->B:38:0x007e], SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p501p1.InterfaceC59268g1 m241538g(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.node.LayoutNode r9) {
        /*
            p1.m0 r9 = r9.getNodes()
            r0 = 8
            int r0 = p501p1.C59293p0.m185387a(r0)
            int r1 = p501p1.C59285m0.m185330c(r9)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L83
            androidx.compose.ui.Modifier$a r9 = r9.getHead()
        L16:
            if (r9 == 0) goto L83
            int r1 = r9.getKindSet()
            r1 = r1 & r0
            if (r1 == 0) goto L77
            r1 = r9
            r3 = r2
        L21:
            if (r1 == 0) goto L77
            boolean r4 = r1 instanceof p501p1.InterfaceC59268g1
            if (r4 == 0) goto L32
            r4 = r1
            p1.g1 r4 = (p501p1.InterfaceC59268g1) r4
            boolean r4 = r4.getMergeDescendants()
            if (r4 == 0) goto L72
            r2 = r1
            goto L83
        L32:
            int r4 = r1.getKindSet()
            r4 = r4 & r0
            if (r4 == 0) goto L72
            boolean r4 = r1 instanceof p501p1.AbstractC59275j
            if (r4 == 0) goto L72
            r4 = r1
            p1.j r4 = (p501p1.AbstractC59275j) r4
            androidx.compose.ui.Modifier$a r4 = r4.getDelegate()
            r5 = 0
            r6 = r5
        L46:
            r7 = 1
            if (r4 == 0) goto L6f
            int r8 = r4.getKindSet()
            r8 = r8 & r0
            if (r8 == 0) goto L6a
            int r6 = r6 + 1
            if (r6 != r7) goto L56
            r1 = r4
            goto L6a
        L56:
            if (r3 != 0) goto L61
            p0.b r3 = new p0.b
            r7 = 16
            androidx.compose.ui.Modifier$a[] r7 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r7]
            r3.<init>(r7, r5)
        L61:
            if (r1 == 0) goto L67
            r3.m185067c(r1)
            r1 = r2
        L67:
            r3.m185067c(r4)
        L6a:
            androidx.compose.ui.Modifier$a r4 = r4.getChild()
            goto L46
        L6f:
            if (r6 != r7) goto L72
            goto L21
        L72:
            androidx.compose.ui.Modifier$a r1 = p501p1.C59269h.m185260b(r3)
            goto L21
        L77:
            int r1 = r9.getAggregateChildKindSet()
            r1 = r1 & r0
            if (r1 == 0) goto L83
            androidx.compose.ui.Modifier$a r9 = r9.getChild()
            goto L16
        L83:
            p1.g1 r2 = (p501p1.InterfaceC59268g1) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p659v1.C77030o.m241538g(androidx.compose.ui.node.LayoutNode):p1.g1");
    }

    /* renamed from: h */
    public static final C77024i m241539h(C77029n c77029n) {
        return (C77024i) C77027l.m241492a(c77029n.getUnmergedConfig(), C77032q.f312889a.m241575y());
    }

    /* renamed from: i */
    public static final int m241540i(C77029n c77029n) {
        return c77029n.getId() + Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
    }
}
