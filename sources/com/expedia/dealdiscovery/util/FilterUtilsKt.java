package com.expedia.dealdiscovery.util;

import cu3.C20691b;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;

/* compiled from: FilterUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lmd0/ge3;", "criteria", "", "absentSafeEqual", "(Lmd0/ge3;Lmd0/ge3;)Z", "sortSelections", "(Lmd0/ge3;)Lmd0/ge3;", "deal-discovery_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FilterUtilsKt {
    public static final boolean absentSafeEqual(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2) {
        List<SelectedValueInput> listM123527n;
        List<SelectedValueInput> listM123527n2;
        List<RangeValueInput> listM123527n3;
        List<RangeValueInput> listM123527n4;
        List<BooleanValueInput> listM123527n5;
        List<BooleanValueInput> listM123527n6;
        List<DateValueInput> listM123527n7;
        List<DateValueInput> listM123527n8;
        List<NumberValueInput> listM123527n9;
        List<NumberValueInput> listM123527n10;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e2;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c2;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputSortSelections = sortSelections(shoppingSearchCriteriaInput);
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputSortSelections2 = sortSelections(shoppingSearchCriteriaInput2);
        if (shoppingSearchCriteriaInputSortSelections == null || (abstractC46506w0M150482g2 = shoppingSearchCriteriaInputSortSelections.m150482g()) == null || (listM123527n = abstractC46506w0M150482g2.m146515a()) == null) {
            listM123527n = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections2 == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputSortSelections2.m150482g()) == null || (listM123527n2 = abstractC46506w0M150482g.m146515a()) == null) {
            listM123527n2 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections == null || (abstractC46506w0M150481f2 = shoppingSearchCriteriaInputSortSelections.m150481f()) == null || (listM123527n3 = abstractC46506w0M150481f2.m146515a()) == null) {
            listM123527n3 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections2 == null || (abstractC46506w0M150481f = shoppingSearchCriteriaInputSortSelections2.m150481f()) == null || (listM123527n4 = abstractC46506w0M150481f.m146515a()) == null) {
            listM123527n4 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections == null || (abstractC46506w0M150478c2 = shoppingSearchCriteriaInputSortSelections.m150478c()) == null || (listM123527n5 = abstractC46506w0M150478c2.m146515a()) == null) {
            listM123527n5 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections2 == null || (abstractC46506w0M150478c = shoppingSearchCriteriaInputSortSelections2.m150478c()) == null || (listM123527n6 = abstractC46506w0M150478c.m146515a()) == null) {
            listM123527n6 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections == null || (abstractC46506w0M150480e2 = shoppingSearchCriteriaInputSortSelections.m150480e()) == null || (listM123527n7 = abstractC46506w0M150480e2.m146515a()) == null) {
            listM123527n7 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections2 == null || (abstractC46506w0M150480e = shoppingSearchCriteriaInputSortSelections2.m150480e()) == null || (listM123527n8 = abstractC46506w0M150480e.m146515a()) == null) {
            listM123527n8 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections == null || (abstractC46506w0M150479d2 = shoppingSearchCriteriaInputSortSelections.m150479d()) == null || (listM123527n9 = abstractC46506w0M150479d2.m146515a()) == null) {
            listM123527n9 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputSortSelections2 == null || (abstractC46506w0M150479d = shoppingSearchCriteriaInputSortSelections2.m150479d()) == null || (listM123527n10 = abstractC46506w0M150479d.m146515a()) == null) {
            listM123527n10 = C41063f.m123527n();
        }
        return Intrinsics.m123810e(listM123527n, listM123527n2) && Intrinsics.m123810e(listM123527n3, listM123527n4) && Intrinsics.m123810e(listM123527n5, listM123527n6) && Intrinsics.m123810e(listM123527n7, listM123527n8) && Intrinsics.m123810e(listM123527n9, listM123527n10);
    }

    private static final ShoppingSearchCriteriaInput sortSelections(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        if (shoppingSearchCriteriaInput == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<SelectedValueInput> listM146515a = shoppingSearchCriteriaInput.m150482g().m146515a();
        return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, companion.m146519c(listM146515a != null ? CollectionsKt.m123330f1(listM146515a, new Comparator() { // from class: com.expedia.dealdiscovery.util.FilterUtilsKt$sortSelections$lambda$1$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((SelectedValueInput) t15).getId(), ((SelectedValueInput) t14).getId());
            }
        }) : null), 15, null);
    }
}
