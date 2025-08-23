package fe3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamThemedRateTemplate.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lfe3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe3.b */
/* loaded from: classes8.dex */
public final class EnumC27056b {

    /* renamed from: d */
    public static final EnumC27056b f99197d = new EnumC27056b("DATE", 0);

    /* renamed from: e */
    public static final EnumC27056b f99198e = new EnumC27056b("DATE_AND_TEXT", 1);

    /* renamed from: f */
    public static final EnumC27056b f99199f = new EnumC27056b("DATE_AND_THEMED_TEXT", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC27056b[] f99200g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f99201h;

    static {
        EnumC27056b[] enumC27056bArrM80313a = m80313a();
        f99200g = enumC27056bArrM80313a;
        f99201h = EnumEntriesKt.m123683a(enumC27056bArrM80313a);
    }

    public EnumC27056b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27056b[] m80313a() {
        return new EnumC27056b[]{f99197d, f99198e, f99199f};
    }

    public static EnumC27056b valueOf(String str) {
        return (EnumC27056b) Enum.valueOf(EnumC27056b.class, str);
    }

    public static EnumC27056b[] values() {
        return (EnumC27056b[]) f99200g.clone();
    }
}
