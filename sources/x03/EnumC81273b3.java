package x03;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MigrationFlowIdentifier.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lx03/b3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.b3 */
/* loaded from: classes3.dex */
public final class EnumC81273b3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335610f;

    /* renamed from: g */
    public static final EnumC81273b3 f335611g = new EnumC81273b3("EMAIL_OTP", 0, "EMAIL_OTP");

    /* renamed from: h */
    public static final EnumC81273b3 f335612h = new EnumC81273b3(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: i */
    public static final EnumC81273b3 f335613i = new EnumC81273b3(MFADialogViewModel.PASSWORD, 2, MFADialogViewModel.PASSWORD);

    /* renamed from: j */
    public static final EnumC81273b3 f335614j = new EnumC81273b3("PRE_OI_SIGNIN", 3, "PRE_OI_SIGNIN");

    /* renamed from: k */
    public static final EnumC81273b3 f335615k = new EnumC81273b3("PROFILE_DETAIL", 4, "PROFILE_DETAIL");

    /* renamed from: l */
    public static final EnumC81273b3 f335616l = new EnumC81273b3("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC81273b3[] f335617m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f335618n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: MigrationFlowIdentifier.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/b3$a;", "", "<init>", "()V", "", "rawValue", "Lx03/b3;", "b", "(Ljava/lang/String;)Lx03/b3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.b3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m256976a() {
            return EnumC81273b3.f335610f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81273b3 m256977b(@NotNull String rawValue) {
            EnumC81273b3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81273b3> it = EnumC81273b3.m256974i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            EnumC81273b3 enumC81273b3 = next;
            return enumC81273b3 == null ? EnumC81273b3.f335616l : enumC81273b3;
        }

        public Companion() {
        }
    }

    static {
        EnumC81273b3[] enumC81273b3ArrM256972a = m256972a();
        f335617m = enumC81273b3ArrM256972a;
        f335618n = EnumEntriesKt.m123683a(enumC81273b3ArrM256972a);
        INSTANCE = new Companion(null);
        f335610f = new C46474g0("MigrationFlowIdentifier", C41063f.m123530q("EMAIL_OTP", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, MFADialogViewModel.PASSWORD, "PRE_OI_SIGNIN", "PROFILE_DETAIL"));
    }

    public EnumC81273b3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81273b3[] m256972a() {
        return new EnumC81273b3[]{f335611g, f335612h, f335613i, f335614j, f335615k, f335616l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81273b3> m256974i() {
        return f335618n;
    }

    public static EnumC81273b3 valueOf(String str) {
        return (EnumC81273b3) Enum.valueOf(EnumC81273b3.class, str);
    }

    public static EnumC81273b3[] values() {
        return (EnumC81273b3[]) f335617m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
