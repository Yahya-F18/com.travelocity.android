package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.AbstractC18527l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSExpandoCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSExpandoCard;", "Lcom/expedia/android/design/component/UDSExpandoBase;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "", "updatedExpandedHeight", "getUpdatedExpandedHeight", "()I", "setUpdatedExpandedHeight", "(I)V", "setExpandText", "", "expandText", "", "setCollapseText", "collapseText", "initValues", "inflate", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSExpandoCard extends UDSExpandoBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSExpandoCard(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    public final int getUpdatedExpandedHeight() {
        return getExpandedContentHeight();
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void inflate() {
        getViewInflaterSource().inflate(C9671R.layout.uds_expando_card, this);
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void initValues() {
        setTextAppearanceId(C9671R.style.UDSExpando_CardTextAppearance);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTextTypeFace(new AbstractC18527l.c(context));
        setExpandedRotationDegree(-180.0f);
        setExpandedContentHeight(-10);
    }

    public final void setCollapseText(@NotNull String collapseText) {
        Intrinsics.checkNotNullParameter(collapseText, "collapseText");
        setCollapsedText(collapseText);
        getTextSwitcher().setCurrentText(collapseText);
        setContentDescriptionAndFocusForTextSwitcher(collapseText, false);
    }

    public final void setExpandText(@NotNull String expandText) {
        Intrinsics.checkNotNullParameter(expandText, "expandText");
        setExpandedText(expandText);
        getTextSwitcher().setCurrentText(expandText);
        setContentDescriptionAndFocusForTextSwitcher(expandText, true);
    }

    public final void setUpdatedExpandedHeight(int i14) {
        updateExpandedContentViewHeight(i14);
    }
}
