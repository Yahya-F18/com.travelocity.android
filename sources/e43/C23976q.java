package e43;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.C4702h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableDiffCallback.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le43/q;", "Landroidx/recyclerview/widget/h$f;", "Le43/l0;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Le43/l0;Le43/l0;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.q */
/* loaded from: classes3.dex */
public final class C23976q extends C4702h.f<AbstractC23967l0> {

    /* renamed from: a */
    @NotNull
    public static final C23976q f84220a = new C23976q();

    @Override // androidx.recyclerview.widget.C4702h.f
    @SuppressLint({"DiffUtilEquals"})
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NotNull AbstractC23967l0 oldItem, @NotNull AbstractC23967l0 newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (oldItem instanceof PriceTableHeaderRow) {
            return Intrinsics.m123810e(((PriceTableHeaderRow) oldItem).getText(), ((PriceTableHeaderRow) newItem).getText());
        }
        if (oldItem instanceof PriceTableFooterRow) {
            return Intrinsics.m123810e(((PriceTableFooterRow) oldItem).getText(), ((PriceTableFooterRow) newItem).getText());
        }
        if ((oldItem instanceof PriceTableDefaultLineItemRow) || (oldItem instanceof PriceTableSectionHeaderRow) || (oldItem instanceof PriceTableSubsectionHeaderRow) || (oldItem instanceof C23978r) || (oldItem instanceof C23987v0)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(@NotNull AbstractC23967l0 oldItem, @NotNull AbstractC23967l0 newItem) {
        boolean zM123810e;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (oldItem.getId() != newItem.getId()) {
            return false;
        }
        if ((oldItem instanceof PriceTableDefaultLineItemRow) || (oldItem instanceof PriceTableSectionHeaderRow) || (oldItem instanceof PriceTableSubsectionHeaderRow)) {
            zM123810e = Intrinsics.m123810e(oldItem, newItem);
        } else {
            if (!(oldItem instanceof PriceTableHeaderRow) && !(oldItem instanceof C23978r) && !(oldItem instanceof C23987v0) && !(oldItem instanceof PriceTableFooterRow)) {
                throw new NoWhenBranchMatchedException();
            }
            zM123810e = true;
        }
        return zM123810e;
    }
}
