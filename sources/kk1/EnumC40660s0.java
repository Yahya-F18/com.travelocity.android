package kk1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DownloadComponentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lkk1/s0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kk1.s0 */
/* loaded from: classes18.dex */
public final class EnumC40660s0 {

    /* renamed from: d */
    public static final EnumC40660s0 f158251d = new EnumC40660s0("STARTED", 0);

    /* renamed from: e */
    public static final EnumC40660s0 f158252e = new EnumC40660s0("COMPLETED", 1);

    /* renamed from: f */
    public static final EnumC40660s0 f158253f = new EnumC40660s0("FAILED", 2);

    /* renamed from: g */
    public static final EnumC40660s0 f158254g = new EnumC40660s0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC40660s0[] f158255h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f158256i;

    static {
        EnumC40660s0[] enumC40660s0ArrM122199a = m122199a();
        f158255h = enumC40660s0ArrM122199a;
        f158256i = EnumEntriesKt.m123683a(enumC40660s0ArrM122199a);
    }

    public EnumC40660s0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC40660s0[] m122199a() {
        return new EnumC40660s0[]{f158251d, f158252e, f158253f, f158254g};
    }

    public static EnumC40660s0 valueOf(String str) {
        return (EnumC40660s0) Enum.valueOf(EnumC40660s0.class, str);
    }

    public static EnumC40660s0[] values() {
        return (EnumC40660s0[]) f158255h.clone();
    }
}
