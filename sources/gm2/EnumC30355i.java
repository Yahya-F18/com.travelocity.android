package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lgm2/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.i */
/* loaded from: classes2.dex */
public final class EnumC30355i {

    /* renamed from: d */
    public static final EnumC30355i f113565d = new EnumC30355i("LIST_IMPRESSION", 0);

    /* renamed from: e */
    public static final EnumC30355i f113566e = new EnumC30355i("THUMBNAIL_CLICK", 1);

    /* renamed from: f */
    public static final EnumC30355i f113567f = new EnumC30355i("GALLERY_LIST_IMPRESSION", 2);

    /* renamed from: g */
    public static final EnumC30355i f113568g = new EnumC30355i("GALLERY_FILTER_CLICK", 3);

    /* renamed from: h */
    public static final EnumC30355i f113569h = new EnumC30355i("GALLERY_LIST_TYPE_CHANGE", 4);

    /* renamed from: i */
    public static final EnumC30355i f113570i = new EnumC30355i("CHEVRON_ICON_CLICK", 5);

    /* renamed from: j */
    public static final EnumC30355i f113571j = new EnumC30355i("CAROUSEL_SWIPE", 6);

    /* renamed from: k */
    public static final EnumC30355i f113572k = new EnumC30355i("UNKNOWN", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC30355i[] f113573l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f113574m;

    static {
        EnumC30355i[] enumC30355iArrM90691a = m90691a();
        f113573l = enumC30355iArrM90691a;
        f113574m = EnumEntriesKt.m123683a(enumC30355iArrM90691a);
    }

    public EnumC30355i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30355i[] m90691a() {
        return new EnumC30355i[]{f113565d, f113566e, f113567f, f113568g, f113569h, f113570i, f113571j, f113572k};
    }

    public static EnumC30355i valueOf(String str) {
        return (EnumC30355i) Enum.valueOf(EnumC30355i.class, str);
    }

    public static EnumC30355i[] values() {
        return (EnumC30355i[]) f113573l.clone();
    }
}
