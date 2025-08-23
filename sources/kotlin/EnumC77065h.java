package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelStoryActionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lv12/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.h */
/* loaded from: classes19.dex */
public final class EnumC77065h {

    /* renamed from: d */
    public static final EnumC77065h f313058d = new EnumC77065h("CARD_CLICKED_OLD", 0);

    /* renamed from: e */
    public static final EnumC77065h f313059e = new EnumC77065h("WATCH_ALL_OLD", 1);

    /* renamed from: f */
    public static final EnumC77065h f313060f = new EnumC77065h("CARD_CLICKED_NEW", 2);

    /* renamed from: g */
    public static final EnumC77065h f313061g = new EnumC77065h("WATCH_ALL_NEW", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC77065h[] f313062h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f313063i;

    static {
        EnumC77065h[] enumC77065hArrM241765a = m241765a();
        f313062h = enumC77065hArrM241765a;
        f313063i = EnumEntriesKt.m123683a(enumC77065hArrM241765a);
    }

    public EnumC77065h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77065h[] m241765a() {
        return new EnumC77065h[]{f313058d, f313059e, f313060f, f313061g};
    }

    public static EnumC77065h valueOf(String str) {
        return (EnumC77065h) Enum.valueOf(EnumC77065h.class, str);
    }

    public static EnumC77065h[] values() {
        return (EnumC77065h[]) f313062h.clone();
    }
}
