package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesErrorType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.i */
/* loaded from: classes2.dex */
public final class EnumC45076i {

    /* renamed from: d */
    public static final EnumC45076i f181056d = new EnumC45076i("ORIGIN_LOCATION_EMPTY", 0);

    /* renamed from: e */
    public static final EnumC45076i f181057e = new EnumC45076i("ORIGIN_LOCATION_MIN_LENGTH", 1);

    /* renamed from: f */
    public static final EnumC45076i f181058f = new EnumC45076i("DESTINATION_LOCATION_EMPTY", 2);

    /* renamed from: g */
    public static final EnumC45076i f181059g = new EnumC45076i("DESTINATION_LOCATION_MIN_LENGTH", 3);

    /* renamed from: h */
    public static final EnumC45076i f181060h = new EnumC45076i("SAME_LOCATION", 4);

    /* renamed from: i */
    public static final EnumC45076i f181061i = new EnumC45076i("DATE_PICKER_EMPTY", 5);

    /* renamed from: j */
    public static final EnumC45076i f181062j = new EnumC45076i("DATE_PICKER_MAX_DAYS", 6);

    /* renamed from: k */
    public static final EnumC45076i f181063k = new EnumC45076i("SAME_DATE", 7);

    /* renamed from: l */
    public static final EnumC45076i f181064l = new EnumC45076i("PARTIAL_STAY_DATE_LIMIT", 8);

    /* renamed from: m */
    public static final EnumC45076i f181065m = new EnumC45076i("PARTIAL_STAY_DATE_PICKER_EMPTY", 9);

    /* renamed from: n */
    public static final EnumC45076i f181066n = new EnumC45076i("PARTIAL_STAY_DATE_PICKER_MAX_DAYS", 10);

    /* renamed from: o */
    public static final EnumC45076i f181067o = new EnumC45076i("PARTIAL_STAY_SAME_DATE", 11);

    /* renamed from: p */
    public static final /* synthetic */ EnumC45076i[] f181068p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f181069q;

    static {
        EnumC45076i[] enumC45076iArrM142220a = m142220a();
        f181068p = enumC45076iArrM142220a;
        f181069q = EnumEntriesKt.m123683a(enumC45076iArrM142220a);
    }

    public EnumC45076i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45076i[] m142220a() {
        return new EnumC45076i[]{f181056d, f181057e, f181058f, f181059g, f181060h, f181061i, f181062j, f181063k, f181064l, f181065m, f181066n, f181067o};
    }

    public static EnumC45076i valueOf(String str) {
        return (EnumC45076i) Enum.valueOf(EnumC45076i.class, str);
    }

    public static EnumC45076i[] values() {
        return (EnumC45076i[]) f181068p.clone();
    }
}
