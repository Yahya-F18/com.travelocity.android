package ro2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullScreenComponentConfig.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lro2/l;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.l */
/* loaded from: classes2.dex */
public final class EnumC65778l {

    /* renamed from: d */
    public static final EnumC65778l f264226d = new EnumC65778l("ORIGIN", 0);

    /* renamed from: e */
    public static final EnumC65778l f264227e = new EnumC65778l("DESTINATION", 1);

    /* renamed from: f */
    public static final EnumC65778l f264228f = new EnumC65778l(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC65778l[] f264229g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f264230h;

    static {
        EnumC65778l[] enumC65778lArrM206441a = m206441a();
        f264229g = enumC65778lArrM206441a;
        f264230h = EnumEntriesKt.m123683a(enumC65778lArrM206441a);
    }

    public EnumC65778l(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65778l[] m206441a() {
        return new EnumC65778l[]{f264226d, f264227e, f264228f};
    }

    public static EnumC65778l valueOf(String str) {
        return (EnumC65778l) Enum.valueOf(EnumC65778l.class, str);
    }

    public static EnumC65778l[] values() {
        return (EnumC65778l[]) f264229g.clone();
    }
}
