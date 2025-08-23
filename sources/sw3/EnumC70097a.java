package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JsonConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lsw3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.a */
/* loaded from: classes11.dex */
public final class EnumC70097a {

    /* renamed from: d */
    public static final EnumC70097a f280659d = new EnumC70097a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC70097a f280660e = new EnumC70097a("ALL_JSON_OBJECTS", 1);

    /* renamed from: f */
    public static final EnumC70097a f280661f = new EnumC70097a("POLYMORPHIC", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC70097a[] f280662g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f280663h;

    static {
        EnumC70097a[] enumC70097aArrM218738a = m218738a();
        f280662g = enumC70097aArrM218738a;
        f280663h = EnumEntriesKt.m123683a(enumC70097aArrM218738a);
    }

    public EnumC70097a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC70097a[] m218738a() {
        return new EnumC70097a[]{f280659d, f280660e, f280661f};
    }

    public static EnumC70097a valueOf(String str) {
        return (EnumC70097a) Enum.valueOf(EnumC70097a.class, str);
    }

    public static EnumC70097a[] values() {
        return (EnumC70097a[]) f280662g.clone();
    }
}
