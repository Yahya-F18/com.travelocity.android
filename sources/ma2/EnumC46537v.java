package ma2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lma2/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.v */
/* loaded from: classes19.dex */
public final class EnumC46537v {

    /* renamed from: d */
    public static final EnumC46537v f186641d = new EnumC46537v("SHOW_BANNER", 0);

    /* renamed from: e */
    public static final EnumC46537v f186642e = new EnumC46537v("HIDE_BANNER", 1);

    /* renamed from: f */
    public static final EnumC46537v f186643f = new EnumC46537v("SCROLL_AND_FOCUS", 2);

    /* renamed from: g */
    public static final EnumC46537v f186644g = new EnumC46537v("INSURANCE_PRODUCT_SELECT", 3);

    /* renamed from: h */
    public static final EnumC46537v f186645h = new EnumC46537v("PAYMENT_TOKENIZATION", 4);

    /* renamed from: i */
    public static final EnumC46537v f186646i = new EnumC46537v("FORCE_CHOICE_ERROR", 5);

    /* renamed from: j */
    public static final EnumC46537v f186647j = new EnumC46537v("POST_PURCHASE_SCROLL_UI_UPDATE", 6);

    /* renamed from: k */
    public static final /* synthetic */ EnumC46537v[] f186648k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f186649l;

    static {
        EnumC46537v[] enumC46537vArrM146562a = m146562a();
        f186648k = enumC46537vArrM146562a;
        f186649l = EnumEntriesKt.m123683a(enumC46537vArrM146562a);
    }

    public EnumC46537v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46537v[] m146562a() {
        return new EnumC46537v[]{f186641d, f186642e, f186643f, f186644g, f186645h, f186646i, f186647j};
    }

    public static EnumC46537v valueOf(String str) {
        return (EnumC46537v) Enum.valueOf(EnumC46537v.class, str);
    }

    public static EnumC46537v[] values() {
        return (EnumC46537v[]) f186648k.clone();
    }
}
