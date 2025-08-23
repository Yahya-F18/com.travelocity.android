package ed1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Led1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "reviews_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ed1.e */
/* loaded from: classes16.dex */
public final class EnumC24591e {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC24591e f87642d = new EnumC24591e("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC24591e f87643e = new EnumC24591e("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC24591e f87644f = new EnumC24591e("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC24591e f87645g = new EnumC24591e("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC24591e f87646h = new EnumC24591e("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC24591e[] f87647i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f87648j;

    static {
        EnumC24591e[] enumC24591eArrM72657a = m72657a();
        f87647i = enumC24591eArrM72657a;
        f87648j = EnumEntriesKt.m123683a(enumC24591eArrM72657a);
    }

    public EnumC24591e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24591e[] m72657a() {
        return new EnumC24591e[]{f87642d, f87643e, f87644f, f87645g, f87646h};
    }

    public static EnumC24591e valueOf(String str) {
        return (EnumC24591e) Enum.valueOf(EnumC24591e.class, str);
    }

    public static EnumC24591e[] values() {
        return (EnumC24591e[]) f87647i.clone();
    }
}
