package com.expedia.android.design.extensions;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextExtensions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b\u001a\u000f\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0002H\u0086\u0010\"\u0015\u0010\t\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m122960d2 = {"requireDrawable", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "resId", "", "setFullScreen", "", "showFullScreen", "", "parentActivity", "Landroidx/fragment/app/FragmentActivity;", "getParentActivity", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentActivity;", "activity", "Landroid/app/Activity;", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ContextExtensionsKt {
    public static final Activity activity(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (!(context instanceof Activity)) {
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            if (contextWrapper == null || (context = contextWrapper.getBaseContext()) == null) {
                return null;
            }
        }
        return (Activity) context;
    }

    @NotNull
    public static final FragmentActivity getParentActivity(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (!(context instanceof FragmentActivity)) {
            if (!(context instanceof ContextWrapper)) {
                throw new IllegalStateException(("Context does not have base activity: " + context).toString());
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (FragmentActivity) context;
    }

    @NotNull
    public static final Drawable requireDrawable(@NotNull Context context, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Drawable drawable = context.getDrawable(i14);
        if (drawable != null) {
            return drawable;
        }
        throw new Resources.NotFoundException();
    }

    public static final void setFullScreen(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Window window = ((Activity) context).getWindow();
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(z14 ? systemUiVisibility | 1024 : systemUiVisibility & (-1025));
    }
}
