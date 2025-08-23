package tc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Ltc1/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tc1.g */
/* loaded from: classes16.dex */
public final class EnumC72094g {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC72094g f289032d = new EnumC72094g("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC72094g f289033e = new EnumC72094g("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC72094g f289034f = new EnumC72094g("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC72094g f289035g = new EnumC72094g("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC72094g f289036h = new EnumC72094g("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC72094g[] f289037i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f289038j;

    static {
        EnumC72094g[] enumC72094gArrM224949a = m224949a();
        f289037i = enumC72094gArrM224949a;
        f289038j = EnumEntriesKt.m123683a(enumC72094gArrM224949a);
    }

    public EnumC72094g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72094g[] m224949a() {
        return new EnumC72094g[]{f289032d, f289033e, f289034f, f289035g, f289036h};
    }

    public static EnumC72094g valueOf(String str) {
        return (EnumC72094g) Enum.valueOf(EnumC72094g.class, str);
    }

    public static EnumC72094g[] values() {
        return (EnumC72094g[]) f289037i.clone();
    }
}
