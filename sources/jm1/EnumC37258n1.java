package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Ljm1/n1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.n1 */
/* loaded from: classes18.dex */
public final class EnumC37258n1 {

    /* renamed from: d */
    public static final EnumC37258n1 f143139d = new EnumC37258n1("CREATE", 0);

    /* renamed from: e */
    public static final EnumC37258n1 f143140e = new EnumC37258n1("TOKENIZE", 1);

    /* renamed from: f */
    public static final EnumC37258n1 f143141f = new EnumC37258n1("CREATE_PAYMENT_TOKENIZATION", 2);

    /* renamed from: g */
    public static final EnumC37258n1 f143142g = new EnumC37258n1("UPDATE_PAYMENT_METHOD", 3);

    /* renamed from: h */
    public static final EnumC37258n1 f143143h = new EnumC37258n1("LAUNCH_MODAL", 4);

    /* renamed from: i */
    public static final EnumC37258n1 f143144i = new EnumC37258n1("PREPARE_FOP", 5);

    /* renamed from: j */
    public static final EnumC37258n1 f143145j = new EnumC37258n1("UNKNOWN", 6);

    /* renamed from: k */
    public static final /* synthetic */ EnumC37258n1[] f143146k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f143147l;

    static {
        EnumC37258n1[] enumC37258n1ArrM111433a = m111433a();
        f143146k = enumC37258n1ArrM111433a;
        f143147l = EnumEntriesKt.m123683a(enumC37258n1ArrM111433a);
    }

    public EnumC37258n1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37258n1[] m111433a() {
        return new EnumC37258n1[]{f143139d, f143140e, f143141f, f143142g, f143143h, f143144i, f143145j};
    }

    public static EnumC37258n1 valueOf(String str) {
        return (EnumC37258n1) Enum.valueOf(EnumC37258n1.class, str);
    }

    public static EnumC37258n1[] values() {
        return (EnumC37258n1[]) f143146k.clone();
    }
}
