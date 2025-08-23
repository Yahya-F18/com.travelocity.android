package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lwp3/s0;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.s0 */
/* loaded from: classes10.dex */
public final class EnumC80209s0 {

    /* renamed from: e */
    public static final EnumC80209s0 f331444e = new EnumC80209s0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0, 0);

    /* renamed from: f */
    public static final EnumC80209s0 f331445f = new EnumC80209s0("NORMAL", 1, 1);

    /* renamed from: g */
    public static final EnumC80209s0 f331446g = new EnumC80209s0("SATELLITE", 2, 2);

    /* renamed from: h */
    public static final EnumC80209s0 f331447h = new EnumC80209s0("TERRAIN", 3, 3);

    /* renamed from: i */
    public static final EnumC80209s0 f331448i = new EnumC80209s0("HYBRID", 4, 4);

    /* renamed from: j */
    public static final /* synthetic */ EnumC80209s0[] f331449j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f331450k;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    static {
        EnumC80209s0[] enumC80209s0ArrM253452a = m253452a();
        f331449j = enumC80209s0ArrM253452a;
        f331450k = EnumEntriesKt.m123683a(enumC80209s0ArrM253452a);
    }

    public EnumC80209s0(String str, int i14, int i15) {
        this.value = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC80209s0[] m253452a() {
        return new EnumC80209s0[]{f331444e, f331445f, f331446g, f331447h, f331448i};
    }

    public static EnumC80209s0 valueOf(String str) {
        return (EnumC80209s0) Enum.valueOf(EnumC80209s0.class, str);
    }

    public static EnumC80209s0[] values() {
        return (EnumC80209s0[]) f331449j.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
