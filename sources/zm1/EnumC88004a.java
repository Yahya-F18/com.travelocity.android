package zm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GiftCardModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lzm1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zm1.a */
/* loaded from: classes18.dex */
public final class EnumC88004a {

    /* renamed from: d */
    public static final EnumC88004a f364173d = new EnumC88004a("GIFT_CARD_MODULE_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC88004a f364174e = new EnumC88004a("GIFT_CARD_MODULE_FAILED", 1);

    /* renamed from: f */
    public static final EnumC88004a f364175f = new EnumC88004a("GIFT_CARD_MODULE_SELECTED", 2);

    /* renamed from: g */
    public static final EnumC88004a f364176g = new EnumC88004a("GIFT_CARD_APPLY_SELECTED", 3);

    /* renamed from: h */
    public static final EnumC88004a f364177h = new EnumC88004a("GIFT_CARD_SUCCESS_PRESENTED", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC88004a[] f364178i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f364179j;

    static {
        EnumC88004a[] enumC88004aArrM276767a = m276767a();
        f364178i = enumC88004aArrM276767a;
        f364179j = EnumEntriesKt.m123683a(enumC88004aArrM276767a);
    }

    public EnumC88004a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88004a[] m276767a() {
        return new EnumC88004a[]{f364173d, f364174e, f364175f, f364176g, f364177h};
    }

    public static EnumC88004a valueOf(String str) {
        return (EnumC88004a) Enum.valueOf(EnumC88004a.class, str);
    }

    public static EnumC88004a[] values() {
        return (EnumC88004a[]) f364178i.clone();
    }
}
