package com.expedia.p125lx.common;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSearchCriteriaMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/lx/common/ShoppingSearchCriteriaMapper;", "", "<init>", "()V", "Lmd0/ge3;", "searchCriteria", "", "Lcom/expedia/lx/common/LXFilterSelection;", "toLXFilterSelection", "(Lmd0/ge3;)Ljava/util/List;", "filterSelections", "toShoppingSearchCriteriaInput", "(Ljava/util/List;)Lmd0/ge3;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ShoppingSearchCriteriaMapper {
    public static final int $stable = 0;

    @NotNull
    public static final ShoppingSearchCriteriaMapper INSTANCE = new ShoppingSearchCriteriaMapper();

    private ShoppingSearchCriteriaMapper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShoppingSearchCriteriaInput toShoppingSearchCriteriaInput$default(ShoppingSearchCriteriaMapper shoppingSearchCriteriaMapper, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = C41063f.m123527n();
        }
        return shoppingSearchCriteriaMapper.toShoppingSearchCriteriaInput(list);
    }

    @NotNull
    public final List<LXFilterSelection> toLXFilterSelection(@NotNull ShoppingSearchCriteriaInput searchCriteria) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        List<SelectedValueInput> listM146515a = searchCriteria.m150482g().m146515a();
        if (listM146515a == null) {
            return C41063f.m123527n();
        }
        List<SelectedValueInput> list = listM146515a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (SelectedValueInput selectedValueInput : list) {
            arrayList.add(new LXFilterSelection(selectedValueInput.getId(), selectedValueInput.getValue()));
        }
        return arrayList;
    }

    @NotNull
    public final ShoppingSearchCriteriaInput toShoppingSearchCriteriaInput(List<LXFilterSelection> filterSelections) {
        ArrayList arrayList;
        if (filterSelections != null) {
            List<LXFilterSelection> list = filterSelections;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (LXFilterSelection lXFilterSelection : list) {
                arrayList.add(new SelectedValueInput(lXFilterSelection.getId(), lXFilterSelection.getValue()));
            }
        } else {
            arrayList = null;
        }
        return new ShoppingSearchCriteriaInput(null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(arrayList), 15, null);
    }
}
