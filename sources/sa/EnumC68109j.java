package sa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ClientCacheExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lsa/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sa.j */
/* loaded from: classes12.dex */
public final class EnumC68109j {

    /* renamed from: d */
    public static final EnumC68109j f272418d = new EnumC68109j("CacheFirst", 0);

    /* renamed from: e */
    public static final EnumC68109j f272419e = new EnumC68109j("CacheOnly", 1);

    /* renamed from: f */
    public static final EnumC68109j f272420f = new EnumC68109j("NetworkFirst", 2);

    /* renamed from: g */
    public static final EnumC68109j f272421g = new EnumC68109j("NetworkOnly", 3);

    /* renamed from: h */
    public static final EnumC68109j f272422h = new EnumC68109j("CacheAndNetwork", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC68109j[] f272423i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f272424j;

    static {
        EnumC68109j[] enumC68109jArrM213779a = m213779a();
        f272423i = enumC68109jArrM213779a;
        f272424j = EnumEntriesKt.m123683a(enumC68109jArrM213779a);
    }

    public EnumC68109j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68109j[] m213779a() {
        return new EnumC68109j[]{f272418d, f272419e, f272420f, f272421g, f272422h};
    }

    public static EnumC68109j valueOf(String str) {
        return (EnumC68109j) Enum.valueOf(EnumC68109j.class, str);
    }

    public static EnumC68109j[] values() {
        return (EnumC68109j[]) f272423i.clone();
    }
}
