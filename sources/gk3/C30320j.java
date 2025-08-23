package gk3;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/* compiled from: DurationUnitConverter.java */
/* renamed from: gk3.j */
/* loaded from: classes10.dex */
public class C30320j {

    /* renamed from: b */
    public static final Map<String, a> f113357b;

    /* renamed from: a */
    public final a f113358a;

    /* compiled from: DurationUnitConverter.java */
    /* renamed from: gk3.j$a */
    public static class a {

        /* renamed from: a */
        public final Function<Duration, Long> f113359a;

        /* renamed from: b */
        public final Function<Long, Duration> f113360b;

        public a(Function<Duration, Long> function, Function<Long, Duration> function2) {
            this.f113359a = function;
            this.f113360b = function2;
        }

        /* renamed from: b */
        public static Function<Long, Duration> m90575b(final TemporalUnit temporalUnit) {
            return new Function() { // from class: gk3.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Duration.of(((Long) obj).longValue(), temporalUnit);
                }
            };
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
        linkedHashMap.put(chronoUnit.name(), new a(new Function() { // from class: gk3.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toNanos());
            }
        }, a.m90575b(chronoUnit)));
        ChronoUnit chronoUnit2 = ChronoUnit.MICROS;
        linkedHashMap.put(chronoUnit2.name(), new a(new Function() { // from class: gk3.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toNanos() / 1000);
            }
        }, a.m90575b(chronoUnit2)));
        ChronoUnit chronoUnit3 = ChronoUnit.MILLIS;
        linkedHashMap.put(chronoUnit3.name(), new a(new Function() { // from class: gk3.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toMillis());
            }
        }, a.m90575b(chronoUnit3)));
        ChronoUnit chronoUnit4 = ChronoUnit.SECONDS;
        linkedHashMap.put(chronoUnit4.name(), new a(new Function() { // from class: gk3.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).getSeconds());
            }
        }, a.m90575b(chronoUnit4)));
        ChronoUnit chronoUnit5 = ChronoUnit.MINUTES;
        linkedHashMap.put(chronoUnit5.name(), new a(new Function() { // from class: gk3.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toMinutes());
            }
        }, a.m90575b(chronoUnit5)));
        ChronoUnit chronoUnit6 = ChronoUnit.HOURS;
        linkedHashMap.put(chronoUnit6.name(), new a(new Function() { // from class: gk3.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toHours());
            }
        }, a.m90575b(chronoUnit6)));
        ChronoUnit chronoUnit7 = ChronoUnit.HALF_DAYS;
        linkedHashMap.put(chronoUnit7.name(), new a(new Function() { // from class: gk3.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toHours() / 12);
            }
        }, a.m90575b(chronoUnit7)));
        ChronoUnit chronoUnit8 = ChronoUnit.DAYS;
        linkedHashMap.put(chronoUnit8.name(), new a(new Function() { // from class: gk3.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toDays());
            }
        }, a.m90575b(chronoUnit8)));
        f113357b = linkedHashMap;
    }

    public C30320j(a aVar) {
        this.f113358a = aVar;
    }

    /* renamed from: e */
    public static String m90570e() {
        return "\"" + ((String) f113357b.keySet().stream().collect(Collectors.joining("\", \""))) + "\"";
    }

    /* renamed from: f */
    public static C30320j m90571f(String str) {
        a aVar = f113357b.get(str);
        if (aVar == null) {
            return null;
        }
        return new C30320j(aVar);
    }

    /* renamed from: c */
    public long m90572c(Duration duration) {
        return this.f113358a.f113359a.apply(duration).longValue();
    }

    /* renamed from: d */
    public Duration m90573d(long j14) {
        return this.f113358a.f113360b.apply(Long.valueOf(j14));
    }
}
