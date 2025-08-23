package kotlin.collections;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapWithDefault.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u001a3\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"K", "V", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
/* renamed from: kotlin.collections.r */
/* loaded from: classes11.dex */
public class C41075r {
    @PublishedApi
    @JvmName
    /* renamed from: a */
    public static final <K, V> V m123579a(@NotNull Map<K, ? extends V> map, K k14) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map instanceof InterfaceC41074q) {
            return (V) ((InterfaceC41074q) map).m123578l(k14);
        }
        V v14 = map.get(k14);
        if (v14 != null || map.containsKey(k14)) {
            return v14;
        }
        throw new NoSuchElementException("Key " + k14 + " is missing in the map.");
    }
}
