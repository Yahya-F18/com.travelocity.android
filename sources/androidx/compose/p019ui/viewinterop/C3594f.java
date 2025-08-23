package androidx.compose.p019ui.viewinterop;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3129n;
import androidx.compose.p019ui.focus.InterfaceC3133p;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p501p1.C59269h;

/* compiled from: FocusGroupNode.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier$a;", "Landroid/view/View;", "g", "(Landroidx/compose/ui/Modifier$a;)Landroid/view/View;", "other", "", "d", "(Landroid/view/View;Landroid/view/View;)Z", "Landroidx/compose/ui/focus/p;", "focusOwner", "hostView", "embeddedView", "Landroid/graphics/Rect;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/focus/p;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.viewinterop.f */
/* loaded from: classes.dex */
public final class C3594f {
    /* renamed from: d */
    public static final boolean m15474d(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m15475e(@NotNull Modifier modifier) {
        return C3129n.m13031a(C3129n.m13031a(modifier.then(FocusGroupPropertiesElement.INSTANCE)).then(FocusTargetPropertiesElement.INSTANCE));
    }

    /* renamed from: f */
    public static final Rect m15476f(InterfaceC3133p interfaceC3133p, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        C21063i c21063iMo12899n = interfaceC3133p.mo12899n();
        if (c21063iMo12899n == null) {
            return null;
        }
        return new Rect((((int) c21063iMo12899n.m61930o()) + iArr[0]) - iArr2[0], (((int) c21063iMo12899n.m61933r()) + iArr[1]) - iArr2[1], (((int) c21063iMo12899n.m61931p()) + iArr[0]) - iArr2[0], (((int) c21063iMo12899n.m61924i()) + iArr[1]) - iArr2[1]);
    }

    /* renamed from: g */
    public static final View m15477g(Modifier.AbstractC3066a abstractC3066a) {
        View viewM14247S = C59269h.m185271m(abstractC3066a.getNode()).m14247S();
        if (viewM14247S != null) {
            return viewM14247S;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }
}
