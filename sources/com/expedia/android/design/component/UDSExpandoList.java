package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.AbstractC18527l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSExpandoList.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSExpandoList;", "Lcom/expedia/android/design/component/UDSExpandoBase;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initValues", "", "inflate", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSExpandoList extends UDSExpandoBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSExpandoList(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void inflate() {
        getViewInflaterSource().inflate(C9671R.layout.uds_expando_list, this);
    }

    @Override // com.expedia.android.design.component.UDSExpandoBase
    public void initValues() {
        setExpanded(false);
        setTextAppearanceId(C9671R.style.UDSExpando_ListTextAppearance);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTextTypeFace(new AbstractC18527l.a(context));
        setTextCrossFadeAnimationDuration(200L);
        setExpandAnimationDuration(200L);
        setCollapseAnimationDuration(200L);
        setExpandedRotationDegree(-180.0f);
        setCollapsedRotationDegree(0.0f);
        setExpandedContentHeight(-10);
        setCollapsedContentHeight(0);
    }
}
