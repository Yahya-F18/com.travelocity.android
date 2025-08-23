package ya3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatButtonModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lya3/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ya3.f */
/* loaded from: classes7.dex */
public final class EnumC85178f {

    /* renamed from: d */
    public static final EnumC85178f f350635d = new EnumC85178f("OUTER_CHECKED", 0);

    /* renamed from: e */
    public static final EnumC85178f f350636e = new EnumC85178f("OUTER_UNCHECKED", 1);

    /* renamed from: f */
    public static final EnumC85178f f350637f = new EnumC85178f("INNER_CHECKED", 2);

    /* renamed from: g */
    public static final EnumC85178f f350638g = new EnumC85178f("INNER_DEFAULT", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC85178f[] f350639h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f350640i;

    static {
        EnumC85178f[] enumC85178fArrM267786a = m267786a();
        f350639h = enumC85178fArrM267786a;
        f350640i = EnumEntriesKt.m123683a(enumC85178fArrM267786a);
    }

    public EnumC85178f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85178f[] m267786a() {
        return new EnumC85178f[]{f350635d, f350636e, f350637f, f350638g};
    }

    public static EnumC85178f valueOf(String str) {
        return (EnumC85178f) Enum.valueOf(EnumC85178f.class, str);
    }

    public static EnumC85178f[] values() {
        return (EnumC85178f[]) f350639h.clone();
    }
}
