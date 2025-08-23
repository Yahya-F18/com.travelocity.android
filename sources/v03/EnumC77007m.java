package v03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lv03/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.m */
/* loaded from: classes3.dex */
public final class EnumC77007m {

    /* renamed from: d */
    public static final EnumC77007m f312772d = new EnumC77007m("DEBUG", 0);

    /* renamed from: e */
    public static final EnumC77007m f312773e = new EnumC77007m("INFO", 1);

    /* renamed from: f */
    public static final EnumC77007m f312774f = new EnumC77007m("WARN", 2);

    /* renamed from: g */
    public static final EnumC77007m f312775g = new EnumC77007m("ERROR", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC77007m[] f312776h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f312777i;

    static {
        EnumC77007m[] enumC77007mArrM241392a = m241392a();
        f312776h = enumC77007mArrM241392a;
        f312777i = EnumEntriesKt.m123683a(enumC77007mArrM241392a);
    }

    public EnumC77007m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77007m[] m241392a() {
        return new EnumC77007m[]{f312772d, f312773e, f312774f, f312775g};
    }

    public static EnumC77007m valueOf(String str) {
        return (EnumC77007m) Enum.valueOf(EnumC77007m.class, str);
    }

    public static EnumC77007m[] values() {
        return (EnumC77007m[]) f312776h.clone();
    }
}
