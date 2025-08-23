package ge3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UtilityStandardBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lge3/b;", "", "Lge3/a;", "theme", "<init>", "(Ljava/lang/String;ILge3/a;)V", "d", "Lge3/a;", "b", "()Lge3/a;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge3.b */
/* loaded from: classes8.dex */
public final class EnumC29778b {

    /* renamed from: e */
    public static final EnumC29778b f111082e = new EnumC29778b("UtilityExtraHigh", 0, EnumC29777a.f111069g);

    /* renamed from: f */
    public static final EnumC29778b f111083f = new EnumC29778b("UtilityHigh", 1, EnumC29777a.f111070h);

    /* renamed from: g */
    public static final EnumC29778b f111084g = new EnumC29778b("UtilityMiddle", 2, EnumC29777a.f111071i);

    /* renamed from: h */
    public static final EnumC29778b f111085h = new EnumC29778b("UtilityLow", 3, EnumC29777a.f111072j);

    /* renamed from: i */
    public static final EnumC29778b f111086i = new EnumC29778b("UtilityGlobalExtraHigh", 4, EnumC29777a.f111073k);

    /* renamed from: j */
    public static final EnumC29778b f111087j = new EnumC29778b("UtilityGlobalHigh", 5, EnumC29777a.f111074l);

    /* renamed from: k */
    public static final EnumC29778b f111088k = new EnumC29778b("UtilityGlobalMiddle", 6, EnumC29777a.f111075m);

    /* renamed from: l */
    public static final EnumC29778b f111089l = new EnumC29778b("UtilityGlobalLow", 7, EnumC29777a.f111076n);

    /* renamed from: m */
    public static final /* synthetic */ EnumC29778b[] f111090m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f111091n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC29777a theme;

    static {
        EnumC29778b[] enumC29778bArrM88828a = m88828a();
        f111090m = enumC29778bArrM88828a;
        f111091n = EnumEntriesKt.m123683a(enumC29778bArrM88828a);
    }

    public EnumC29778b(String str, int i14, EnumC29777a enumC29777a) {
        this.theme = enumC29777a;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29778b[] m88828a() {
        return new EnumC29778b[]{f111082e, f111083f, f111084g, f111085h, f111086i, f111087j, f111088k, f111089l};
    }

    public static EnumC29778b valueOf(String str) {
        return (EnumC29778b) Enum.valueOf(EnumC29778b.class, str);
    }

    public static EnumC29778b[] values() {
        return (EnumC29778b[]) f111090m.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC29777a getTheme() {
        return this.theme;
    }
}
