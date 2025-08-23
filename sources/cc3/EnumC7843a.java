package cc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SelectionHandleSemanticsType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcc3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: cc3.a */
/* loaded from: classes7.dex */
public final class EnumC7843a {

    /* renamed from: d */
    public static final EnumC7843a f40255d = new EnumC7843a("SINGLE_DATE", 0);

    /* renamed from: e */
    public static final EnumC7843a f40256e = new EnumC7843a("START_HANDLE", 1);

    /* renamed from: f */
    public static final EnumC7843a f40257f = new EnumC7843a("END_HANDLE", 2);

    /* renamed from: g */
    public static final EnumC7843a f40258g = new EnumC7843a("MID_RANGE", 3);

    /* renamed from: h */
    public static final EnumC7843a f40259h = new EnumC7843a("START_END_SAME_DATE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC7843a[] f40260i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f40261j;

    static {
        EnumC7843a[] enumC7843aArrM32297a = m32297a();
        f40260i = enumC7843aArrM32297a;
        f40261j = EnumEntriesKt.m123683a(enumC7843aArrM32297a);
    }

    public EnumC7843a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7843a[] m32297a() {
        return new EnumC7843a[]{f40255d, f40256e, f40257f, f40258g, f40259h};
    }

    public static EnumC7843a valueOf(String str) {
        return (EnumC7843a) Enum.valueOf(EnumC7843a.class, str);
    }

    public static EnumC7843a[] values() {
        return (EnumC7843a[]) f40260i.clone();
    }
}
