package fh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import eh0.ResourceTiming;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExternalResourceTimings.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0006\u001a/\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"", "", "", "timingsPayload", "Leh0/a;", "b", "(Ljava/util/Map;)Leh0/a;", "Lfh0/o;", "timings", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "name", "source", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/Map;)Lfh0/o;", "", "Ljava/util/List;", "ALL_TIMINGS", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh0.a */
/* loaded from: classes17.dex */
public final class C27261a {

    /* renamed from: a */
    @NotNull
    public static final List<String> f99795a = C41063f.m123530q("firstByte", "download", "ssl", "connect", "dns");

    /* renamed from: a */
    public static final ResourceTiming m80798a(Map<String, Timing> map) {
        Timing timing = map.get("firstByte");
        long startTime = timing != null ? timing.getStartTime() : 0L;
        Timing timing2 = map.get("firstByte");
        long duration = timing2 != null ? timing2.getDuration() : 0L;
        Timing timing3 = map.get("download");
        long startTime2 = timing3 != null ? timing3.getStartTime() : 0L;
        Timing timing4 = map.get("download");
        long duration2 = timing4 != null ? timing4.getDuration() : 0L;
        Timing timing5 = map.get("dns");
        long startTime3 = timing5 != null ? timing5.getStartTime() : 0L;
        Timing timing6 = map.get("dns");
        long duration3 = timing6 != null ? timing6.getDuration() : 0L;
        Timing timing7 = map.get("connect");
        long startTime4 = timing7 != null ? timing7.getStartTime() : 0L;
        Timing timing8 = map.get("connect");
        long duration4 = timing8 != null ? timing8.getDuration() : 0L;
        Timing timing9 = map.get("ssl");
        long startTime5 = timing9 != null ? timing9.getStartTime() : 0L;
        Timing timing10 = map.get("ssl");
        return new ResourceTiming(startTime3, duration3, startTime4, duration4, startTime5, timing10 != null ? timing10.getDuration() : 0L, startTime, duration, startTime2, duration2);
    }

    /* renamed from: b */
    public static final ResourceTiming m80799b(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        List<String> list = f99795a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(obj, m80800c((String) obj, map));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Timing) entry.getValue()) != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap2.isEmpty()) {
            return null;
        }
        return m80798a(linkedHashMap2);
    }

    /* renamed from: c */
    public static final Timing m80800c(String str, Map<String, ? extends Object> map) {
        Object obj = map.get(str);
        if (obj == null || !(obj instanceof Map)) {
            return null;
        }
        Map map2 = (Map) obj;
        Object obj2 = map2.get("startTime");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
        Object obj3 = map2.get(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
        Long lValueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        if (lValueOf == null || lValueOf2 == null) {
            return null;
        }
        return new Timing(lValueOf.longValue(), lValueOf2.longValue());
    }
}
