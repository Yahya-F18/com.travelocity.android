package mq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ScreenMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lmq2/f1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq2.f1 */
/* loaded from: classes2.dex */
public final class EnumC53046f1 {

    /* renamed from: d */
    public static final EnumC53046f1 f212769d = new EnumC53046f1("MAIN", 0);

    /* renamed from: e */
    public static final EnumC53046f1 f212770e = new EnumC53046f1("LOCATION_ORIGIN", 1);

    /* renamed from: f */
    public static final EnumC53046f1 f212771f = new EnumC53046f1("LOCATION_DESTINATION", 2);

    /* renamed from: g */
    public static final EnumC53046f1 f212772g = new EnumC53046f1("DATE_SELECTOR", 3);

    /* renamed from: h */
    public static final EnumC53046f1 f212773h = new EnumC53046f1("TRAVELER_SELECTOR", 4);

    /* renamed from: i */
    public static final EnumC53046f1 f212774i = new EnumC53046f1("PARTIAL_STAY_DATE_SELECTOR", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC53046f1[] f212775j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f212776k;

    static {
        EnumC53046f1[] enumC53046f1ArrM166582a = m166582a();
        f212775j = enumC53046f1ArrM166582a;
        f212776k = EnumEntriesKt.m123683a(enumC53046f1ArrM166582a);
    }

    public EnumC53046f1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53046f1[] m166582a() {
        return new EnumC53046f1[]{f212769d, f212770e, f212771f, f212772g, f212773h, f212774i};
    }

    public static EnumC53046f1 valueOf(String str) {
        return (EnumC53046f1) Enum.valueOf(EnumC53046f1.class, str);
    }

    public static EnumC53046f1[] values() {
        return (EnumC53046f1[]) f212775j.clone();
    }
}
