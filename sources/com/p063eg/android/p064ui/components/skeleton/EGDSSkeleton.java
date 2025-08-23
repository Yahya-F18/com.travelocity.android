package com.p063eg.android.p064ui.components.skeleton;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import dk0.C22222b;
import gk0.C30307c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSkeleton.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0014\u0010(\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010*\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u001c\u0010/\u001a\u00020+8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\n¨\u00062"}, m122960d2 = {"Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "e", "()V", "", "string", "setData", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "(Landroid/graphics/drawable/Drawable;)V", "onFinishInflate", "Landroid/content/res/TypedArray;", "typedArray", "b", "(Landroid/content/res/TypedArray;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "", "primary", "secondary", "rounded", "square", PhoneLaunchActivity.TAG, "(ZZZZ)V", "Ldk0/b;", "d", "Ldk0/b;", "binding", "Lcom/eg/android/ui/components/skeleton/SkeletonView;", "Lcom/eg/android/ui/components/skeleton/SkeletonView;", "primarySkeleton", "secondarySkeleton", "roundedImageSkeleton", "h", "squareImageSkeleton", "", "i", "I", "getSkeletonType$annotations", "skeletonType", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class EGDSSkeleton extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C22222b binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SkeletonView primarySkeleton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SkeletonView secondarySkeleton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final SkeletonView roundedImageSkeleton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final SkeletonView squareImageSkeleton;

    /* renamed from: i, reason: from kotlin metadata */
    public int skeletonType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSSkeleton(@NotNull Context context, @NotNull AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        C22222b c22222bM65061c = C22222b.m65061c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c22222bM65061c, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c22222bM65061c;
        SkeletonView skeletonView = c22222bM65061c.f76803d;
        Intrinsics.checkNotNullExpressionValue(skeletonView, "binding.skeletonTextPrimary");
        this.primarySkeleton = skeletonView;
        SkeletonView skeletonView2 = c22222bM65061c.f76804e;
        Intrinsics.checkNotNullExpressionValue(skeletonView2, "binding.skeletonTextSecondary");
        this.secondarySkeleton = skeletonView2;
        SkeletonView skeletonView3 = c22222bM65061c.f76801b;
        Intrinsics.checkNotNullExpressionValue(skeletonView3, "binding.skeletonImageRounded");
        this.roundedImageSkeleton = skeletonView3;
        SkeletonView skeletonView4 = c22222bM65061c.f76802c;
        Intrinsics.checkNotNullExpressionValue(skeletonView4, "binding.skeletonImageSquare");
        this.squareImageSkeleton = skeletonView4;
        setLayoutTransition(new LayoutTransition());
        TypedArray styledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.EGDSSkeleton, 0, 0);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        m35561b(styledAttributes);
        styledAttributes.recycle();
    }

    /* renamed from: d */
    public static final void m35560d(EGDSSkeleton this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.primarySkeleton.setLayoutParams(new ConstraintLayout.C3708b(C41123b.m123974l(this$0.getWidth(), this$0.getResources().getDimensionPixelSize(C8877R.dimen.skeleton__primary__sizing_width)), this$0.primarySkeleton.getHeight()));
    }

    /* renamed from: b */
    public final void m35561b(TypedArray typedArray) throws Resources.NotFoundException {
        this.skeletonType = typedArray.getInteger(C8877R.styleable.EGDSSkeleton_skeletonType, -1);
        m35565g();
        m35562c();
    }

    /* renamed from: c */
    public final void m35562c() {
        int i14 = this.skeletonType;
        if (i14 == 0 || i14 == 2) {
            post(new Runnable() { // from class: fk0.a
                @Override // java.lang.Runnable
                public final void run() {
                    EGDSSkeleton.m35560d(this.f100742d);
                }
            });
        }
    }

    /* renamed from: e */
    public final void m35563e() throws Resources.NotFoundException {
        getChildAt(1).setVisibility(8);
        m35565g();
    }

    /* renamed from: f */
    public final void m35564f(boolean primary, boolean secondary, boolean rounded, boolean square) {
        C30307c.m90562a(this.primarySkeleton, primary);
        C30307c.m90562a(this.secondarySkeleton, secondary);
        C30307c.m90562a(this.roundedImageSkeleton, rounded);
        C30307c.m90562a(this.squareImageSkeleton, square);
    }

    /* renamed from: g */
    public final void m35565g() throws Resources.NotFoundException {
        int i14 = this.skeletonType;
        if (i14 == 0) {
            m35564f(true, false, false, false);
            this.primarySkeleton.m35566a();
            return;
        }
        if (i14 == 1) {
            m35564f(false, true, false, false);
            this.secondarySkeleton.m35566a();
            return;
        }
        if (i14 == 2) {
            m35564f(true, true, false, false);
            this.primarySkeleton.m35566a();
            this.secondarySkeleton.m35566a();
        } else if (i14 == 3) {
            m35564f(false, false, true, false);
            this.roundedImageSkeleton.m35566a();
        } else {
            if (i14 != 4) {
                throw new IllegalStateException("Please specify valid UDSSkeleton type");
            }
            m35564f(false, false, false, true);
            this.squareImageSkeleton.m35566a();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() != 2) {
            throw new IllegalStateException("TextView/ImageView missing or you have specified more than one child view");
        }
        View childAt = getChildAt(1);
        int i14 = this.skeletonType;
        if (i14 == 0 || i14 == 1 || i14 == 2) {
            if (!(childAt instanceof TextView)) {
                throw new IllegalStateException("View type incompatible with skeleton");
            }
        } else if ((i14 == 3 || i14 == 4) && !(childAt instanceof ImageView)) {
            throw new IllegalStateException("View type incompatible with skeleton");
        }
        childAt.setVisibility(8);
    }

    public final void setData(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        View childAt = getChildAt(1);
        if (childAt instanceof TextView) {
            TextView textView = (TextView) childAt;
            textView.setText(string);
            textView.setVisibility(0);
            m35564f(false, false, false, false);
        }
    }

    public final void setData(Drawable drawable) {
        View childAt = getChildAt(1);
        if (childAt instanceof ImageView) {
            ImageView imageView = (ImageView) childAt;
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
            m35564f(false, false, false, false);
        }
    }

    private static /* synthetic */ void getSkeletonType$annotations() {
    }
}
