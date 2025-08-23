package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.AbstractC18527l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSExpandoPeek.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSExpandoPeek;", "Lcom/expedia/android/design/component/UDSExpandoBase;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "xmlCollapsedHeight", "", "value", "updatedCollapsedHeight", "getUpdatedCollapsedHeight", "()I", "setUpdatedCollapsedHeight", "(I)V", "initAttrs", "", "initValues", "inflate", "completeViewCreation", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSExpandoPeek extends UDSExpandoBase {
    private int xmlCollapsedHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSExpandoPeek(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    public final void completeViewCreation() {
        onFinishInflate();
        onAttachedToWindow();
    }

    public final int getUpdatedCollapsedHeight() {
        return getCollapsedContentHeight();
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void inflate() {
        getViewInflaterSource().inflate(C9671R.layout.uds_expando_peek, this);
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void initAttrs(@NotNull Context context, @NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.initAttrs(context, attrs);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C9671R.styleable.UDSExpandoPeek);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.xmlCollapsedHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C9671R.styleable.UDSExpandoPeek_collapsedHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void initValues() {
        setExpanded(false);
        setTextAppearanceId(C9671R.style.UDSExpando_PeekTextAppearance);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTextTypeFace(new AbstractC18527l.d(context));
        setTextCrossFadeAnimationDuration(200L);
        setExpandAnimationDuration(200L);
        setCollapseAnimationDuration(200L);
        setExpandedContentHeight(-10);
        setCollapsedContentHeight(this.xmlCollapsedHeight);
    }

    public final void setUpdatedCollapsedHeight(int i14) {
        updateCollapsedContentViewHeight(i14);
    }
}
