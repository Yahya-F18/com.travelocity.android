package ef2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;

/* compiled from: TotalPriceBottomSheetTnlFields.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Liv/b$r0;", "Lef2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lef2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ef2.b */
/* loaded from: classes19.dex */
public final class C24682b {
    /* renamed from: a */
    public static final TotalPriceBottomSheetTnlFields m72991a(@NotNull List<PropertySearchQuery.TnlField> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<PropertySearchQuery.TnlField> arrayList = new ArrayList();
        for (Object obj : list) {
            if (C41405k.m130413P(((PropertySearchQuery.TnlField) obj).getOnGraphQLPair().getKey(), "USFTC_SRP_BOTTOM_SHEET", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
        for (PropertySearchQuery.TnlField tnlField : arrayList) {
            Pair pairM122991a = TuplesKt.m122991a(tnlField.getOnGraphQLPair().getKey(), tnlField.getOnGraphQLPair().getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return new TotalPriceBottomSheetTnlFields((String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_HERO_IMAGE", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_HEADER", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_SUBTEXT", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_URL", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_URL_DARK", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_PRIMARY_BUTTON_LABEL", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_LEARN_MORE_BUTTON_LABEL", null), (String) linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_LEARN_MORE_HEADER", null), new Triple(linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_LEARN_MORE_BULLET_1", null), linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_LEARN_MORE_BULLET_2", null), linkedHashMap.getOrDefault("USFTC_SRP_BOTTOM_SHEET_LEARN_MORE_BULLET_3", null)));
    }
}
