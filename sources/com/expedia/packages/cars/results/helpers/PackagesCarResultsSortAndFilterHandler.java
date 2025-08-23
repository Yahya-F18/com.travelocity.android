package com.expedia.packages.cars.results.helpers;

import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.ShoppingCriteriaUpdateType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCarResultsSortAndFilterHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/cars/results/helpers/PackagesCarResultsSortAndFilterHandler;", "", "<init>", "()V", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lcom/expedia/cars/search/CarSearchResultsEvent$UpdateSelection;", "event", "updateSecondaryCriteria", "(Lmd0/ge3;Lcom/expedia/cars/search/CarSearchResultsEvent$UpdateSelection;)Lmd0/ge3;", "Lmd0/t93;", "selectedValueInput", "Lcom/expedia/cars/search/ShoppingCriteriaUpdateType;", "criteriaType", "Lma/w0;", "", "getUpdatedSelections", "(Lmd0/ge3;Lmd0/t93;Lcom/expedia/cars/search/ShoppingCriteriaUpdateType;)Lma/w0;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarResultsSortAndFilterHandler {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesCarResultsSortAndFilterHandler INSTANCE = new PackagesCarResultsSortAndFilterHandler();

    /* compiled from: PackagesCarResultsSortAndFilterHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShoppingCriteriaUpdateType.values().length];
            try {
                iArr[ShoppingCriteriaUpdateType.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShoppingCriteriaUpdateType.ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShoppingCriteriaUpdateType.UPDATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShoppingCriteriaUpdateType.ADD_WITH_UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PackagesCarResultsSortAndFilterHandler() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ma.AbstractC46506w0<java.util.List<md0.SelectedValueInput>> getUpdatedSelections(@org.jetbrains.annotations.NotNull md0.ShoppingSearchCriteriaInput r5, @org.jetbrains.annotations.NotNull md0.SelectedValueInput r6, @org.jetbrains.annotations.NotNull com.expedia.cars.search.ShoppingCriteriaUpdateType r7) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.cars.results.helpers.PackagesCarResultsSortAndFilterHandler.getUpdatedSelections(md0.ge3, md0.t93, com.expedia.cars.search.ShoppingCriteriaUpdateType):ma.w0");
    }

    @NotNull
    public final ShoppingSearchCriteriaInput updateSecondaryCriteria(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull CarSearchResultsEvent.UpdateSelection event) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        AbstractC46506w0 abstractC46506w0M146517a;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        Intrinsics.checkNotNullParameter(event, "event");
        List<BooleanValueInput> listM146515a = shoppingSearchCriteriaInput.m150478c().m146515a();
        SelectedValueInput selection = event.getSelection();
        if (selection == null || (abstractC46506w0M150482g = INSTANCE.getUpdatedSelections(shoppingSearchCriteriaInput, selection, event.getCriteriaType())) == null) {
            abstractC46506w0M150482g = shoppingSearchCriteriaInput.m150482g();
        }
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0 = abstractC46506w0M150482g;
        if (event.getBoolean() != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            if (listM146515a != null) {
                List<BooleanValueInput> list = listM146515a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (BooleanValueInput booleanValueInput : list) {
                    String id4 = booleanValueInput.getId();
                    BooleanValueInput booleanValueInput2 = event.getBoolean();
                    Intrinsics.m123812g(booleanValueInput2);
                    if (Intrinsics.m123810e(id4, booleanValueInput2.getId())) {
                        booleanValueInput = event.getBoolean();
                        Intrinsics.m123812g(booleanValueInput);
                    }
                    arrayList.add(booleanValueInput);
                }
            } else {
                arrayList = null;
            }
            abstractC46506w0M146517a = companion.m146519c(arrayList);
        } else {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, abstractC46506w0M146517a, null, null, null, abstractC46506w0, 14, null);
    }
}
