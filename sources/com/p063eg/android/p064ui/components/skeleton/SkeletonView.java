package com.p063eg.android.p064ui.components.skeleton;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.components.C8877R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SkeletonView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\nR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lcom/eg/android/ui/components/skeleton/SkeletonView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/content/res/TypedArray;", "styledAttributes", "b", "(Landroid/content/res/TypedArray;)V", "d", "Landroid/util/AttributeSet;", "getAttributeSet", "()Landroid/util/AttributeSet;", "", "e", "I", "getCornerType$annotations", "cornerType", "Landroid/graphics/Path;", PhoneLaunchActivity.TAG, "Landroid/graphics/Path;", "mClipPath", "g", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class SkeletonView extends LinearLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AttributeSet attributeSet;

    /* renamed from: e, reason: from kotlin metadata */
    public int cornerType;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Path mClipPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonView(@NotNull Context context, @NotNull AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.attributeSet = attributeSet;
        this.cornerType = 2;
        this.mClipPath = new Path();
        View.inflate(context, C8877R.layout.skeleton_view, this);
        TypedArray styledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.SkeletonView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        m35567b(styledAttributes);
        styledAttributes.recycle();
        m35566a();
    }

    /* renamed from: a */
    public final void m35566a() throws Resources.NotFoundException {
        findViewById(C8877R.id.skeleton_view_gradient).clearAnimation();
        findViewById(C8877R.id.skeleton_view_gradient).startAnimation(AnimationUtils.loadAnimation(getContext(), C8877R.anim.skeleton_view_anim));
    }

    /* renamed from: b */
    public final void m35567b(TypedArray styledAttributes) {
        this.cornerType = styledAttributes.getInt(C8877R.styleable.SkeletonView_cornerType, 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.cornerType == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        this.mClipPath.reset();
        float f14 = 2;
        float fM123973k = C41123b.m123973k(C41123b.m123973k(this.cornerType == 2 ? getContext().getResources().getDimension(C8877R.dimen.skeleton__text__corner_radius) : getContext().getResources().getDimension(C8877R.dimen.sizing__2x), getMeasuredHeight() / f14), getMeasuredWidth() / f14);
        this.mClipPath.addRoundRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), fM123973k, fM123973k, Path.Direction.CW);
        canvas.clipPath(this.mClipPath);
        super.dispatchDraw(canvas);
    }

    @NotNull
    public final AttributeSet getAttributeSet() {
        return this.attributeSet;
    }

    private static /* synthetic */ void getCornerType$annotations() {
    }
}
