package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Lazy.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/LazyThreadSafetyMode;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class LazyThreadSafetyMode {

    /* renamed from: d */
    public static final LazyThreadSafetyMode f159889d = new LazyThreadSafetyMode("SYNCHRONIZED", 0);

    /* renamed from: e */
    public static final LazyThreadSafetyMode f159890e = new LazyThreadSafetyMode("PUBLICATION", 1);

    /* renamed from: f */
    public static final LazyThreadSafetyMode f159891f = new LazyThreadSafetyMode(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ LazyThreadSafetyMode[] f159892g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f159893h;

    static {
        LazyThreadSafetyMode[] lazyThreadSafetyModeArrM122957a = m122957a();
        f159892g = lazyThreadSafetyModeArrM122957a;
        f159893h = EnumEntriesKt.m123683a(lazyThreadSafetyModeArrM122957a);
    }

    public LazyThreadSafetyMode(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ LazyThreadSafetyMode[] m122957a() {
        return new LazyThreadSafetyMode[]{f159889d, f159890e, f159891f};
    }

    public static LazyThreadSafetyMode valueOf(String str) {
        return (LazyThreadSafetyMode) Enum.valueOf(LazyThreadSafetyMode.class, str);
    }

    public static LazyThreadSafetyMode[] values() {
        return (LazyThreadSafetyMode[]) f159892g.clone();
    }
}
