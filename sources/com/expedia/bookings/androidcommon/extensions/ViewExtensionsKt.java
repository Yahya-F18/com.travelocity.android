package com.expedia.bookings.androidcommon.extensions;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004\u001a\u0012\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004\u001a\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u0002\u001a\u0012\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013\u001a:\u0010\u0014\u001a\u00020\u0001\"\b\b\u0000\u0010\u0015*\u00020\u0002*\u0002H\u00152\u0019\b\u0004\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0018H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a:\u0010\u001a\u001a\u00020\u0001\"\b\b\u0000\u0010\u0015*\u00020\u0002*\u0002H\u00152\u0019\b\u0004\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0018H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, m122960d2 = {"setFocusForView", "", "Landroid/view/View;", "isVisible", "", "setVisibility", "show", "setInverseVisibility", "forward", "appendRoleContDesc", TextNodeElement.JSON_PROPERTY_TEXT, "", "roleResId", "", "setAccessibilityHoverFocus", "getParentActivity", "Landroidx/fragment/app/FragmentActivity;", "setButtonContentDescription", "contentDescription", "", "afterMeasured", "T", PhoneLaunchActivity.TAG, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "afterSizeMeasured", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ViewExtensionsKt {
    public static final <T extends View> void afterMeasured(@NotNull final T t14, @NotNull final Function1<? super T, Unit> f14) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(f14, "f");
        t14.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                t14.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                f14.invoke(t14);
            }
        });
    }

    public static final <T extends View> void afterSizeMeasured(@NotNull final T t14, @NotNull final Function1<? super T, Unit> f14) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(f14, "f");
        t14.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt.afterSizeMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (t14.getHeight() == 0 || t14.getWidth() == 0) {
                    return;
                }
                t14.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                f14.invoke(t14);
            }
        });
    }

    public static final void appendRoleContDesc(@NotNull View view, @NotNull String text, int i14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = view.getContext().getString(i14);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        view.setContentDescription(text + " " + string);
    }

    public static final FragmentActivity getParentActivity(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof FragmentActivity) {
                return (FragmentActivity) context;
            }
        }
        return null;
    }

    public static final boolean isVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final void setAccessibilityHoverFocus(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.sendAccessibilityEvent(128);
    }

    public static final void setButtonContentDescription(@NotNull View view, @NotNull CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        view.setContentDescription(contentDescription);
        AccessibilityUtil.appendRoleContDesc(view, contentDescription.toString(), C10001R.string.accessibility_cont_desc_role_button);
    }

    public static final void setFocusForView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AccessibilityUtil.INSTANCE.setFocusForView(view);
    }

    public static final void setInverseVisibility(@NotNull View view, boolean z14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z14 ? 8 : 0);
    }

    public static final void setVisibility(@NotNull View view, boolean z14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z14 ? 0 : 8);
    }
}
