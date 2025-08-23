package l92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RemoveButton.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ll92/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l92.k */
/* loaded from: classes19.dex */
public final class EnumC43320k {

    /* renamed from: d */
    public static final EnumC43320k f173198d = new EnumC43320k("RemoveSelected", 0);

    /* renamed from: e */
    public static final EnumC43320k f173199e = new EnumC43320k("AddButtonSelected", 1);

    /* renamed from: f */
    public static final EnumC43320k f173200f = new EnumC43320k("NotSelected", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC43320k[] f173201g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f173202h;

    static {
        EnumC43320k[] enumC43320kArrM136620a = m136620a();
        f173201g = enumC43320kArrM136620a;
        f173202h = EnumEntriesKt.m123683a(enumC43320kArrM136620a);
    }

    public EnumC43320k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43320k[] m136620a() {
        return new EnumC43320k[]{f173198d, f173199e, f173200f};
    }

    public static EnumC43320k valueOf(String str) {
        return (EnumC43320k) Enum.valueOf(EnumC43320k.class, str);
    }

    public static EnumC43320k[] values() {
        return (EnumC43320k[]) f173201g.clone();
    }
}
