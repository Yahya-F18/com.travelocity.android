package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.appcompat.widget.DialogTitle;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.p063eg.android.p064ui.components.C8877R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityUtil.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u001c2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0015J\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\rJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isTalkBackEnabled", "(Landroid/content/Context;)Z", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "", "setFocusToToolbarNavigationIcon", "(Lcom/expedia/android/design/component/UDSToolbar;)V", "", "delayMillis", "delayFocusToToolbarNavigationIcon", "(Lcom/expedia/android/design/component/UDSToolbar;J)V", "Landroid/view/View;", "view", "delayedFocusToView", "(Landroid/view/View;J)V", "", "contentDescription", "", "roleResId", "appendRoleContDesc", "(Landroid/view/View;Ljava/lang/String;I)V", "Landroid/widget/TextView;", "(Landroid/widget/TextView;I)V", "setDelayedFocusForView", "setFocusToNavigationIcon", "setFocusForView", "(Landroid/view/View;)V", "Landroidx/appcompat/app/c;", "dialog", "delay", "setFocusOnDialogTitle", "(Landroidx/appcompat/app/c;J)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityUtil {
    public static final int $stable = 0;

    @NotNull
    public static final AccessibilityUtil INSTANCE = new AccessibilityUtil();

    private AccessibilityUtil() {
    }

    @JvmStatic
    public static final void appendRoleContDesc(@NotNull View view, @NotNull String contentDescription, int roleResId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        view.setContentDescription(contentDescription + " " + view.getContext().getString(roleResId));
    }

    @JvmStatic
    public static final void delayFocusToToolbarNavigationIcon(@NotNull final UDSToolbar toolbar, long delayMillis) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        toolbar.postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtil.setFocusToToolbarNavigationIcon(toolbar);
            }
        }, delayMillis);
    }

    @JvmStatic
    public static final void delayedFocusToView(@NotNull final View view, long delayMillis) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (isTalkBackEnabled(context)) {
            view.postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.d
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibilityUtil.delayedFocusToView$lambda$1(view);
                }
            }, delayMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delayedFocusToView$lambda$1(View view) {
        view.setFocusableInTouchMode(true);
        view.setFocusable(true);
        view.clearFocus();
        view.requestFocus();
    }

    @JvmStatic
    public static final boolean isTalkBackEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    @JvmStatic
    public static final void setDelayedFocusForView(@NotNull final View view, long delayMillis) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (isTalkBackEnabled(context)) {
            view.postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.a
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibilityUtil.setDelayedFocusForView$lambda$2(view);
                }
            }, delayMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDelayedFocusForView$lambda$2(View view) {
        view.setFocusable(true);
        view.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusOnDialogTitle$lambda$4$lambda$3(DialogTitle dialogTitle, DialogTitle dialogTitle2) {
        dialogTitle.setContentDescription(dialogTitle2.getText());
    }

    @JvmStatic
    public static final void setFocusToToolbarNavigationIcon(@NotNull UDSToolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (isTalkBackEnabled(context)) {
            INSTANCE.setFocusToNavigationIcon(toolbar);
        }
    }

    public final void setFocusForView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFocusable(true);
        view.sendAccessibilityEvent(8);
    }

    public final void setFocusOnDialogTitle(@NotNull DialogInterfaceC1561c dialog, long delay) {
        final DialogTitle dialogTitle;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!isTalkBackEnabled(context) || (dialogTitle = (DialogTitle) dialog.findViewById(C8877R.id.alertTitle)) == null) {
            return;
        }
        dialogTitle.setFocusableInTouchMode(true);
        dialogTitle.setFocusable(true);
        dialogTitle.setContentDescription(" ");
        dialogTitle.postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.c
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtil.setFocusOnDialogTitle$lambda$4$lambda$3(dialogTitle, dialogTitle);
            }
        }, delay);
    }

    public final void setFocusToNavigationIcon(@NotNull UDSToolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        toolbar.getToolbarNavIcon().setFocusableInTouchMode(true);
        toolbar.getToolbarNavIcon().setFocusable(true);
        toolbar.getToolbarNavIcon().requestFocus();
        ViewExtensionsKt.setAccessibilityHoverFocus(toolbar.getToolbarNavIcon());
    }

    @JvmStatic
    public static final void appendRoleContDesc(@NotNull TextView view, int roleResId) {
        Intrinsics.checkNotNullParameter(view, "view");
        appendRoleContDesc(view, view.getText().toString(), roleResId);
    }
}
