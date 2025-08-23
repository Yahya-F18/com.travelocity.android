package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToastType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lsb3/r;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.r */
/* loaded from: classes7.dex */
public final class EnumC68193r {

    /* renamed from: d */
    public static final EnumC68193r f272842d = new EnumC68193r("TEXT_ONLY", 0);

    /* renamed from: e */
    public static final EnumC68193r f272843e = new EnumC68193r("ACTION_INLINE", 1);

    /* renamed from: f */
    public static final EnumC68193r f272844f = new EnumC68193r("ACTION_STACK", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC68193r[] f272845g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f272846h;

    static {
        EnumC68193r[] enumC68193rArrM213993a = m213993a();
        f272845g = enumC68193rArrM213993a;
        f272846h = EnumEntriesKt.m123683a(enumC68193rArrM213993a);
    }

    public EnumC68193r(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68193r[] m213993a() {
        return new EnumC68193r[]{f272842d, f272843e, f272844f};
    }

    public static EnumC68193r valueOf(String str) {
        return (EnumC68193r) Enum.valueOf(EnumC68193r.class, str);
    }

    public static EnumC68193r[] values() {
        return (EnumC68193r[]) f272845g.clone();
    }
}
