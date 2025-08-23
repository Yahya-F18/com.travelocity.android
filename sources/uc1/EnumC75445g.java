package uc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Luc1/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uc1.g */
/* loaded from: classes16.dex */
public final class EnumC75445g {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC75445g f305513d = new EnumC75445g("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC75445g f305514e = new EnumC75445g("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC75445g f305515f = new EnumC75445g("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC75445g f305516g = new EnumC75445g("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC75445g f305517h = new EnumC75445g("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC75445g[] f305518i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f305519j;

    static {
        EnumC75445g[] enumC75445gArrM236602a = m236602a();
        f305518i = enumC75445gArrM236602a;
        f305519j = EnumEntriesKt.m123683a(enumC75445gArrM236602a);
    }

    public EnumC75445g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC75445g[] m236602a() {
        return new EnumC75445g[]{f305513d, f305514e, f305515f, f305516g, f305517h};
    }

    public static EnumC75445g valueOf(String str) {
        return (EnumC75445g) Enum.valueOf(EnumC75445g.class, str);
    }

    public static EnumC75445g[] values() {
        return (EnumC75445g[]) f305518i.clone();
    }
}
