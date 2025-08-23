package p305i0;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p501p1.InterfaceC59266g;

/* compiled from: Ripple.android.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a@\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"La0/j;", "interactionSource", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "color", "Lkotlin/Function0;", "Li0/g;", "rippleAlpha", "Lp1/g;", "d", "(La0/j;ZFLandroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function0;)Lp1/g;", "Landroid/view/ViewGroup;", "view", "Landroidx/compose/material/ripple/RippleContainer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;)Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/View;", "initialView", "e", "(Landroid/view/View;)Landroid/view/ViewGroup;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "IsRunningInPreview", "material-ripple_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i0.r */
/* loaded from: classes.dex */
public final class C33437r {

    /* renamed from: a */
    public static final boolean f126163a = Intrinsics.m123810e(Build.DEVICE, "layoutlib");

    /* renamed from: c */
    public static final RippleContainer m99101c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if (childAt instanceof RippleContainer) {
                return (RippleContainer) childAt;
            }
        }
        RippleContainer rippleContainer = new RippleContainer(viewGroup.getContext());
        viewGroup.addView(rippleContainer);
        return rippleContainer;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC59266g m99102d(@NotNull InterfaceC0014j interfaceC0014j, boolean z14, float f14, @NotNull InterfaceC3202n0 interfaceC3202n0, @NotNull Function0<RippleAlpha> function0) {
        return f126163a ? new C33422c(interfaceC0014j, z14, f14, interfaceC3202n0, function0, null) : new C33421b(interfaceC0014j, z14, f14, interfaceC3202n0, function0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent] */
    /* renamed from: e */
    public static final ViewGroup m99103e(View view) {
        while (!(view instanceof ViewGroup)) {
            ?? parent = view.getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + view + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            view = parent;
        }
        return (ViewGroup) view;
    }
}
