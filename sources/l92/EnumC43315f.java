package l92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InsurtechData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Ll92/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l92.f */
/* loaded from: classes19.dex */
public final class EnumC43315f {

    /* renamed from: d */
    public static final EnumC43315f f173181d = new EnumC43315f("BOTTOM", 0);

    /* renamed from: e */
    public static final EnumC43315f f173182e = new EnumC43315f("CENTERED", 1);

    /* renamed from: f */
    public static final EnumC43315f f173183f = new EnumC43315f("FULLSCREEN", 2);

    /* renamed from: g */
    public static final EnumC43315f f173184g = new EnumC43315f("POPOVER", 3);

    /* renamed from: h */
    public static final EnumC43315f f173185h = new EnumC43315f("SIDE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC43315f[] f173186i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f173187j;

    static {
        EnumC43315f[] enumC43315fArrM136608a = m136608a();
        f173186i = enumC43315fArrM136608a;
        f173187j = EnumEntriesKt.m123683a(enumC43315fArrM136608a);
    }

    public EnumC43315f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43315f[] m136608a() {
        return new EnumC43315f[]{f173181d, f173182e, f173183f, f173184g, f173185h};
    }

    public static EnumC43315f valueOf(String str) {
        return (EnumC43315f) Enum.valueOf(EnumC43315f.class, str);
    }

    public static EnumC43315f[] values() {
        return (EnumC43315f[]) f173186i.clone();
    }
}
