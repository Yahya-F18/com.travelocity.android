package cc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SelectionMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcc3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: cc3.b */
/* loaded from: classes7.dex */
public final class EnumC7844b {

    /* renamed from: d */
    public static final EnumC7844b f40262d = new EnumC7844b(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC7844b f40263e = new EnumC7844b("SINGLE", 1);

    /* renamed from: f */
    public static final EnumC7844b f40264f = new EnumC7844b("RANGE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC7844b[] f40265g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f40266h;

    static {
        EnumC7844b[] enumC7844bArrM32298a = m32298a();
        f40265g = enumC7844bArrM32298a;
        f40266h = EnumEntriesKt.m123683a(enumC7844bArrM32298a);
    }

    public EnumC7844b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7844b[] m32298a() {
        return new EnumC7844b[]{f40262d, f40263e, f40264f};
    }

    public static EnumC7844b valueOf(String str) {
        return (EnumC7844b) Enum.valueOf(EnumC7844b.class, str);
    }

    public static EnumC7844b[] values() {
        return (EnumC7844b[]) f40265g.clone();
    }
}
