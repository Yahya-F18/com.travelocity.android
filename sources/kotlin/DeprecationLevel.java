package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Annotations.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/DeprecationLevel;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class DeprecationLevel {

    /* renamed from: d */
    public static final DeprecationLevel f159876d = new DeprecationLevel("WARNING", 0);

    /* renamed from: e */
    public static final DeprecationLevel f159877e = new DeprecationLevel("ERROR", 1);

    /* renamed from: f */
    public static final DeprecationLevel f159878f = new DeprecationLevel("HIDDEN", 2);

    /* renamed from: g */
    public static final /* synthetic */ DeprecationLevel[] f159879g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f159880h;

    static {
        DeprecationLevel[] deprecationLevelArrM122952a = m122952a();
        f159879g = deprecationLevelArrM122952a;
        f159880h = EnumEntriesKt.m123683a(deprecationLevelArrM122952a);
    }

    public DeprecationLevel(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ DeprecationLevel[] m122952a() {
        return new DeprecationLevel[]{f159876d, f159877e, f159878f};
    }

    public static DeprecationLevel valueOf(String str) {
        return (DeprecationLevel) Enum.valueOf(DeprecationLevel.class, str);
    }

    public static DeprecationLevel[] values() {
        return (DeprecationLevel[]) f159879g.clone();
    }
}
