package x03;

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
/* compiled from: AlterMode.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lx03/b;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.b */
/* loaded from: classes3.dex */
public final class EnumC81269b {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335592f;

    /* renamed from: g */
    public static final EnumC81269b f335593g = new EnumC81269b("DEBUG", 0, "DEBUG");

    /* renamed from: h */
    public static final EnumC81269b f335594h = new EnumC81269b(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: i */
    public static final EnumC81269b f335595i = new EnumC81269b("PREVIEW", 2, "PREVIEW");

    /* renamed from: j */
    public static final EnumC81269b f335596j = new EnumC81269b("RELEASED", 3, "RELEASED");

    /* renamed from: k */
    public static final EnumC81269b f335597k = new EnumC81269b("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC81269b[] f335598l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f335599m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AlterMode.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx03/b$a;", "", "<init>", "()V", "", "rawValue", "Lx03/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lx03/b;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC81269b m256963a(@NotNull String rawValue) {
            EnumC81269b next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81269b> it = EnumC81269b.m256961b().iterator();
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
            EnumC81269b enumC81269b = next;
            return enumC81269b == null ? EnumC81269b.f335597k : enumC81269b;
        }

        public Companion() {
        }
    }

    static {
        EnumC81269b[] enumC81269bArrM256960a = m256960a();
        f335598l = enumC81269bArrM256960a;
        f335599m = EnumEntriesKt.m123683a(enumC81269bArrM256960a);
        INSTANCE = new Companion(null);
        f335592f = new C46474g0("AlterMode", C41063f.m123530q("DEBUG", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PREVIEW", "RELEASED"));
    }

    public EnumC81269b(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81269b[] m256960a() {
        return new EnumC81269b[]{f335593g, f335594h, f335595i, f335596j, f335597k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC81269b> m256961b() {
        return f335599m;
    }

    public static EnumC81269b valueOf(String str) {
        return (EnumC81269b) Enum.valueOf(EnumC81269b.class, str);
    }

    public static EnumC81269b[] values() {
        return (EnumC81269b[]) f335598l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
