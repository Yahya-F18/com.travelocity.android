package b72;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoriesSliderConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lb72/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b72.a */
/* loaded from: classes19.dex */
public final class EnumC6126a {

    /* renamed from: d */
    public static final EnumC6126a f32067d = new EnumC6126a("SWIPE", 0);

    /* renamed from: e */
    public static final EnumC6126a f32068e = new EnumC6126a("TAP", 1);

    /* renamed from: f */
    public static final EnumC6126a f32069f = new EnumC6126a("NOTHING", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC6126a[] f32070g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f32071h;

    static {
        EnumC6126a[] enumC6126aArrM27197a = m27197a();
        f32070g = enumC6126aArrM27197a;
        f32071h = EnumEntriesKt.m123683a(enumC6126aArrM27197a);
    }

    public EnumC6126a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6126a[] m27197a() {
        return new EnumC6126a[]{f32067d, f32068e, f32069f};
    }

    public static EnumC6126a valueOf(String str) {
        return (EnumC6126a) Enum.valueOf(EnumC6126a.class, str);
    }

    public static EnumC6126a[] values() {
        return (EnumC6126a[]) f32070g.clone();
    }
}
