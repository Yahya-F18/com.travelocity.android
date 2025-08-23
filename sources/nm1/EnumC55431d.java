package nm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstant.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lnm1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nm1.d */
/* loaded from: classes18.dex */
public final class EnumC55431d {

    /* renamed from: d */
    public static final EnumC55431d f219509d = new EnumC55431d("COUPON_MODULE_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC55431d f219510e = new EnumC55431d("COUPON_MODULE_FAILED", 1);

    /* renamed from: f */
    public static final EnumC55431d f219511f = new EnumC55431d("COUPON_MODULE_SELECTED", 2);

    /* renamed from: g */
    public static final EnumC55431d f219512g = new EnumC55431d("COUPON_FORM_FIELD_INPUTTED", 3);

    /* renamed from: h */
    public static final EnumC55431d f219513h = new EnumC55431d("COUPON_APPLY_SELECTED", 4);

    /* renamed from: i */
    public static final EnumC55431d f219514i = new EnumC55431d("COUPON_SELECTED", 5);

    /* renamed from: j */
    public static final EnumC55431d f219515j = new EnumC55431d("COUPON_CARD_PRESENTED", 6);

    /* renamed from: k */
    public static final EnumC55431d f219516k = new EnumC55431d("REMOVE_COUPON_SELECTED", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC55431d[] f219517l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f219518m;

    static {
        EnumC55431d[] enumC55431dArrM172632a = m172632a();
        f219517l = enumC55431dArrM172632a;
        f219518m = EnumEntriesKt.m123683a(enumC55431dArrM172632a);
    }

    public EnumC55431d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55431d[] m172632a() {
        return new EnumC55431d[]{f219509d, f219510e, f219511f, f219512g, f219513h, f219514i, f219515j, f219516k};
    }

    public static EnumC55431d valueOf(String str) {
        return (EnumC55431d) Enum.valueOf(EnumC55431d.class, str);
    }

    public static EnumC55431d[] values() {
        return (EnumC55431d[]) f219517l.clone();
    }
}
