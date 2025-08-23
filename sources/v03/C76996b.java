package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lv03/a;", "Lv03/l;", "event", "", "b", "(Lv03/a;Lv03/l;)V", "", "isFromCache", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/util/Map;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.b */
/* loaded from: classes3.dex */
public final class C76996b {
    @NotNull
    /* renamed from: a */
    public static final Map<String, String> m241364a(boolean z14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("FROM_CACHE", String.valueOf(z14));
        return linkedHashMap;
    }

    /* renamed from: b */
    public static final void m241365b(@NotNull InterfaceC76995a interfaceC76995a, @NotNull EventData event) {
        Intrinsics.checkNotNullParameter(interfaceC76995a, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        interfaceC76995a.sendEvent(event.getEventName(), event.getLinkName(), event.m241390c());
    }
}
