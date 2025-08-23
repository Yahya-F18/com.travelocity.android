package com.expedia.bookings.widget;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.expedia.android.design.C9671R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: FavoriteIcon.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\tH\u0002R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/widget/FavoriteIcon;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "", "isFavorite", "()Z", "favoriteActiveDrawable", "Landroid/graphics/drawable/Drawable;", "favoriteInactiveDrawable", "pulseDuration", "", "scaleSize", "", "favoriteIconPulseAnimator", "Landroid/animation/ObjectAnimator;", "isAnimatingIcon", "toggleFavoriteBackground", "", "updateFavoriteBackground", "setFavoriteBackground", "animate", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FavoriteIcon extends AppCompatImageView {
    private final Drawable favoriteActiveDrawable;

    @NotNull
    private final ObjectAnimator favoriteIconPulseAnimator;
    private final Drawable favoriteInactiveDrawable;
    private boolean isFavorite;
    private final long pulseDuration;
    private final float scaleSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteIcon(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.favoriteActiveDrawable = C0149a.getDrawable(context, C9671R.drawable.ic_favorite_active);
        Drawable drawable = C0149a.getDrawable(context, C9671R.drawable.ic_favorite_inactive);
        this.favoriteInactiveDrawable = drawable;
        this.pulseDuration = 75L;
        this.scaleSize = 1.2f;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("scaleX", 1.2f), PropertyValuesHolder.ofFloat("scaleY", 1.2f));
        objectAnimatorOfPropertyValuesHolder.setDuration(75L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(1);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
        this.favoriteIconPulseAnimator = objectAnimatorOfPropertyValuesHolder;
        setImageDrawable(drawable);
    }

    private final void setFavoriteBackground(boolean animate) {
        if (!this.isFavorite) {
            setImageDrawable(this.favoriteInactiveDrawable);
            return;
        }
        setImageDrawable(this.favoriteActiveDrawable);
        if (animate) {
            this.favoriteIconPulseAnimator.start();
        }
    }

    public final boolean isAnimatingIcon() {
        return this.favoriteIconPulseAnimator.isRunning();
    }

    /* renamed from: isFavorite, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    public final void toggleFavoriteBackground() {
        this.isFavorite = !this.isFavorite;
        setFavoriteBackground(true);
    }

    public final void updateFavoriteBackground(boolean isFavorite) {
        this.isFavorite = isFavorite;
        setFavoriteBackground(false);
    }
}
