package ga2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p653uu.PostPurchaseInsurtechShoppingQuery;

/* compiled from: PostPurchaseCache.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lga2/b;", "", "", "", "Luu/b$d;", "cacheMap", "<init>", "(Ljava/util/Map;)V", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luu/b$d;)V", "b", "()Luu/b$d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Ljava/util/Map;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ga2.b */
/* loaded from: classes19.dex */
public final class C29207b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, PostPurchaseInsurtechShoppingQuery.Data> cacheMap;

    public C29207b(@NotNull Map<String, PostPurchaseInsurtechShoppingQuery.Data> cacheMap) {
        Intrinsics.checkNotNullParameter(cacheMap, "cacheMap");
        this.cacheMap = cacheMap;
    }

    /* renamed from: a */
    public final boolean m86906a() {
        return this.cacheMap.get("fallback") != null;
    }

    /* renamed from: b */
    public final PostPurchaseInsurtechShoppingQuery.Data m86907b() {
        return this.cacheMap.get("fallback");
    }

    /* renamed from: c */
    public final void m86908c(@NotNull PostPurchaseInsurtechShoppingQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (m86906a()) {
            return;
        }
        this.cacheMap.put("fallback", data);
    }

    public /* synthetic */ C29207b(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
