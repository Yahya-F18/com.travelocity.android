package xw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import re.DealsShoppingSearchCriteria;

/* compiled from: DealSearchCriteriaMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lre/lr;", "Lmd0/ge3;", "b", "(Lre/lr;)Lmd0/ge3;", "Lxw1/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/lr;)Lxw1/l;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw1.i */
/* loaded from: classes18.dex */
public final class C84270i {
    @NotNull
    /* renamed from: a */
    public static final ShoppingSearchCriteria m265199a(@NotNull DealsShoppingSearchCriteria dealsShoppingSearchCriteria) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(dealsShoppingSearchCriteria, "<this>");
        List<DealsShoppingSearchCriteria.Boolean> listM201518a = dealsShoppingSearchCriteria.m201518a();
        ArrayList arrayList5 = null;
        if (listM201518a != null) {
            List<DealsShoppingSearchCriteria.Boolean> list = listM201518a;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            for (DealsShoppingSearchCriteria.Boolean r44 : list) {
                arrayList6.add(new BooleanValue(r44.getDealsBooleanValue().getId(), r44.getDealsBooleanValue().getValue()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<DealsShoppingSearchCriteria.Count> listM201519b = dealsShoppingSearchCriteria.m201519b();
        if (listM201519b != null) {
            List<DealsShoppingSearchCriteria.Count> list2 = listM201519b;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            for (DealsShoppingSearchCriteria.Count count : list2) {
                arrayList7.add(new CountValue(count.getDealsNumberValue().getId(), count.getDealsNumberValue().getValue()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<DealsShoppingSearchCriteria.Date> listM201520c = dealsShoppingSearchCriteria.m201520c();
        if (listM201520c != null) {
            List<DealsShoppingSearchCriteria.Date> list3 = listM201520c;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list3, 10));
            for (DealsShoppingSearchCriteria.Date date : list3) {
                arrayList8.add(new DateValue(date.getDealsDateValue().getId(), new DateFragment(date.getDealsDateValue().getValue().getDate().getDay(), date.getDealsDateValue().getValue().getDate().getMonth(), date.getDealsDateValue().getValue().getDate().getYear())));
            }
            arrayList3 = arrayList8;
        } else {
            arrayList3 = null;
        }
        List<DealsShoppingSearchCriteria.Range> listM201521d = dealsShoppingSearchCriteria.m201521d();
        if (listM201521d != null) {
            List<DealsShoppingSearchCriteria.Range> list4 = listM201521d;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list4, 10));
            for (DealsShoppingSearchCriteria.Range range : list4) {
                arrayList9.add(new RangeValue(range.getRangeValue().getId(), range.getRangeValue().m101695g(), range.getRangeValue().m101694f()));
            }
            arrayList4 = arrayList9;
        } else {
            arrayList4 = null;
        }
        List<DealsShoppingSearchCriteria.Selection> listM201522e = dealsShoppingSearchCriteria.m201522e();
        if (listM201522e != null) {
            List<DealsShoppingSearchCriteria.Selection> list5 = listM201522e;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            for (DealsShoppingSearchCriteria.Selection selection : list5) {
                arrayList5.add(new SelectedValue(selection.getDealsSelectedValue().getId(), selection.getDealsSelectedValue().getValue()));
            }
        }
        return new ShoppingSearchCriteria(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    @NotNull
    /* renamed from: b */
    public static final ShoppingSearchCriteriaInput m265200b(@NotNull DealsShoppingSearchCriteria dealsShoppingSearchCriteria) {
        Intrinsics.checkNotNullParameter(dealsShoppingSearchCriteria, "<this>");
        return m265199a(dealsShoppingSearchCriteria).m265206a();
    }
}
