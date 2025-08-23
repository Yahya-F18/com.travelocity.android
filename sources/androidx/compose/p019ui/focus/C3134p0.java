package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.layout.InterfaceC3314i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59293p0;
import p501p1.InterfaceC59266g;

/* compiled from: TwoDimensionalFocusSearch.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\u001a>\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a:\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a2\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a2\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/e;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Ld1/i;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "t", "(Landroidx/compose/ui/focus/FocusTargetNode;ILd1/i;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "k", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "focusedItem", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;Ld1/i;ILkotlin/jvm/functions/Function1;)Z", "r", "Lp1/g;", "Lp0/b;", "accessibleChildren", "", "i", "(Lp1/g;Lp0/b;)V", "focusRect", "j", "(Lp0/b;Ld1/i;I)Landroidx/compose/ui/focus/FocusTargetNode;", "proposedCandidate", "currentCandidate", "focusedRect", "m", "(Ld1/i;Ld1/i;Ld1/i;I)Z", "source", "rect1", "rect2", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "s", "(Ld1/i;)Ld1/i;", "h", "b", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.p0 */
/* loaded from: classes.dex */
public final class C3134p0 {

    /* compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.p0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18009a;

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
            f18009a = iArr;
        }
    }

    /* compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/i$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/i$a;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.p0$b */
    public static final class b extends Lambda implements Function1<InterfaceC3314i.a, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f18010d;

        /* renamed from: e */
        public final /* synthetic */ C21063i f18011e;

        /* renamed from: f */
        public final /* synthetic */ int f18012f;

        /* renamed from: g */
        public final /* synthetic */ Function1<FocusTargetNode, Boolean> f18013g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(FocusTargetNode focusTargetNode, C21063i c21063i, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f18010d = focusTargetNode;
            this.f18011e = c21063i;
            this.f18012f = i14;
            this.f18013g = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull InterfaceC3314i.a aVar) {
            boolean zM13062r = C3134p0.m13062r(this.f18010d, this.f18011e, this.f18012f, this.f18013g);
            Boolean boolValueOf = Boolean.valueOf(zM13062r);
            if (zM13062r || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    /* renamed from: b */
    public static final FocusTargetNode m13046b(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.m12922O1() != EnumC3116g0.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(focusTargetNode);
        if (focusTargetNodeM13025b != null) {
            return focusTargetNodeM13025b;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* renamed from: c */
    public static final boolean m13047c(C21063i c21063i, C21063i c21063i2, C21063i c21063i3, int i14) {
        if (m13048d(c21063i3, i14, c21063i) || !m13048d(c21063i2, i14, c21063i)) {
            return false;
        }
        if (!m13049e(c21063i3, i14, c21063i)) {
            return true;
        }
        C3111e.Companion companion = C3111e.INSTANCE;
        return C3111e.m12953l(i14, companion.m12960d()) || C3111e.m12953l(i14, companion.m12963g()) || m13050f(c21063i2, i14, c21063i) < m13051g(c21063i3, i14, c21063i);
    }

    /* renamed from: d */
    public static final boolean m13048d(C21063i c21063i, int i14, C21063i c21063i2) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12960d()) ? true : C3111e.m12953l(i14, companion.m12963g())) {
            return c21063i.m61924i() > c21063i2.m61933r() && c21063i.m61933r() < c21063i2.m61924i();
        }
        if (C3111e.m12953l(i14, companion.m12964h()) ? true : C3111e.m12953l(i14, companion.m12957a())) {
            return c21063i.m61931p() > c21063i2.m61930o() && c21063i.m61930o() < c21063i2.m61931p();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: e */
    public static final boolean m13049e(C21063i c21063i, int i14, C21063i c21063i2) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12960d())) {
            return c21063i2.m61930o() >= c21063i.m61931p();
        }
        if (C3111e.m12953l(i14, companion.m12963g())) {
            return c21063i2.m61931p() <= c21063i.m61930o();
        }
        if (C3111e.m12953l(i14, companion.m12964h())) {
            return c21063i2.m61933r() >= c21063i.m61924i();
        }
        if (C3111e.m12953l(i14, companion.m12957a())) {
            return c21063i2.m61924i() <= c21063i.m61933r();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: f */
    public static final float m13050f(C21063i c21063i, int i14, C21063i c21063i2) {
        float fM61933r;
        float fM61924i;
        float fM61933r2;
        float fM61924i2;
        float f14;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (!C3111e.m12953l(i14, companion.m12960d())) {
            if (C3111e.m12953l(i14, companion.m12963g())) {
                fM61933r = c21063i.m61930o();
                fM61924i = c21063i2.m61931p();
            } else if (C3111e.m12953l(i14, companion.m12964h())) {
                fM61933r2 = c21063i2.m61933r();
                fM61924i2 = c21063i.m61924i();
            } else {
                if (!C3111e.m12953l(i14, companion.m12957a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM61933r = c21063i.m61933r();
                fM61924i = c21063i2.m61924i();
            }
            f14 = fM61933r - fM61924i;
            return Math.max(0.0f, f14);
        }
        fM61933r2 = c21063i2.m61930o();
        fM61924i2 = c21063i.m61931p();
        f14 = fM61933r2 - fM61924i2;
        return Math.max(0.0f, f14);
    }

    /* renamed from: g */
    public static final float m13051g(C21063i c21063i, int i14, C21063i c21063i2) {
        float fM61924i;
        float fM61924i2;
        float fM61933r;
        float fM61933r2;
        float f14;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (!C3111e.m12953l(i14, companion.m12960d())) {
            if (C3111e.m12953l(i14, companion.m12963g())) {
                fM61924i = c21063i.m61931p();
                fM61924i2 = c21063i2.m61931p();
            } else if (C3111e.m12953l(i14, companion.m12964h())) {
                fM61933r = c21063i2.m61933r();
                fM61933r2 = c21063i.m61933r();
            } else {
                if (!C3111e.m12953l(i14, companion.m12957a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM61924i = c21063i.m61924i();
                fM61924i2 = c21063i2.m61924i();
            }
            f14 = fM61924i - fM61924i2;
            return Math.max(1.0f, f14);
        }
        fM61933r = c21063i2.m61930o();
        fM61933r2 = c21063i.m61930o();
        f14 = fM61933r - fM61933r2;
        return Math.max(1.0f, f14);
    }

    /* renamed from: h */
    public static final C21063i m13052h(C21063i c21063i) {
        return new C21063i(c21063i.m61931p(), c21063i.m61924i(), c21063i.m61931p(), c21063i.m61924i());
    }

    /* renamed from: i */
    public static final void m13053i(InterfaceC59266g interfaceC59266g, C59138b<FocusTargetNode> c59138b) {
        int iM185387a = C59293p0.m185387a(1024);
        if (!interfaceC59266g.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C59138b c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = interfaceC59266g.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b2, interfaceC59266g.getNode());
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
                                FocusTargetNode focusTargetNode = (FocusTargetNode) abstractC3066aM185265g;
                                if (focusTargetNode.getIsAttached() && !C59269h.m185271m(focusTargetNode).getIsDeactivated()) {
                                    if (focusTargetNode.m12920M1().getCanFocus()) {
                                        c59138b.m185067c(focusTargetNode);
                                    } else {
                                        m13053i(focusTargetNode, c59138b);
                                    }
                                }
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
    }

    /* renamed from: j */
    public static final FocusTargetNode m13054j(C59138b<FocusTargetNode> c59138b, C21063i c21063i, int i14) {
        C21063i c21063iM61916A;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12960d())) {
            c21063iM61916A = c21063i.m61916A(c21063i.m61937v() + 1, 0.0f);
        } else if (C3111e.m12953l(i14, companion.m12963g())) {
            c21063iM61916A = c21063i.m61916A(-(c21063i.m61937v() + 1), 0.0f);
        } else if (C3111e.m12953l(i14, companion.m12964h())) {
            c21063iM61916A = c21063i.m61916A(0.0f, c21063i.m61929n() + 1);
        } else {
            if (!C3111e.m12953l(i14, companion.m12957a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c21063iM61916A = c21063i.m61916A(0.0f, -(c21063i.m61929n() + 1));
        }
        int size = c59138b.getSize();
        FocusTargetNode focusTargetNode = null;
        if (size > 0) {
            FocusTargetNode[] focusTargetNodeArrM185078p = c59138b.m185078p();
            int i15 = 0;
            do {
                FocusTargetNode focusTargetNode2 = focusTargetNodeArrM185078p[i15];
                if (C3128m0.m13030g(focusTargetNode2)) {
                    C21063i c21063iM13027d = C3128m0.m13027d(focusTargetNode2);
                    if (m13057m(c21063iM13027d, c21063iM61916A, c21063i, i14)) {
                        focusTargetNode = focusTargetNode2;
                        c21063iM61916A = c21063iM13027d;
                    }
                }
                i15++;
            } while (i15 < size);
        }
        return focusTargetNode;
    }

    /* renamed from: k */
    public static final boolean m13055k(@NotNull FocusTargetNode focusTargetNode, int i14, @NotNull Function1<? super FocusTargetNode, Boolean> function1) {
        C21063i c21063iM13052h;
        C59138b c59138b = new C59138b(new FocusTargetNode[16], 0);
        m13053i(focusTargetNode, c59138b);
        if (c59138b.getSize() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (c59138b.m185081s() ? null : c59138b.m185078p()[0]);
            if (focusTargetNode2 != null) {
                return function1.invoke(focusTargetNode2).booleanValue();
            }
            return false;
        }
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12958b())) {
            i14 = companion.m12963g();
        }
        if (C3111e.m12953l(i14, companion.m12963g()) ? true : C3111e.m12953l(i14, companion.m12957a())) {
            c21063iM13052h = m13063s(C3128m0.m13027d(focusTargetNode));
        } else {
            if (!(C3111e.m12953l(i14, companion.m12960d()) ? true : C3111e.m12953l(i14, companion.m12964h()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c21063iM13052h = m13052h(C3128m0.m13027d(focusTargetNode));
        }
        FocusTargetNode focusTargetNodeM13054j = m13054j(c59138b, c21063iM13052h, i14);
        if (focusTargetNodeM13054j != null) {
            return function1.invoke(focusTargetNodeM13054j).booleanValue();
        }
        return false;
    }

    /* renamed from: l */
    public static final boolean m13056l(FocusTargetNode focusTargetNode, C21063i c21063i, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
        if (m13062r(focusTargetNode, c21063i, i14, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C3103a.m12928a(focusTargetNode, i14, new b(focusTargetNode, c21063i, i14, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: m */
    public static final boolean m13057m(C21063i c21063i, C21063i c21063i2, C21063i c21063i3, int i14) {
        if (!m13058n(c21063i, i14, c21063i3)) {
            return false;
        }
        if (m13058n(c21063i2, i14, c21063i3) && !m13047c(c21063i3, c21063i, c21063i2, i14)) {
            return !m13047c(c21063i3, c21063i2, c21063i, i14) && m13061q(i14, c21063i3, c21063i) < m13061q(i14, c21063i3, c21063i2);
        }
        return true;
    }

    /* renamed from: n */
    public static final boolean m13058n(C21063i c21063i, int i14, C21063i c21063i2) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12960d())) {
            return (c21063i2.m61931p() > c21063i.m61931p() || c21063i2.m61930o() >= c21063i.m61931p()) && c21063i2.m61930o() > c21063i.m61930o();
        }
        if (C3111e.m12953l(i14, companion.m12963g())) {
            return (c21063i2.m61930o() < c21063i.m61930o() || c21063i2.m61931p() <= c21063i.m61930o()) && c21063i2.m61931p() < c21063i.m61931p();
        }
        if (C3111e.m12953l(i14, companion.m12964h())) {
            return (c21063i2.m61924i() > c21063i.m61924i() || c21063i2.m61933r() >= c21063i.m61924i()) && c21063i2.m61933r() > c21063i.m61933r();
        }
        if (C3111e.m12953l(i14, companion.m12957a())) {
            return (c21063i2.m61933r() < c21063i.m61933r() || c21063i2.m61924i() <= c21063i.m61933r()) && c21063i2.m61924i() < c21063i.m61924i();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: o */
    public static final float m13059o(C21063i c21063i, int i14, C21063i c21063i2) {
        float fM61933r;
        float fM61924i;
        float fM61933r2;
        float fM61924i2;
        float f14;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (!C3111e.m12953l(i14, companion.m12960d())) {
            if (C3111e.m12953l(i14, companion.m12963g())) {
                fM61933r = c21063i.m61930o();
                fM61924i = c21063i2.m61931p();
            } else if (C3111e.m12953l(i14, companion.m12964h())) {
                fM61933r2 = c21063i2.m61933r();
                fM61924i2 = c21063i.m61924i();
            } else {
                if (!C3111e.m12953l(i14, companion.m12957a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM61933r = c21063i.m61933r();
                fM61924i = c21063i2.m61924i();
            }
            f14 = fM61933r - fM61924i;
            return Math.max(0.0f, f14);
        }
        fM61933r2 = c21063i2.m61930o();
        fM61924i2 = c21063i.m61931p();
        f14 = fM61933r2 - fM61924i2;
        return Math.max(0.0f, f14);
    }

    /* renamed from: p */
    public static final float m13060p(C21063i c21063i, int i14, C21063i c21063i2) {
        float f14;
        float fM61930o;
        float fM61930o2;
        float fM61937v;
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12960d()) ? true : C3111e.m12953l(i14, companion.m12963g())) {
            f14 = 2;
            fM61930o = c21063i2.m61933r() + (c21063i2.m61929n() / f14);
            fM61930o2 = c21063i.m61933r();
            fM61937v = c21063i.m61929n();
        } else {
            if (!(C3111e.m12953l(i14, companion.m12964h()) ? true : C3111e.m12953l(i14, companion.m12957a()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f14 = 2;
            fM61930o = c21063i2.m61930o() + (c21063i2.m61937v() / f14);
            fM61930o2 = c21063i.m61930o();
            fM61937v = c21063i.m61937v();
        }
        return fM61930o - (fM61930o2 + (fM61937v / f14));
    }

    /* renamed from: q */
    public static final long m13061q(int i14, C21063i c21063i, C21063i c21063i2) {
        long jAbs = (long) Math.abs(m13059o(c21063i2, i14, c21063i));
        long jAbs2 = (long) Math.abs(m13060p(c21063i2, i14, c21063i));
        return (13 * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    /* renamed from: r */
    public static final boolean m13062r(FocusTargetNode focusTargetNode, C21063i c21063i, int i14, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusTargetNode focusTargetNodeM13054j;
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) abstractC3066aM185265g;
                                if (focusTargetNode2.getIsAttached()) {
                                    c59138b.m185067c(focusTargetNode2);
                                }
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
        while (c59138b.m185082t() && (focusTargetNodeM13054j = m13054j(c59138b, c21063i, i14)) != null) {
            if (focusTargetNodeM13054j.m12920M1().getCanFocus()) {
                return function1.invoke(focusTargetNodeM13054j).booleanValue();
            }
            if (m13056l(focusTargetNodeM13054j, c21063i, i14, function1)) {
                return true;
            }
            c59138b.m185085w(focusTargetNodeM13054j);
        }
        return false;
    }

    /* renamed from: s */
    public static final C21063i m13063s(C21063i c21063i) {
        return new C21063i(c21063i.m61930o(), c21063i.m61933r(), c21063i.m61930o(), c21063i.m61933r());
    }

    /* renamed from: t */
    public static final Boolean m13064t(@NotNull FocusTargetNode focusTargetNode, int i14, C21063i c21063i, @NotNull Function1<? super FocusTargetNode, Boolean> function1) {
        EnumC3116g0 enumC3116g0M12922O1 = focusTargetNode.m12922O1();
        int[] iArr = a.f18009a;
        int i15 = iArr[enumC3116g0M12922O1.ordinal()];
        if (i15 != 1) {
            if (i15 == 2 || i15 == 3) {
                return Boolean.valueOf(m13055k(focusTargetNode, i14, function1));
            }
            if (i15 == 4) {
                return focusTargetNode.m12920M1().getCanFocus() ? function1.invoke(focusTargetNode) : c21063i == null ? Boolean.valueOf(m13055k(focusTargetNode, i14, function1)) : Boolean.valueOf(m13062r(focusTargetNode, c21063i, i14, function1));
            }
            throw new NoWhenBranchMatchedException();
        }
        FocusTargetNode focusTargetNodeM13029f = C3128m0.m13029f(focusTargetNode);
        if (focusTargetNodeM13029f == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i16 = iArr[focusTargetNodeM13029f.m12922O1().ordinal()];
        if (i16 == 1) {
            Boolean boolM13064t = m13064t(focusTargetNodeM13029f, i14, c21063i, function1);
            if (!Intrinsics.m123810e(boolM13064t, Boolean.FALSE)) {
                return boolM13064t;
            }
            if (c21063i == null) {
                c21063i = C3128m0.m13027d(m13046b(focusTargetNodeM13029f));
            }
            return Boolean.valueOf(m13056l(focusTargetNode, c21063i, i14, function1));
        }
        if (i16 == 2 || i16 == 3) {
            if (c21063i == null) {
                c21063i = C3128m0.m13027d(focusTargetNodeM13029f);
            }
            return Boolean.valueOf(m13056l(focusTargetNode, c21063i, i14, function1));
        }
        if (i16 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
