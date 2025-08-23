package uz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FetchStrategy.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Luz2/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.f */
/* loaded from: classes2.dex */
public final class EnumC76865f {

    /* renamed from: d */
    public static final EnumC76865f f311912d = new EnumC76865f("CACHE_ONLY", 0);

    /* renamed from: e */
    public static final EnumC76865f f311913e = new EnumC76865f("NETWORK_ONLY", 1);

    /* renamed from: f */
    public static final EnumC76865f f311914f = new EnumC76865f("CACHE_FIRST", 2);

    /* renamed from: g */
    public static final EnumC76865f f311915g = new EnumC76865f("NETWORK_FIRST", 3);

    /* renamed from: h */
    public static final EnumC76865f f311916h = new EnumC76865f("CACHE_AND_NETWORK", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC76865f[] f311917i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f311918j;

    static {
        EnumC76865f[] enumC76865fArrM240764a = m240764a();
        f311917i = enumC76865fArrM240764a;
        f311918j = EnumEntriesKt.m123683a(enumC76865fArrM240764a);
    }

    public EnumC76865f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76865f[] m240764a() {
        return new EnumC76865f[]{f311912d, f311913e, f311914f, f311915g, f311916h};
    }

    public static EnumC76865f valueOf(String str) {
        return (EnumC76865f) Enum.valueOf(EnumC76865f.class, str);
    }

    public static EnumC76865f[] values() {
        return (EnumC76865f[]) f311917i.clone();
    }
}
