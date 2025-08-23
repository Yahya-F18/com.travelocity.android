package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.layout.InterfaceC3314i;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;

/* compiled from: BeyondBoundsLayout.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0002\b\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"T", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/e;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/i$a;", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.a */
/* loaded from: classes.dex */
public final class C3103a {
    /* renamed from: a */
    public static final <T> T m12928a(@NotNull FocusTargetNode focusTargetNode, int i14, @NotNull Function1<? super InterfaceC3314i.a, ? extends T> function1) {
        Modifier.AbstractC3066a abstractC3066aM185265g;
        InterfaceC3314i interfaceC3314iM12921N1;
        int iM14079c;
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNode);
        loop0: while (true) {
            if (layoutNodeM185271m == null) {
                abstractC3066aM185265g = null;
                break;
            }
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        abstractC3066aM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i15 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            abstractC3066aM185265g = delegate;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b.m185067c(delegate);
                                        }
                                    }
                                }
                                if (i15 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) abstractC3066aM185265g;
        if ((focusTargetNode2 != null && Intrinsics.m123810e(focusTargetNode2.m12921N1(), focusTargetNode.m12921N1())) || (interfaceC3314iM12921N1 = focusTargetNode.m12921N1()) == null) {
            return null;
        }
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12964h())) {
            iM14079c = InterfaceC3314i.b.INSTANCE.m14077a();
        } else if (C3111e.m12953l(i14, companion.m12957a())) {
            iM14079c = InterfaceC3314i.b.INSTANCE.m14080d();
        } else if (C3111e.m12953l(i14, companion.m12960d())) {
            iM14079c = InterfaceC3314i.b.INSTANCE.m14081e();
        } else if (C3111e.m12953l(i14, companion.m12963g())) {
            iM14079c = InterfaceC3314i.b.INSTANCE.m14082f();
        } else if (C3111e.m12953l(i14, companion.m12961e())) {
            iM14079c = InterfaceC3314i.b.INSTANCE.m14078b();
        } else {
            if (!C3111e.m12953l(i14, companion.m12962f())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iM14079c = InterfaceC3314i.b.INSTANCE.m14079c();
        }
        return (T) interfaceC3314iM12921N1.mo279741layouto7g1Pn8(iM14079c, function1);
    }
}
