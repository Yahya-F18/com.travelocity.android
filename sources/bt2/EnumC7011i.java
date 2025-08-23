package bt2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelContentTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lbt2/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bt2.i */
/* loaded from: classes2.dex */
public final class EnumC7011i {

    /* renamed from: d */
    public static final EnumC7011i f36598d = new EnumC7011i("One", 0);

    /* renamed from: e */
    public static final EnumC7011i f36599e = new EnumC7011i("Two", 1);

    /* renamed from: f */
    public static final EnumC7011i f36600f = new EnumC7011i("Header", 2);

    /* renamed from: g */
    public static final EnumC7011i f36601g = new EnumC7011i("SubHeader", 3);

    /* renamed from: h */
    public static final EnumC7011i f36602h = new EnumC7011i("CenteredCard", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC7011i[] f36603i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f36604j;

    static {
        EnumC7011i[] enumC7011iArrM29886a = m29886a();
        f36603i = enumC7011iArrM29886a;
        f36604j = EnumEntriesKt.m123683a(enumC7011iArrM29886a);
    }

    public EnumC7011i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7011i[] m29886a() {
        return new EnumC7011i[]{f36598d, f36599e, f36600f, f36601g, f36602h};
    }

    public static EnumC7011i valueOf(String str) {
        return (EnumC7011i) Enum.valueOf(EnumC7011i.class, str);
    }

    public static EnumC7011i[] values() {
        return (EnumC7011i[]) f36603i.clone();
    }
}
