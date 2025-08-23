package ka2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InsurtechPaymentConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lka2/i;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ka2.i */
/* loaded from: classes19.dex */
public final class EnumC39015i {

    /* renamed from: e */
    public static final EnumC39015i f151232e = new EnumC39015i("PAYMENT_MODULE_HEIGHT", 0, "PAYMENT_MODULE_HEIGHT");

    /* renamed from: f */
    public static final EnumC39015i f151233f = new EnumC39015i("PAYMENT_MODULE_QUERY", 1, "PAYMENT_MODULE_QUERY");

    /* renamed from: g */
    public static final EnumC39015i f151234g = new EnumC39015i("CHECKOUT_BOOK_BUTTON_CLICKED", 2, "CHECKOUT_BOOK_BUTTON_CLICKED");

    /* renamed from: h */
    public static final EnumC39015i f151235h = new EnumC39015i("PAYMENT_VALIDATE", 3, "PAYMENT_VALIDATE");

    /* renamed from: i */
    public static final EnumC39015i f151236i = new EnumC39015i("PAYMENT_VALIDATE_TOKENIZE", 4, "PAYMENT_VALIDATE_TOKENIZE");

    /* renamed from: j */
    public static final /* synthetic */ EnumC39015i[] f151237j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f151238k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC39015i[] enumC39015iArrM116541a = m116541a();
        f151237j = enumC39015iArrM116541a;
        f151238k = EnumEntriesKt.m123683a(enumC39015iArrM116541a);
    }

    public EnumC39015i(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39015i[] m116541a() {
        return new EnumC39015i[]{f151232e, f151233f, f151234g, f151235h, f151236i};
    }

    public static EnumC39015i valueOf(String str) {
        return (EnumC39015i) Enum.valueOf(EnumC39015i.class, str);
    }

    public static EnumC39015i[] values() {
        return (EnumC39015i[]) f151237j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
