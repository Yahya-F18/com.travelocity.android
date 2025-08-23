package androidx.compose.p019ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.node.UiApplier;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.C53470n;
import kotlin.InterfaceC53435f2;
import kotlin.InterfaceC53462l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Wrapper.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\f\u001a\u00020\u000b*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "container", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "Ln0/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/runtime/c;)Ln0/f2;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Lkotlin/Function0;", "", "content", "Ln0/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)Ln0/l;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "b", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)Ln0/l;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultLayoutParams", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.q3 */
/* loaded from: classes.dex */
public final class C3520q3 {

    /* renamed from: a */
    @NotNull
    public static final ViewGroup.LayoutParams f19737a = new ViewGroup.LayoutParams(-2, -2);

    @NotNull
    /* renamed from: a */
    public static final InterfaceC53435f2 m15207a(@NotNull LayoutNode layoutNode, @NotNull AbstractC3050c abstractC3050c) {
        return C53470n.m167562b(new UiApplier(layoutNode), abstractC3050c);
    }

    /* renamed from: b */
    public static final InterfaceC53462l m15208b(AndroidComposeView androidComposeView, AbstractC3050c abstractC3050c, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        if (C3513p1.m15203b() && androidComposeView.getTag(C3067R.id.inspection_slot_table_set) == null) {
            androidComposeView.setTag(C3067R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
        }
        InterfaceC53462l interfaceC53462lM167561a = C53470n.m167561a(new UiApplier(androidComposeView.getRoot()), abstractC3050c);
        Object tag = androidComposeView.getView().getTag(C3067R.id.wrapped_composition_tag);
        WrappedComposition wrappedComposition = tag instanceof WrappedComposition ? (WrappedComposition) tag : null;
        if (wrappedComposition == null) {
            wrappedComposition = new WrappedComposition(androidComposeView, interfaceC53462lM167561a);
            androidComposeView.getView().setTag(C3067R.id.wrapped_composition_tag, wrappedComposition);
        }
        wrappedComposition.mo12331b(function2);
        if (!Intrinsics.m123810e(androidComposeView.getCoroutineContext(), abstractC3050c.getEffectCoroutineContext())) {
            androidComposeView.setCoroutineContext(abstractC3050c.getEffectCoroutineContext());
        }
        return wrappedComposition;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC53462l m15209c(@NotNull AbstractComposeView abstractComposeView, @NotNull AbstractC3050c abstractC3050c, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        C3488k1.f19600a.m15109b();
        AndroidComposeView androidComposeView = null;
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            abstractComposeView.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), abstractC3050c.getEffectCoroutineContext());
            abstractComposeView.addView(androidComposeView.getView(), f19737a);
        }
        return m15208b(androidComposeView, abstractC3050c, function2);
    }
}
