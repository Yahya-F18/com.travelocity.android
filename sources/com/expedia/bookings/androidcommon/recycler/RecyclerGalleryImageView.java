package com.expedia.bookings.androidcommon.recycler;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecyclerGalleryImageView.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/recycler/RecyclerGalleryImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "actualHeight", "", "setImageBitmap", "", "bitmap", "Landroid/graphics/Bitmap;", "setIntermediateValue", "startHeight", "finalHeight", "value", "", "normalizeValue", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RecyclerGalleryImageView extends AppCompatImageView {
    public static final int $stable = 8;
    private int actualHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerGalleryImageView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.actualHeight = context.getResources().getDimensionPixelSize(C10001R.dimen.gallery_height);
    }

    private final float normalizeValue(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1.0f) {
            return 1.0f;
        }
        return value;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        if (bitmap != null) {
            this.actualHeight = (bitmap.getHeight() * getWidth()) / bitmap.getWidth();
        }
    }

    public final void setIntermediateValue(int startHeight, int finalHeight, float value) {
        float f14 = 1;
        float fNormalizeValue = normalizeValue(f14 - value);
        setLayoutParams(new FrameLayout.LayoutParams(DeviceUtils.getDisplaySize(getContext()).x, (int) (startHeight + ((this.actualHeight - startHeight) * fNormalizeValue))));
        float f15 = (finalHeight - startHeight) * (f14 - fNormalizeValue);
        Object parent = getParent();
        Intrinsics.m123813h(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTranslationY(f15);
        Object parent2 = getParent();
        Intrinsics.m123813h(parent2, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent2;
        view.setTranslationY(view.getTranslationY() + (((finalHeight - f15) - getLayoutParams().height) / 2));
    }
}
