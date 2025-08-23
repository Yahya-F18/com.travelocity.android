package bx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsToolbarMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lbx2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bx2.a */
/* loaded from: classes2.dex */
public final class EnumC7191a {

    /* renamed from: d */
    public static final EnumC7191a f37430d = new EnumC7191a("Normal", 0);

    /* renamed from: e */
    public static final EnumC7191a f37431e = new EnumC7191a("Floating", 1);

    /* renamed from: f */
    public static final EnumC7191a f37432f = new EnumC7191a("Elevated", 2);

    /* renamed from: g */
    public static final EnumC7191a f37433g = new EnumC7191a("ElevatedWithText", 3);

    /* renamed from: h */
    public static final EnumC7191a f37434h = new EnumC7191a("NormalWithText", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC7191a[] f37435i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f37436j;

    static {
        EnumC7191a[] enumC7191aArrM30438a = m30438a();
        f37435i = enumC7191aArrM30438a;
        f37436j = EnumEntriesKt.m123683a(enumC7191aArrM30438a);
    }

    public EnumC7191a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7191a[] m30438a() {
        return new EnumC7191a[]{f37430d, f37431e, f37432f, f37433g, f37434h};
    }

    public static EnumC7191a valueOf(String str) {
        return (EnumC7191a) Enum.valueOf(EnumC7191a.class, str);
    }

    public static EnumC7191a[] values() {
        return (EnumC7191a[]) f37435i.clone();
    }
}
