package com.expedia.cars.data.details;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import tl.CarPhrase;

/* compiled from: DataExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/data/details/Icon;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "toIcon", "(Lcom/expedia/cars/data/details/Icon;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "", "Lrl/f$p;", "Lcom/expedia/cars/data/details/CarPhrase;", "toCarPhrase", "(Ljava/util/List;)Ljava/util/List;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DataExtensionsKt {
    @NotNull
    public static final List<CarPhrase> toCarPhrase(@NotNull List<C65668f.LoyaltyInfo> list) {
        String text;
        tl.CarActionableItem carActionableItem;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<C65668f.LoyaltyInfo> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (C65668f.LoyaltyInfo loyaltyInfo : list2) {
            CarPhrase.OnCarActionableItem onCarActionableItem = loyaltyInfo.getCarPhrase().getOnCarActionableItem();
            CarPhraseText carPhraseText = null;
            CarActionableItem carActionableItem2 = (onCarActionableItem == null || (carActionableItem = onCarActionableItem.getCarActionableItem()) == null) ? null : CarDetailMapperKt.toCarActionableItem(carActionableItem);
            CarPhrase.OnCarPhraseText onCarPhraseText = loyaltyInfo.getCarPhrase().getOnCarPhraseText();
            if (onCarPhraseText != null && (text = onCarPhraseText.getText()) != null) {
                carPhraseText = new CarPhraseText(text);
            }
            arrayList.add(new CarPhrase(carActionableItem2, carPhraseText));
        }
        return arrayList;
    }

    @NotNull
    public static final com.bex.graphqlmodels.egds.fragment.Icon toIcon(@NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        return new com.bex.graphqlmodels.egds.fragment.Icon(icon.getId(), icon.getDescription(), null, icon.getToken(), null, null, null);
    }
}
