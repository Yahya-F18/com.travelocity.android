package gh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewsListItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lgh2/h5;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gh2.h5 */
/* loaded from: classes19.dex */
public final class EnumC30019h5 {

    /* renamed from: d */
    public static final EnumC30019h5 f112024d = new EnumC30019h5("STANDBY", 0);

    /* renamed from: e */
    public static final EnumC30019h5 f112025e = new EnumC30019h5("LOADING", 1);

    /* renamed from: f */
    public static final EnumC30019h5 f112026f = new EnumC30019h5("TRANSLATED_SHOW", 2);

    /* renamed from: g */
    public static final EnumC30019h5 f112027g = new EnumC30019h5("TRANSLATED_HIDE", 3);

    /* renamed from: h */
    public static final EnumC30019h5 f112028h = new EnumC30019h5("ERROR", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC30019h5[] f112029i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f112030j;

    static {
        EnumC30019h5[] enumC30019h5ArrM89588a = m89588a();
        f112029i = enumC30019h5ArrM89588a;
        f112030j = EnumEntriesKt.m123683a(enumC30019h5ArrM89588a);
    }

    public EnumC30019h5(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30019h5[] m89588a() {
        return new EnumC30019h5[]{f112024d, f112025e, f112026f, f112027g, f112028h};
    }

    public static EnumC30019h5 valueOf(String str) {
        return (EnumC30019h5) Enum.valueOf(EnumC30019h5.class, str);
    }

    public static EnumC30019h5[] values() {
        return (EnumC30019h5[]) f112029i.clone();
    }
}
