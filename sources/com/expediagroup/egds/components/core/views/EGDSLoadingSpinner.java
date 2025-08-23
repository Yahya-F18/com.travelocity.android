package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import ib3.C34001f;
import jb3.C36373b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.AbstractC68185j;

/* compiled from: EGDSLoadingSpinner.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSLoadingSpinner;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lsb3/j;", "type", "", "setSpinnerType", "(Lsb3/j;)V", "Landroid/view/View;", "changedView", "", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "Lib3/f;", "d", "Lib3/f;", "binding", "Landroid/widget/ProgressBar;", "e", "Landroid/widget/ProgressBar;", "spinner", PhoneLaunchActivity.TAG, "Landroid/widget/FrameLayout;", "container", "Lkotlin/Pair;", "", "g", "Lkotlin/Pair;", "accessibilityAnnouncements", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSLoadingSpinner extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C34001f binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ProgressBar spinner;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout container;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Pair<? extends CharSequence, ? extends CharSequence> accessibilityAnnouncements;

    public /* synthetic */ EGDSLoadingSpinner(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (Intrinsics.m123810e(changedView, this)) {
            announceForAccessibility(visibility == 0 ? this.accessibilityAnnouncements.m122970e() : this.accessibilityAnnouncements.m122971f());
        }
    }

    public final void setSpinnerType(@NotNull AbstractC68185j type) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(type, "type");
        ProgressBar progressBar = this.spinner;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        progressBar.setIndeterminateDrawable(c36373b.m108749c(context, type.getLoadingSpinner()));
        ProgressBar progressBar2 = this.spinner;
        ViewGroup.LayoutParams layoutParams = progressBar2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(type.getSpinnerSize());
        layoutParams.height = dimensionPixelSize;
        layoutParams.width = dimensionPixelSize;
        progressBar2.setLayoutParams(layoutParams);
        if (type instanceof AbstractC68185j.b) {
            ViewGroup.LayoutParams layoutParams2 = this.container.getLayoutParams();
            Intrinsics.m123813h(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(C18376R.dimen.spacing__2x);
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            AbstractC68185j.b bVar = (AbstractC68185j.b) type;
            this.container.setElevation(getResources().getDimension(bVar.m213955g()));
            FrameLayout frameLayout = this.container;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            frameLayout.setBackground(c36373b.m108749c(context2, bVar.m213956h()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSLoadingSpinner(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C34001f c34001fM101165b = C34001f.m101165b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c34001fM101165b, "inflate(...)");
        this.binding = c34001fM101165b;
        ProgressBar loadingSpinner = c34001fM101165b.f129004b;
        Intrinsics.checkNotNullExpressionValue(loadingSpinner, "loadingSpinner");
        this.spinner = loadingSpinner;
        FrameLayout loadingSpinnerContainer = c34001fM101165b.f129005c;
        Intrinsics.checkNotNullExpressionValue(loadingSpinnerContainer, "loadingSpinnerContainer");
        this.container = loadingSpinnerContainer;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSLoadingSpinner);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setSpinnerType(AbstractC68185j.INSTANCE.m213953a(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSLoadingSpinner_spinnerType, 0)));
        CharSequence text = typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSLoadingSpinner_loadingAnnouncement);
        if (text == null) {
            text = context.getString(C18376R.string.loading_content_description);
            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
        }
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSLoadingSpinner_loadingCompleteAnnouncement);
        if (text2 == null) {
            text2 = context.getString(C18376R.string.loading_complete_content_description);
            Intrinsics.checkNotNullExpressionValue(text2, "getString(...)");
        }
        this.accessibilityAnnouncements = new Pair<>(text, text2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
