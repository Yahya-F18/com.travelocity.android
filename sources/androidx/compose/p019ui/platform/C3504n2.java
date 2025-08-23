package androidx.compose.p019ui.platform;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import androidx.collection.AbstractC1769o;
import androidx.collection.C1750e0;
import androidx.collection.C1771p;
import androidx.compose.p019ui.layout.InterfaceC3294b0;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.viewinterop.AndroidViewHolder;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p659v1.AccessibilityAction;
import p659v1.C77024i;
import p659v1.C77025j;
import p659v1.C77026k;
import p659v1.C77027l;
import p659v1.C77029n;
import p659v1.C77031p;
import p659v1.C77032q;
import p724x1.TextLayoutResult;

/* compiled from: SemanticsUtils.android.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010#\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0018\u0010%\u001a\u00020\u0013*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Lv1/k;", "configuration", "Lx1/o0;", "e", "(Lv1/k;)Lx1/o0;", "", "d", "(Lv1/k;)Ljava/lang/Float;", "", "Landroidx/compose/ui/platform/k2;", "", "id", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)Landroidx/compose/ui/platform/k2;", "Lv1/i;", "", "i", "(I)Ljava/lang/String;", "Lv1/n;", "", PhoneLaunchActivity.TAG, "(Lv1/n;)Z", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/View;", "h", "(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;", "Lv1/p;", "Landroidx/collection/o;", "Landroidx/compose/ui/platform/m2;", "b", "(Lv1/p;)Landroidx/collection/o;", "Ld1/i;", "Ld1/i;", "getDefaultFakeNodeBounds", "()Ld1/i;", "DefaultFakeNodeBounds", "g", "isVisible", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.n2 */
/* loaded from: classes.dex */
public final class C3504n2 {

    /* renamed from: a */
    @NotNull
    public static final C21063i f19674a = new C21063i(0.0f, 0.0f, 10.0f, 10.0f);

    /* renamed from: a */
    public static final C3489k2 m15166a(@NotNull List<C3489k2> list, int i14) {
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            if (list.get(i15).getSemanticsNodeId() == i14) {
                return list.get(i15);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC1769o<C3499m2> m15167b(@NotNull C77031p c77031p) {
        C77029n c77029nM241541a = c77031p.m241541a();
        C1750e0 c1750e0M6206b = C1771p.m6206b();
        if (c77029nM241541a.getLayoutNode().mo13974G() && c77029nM241541a.getLayoutNode().m14235M0()) {
            C21063i c21063iM241512i = c77029nM241541a.m241512i();
            m15168c(new Region(Math.round(c21063iM241512i.m61930o()), Math.round(c21063iM241512i.m61933r()), Math.round(c21063iM241512i.m61931p()), Math.round(c21063iM241512i.m61924i())), c77029nM241541a, c1750e0M6206b, c77029nM241541a, new Region());
        }
        return c1750e0M6206b;
    }

    /* renamed from: c */
    public static final void m15168c(Region region, C77029n c77029n, C1750e0<C3499m2> c1750e0, C77029n c77029n2, Region region2) {
        InterfaceC3294b0 interfaceC3294b0M241518p;
        boolean z14 = (c77029n2.getLayoutNode().mo13974G() && c77029n2.getLayoutNode().m14235M0()) ? false : true;
        if (!region.isEmpty() || c77029n2.getId() == c77029n.getId()) {
            if (!z14 || c77029n2.getIsFake()) {
                C21063i c21063iM241524v = c77029n2.m241524v();
                int iRound = Math.round(c21063iM241524v.m61930o());
                int iRound2 = Math.round(c21063iM241524v.m61933r());
                int iRound3 = Math.round(c21063iM241524v.m61931p());
                int iRound4 = Math.round(c21063iM241524v.m61924i());
                region2.set(iRound, iRound2, iRound3, iRound4);
                int id4 = c77029n2.getId() == c77029n.getId() ? -1 : c77029n2.getId();
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c77029n2.getIsFake()) {
                        C77029n c77029nM241520r = c77029n2.m241520r();
                        C21063i c21063iM241512i = (c77029nM241520r == null || (interfaceC3294b0M241518p = c77029nM241520r.m241518p()) == null || !interfaceC3294b0M241518p.mo13974G()) ? f19674a : c77029nM241520r.m241512i();
                        c1750e0.m6050t(id4, new C3499m2(c77029n2, new Rect(Math.round(c21063iM241512i.m61930o()), Math.round(c21063iM241512i.m61933r()), Math.round(c21063iM241512i.m61931p()), Math.round(c21063iM241512i.m61924i()))));
                        return;
                    } else {
                        if (id4 == -1) {
                            c1750e0.m6050t(id4, new C3499m2(c77029n2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c1750e0.m6050t(id4, new C3499m2(c77029n2, region2.getBounds()));
                List<C77029n> listM241522t = c77029n2.m241522t();
                for (int size = listM241522t.size() - 1; -1 < size; size--) {
                    m15168c(region, c77029n, c1750e0, listM241522t.get(size), region2);
                }
                if (m15171f(c77029n2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    @SuppressLint({"PrimitiveInCollection"})
    /* renamed from: d */
    public static final Float m15169d(@NotNull C77026k c77026k) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026k, C77025j.f312832a.m241460h());
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.m241403a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    /* renamed from: e */
    public static final TextLayoutResult m15170e(@NotNull C77026k c77026k) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026k, C77025j.f312832a.m241461i());
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.m241403a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    /* renamed from: f */
    public static final boolean m15171f(@NotNull C77029n c77029n) {
        if (m15172g(c77029n)) {
            return c77029n.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || c77029n.getUnmergedConfig().m241482n();
        }
        return false;
    }

    /* renamed from: g */
    public static final boolean m15172g(@NotNull C77029n c77029n) {
        return (c77029n.m241528z() || c77029n.getUnmergedConfig().m241481k(C77032q.f312889a.m241564n())) ? false : true;
    }

    /* renamed from: h */
    public static final View m15173h(@NotNull AndroidViewsHandler androidViewsHandler, int i14) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LayoutNode) ((Map.Entry) next).getKey()).getSemanticsId() == i14) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    /* renamed from: i */
    public static final String m15174i(int i14) {
        C77024i.Companion companion = C77024i.INSTANCE;
        if (C77024i.m241441k(i14, companion.m241445a())) {
            return "android.widget.Button";
        }
        if (C77024i.m241441k(i14, companion.m241446b())) {
            return "android.widget.CheckBox";
        }
        if (C77024i.m241441k(i14, companion.m241449e())) {
            return "android.widget.RadioButton";
        }
        if (C77024i.m241441k(i14, companion.m241448d())) {
            return "android.widget.ImageView";
        }
        if (C77024i.m241441k(i14, companion.m241447c())) {
            return "android.widget.Spinner";
        }
        return null;
    }
}
