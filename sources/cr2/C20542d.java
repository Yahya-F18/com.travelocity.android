package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.C5121d;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import ar2.ResetFilterByIdSelection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import p813zj.ShoppingMultiSelectionStackedTileField;
import p813zj.ShoppingSelectableFilterOption;

/* compiled from: ShoppingMultiSelectionStackedTileExtension.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aK\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\f\u001a#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\u00020\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "Lzj/g5$b;", "Lar2/b;", "action", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", "e", "(Ljava/util/List;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "Lar2/e;", "newSelection", "b", "(Ljava/util/List;Lar2/e;)Ljava/util/List;", UrlParamsAndKeys.optionsParam, "selection", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lzj/g7;", "option", "selectedOption", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/g7;Lzj/g7;)Z", "d", "(Ljava/util/List;Lar2/e;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.d */
/* loaded from: classes2.dex */
public final class C20542d {
    /* renamed from: a */
    public static final List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> m59962a(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list) {
        ArrayList arrayList = new ArrayList();
        for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption : list) {
            arrayList.add(ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption.m275355b(tileMultiSelectionOption, null, ShoppingSelectableFilterOption.m275361b(tileMultiSelectionOption.getShoppingSelectableFilterOption(), null, null, null, null, tileMultiSelectionOption.getShoppingSelectableFilterOption().getDefault(), false, false, null, null, null, null, null, 4079, null), 1, null));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List<AbstractC5120c> m59963b(List<? extends AbstractC5120c> list, OptionSelection optionSelection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (!(abstractC5120c instanceof OptionSelection) || !m59964c(((OptionSelection) abstractC5120c).getOption(), optionSelection.getOption())) {
                arrayList.add(obj);
            }
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        if (optionSelection.getOption().getSelected()) {
            listT1.add(optionSelection);
        }
        return listT1;
    }

    /* renamed from: c */
    public static final boolean m59964c(ShoppingSelectableFilterOption shoppingSelectableFilterOption, ShoppingSelectableFilterOption shoppingSelectableFilterOption2) {
        return Intrinsics.m123810e(shoppingSelectableFilterOption.getValue(), shoppingSelectableFilterOption2.getValue()) && Intrinsics.m123810e(shoppingSelectableFilterOption.getShoppingSortAndFilterOptionFields().getId(), shoppingSelectableFilterOption2.getShoppingSortAndFilterOptionFields().getId());
    }

    /* renamed from: d */
    public static final boolean m59965d(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list, OptionSelection optionSelection) {
        List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption) it.next()).getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), optionSelection.getOption().getShoppingSortAndFilterOptionFields().getId())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static final Pair<List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption>, List<AbstractC5120c>> m59966e(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        List<? extends AbstractC5120c> listM24123a;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                arrayList.addAll(m59962a(list));
                listM24123a = C41063f.m123527n();
            } else if (selection instanceof OptionSelection) {
                OptionSelection optionSelection = (OptionSelection) selection;
                if (!m59965d(list, optionSelection)) {
                    return new Pair<>(list, prevSelections);
                }
                arrayList.addAll(m59967f(list, optionSelection));
                listM24123a = m59963b(prevSelections, optionSelection);
            } else {
                if (!(selection instanceof ResetFilterByIdSelection)) {
                    return new Pair<>(list, prevSelections);
                }
                List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption : list2) {
                        ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
                        if (Intrinsics.m123810e(tileMultiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), resetFilterByIdSelection.getId()) || Intrinsics.m123810e(tileMultiSelectionOption.getShoppingSelectableFilterOption().getValue(), resetFilterByIdSelection.getId())) {
                            ResetFilterByIdSelection resetFilterByIdSelection2 = (ResetFilterByIdSelection) selection;
                            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                            for (Object objM275355b : list2) {
                                ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption2 = (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption) objM275355b;
                                ShoppingSelectableFilterOption shoppingSelectableFilterOption = tileMultiSelectionOption2.getShoppingSelectableFilterOption();
                                if (Intrinsics.m123810e(shoppingSelectableFilterOption.getShoppingSortAndFilterOptionFields().getId(), resetFilterByIdSelection2.getId()) || Intrinsics.m123810e(shoppingSelectableFilterOption.getValue(), resetFilterByIdSelection2.getId())) {
                                    objM275355b = ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption.m275355b(tileMultiSelectionOption2, null, ShoppingSelectableFilterOption.m275361b(shoppingSelectableFilterOption, null, null, null, null, false, false, false, null, null, null, null, null, 4079, null), 1, null);
                                }
                                arrayList2.add(objM275355b);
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

    /* renamed from: f */
    public static final List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> m59967f(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list, OptionSelection optionSelection) {
        List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOptionM275355b : list2) {
            if (m59964c(tileMultiSelectionOptionM275355b.getShoppingSelectableFilterOption(), optionSelection.getOption())) {
                tileMultiSelectionOptionM275355b = ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption.m275355b(tileMultiSelectionOptionM275355b, null, ShoppingSelectableFilterOption.m275361b(tileMultiSelectionOptionM275355b.getShoppingSelectableFilterOption(), null, null, null, null, optionSelection.getOption().getSelected(), false, false, null, null, null, null, null, 4079, null), 1, null);
            }
            arrayList.add(tileMultiSelectionOptionM275355b);
        }
        return arrayList;
    }
}
