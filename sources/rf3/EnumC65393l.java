package rf3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RangeIndicatorData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lrf3/l;", "", "", "segmentTheme", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf3.l */
/* loaded from: classes6.dex */
public final class EnumC65393l {

    /* renamed from: e */
    public static final EnumC65393l f262050e = new EnumC65393l("NEGATIVE", 0, C18376R.color.range_indicator__segment__negative__background_color);

    /* renamed from: f */
    public static final EnumC65393l f262051f = new EnumC65393l("NEUTRAL", 1, C18376R.color.range_indicator__segment__neutral__background_color);

    /* renamed from: g */
    public static final EnumC65393l f262052g = new EnumC65393l("POSITIVE", 2, C18376R.color.range_indicator__segment__positive__background_color);

    /* renamed from: h */
    public static final EnumC65393l f262053h = new EnumC65393l("VERY_POSITIVE", 3, C18376R.color.range_indicator__segment__very_positive__background_color);

    /* renamed from: i */
    public static final /* synthetic */ EnumC65393l[] f262054i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f262055j;

    /* renamed from: d, reason: from kotlin metadata */
    public final int segmentTheme;

    static {
        EnumC65393l[] enumC65393lArrM204590a = m204590a();
        f262054i = enumC65393lArrM204590a;
        f262055j = EnumEntriesKt.m123683a(enumC65393lArrM204590a);
    }

    public EnumC65393l(String str, int i14, int i15) {
        this.segmentTheme = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65393l[] m204590a() {
        return new EnumC65393l[]{f262050e, f262051f, f262052g, f262053h};
    }

    public static EnumC65393l valueOf(String str) {
        return (EnumC65393l) Enum.valueOf(EnumC65393l.class, str);
    }

    public static EnumC65393l[] values() {
        return (EnumC65393l[]) f262054i.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getSegmentTheme() {
        return this.segmentTheme;
    }
}
