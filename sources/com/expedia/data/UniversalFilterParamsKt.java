package com.expedia.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalFilterParams.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u000b*\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0011*\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/data/UniversalFilterParams;", "", "Lcom/expedia/data/CountValue;", "counts", "Lcom/expedia/data/SelectedValue;", "additionalSelections", "Lmd0/ge3;", "toShoppingSearchCriteriaInput", "(Lcom/expedia/data/UniversalFilterParams;Ljava/util/List;Ljava/util/List;)Lmd0/ge3;", "toUniversalFilterParams", "(Lmd0/ge3;)Lcom/expedia/data/UniversalFilterParams;", "Lcom/expedia/data/DateFragment;", "Lmd0/fc0;", "toDateInput", "(Lcom/expedia/data/DateFragment;)Lmd0/fc0;", "toDateFragment", "(Lmd0/fc0;)Lcom/expedia/data/DateFragment;", "Lcom/expedia/data/RangeValue;", "Lmd0/i43;", "toRangeValueInput", "(Lcom/expedia/data/RangeValue;)Lmd0/i43;", "toRangeValue", "(Lmd0/i43;)Lcom/expedia/data/RangeValue;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UniversalFilterParamsKt {
    @NotNull
    public static final DateFragment toDateFragment(@NotNull DateInput dateInput) {
        Intrinsics.checkNotNullParameter(dateInput, "<this>");
        return new DateFragment(dateInput.getDay(), dateInput.getMonth(), dateInput.getYear());
    }

    @NotNull
    public static final DateInput toDateInput(@NotNull DateFragment dateFragment) {
        Intrinsics.checkNotNullParameter(dateFragment, "<this>");
        return new DateInput(dateFragment.getDay(), dateFragment.getMonth(), dateFragment.getYear());
    }

    @NotNull
    public static final RangeValue toRangeValue(@NotNull RangeValueInput rangeValueInput) {
        Intrinsics.checkNotNullParameter(rangeValueInput, "<this>");
        return new RangeValue(rangeValueInput.getId(), rangeValueInput.getMin(), rangeValueInput.getMax());
    }

    @NotNull
    public static final RangeValueInput toRangeValueInput(@NotNull RangeValue rangeValue) {
        Intrinsics.checkNotNullParameter(rangeValue, "<this>");
        return new RangeValueInput(rangeValue.getId(), rangeValue.getMax(), rangeValue.getMin());
    }

    @NotNull
    public static final ShoppingSearchCriteriaInput toShoppingSearchCriteriaInput(@NotNull UniversalFilterParams universalFilterParams, List<CountValue> list, @NotNull List<SelectedValue> additionalSelections) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(universalFilterParams, "<this>");
        Intrinsics.checkNotNullParameter(additionalSelections, "additionalSelections");
        List<SelectedValue> selections = universalFilterParams.getSelections();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(selections, 10));
        for (SelectedValue selectedValue : selections) {
            arrayList2.add(new SelectedValueInput(selectedValue.getId(), selectedValue.getValue()));
        }
        List<SelectedValue> list2 = additionalSelections;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list2, 10));
        for (SelectedValue selectedValue2 : list2) {
            arrayList3.add(new SelectedValueInput(selectedValue2.getId(), selectedValue2.getValue()));
        }
        List listV0 = CollectionsKt.m123319V0(arrayList2, arrayList3);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<BooleanValue> booleans = universalFilterParams.getBooleans();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(booleans, 10));
        for (BooleanValue booleanValue : booleans) {
            arrayList4.add(new BooleanValueInput(booleanValue.getId(), booleanValue.getValue()));
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList4);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        if (list != null) {
            List<CountValue> list3 = list;
            arrayList = new ArrayList(C41064g.m123540y(list3, 10));
            for (CountValue countValue : list3) {
                arrayList.add(new NumberValueInput(countValue.getId(), countValue.getValue()));
            }
        } else {
            arrayList = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        List<DateValue> dates = universalFilterParams.getDates();
        ArrayList arrayList5 = new ArrayList(C41064g.m123540y(dates, 10));
        for (DateValue dateValue : dates) {
            arrayList5.add(new DateValueInput(dateValue.getId(), toDateInput(dateValue.getDate())));
        }
        AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(arrayList5);
        AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
        List<RangeValue> ranges = universalFilterParams.getRanges();
        ArrayList arrayList6 = new ArrayList(C41064g.m123540y(ranges, 10));
        Iterator<T> it = ranges.iterator();
        while (it.hasNext()) {
            arrayList6.add(toRangeValueInput((RangeValue) it.next()));
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion4.m146519c(arrayList6), AbstractC46506w0.INSTANCE.m146519c(listV0));
    }

    public static /* synthetic */ ShoppingSearchCriteriaInput toShoppingSearchCriteriaInput$default(UniversalFilterParams universalFilterParams, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = null;
        }
        if ((i14 & 2) != 0) {
            list2 = C41063f.m123527n();
        }
        return toShoppingSearchCriteriaInput(universalFilterParams, list, list2);
    }

    @NotNull
    public static final UniversalFilterParams toUniversalFilterParams(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        List listM123527n;
        List listM123527n2;
        List listM123527n3;
        List listM123527n4;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "<this>");
        List<BooleanValueInput> listM146515a = shoppingSearchCriteriaInput.m150478c().m146515a();
        if (listM146515a != null) {
            List<BooleanValueInput> list = listM146515a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (BooleanValueInput booleanValueInput : list) {
                listM123527n.add(new BooleanValue(booleanValueInput.getId(), booleanValueInput.getValue()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List<DateValueInput> listM146515a2 = shoppingSearchCriteriaInput.m150480e().m146515a();
        if (listM146515a2 != null) {
            List<DateValueInput> list2 = listM146515a2;
            listM123527n2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (DateValueInput dateValueInput : list2) {
                listM123527n2.add(new DateValue(dateValueInput.getId(), toDateFragment(dateValueInput.getValue())));
            }
        } else {
            listM123527n2 = C41063f.m123527n();
        }
        List<RangeValueInput> listM146515a3 = shoppingSearchCriteriaInput.m150481f().m146515a();
        if (listM146515a3 != null) {
            List<RangeValueInput> list3 = listM146515a3;
            listM123527n3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                listM123527n3.add(toRangeValue((RangeValueInput) it.next()));
            }
        } else {
            listM123527n3 = C41063f.m123527n();
        }
        List<SelectedValueInput> listM146515a4 = shoppingSearchCriteriaInput.m150482g().m146515a();
        if (listM146515a4 != null) {
            List<SelectedValueInput> list4 = listM146515a4;
            listM123527n4 = new ArrayList(C41064g.m123540y(list4, 10));
            for (SelectedValueInput selectedValueInput : list4) {
                listM123527n4.add(new SelectedValue(selectedValueInput.getId(), selectedValueInput.getValue()));
            }
        } else {
            listM123527n4 = C41063f.m123527n();
        }
        return new UniversalFilterParams(listM123527n, listM123527n2, listM123527n3, listM123527n4);
    }
}
