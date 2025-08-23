package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCardAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lsb3/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.e */
/* loaded from: classes7.dex */
public final class EnumC68180e {

    /* renamed from: d */
    public static final EnumC68180e f272738d = new EnumC68180e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC68180e f272739e = new EnumC68180e("TOP", 1);

    /* renamed from: f */
    public static final EnumC68180e f272740f = new EnumC68180e("START", 2);

    /* renamed from: g */
    public static final EnumC68180e f272741g = new EnumC68180e("BOTTOM", 3);

    /* renamed from: h */
    public static final EnumC68180e f272742h = new EnumC68180e("END", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC68180e[] f272743i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f272744j;

    static {
        EnumC68180e[] enumC68180eArrM213916a = m213916a();
        f272743i = enumC68180eArrM213916a;
        f272744j = EnumEntriesKt.m123683a(enumC68180eArrM213916a);
    }

    public EnumC68180e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68180e[] m213916a() {
        return new EnumC68180e[]{f272738d, f272739e, f272740f, f272741g, f272742h};
    }

    public static EnumC68180e valueOf(String str) {
        return (EnumC68180e) Enum.valueOf(EnumC68180e.class, str);
    }

    public static EnumC68180e[] values() {
        return (EnumC68180e[]) f272743i.clone();
    }
}
