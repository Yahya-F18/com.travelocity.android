package bb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomTabRow.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lbb3/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: bb3.e */
/* loaded from: classes7.dex */
public final class EnumC6304e {

    /* renamed from: d */
    public static final EnumC6304e f32786d = new EnumC6304e("Tabs", 0);

    /* renamed from: e */
    public static final EnumC6304e f32787e = new EnumC6304e("Divider", 1);

    /* renamed from: f */
    public static final EnumC6304e f32788f = new EnumC6304e("Indicator", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC6304e[] f32789g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f32790h;

    static {
        EnumC6304e[] enumC6304eArrM27636a = m27636a();
        f32789g = enumC6304eArrM27636a;
        f32790h = EnumEntriesKt.m123683a(enumC6304eArrM27636a);
    }

    public EnumC6304e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6304e[] m27636a() {
        return new EnumC6304e[]{f32786d, f32787e, f32788f};
    }

    public static EnumC6304e valueOf(String str) {
        return (EnumC6304e) Enum.valueOf(EnumC6304e.class, str);
    }

    public static EnumC6304e[] values() {
        return (EnumC6304e[]) f32789g.clone();
    }
}
