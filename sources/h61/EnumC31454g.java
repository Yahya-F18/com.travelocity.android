package h61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lh61/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h61.g */
/* loaded from: classes16.dex */
public final class EnumC31454g {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC31454g f117953d = new EnumC31454g("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC31454g f117954e = new EnumC31454g("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC31454g f117955f = new EnumC31454g("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC31454g f117956g = new EnumC31454g("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC31454g f117957h = new EnumC31454g("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC31454g[] f117958i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f117959j;

    static {
        EnumC31454g[] enumC31454gArrM93604a = m93604a();
        f117958i = enumC31454gArrM93604a;
        f117959j = EnumEntriesKt.m123683a(enumC31454gArrM93604a);
    }

    public EnumC31454g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31454g[] m93604a() {
        return new EnumC31454g[]{f117953d, f117954e, f117955f, f117956g, f117957h};
    }

    public static EnumC31454g valueOf(String str) {
        return (EnumC31454g) Enum.valueOf(EnumC31454g.class, str);
    }

    public static EnumC31454g[] values() {
        return (EnumC31454g[]) f117958i.clone();
    }
}
