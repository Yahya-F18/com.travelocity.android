package com.expedia.bookings.customerfirst;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.customerfirst.CustomerFirstSupportAdapter;
import com.expedia.bookings.customerfirst.model.CustomerFirstSupportModel;
import com.expedia.bookings.customerfirst.p074vm.CustomerFirstSupportViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: CustomerFirstSupportAdapter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/customerfirst/CustomerFirstSupportAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/customerfirst/CustomerFirstSupportAdapter$CustomerFirstSupportViewHolder;", "Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "customerFirstSupportViewModel", "<init>", "(Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/customerfirst/CustomerFirstSupportAdapter$CustomerFirstSupportViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/bookings/customerfirst/CustomerFirstSupportAdapter$CustomerFirstSupportViewHolder;I)V", "Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "", "Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;", "customerFirstSupportModel", "Ljava/util/List;", "CustomerFirstSupportViewHolder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CustomerFirstSupportAdapter extends RecyclerView.AbstractC4670h<CustomerFirstSupportViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private List<? extends CustomerFirstSupportModel> customerFirstSupportModel;

    @NotNull
    private final CustomerFirstSupportViewModel customerFirstSupportViewModel;

    /* compiled from: CustomerFirstSupportAdapter.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/customerfirst/CustomerFirstSupportAdapter$CustomerFirstSupportViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "viewModel", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;)V", "Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;", "customerFirstSupportModel", "", "bind", "(Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;)V", "view", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "getViewModel", "()Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "textView$delegate", "Lkotlin/Lazy;", "getTextView", "()Landroid/widget/TextView;", "textView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CustomerFirstSupportViewHolder extends RecyclerView.AbstractC4667e0 implements View.OnClickListener {
        public static final int $stable = 8;

        /* renamed from: textView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy textView;

        @NotNull
        private final CustomerFirstSupportViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerFirstSupportViewHolder(@NotNull final View itemView, @NotNull CustomerFirstSupportViewModel viewModel) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
            this.textView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.customerfirst.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CustomerFirstSupportAdapter.CustomerFirstSupportViewHolder.textView_delegate$lambda$0(itemView);
                }
            });
            itemView.setOnClickListener(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextView textView_delegate$lambda$0(View view) {
            return (TextView) view.findViewById(C9869R.id.customer_first_row_title);
        }

        public final void bind(@NotNull CustomerFirstSupportModel customerFirstSupportModel) {
            Intrinsics.checkNotNullParameter(customerFirstSupportModel, "customerFirstSupportModel");
            getTextView().setCompoundDrawablesWithIntrinsicBounds(customerFirstSupportModel.getIconResId(), 0, 0, 0);
            getTextView().setText(getTextView().getContext().getString(customerFirstSupportModel.getTitleResId()));
            getTextView().setTag(Integer.valueOf(customerFirstSupportModel.ordinal()));
            TextView textView = getTextView();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setContentDescription(customerFirstSupportModel.getCustomerSupportContDescString(context));
        }

        public final TextView getTextView() {
            return (TextView) this.textView.getValue();
        }

        @NotNull
        public final CustomerFirstSupportViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            CustomerFirstSupportModel[] customerFirstSupportModelArrValues = CustomerFirstSupportModel.values();
            Object tag = view.getTag();
            Intrinsics.m123813h(tag, "null cannot be cast to non-null type kotlin.Int");
            this.viewModel.getCustomerFirstSupportObservable().onNext(customerFirstSupportModelArrValues[((Integer) tag).intValue()]);
        }
    }

    public CustomerFirstSupportAdapter(@NotNull CustomerFirstSupportViewModel customerFirstSupportViewModel) {
        Intrinsics.checkNotNullParameter(customerFirstSupportViewModel, "customerFirstSupportViewModel");
        this.customerFirstSupportViewModel = customerFirstSupportViewModel;
        this.customerFirstSupportModel = new ArrayList();
        customerFirstSupportViewModel.getRefreshCustomerSupportSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.customerfirst.CustomerFirstSupportAdapter.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<? extends CustomerFirstSupportModel> list) {
                CustomerFirstSupportAdapter.this.customerFirstSupportModel = list;
                CustomerFirstSupportAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.customerFirstSupportModel.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull CustomerFirstSupportViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.customerFirstSupportModel.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public CustomerFirstSupportViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.customer_first_support_row, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new CustomerFirstSupportViewHolder(viewInflate, this.customerFirstSupportViewModel);
    }
}
