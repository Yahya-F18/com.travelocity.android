package qs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ss0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EmptyStateModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lqs1/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.i */
/* loaded from: classes18.dex */
public final class EnumC63000i {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC63000i f251357e = new EnumC63000i("UNAUTHENTICATED", 0);

    /* renamed from: f */
    public static final EnumC63000i f251358f = new EnumC63000i("PUSH_NOTIFICATIONS_ENABLED", 1);

    /* renamed from: g */
    public static final EnumC63000i f251359g = new EnumC63000i("PUSH_NOTIFICATIONS_DISABLED", 2);

    /* renamed from: h */
    public static final EnumC63000i f251360h = new EnumC63000i("UNKNOWN", 3);

    /* renamed from: i */
    public static final /* synthetic */ EnumC63000i[] f251361i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f251362j;

    /* compiled from: EmptyStateModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lqs1/i$a;", "", "<init>", "()V", "Lmd0/ss0;", "Lqs1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/ss0;)Lqs1/i;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.i$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: EmptyStateModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qs1.i$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90089a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f251363a;

            static {
                int[] iArr = new int[ss0.values().length];
                try {
                    iArr[ss0.f201014g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ss0.f201015h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ss0.f201016i.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ss0.f201017j.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f251363a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC63000i m196084a(@NotNull ss0 ss0Var) {
            Intrinsics.checkNotNullParameter(ss0Var, "<this>");
            int i14 = C90089a.f251363a[ss0Var.ordinal()];
            if (i14 == 1) {
                return EnumC63000i.f251359g;
            }
            if (i14 == 2) {
                return EnumC63000i.f251358f;
            }
            if (i14 == 3) {
                return EnumC63000i.f251357e;
            }
            if (i14 == 4) {
                return EnumC63000i.f251360h;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    static {
        EnumC63000i[] enumC63000iArrM196083a = m196083a();
        f251361i = enumC63000iArrM196083a;
        f251362j = EnumEntriesKt.m123683a(enumC63000iArrM196083a);
        INSTANCE = new Companion(null);
    }

    public EnumC63000i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63000i[] m196083a() {
        return new EnumC63000i[]{f251357e, f251358f, f251359g, f251360h};
    }

    public static EnumC63000i valueOf(String str) {
        return (EnumC63000i) Enum.valueOf(EnumC63000i.class, str);
    }

    public static EnumC63000i[] values() {
        return (EnumC63000i[]) f251361i.clone();
    }
}
