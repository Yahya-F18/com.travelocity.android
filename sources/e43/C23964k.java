package e43;

import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C7545j;
import kotlin.InterfaceC7539e0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableAdapter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Le43/k;", "Landroidx/recyclerview/widget/n;", "Le43/l0;", "Le43/q0;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "b", "(Landroid/view/ViewGroup;I)Le43/q0;", "holder", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le43/q0;I)V", "getItemViewType", "(I)I", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.k */
/* loaded from: classes3.dex */
public final class C23964k extends AbstractC4708n<AbstractC23967l0, AbstractC23977q0> {
    public C23964k() {
        super(C23976q.f84220a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull AbstractC23977q0 holder, int position) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = (AbstractC23967l0) getItem(position);
        if (holder instanceof C23959h0) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.egcomponents.pricetable.PriceTableLineItemRow");
            ((C23959h0) holder).m70448m((InterfaceC23990x) obj);
        } else if (!(holder instanceof C23993y0)) {
            if (!(holder instanceof C23963j0)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        } else {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.egcomponents.utils.TextItem");
            ((C23993y0) holder).m70493a((InterfaceC7539e0) obj);
        }
        C7545j.m31530b(Unit.f159932a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC23977q0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C23946b.f84141a.mo70418a(parent, C23975p0.f84217a.m70474a(viewType));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return getItem(position).getId();
    }
}
