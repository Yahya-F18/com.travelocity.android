package p501p1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;
import p500p0.C59138b;

/* compiled from: DelegatableNode.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\n\u001a\u00020\t*\u00020\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\"\u0010\u000e\u001a\u00020\r*\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001d\u001a\u00020\u001c*\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0006¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u0001H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b%\u0010&\"\u0018\u0010)\u001a\u00020\t*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m122960d2 = {"Lp0/b;", "Landroidx/compose/ui/Modifier$a;", "node", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp0/b;Landroidx/compose/ui/Modifier$a;)V", "Lp1/g;", "Lp1/p0;", "type", "", "e", "(Lp1/g;I)Z", "kind", "Landroidx/compose/ui/node/l;", "h", "(Lp1/g;I)Landroidx/compose/ui/node/l;", "Landroidx/compose/ui/node/LayoutNode;", "m", "(Lp1/g;)Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/m;", "n", "(Lp1/g;)Landroidx/compose/ui/node/m;", "Ll2/d;", "i", "(Lp1/g;)Ll2/d;", "Landroidx/compose/ui/graphics/x0;", "j", "(Lp1/g;)Landroidx/compose/ui/graphics/x0;", "Ll2/t;", "l", "(Lp1/g;)Ll2/t;", "Landroidx/compose/ui/layout/w;", "k", "(Lp1/g;)Landroidx/compose/ui/layout/w;", "Lp1/x;", "d", "(Landroidx/compose/ui/Modifier$a;)Lp1/x;", "g", "(Lp0/b;)Landroidx/compose/ui/Modifier$a;", PhoneLaunchActivity.TAG, "(Lp1/g;)Z", "isDelegationRoot", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.h */
/* loaded from: classes.dex */
public final class C59269h {
    /* renamed from: c */
    public static final void m185261c(C59138b<Modifier.AbstractC3066a> c59138b, Modifier.AbstractC3066a abstractC3066a) {
        C59138b<LayoutNode> c59138bM14320y0 = m185271m(abstractC3066a).m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            int i14 = iM185079q - 1;
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            do {
                c59138b.m185067c(layoutNodeArrM185078p[i14].getNodes().getHead());
                i14--;
            } while (i14 >= 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final InterfaceC59308x m185262d(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if ((C59293p0.m185387a(2) & abstractC3066a.getKindSet()) != 0) {
            if (abstractC3066a instanceof InterfaceC59308x) {
                return (InterfaceC59308x) abstractC3066a;
            }
            if (abstractC3066a instanceof AbstractC59275j) {
                Modifier.AbstractC3066a delegate$ui_release = ((AbstractC59275j) abstractC3066a).getDelegate();
                while (delegate$ui_release != 0) {
                    if (delegate$ui_release instanceof InterfaceC59308x) {
                        return (InterfaceC59308x) delegate$ui_release;
                    }
                    delegate$ui_release = (!(delegate$ui_release instanceof AbstractC59275j) || (C59293p0.m185387a(2) & delegate$ui_release.getKindSet()) == 0) ? delegate$ui_release.getChild() : ((AbstractC59275j) delegate$ui_release).getDelegate();
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final boolean m185263e(@NotNull InterfaceC59266g interfaceC59266g, int i14) {
        return (interfaceC59266g.getNode().getAggregateChildKindSet() & i14) != 0;
    }

    /* renamed from: f */
    public static final boolean m185264f(@NotNull InterfaceC59266g interfaceC59266g) {
        return interfaceC59266g.getNode() == interfaceC59266g;
    }

    /* renamed from: g */
    public static final Modifier.AbstractC3066a m185265g(C59138b<Modifier.AbstractC3066a> c59138b) {
        if (c59138b == null || c59138b.m185081s()) {
            return null;
        }
        return c59138b.m185087y(c59138b.getSize() - 1);
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC3386l m185266h(@NotNull InterfaceC59266g interfaceC59266g, int i14) {
        AbstractC3386l coordinator = interfaceC59266g.getNode().getCoordinator();
        Intrinsics.m123812g(coordinator);
        if (coordinator.mo14379K2() != interfaceC59266g || !C59295q0.m185396i(i14)) {
            return coordinator;
        }
        AbstractC3386l abstractC3386lM14638L2 = coordinator.getWrapped();
        Intrinsics.m123812g(abstractC3386lM14638L2);
        return abstractC3386lM14638L2;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC42755d m185267i(@NotNull InterfaceC59266g interfaceC59266g) {
        return m185271m(interfaceC59266g).getDensity();
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC3241x0 m185268j(@NotNull InterfaceC59266g interfaceC59266g) {
        return m185272n(interfaceC59266g).getGraphicsContext();
    }

    @NotNull
    /* renamed from: k */
    public static final InterfaceC3348w m185269k(@NotNull InterfaceC59266g interfaceC59266g) {
        if (!interfaceC59266g.getNode().getIsAttached()) {
            C56809a.m177183b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        InterfaceC3348w interfaceC3348wMo14535L1 = m185266h(interfaceC59266g, C59293p0.m185387a(2)).mo14535L1();
        if (!interfaceC3348wMo14535L1.isAttached()) {
            C56809a.m177183b("LayoutCoordinates is not attached.");
        }
        return interfaceC3348wMo14535L1;
    }

    @NotNull
    /* renamed from: l */
    public static final EnumC42771t m185270l(@NotNull InterfaceC59266g interfaceC59266g) {
        return m185271m(interfaceC59266g).getLayoutDirection();
    }

    @NotNull
    /* renamed from: m */
    public static final LayoutNode m185271m(@NotNull InterfaceC59266g interfaceC59266g) {
        AbstractC3386l coordinator = interfaceC59266g.getNode().getCoordinator();
        if (coordinator != null) {
            return coordinator.getLayoutNode();
        }
        C56809a.m177184c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC3387m m185272n(@NotNull InterfaceC59266g interfaceC59266g) {
        InterfaceC3387m interfaceC3387mM14299p0 = m185271m(interfaceC59266g).getOwner();
        if (interfaceC3387mM14299p0 != null) {
            return interfaceC3387mM14299p0;
        }
        C56809a.m177184c("This node does not have an owner.");
        throw new KotlinNothingValueException();
    }
}
