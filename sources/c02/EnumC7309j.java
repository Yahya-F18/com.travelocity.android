package c02;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DiscoveryConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lc02/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.j */
/* loaded from: classes19.dex */
public final class EnumC7309j {

    /* renamed from: d */
    public static final EnumC7309j f37936d = new EnumC7309j("HORIZONTAL", 0);

    /* renamed from: e */
    public static final EnumC7309j f37937e = new EnumC7309j("VERTICAL", 1);

    /* renamed from: f */
    public static final EnumC7309j f37938f = new EnumC7309j("FIRST_TWO_HORIZONTAL", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC7309j[] f37939g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f37940h;

    static {
        EnumC7309j[] enumC7309jArrM30821a = m30821a();
        f37939g = enumC7309jArrM30821a;
        f37940h = EnumEntriesKt.m123683a(enumC7309jArrM30821a);
    }

    public EnumC7309j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7309j[] m30821a() {
        return new EnumC7309j[]{f37936d, f37937e, f37938f};
    }

    public static EnumC7309j valueOf(String str) {
        return (EnumC7309j) Enum.valueOf(EnumC7309j.class, str);
    }

    public static EnumC7309j[] values() {
        return (EnumC7309j[]) f37939g.clone();
    }
}
