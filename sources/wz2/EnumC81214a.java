package wz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CacheStrategy.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lwz2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wz2.a */
/* loaded from: classes2.dex */
public final class EnumC81214a {

    /* renamed from: d */
    public static final EnumC81214a f335354d = new EnumC81214a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC81214a f335355e = new EnumC81214a("IN_MEMORY", 1);

    /* renamed from: f */
    public static final EnumC81214a f335356f = new EnumC81214a("IN_MEMORY_AND_DISK", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC81214a[] f335357g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f335358h;

    static {
        EnumC81214a[] enumC81214aArrM256758a = m256758a();
        f335357g = enumC81214aArrM256758a;
        f335358h = EnumEntriesKt.m123683a(enumC81214aArrM256758a);
    }

    public EnumC81214a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81214a[] m256758a() {
        return new EnumC81214a[]{f335354d, f335355e, f335356f};
    }

    public static EnumC81214a valueOf(String str) {
        return (EnumC81214a) Enum.valueOf(EnumC81214a.class, str);
    }

    public static EnumC81214a[] values() {
        return (EnumC81214a[]) f335357g.clone();
    }
}
