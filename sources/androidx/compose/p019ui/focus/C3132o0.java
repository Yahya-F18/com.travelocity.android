package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.layout.InterfaceC3314i;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;

/* compiled from: OneDimensionalFocusSearch.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a2\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a:\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a'\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a'\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/e;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lkotlin/Function1;", "", "onFound", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;Lkotlin/jvm/functions/Function1;)Z", "b", "focusedItem", "d", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "i", "h", "g", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.o0 */
/* loaded from: classes.dex */
public final class C3132o0 {

    /* compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.o0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18003a;

        static {
            int[] iArr = new int[EnumC3116g0.values().length];
            try {
                iArr[EnumC3116g0.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3116g0.Active.ordinal()] = 2;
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
            f18003a = iArr;
        }
    }

    /* compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/i$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/i$a;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.o0$b */
    public static final class b extends Lambda implements Function1<InterfaceC3314i.a, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f18004d;

        /* renamed from: e */
        public final /* synthetic */ FocusTargetNode f18005e;

        /* renamed from: f */
        public final /* synthetic */ int f18006f;

        /* renamed from: g */
        public final /* synthetic */ Function1<FocusTargetNode, Boolean> f18007g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f18004d = focusTargetNode;
            this.f18005e = focusTargetNode2;
            this.f18006f = i14;
            this.f18007g = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull InterfaceC3314i.a aVar) {
            boolean zM13042i = C3132o0.m13042i(this.f18004d, this.f18005e, this.f18006f, this.f18007g);
            Boolean boolValueOf = Boolean.valueOf(zM13042i);
            if (zM13042i || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    /* renamed from: b */
    public static final boolean m13035b(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        EnumC3116g0 enumC3116g0M12922O1 = focusTargetNode.m12922O1();
        int[] iArr = a.f18003a;
        int i14 = iArr[enumC3116g0M12922O1.ordinal()];
        if (i14 != 1) {
            if (i14 == 2 || i14 == 3) {
                return m13040g(focusTargetNode, function1);
            }
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!m13040g(focusTargetNode, function1)) {
                if (!(focusTargetNode.m12920M1().getCanFocus() ? function1.invoke(focusTargetNode).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        FocusTargetNode focusTargetNodeM13029f = C3128m0.m13029f(focusTargetNode);
        if (focusTargetNodeM13029f == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i15 = iArr[focusTargetNodeM13029f.m12922O1().ordinal()];
        if (i15 == 1) {
            return m13035b(focusTargetNodeM13029f, function1) || m13037d(focusTargetNode, focusTargetNodeM13029f, C3111e.INSTANCE.m12962f(), function1) || (focusTargetNodeM13029f.m12920M1().getCanFocus() && function1.invoke(focusTargetNodeM13029f).booleanValue());
        }
        if (i15 == 2 || i15 == 3) {
            return m13037d(focusTargetNode, focusTargetNodeM13029f, C3111e.INSTANCE.m12962f(), function1);
        }
        if (i15 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* renamed from: c */
    public static final boolean m13036c(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        int i14 = a.f18003a[focusTargetNode.m12922O1().ordinal()];
        if (i14 == 1) {
            FocusTargetNode focusTargetNodeM13029f = C3128m0.m13029f(focusTargetNode);
            if (focusTargetNodeM13029f != null) {
                return m13036c(focusTargetNodeM13029f, function1) || m13037d(focusTargetNode, focusTargetNodeM13029f, C3111e.INSTANCE.m12961e(), function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i14 == 2 || i14 == 3) {
            return m13041h(focusTargetNode, function1);
        }
        if (i14 == 4) {
            return focusTargetNode.m12920M1().getCanFocus() ? function1.invoke(focusTargetNode).booleanValue() : m13041h(focusTargetNode, function1);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public static final boolean m13037d(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
        if (m13042i(focusTargetNode, focusTargetNode2, i14, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C3103a.m12928a(focusTargetNode, i14, new b(focusTargetNode, focusTargetNode2, i14, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: e */
    public static final boolean m13038e(FocusTargetNode focusTargetNode) {
        Modifier.AbstractC3066a abstractC3066a;
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = focusTargetNode.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNode);
        loop0: while (true) {
            abstractC3066a = null;
            if (layoutNodeM185271m == null) {
                break;
            }
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        Modifier.AbstractC3066a abstractC3066aM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                abstractC3066a = abstractC3066aM185265g;
                                break loop0;
                            }
                            if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i14 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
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
                                if (i14 == 1) {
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
        return abstractC3066a == null;
    }

    /* renamed from: f */
    public static final boolean m13039f(@NotNull FocusTargetNode focusTargetNode, int i14, @NotNull Function1<? super FocusTargetNode, Boolean> function1) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12961e())) {
            return m13036c(focusTargetNode, function1);
        }
        if (C3111e.m12953l(i14, companion.m12962f())) {
            return m13035b(focusTargetNode, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    /* renamed from: g */
    public static final boolean m13040g(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        C59138b c59138b = new C59138b(new FocusTargetNode[16], 0);
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C59138b c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = focusTargetNode.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b2, focusTargetNode.getNode());
        } else {
            c59138b2.m185067c(child);
        }
        while (c59138b2.m185082t()) {
            Modifier.AbstractC3066a abstractC3066aM185265g = (Modifier.AbstractC3066a) c59138b2.m185087y(c59138b2.getSize() - 1);
            if ((abstractC3066aM185265g.getAggregateChildKindSet() & iM185387a) == 0) {
                C59269h.m185261c(c59138b2, abstractC3066aM185265g);
            } else {
                while (true) {
                    if (abstractC3066aM185265g == null) {
                        break;
                    }
                    if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0) {
                        C59138b c59138b3 = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                c59138b.m185067c((FocusTargetNode) abstractC3066aM185265g);
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i14 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC3066aM185265g = delegate;
                                        } else {
                                            if (c59138b3 == null) {
                                                c59138b3 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b3.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b3.m185067c(delegate);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b3);
                        }
                    } else {
                        abstractC3066aM185265g = abstractC3066aM185265g.getChild();
                    }
                }
            }
        }
        c59138b.m185065D(C3130n0.f18001d);
        int size = c59138b.getSize();
        if (size > 0) {
            int i15 = size - 1;
            Object[] objArrM185078p = c59138b.m185078p();
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArrM185078p[i15];
                if (C3128m0.m13030g(focusTargetNode2) && m13035b(focusTargetNode2, function1)) {
                    return true;
                }
                i15--;
            } while (i15 >= 0);
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m13041h(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        C59138b c59138b = new C59138b(new FocusTargetNode[16], 0);
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C59138b c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = focusTargetNode.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b2, focusTargetNode.getNode());
        } else {
            c59138b2.m185067c(child);
        }
        while (c59138b2.m185082t()) {
            Modifier.AbstractC3066a abstractC3066aM185265g = (Modifier.AbstractC3066a) c59138b2.m185087y(c59138b2.getSize() - 1);
            if ((abstractC3066aM185265g.getAggregateChildKindSet() & iM185387a) == 0) {
                C59269h.m185261c(c59138b2, abstractC3066aM185265g);
            } else {
                while (true) {
                    if (abstractC3066aM185265g == null) {
                        break;
                    }
                    if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0) {
                        C59138b c59138b3 = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                c59138b.m185067c((FocusTargetNode) abstractC3066aM185265g);
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i14 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC3066aM185265g = delegate;
                                        } else {
                                            if (c59138b3 == null) {
                                                c59138b3 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b3.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b3.m185067c(delegate);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b3);
                        }
                    } else {
                        abstractC3066aM185265g = abstractC3066aM185265g.getChild();
                    }
                }
            }
        }
        c59138b.m185065D(C3130n0.f18001d);
        int size = c59138b.getSize();
        if (size > 0) {
            Object[] objArrM185078p = c59138b.m185078p();
            int i15 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArrM185078p[i15];
                if (C3128m0.m13030g(focusTargetNode2) && m13036c(focusTargetNode2, function1)) {
                    return true;
                }
                i15++;
            } while (i15 < size);
        }
        return false;
    }

    /* renamed from: i */
    public static final boolean m13042i(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
        if (focusTargetNode.m12922O1() != EnumC3116g0.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        C59138b c59138b = new C59138b(new FocusTargetNode[16], 0);
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C59138b c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = focusTargetNode.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b2, focusTargetNode.getNode());
        } else {
            c59138b2.m185067c(child);
        }
        while (c59138b2.m185082t()) {
            Modifier.AbstractC3066a abstractC3066aM185265g = (Modifier.AbstractC3066a) c59138b2.m185087y(c59138b2.getSize() - 1);
            if ((abstractC3066aM185265g.getAggregateChildKindSet() & iM185387a) == 0) {
                C59269h.m185261c(c59138b2, abstractC3066aM185265g);
            } else {
                while (true) {
                    if (abstractC3066aM185265g == null) {
                        break;
                    }
                    if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0) {
                        C59138b c59138b3 = null;
                        while (abstractC3066aM185265g != null) {
                            if (abstractC3066aM185265g instanceof FocusTargetNode) {
                                c59138b.m185067c((FocusTargetNode) abstractC3066aM185265g);
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                int i15 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i15++;
                                        if (i15 == 1) {
                                            abstractC3066aM185265g = delegate;
                                        } else {
                                            if (c59138b3 == null) {
                                                c59138b3 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC3066aM185265g != null) {
                                                c59138b3.m185067c(abstractC3066aM185265g);
                                                abstractC3066aM185265g = null;
                                            }
                                            c59138b3.m185067c(delegate);
                                        }
                                    }
                                }
                                if (i15 == 1) {
                                }
                            }
                            abstractC3066aM185265g = C59269h.m185265g(c59138b3);
                        }
                    } else {
                        abstractC3066aM185265g = abstractC3066aM185265g.getChild();
                    }
                }
            }
        }
        c59138b.m185065D(C3130n0.f18001d);
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12961e())) {
            IntRange intRange = new IntRange(0, c59138b.getSize() - 1);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                boolean z14 = false;
                while (true) {
                    if (z14) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) c59138b.m185078p()[first];
                        if (C3128m0.m13030g(focusTargetNode3) && m13036c(focusTargetNode3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.m123810e(c59138b.m185078p()[first], focusTargetNode2)) {
                        z14 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!C3111e.m12953l(i14, companion.m12962f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            IntRange intRange2 = new IntRange(0, c59138b.getSize() - 1);
            int first2 = intRange2.getFirst();
            int last2 = intRange2.getLast();
            if (first2 <= last2) {
                boolean z15 = false;
                while (true) {
                    if (z15) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) c59138b.m185078p()[last2];
                        if (C3128m0.m13030g(focusTargetNode4) && m13035b(focusTargetNode4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.m123810e(c59138b.m185078p()[last2], focusTargetNode2)) {
                        z15 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (C3111e.m12953l(i14, C3111e.INSTANCE.m12961e()) || !focusTargetNode.m12920M1().getCanFocus() || m13038e(focusTargetNode)) {
            return false;
        }
        return function1.invoke(focusTargetNode).booleanValue();
    }
}
