package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSErrorSummary.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006%"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSErrorSummary;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "headingTextView", "Lcom/eg/android/ui/components/TextView;", "getHeadingTextView", "()Lcom/eg/android/ui/components/TextView;", "headingTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "bodyTextView", "getBodyTextView", "bodyTextView$delegate", "value", "", "heading", "getHeading", "()Ljava/lang/CharSequence;", "setHeading", "(Ljava/lang/CharSequence;)V", "body", "getBody", "setBody", "onFinishInflate", "", "setVisibility", "visibility", "", "bindViewAttributes", "typedArray", "Landroid/content/res/TypedArray;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSErrorSummary extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSErrorSummary.class, "headingTextView", "getHeadingTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSErrorSummary.class, "bodyTextView", "getBodyTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    private final AttributeSet attrs;

    /* renamed from: bodyTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bodyTextView;

    /* renamed from: headingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headingTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSErrorSummary(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.headingTextView = KotterKnifeKt.bindView(this, C9671R.id.error_summary_heading);
        this.bodyTextView = KotterKnifeKt.bindView(this, C9671R.id.error_summary_body);
        View.inflate(getContext(), C9671R.layout.uds_error_summary, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9671R.styleable.UDSErrorSummary, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindViewAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void bindViewAttributes(TypedArray typedArray) {
        String string = typedArray.getString(C9671R.styleable.UDSErrorSummary_error_heading);
        String string2 = typedArray.getString(C9671R.styleable.UDSErrorSummary_error_body);
        TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), string);
        TextViewExtensionsKt.setTextAndVisibility(getBodyTextView(), string2);
    }

    private final TextView getBodyTextView() {
        return (TextView) this.bodyTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getHeadingTextView() {
        return (TextView) this.headingTextView.getValue(this, $$delegatedProperties[0]);
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CharSequence getBody() {
        return getBodyTextView().getText();
    }

    public final CharSequence getHeading() {
        return getHeadingTextView().getText();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setOrientation(1);
        setBackground(getContext().getDrawable(C9671R.drawable.uds_error_summary_background));
    }

    public final void setBody(CharSequence charSequence) {
        getBodyTextView().setText(charSequence);
    }

    public final void setHeading(CharSequence charSequence) {
        getHeadingTextView().setText(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 0) {
            ViewExtensionsKt.setFocusForView(this);
        }
    }
}
