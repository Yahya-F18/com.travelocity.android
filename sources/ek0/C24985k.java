package ek0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import ek0.C24985k;
import ik0.InterfaceC34841b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSSelectOptionsAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0013B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lek0/k;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lek0/k$a;", "Lik0/b;", "layoutInflater", "Lek0/k$b;", "valueSelectListener", "<init>", "(Lik0/b;Lek0/k$b;)V", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "items", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "b", "(Landroid/view/ViewGroup;I)Lek0/k$a;", "holder", "position", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lek0/k$a;I)V", "getItemCount", "()I", "d", "Lik0/b;", "e", "Lek0/k$b;", "", PhoneLaunchActivity.TAG, "Ljava/util/List;", UrlParamsAndKeys.optionsParam, "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ek0.k */
/* loaded from: classes17.dex */
public final class C24985k extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34841b layoutInflater;

    /* renamed from: e, reason: from kotlin metadata */
    public final b valueSelectListener;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<UDSSelect.Option> options;

    /* compiled from: UDSSelectOptionsAdapter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lek0/k$a;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "option", "Lek0/k$b;", "valueSelectListener", "", "b", "(Lcom/eg/android/ui/components/input/UDSSelect$b;Lek0/k$b;)V", "d", "Landroid/view/View;", "Lcom/eg/android/ui/components/TextView;", "e", "Lcom/eg/android/ui/components/TextView;", "udsSelectOptionText", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ek0.k$a */
    public static final class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final View view;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final TextView udsSelectOptionText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            View viewFindViewById = view.findViewById(C8877R.id.udsSelectOptionText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.udsSelectOptionText)");
            this.udsSelectOptionText = (TextView) viewFindViewById;
        }

        /* renamed from: c */
        public static final void m74271c(b bVar, UDSSelect.Option option, View view) {
            Intrinsics.checkNotNullParameter(option, "$option");
            if (bVar == null) {
                return;
            }
            bVar.mo35552a(option);
        }

        /* renamed from: b */
        public final void m74272b(@NotNull final UDSSelect.Option option, final b valueSelectListener) {
            Intrinsics.checkNotNullParameter(option, "option");
            this.udsSelectOptionText.setText(option.getLabel());
            this.view.setOnClickListener(new View.OnClickListener() { // from class: ek0.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C24985k.a.m74271c(valueSelectListener, option, view);
                }
            });
        }
    }

    /* compiled from: UDSSelectOptionsAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lek0/k$b;", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "selectedOption", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ek0.k$b */
    public interface b {
        /* renamed from: a */
        void mo35552a(@NotNull UDSSelect.Option selectedOption);
    }

    public C24985k(@NotNull InterfaceC34841b layoutInflater, b bVar) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.layoutInflater = layoutInflater;
        this.valueSelectListener = bVar;
        this.options = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.m74272b(this.options.get(position), this.valueSelectListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this.layoutInflater.inflate(C8877R.layout.uds_select_option_item, parent, false));
    }

    /* renamed from: c */
    public final void m74269c(@NotNull List<UDSSelect.Option> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.options.clear();
        this.options.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.options.size();
    }
}
