package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.RangeSelection;
import ar2.RangeTextSelection;
import ar2.ResetFilterByIdSelection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.RangeValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeTextCharacteristics;
import p813zj.ShoppingRangeTextFilterOption;

/* compiled from: ShoppingRangeTextInputFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aA\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/o6;", "Lar2/b;", "action", "", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", "d", "(Lzj/o6;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "option", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/o6;)Lzj/o6;", "Lar2/g;", "newSelection", "b", "(Ljava/util/List;Lar2/g;)Ljava/util/List;", "selection", "e", "(Lzj/o6;Lar2/g;)Lzj/o6;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/o6;Lar2/g;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.n */
/* loaded from: classes2.dex */
public final class C20552n {
    @NotNull
    /* renamed from: a */
    public static final ShoppingRangeTextFilterOption m60009a(@NotNull ShoppingRangeTextFilterOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        return ShoppingRangeTextFilterOption.m275808b(option, null, null, ShoppingRangeTextFilterOption.Selected.m275827b(option.getSelected(), null, RangeValue.m101689d(option.getSelected().getRangeValue(), null, option.getCharacteristics().getShoppingRangeTextCharacteristics().getMin(), option.getCharacteristics().getShoppingRangeTextCharacteristics().getMax(), 1, null), 1, null), null, null, null, null, null, 251, null);
    }

    /* renamed from: b */
    public static final List<AbstractC5120c> m60010b(List<? extends AbstractC5120c> list, RangeTextSelection rangeTextSelection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (!(abstractC5120c instanceof RangeTextSelection) || !Intrinsics.m123810e(((RangeTextSelection) abstractC5120c).getOption().getSelected().getRangeValue().getId(), rangeTextSelection.getOption().getSelected().getRangeValue().getId())) {
                arrayList.add(obj);
            }
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        RangeValue rangeValue = rangeTextSelection.getOption().getSelected().getRangeValue();
        ShoppingRangeTextCharacteristics shoppingRangeTextCharacteristics = rangeTextSelection.getOption().getCharacteristics().getShoppingRangeTextCharacteristics();
        if (rangeValue.m101694f() == shoppingRangeTextCharacteristics.getMax() && rangeValue.m101695g() == shoppingRangeTextCharacteristics.getMin()) {
            return listT1;
        }
        listT1.add(rangeTextSelection);
        return listT1;
    }

    /* renamed from: c */
    public static final boolean m60011c(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, RangeTextSelection rangeTextSelection) {
        return Intrinsics.m123810e(shoppingRangeTextFilterOption.getSelected().getRangeValue().getId(), rangeTextSelection.getOption().getSelected().getRangeValue().getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [T, java.util.List] */
    @NotNull
    /* renamed from: d */
    public static final Pair<ShoppingRangeTextFilterOption, List<AbstractC5120c>> m60012d(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = prevSelections;
        if (shoppingRangeTextFilterOption != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                shoppingRangeTextFilterOption = m60009a(shoppingRangeTextFilterOption);
                objectRef.f160328d = C41063f.m123527n();
            } else if (selection instanceof RangeTextSelection) {
                RangeTextSelection rangeTextSelection = (RangeTextSelection) selection;
                if (!m60011c(shoppingRangeTextFilterOption, rangeTextSelection)) {
                    return new Pair<>(shoppingRangeTextFilterOption, prevSelections);
                }
                shoppingRangeTextFilterOption = m60013e(shoppingRangeTextFilterOption, rangeTextSelection);
                objectRef.f160328d = m60010b(prevSelections, rangeTextSelection);
            } else {
                if (!(selection instanceof ResetFilterByIdSelection)) {
                    return new Pair<>(shoppingRangeTextFilterOption, prevSelections);
                }
                ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
                if (Intrinsics.m123810e(shoppingRangeTextFilterOption.getId(), resetFilterByIdSelection.getId())) {
                    shoppingRangeTextFilterOption = m60009a(shoppingRangeTextFilterOption);
                }
                ?? arrayList = new ArrayList();
                for (Object obj : prevSelections) {
                    AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
                    if (!(abstractC5120c instanceof RangeSelection) || !Intrinsics.m123810e(((RangeSelection) abstractC5120c).getOption().getSelected().getRangeValue().getId(), resetFilterByIdSelection.getId())) {
                        arrayList.add(obj);
                    }
                }
                objectRef.f160328d = arrayList;
            }
        } else {
            shoppingRangeTextFilterOption = null;
        }
        return new Pair<>(shoppingRangeTextFilterOption, objectRef.f160328d);
    }

    /* renamed from: e */
    public static final ShoppingRangeTextFilterOption m60013e(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, RangeTextSelection rangeTextSelection) {
        return ShoppingRangeTextFilterOption.m275808b(shoppingRangeTextFilterOption, null, null, ShoppingRangeTextFilterOption.Selected.m275827b(shoppingRangeTextFilterOption.getSelected(), null, shoppingRangeTextFilterOption.getSelected().getRangeValue().m101692c(rangeTextSelection.getOption().getSelected().getRangeValue().getId(), rangeTextSelection.getOption().getSelected().getRangeValue().m101695g(), rangeTextSelection.getOption().getSelected().getRangeValue().m101694f()), 1, null), null, null, null, null, null, 251, null);
    }
}
