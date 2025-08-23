package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;

/* compiled from: FocusEventModifierNode.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/focus/g;", "", "b", "(Landroidx/compose/ui/focus/g;)V", "Landroidx/compose/ui/focus/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/g;)Landroidx/compose/ui/focus/f0;", "Landroidx/compose/ui/focus/FocusTargetNode;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.h */
/* loaded from: classes.dex */
public final class C3117h {

    /* compiled from: FocusEventModifierNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17982a;

        static {
            int[] iArr = new int[EnumC3116g0.values().length];
            try {
                iArr[EnumC3116g0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3116g0.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3116g0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3116g0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17982a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0095, code lost:
    
        continue;
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.focus.InterfaceC3114f0 m12975a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.InterfaceC3115g r12) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3117h.m12975a(androidx.compose.ui.focus.g):androidx.compose.ui.focus.f0");
    }

    /* renamed from: b */
    public static final void m12976b(@NotNull InterfaceC3115g interfaceC3115g) {
        C59269h.m185272n(interfaceC3115g).getFocusOwner().mo12893h(interfaceC3115g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$a] */
    /* renamed from: c */
    public static final void m12977c(@NotNull FocusTargetNode focusTargetNode) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(4096);
        int iM185387a2 = C59293p0.m185387a(1024);
        Modifier.AbstractC3066a node = focusTargetNode.getNode();
        int i14 = iM185387a | iM185387a2;
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a node2 = focusTargetNode.getNode();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNode);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & i14) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i14) != 0) {
                        if (node2 != node && (node2.getKindSet() & iM185387a2) != 0) {
                            return;
                        }
                        if ((node2.getKindSet() & iM185387a) != 0) {
                            AbstractC59275j abstractC59275jM185265g = node2;
                            C59138b c59138b = null;
                            while (abstractC59275jM185265g != 0) {
                                if (abstractC59275jM185265g instanceof InterfaceC3115g) {
                                    InterfaceC3115g interfaceC3115g = (InterfaceC3115g) abstractC59275jM185265g;
                                    interfaceC3115g.onFocusEvent(m12975a(interfaceC3115g));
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
                    }
                    node2 = node2.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            node2 = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
    }
}
