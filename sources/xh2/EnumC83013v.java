package xh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AvailabilityCalendarMessage.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lxh2/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh2.v */
/* loaded from: classes19.dex */
public final class EnumC83013v {

    /* renamed from: d */
    public static final EnumC83013v f342593d = new EnumC83013v("AVAILABLE", 0);

    /* renamed from: e */
    public static final EnumC83013v f342594e = new EnumC83013v("UNAVAILABLE", 1);

    /* renamed from: f */
    public static final EnumC83013v f342595f = new EnumC83013v("NO_DATES", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC83013v[] f342596g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f342597h;

    static {
        EnumC83013v[] enumC83013vArrM262059a = m262059a();
        f342596g = enumC83013vArrM262059a;
        f342597h = EnumEntriesKt.m123683a(enumC83013vArrM262059a);
    }

    public EnumC83013v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC83013v[] m262059a() {
        return new EnumC83013v[]{f342593d, f342594e, f342595f};
    }

    public static EnumC83013v valueOf(String str) {
        return (EnumC83013v) Enum.valueOf(EnumC83013v.class, str);
    }

    public static EnumC83013v[] values() {
        return (EnumC83013v[]) f342596g.clone();
    }
}
