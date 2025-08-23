package fr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er1.HoursOfOperation;
import er1.PlaceOfInterest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaceOfInterestUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "", "Ler1/c;", "b", "(Ljava/util/List;)Ljava/util/List;", "Ler1/d;", "Lfr1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ler1/d;)Lfr1/a;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fr1.c */
/* loaded from: classes18.dex */
public final class C27920c {
    @NotNull
    /* renamed from: a */
    public static final EnumC27918a m83116a(@NotNull PlaceOfInterest placeOfInterest) {
        Intrinsics.checkNotNullParameter(placeOfInterest, "<this>");
        List<HoursOfOperation> listM75735e = placeOfInterest.m75735e();
        return (listM75735e == null || listM75735e.isEmpty()) ? (placeOfInterest.getRating() == null || placeOfInterest.getNumberOfRatings() == null) ? (placeOfInterest.getType() == null && placeOfInterest.getPriceLevel() == null) ? EnumC27918a.f103349d : EnumC27918a.f103350e : EnumC27918a.f103351f : EnumC27918a.f103352g;
    }

    @NotNull
    /* renamed from: b */
    public static final List<HoursOfOperation> m83117b(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{": "}, false, 0, 6, null);
            HoursOfOperation hoursOfOperation = listSplit$default.size() == 2 ? new HoursOfOperation((String) listSplit$default.get(0), (String) listSplit$default.get(1)) : null;
            if (hoursOfOperation != null) {
                arrayList.add(hoursOfOperation);
            }
        }
        return arrayList;
    }
}
