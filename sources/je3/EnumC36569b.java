package je3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamProgressBarRadial.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lje3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "components-loyalty-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: je3.b */
/* loaded from: classes8.dex */
public final class EnumC36569b {

    /* renamed from: d */
    public static final EnumC36569b f140303d = new EnumC36569b("PRIMARY", 0);

    /* renamed from: e */
    public static final EnumC36569b f140304e = new EnumC36569b("SECONDARY", 1);

    /* renamed from: f */
    public static final EnumC36569b f140305f = new EnumC36569b("BACKGROUND", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC36569b[] f140306g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f140307h;

    static {
        EnumC36569b[] enumC36569bArrM109238a = m109238a();
        f140306g = enumC36569bArrM109238a;
        f140307h = EnumEntriesKt.m123683a(enumC36569bArrM109238a);
    }

    public EnumC36569b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36569b[] m109238a() {
        return new EnumC36569b[]{f140303d, f140304e, f140305f};
    }

    public static EnumC36569b valueOf(String str) {
        return (EnumC36569b) Enum.valueOf(EnumC36569b.class, str);
    }

    public static EnumC36569b[] values() {
        return (EnumC36569b[]) f140306g.clone();
    }
}
