package md0;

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
/* compiled from: AffiliatesCheckFailureType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/p7;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.p7 */
/* loaded from: classes17.dex */
public final class EnumC49815p7 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197533f;

    /* renamed from: g */
    public static final EnumC49815p7 f197534g = new EnumC49815p7("PARTNER_NOT_LINKED", 0, "PARTNER_NOT_LINKED");

    /* renamed from: h */
    public static final EnumC49815p7 f197535h = new EnumC49815p7("STATUS_NOT_APPROVED", 1, "STATUS_NOT_APPROVED");

    /* renamed from: i */
    public static final EnumC49815p7 f197536i = new EnumC49815p7("TOOL_DISABLED", 2, "TOOL_DISABLED");

    /* renamed from: j */
    public static final EnumC49815p7 f197537j = new EnumC49815p7("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC49815p7[] f197538k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f197539l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AffiliatesCheckFailureType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/p7$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/p7;", "b", "(Ljava/lang/String;)Lmd0/p7;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.p7$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155443a() {
            return EnumC49815p7.f197533f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC49815p7 m155444b(@NotNull String rawValue) {
            EnumC49815p7 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49815p7> it = EnumC49815p7.m155441i().iterator();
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
            EnumC49815p7 enumC49815p7 = next;
            return enumC49815p7 == null ? EnumC49815p7.f197537j : enumC49815p7;
        }

        public Companion() {
        }
    }

    static {
        EnumC49815p7[] enumC49815p7ArrM155439a = m155439a();
        f197538k = enumC49815p7ArrM155439a;
        f197539l = EnumEntriesKt.m123683a(enumC49815p7ArrM155439a);
        INSTANCE = new Companion(null);
        f197533f = new C46474g0("AffiliatesCheckFailureType", C41063f.m123530q("PARTNER_NOT_LINKED", "STATUS_NOT_APPROVED", "TOOL_DISABLED"));
    }

    public EnumC49815p7(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49815p7[] m155439a() {
        return new EnumC49815p7[]{f197534g, f197535h, f197536i, f197537j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC49815p7> m155441i() {
        return f197539l;
    }

    public static EnumC49815p7 valueOf(String str) {
        return (EnumC49815p7) Enum.valueOf(EnumC49815p7.class, str);
    }

    public static EnumC49815p7[] values() {
        return (EnumC49815p7[]) f197538k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
