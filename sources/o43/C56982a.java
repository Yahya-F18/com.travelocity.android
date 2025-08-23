package o43;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p43.EnumC59476e;
import r43.AbstractC63663c;
import r43.C63662b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: StepIndicatorWidgetAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lo43/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lo43/b;", "adapterVM", "<init>", "(Lo43/b;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onDetachedFromRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "d", "Lo43/b;", "getAdapterVM", "()Lo43/b;", "Lxs3/c;", "e", "Lxs3/c;", "disposable", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o43.a */
/* loaded from: classes3.dex */
public final class C56982a extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C56983b adapterVM;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC83962c disposable;

    /* compiled from: StepIndicatorWidgetAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o43.a$a */
    public static final class a<T> implements InterfaceC88517g {
        public a() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Unit unit) {
            C56982a.this.notifyDataSetChanged();
        }
    }

    public C56982a(@NotNull C56983b adapterVM) {
        Intrinsics.checkNotNullParameter(adapterVM, "adapterVM");
        this.adapterVM = adapterVM;
        InterfaceC83962c interfaceC83962cSubscribe = adapterVM.m177649b().subscribe(new a());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        this.disposable = interfaceC83962cSubscribe;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.adapterVM.m177648a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return this.adapterVM.m177651d(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((AbstractC63663c) holder).mo198211a(this.adapterVM.m177650c(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType != EnumC59476e.f236299d.ordinal()) {
            throw new IllegalArgumentException("ViewType not supported/recognised");
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9494R.layout.step_indicator_item, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new C63662b(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.disposable.dispose();
        this.adapterVM.m177652e();
    }
}
