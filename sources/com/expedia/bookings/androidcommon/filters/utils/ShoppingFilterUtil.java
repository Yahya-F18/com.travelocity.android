package com.expedia.bookings.androidcommon.filters.utils;

import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import ie.RangeValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingDropdownField;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingMultiSelectionStackedTileField;
import p813zj.ShoppingMultiSelectionTileField;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectionField;
import p813zj.ShoppingSortAndFilterField;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;

/* compiled from: ShoppingFilterUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/utils/ShoppingFilterUtil;", "", "<init>", "()V", "", "Lzj/da;", "fields", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingSortAndFilterValue;", "getAppliedOptions", "(Ljava/util/List;)Ljava/util/List;", "Lzj/g7;", "toShoppingSortAndFilterValue", "(Lzj/g7;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingSortAndFilterValue;", "newOptionsApplied", "previousOptionsApplied", "", "areNewSortAndFiltersApplied", "(Ljava/util/List;Ljava/util/List;)Z", "Lzj/e6$e;", "Lzj/cb;", "areNewRangeFiltersApplied", "(Lzj/e6$e;Lzj/cb;)Z", "data", "getAppliedSortAndFiltersFromResponse", "(Lzj/cb;)Ljava/util/List;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ShoppingFilterUtil {
    public static final int $stable = 0;

    @NotNull
    public static final ShoppingFilterUtil INSTANCE = new ShoppingFilterUtil();

    private ShoppingFilterUtil() {
    }

    private final List<ShoppingSortAndFilterValue> getAppliedOptions(List<ShoppingSortAndFilterField> fields) {
        if (fields == null) {
            return C41063f.m123527n();
        }
        List<ShoppingSortAndFilterField> list = fields;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ShoppingDropdownField c87873z4M275090c = ((ShoppingSortAndFilterField) it.next()).getShoppingDropdownField();
            List<ShoppingDropdownField.DropdownFilterOption> listM276413c = c87873z4M275090c != null ? c87873z4M275090c.m276413c() : null;
            if (listM276413c != null) {
                arrayList.add(listM276413c);
            }
        }
        List listM123538A = C41064g.m123538A(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = listM123538A.iterator();
        while (it4.hasNext()) {
            ShoppingSortAndFilterValue shoppingSortAndFilterValue = INSTANCE.toShoppingSortAndFilterValue(((ShoppingDropdownField.DropdownFilterOption) it4.next()).getShoppingSelectableFilterOption());
            if (shoppingSortAndFilterValue != null) {
                arrayList2.add(shoppingSortAndFilterValue);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it5 = list.iterator();
        while (it5.hasNext()) {
            ShoppingSelectionField c87580f8M275097j = ((ShoppingSortAndFilterField) it5.next()).getShoppingSelectionField();
            List<ShoppingSelectionField.Option> listM275240d = c87580f8M275097j != null ? c87580f8M275097j.m275240d() : null;
            if (listM275240d != null) {
                arrayList3.add(listM275240d);
            }
        }
        List listM123538A2 = C41064g.m123538A(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = listM123538A2.iterator();
        while (it6.hasNext()) {
            ShoppingSortAndFilterValue shoppingSortAndFilterValue2 = INSTANCE.toShoppingSortAndFilterValue(((ShoppingSelectionField.Option) it6.next()).getShoppingSelectableFilterOption());
            if (shoppingSortAndFilterValue2 != null) {
                arrayList4.add(shoppingSortAndFilterValue2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it7 = list.iterator();
        while (it7.hasNext()) {
            ShoppingMultiSelectionField c87532c5M275091d = ((ShoppingSortAndFilterField) it7.next()).getShoppingMultiSelectionField();
            List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d = c87532c5M275091d != null ? c87532c5M275091d.m275005d() : null;
            if (listM275005d != null) {
                arrayList5.add(listM275005d);
            }
        }
        List listM123538A3 = C41064g.m123538A(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        Iterator it8 = listM123538A3.iterator();
        while (it8.hasNext()) {
            ShoppingSortAndFilterValue shoppingSortAndFilterValue3 = INSTANCE.toShoppingSortAndFilterValue(((ShoppingMultiSelectionField.MultiSelectionOption) it8.next()).getShoppingSelectableFilterOption());
            if (shoppingSortAndFilterValue3 != null) {
                arrayList6.add(shoppingSortAndFilterValue3);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator<T> it9 = list.iterator();
        while (it9.hasNext()) {
            ShoppingMultiSelectionTileField c87652k5M275093f = ((ShoppingSortAndFilterField) it9.next()).getShoppingMultiSelectionTileField();
            List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> listM275563e = c87652k5M275093f != null ? c87652k5M275093f.m275563e() : null;
            if (listM275563e != null) {
                arrayList7.add(listM275563e);
            }
        }
        List listM123538A4 = C41064g.m123538A(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        Iterator it10 = listM123538A4.iterator();
        while (it10.hasNext()) {
            ShoppingSortAndFilterValue shoppingSortAndFilterValue4 = INSTANCE.toShoppingSortAndFilterValue(((ShoppingMultiSelectionTileField.TileMultiSelectionOption) it10.next()).getShoppingSelectableFilterOption());
            if (shoppingSortAndFilterValue4 != null) {
                arrayList8.add(shoppingSortAndFilterValue4);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator<T> it11 = list.iterator();
        while (it11.hasNext()) {
            ShoppingMultiSelectionStackedTileField c87592g5M275092e = ((ShoppingSortAndFilterField) it11.next()).getShoppingMultiSelectionStackedTileField();
            List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> listM275351e = c87592g5M275092e != null ? c87592g5M275092e.m275351e() : null;
            if (listM275351e != null) {
                arrayList9.add(listM275351e);
            }
        }
        List listM123538A5 = C41064g.m123538A(arrayList9);
        ArrayList arrayList10 = new ArrayList();
        Iterator it12 = listM123538A5.iterator();
        while (it12.hasNext()) {
            ShoppingSortAndFilterValue shoppingSortAndFilterValue5 = INSTANCE.toShoppingSortAndFilterValue(((ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption) it12.next()).getShoppingSelectableFilterOption());
            if (shoppingSortAndFilterValue5 != null) {
                arrayList10.add(shoppingSortAndFilterValue5);
            }
        }
        ArrayList<ShoppingTextInputField> arrayList11 = new ArrayList();
        Iterator<T> it13 = list.iterator();
        while (it13.hasNext()) {
            ShoppingTextInputField c87838wbM275099l = ((ShoppingSortAndFilterField) it13.next()).getShoppingTextInputField();
            if (c87838wbM275099l != null) {
                arrayList11.add(c87838wbM275099l);
            }
        }
        ArrayList arrayList12 = new ArrayList(C41064g.m123540y(arrayList11, 10));
        for (ShoppingTextInputField c87838wb : arrayList11) {
            String strM276282g = c87838wb.getId();
            String strM276288m = c87838wb.getSelected();
            if (strM276288m == null) {
                strM276288m = "";
            }
            arrayList12.add(new ShoppingSortAndFilterValue(strM276282g, strM276288m));
        }
        return CollectionsKt.m123319V0(CollectionsKt.m123319V0(CollectionsKt.m123319V0(CollectionsKt.m123319V0(CollectionsKt.m123319V0(arrayList2, arrayList4), arrayList6), arrayList8), arrayList10), arrayList12);
    }

    private final ShoppingSortAndFilterValue toShoppingSortAndFilterValue(ShoppingSelectableFilterOption c87594g7) {
        if (c87594g7.getSelected()) {
            return new ShoppingSortAndFilterValue(c87594g7.getShoppingSortAndFilterOptionFields().getId(), c87594g7.getValue());
        }
        return null;
    }

    public final boolean areNewRangeFiltersApplied(ShoppingRangeFilterOption.Selected newOptionsApplied, ShoppingSortAndFilters previousOptionsApplied) {
        ArrayList arrayList;
        int i14;
        ShoppingRangeFilterOption.Selected option;
        RangeValue rangeValueM275196c;
        ShoppingRangeFilterOption.Selected option2;
        RangeValue rangeValueM275196c2;
        ShoppingRangeField.Range aVarM274921c;
        if (previousOptionsApplied != null) {
            List<ShoppingSortAndFilters.FilterSection> listM275028e = previousOptionsApplied.m275028e();
            List listM123527n = null;
            if (listM275028e != null) {
                arrayList = new ArrayList();
                Iterator<T> it = listM275028e.iterator();
                while (it.hasNext()) {
                    C41068k.m123544E(arrayList, ((ShoppingSortAndFilters.FilterSection) it.next()).getShoppingSortAndFilterSection().m275883c());
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                ArrayList<ShoppingRangeFilterOption> arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    ShoppingRangeField c87518b6M275094g = ((ShoppingSortAndFilterSection.Field) it4.next()).getShoppingSortAndFilterField().getShoppingRangeField();
                    ShoppingRangeFilterOption c87563e6M274926c = (c87518b6M275094g == null || (aVarM274921c = c87518b6M275094g.getRange()) == null) ? null : aVarM274921c.getShoppingRangeFilterOption();
                    if (c87563e6M274926c != null) {
                        arrayList2.add(c87563e6M274926c);
                    }
                }
                listM123527n = new ArrayList(C41064g.m123540y(arrayList2, 10));
                i14 = Integer.MAX_VALUE;
                for (ShoppingRangeFilterOption c87563e6 : arrayList2) {
                    int iM276382d = c87563e6.getCharacteristics().getShoppingRangeCharacteristics().m276382d();
                    listM123527n.add(new ShoppingRangeFilterValue(c87563e6.getShoppingSortAndFilterOptionFields().getId(), new ShoppingRangeFilterOption.Selected("", new RangeValue(c87563e6.getSelected().getRangeValue().getId(), c87563e6.getSelected().getRangeValue().m101695g(), c87563e6.getSelected().getRangeValue().m101694f()))));
                    i14 = iM276382d;
                }
            } else {
                i14 = Integer.MAX_VALUE;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            ShoppingRangeFilterValue shoppingRangeFilterValue = (ShoppingRangeFilterValue) CollectionsKt.firstOrNull(listM123527n);
            if (newOptionsApplied == null) {
                return false;
            }
            if (shoppingRangeFilterValue != null && (option2 = shoppingRangeFilterValue.getOption()) != null && (rangeValueM275196c2 = option2.getRangeValue()) != null && newOptionsApplied.getRangeValue().m101695g() == rangeValueM275196c2.m101695g() && shoppingRangeFilterValue.getOption().getRangeValue().m101694f() == i14 && newOptionsApplied.getRangeValue().m101694f() == Integer.MAX_VALUE) {
                return false;
            }
            if (shoppingRangeFilterValue != null && (option = shoppingRangeFilterValue.getOption()) != null && (rangeValueM275196c = option.getRangeValue()) != null && newOptionsApplied.getRangeValue().m101695g() == rangeValueM275196c.m101695g() && newOptionsApplied.getRangeValue().m101694f() == shoppingRangeFilterValue.getOption().getRangeValue().m101694f()) {
                return false;
            }
        }
        return true;
    }

    public final boolean areNewSortAndFiltersApplied(@NotNull List<ShoppingSortAndFilterValue> newOptionsApplied, @NotNull List<ShoppingSortAndFilterValue> previousOptionsApplied) {
        Intrinsics.checkNotNullParameter(newOptionsApplied, "newOptionsApplied");
        Intrinsics.checkNotNullParameter(previousOptionsApplied, "previousOptionsApplied");
        if (newOptionsApplied.size() != previousOptionsApplied.size()) {
            return true;
        }
        List<ShoppingSortAndFilterValue> list = newOptionsApplied;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!previousOptionsApplied.contains((ShoppingSortAndFilterValue) it.next())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<ShoppingSortAndFilterValue> getAppliedSortAndFiltersFromResponse(ShoppingSortAndFilters data) {
        ArrayList arrayList;
        if (data == null) {
            return C41063f.m123527n();
        }
        List<ShoppingSortAndFilters.FilterSection> listM275028e = data.m275028e();
        ArrayList arrayList2 = null;
        if (listM275028e != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = listM275028e.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList3, ((ShoppingSortAndFilters.FilterSection) it.next()).getShoppingSortAndFilterSection().m275883c());
            }
            arrayList = new ArrayList(C41064g.m123540y(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ShoppingSortAndFilterSection.Field) it4.next()).getShoppingSortAndFilterField());
            }
        } else {
            arrayList = null;
        }
        List<ShoppingSortAndFilters.SortSection> listM275032i = data.m275032i();
        if (listM275032i != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it5 = listM275032i.iterator();
            while (it5.hasNext()) {
                C41068k.m123544E(arrayList4, ((ShoppingSortAndFilters.SortSection) it5.next()).getShoppingSortAndFilterSection().m275883c());
            }
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(arrayList4, 10));
            Iterator it6 = arrayList4.iterator();
            while (it6.hasNext()) {
                arrayList5.add(((ShoppingSortAndFilterSection.Field) it6.next()).getShoppingSortAndFilterField());
            }
            arrayList2 = arrayList5;
        }
        return CollectionsKt.m123319V0(getAppliedOptions(arrayList), getAppliedOptions(arrayList2));
    }
}
