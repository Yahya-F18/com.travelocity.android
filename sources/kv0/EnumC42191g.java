package kv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lkv0/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kv0.g */
/* loaded from: classes16.dex */
public final class EnumC42191g {

    /* renamed from: d */
    @InterfaceC55851c("Form")
    public static final EnumC42191g f167357d = new EnumC42191g("Form", 0);

    /* renamed from: e */
    @InterfaceC55851c("Pending")
    public static final EnumC42191g f167358e = new EnumC42191g("Pending", 1);

    /* renamed from: f */
    @InterfaceC55851c("Failure")
    public static final EnumC42191g f167359f = new EnumC42191g("Failure", 2);

    /* renamed from: g */
    @InterfaceC55851c("Success")
    public static final EnumC42191g f167360g = new EnumC42191g("Success", 3);

    /* renamed from: h */
    @InterfaceC55851c("Booked")
    public static final EnumC42191g f167361h = new EnumC42191g("Booked", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC42191g[] f167362i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f167363j;

    static {
        EnumC42191g[] enumC42191gArrM132888a = m132888a();
        f167362i = enumC42191gArrM132888a;
        f167363j = EnumEntriesKt.m123683a(enumC42191gArrM132888a);
    }

    public EnumC42191g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42191g[] m132888a() {
        return new EnumC42191g[]{f167357d, f167358e, f167359f, f167360g, f167361h};
    }

    public static EnumC42191g valueOf(String str) {
        return (EnumC42191g) Enum.valueOf(EnumC42191g.class, str);
    }

    public static EnumC42191g[] values() {
        return (EnumC42191g[]) f167362i.clone();
    }
}
