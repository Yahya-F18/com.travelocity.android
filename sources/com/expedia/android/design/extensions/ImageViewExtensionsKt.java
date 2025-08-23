package com.expedia.android.design.extensions;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: ImageViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m122960d2 = {"setImageDrawableAndVisibility", "", "Landroid/widget/ImageView;", "value", "Landroid/graphics/drawable/Drawable;", "setImageResourceAndVisibility", "", "(Landroid/widget/ImageView;Ljava/lang/Integer;)V", "updateImageTint", "showTint", "", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ImageViewExtensionsKt {
    public static final void setImageDrawableAndVisibility(@NotNull ImageView imageView, Drawable drawable) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
        }
    }

    public static final void setImageResourceAndVisibility(@NotNull ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (num == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(num.intValue());
            imageView.setVisibility(0);
        }
    }

    public static final void updateImageTint(@NotNull ImageView imageView, boolean z14) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (z14) {
            imageView.setColorFilter(C0149a.getColor(imageView.getContext(), C18515R.color.text__primary__text_color));
        } else {
            imageView.clearColorFilter();
        }
    }
}
