package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p396l2.EnumC42771t;
import p659v1.AccessibilityAction;
import p659v1.C77026k;
import p659v1.C77027l;
import p659v1.C77029n;
import p659v1.C77032q;
import p659v1.C77037v;

/* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\b\u001a!\u0010\u0011\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0014\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "selector", "j", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "Lv1/n;", "h", "(Lv1/n;)Z", "Lv1/k;", "oldConfig", "l", "(Lv1/n;Lv1/k;)Z", "i", "Lv1/a;", "", "other", "g", "(Lv1/a;Ljava/lang/Object;)Z", "k", "isRtl", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.y */
/* loaded from: classes.dex */
public final class C3549y {

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.y$a */
    public static final class a extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final a f19866d = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        @Override // kotlin.jvm.functions.Function1
        @org.jetbrains.annotations.NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.node.LayoutNode r2) {
            /*
                r1 = this;
                v1.k r1 = r2.m14222I()
                if (r1 == 0) goto L1a
                boolean r2 = r1.getIsMergingSemanticsOfDescendants()
                r0 = 1
                if (r2 != r0) goto L1a
                v1.q r2 = p659v1.C77032q.f312889a
                v1.v r2 = r2.m241557g()
                boolean r1 = r1.m241481k(r2)
                if (r1 == 0) goto L1a
                goto L1b
            L1a:
                r0 = 0
            L1b:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3549y.a.invoke(androidx.compose.ui.node.LayoutNode):java.lang.Boolean");
        }
    }

    /* renamed from: g */
    public static final boolean m15363g(AccessibilityAction<?> accessibilityAction, Object obj) {
        if (accessibilityAction == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
        if (!Intrinsics.m123810e(accessibilityAction.getLabel(), accessibilityAction2.getLabel())) {
            return false;
        }
        if (accessibilityAction.m241403a() != null || accessibilityAction2.m241403a() == null) {
            return accessibilityAction.m241403a() == null || accessibilityAction2.m241403a() != null;
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m15364h(C77029n c77029n) {
        return !c77029n.m241516n().m241481k(C77032q.f312889a.m241556f());
    }

    /* renamed from: i */
    public static final boolean m15365i(C77029n c77029n) {
        C77026k unmergedConfig = c77029n.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        if (unmergedConfig.m241481k(c77032q.m241557g()) && !Intrinsics.m123810e(C77027l.m241492a(c77029n.getUnmergedConfig(), c77032q.m241559i()), Boolean.TRUE)) {
            return true;
        }
        LayoutNode layoutNodeM15366j = m15366j(c77029n.getLayoutNode(), a.f19866d);
        if (layoutNodeM15366j != null) {
            C77026k c77026kM14222I = layoutNodeM15366j.m14222I();
            if (!(c77026kM14222I != null ? Intrinsics.m123810e(C77027l.m241492a(c77026kM14222I, c77032q.m241559i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final LayoutNode m15366j(LayoutNode layoutNode, Function1<? super LayoutNode, Boolean> function1) {
        for (LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0(); layoutNodeM14301q0 != null; layoutNodeM14301q0 = layoutNodeM14301q0.m14301q0()) {
            if (function1.invoke(layoutNodeM14301q0).booleanValue()) {
                return layoutNodeM14301q0;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final boolean m15367k(C77029n c77029n) {
        return c77029n.m241518p().getLayoutDirection() == EnumC42771t.Rtl;
    }

    /* renamed from: l */
    public static final boolean m15368l(C77029n c77029n, C77026k c77026k) {
        Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> it = c77026k.iterator();
        while (it.hasNext()) {
            if (!c77029n.m241516n().m241481k(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }
}
