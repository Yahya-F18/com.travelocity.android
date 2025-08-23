package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.C5121d;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import ar2.ResetFilterByIdSelection;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingDropdownField;
import p813zj.ShoppingSelectableFilterOption;

/* compiled from: ShoppingDropdownFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aK\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\f\u001a#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00122\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "Lzj/z4$a;", "Lar2/b;", "action", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", "d", "(Ljava/util/List;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "Lar2/e;", "newSelection", "b", "(Ljava/util/List;Lar2/e;)Ljava/util/List;", UrlParamsAndKeys.optionsParam, "selection", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lar2/e;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.b */
/* loaded from: classes2.dex */
public final class C20540b {
    /* renamed from: a */
    public static final List<ShoppingDropdownField.DropdownFilterOption> m59951a(List<ShoppingDropdownField.DropdownFilterOption> list) {
        List<ShoppingDropdownField.DropdownFilterOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingDropdownField.DropdownFilterOption dropdownFilterOption : list2) {
            arrayList.add(ShoppingDropdownField.DropdownFilterOption.m276416b(dropdownFilterOption, null, ShoppingSelectableFilterOption.m275361b(dropdownFilterOption.getShoppingSelectableFilterOption(), null, null, null, null, dropdownFilterOption.getShoppingSelectableFilterOption().getDefault(), false, false, null, null, null, null, null, 4079, null), 1, null));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List<AbstractC5120c> m59952b(List<? extends AbstractC5120c> list, OptionSelection optionSelection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (!(abstractC5120c instanceof OptionSelection) || !Intrinsics.m123810e(((OptionSelection) abstractC5120c).getOption().getShoppingSortAndFilterOptionFields().getId(), optionSelection.getOption().getShoppingSortAndFilterOptionFields().getId())) {
                arrayList.add(obj);
            }
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        listT1.add(optionSelection);
        return listT1;
    }

    /* renamed from: c */
    public static final boolean m59953c(List<ShoppingDropdownField.DropdownFilterOption> list, OptionSelection optionSelection) {
        List<ShoppingDropdownField.DropdownFilterOption> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((ShoppingDropdownField.DropdownFilterOption) it.next()).getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), optionSelection.getOption().getShoppingSortAndFilterOptionFields().getId())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: d */
    public static final Pair<List<ShoppingDropdownField.DropdownFilterOption>, List<AbstractC5120c>> m59954d(List<ShoppingDropdownField.DropdownFilterOption> list, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        List<? extends AbstractC5120c> listM24123a;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                arrayList.addAll(m59951a(list));
                listM24123a = C41063f.m123527n();
            } else if (selection instanceof OptionSelection) {
                OptionSelection optionSelection = (OptionSelection) selection;
                if (!m59953c(list, optionSelection)) {
                    return new Pair<>(list, prevSelections);
                }
                arrayList.addAll(m59955e(list, optionSelection));
                listM24123a = m59952b(prevSelections, optionSelection);
            } else {
                if (!(selection instanceof ResetFilterByIdSelection)) {
                    return new Pair<>(list, prevSelections);
                }
                List<ShoppingDropdownField.DropdownFilterOption> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (ShoppingDropdownField.DropdownFilterOption dropdownFilterOption : list2) {
                        ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
                        if (Intrinsics.m123810e(dropdownFilterOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), resetFilterByIdSelection.getId()) || Intrinsics.m123810e(dropdownFilterOption.getShoppingSelectableFilterOption().getValue(), resetFilterByIdSelection.getId())) {
                            ResetFilterByIdSelection resetFilterByIdSelection2 = (ResetFilterByIdSelection) selection;
                            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                            for (Object objM276416b : list2) {
                                ShoppingDropdownField.DropdownFilterOption dropdownFilterOption2 = (ShoppingDropdownField.DropdownFilterOption) objM276416b;
                                ShoppingSelectableFilterOption shoppingSelectableFilterOption = dropdownFilterOption2.getShoppingSelectableFilterOption();
                                if (Intrinsics.m123810e(shoppingSelectableFilterOption.getShoppingSortAndFilterOptionFields().getId(), resetFilterByIdSelection2.getId()) || Intrinsics.m123810e(shoppingSelectableFilterOption.getValue(), resetFilterByIdSelection2.getId())) {
                                    objM276416b = ShoppingDropdownField.DropdownFilterOption.m276416b(dropdownFilterOption2, null, ShoppingSelectableFilterOption.m275361b(shoppingSelectableFilterOption, null, null, null, null, false, false, false, null, null, null, null, null, 4079, null), 1, null);
                                }
                                arrayList2.add(objM276416b);
                            }
                            arrayList.addAll(arrayList2);
                            listM24123a = C5121d.m24123a(prevSelections, resetFilterByIdSelection2);
                        }
                    }
                }
                arrayList.addAll(list);
                listM24123a = prevSelections;
            }
        } else {
            listM24123a = prevSelections;
        }
        return new Pair<>(arrayList, listM24123a);
    }

    /* renamed from: e */
    public static final List<ShoppingDropdownField.DropdownFilterOption> m59955e(List<ShoppingDropdownField.DropdownFilterOption> list, OptionSelection optionSelection) {
        List<ShoppingDropdownField.DropdownFilterOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingDropdownField.DropdownFilterOption dropdownFilterOption : list2) {
            arrayList.add(ShoppingDropdownField.DropdownFilterOption.m276416b(dropdownFilterOption, null, ShoppingSelectableFilterOption.m275361b(dropdownFilterOption.getShoppingSelectableFilterOption(), null, null, null, null, Intrinsics.m123810e(optionSelection.getOption().getValue(), dropdownFilterOption.getShoppingSelectableFilterOption().getValue()), false, false, null, null, null, null, null, 4079, null), 1, null));
        }
        return arrayList;
    }
}
