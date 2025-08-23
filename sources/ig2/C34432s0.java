package ig2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import sy.ListingsToggle;

/* compiled from: PropertyUnitCategorizationViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lig2/s0;", "", "", "Lsy/v3$b;", "loc", "<init>", "(Ljava/util/List;)V", "", "numRooms", "", "b", "(I)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "Ljava/util/List;", "Ljava/util/Map;", "localizationMap", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.s0 */
/* loaded from: classes19.dex */
public final class C34432s0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final List<ListingsToggle.LocalizationMap> loc;

    /* renamed from: b, reason: from kotlin metadata */
    public final Map<String, String> localizationMap = m102361c();

    public C34432s0(List<ListingsToggle.LocalizationMap> list) {
        this.loc = list;
    }

    /* renamed from: a */
    public final String m102359a(int numRooms) {
        return numRooms == 1 ? "one" : numRooms == 2 ? "two" : (3 > numRooms || numRooms >= 6) ? (6 > numRooms || numRooms > Integer.MAX_VALUE) ? "untoggled" : "many" : "few";
    }

    @NotNull
    /* renamed from: b */
    public final String m102360b(int numRooms) {
        String str;
        String strM102359a = m102359a(numRooms);
        Map<String, String> map = this.localizationMap;
        if (map == null || (str = map.get(strM102359a)) == null) {
            str = "";
        }
        return C41405k.m130407J(str, "${numberOfRooms}", String.valueOf(numRooms), false, 4, null);
    }

    /* renamed from: c */
    public final Map<String, String> m102361c() {
        List<ListingsToggle.LocalizationMap> list = this.loc;
        if (list == null) {
            return null;
        }
        List<ListingsToggle.LocalizationMap> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (ListingsToggle.LocalizationMap localizationMap : list2) {
            Pair pairM122991a = TuplesKt.m122991a(localizationMap.getOnGraphQLPair().getKey(), localizationMap.getOnGraphQLPair().getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }
}
