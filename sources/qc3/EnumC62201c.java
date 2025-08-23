package qc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lqc3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.c */
/* loaded from: classes7.dex */
public final class EnumC62201c {

    /* renamed from: d */
    public static final EnumC62201c f247586d = new EnumC62201c("CONTAIN", 0);

    /* renamed from: e */
    public static final EnumC62201c f247587e = new EnumC62201c("COVER", 1);

    /* renamed from: f */
    public static final EnumC62201c f247588f = new EnumC62201c("INSIDE", 2);

    /* renamed from: g */
    public static final EnumC62201c f247589g = new EnumC62201c("FILL_BOUNDS", 3);

    /* renamed from: h */
    public static final EnumC62201c f247590h = new EnumC62201c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC62201c[] f247591i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f247592j;

    static {
        EnumC62201c[] enumC62201cArrM193787a = m193787a();
        f247591i = enumC62201cArrM193787a;
        f247592j = EnumEntriesKt.m123683a(enumC62201cArrM193787a);
    }

    public EnumC62201c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62201c[] m193787a() {
        return new EnumC62201c[]{f247586d, f247587e, f247588f, f247589g, f247590h};
    }

    public static EnumC62201c valueOf(String str) {
        return (EnumC62201c) Enum.valueOf(EnumC62201c.class, str);
    }

    public static EnumC62201c[] values() {
        return (EnumC62201c[]) f247591i.clone();
    }
}
