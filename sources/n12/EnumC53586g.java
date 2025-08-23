package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ln12/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.g */
/* loaded from: classes19.dex */
public final class EnumC53586g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC53586g f214636e = new EnumC53586g("COMPLETED", 0);

    /* renamed from: f */
    public static final EnumC53586g f214637f = new EnumC53586g("NOT_STARTED", 1);

    /* renamed from: g */
    public static final /* synthetic */ EnumC53586g[] f214638g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f214639h;

    /* compiled from: SweepstakesDashboardData.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln12/g$a;", "", "<init>", "()V", "", "string", "Ln12/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ln12/g;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n12.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC53586g m167952a(String string) {
            return Intrinsics.m123810e(string, "info") ? EnumC53586g.f214637f : EnumC53586g.f214636e;
        }

        public Companion() {
        }
    }

    static {
        EnumC53586g[] enumC53586gArrM167951a = m167951a();
        f214638g = enumC53586gArrM167951a;
        f214639h = EnumEntriesKt.m123683a(enumC53586gArrM167951a);
        INSTANCE = new Companion(null);
    }

    public EnumC53586g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53586g[] m167951a() {
        return new EnumC53586g[]{f214636e, f214637f};
    }

    public static EnumC53586g valueOf(String str) {
        return (EnumC53586g) Enum.valueOf(EnumC53586g.class, str);
    }

    public static EnumC53586g[] values() {
        return (EnumC53586g[]) f214638g.clone();
    }
}
