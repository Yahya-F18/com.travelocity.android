package zm2;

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
import org.jetbrains.annotations.NotNull;
import p686vz.RelevantContentQuery;

/* compiled from: RelevantContentData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lvz/a$e;", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvz/a$e;)Lge/j1;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zm2.a */
/* loaded from: classes2.dex */
public final class C88006a {
    @NotNull
    /* renamed from: a */
    public static final EgdsBulletedList m276769a(@NotNull RelevantContentQuery.List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<RelevantContentQuery.ListItem> listM246889a = list.m246889a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM246889a, 10));
        Iterator<T> it = listM246889a.iterator();
        while (it.hasNext()) {
            arrayList.add(new EgdsBulletedList.ListItem("", new EgdsTextStandardListItem(((RelevantContentQuery.ListItem) it.next()).getText(), "", null, null)));
        }
        return new EgdsBulletedList(null, qq0.f198549h, arrayList, "");
    }
}
