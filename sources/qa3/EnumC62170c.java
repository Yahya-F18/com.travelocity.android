package qa3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSDateSelector.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lqa3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qa3.c */
/* loaded from: classes7.dex */
public final class EnumC62170c {

    /* renamed from: d */
    public static final EnumC62170c f247472d = new EnumC62170c("START", 0);

    /* renamed from: e */
    public static final EnumC62170c f247473e = new EnumC62170c("END", 1);

    /* renamed from: f */
    public static final EnumC62170c f247474f = new EnumC62170c("SINGLE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC62170c[] f247475g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f247476h;

    static {
        EnumC62170c[] enumC62170cArrM193752a = m193752a();
        f247475g = enumC62170cArrM193752a;
        f247476h = EnumEntriesKt.m123683a(enumC62170cArrM193752a);
    }

    public EnumC62170c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62170c[] m193752a() {
        return new EnumC62170c[]{f247472d, f247473e, f247474f};
    }

    public static EnumC62170c valueOf(String str) {
        return (EnumC62170c) Enum.valueOf(EnumC62170c.class, str);
    }

    public static EnumC62170c[] values() {
        return (EnumC62170c[]) f247475g.clone();
    }
}
