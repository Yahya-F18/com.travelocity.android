package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.layout.C3295b1;
import androidx.compose.p019ui.layout.InterfaceC3292a1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p501p1.C59263f;

/* compiled from: FocusRestorer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "b", "Landroidx/compose/ui/layout/a1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/layout/a1$a;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.d0 */
/* loaded from: classes.dex */
public final class C3110d0 {

    /* compiled from: FocusRestorer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.d0$a */
    public static final class a extends Lambda implements Function0<Object> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f17959d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FocusTargetNode focusTargetNode) {
            super(0);
            this.f17959d = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(this.f17959d.getPreviouslyFocusedChildHash());
        }
    }

    /* renamed from: a */
    public static final InterfaceC3292a1.a m12939a(@NotNull FocusTargetNode focusTargetNode) {
        InterfaceC3292a1 interfaceC3292a1;
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(focusTargetNode);
        if (focusTargetNodeM13025b == null || (interfaceC3292a1 = (InterfaceC3292a1) C59263f.m185257a(focusTargetNodeM13025b, C3295b1.m13976a())) == null) {
            return null;
        }
        return interfaceC3292a1.mo8021a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0059, code lost:
    
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m12940b(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.FocusTargetNode r11) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3110d0.m12940b(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x003a, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m12941c(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.FocusTargetNode r11) {
        /*
            androidx.compose.ui.focus.g0 r0 = r11.m12922O1()
            boolean r0 = r0.mo12973b()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = p501p1.C59293p0.m185387a(r0)
            androidx.compose.ui.Modifier$a r2 = r11.getNode()
            boolean r2 = r2.getIsAttached()
            if (r2 == 0) goto Lde
            p0.b r2 = new p0.b
            r3 = 16
            androidx.compose.ui.Modifier$a[] r4 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r3]
            r2.<init>(r4, r1)
            androidx.compose.ui.Modifier$a r4 = r11.getNode()
            androidx.compose.ui.Modifier$a r4 = r4.getChild()
            if (r4 != 0) goto L37
            androidx.compose.ui.Modifier$a r4 = r11.getNode()
            p501p1.C59269h.m185259a(r2, r4)
            goto L3a
        L37:
            r2.m185067c(r4)
        L3a:
            boolean r4 = r2.m185082t()
            if (r4 == 0) goto Ldd
            int r4 = r2.getSize()
            r5 = 1
            int r4 = r4 - r5
            java.lang.Object r4 = r2.m185087y(r4)
            androidx.compose.ui.Modifier$a r4 = (androidx.compose.p019ui.Modifier.AbstractC3066a) r4
            int r6 = r4.getAggregateChildKindSet()
            r6 = r6 & r0
            if (r6 != 0) goto L57
            p501p1.C59269h.m185259a(r2, r4)
            goto L3a
        L57:
            if (r4 == 0) goto L3a
            int r6 = r4.getKindSet()
            r6 = r6 & r0
            if (r6 == 0) goto Ld7
            r6 = 0
            r7 = r6
        L62:
            if (r4 == 0) goto L3a
            boolean r8 = r4 instanceof androidx.compose.p019ui.focus.FocusTargetNode
            if (r8 == 0) goto L96
            androidx.compose.ui.focus.FocusTargetNode r4 = (androidx.compose.p019ui.focus.FocusTargetNode) r4
            androidx.compose.ui.focus.g0 r8 = r4.m12922O1()
            boolean r8 = r8.mo12973b()
            if (r8 == 0) goto Ld2
            androidx.compose.ui.node.LayoutNode r0 = p501p1.C59269h.m185271m(r4)
            int r0 = r0.getCompositeKeyHash()
            r11.m12927W1(r0)
            n0.u1 r0 = p723x0.C81232j.m256827d()
            java.lang.Object r0 = p501p1.C59263f.m185257a(r11, r0)
            x0.h r0 = (p723x0.InterfaceC81230h) r0
            if (r0 == 0) goto L95
            androidx.compose.ui.focus.d0$a r1 = new androidx.compose.ui.focus.d0$a
            r1.<init>(r11)
            java.lang.String r11 = "previouslyFocusedChildHash"
            r0.mo8095b(r11, r1)
        L95:
            return r5
        L96:
            int r8 = r4.getKindSet()
            r8 = r8 & r0
            if (r8 == 0) goto Ld2
            boolean r8 = r4 instanceof p501p1.AbstractC59275j
            if (r8 == 0) goto Ld2
            r8 = r4
            p1.j r8 = (p501p1.AbstractC59275j) r8
            androidx.compose.ui.Modifier$a r8 = r8.getDelegate()
            r9 = r1
        La9:
            if (r8 == 0) goto Lcf
            int r10 = r8.getKindSet()
            r10 = r10 & r0
            if (r10 == 0) goto Lca
            int r9 = r9 + 1
            if (r9 != r5) goto Lb8
            r4 = r8
            goto Lca
        Lb8:
            if (r7 != 0) goto Lc1
            p0.b r7 = new p0.b
            androidx.compose.ui.Modifier$a[] r10 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r3]
            r7.<init>(r10, r1)
        Lc1:
            if (r4 == 0) goto Lc7
            r7.m185067c(r4)
            r4 = r6
        Lc7:
            r7.m185067c(r8)
        Lca:
            androidx.compose.ui.Modifier$a r8 = r8.getChild()
            goto La9
        Lcf:
            if (r9 != r5) goto Ld2
            goto L62
        Ld2:
            androidx.compose.ui.Modifier$a r4 = p501p1.C59269h.m185260b(r7)
            goto L62
        Ld7:
            androidx.compose.ui.Modifier$a r4 = r4.getChild()
            goto L57
        Ldd:
            return r1
        Lde:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3110d0.m12941c(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }
}
