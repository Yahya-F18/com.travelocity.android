package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSFlexPillList.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSFlexPillList;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "flexPillList", "Lcom/expedia/android/design/component/UDSFlexPillRecycler;", "getFlexPillList", "()Lcom/expedia/android/design/component/UDSFlexPillRecycler;", "flexPillList$delegate", "Lkotlin/properties/ReadOnlyProperty;", "setListAdapter", "", "adapter", "Lcom/expedia/android/design/component/UDSFlexPillAdapter;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSFlexPillList extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSFlexPillList.class, "flexPillList", "getFlexPillList()Lcom/expedia/android/design/component/UDSFlexPillRecycler;", 0))};

    /* renamed from: flexPillList$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flexPillList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSFlexPillList(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.flexPillList = KotterKnifeKt.bindView(this, C9671R.id.flex_pill_list);
        View.inflate(context, C9671R.layout.uds_flex_pill_list, this);
    }

    private final UDSFlexPillRecycler getFlexPillList() {
        return (UDSFlexPillRecycler) this.flexPillList.getValue(this, $$delegatedProperties[0]);
    }

    public final void setListAdapter(@NotNull UDSFlexPillAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        getFlexPillList().setAdapter(adapter);
    }
}
