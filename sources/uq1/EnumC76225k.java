package uq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ZoomLevel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Luq1/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.k */
/* loaded from: classes18.dex */
public final class EnumC76225k {

    /* renamed from: d */
    public static final EnumC76225k f309179d = new EnumC76225k("Min", 0);

    /* renamed from: e */
    public static final EnumC76225k f309180e = new EnumC76225k("Mid", 1);

    /* renamed from: f */
    public static final EnumC76225k f309181f = new EnumC76225k("Max", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC76225k[] f309182g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f309183h;

    static {
        EnumC76225k[] enumC76225kArrM238784a = m238784a();
        f309182g = enumC76225kArrM238784a;
        f309183h = EnumEntriesKt.m123683a(enumC76225kArrM238784a);
    }

    public EnumC76225k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76225k[] m238784a() {
        return new EnumC76225k[]{f309179d, f309180e, f309181f};
    }

    public static EnumC76225k valueOf(String str) {
        return (EnumC76225k) Enum.valueOf(EnumC76225k.class, str);
    }

    public static EnumC76225k[] values() {
        return (EnumC76225k[]) f309182g.clone();
    }
}
