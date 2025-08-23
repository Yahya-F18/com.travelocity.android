package com.expedia.android.design.extensions;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u0002\u001a:\u0010\r\u001a\u00020\u0001\"\b\b\u0000\u0010\u000e*\u00020\u0002*\u0002H\u000e2\u0019\b\u0004\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a\u0012\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, m122960d2 = {"setVisibility", "", "Landroid/view/View;", "show", "", "setFocusForView", "delayedAnnouncement", TextNodeElement.JSON_PROPERTY_TEXT, "", "delayMillis", "", "getParentActivity", "Landroidx/fragment/app/FragmentActivity;", "afterMeasured", "T", PhoneLaunchActivity.TAG, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "changeHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ViewExtensionsKt {
    public static final <T extends View> void afterMeasured(@NotNull final T t14, @NotNull final Function1<? super T, Unit> f14) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(f14, "f");
        t14.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.android.design.extensions.ViewExtensionsKt.afterMeasured.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                t14.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                f14.invoke(t14);
            }
        });
    }

    public static final void changeHeight(@NotNull View view, int i14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i14;
        view.setLayoutParams(layoutParams);
    }

    public static final void delayedAnnouncement(@NotNull final View view, final String str, long j14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.postDelayed(new Runnable() { // from class: com.expedia.android.design.extensions.b
            @Override // java.lang.Runnable
            public final void run() {
                view.announceForAccessibility(str);
            }
        }, j14);
    }

    public static /* synthetic */ void delayedAnnouncement$default(View view, String str, long j14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            j14 = 300;
        }
        delayedAnnouncement(view, str, j14);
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

    public static final void setFocusForView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.clearFocus();
        view.requestFocus();
        view.setFocusable(true);
        view.sendAccessibilityEvent(8);
    }

    public static final void setVisibility(@NotNull View view, boolean z14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z14 ? 0 : 8);
    }
}
