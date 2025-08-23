package rd2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingImageAnalyticsConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lrd2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rd2.b */
/* loaded from: classes19.dex */
public final class EnumC64058b {

    /* renamed from: d */
    public static final EnumC64058b f255501d = new EnumC64058b(MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, 0);

    /* renamed from: e */
    public static final EnumC64058b f255502e = new EnumC64058b(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, 1);

    /* renamed from: f */
    public static final EnumC64058b f255503f = new EnumC64058b("THUMBNAIL_CARD_CLICK", 2);

    /* renamed from: g */
    public static final EnumC64058b f255504g = new EnumC64058b("CAROUSEL_SWIPE", 3);

    /* renamed from: h */
    public static final EnumC64058b f255505h = new EnumC64058b("UNKNOWN", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC64058b[] f255506i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f255507j;

    static {
        EnumC64058b[] enumC64058bArrM199228a = m199228a();
        f255506i = enumC64058bArrM199228a;
        f255507j = EnumEntriesKt.m123683a(enumC64058bArrM199228a);
    }

    public EnumC64058b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC64058b[] m199228a() {
        return new EnumC64058b[]{f255501d, f255502e, f255503f, f255504g, f255505h};
    }

    public static EnumC64058b valueOf(String str) {
        return (EnumC64058b) Enum.valueOf(EnumC64058b.class, str);
    }

    public static EnumC64058b[] values() {
        return (EnumC64058b[]) f255506i.clone();
    }
}
