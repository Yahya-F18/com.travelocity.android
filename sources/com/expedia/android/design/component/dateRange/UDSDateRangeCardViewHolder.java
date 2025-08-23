package com.expedia.android.design.component.dateRange;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRangeCardViewHolder.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001b\u0010\u0012\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRangeCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;", "viewModel", "", "bind", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;)V", "setLoading", "()V", "Landroid/view/View;", "dateRangeContentContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getDateRangeContentContainer", "()Landroid/view/View;", "dateRangeContentContainer", "Lcom/eg/android/ui/components/TextView;", "dateText$delegate", "getDateText", "()Lcom/eg/android/ui/components/TextView;", "dateText", "priceText$delegate", "getPriceText", "priceText", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "skeleton$delegate", "getSkeleton", "()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "skeleton", "", "value", "isLoading", "Z", "()Z", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDateRangeCardViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSDateRangeCardViewHolder.class, "dateRangeContentContainer", "getDateRangeContentContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSDateRangeCardViewHolder.class, "dateText", "getDateText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSDateRangeCardViewHolder.class, "priceText", "getPriceText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSDateRangeCardViewHolder.class, "skeleton", "getSkeleton()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", 0))};

    /* renamed from: dateRangeContentContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateRangeContentContainer;

    /* renamed from: dateText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateText;
    private boolean isLoading;

    /* renamed from: priceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceText;

    /* renamed from: skeleton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty skeleton;

    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSDateRangeCardViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.dateRangeContentContainer = KotterKnifeKt.bindView(this, C9671R.id.date_range_content_container);
        this.dateText = KotterKnifeKt.bindView(this, C9671R.id.date_range_result_date);
        this.priceText = KotterKnifeKt.bindView(this, C9671R.id.date_range_result_price);
        this.skeleton = KotterKnifeKt.bindView(this, C9671R.id.date_range_loading_skeleton);
    }

    public final void bind(@NotNull UDSDateRangeViewHolderViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.isLoading = viewModel.isLoading();
        ViewExtensionsKt.setVisibility(getDateRangeContentContainer(), !viewModel.isLoading());
        ViewExtensionsKt.setVisibility(getSkeleton(), viewModel.isLoading());
        if (viewModel.isLoading()) {
            getSkeleton().m35563e();
            return;
        }
        getSkeleton().setData("");
        this.view.setSelected(viewModel.isSelected());
        this.itemView.setContentDescription(viewModel.getContentDesc());
        getDateText().setText(viewModel.getDateText());
        getPriceText().setText(viewModel.getPriceText());
        getDateText().setTextColor(this.view.getContext().getColor(viewModel.getDateTextColor()));
        getPriceText().setTextColor(this.view.getContext().getColor(viewModel.getPriceTextColor()));
        getPriceText().setTextAppearance(viewModel.getPriceTextFont());
    }

    @NotNull
    public final View getDateRangeContentContainer() {
        return (View) this.dateRangeContentContainer.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getDateText() {
        return (TextView) this.dateText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getPriceText() {
        return (TextView) this.priceText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final EGDSSkeleton getSkeleton() {
        return (EGDSSkeleton) this.skeleton.getValue(this, $$delegatedProperties[3]);
    }

    /* renamed from: isLoading, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final void setLoading() {
        if (this.isLoading) {
            getSkeleton().m35563e();
        }
    }
}
