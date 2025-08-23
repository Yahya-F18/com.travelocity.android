package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;
import p501p1.C59301t0;

/* compiled from: FocusTransactions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0013\u0010\t\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a%\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u0003\u001a'\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0003\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001e\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001e\u0010\u0019\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u001e\u0010\u001a\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u001e\u0010\u001b\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "k", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "Landroidx/compose/ui/focus/e;", "focusDirection", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Ljava/lang/Boolean;", "j", "d", "forced", "refreshFocusEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;ZZ)Z", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "childNode", "m", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)Z", "n", "o", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/b;", "i", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Landroidx/compose/ui/focus/b;", PhoneLaunchActivity.TAG, "g", "h", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.l0 */
/* loaded from: classes.dex */
public final class C3126l0 {

    /* compiled from: FocusTransactions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.l0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17995a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f17996b;

        static {
            int[] iArr = new int[EnumC3105b.values().length];
            try {
                iArr[EnumC3105b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3105b.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3105b.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3105b.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17995a = iArr;
            int[] iArr2 = new int[EnumC3116g0.values().length];
            try {
                iArr2[EnumC3116g0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC3116g0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC3116g0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC3116g0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f17996b = iArr2;
        }
    }

    /* compiled from: FocusTransactions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.l0$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f17997d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FocusTargetNode focusTargetNode) {
            super(0);
            this.f17997d = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f17997d.m12920M1();
        }
    }

    /* compiled from: FocusTransactions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.l0$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f17998d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FocusTargetNode focusTargetNode) {
            super(0);
            this.f17998d = focusTargetNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f17998d.getNode().getIsAttached()) {
                C3117h.m12977c(this.f17998d);
            }
        }
    }

    /* renamed from: a */
    public static final boolean m13008a(FocusTargetNode focusTargetNode, boolean z14, boolean z15) {
        FocusTargetNode focusTargetNodeM13029f = C3128m0.m13029f(focusTargetNode);
        if (focusTargetNodeM13029f != null) {
            return m13010c(focusTargetNodeM13029f, z14, z15);
        }
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m13009b(FocusTargetNode focusTargetNode, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        return m13008a(focusTargetNode, z14, z15);
    }

    /* renamed from: c */
    public static final boolean m13010c(@NotNull FocusTargetNode focusTargetNode, boolean z14, boolean z15) {
        int i14 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
        if (i14 == 1) {
            focusTargetNode.m12926V1(EnumC3116g0.Inactive);
            if (z15) {
                C3117h.m12977c(focusTargetNode);
            }
            return true;
        }
        if (i14 == 2) {
            if (z14) {
                focusTargetNode.m12926V1(EnumC3116g0.Inactive);
                if (z15) {
                    C3117h.m12977c(focusTargetNode);
                }
            }
            return z14;
        }
        if (i14 != 3) {
            if (i14 == 4) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!m13008a(focusTargetNode, z14, z15)) {
            return false;
        }
        focusTargetNode.m12926V1(EnumC3116g0.Inactive);
        if (z15) {
            C3117h.m12977c(focusTargetNode);
        }
        return true;
    }

    /* renamed from: d */
    public static final boolean m13011d(@NotNull FocusTargetNode focusTargetNode) {
        C3124k0 c3124k0M12985d = C3122j0.m12985d(focusTargetNode);
        try {
            if (c3124k0M12985d.ongoingTransaction) {
                c3124k0M12985d.m12997g();
            }
            c3124k0M12985d.m12996f();
            int i14 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
            boolean z14 = true;
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3 && i14 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z14 = false;
                } else {
                    focusTargetNode.m12926V1(EnumC3116g0.Active);
                    C3117h.m12977c(focusTargetNode);
                }
            }
            return z14;
        } finally {
            c3124k0M12985d.m12998h();
        }
    }

    /* renamed from: e */
    public static final boolean m13012e(FocusTargetNode focusTargetNode) {
        C59301t0.m185447a(focusTargetNode, new b(focusTargetNode));
        int i14 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
        if (i14 != 3 && i14 != 4) {
            return true;
        }
        focusTargetNode.m12926V1(EnumC3116g0.Active);
        return true;
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC3105b m13013f(@NotNull FocusTargetNode focusTargetNode, int i14) {
        int i15 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
        if (i15 != 1) {
            if (i15 == 2) {
                return EnumC3105b.Cancelled;
            }
            if (i15 == 3) {
                EnumC3105b enumC3105bM13013f = m13013f(m13022o(focusTargetNode), i14);
                if (enumC3105bM13013f == EnumC3105b.None) {
                    enumC3105bM13013f = null;
                }
                return enumC3105bM13013f == null ? m13015h(focusTargetNode, i14) : enumC3105bM13013f;
            }
            if (i15 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return EnumC3105b.None;
    }

    /* renamed from: g */
    public static final EnumC3105b m13014g(FocusTargetNode focusTargetNode, int i14) {
        if (!focusTargetNode.isProcessingCustomEnter) {
            focusTargetNode.isProcessingCustomEnter = true;
            try {
                C3143y c3143yInvoke = focusTargetNode.m12920M1().mo13077v().invoke(C3111e.m12950i(i14));
                C3143y.Companion companion = C3143y.INSTANCE;
                if (c3143yInvoke != companion.m13098c()) {
                    if (c3143yInvoke == companion.m13097b()) {
                        return EnumC3105b.Cancelled;
                    }
                    return c3143yInvoke.m13092d() ? EnumC3105b.Redirected : EnumC3105b.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomEnter = false;
            }
        }
        return EnumC3105b.None;
    }

    /* renamed from: h */
    public static final EnumC3105b m13015h(FocusTargetNode focusTargetNode, int i14) {
        if (!focusTargetNode.isProcessingCustomExit) {
            focusTargetNode.isProcessingCustomExit = true;
            try {
                C3143y c3143yInvoke = focusTargetNode.m12920M1().mo13071p().invoke(C3111e.m12950i(i14));
                C3143y.Companion companion = C3143y.INSTANCE;
                if (c3143yInvoke != companion.m13098c()) {
                    if (c3143yInvoke == companion.m13097b()) {
                        return EnumC3105b.Cancelled;
                    }
                    return c3143yInvoke.m13092d() ? EnumC3105b.Redirected : EnumC3105b.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomExit = false;
            }
        }
        return EnumC3105b.None;
    }

    @NotNull
    /* renamed from: i */
    public static final EnumC3105b m13016i(@NotNull FocusTargetNode focusTargetNode, int i14) {
        Modifier.AbstractC3066a abstractC3066aM185265g;
        C59285m0 nodes;
        int i15 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
        if (i15 == 1 || i15 == 2) {
            return EnumC3105b.None;
        }
        if (i15 == 3) {
            return m13013f(m13022o(focusTargetNode), i14);
        }
        if (i15 != 4) {
            throw new NoWhenBranchMatchedException();
        }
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
                                int i16 = 0;
                                for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i16++;
                                        if (i16 == 1) {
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
                                if (i16 == 1) {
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
        if (focusTargetNode2 == null) {
            return EnumC3105b.None;
        }
        int i17 = a.f17996b[focusTargetNode2.m12922O1().ordinal()];
        if (i17 == 1) {
            return m13014g(focusTargetNode2, i14);
        }
        if (i17 == 2) {
            return EnumC3105b.Cancelled;
        }
        if (i17 == 3) {
            return m13016i(focusTargetNode2, i14);
        }
        if (i17 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        EnumC3105b enumC3105bM13016i = m13016i(focusTargetNode2, i14);
        EnumC3105b enumC3105b = enumC3105bM13016i != EnumC3105b.None ? enumC3105bM13016i : null;
        return enumC3105b == null ? m13014g(focusTargetNode2, i14) : enumC3105b;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m13017j(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.FocusTargetNode r11) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3126l0.m13017j(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    /* renamed from: k */
    public static final boolean m13018k(@NotNull FocusTargetNode focusTargetNode) {
        Boolean boolM13019l = m13019l(focusTargetNode, C3111e.INSTANCE.m12958b());
        if (boolM13019l != null) {
            return boolM13019l.booleanValue();
        }
        return false;
    }

    /* renamed from: l */
    public static final Boolean m13019l(@NotNull FocusTargetNode focusTargetNode, int i14) {
        Boolean boolValueOf;
        C3124k0 c3124k0M12985d = C3122j0.m12985d(focusTargetNode);
        c cVar = new c(focusTargetNode);
        try {
            if (c3124k0M12985d.ongoingTransaction) {
                c3124k0M12985d.m12997g();
            }
            c3124k0M12985d.m12996f();
            c3124k0M12985d.cancellationListener.m185067c(cVar);
            int i15 = a.f17995a[m13016i(focusTargetNode, i14).ordinal()];
            if (i15 == 1) {
                boolValueOf = Boolean.valueOf(m13017j(focusTargetNode));
            } else if (i15 != 2) {
                if (i15 != 3 && i15 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.TRUE;
            }
            return boolValueOf;
        } finally {
            c3124k0M12985d.m12998h();
        }
    }

    /* renamed from: m */
    public static final boolean m13020m(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        Modifier.AbstractC3066a abstractC3066a;
        Modifier.AbstractC3066a abstractC3066aM185265g;
        C59285m0 nodes;
        C59285m0 nodes2;
        int iM185387a = C59293p0.m185387a(1024);
        if (!focusTargetNode2.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = focusTargetNode2.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNode2);
        loop0: while (true) {
            abstractC3066a = null;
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
            parent = (layoutNodeM185271m == null || (nodes2 = layoutNodeM185271m.getNodes()) == null) ? null : nodes2.getTail();
        }
        if (!Intrinsics.m123810e(abstractC3066aM185265g, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i15 = a.f17996b[focusTargetNode.m12922O1().ordinal()];
        if (i15 == 1) {
            boolean zM13012e = m13012e(focusTargetNode2);
            if (zM13012e) {
                focusTargetNode.m12926V1(EnumC3116g0.ActiveParent);
            }
            return zM13012e;
        }
        if (i15 != 2) {
            if (i15 != 3) {
                if (i15 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int iM185387a2 = C59293p0.m185387a(1024);
                if (!focusTargetNode.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.AbstractC3066a parent2 = focusTargetNode.getNode().getParent();
                LayoutNode layoutNodeM185271m2 = C59269h.m185271m(focusTargetNode);
                loop4: while (true) {
                    if (layoutNodeM185271m2 == null) {
                        break;
                    }
                    if ((layoutNodeM185271m2.getNodes().getHead().getAggregateChildKindSet() & iM185387a2) != 0) {
                        while (parent2 != null) {
                            if ((parent2.getKindSet() & iM185387a2) != 0) {
                                Modifier.AbstractC3066a abstractC3066aM185265g2 = parent2;
                                C59138b c59138b2 = null;
                                while (abstractC3066aM185265g2 != null) {
                                    if (abstractC3066aM185265g2 instanceof FocusTargetNode) {
                                        abstractC3066a = abstractC3066aM185265g2;
                                        break loop4;
                                    }
                                    if ((abstractC3066aM185265g2.getKindSet() & iM185387a2) != 0 && (abstractC3066aM185265g2 instanceof AbstractC59275j)) {
                                        int i16 = 0;
                                        for (Modifier.AbstractC3066a delegate2 = ((AbstractC59275j) abstractC3066aM185265g2).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                            if ((delegate2.getKindSet() & iM185387a2) != 0) {
                                                i16++;
                                                if (i16 == 1) {
                                                    abstractC3066aM185265g2 = delegate2;
                                                } else {
                                                    if (c59138b2 == null) {
                                                        c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                    }
                                                    if (abstractC3066aM185265g2 != null) {
                                                        c59138b2.m185067c(abstractC3066aM185265g2);
                                                        abstractC3066aM185265g2 = null;
                                                    }
                                                    c59138b2.m185067c(delegate2);
                                                }
                                            }
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    abstractC3066aM185265g2 = C59269h.m185265g(c59138b2);
                                }
                            }
                            parent2 = parent2.getParent();
                        }
                    }
                    layoutNodeM185271m2 = layoutNodeM185271m2.m14301q0();
                    parent2 = (layoutNodeM185271m2 == null || (nodes = layoutNodeM185271m2.getNodes()) == null) ? null : nodes.getTail();
                }
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) abstractC3066a;
                if (focusTargetNode3 == null && m13021n(focusTargetNode)) {
                    boolean zM13012e2 = m13012e(focusTargetNode2);
                    if (zM13012e2) {
                        focusTargetNode.m12926V1(EnumC3116g0.ActiveParent);
                    }
                    return zM13012e2;
                }
                if (focusTargetNode3 == null || !m13020m(focusTargetNode3, focusTargetNode)) {
                    return false;
                }
                boolean zM13020m = m13020m(focusTargetNode, focusTargetNode2);
                if (focusTargetNode.m12922O1() != EnumC3116g0.ActiveParent) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (zM13020m) {
                    C3117h.m12977c(focusTargetNode3);
                }
                return zM13020m;
            }
            m13022o(focusTargetNode);
            if (m13009b(focusTargetNode, false, false, 3, null) && m13012e(focusTargetNode2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static final boolean m13021n(FocusTargetNode focusTargetNode) {
        return C59269h.m185272n(focusTargetNode).getFocusOwner().mo12902q(null, null);
    }

    /* renamed from: o */
    public static final FocusTargetNode m13022o(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeM13029f = C3128m0.m13029f(focusTargetNode);
        if (focusTargetNodeM13029f != null) {
            return focusTargetNodeM13029f;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
