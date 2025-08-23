package kotlin.time;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DurationUnitJvm.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lkotlin/time/DurationUnit;", "", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(Ljava/lang/String;ILjava/util/concurrent/TimeUnit;)V", "d", "Ljava/util/concurrent/TimeUnit;", "b", "()Ljava/util/concurrent/TimeUnit;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@WasExperimental
/* loaded from: classes11.dex */
public final class DurationUnit {

    /* renamed from: e */
    public static final DurationUnit f164531e = new DurationUnit("NANOSECONDS", 0, TimeUnit.NANOSECONDS);

    /* renamed from: f */
    public static final DurationUnit f164532f = new DurationUnit("MICROSECONDS", 1, TimeUnit.MICROSECONDS);

    /* renamed from: g */
    public static final DurationUnit f164533g = new DurationUnit("MILLISECONDS", 2, TimeUnit.MILLISECONDS);

    /* renamed from: h */
    public static final DurationUnit f164534h = new DurationUnit("SECONDS", 3, TimeUnit.SECONDS);

    /* renamed from: i */
    public static final DurationUnit f164535i = new DurationUnit("MINUTES", 4, TimeUnit.MINUTES);

    /* renamed from: j */
    public static final DurationUnit f164536j = new DurationUnit("HOURS", 5, TimeUnit.HOURS);

    /* renamed from: k */
    public static final DurationUnit f164537k = new DurationUnit("DAYS", 6, TimeUnit.DAYS);

    /* renamed from: l */
    public static final /* synthetic */ DurationUnit[] f164538l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f164539m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TimeUnit timeUnit;

    static {
        DurationUnit[] durationUnitArrM130510a = m130510a();
        f164538l = durationUnitArrM130510a;
        f164539m = EnumEntriesKt.m123683a(durationUnitArrM130510a);
    }

    public DurationUnit(String str, int i14, TimeUnit timeUnit) {
        this.timeUnit = timeUnit;
    }

    /* renamed from: a */
    public static final /* synthetic */ DurationUnit[] m130510a() {
        return new DurationUnit[]{f164531e, f164532f, f164533g, f164534h, f164535i, f164536j, f164537k};
    }

    public static DurationUnit valueOf(String str) {
        return (DurationUnit) Enum.valueOf(DurationUnit.class, str);
    }

    public static DurationUnit[] values() {
        return (DurationUnit[]) f164538l.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TimeUnit getTimeUnit() {
        return this.timeUnit;
    }
}
