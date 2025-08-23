package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextWeight.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lsb3/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.v */
/* loaded from: classes7.dex */
public final class EnumC68197v {

    /* renamed from: d */
    public static final EnumC68197v f272867d = new EnumC68197v("REGULAR", 0);

    /* renamed from: e */
    public static final EnumC68197v f272868e = new EnumC68197v("BOLD", 1);

    /* renamed from: f */
    public static final EnumC68197v f272869f = new EnumC68197v("LIGHT", 2);

    /* renamed from: g */
    public static final EnumC68197v f272870g = new EnumC68197v("MEDIUM", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC68197v[] f272871h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f272872i;

    static {
        EnumC68197v[] enumC68197vArrM214001a = m214001a();
        f272871h = enumC68197vArrM214001a;
        f272872i = EnumEntriesKt.m123683a(enumC68197vArrM214001a);
    }

    public EnumC68197v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68197v[] m214001a() {
        return new EnumC68197v[]{f272867d, f272868e, f272869f, f272870g};
    }

    public static EnumC68197v valueOf(String str) {
        return (EnumC68197v) Enum.valueOf(EnumC68197v.class, str);
    }

    public static EnumC68197v[] values() {
        return (EnumC68197v[]) f272871h.clone();
    }
}
