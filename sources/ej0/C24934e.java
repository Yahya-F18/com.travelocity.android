package ej0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: ConfigCollector.java */
/* renamed from: ej0.e */
/* loaded from: classes17.dex */
public class C24934e {

    /* renamed from: b */
    public static final C24934e f89643b = new C24934e();

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater<C24934e, Map> f89644c = AtomicReferenceFieldUpdater.newUpdater(C24934e.class, Map.class, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);

    /* renamed from: a */
    public volatile Map<String, C24937h> f89645a = new ConcurrentHashMap();

    /* renamed from: a */
    public static C24934e m74052a() {
        return f89643b;
    }

    /* renamed from: b */
    public void m74053b(String str, Object obj, EnumC24936g enumC24936g) {
        this.f89645a.put(str, new C24937h(str, obj, enumC24936g));
    }
}
