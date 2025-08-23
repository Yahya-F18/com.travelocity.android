package zs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.creditcard.analytics.CreditCardTrackingConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.k60;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventPageName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lzs1/b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zs1.b */
/* loaded from: classes18.dex */
public final class EnumC88500b {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC88500b f366362f = new EnumC88500b("Landing", 0, CreditCardTrackingConstants.LANDING_PAGE_NAME);

    /* renamed from: g */
    public static final EnumC88500b f366363g = new EnumC88500b("UserAccount", 1, "User Account");

    /* renamed from: h */
    public static final EnumC88500b f366364h = new EnumC88500b("Rewards", 2, "Rewards");

    /* renamed from: i */
    public static final EnumC88500b f366365i = new EnumC88500b("Home", 3, "Home");

    /* renamed from: j */
    public static final /* synthetic */ EnumC88500b[] f366366j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f366367k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    /* compiled from: EventPageName.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lzs1/b$a;", "", "<init>", "()V", "Lmd0/k60;", "accountPlacementSourcePage", "Lzs1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/k60;)Lzs1/b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zs1.b$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: EventPageName.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zs1.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90388a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f366369a;

            static {
                int[] iArr = new int[k60.values().length];
                try {
                    iArr[k60.f194160h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[k60.f194161i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f366369a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC88500b m278378a(@NotNull k60 accountPlacementSourcePage) {
            Intrinsics.checkNotNullParameter(accountPlacementSourcePage, "accountPlacementSourcePage");
            int i14 = C90388a.f366369a[accountPlacementSourcePage.ordinal()];
            if (i14 == 1) {
                return EnumC88500b.f366364h;
            }
            if (i14 != 2) {
                return null;
            }
            return EnumC88500b.f366363g;
        }

        public Companion() {
        }
    }

    static {
        EnumC88500b[] enumC88500bArrM278376a = m278376a();
        f366366j = enumC88500bArrM278376a;
        f366367k = EnumEntriesKt.m123683a(enumC88500bArrM278376a);
        INSTANCE = new Companion(null);
    }

    public EnumC88500b(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88500b[] m278376a() {
        return new EnumC88500b[]{f366362f, f366363g, f366364h, f366365i};
    }

    public static EnumC88500b valueOf(String str) {
        return (EnumC88500b) Enum.valueOf(EnumC88500b.class, str);
    }

    public static EnumC88500b[] values() {
        return (EnumC88500b[]) f366366j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
