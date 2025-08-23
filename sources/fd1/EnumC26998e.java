package fd1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lfd1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "reviews_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd1.e */
/* loaded from: classes16.dex */
public final class EnumC26998e {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC26998e f98954d = new EnumC26998e("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC26998e f98955e = new EnumC26998e("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC26998e f98956f = new EnumC26998e("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC26998e f98957g = new EnumC26998e("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC26998e f98958h = new EnumC26998e("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC26998e[] f98959i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f98960j;

    static {
        EnumC26998e[] enumC26998eArrM80117a = m80117a();
        f98959i = enumC26998eArrM80117a;
        f98960j = EnumEntriesKt.m123683a(enumC26998eArrM80117a);
    }

    public EnumC26998e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26998e[] m80117a() {
        return new EnumC26998e[]{f98954d, f98955e, f98956f, f98957g, f98958h};
    }

    public static EnumC26998e valueOf(String str) {
        return (EnumC26998e) Enum.valueOf(EnumC26998e.class, str);
    }

    public static EnumC26998e[] values() {
        return (EnumC26998e[]) f98959i.clone();
    }
}
