package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ln12/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.f */
/* loaded from: classes19.dex */
public final class EnumC53584f {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC53584f f214629e = new EnumC53584f("ENTRY", 0);

    /* renamed from: f */
    public static final EnumC53584f f214630f = new EnumC53584f("TRIVIA", 1);

    /* renamed from: g */
    public static final EnumC53584f f214631g = new EnumC53584f("SHARE", 2);

    /* renamed from: h */
    public static final EnumC53584f f214632h = new EnumC53584f("UNKNOWN", 3);

    /* renamed from: i */
    public static final /* synthetic */ EnumC53584f[] f214633i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f214634j;

    /* compiled from: SweepstakesDashboardData.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln12/f$a;", "", "<init>", "()V", "", "string", "Ln12/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ln12/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n12.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC53584f m167950a(String string) {
            if (string != null) {
                int iHashCode = string.hashCode();
                if (iHashCode != -1812130173) {
                    if (iHashCode != 66130002) {
                        if (iHashCode == 78862271 && string.equals("SHARE")) {
                            return EnumC53584f.f214631g;
                        }
                    } else if (string.equals("ENTRY")) {
                        return EnumC53584f.f214629e;
                    }
                } else if (string.equals("TRIVIA")) {
                    return EnumC53584f.f214630f;
                }
            }
            return EnumC53584f.f214632h;
        }

        public Companion() {
        }
    }

    static {
        EnumC53584f[] enumC53584fArrM167949a = m167949a();
        f214633i = enumC53584fArrM167949a;
        f214634j = EnumEntriesKt.m123683a(enumC53584fArrM167949a);
        INSTANCE = new Companion(null);
    }

    public EnumC53584f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53584f[] m167949a() {
        return new EnumC53584f[]{f214629e, f214630f, f214631g, f214632h};
    }

    public static EnumC53584f valueOf(String str) {
        return (EnumC53584f) Enum.valueOf(EnumC53584f.class, str);
    }

    public static EnumC53584f[] values() {
        return (EnumC53584f[]) f214633i.clone();
    }
}
