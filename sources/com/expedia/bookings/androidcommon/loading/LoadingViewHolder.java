package com.expedia.bookings.androidcommon.loading;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/loading/LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "cancelAnimation", "()V", "Landroid/animation/ValueAnimator;", DialogElement.JSON_PROPERTY_ANIMATION, "setAnimator", "(Landroid/animation/ValueAnimator;)V", "animator", "Landroid/animation/ValueAnimator;", "backgroundImageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getBackgroundImageView", "()Landroid/view/View;", "backgroundImageView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class LoadingViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LoadingViewHolder.class, "backgroundImageView", "getBackgroundImageView()Landroid/view/View;", 0))};
    public static final int $stable = 8;
    private ValueAnimator animator;

    /* renamed from: backgroundImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty backgroundImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.backgroundImageView = KotterKnifeKt.bindView(this, C10001R.id.background_image_view);
    }

    public final void cancelAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @NotNull
    public final View getBackgroundImageView() {
        return (View) this.backgroundImageView.getValue(this, $$delegatedProperties[0]);
    }

    public final void setAnimator(ValueAnimator animation) {
        this.animator = animation;
    }
}
