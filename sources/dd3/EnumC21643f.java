package dd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSkeletonAttributes.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ldd3/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: dd3.f */
/* loaded from: classes7.dex */
public final class EnumC21643f {

    /* renamed from: d */
    public static final EnumC21643f f74846d = new EnumC21643f("PRIMARY_LINE", 0);

    /* renamed from: e */
    public static final EnumC21643f f74847e = new EnumC21643f("SECONDARY_LINE", 1);

    /* renamed from: f */
    public static final EnumC21643f f74848f = new EnumC21643f("BLOCK", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC21643f[] f74849g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f74850h;

    static {
        EnumC21643f[] enumC21643fArrM63569a = m63569a();
        f74849g = enumC21643fArrM63569a;
        f74850h = EnumEntriesKt.m123683a(enumC21643fArrM63569a);
    }

    public EnumC21643f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21643f[] m63569a() {
        return new EnumC21643f[]{f74846d, f74847e, f74848f};
    }

    public static EnumC21643f valueOf(String str) {
        return (EnumC21643f) Enum.valueOf(EnumC21643f.class, str);
    }

    public static EnumC21643f[] values() {
        return (EnumC21643f[]) f74849g.clone();
    }
}
