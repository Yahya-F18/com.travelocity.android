package gd1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lgd1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "reviews_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gd1.e */
/* loaded from: classes16.dex */
public final class EnumC29355e {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC29355e f109546d = new EnumC29355e("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC29355e f109547e = new EnumC29355e("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC29355e f109548f = new EnumC29355e("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC29355e f109549g = new EnumC29355e("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC29355e f109550h = new EnumC29355e("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC29355e[] f109551i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f109552j;

    static {
        EnumC29355e[] enumC29355eArrM87268a = m87268a();
        f109551i = enumC29355eArrM87268a;
        f109552j = EnumEntriesKt.m123683a(enumC29355eArrM87268a);
    }

    public EnumC29355e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29355e[] m87268a() {
        return new EnumC29355e[]{f109546d, f109547e, f109548f, f109549g, f109550h};
    }

    public static EnumC29355e valueOf(String str) {
        return (EnumC29355e) Enum.valueOf(EnumC29355e.class, str);
    }

    public static EnumC29355e[] values() {
        return (EnumC29355e[]) f109551i.clone();
    }
}
