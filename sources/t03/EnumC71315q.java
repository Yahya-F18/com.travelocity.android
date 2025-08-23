package t03;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ULRefreshAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lt03/q;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.q */
/* loaded from: classes3.dex */
public final class EnumC71315q {

    /* renamed from: d */
    public static final EnumC71315q f285720d = new EnumC71315q("LOGOUT", 0);

    /* renamed from: e */
    public static final EnumC71315q f285721e = new EnumC71315q(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC71315q[] f285722f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f285723g;

    static {
        EnumC71315q[] enumC71315qArrM223017a = m223017a();
        f285722f = enumC71315qArrM223017a;
        f285723g = EnumEntriesKt.m123683a(enumC71315qArrM223017a);
    }

    public EnumC71315q(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71315q[] m223017a() {
        return new EnumC71315q[]{f285720d, f285721e};
    }

    public static EnumC71315q valueOf(String str) {
        return (EnumC71315q) Enum.valueOf(EnumC71315q.class, str);
    }

    public static EnumC71315q[] values() {
        return (EnumC71315q[]) f285722f.clone();
    }
}
