package md0;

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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/pk;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.pk */
/* loaded from: classes17.dex */
public final class EnumC49889pk {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197798f;

    /* renamed from: g */
    public static final EnumC49889pk f197799g = new EnumC49889pk("DEBUG", 0, "DEBUG");

    /* renamed from: h */
    public static final EnumC49889pk f197800h = new EnumC49889pk(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: i */
    public static final EnumC49889pk f197801i = new EnumC49889pk("PREVIEW", 2, "PREVIEW");

    /* renamed from: j */
    public static final EnumC49889pk f197802j = new EnumC49889pk("RELEASED", 3, "RELEASED");

    /* renamed from: k */
    public static final EnumC49889pk f197803k = new EnumC49889pk("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC49889pk[] f197804l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197805m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AlterMode.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/pk$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/pk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/pk;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.pk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC49889pk m155684a(@NotNull String rawValue) {
            EnumC49889pk next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49889pk> it = EnumC49889pk.m155682b().iterator();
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
            EnumC49889pk enumC49889pk = next;
            return enumC49889pk == null ? EnumC49889pk.f197803k : enumC49889pk;
        }

        public Companion() {
        }
    }

    static {
        EnumC49889pk[] enumC49889pkArrM155681a = m155681a();
        f197804l = enumC49889pkArrM155681a;
        f197805m = EnumEntriesKt.m123683a(enumC49889pkArrM155681a);
        INSTANCE = new Companion(null);
        f197798f = new C46474g0("AlterMode", C41063f.m123530q("DEBUG", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PREVIEW", "RELEASED"));
    }

    public EnumC49889pk(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49889pk[] m155681a() {
        return new EnumC49889pk[]{f197799g, f197800h, f197801i, f197802j, f197803k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC49889pk> m155682b() {
        return f197805m;
    }

    public static EnumC49889pk valueOf(String str) {
        return (EnumC49889pk) Enum.valueOf(EnumC49889pk.class, str);
    }

    public static EnumC49889pk[] values() {
        return (EnumC49889pk[]) f197804l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
