package ve2;

import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p497oy.LodgingSaveItem;

/* compiled from: LodgingShortlistingData.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "", "cachedShortlist", "Loy/u9;", "saveItemData", "", "b", "(Ljava/util/Set;Loy/u9;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ve2.b */
/* loaded from: classes19.dex */
public final class C77722b {
    /* renamed from: b */
    public static final boolean m243803b(Set<String> set, LodgingSaveItem lodgingSaveItem) {
        Object obj;
        if (set.isEmpty()) {
            return lodgingSaveItem.getInitialChecked();
        }
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            LodgingSaveItem.Item item = (LodgingSaveItem.Item) CollectionsKt.firstOrNull(lodgingSaveItem.m184183d());
            if (Intrinsics.m123810e(str, item != null ? item.getItemId() : null)) {
                obj = next;
                break;
            }
        }
        return obj != null;
    }
}
