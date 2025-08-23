package le3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMapPinLabelAlignment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lle3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: le3.b */
/* loaded from: classes8.dex */
public final class EnumC43728b {

    /* renamed from: d */
    public static final EnumC43728b f175090d = new EnumC43728b("LEADING", 0);

    /* renamed from: e */
    public static final EnumC43728b f175091e = new EnumC43728b("TRAILING", 1);

    /* renamed from: f */
    public static final EnumC43728b f175092f = new EnumC43728b("TOP", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC43728b[] f175093g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f175094h;

    static {
        EnumC43728b[] enumC43728bArrM137279a = m137279a();
        f175093g = enumC43728bArrM137279a;
        f175094h = EnumEntriesKt.m123683a(enumC43728bArrM137279a);
    }

    public EnumC43728b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43728b[] m137279a() {
        return new EnumC43728b[]{f175090d, f175091e, f175092f};
    }

    public static EnumC43728b valueOf(String str) {
        return (EnumC43728b) Enum.valueOf(EnumC43728b.class, str);
    }

    public static EnumC43728b[] values() {
        return (EnumC43728b[]) f175093g.clone();
    }
}
