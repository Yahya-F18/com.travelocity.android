package kn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.qq0;
import n00.ProductReviewSummaryQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewSummaryData.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ln00/a$g;", "Lge/j1;", "b", "(Ln00/a$g;)Lge/j1;", "", "", "items", "Lmd0/qq0;", "textListSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lmd0/qq0;)Lge/j1;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn2.a */
/* loaded from: classes2.dex */
public final class C40932a {
    @NotNull
    /* renamed from: a */
    public static final EgdsBulletedList m122740a(@NotNull List<String> items, @NotNull qq0 textListSize) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(textListSize, "textListSize");
        List<String> list = items;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new EgdsBulletedList.ListItem("", new EgdsTextStandardListItem((String) it.next(), "", null, null)));
        }
        return new EgdsBulletedList(null, textListSize, arrayList, "");
    }

    @NotNull
    /* renamed from: b */
    public static final EgdsBulletedList m122741b(@NotNull ProductReviewSummaryQuery.List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ProductReviewSummaryQuery.ListItem> listM167713a = list.m167713a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM167713a, 10));
        Iterator<T> it = listM167713a.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductReviewSummaryQuery.ListItem) it.next()).getText());
        }
        return m122740a(arrayList, qq0.f198549h);
    }
}
