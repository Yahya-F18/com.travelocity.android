package p501p1;

import androidx.collection.C1762k0;
import androidx.collection.C1776r0;
import androidx.compose.p019ui.C3069b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawModifier;
import androidx.compose.p019ui.focus.C3117h;
import androidx.compose.p019ui.focus.C3122j0;
import androidx.compose.p019ui.focus.C3140v;
import androidx.compose.p019ui.focus.FocusEventModifier;
import androidx.compose.p019ui.focus.FocusOrderModifier;
import androidx.compose.p019ui.focus.FocusTargetNode;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import androidx.compose.p019ui.input.key.InterfaceC3257g;
import androidx.compose.p019ui.input.key.InterfaceC3260j;
import androidx.compose.p019ui.input.pointer.PointerInputModifier;
import androidx.compose.p019ui.input.rotary.InterfaceC3270b;
import androidx.compose.p019ui.layout.InterfaceC3302e;
import androidx.compose.p019ui.layout.LayoutModifier;
import androidx.compose.p019ui.layout.OnGloballyPositionedModifier;
import androidx.compose.p019ui.layout.OnPlacedModifier;
import androidx.compose.p019ui.layout.OnRemeasuredModifier;
import androidx.compose.p019ui.layout.ParentDataModifier;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import androidx.compose.p019ui.modifier.ModifierLocalConsumer;
import androidx.compose.p019ui.modifier.ModifierLocalProvider;
import androidx.compose.p019ui.semantics.SemanticsModifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;

/* compiled from: NodeKind.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\b\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001d\"\u001c\u0010\"\u001a\u00020\u0017*\u0006\u0012\u0002\b\u00030\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier$Element;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier$Element;)I", "Landroidx/compose/ui/Modifier$a;", "node", "g", "(Landroidx/compose/ui/Modifier$a;)I", "", "d", "(Landroidx/compose/ui/Modifier$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "remainingSet", "phase", "b", "(Landroidx/compose/ui/Modifier$a;II)V", "selfKindSet", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/focus/u;", "j", "(Landroidx/compose/ui/focus/u;)V", "", "k", "(Landroidx/compose/ui/focus/u;)Z", "h", "Landroidx/collection/k0;", "", "Landroidx/collection/k0;", "classToKindSetMap", "Lp1/p0;", "i", "(I)Z", "includeSelfInTraversal", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.q0 */
/* loaded from: classes.dex */
public final class C59295q0 {

    /* renamed from: a */
    @NotNull
    public static final C1762k0<Object> f235584a = C1776r0.m6231b();

    /* renamed from: a */
    public static final void m185388a(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if (!abstractC3066a.getIsAttached()) {
            C56809a.m177183b("autoInvalidateInsertedNode called on unattached node");
        }
        m185389b(abstractC3066a, -1, 1);
    }

    /* renamed from: b */
    public static final void m185389b(@NotNull Modifier.AbstractC3066a abstractC3066a, int i14, int i15) {
        if (!(abstractC3066a instanceof AbstractC59275j)) {
            m185390c(abstractC3066a, i14 & abstractC3066a.getKindSet(), i15);
            return;
        }
        AbstractC59275j abstractC59275j = (AbstractC59275j) abstractC3066a;
        m185390c(abstractC3066a, abstractC59275j.getSelfKindSet() & i14, i15);
        int i16 = (~abstractC59275j.getSelfKindSet()) & i14;
        for (Modifier.AbstractC3066a delegate$ui_release = abstractC59275j.getDelegate(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild()) {
            m185389b(delegate$ui_release, i16, i15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final void m185390c(Modifier.AbstractC3066a abstractC3066a, int i14, int i15) {
        if (i15 != 0 || abstractC3066a.getShouldAutoInvalidate()) {
            if ((C59293p0.m185387a(2) & i14) != 0 && (abstractC3066a instanceof InterfaceC59308x)) {
                C59312z.m185495b((InterfaceC59308x) abstractC3066a);
                if (i15 == 2) {
                    C59269h.m185266h(abstractC3066a, C59293p0.m185387a(2)).m14657f3();
                }
            }
            if ((C59293p0.m185387a(128) & i14) != 0 && (abstractC3066a instanceof InterfaceC59306w) && i15 != 2) {
                C59269h.m185271m(abstractC3066a).m14220H0();
            }
            if ((C59293p0.m185387a(256) & i14) != 0 && (abstractC3066a instanceof InterfaceC59294q) && i15 != 2) {
                C59269h.m185271m(abstractC3066a).m14223I0();
            }
            if ((C59293p0.m185387a(4) & i14) != 0 && (abstractC3066a instanceof InterfaceC59290o)) {
                C59292p.m185386a((InterfaceC59290o) abstractC3066a);
            }
            if ((C59293p0.m185387a(8) & i14) != 0 && (abstractC3066a instanceof InterfaceC59268g1)) {
                C59271h1.m185274b((InterfaceC59268g1) abstractC3066a);
            }
            if ((C59293p0.m185387a(64) & i14) != 0 && (abstractC3066a instanceof InterfaceC59313z0)) {
                C59250a1.m185238a((InterfaceC59313z0) abstractC3066a);
            }
            if ((C59293p0.m185387a(1024) & i14) != 0 && (abstractC3066a instanceof FocusTargetNode) && i15 != 2) {
                C3122j0.m12984c((FocusTargetNode) abstractC3066a);
            }
            if ((C59293p0.m185387a(2048) & i14) != 0 && (abstractC3066a instanceof InterfaceC3139u)) {
                InterfaceC3139u interfaceC3139u = (InterfaceC3139u) abstractC3066a;
                if (m185398k(interfaceC3139u)) {
                    if (i15 == 2) {
                        m185397j(interfaceC3139u);
                    } else {
                        C3140v.m13087a(interfaceC3139u);
                    }
                }
            }
            if ((i14 & C59293p0.m185387a(4096)) == 0 || !(abstractC3066a instanceof InterfaceC3115g)) {
                return;
            }
            C3117h.m12976b((InterfaceC3115g) abstractC3066a);
        }
    }

    /* renamed from: d */
    public static final void m185391d(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if (!abstractC3066a.getIsAttached()) {
            C56809a.m177183b("autoInvalidateRemovedNode called on unattached node");
        }
        m185389b(abstractC3066a, -1, 2);
    }

    /* renamed from: e */
    public static final void m185392e(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if (!abstractC3066a.getIsAttached()) {
            C56809a.m177183b("autoInvalidateUpdatedNode called on unattached node");
        }
        m185389b(abstractC3066a, -1, 0);
    }

    /* renamed from: f */
    public static final int m185393f(@NotNull Modifier.Element element) {
        int iM185387a = C59293p0.m185387a(1);
        if (element instanceof LayoutModifier) {
            iM185387a |= C59293p0.m185387a(2);
        }
        if (element instanceof DrawModifier) {
            iM185387a |= C59293p0.m185387a(4);
        }
        if (element instanceof SemanticsModifier) {
            iM185387a |= C59293p0.m185387a(8);
        }
        if (element instanceof PointerInputModifier) {
            iM185387a |= C59293p0.m185387a(16);
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            iM185387a |= C59293p0.m185387a(32);
        }
        if (element instanceof FocusEventModifier) {
            iM185387a |= C59293p0.m185387a(4096);
        }
        if (element instanceof FocusOrderModifier) {
            iM185387a |= C59293p0.m185387a(2048);
        }
        if (element instanceof OnGloballyPositionedModifier) {
            iM185387a |= C59293p0.m185387a(256);
        }
        if (element instanceof ParentDataModifier) {
            iM185387a |= C59293p0.m185387a(64);
        }
        return ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) ? C59293p0.m185387a(128) | iM185387a : iM185387a;
    }

    /* renamed from: g */
    public static final int m185394g(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if (abstractC3066a.getKindSet() != 0) {
            return abstractC3066a.getKindSet();
        }
        C1762k0<Object> c1762k0 = f235584a;
        Object objM12795b = C3069b.m12795b(abstractC3066a);
        int iM6221b = c1762k0.m6221b(objM12795b);
        if (iM6221b >= 0) {
            return c1762k0.values[iM6221b];
        }
        int iM185387a = C59293p0.m185387a(1);
        if (abstractC3066a instanceof InterfaceC59308x) {
            iM185387a |= C59293p0.m185387a(2);
        }
        if (abstractC3066a instanceof InterfaceC59290o) {
            iM185387a |= C59293p0.m185387a(4);
        }
        if (abstractC3066a instanceof InterfaceC59268g1) {
            iM185387a |= C59293p0.m185387a(8);
        }
        if (abstractC3066a instanceof InterfaceC59256c1) {
            iM185387a |= C59293p0.m185387a(16);
        }
        if (abstractC3066a instanceof InterfaceC3362g) {
            iM185387a |= C59293p0.m185387a(32);
        }
        if (abstractC3066a instanceof InterfaceC59313z0) {
            iM185387a |= C59293p0.m185387a(64);
        }
        if (abstractC3066a instanceof InterfaceC59306w) {
            iM185387a |= C59293p0.m185387a(128);
        }
        if (abstractC3066a instanceof InterfaceC59294q) {
            iM185387a |= C59293p0.m185387a(256);
        }
        if (abstractC3066a instanceof InterfaceC3302e) {
            iM185387a |= C59293p0.m185387a(512);
        }
        if (abstractC3066a instanceof FocusTargetNode) {
            iM185387a |= C59293p0.m185387a(1024);
        }
        if (abstractC3066a instanceof InterfaceC3139u) {
            iM185387a |= C59293p0.m185387a(2048);
        }
        if (abstractC3066a instanceof InterfaceC3115g) {
            iM185387a |= C59293p0.m185387a(4096);
        }
        if (abstractC3066a instanceof InterfaceC3257g) {
            iM185387a |= C59293p0.m185387a(Segment.SIZE);
        }
        if (abstractC3066a instanceof InterfaceC3270b) {
            iM185387a |= C59293p0.m185387a(Http2.INITIAL_MAX_FRAME_SIZE);
        }
        if (abstractC3066a instanceof InterfaceC59260e) {
            iM185387a |= C59293p0.m185387a(32768);
        }
        if (abstractC3066a instanceof InterfaceC3260j) {
            iM185387a |= C59293p0.m185387a(131072);
        }
        if (abstractC3066a instanceof InterfaceC59283l1) {
            iM185387a |= C59293p0.m185387a(262144);
        }
        c1762k0.m6134s(objM12795b, iM185387a);
        return iM185387a;
    }

    /* renamed from: h */
    public static final int m185395h(@NotNull Modifier.AbstractC3066a abstractC3066a) {
        if (!(abstractC3066a instanceof AbstractC59275j)) {
            return m185394g(abstractC3066a);
        }
        AbstractC59275j abstractC59275j = (AbstractC59275j) abstractC3066a;
        int selfKindSet$ui_release = abstractC59275j.getSelfKindSet();
        for (Modifier.AbstractC3066a delegate$ui_release = abstractC59275j.getDelegate(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild()) {
            selfKindSet$ui_release |= m185395h(delegate$ui_release);
        }
        return selfKindSet$ui_release;
    }

    /* renamed from: i */
    public static final boolean m185396i(int i14) {
        return (i14 & C59293p0.m185387a(128)) != 0;
    }

    /* renamed from: j */
    public static final void m185397j(InterfaceC3139u interfaceC3139u) {
        int iM185387a = C59293p0.m185387a(1024);
        if (!interfaceC3139u.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C59138b c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = interfaceC3139u.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b, interfaceC3139u.getNode());
        } else {
            c59138b.m185067c(child);
        }
        while (c59138b.m185082t()) {
            Modifier.AbstractC3066a abstractC3066aM185265g = (Modifier.AbstractC3066a) c59138b.m185087y(c59138b.getSize() - 1);
            if ((abstractC3066aM185265g.getAggregateChildKindSet() & iM185387a) == 0) {
                C59269h.m185261c(c59138b, abstractC3066aM185265g);
            } else {
                while (true) {
                    if (abstractC3066aM185265g == null) {
                        break;
                    }
                    if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0) {
                        C59138b c59138b2 = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                C3122j0.m12984c((FocusTargetNode) abstractC3066aM185265g);
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i14 = 0;
                                for (Modifier.AbstractC3066a delegate$ui_release = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild()) {
                                    if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC3066aM185265g = delegate$ui_release;
                                        } else {
                                            if (c59138b2 == null) {
                                                c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b2.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b2.m185067c(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b2);
                        }
                    } else {
                        abstractC3066aM185265g = abstractC3066aM185265g.getChild();
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public static final boolean m185398k(InterfaceC3139u interfaceC3139u) {
        C59254c c59254c = C59254c.f235544a;
        c59254c.m185242d();
        interfaceC3139u.mo6733h1(c59254c);
        return c59254c.m185241c();
    }
}
