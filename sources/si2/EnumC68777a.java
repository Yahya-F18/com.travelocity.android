package si2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ConnectivityObserver.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lsi2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: si2.a */
/* loaded from: classes.dex */
public final class EnumC68777a {

    /* renamed from: d */
    public static final EnumC68777a f275664d = new EnumC68777a("Available", 0);

    /* renamed from: e */
    public static final EnumC68777a f275665e = new EnumC68777a("Unavailable", 1);

    /* renamed from: f */
    public static final EnumC68777a f275666f = new EnumC68777a("Losing", 2);

    /* renamed from: g */
    public static final EnumC68777a f275667g = new EnumC68777a("Lost", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC68777a[] f275668h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f275669i;

    static {
        EnumC68777a[] enumC68777aArrM214971a = m214971a();
        f275668h = enumC68777aArrM214971a;
        f275669i = EnumEntriesKt.m123683a(enumC68777aArrM214971a);
    }

    public EnumC68777a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68777a[] m214971a() {
        return new EnumC68777a[]{f275664d, f275665e, f275666f, f275667g};
    }

    public static EnumC68777a valueOf(String str) {
        return (EnumC68777a) Enum.valueOf(EnumC68777a.class, str);
    }

    public static EnumC68777a[] values() {
        return (EnumC68777a[]) f275668h.clone();
    }
}
