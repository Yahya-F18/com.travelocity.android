package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.EnumC42771t;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;

/* compiled from: FocusTraversal.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aF\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/e;", "focusDirection", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;ILl2/t;)Landroidx/compose/ui/focus/y;", "Ld1/i;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;ILl2/t;Ld1/i;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "d", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ld1/i;", "b", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "isEligibleForFocusSearch", PhoneLaunchActivity.TAG, "activeChild", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.m0 */
/* loaded from: classes.dex */
public final class C3128m0 {

    /* compiled from: FocusTraversal.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.m0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17999a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f18000b;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17999a = iArr;
            int[] iArr2 = new int[EnumC3116g0.values().length];
            try {
                iArr2[EnumC3116g0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC3116g0.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC3116g0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC3116g0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f18000b = iArr2;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C3143y m13024a(@NotNull FocusTargetNode focusTargetNode, int i14, @NotNull EnumC42771t enumC42771t) {
        C3143y end;
        C3143y c3143y;
        C3143y start;
        InterfaceC3136r interfaceC3136rM12920M1 = focusTargetNode.m12920M1();
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12961e())) {
            return interfaceC3136rM12920M1.getNext();
        }
        if (C3111e.m12953l(i14, companion.m12962f())) {
            return interfaceC3136rM12920M1.getPrevious();
        }
        if (C3111e.m12953l(i14, companion.m12964h())) {
            return interfaceC3136rM12920M1.getUp();
        }
        if (C3111e.m12953l(i14, companion.m12957a())) {
            return interfaceC3136rM12920M1.getDown();
        }
        if (C3111e.m12953l(i14, companion.m12960d())) {
            int i15 = a.f17999a[enumC42771t.ordinal()];
            if (i15 == 1) {
                start = interfaceC3136rM12920M1.getStart();
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = interfaceC3136rM12920M1.getEnd();
            }
            c3143y = start != C3143y.INSTANCE.m13098c() ? start : null;
            return c3143y == null ? interfaceC3136rM12920M1.getLeft() : c3143y;
        }
        if (!C3111e.m12953l(i14, companion.m12963g())) {
            if (C3111e.m12953l(i14, companion.m12958b())) {
                return interfaceC3136rM12920M1.mo13077v().invoke(C3111e.m12950i(i14));
            }
            if (C3111e.m12953l(i14, companion.m12959c())) {
                return interfaceC3136rM12920M1.mo13071p().invoke(C3111e.m12950i(i14));
            }
            throw new IllegalStateException("invalid FocusDirection");
        }
        int i16 = a.f17999a[enumC42771t.ordinal()];
        if (i16 == 1) {
            end = interfaceC3136rM12920M1.getEnd();
        } else {
            if (i16 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            end = interfaceC3136rM12920M1.getStart();
        }
        c3143y = end != C3143y.INSTANCE.m13098c() ? end : null;
        return c3143y == null ? interfaceC3136rM12920M1.getRight() : c3143y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x004f, code lost:
    
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.focus.FocusTargetNode m13025b(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.FocusTargetNode r10) {
        /*
            androidx.compose.ui.focus.g0 r0 = r10.m12922O1()
            int[] r1 = androidx.compose.p019ui.focus.C3128m0.a.f18000b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto Ld3
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L20
            r1 = 3
            if (r0 == r1) goto Ld3
            r10 = 4
            if (r0 != r10) goto L1a
            return r3
        L1a:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L20:
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = p501p1.C59293p0.m185387a(r0)
            androidx.compose.ui.Modifier$a r2 = r10.getNode()
            boolean r2 = r2.getIsAttached()
            if (r2 == 0) goto Lcb
            p0.b r2 = new p0.b
            r4 = 16
            androidx.compose.ui.Modifier$a[] r5 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r4]
            r6 = 0
            r2.<init>(r5, r6)
            androidx.compose.ui.Modifier$a r5 = r10.getNode()
            androidx.compose.ui.Modifier$a r5 = r5.getChild()
            if (r5 != 0) goto L4c
            androidx.compose.ui.Modifier$a r10 = r10.getNode()
            p501p1.C59269h.m185259a(r2, r10)
            goto L4f
        L4c:
            r2.m185067c(r5)
        L4f:
            boolean r10 = r2.m185082t()
            if (r10 == 0) goto Lca
            int r10 = r2.getSize()
            int r10 = r10 - r1
            java.lang.Object r10 = r2.m185087y(r10)
            androidx.compose.ui.Modifier$a r10 = (androidx.compose.p019ui.Modifier.AbstractC3066a) r10
            int r5 = r10.getAggregateChildKindSet()
            r5 = r5 & r0
            if (r5 != 0) goto L6b
            p501p1.C59269h.m185259a(r2, r10)
            goto L4f
        L6b:
            if (r10 == 0) goto L4f
            int r5 = r10.getKindSet()
            r5 = r5 & r0
            if (r5 == 0) goto Lc5
            r5 = r3
        L75:
            if (r10 == 0) goto L4f
            boolean r7 = r10 instanceof androidx.compose.p019ui.focus.FocusTargetNode
            if (r7 == 0) goto L84
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.p019ui.focus.FocusTargetNode) r10
            androidx.compose.ui.focus.FocusTargetNode r10 = m13025b(r10)
            if (r10 == 0) goto Lc0
            return r10
        L84:
            int r7 = r10.getKindSet()
            r7 = r7 & r0
            if (r7 == 0) goto Lc0
            boolean r7 = r10 instanceof p501p1.AbstractC59275j
            if (r7 == 0) goto Lc0
            r7 = r10
            p1.j r7 = (p501p1.AbstractC59275j) r7
            androidx.compose.ui.Modifier$a r7 = r7.getDelegate()
            r8 = r6
        L97:
            if (r7 == 0) goto Lbd
            int r9 = r7.getKindSet()
            r9 = r9 & r0
            if (r9 == 0) goto Lb8
            int r8 = r8 + 1
            if (r8 != r1) goto La6
            r10 = r7
            goto Lb8
        La6:
            if (r5 != 0) goto Laf
            p0.b r5 = new p0.b
            androidx.compose.ui.Modifier$a[] r9 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r4]
            r5.<init>(r9, r6)
        Laf:
            if (r10 == 0) goto Lb5
            r5.m185067c(r10)
            r10 = r3
        Lb5:
            r5.m185067c(r7)
        Lb8:
            androidx.compose.ui.Modifier$a r7 = r7.getChild()
            goto L97
        Lbd:
            if (r8 != r1) goto Lc0
            goto L75
        Lc0:
            androidx.compose.ui.Modifier$a r10 = p501p1.C59269h.m185260b(r5)
            goto L75
        Lc5:
            androidx.compose.ui.Modifier$a r10 = r10.getChild()
            goto L6b
        Lca:
            return r3
        Lcb:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r10.<init>(r0)
            throw r10
        Ld3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3128m0.m13025b(androidx.compose.ui.focus.FocusTargetNode):androidx.compose.ui.focus.FocusTargetNode");
    }

    /* renamed from: c */
    public static final FocusTargetNode m13026c(FocusTargetNode focusTargetNode) {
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
                                if (focusTargetNode2.m12920M1().getCanFocus()) {
                                    return focusTargetNode2;
                                }
                            } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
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
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final C21063i m13027d(@NotNull FocusTargetNode focusTargetNode) {
        C21063i c21063iMo14054i0;
        AbstractC3386l coordinator = focusTargetNode.getCoordinator();
        return (coordinator == null || (c21063iMo14054i0 = C3350x.m14159d(coordinator).mo14054i0(coordinator, false)) == null) ? C21063i.INSTANCE.m61942a() : c21063iMo14054i0;
    }

    /* renamed from: e */
    public static final Boolean m13028e(@NotNull FocusTargetNode focusTargetNode, int i14, @NotNull EnumC42771t enumC42771t, C21063i c21063i, @NotNull Function1<? super FocusTargetNode, Boolean> function1) {
        int iM12963g;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12961e()) ? true : C3111e.m12953l(i14, companion.m12962f())) {
            return Boolean.valueOf(C3132o0.m13039f(focusTargetNode, i14, function1));
        }
        if (C3111e.m12953l(i14, companion.m12960d()) ? true : C3111e.m12953l(i14, companion.m12963g()) ? true : C3111e.m12953l(i14, companion.m12964h()) ? true : C3111e.m12953l(i14, companion.m12957a())) {
            return C3134p0.m13064t(focusTargetNode, i14, c21063i, function1);
        }
        if (!C3111e.m12953l(i14, companion.m12958b())) {
            if (C3111e.m12953l(i14, companion.m12959c())) {
                FocusTargetNode focusTargetNodeM13025b = m13025b(focusTargetNode);
                FocusTargetNode focusTargetNodeM13026c = focusTargetNodeM13025b != null ? m13026c(focusTargetNodeM13025b) : null;
                return Boolean.valueOf((focusTargetNodeM13026c == null || Intrinsics.m123810e(focusTargetNodeM13026c, focusTargetNode)) ? false : function1.invoke(focusTargetNodeM13026c).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C3111e.m12955n(i14))).toString());
        }
        int i15 = a.f17999a[enumC42771t.ordinal()];
        if (i15 == 1) {
            iM12963g = companion.m12963g();
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iM12963g = companion.m12960d();
        }
        FocusTargetNode focusTargetNodeM13025b2 = m13025b(focusTargetNode);
        if (focusTargetNodeM13025b2 != null) {
            return C3134p0.m13064t(focusTargetNodeM13025b2, iM12963g, c21063i, function1);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x003b, code lost:
    
        continue;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.focus.FocusTargetNode m13029f(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.focus.FocusTargetNode r10) {
        /*
            androidx.compose.ui.Modifier$a r0 = r10.getNode()
            boolean r0 = r0.getIsAttached()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = p501p1.C59293p0.m185387a(r0)
            androidx.compose.ui.Modifier$a r2 = r10.getNode()
            boolean r2 = r2.getIsAttached()
            if (r2 == 0) goto Ld1
            p0.b r2 = new p0.b
            r3 = 16
            androidx.compose.ui.Modifier$a[] r4 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r3]
            r5 = 0
            r2.<init>(r4, r5)
            androidx.compose.ui.Modifier$a r4 = r10.getNode()
            androidx.compose.ui.Modifier$a r4 = r4.getChild()
            if (r4 != 0) goto L38
            androidx.compose.ui.Modifier$a r10 = r10.getNode()
            p501p1.C59269h.m185259a(r2, r10)
            goto L3b
        L38:
            r2.m185067c(r4)
        L3b:
            boolean r10 = r2.m185082t()
            if (r10 == 0) goto Ld0
            int r10 = r2.getSize()
            r4 = 1
            int r10 = r10 - r4
            java.lang.Object r10 = r2.m185087y(r10)
            androidx.compose.ui.Modifier$a r10 = (androidx.compose.p019ui.Modifier.AbstractC3066a) r10
            int r6 = r10.getAggregateChildKindSet()
            r6 = r6 & r0
            if (r6 != 0) goto L58
            p501p1.C59269h.m185259a(r2, r10)
            goto L3b
        L58:
            if (r10 == 0) goto L3b
            int r6 = r10.getKindSet()
            r6 = r6 & r0
            if (r6 == 0) goto Lcb
            r6 = r1
        L62:
            if (r10 == 0) goto L3b
            boolean r7 = r10 instanceof androidx.compose.p019ui.focus.FocusTargetNode
            if (r7 == 0) goto L8a
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.p019ui.focus.FocusTargetNode) r10
            androidx.compose.ui.Modifier$a r7 = r10.getNode()
            boolean r7 = r7.getIsAttached()
            if (r7 == 0) goto Lc6
            androidx.compose.ui.focus.g0 r7 = r10.m12922O1()
            int[] r8 = androidx.compose.p019ui.focus.C3128m0.a.f18000b
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r4) goto L89
            r8 = 2
            if (r7 == r8) goto L89
            r8 = 3
            if (r7 == r8) goto L89
            goto Lc6
        L89:
            return r10
        L8a:
            int r7 = r10.getKindSet()
            r7 = r7 & r0
            if (r7 == 0) goto Lc6
            boolean r7 = r10 instanceof p501p1.AbstractC59275j
            if (r7 == 0) goto Lc6
            r7 = r10
            p1.j r7 = (p501p1.AbstractC59275j) r7
            androidx.compose.ui.Modifier$a r7 = r7.getDelegate()
            r8 = r5
        L9d:
            if (r7 == 0) goto Lc3
            int r9 = r7.getKindSet()
            r9 = r9 & r0
            if (r9 == 0) goto Lbe
            int r8 = r8 + 1
            if (r8 != r4) goto Lac
            r10 = r7
            goto Lbe
        Lac:
            if (r6 != 0) goto Lb5
            p0.b r6 = new p0.b
            androidx.compose.ui.Modifier$a[] r9 = new androidx.compose.p019ui.Modifier.AbstractC3066a[r3]
            r6.<init>(r9, r5)
        Lb5:
            if (r10 == 0) goto Lbb
            r6.m185067c(r10)
            r10 = r1
        Lbb:
            r6.m185067c(r7)
        Lbe:
            androidx.compose.ui.Modifier$a r7 = r7.getChild()
            goto L9d
        Lc3:
            if (r8 != r4) goto Lc6
            goto L62
        Lc6:
            androidx.compose.ui.Modifier$a r10 = p501p1.C59269h.m185260b(r6)
            goto L62
        Lcb:
            androidx.compose.ui.Modifier$a r10 = r10.getChild()
            goto L58
        Ld0:
            return r1
        Ld1:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3128m0.m13029f(androidx.compose.ui.focus.FocusTargetNode):androidx.compose.ui.focus.FocusTargetNode");
    }

    /* renamed from: g */
    public static final boolean m13030g(@NotNull FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        AbstractC3386l coordinator;
        LayoutNode layoutNode2;
        AbstractC3386l coordinator2 = focusTargetNode.getCoordinator();
        return (coordinator2 == null || (layoutNode = coordinator2.getLayoutNode()) == null || !layoutNode.mo13974G() || (coordinator = focusTargetNode.getCoordinator()) == null || (layoutNode2 = coordinator.getLayoutNode()) == null || !layoutNode2.m14235M0()) ? false : true;
    }
}
