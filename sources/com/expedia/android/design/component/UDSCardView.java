package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.card.MaterialCardView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSCardView.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010)\u001a\u00020(J\u000e\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,J\u0012\u0010-\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b\u001d\u0010\u001eR(\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00060"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSCardView;", "Lcom/google/android/material/card/MaterialCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "imageLeftView", "Landroid/widget/ImageView;", "getImageLeftView", "()Landroid/widget/ImageView;", "imageLeftView$delegate", "Lkotlin/Lazy;", "iconLeftView", "getIconLeftView", "iconLeftView$delegate", "chevronRightView", "getChevronRightView", "chevronRightView$delegate", "featuredHeaderTextView", "Landroid/widget/TextView;", "getFeaturedHeaderTextView", "()Landroid/widget/TextView;", "featuredHeaderTextView$delegate", "contentArea", "Landroid/view/ViewGroup;", "getContentArea", "()Landroid/view/ViewGroup;", "contentArea$delegate", "value", "", "featureHeaderText", "getFeatureHeaderText", "()Ljava/lang/CharSequence;", "setFeatureHeaderText", "(Ljava/lang/CharSequence;)V", "bindAttributes", "", "setBorder", "setChevronRightVisible", "visible", "", "onViewAdded", "child", "Landroid/view/View;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSCardView extends MaterialCardView {

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: chevronRightView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy chevronRightView;

    /* renamed from: contentArea$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contentArea;

    /* renamed from: featuredHeaderTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy featuredHeaderTextView;

    /* renamed from: iconLeftView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy iconLeftView;

    /* renamed from: imageLeftView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageLeftView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSCardView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.imageLeftView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSCardView.imageLeftView_delegate$lambda$0(this.f46686d);
            }
        });
        this.iconLeftView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSCardView.iconLeftView_delegate$lambda$1(this.f46703d);
            }
        });
        this.chevronRightView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSCardView.chevronRightView_delegate$lambda$2(this.f46704d);
            }
        });
        this.featuredHeaderTextView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSCardView.featuredHeaderTextView_delegate$lambda$3(this.f46705d);
            }
        });
        this.contentArea = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSCardView.contentArea_delegate$lambda$4(this.f46706d);
            }
        });
        View.inflate(context, C9671R.layout.uds_cardview, this);
        bindAttributes(context);
    }

    private final void bindAttributes(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.attrs, C9671R.styleable.UDSCardView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSCardView_chevronRightVisible, false)) {
            getChevronRightView().setVisibility(0);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSCardView_hideContentPadding, false)) {
            getContentArea().setPadding(0, 0, 0, 0);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSCardView_imageLeftSrc);
        if (drawable != null) {
            getImageLeftView().setVisibility(0);
            getImageLeftView().setImageDrawable(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSCardView_iconLeftSrc);
        if (drawable2 != null) {
            getIconLeftView().setVisibility(0);
            getIconLeftView().setImageDrawable(drawable2);
        }
        CharSequence text = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSCardView_featuredHeaderText);
        if (text != null) {
            TextViewExtensionsKt.setTextAndVisibility(getFeaturedHeaderTextView(), text);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView chevronRightView_delegate$lambda$2(UDSCardView uDSCardView) {
        return (ImageView) uDSCardView.findViewById(C9671R.id.card_chevron_right);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup contentArea_delegate$lambda$4(UDSCardView uDSCardView) {
        return (ViewGroup) uDSCardView.findViewById(C9671R.id.card_content_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView featuredHeaderTextView_delegate$lambda$3(UDSCardView uDSCardView) {
        return (TextView) uDSCardView.findViewById(C9671R.id.card_featured_header);
    }

    private final ViewGroup getContentArea() {
        Object value = this.contentArea.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final TextView getFeaturedHeaderTextView() {
        Object value = this.featuredHeaderTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView iconLeftView_delegate$lambda$1(UDSCardView uDSCardView) {
        return (ImageView) uDSCardView.findViewById(C9671R.id.card_icon_left);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView imageLeftView_delegate$lambda$0(UDSCardView uDSCardView) {
        return (ImageView) uDSCardView.findViewById(C9671R.id.card_image_left);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final ImageView getChevronRightView() {
        Object value = this.chevronRightView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final CharSequence getFeatureHeaderText() {
        return getFeaturedHeaderTextView().getText();
    }

    @NotNull
    public final ImageView getIconLeftView() {
        Object value = this.iconLeftView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @NotNull
    public final ImageView getImageLeftView() {
        Object value = this.imageLeftView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        super.onViewAdded(child);
        if (child == null || child.getId() == C9671R.id.card_content_area_parent) {
            return;
        }
        removeView(child);
        getContentArea().addView(child);
    }

    public final void setBorder() {
        setStrokeColor(C0149a.getColor(getContext(), C18515R.color.card__bordered__border_color));
        setStrokeWidth(getContext().getResources().getDimensionPixelSize(C18515R.dimen.card__bordered__border_width));
    }

    public final void setChevronRightVisible(boolean visible) {
        getChevronRightView().setVisibility(visible ? 0 : 8);
    }

    public final void setFeatureHeaderText(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getFeaturedHeaderTextView(), charSequence);
    }
}
