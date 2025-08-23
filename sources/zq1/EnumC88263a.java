package zq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomPlacesState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lzq1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq1.a */
/* loaded from: classes18.dex */
public final class EnumC88263a {

    /* renamed from: d */
    public static final EnumC88263a f365230d = new EnumC88263a("Button", 0);

    /* renamed from: e */
    public static final EnumC88263a f365231e = new EnumC88263a("External", 1);

    /* renamed from: f */
    public static final EnumC88263a f365232f = new EnumC88263a("None", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC88263a[] f365233g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f365234h;

    static {
        EnumC88263a[] enumC88263aArrM277784a = m277784a();
        f365233g = enumC88263aArrM277784a;
        f365234h = EnumEntriesKt.m123683a(enumC88263aArrM277784a);
    }

    public EnumC88263a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88263a[] m277784a() {
        return new EnumC88263a[]{f365230d, f365231e, f365232f};
    }

    public static EnumC88263a valueOf(String str) {
        return (EnumC88263a) Enum.valueOf(EnumC88263a.class, str);
    }

    public static EnumC88263a[] values() {
        return (EnumC88263a[]) f365233g.clone();
    }
}
