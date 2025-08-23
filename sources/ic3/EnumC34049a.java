package ic3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PagingButtonPosition.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lic3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ic3.a */
/* loaded from: classes7.dex */
public final class EnumC34049a {

    /* renamed from: d */
    public static final EnumC34049a f129295d = new EnumC34049a("INSET", 0);

    /* renamed from: e */
    public static final EnumC34049a f129296e = new EnumC34049a("OFFSET", 1);

    /* renamed from: f */
    public static final EnumC34049a f129297f = new EnumC34049a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC34049a[] f129298g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f129299h;

    static {
        EnumC34049a[] enumC34049aArrM101400a = m101400a();
        f129298g = enumC34049aArrM101400a;
        f129299h = EnumEntriesKt.m123683a(enumC34049aArrM101400a);
    }

    public EnumC34049a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34049a[] m101400a() {
        return new EnumC34049a[]{f129295d, f129296e, f129297f};
    }

    public static EnumC34049a valueOf(String str) {
        return (EnumC34049a) Enum.valueOf(EnumC34049a.class, str);
    }

    public static EnumC34049a[] values() {
        return (EnumC34049a[]) f129298g.clone();
    }
}
