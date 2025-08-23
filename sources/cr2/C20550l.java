package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import ar2.RangeSelection;
import ar2.RangeTextSelection;
import ar2.ResetFilterByIdSelection;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingMutexField;
import p813zj.ShoppingMutexFieldOption;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingRangeTextFilterOption;
import p813zj.ShoppingRangeTextInputField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSortAndFilterField;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.SortAndFilterSignalEmitter;

/* compiled from: ShoppingMutexFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aC\u0010\b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0018\u001a\u0004\u0018\u00010\u0014*\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001c\u001a#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010\"\u001a\u00020!2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010$\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020&*\u00020\u0007H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020)*\u00020\u0007H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0003*\u00020\u0007H\u0000¢\u0006\u0004\b-\u0010.\u001a\u0019\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0003*\u00020\u0007H\u0000¢\u0006\u0004\b0\u0010.\u001a\u0013\u00101\u001a\u00020!*\u00020\u0007H\u0000¢\u0006\u0004\b1\u00102\u001a\u0013\u00104\u001a\u000203*\u00020\u0007H\u0000¢\u0006\u0004\b4\u00105\u001a\u0013\u00106\u001a\u00020!*\u00020\u0007H\u0000¢\u0006\u0004\b6\u00102\u001a\u0013\u00107\u001a\u000203*\u00020,H\u0000¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lzj/o5;", "Lar2/b;", "action", "", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", "Lzj/o5$a;", "B", "(Lzj/o5;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "Lar2/h;", "newSelection", "selectedOption", "s", "(Ljava/util/List;Lar2/h;Lzj/o5$a;)Ljava/util/List;", "option", "r", "(Lzj/o5$a;)Lzj/o5$a;", "Lar2/g;", UrlParamsAndKeys.optionsParam, "Lzj/g7;", "k", "(Lar2/g;Ljava/util/List;)Lzj/g7;", "Lar2/f;", "j", "(Lar2/f;Ljava/util/List;)Lzj/g7;", "Lar2/e;", "i", "(Ljava/util/List;Lar2/e;)Ljava/util/List;", "selection", "C", "g", "(Ljava/util/List;)Ljava/util/List;", "", "p", "(Ljava/util/List;Lar2/e;)Z", "m", "(Lzj/g7;Lzj/g7;)Z", "Lzj/r5$a;", "n", "(Lzj/o5$a;)Lzj/r5$a;", "Lzj/r5$b;", "o", "(Lzj/o5$a;)Lzj/r5$b;", "Lzj/g7$c;", "q", "(Lzj/o5$a;)Ljava/util/List;", "Lzj/mc;", "A", "h", "(Lzj/o5$a;)Z", "", "D", "(Lzj/o5$a;)Ljava/lang/String;", "l", "z", "(Lzj/g7$c;)Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.l */
/* loaded from: classes2.dex */
public final class C20550l {
    @NotNull
    /* renamed from: A */
    public static final List<SortAndFilterSignalEmitter> m59974A(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        List<ShoppingSelectableFilterOption.Emitter> listM275368h = m59992o(option).getShoppingSelectableFilterOption().m275368h();
        if (listM275368h == null) {
            return C41063f.m123527n();
        }
        List<ShoppingSelectableFilterOption.Emitter> list = listM275368h;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ShoppingSelectableFilterOption.Emitter) it.next()).getSortAndFilterSignalEmitter());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: B */
    public static final Pair<List<ShoppingMutexField.Option>, List<AbstractC5120c>> m59975B(@NotNull ShoppingMutexField shoppingMutexField, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        Object next;
        Intrinsics.checkNotNullParameter(shoppingMutexField, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        ArrayList arrayList = new ArrayList();
        List<ShoppingMutexField.Option> listM275801d = shoppingMutexField.m275801d();
        if (listM275801d == null) {
            return new Pair<>(arrayList, prevSelections);
        }
        AbstractC5120c selection = action.getSelection();
        if (selection instanceof C5118a) {
            arrayList.addAll(m59984g(listM275801d));
            return new Pair<>(arrayList, C41063f.m123527n());
        }
        if (selection instanceof RangeTextSelection) {
            ShoppingSelectableFilterOption shoppingSelectableFilterOptionM59988k = m59988k((RangeTextSelection) selection, listM275801d);
            if (shoppingSelectableFilterOptionM59988k == null) {
                return new Pair<>(listM275801d, prevSelections);
            }
            OptionSelection optionSelection = new OptionSelection(shoppingSelectableFilterOptionM59988k);
            arrayList.addAll(m59976C(listM275801d, optionSelection));
            return new Pair<>(arrayList, m59986i(prevSelections, optionSelection));
        }
        if (selection instanceof RangeSelection) {
            ShoppingSelectableFilterOption shoppingSelectableFilterOptionM59987j = m59987j((RangeSelection) selection, listM275801d);
            if (shoppingSelectableFilterOptionM59987j == null) {
                return new Pair<>(listM275801d, prevSelections);
            }
            OptionSelection optionSelection2 = new OptionSelection(shoppingSelectableFilterOptionM59987j);
            arrayList.addAll(m59976C(listM275801d, optionSelection2));
            return new Pair<>(arrayList, m59986i(prevSelections, optionSelection2));
        }
        if (selection instanceof OptionSelection) {
            OptionSelection optionSelection3 = (OptionSelection) selection;
            if (!m59993p(listM275801d, optionSelection3)) {
                return new Pair<>(listM275801d, prevSelections);
            }
            arrayList.addAll(m59976C(listM275801d, optionSelection3));
            return new Pair<>(arrayList, m59986i(prevSelections, optionSelection3));
        }
        if (!(selection instanceof ResetFilterByIdSelection)) {
            return new Pair<>(listM275801d, prevSelections);
        }
        List<ShoppingMutexField.Option> list = listM275801d;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m59989l((ShoppingMutexField.Option) next)) {
                break;
            }
        }
        ShoppingMutexField.Option option = (ShoppingMutexField.Option) next;
        ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
        if (!Intrinsics.m123810e(shoppingMutexField.getMutexId(), resetFilterByIdSelection.getId()) || option == null) {
            return new Pair<>(listM275801d, prevSelections);
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingMutexField.Option optionM59995r : list) {
            if (m59989l(optionM59995r)) {
                optionM59995r = m59995r(optionM59995r);
            }
            arrayList2.add(optionM59995r);
        }
        arrayList.addAll(arrayList2);
        return new Pair<>(arrayList, m59996s(prevSelections, resetFilterByIdSelection, option));
    }

    /* renamed from: C */
    public static final List<ShoppingMutexField.Option> m59976C(List<ShoppingMutexField.Option> list, OptionSelection optionSelection) {
        if (optionSelection.getOption().getSelected()) {
            List<ShoppingMutexField.Option> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            for (ShoppingMutexField.Option option : list2) {
                arrayList.add(ShoppingMutexField.Option.m275804b(option, null, ShoppingMutexFieldOption.m275985b(option.getShoppingMutexFieldOption(), null, ShoppingMutexFieldOption.MutexValue.m275993b(option.getShoppingMutexFieldOption().getMutexValue(), null, ShoppingSelectableFilterOption.m275361b(option.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption(), null, null, null, null, m59990m(option.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption(), optionSelection.getOption()), false, false, null, null, null, null, null, 4079, null), 1, null), 1, null), 1, null));
            }
            return arrayList;
        }
        List<ShoppingMutexField.Option> list3 = list;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
        for (ShoppingMutexField.Option optionM275804b : list3) {
            if (m59990m(optionM275804b.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption(), optionSelection.getOption())) {
                optionM275804b = ShoppingMutexField.Option.m275804b(optionM275804b, null, ShoppingMutexFieldOption.m275985b(optionM275804b.getShoppingMutexFieldOption(), null, ShoppingMutexFieldOption.MutexValue.m275993b(optionM275804b.getShoppingMutexFieldOption().getMutexValue(), null, ShoppingSelectableFilterOption.m275361b(optionM275804b.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption(), null, null, null, null, false, false, false, null, null, null, null, null, 4079, null), 1, null), 1, null), 1, null);
            }
            arrayList2.add(optionM275804b);
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: D */
    public static final String m59977D(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return m59992o(option).getShoppingSelectableFilterOption().getValue();
    }

    /* renamed from: g */
    public static final List<ShoppingMutexField.Option> m59984g(List<ShoppingMutexField.Option> list) {
        List<ShoppingMutexField.Option> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingMutexField.Option option : list2) {
            arrayList.add(ShoppingMutexField.Option.m275804b(option, null, ShoppingMutexFieldOption.m275985b(option.getShoppingMutexFieldOption(), null, ShoppingMutexFieldOption.MutexValue.m275993b(m59992o(option), null, ShoppingSelectableFilterOption.m275361b(m59992o(option).getShoppingSelectableFilterOption(), null, null, null, null, m59985h(option), false, false, null, null, null, null, null, 4079, null), 1, null), 1, null), 1, null));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final boolean m59985h(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return m59992o(option).getShoppingSelectableFilterOption().getDefault();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final List<AbstractC5120c> m59986i(List<? extends AbstractC5120c> list, OptionSelection optionSelection) {
        if (!optionSelection.getOption().getSelected()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (abstractC5120c instanceof OptionSelection) {
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = ((OptionSelection) abstractC5120c).getOption().getShoppingSortAndFilterOptionFields();
                String id4 = shoppingSortAndFilterOptionFields != null ? shoppingSortAndFilterOptionFields.getId() : null;
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields2 = optionSelection.getOption().getShoppingSortAndFilterOptionFields();
                if (Intrinsics.m123810e(id4, shoppingSortAndFilterOptionFields2 != null ? shoppingSortAndFilterOptionFields2.getId() : null)) {
                }
            }
            arrayList.add(obj);
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        listT1.add(optionSelection);
        return listT1;
    }

    /* renamed from: j */
    public static final ShoppingSelectableFilterOption m59987j(RangeSelection rangeSelection, List<ShoppingMutexField.Option> list) {
        Object next;
        ShoppingMutexFieldOption.MutexValue mutexValueM59992o;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ShoppingMutexField.Option) next).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption().getValue(), rangeSelection.getOption().getShoppingSortAndFilterOptionFields().getId())) {
                break;
            }
        }
        ShoppingMutexField.Option option = (ShoppingMutexField.Option) next;
        if (option == null || (mutexValueM59992o = m59992o(option)) == null) {
            return null;
        }
        return mutexValueM59992o.getShoppingSelectableFilterOption();
    }

    /* renamed from: k */
    public static final ShoppingSelectableFilterOption m59988k(RangeTextSelection rangeTextSelection, List<ShoppingMutexField.Option> list) {
        Object next;
        ShoppingMutexFieldOption.MutexValue mutexValueM59992o;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ShoppingMutexField.Option) next).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption().getValue(), rangeTextSelection.getOption().getId())) {
                break;
            }
        }
        ShoppingMutexField.Option option = (ShoppingMutexField.Option) next;
        if (option == null || (mutexValueM59992o = m59992o(option)) == null) {
            return null;
        }
        return mutexValueM59992o.getShoppingSelectableFilterOption();
    }

    /* renamed from: l */
    public static final boolean m59989l(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return m59992o(option).getShoppingSelectableFilterOption().getSelected();
    }

    /* renamed from: m */
    public static final boolean m59990m(@NotNull ShoppingSelectableFilterOption option, @NotNull ShoppingSelectableFilterOption selectedOption) {
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        if (!Intrinsics.m123810e(option.getValue(), selectedOption.getValue())) {
            return false;
        }
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = option.getShoppingSortAndFilterOptionFields();
        String id4 = shoppingSortAndFilterOptionFields != null ? shoppingSortAndFilterOptionFields.getId() : null;
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields2 = selectedOption.getShoppingSortAndFilterOptionFields();
        return Intrinsics.m123810e(id4, shoppingSortAndFilterOptionFields2 != null ? shoppingSortAndFilterOptionFields2.getId() : null);
    }

    @NotNull
    /* renamed from: n */
    public static final ShoppingMutexFieldOption.MutexOption m59991n(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return option.getShoppingMutexFieldOption().getMutexOption();
    }

    @NotNull
    /* renamed from: o */
    public static final ShoppingMutexFieldOption.MutexValue m59992o(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return option.getShoppingMutexFieldOption().getMutexValue();
    }

    /* renamed from: p */
    public static final boolean m59993p(List<ShoppingMutexField.Option> list, OptionSelection optionSelection) {
        if (list != null) {
            List<ShoppingMutexField.Option> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = ((ShoppingMutexField.Option) it.next()).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                String id4 = shoppingSortAndFilterOptionFields != null ? shoppingSortAndFilterOptionFields.getId() : null;
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields2 = optionSelection.getOption().getShoppingSortAndFilterOptionFields();
                if (Intrinsics.m123810e(id4, shoppingSortAndFilterOptionFields2 != null ? shoppingSortAndFilterOptionFields2.getId() : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: q */
    public static final List<ShoppingSelectableFilterOption.Receiver> m59994q(@NotNull ShoppingMutexField.Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        List<ShoppingSelectableFilterOption.Receiver> listM275369i = m59992o(option).getShoppingSelectableFilterOption().m275369i();
        return listM275369i == null ? C41063f.m123527n() : listM275369i;
    }

    /* renamed from: r */
    public static final ShoppingMutexField.Option m59995r(ShoppingMutexField.Option option) {
        ShoppingRangeField shoppingRangeField;
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange;
        ShoppingRangeTextFilterOption shoppingRangeTextFilterOption;
        ShoppingRangeTextFilterOption shoppingRangeTextFilterOptionM60009a;
        ShoppingRangeTextInputField shoppingRangeTextInputField;
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange2;
        ShoppingRangeTextInputField shoppingRangeTextInputField2;
        ShoppingRangeField.Range range;
        ShoppingRangeFilterOption shoppingRangeFilterOption;
        ShoppingRangeFilterOption shoppingRangeFilterOptionM60004a;
        ShoppingRangeField shoppingRangeField2;
        ShoppingRangeField.Range range2;
        ShoppingSortAndFilterField shoppingSortAndFilterField = m59991n(option).getShoppingSortAndFilterField();
        ShoppingRangeField shoppingRangeField3 = shoppingSortAndFilterField.getShoppingRangeField();
        if (shoppingRangeField3 == null || (range = shoppingRangeField3.getRange()) == null || (shoppingRangeFilterOption = range.getShoppingRangeFilterOption()) == null || (shoppingRangeFilterOptionM60004a = C20551m.m60004a(shoppingRangeFilterOption)) == null || (shoppingRangeField2 = shoppingSortAndFilterField.getShoppingRangeField()) == null) {
            shoppingRangeField = null;
        } else {
            ShoppingRangeField shoppingRangeField4 = shoppingSortAndFilterField.getShoppingRangeField();
            shoppingRangeField = ShoppingRangeField.m274919b(shoppingRangeField2, null, (shoppingRangeField4 == null || (range2 = shoppingRangeField4.getRange()) == null) ? null : ShoppingRangeField.Range.m274924b(range2, null, shoppingRangeFilterOptionM60004a, 1, null), null, 5, null);
        }
        ShoppingRangeTextInputField shoppingRangeTextInputField3 = shoppingSortAndFilterField.getShoppingRangeTextInputField();
        ShoppingRangeTextInputField shoppingRangeTextInputFieldM276181b = (shoppingRangeTextInputField3 == null || (shoppingTextInputRange = shoppingRangeTextInputField3.getShoppingTextInputRange()) == null || (shoppingRangeTextFilterOption = shoppingTextInputRange.getShoppingRangeTextFilterOption()) == null || (shoppingRangeTextFilterOptionM60009a = C20552n.m60009a(shoppingRangeTextFilterOption)) == null || (shoppingRangeTextInputField = shoppingSortAndFilterField.getShoppingRangeTextInputField()) == null || (shoppingTextInputRange2 = shoppingRangeTextInputField.getShoppingTextInputRange()) == null || (shoppingRangeTextInputField2 = shoppingSortAndFilterField.getShoppingRangeTextInputField()) == null) ? null : ShoppingRangeTextInputField.m276181b(shoppingRangeTextInputField2, null, null, null, null, null, null, ShoppingRangeTextInputField.ShoppingTextInputRange.m276211b(shoppingTextInputRange2, null, shoppingRangeTextFilterOptionM60009a, 1, null), null, null, null, null, null, 4031, null);
        if (shoppingRangeField == null) {
            shoppingRangeField = shoppingSortAndFilterField.getShoppingRangeField();
        }
        ShoppingRangeField shoppingRangeField5 = shoppingRangeField;
        if (shoppingRangeTextInputFieldM276181b == null) {
            shoppingRangeTextInputFieldM276181b = shoppingSortAndFilterField.getShoppingRangeTextInputField();
        }
        return ShoppingMutexField.Option.m275804b(option, null, ShoppingMutexFieldOption.m275985b(option.getShoppingMutexFieldOption(), ShoppingMutexFieldOption.MutexOption.m275989b(m59991n(option), null, ShoppingSortAndFilterField.m275088b(shoppingSortAndFilterField, null, null, null, null, shoppingRangeField5, null, null, null, null, null, shoppingRangeTextInputFieldM276181b, 1007, null), 1, null), null, 2, null), 1, null);
    }

    /* renamed from: s */
    public static final List<AbstractC5120c> m59996s(List<? extends AbstractC5120c> list, final ResetFilterByIdSelection resetFilterByIdSelection, final ShoppingMutexField.Option option) {
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange;
        ShoppingRangeTextFilterOption shoppingRangeTextFilterOption;
        ShoppingRangeField.Range range;
        ShoppingRangeFilterOption shoppingRangeFilterOption;
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(list);
        final Function1 function1 = new Function1() { // from class: cr2.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C20550l.m59997t(resetFilterByIdSelection, (AbstractC5120c) obj));
            }
        };
        listT1.removeIf(new Predicate() { // from class: cr2.g
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C20550l.m59998u(function1, obj);
            }
        });
        listT1.add(new OptionSelection(m59992o(option).getShoppingSelectableFilterOption()));
        final Function1 function12 = new Function1() { // from class: cr2.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C20550l.m59999v(option, (AbstractC5120c) obj));
            }
        };
        listT1.removeIf(new Predicate() { // from class: cr2.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C20550l.m60000w(function12, obj);
            }
        });
        final Function1 function13 = new Function1() { // from class: cr2.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C20550l.m60001x(option, (AbstractC5120c) obj));
            }
        };
        listT1.removeIf(new Predicate() { // from class: cr2.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C20550l.m60002y(function13, obj);
            }
        });
        ShoppingRangeField shoppingRangeField = m59991n(m59995r(option)).getShoppingSortAndFilterField().getShoppingRangeField();
        if (shoppingRangeField != null && (range = shoppingRangeField.getRange()) != null && (shoppingRangeFilterOption = range.getShoppingRangeFilterOption()) != null) {
            listT1.add(new RangeSelection(shoppingRangeFilterOption));
        }
        ShoppingRangeTextInputField shoppingRangeTextInputField = m59991n(m59995r(option)).getShoppingSortAndFilterField().getShoppingRangeTextInputField();
        if (shoppingRangeTextInputField != null && (shoppingTextInputRange = shoppingRangeTextInputField.getShoppingTextInputRange()) != null && (shoppingRangeTextFilterOption = shoppingTextInputRange.getShoppingRangeTextFilterOption()) != null) {
            listT1.add(new RangeTextSelection(shoppingRangeTextFilterOption));
        }
        return listT1;
    }

    /* renamed from: t */
    public static final boolean m59997t(ResetFilterByIdSelection resetFilterByIdSelection, AbstractC5120c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it instanceof OptionSelection) && Intrinsics.m123810e(((OptionSelection) it).getOption().getShoppingSortAndFilterOptionFields().getId(), resetFilterByIdSelection.getId());
    }

    /* renamed from: u */
    public static final boolean m59998u(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: v */
    public static final boolean m59999v(ShoppingMutexField.Option option, AbstractC5120c it) {
        ShoppingRangeField.Range range;
        ShoppingRangeFilterOption shoppingRangeFilterOption;
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof RangeSelection)) {
            return false;
        }
        String id4 = ((RangeSelection) it).getOption().getShoppingSortAndFilterOptionFields().getId();
        ShoppingRangeField shoppingRangeField = m59991n(option).getShoppingSortAndFilterField().getShoppingRangeField();
        return Intrinsics.m123810e(id4, (shoppingRangeField == null || (range = shoppingRangeField.getRange()) == null || (shoppingRangeFilterOption = range.getShoppingRangeFilterOption()) == null || (shoppingSortAndFilterOptionFields = shoppingRangeFilterOption.getShoppingSortAndFilterOptionFields()) == null) ? null : shoppingSortAndFilterOptionFields.getId());
    }

    /* renamed from: w */
    public static final boolean m60000w(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: x */
    public static final boolean m60001x(ShoppingMutexField.Option option, AbstractC5120c it) {
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange;
        ShoppingRangeTextFilterOption shoppingRangeTextFilterOption;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof RangeTextSelection)) {
            return false;
        }
        String id4 = ((RangeTextSelection) it).getOption().getId();
        ShoppingRangeTextInputField shoppingRangeTextInputField = m59991n(option).getShoppingSortAndFilterField().getShoppingRangeTextInputField();
        return Intrinsics.m123810e(id4, (shoppingRangeTextInputField == null || (shoppingTextInputRange = shoppingRangeTextInputField.getShoppingTextInputRange()) == null || (shoppingRangeTextFilterOption = shoppingTextInputRange.getShoppingRangeTextFilterOption()) == null) ? null : shoppingRangeTextFilterOption.getId());
    }

    /* renamed from: y */
    public static final boolean m60002y(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    /* renamed from: z */
    public static final String m60003z(@NotNull ShoppingSelectableFilterOption.Receiver receiver) {
        Intrinsics.checkNotNullParameter(receiver, "<this>");
        return receiver.getSortAndFilterSignalReceiver().getSignalId();
    }
}
