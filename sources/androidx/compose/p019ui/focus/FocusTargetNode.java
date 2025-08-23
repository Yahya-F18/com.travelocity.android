package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3317j;
import androidx.compose.p019ui.layout.InterfaceC3314i;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;
import p501p1.C59301t0;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59299s0;

/* compiled from: FocusTargetNode.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00012B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010-\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b,\u0010\u0007\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0013\u00101\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Lp1/e;", "Landroidx/compose/ui/focus/h0;", "Lp1/s0;", "Landroidx/compose/ui/modifier/g;", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", "", "P0", "onDetach", "Landroidx/compose/ui/focus/r;", "M1", "()Landroidx/compose/ui/focus/r;", "L1", "U1", "Q1", "", "d", "Z", "isProcessingCustomExit", "e", "isProcessingCustomEnter", "Landroidx/compose/ui/focus/g0;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/focus/g0;", "committedFocusState", "g", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "", "h", "I", "P1", "()I", "W1", "(I)V", "previouslyFocusedChildHash", "value", "O1", "()Landroidx/compose/ui/focus/g0;", "V1", "(Landroidx/compose/ui/focus/g0;)V", "getFocusState$annotations", "focusState", "Landroidx/compose/ui/layout/i;", "N1", "()Landroidx/compose/ui/layout/i;", "beyondBoundsLayoutParent", "FocusTargetElement", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class FocusTargetNode extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC3118h0, InterfaceC59299s0, InterfaceC3362g {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isProcessingCustomExit;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isProcessingCustomEnter;

    /* renamed from: f, reason: from kotlin metadata */
    public EnumC3116g0 committedFocusState;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: h, reason: from kotlin metadata */
    public int previouslyFocusedChildHash;

    /* compiled from: FocusTargetNode.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusTargetNode;", "<init>", "()V", "create", "()Landroidx/compose/ui/focus/FocusTargetNode;", "node", "", "update", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class FocusTargetElement extends ModifierNodeElement<FocusTargetNode> {
        public static final int $stable = 0;

        @NotNull
        public static final FocusTargetElement INSTANCE = new FocusTargetElement();

        private FocusTargetElement() {
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public int hashCode() {
            return 1739042953;
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void inspectableProperties(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("focusTarget");
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void update(@NotNull FocusTargetNode node) {
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        @NotNull
        /* renamed from: create */
        public FocusTargetNode getNode() {
            return new FocusTargetNode();
        }
    }

    /* compiled from: FocusTargetNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.FocusTargetNode$a */
    public /* synthetic */ class C3101a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17947a;

        static {
            int[] iArr = new int[EnumC3116g0.values().length];
            try {
                iArr[EnumC3116g0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3116g0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3116g0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3116g0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17947a = iArr;
        }
    }

    /* compiled from: FocusTargetNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.FocusTargetNode$b */
    public static final class C3102b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC3136r> f17948d;

        /* renamed from: e */
        public final /* synthetic */ FocusTargetNode f17949e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3102b(Ref.ObjectRef<InterfaceC3136r> objectRef, FocusTargetNode focusTargetNode) {
            super(0);
            this.f17948d = objectRef;
            this.f17949e = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.ui.focus.r] */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f17948d.f160328d = this.f17949e.m12920M1();
        }
    }

    /* renamed from: R1 */
    public static final boolean m12916R1(FocusTargetNode focusTargetNode) {
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            C56809a.m177183b("visitSubtreeIf called on an unattached node");
        }
        C59138b c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = focusTargetNode.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b, focusTargetNode.getNode());
        } else {
            c59138b.m185067c(child);
        }
        while (c59138b.m185082t()) {
            Modifier.AbstractC3066a abstractC3066a = (Modifier.AbstractC3066a) c59138b.m185087y(c59138b.getSize() - 1);
            if ((abstractC3066a.getAggregateChildKindSet() & iM185387a) != 0) {
                for (Modifier.AbstractC3066a child2 = abstractC3066a; child2 != null; child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iM185387a) != 0) {
                        Modifier.AbstractC3066a abstractC3066aM185265g = child2;
                        C59138b c59138b2 = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) abstractC3066aM185265g;
                                if (m12918T1(focusTargetNode2)) {
                                    int i14 = C3101a.f17947a[focusTargetNode2.m12922O1().ordinal()];
                                    if (i14 == 1 || i14 == 2 || i14 == 3) {
                                        return true;
                                    }
                                    if (i14 == 4) {
                                        return false;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i15 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            abstractC3066aM185265g = delegate;
                                        } else {
                                            if (c59138b2 == null) {
                                                c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b2.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b2.m185067c(delegate);
                                        }
                                    }
                                }
                                if (i15 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b2);
                        }
                    }
                }
            }
            C59269h.m185261c(c59138b, abstractC3066a);
        }
        return false;
    }

    /* renamed from: S1 */
    public static final boolean m12917S1(FocusTargetNode focusTargetNode) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNode);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        Modifier.AbstractC3066a abstractC3066aM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) abstractC3066aM185265g;
                                if (m12918T1(focusTargetNode2)) {
                                    int i14 = C3101a.f17947a[focusTargetNode2.m12922O1().ordinal()];
                                    if (i14 != 1 && i14 != 2) {
                                        if (i14 == 3) {
                                            return true;
                                        }
                                        if (i14 != 4) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    return false;
                                }
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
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
        return false;
    }

    /* renamed from: T1 */
    public static final boolean m12918T1(FocusTargetNode focusTargetNode) {
        return focusTargetNode.committedFocusState != null;
    }

    /* renamed from: L1 */
    public final void m12919L1() {
        EnumC3116g0 enumC3116g0M12999i = C3122j0.m12985d(this).m12999i(this);
        if (enumC3116g0M12999i != null) {
            this.committedFocusState = enumC3116g0M12999i;
        } else {
            C56809a.m177184c("committing a node that was not updated in the current transaction");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.ui.Modifier$a] */
    @NotNull
    /* renamed from: M1 */
    public final InterfaceC3136r m12920M1() {
        C59285m0 nodes;
        C3137s c3137s = new C3137s();
        int iM185387a = C59293p0.m185387a(2048);
        int iM185387a2 = C59293p0.m185387a(1024);
        Modifier.AbstractC3066a node = getNode();
        int i14 = iM185387a | iM185387a2;
        if (!getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a node2 = getNode();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(this);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & i14) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i14) != 0) {
                        if (node2 != node && (node2.getKindSet() & iM185387a2) != 0) {
                            return c3137s;
                        }
                        if ((node2.getKindSet() & iM185387a) != 0) {
                            AbstractC59275j abstractC59275jM185265g = node2;
                            C59138b c59138b = null;
                            while (abstractC59275jM185265g != 0) {
                                if (abstractC59275jM185265g instanceof InterfaceC3139u) {
                                    ((InterfaceC3139u) abstractC59275jM185265g).mo6733h1(c3137s);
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
        return c3137s;
    }

    /* renamed from: N1 */
    public final InterfaceC3314i m12921N1() {
        return (InterfaceC3314i) mo14181a(C3317j.m14087a());
    }

    @NotNull
    /* renamed from: O1 */
    public EnumC3116g0 m12922O1() {
        EnumC3116g0 enumC3116g0M12999i;
        C3124k0 c3124k0M12983b = C3122j0.m12983b(this);
        if (c3124k0M12983b != null && (enumC3116g0M12999i = c3124k0M12983b.m12999i(this)) != null) {
            return enumC3116g0M12999i;
        }
        EnumC3116g0 enumC3116g0 = this.committedFocusState;
        return enumC3116g0 == null ? EnumC3116g0.Inactive : enumC3116g0;
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        EnumC3116g0 enumC3116g0M12922O1 = m12922O1();
        m12925U1();
        if (enumC3116g0M12922O1 != m12922O1()) {
            C3117h.m12977c(this);
        }
    }

    /* renamed from: P1, reason: from getter */
    public final int getPreviouslyFocusedChildHash() {
        return this.previouslyFocusedChildHash;
    }

    /* renamed from: Q1 */
    public final void m12924Q1() {
        if (m12918T1(this)) {
            throw new IllegalStateException("Re-initializing focus target node.");
        }
        C3124k0 c3124k0M12985d = C3122j0.m12985d(this);
        try {
            if (c3124k0M12985d.ongoingTransaction) {
                c3124k0M12985d.m12997g();
            }
            c3124k0M12985d.m12996f();
            m12926V1((m12917S1(this) && m12916R1(this)) ? EnumC3116g0.ActiveParent : EnumC3116g0.Inactive);
            Unit unit = Unit.f159932a;
            c3124k0M12985d.m12998h();
        } catch (Throwable th4) {
            c3124k0M12985d.m12998h();
            throw th4;
        }
    }

    /* renamed from: U1 */
    public final void m12925U1() {
        InterfaceC3136r interfaceC3136r;
        if (this.committedFocusState == null) {
            m12924Q1();
        }
        int i14 = C3101a.f17947a[m12922O1().ordinal()];
        if (i14 == 1 || i14 == 2) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C59301t0.m185447a(this, new C3102b(objectRef, this));
            T t14 = objectRef.f160328d;
            if (t14 == 0) {
                Intrinsics.m123828w("focusProperties");
                interfaceC3136r = null;
            } else {
                interfaceC3136r = (InterfaceC3136r) t14;
            }
            if (interfaceC3136r.getCanFocus()) {
                return;
            }
            C59269h.m185272n(this).getFocusOwner().mo12901p(true);
        }
    }

    /* renamed from: V1 */
    public void m12926V1(@NotNull EnumC3116g0 enumC3116g0) {
        C3122j0.m12985d(this).m13000j(this, enumC3116g0);
    }

    /* renamed from: W1 */
    public final void m12927W1(int i14) {
        this.previouslyFocusedChildHash = i14;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        int i14 = C3101a.f17947a[m12922O1().ordinal()];
        if (i14 == 1 || i14 == 2) {
            C59269h.m185272n(this).getFocusOwner().mo12892g(true, true, false, C3111e.INSTANCE.m12959c());
            C3122j0.m12984c(this);
        } else if (i14 == 3) {
            C3124k0 c3124k0M12985d = C3122j0.m12985d(this);
            try {
                if (c3124k0M12985d.ongoingTransaction) {
                    c3124k0M12985d.m12997g();
                }
                c3124k0M12985d.m12996f();
                m12926V1(EnumC3116g0.Inactive);
                Unit unit = Unit.f159932a;
                c3124k0M12985d.m12998h();
            } catch (Throwable th4) {
                c3124k0M12985d.m12998h();
                throw th4;
            }
        }
        this.committedFocusState = null;
    }
}
