package bq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomScrollableTabRow.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lbq2/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq2.k */
/* loaded from: classes2.dex */
public final class EnumC6883k {

    /* renamed from: d */
    public static final EnumC6883k f35941d = new EnumC6883k("Tabs", 0);

    /* renamed from: e */
    public static final EnumC6883k f35942e = new EnumC6883k("Divider", 1);

    /* renamed from: f */
    public static final EnumC6883k f35943f = new EnumC6883k("Indicator", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC6883k[] f35944g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f35945h;

    static {
        EnumC6883k[] enumC6883kArrM29594a = m29594a();
        f35944g = enumC6883kArrM29594a;
        f35945h = EnumEntriesKt.m123683a(enumC6883kArrM29594a);
    }

    public EnumC6883k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6883k[] m29594a() {
        return new EnumC6883k[]{f35941d, f35942e, f35943f};
    }

    public static EnumC6883k valueOf(String str) {
        return (EnumC6883k) Enum.valueOf(EnumC6883k.class, str);
    }

    public static EnumC6883k[] values() {
        return (EnumC6883k[]) f35944g.clone();
    }
}
