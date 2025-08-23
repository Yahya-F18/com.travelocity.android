package mm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ConfirmationScreenTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lmm1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mm1.c */
/* loaded from: classes18.dex */
public final class EnumC52582c {

    /* renamed from: d */
    public static final EnumC52582c f210545d = new EnumC52582c("CONFIRMATION_SUMMARY_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC52582c f210546e = new EnumC52582c("CONFIRMATION_SUMMARY_FAILED", 1);

    /* renamed from: f */
    public static final EnumC52582c f210547f = new EnumC52582c("BOOKING_CONFIRMATION_PRESENTED", 2);

    /* renamed from: g */
    public static final EnumC52582c f210548g = new EnumC52582c("CONFIRMATION_SUMMARY_VIEW_TRIP_SELECTED", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC52582c[] f210549h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f210550i;

    static {
        EnumC52582c[] enumC52582cArrM165187a = m165187a();
        f210549h = enumC52582cArrM165187a;
        f210550i = EnumEntriesKt.m123683a(enumC52582cArrM165187a);
    }

    public EnumC52582c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52582c[] m165187a() {
        return new EnumC52582c[]{f210545d, f210546e, f210547f, f210548g};
    }

    public static EnumC52582c valueOf(String str) {
        return (EnumC52582c) Enum.valueOf(EnumC52582c.class, str);
    }

    public static EnumC52582c[] values() {
        return (EnumC52582c[]) f210549h.clone();
    }
}
