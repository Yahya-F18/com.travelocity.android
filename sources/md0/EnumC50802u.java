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
/* compiled from: ActiveState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/u;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.u */
/* loaded from: classes17.dex */
public final class EnumC50802u {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201872f;

    /* renamed from: g */
    public static final EnumC50802u f201873g = new EnumC50802u("ACTIVE", 0, "ACTIVE");

    /* renamed from: h */
    public static final EnumC50802u f201874h = new EnumC50802u("INACTIVE", 1, "INACTIVE");

    /* renamed from: i */
    public static final EnumC50802u f201875i = new EnumC50802u("UNKNOWN", 2, "UNKNOWN");

    /* renamed from: j */
    public static final EnumC50802u f201876j = new EnumC50802u("USED", 3, "USED");

    /* renamed from: k */
    public static final EnumC50802u f201877k = new EnumC50802u("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC50802u[] f201878l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f201879m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActiveState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/u$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/u;", "b", "(Ljava/lang/String;)Lmd0/u;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158865a() {
            return EnumC50802u.f201872f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50802u m158866b(@NotNull String rawValue) {
            EnumC50802u next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50802u> it = EnumC50802u.m158863i().iterator();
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
            EnumC50802u enumC50802u = next;
            return enumC50802u == null ? EnumC50802u.f201877k : enumC50802u;
        }

        public Companion() {
        }
    }

    static {
        EnumC50802u[] enumC50802uArrM158861a = m158861a();
        f201878l = enumC50802uArrM158861a;
        f201879m = EnumEntriesKt.m123683a(enumC50802uArrM158861a);
        INSTANCE = new Companion(null);
        f201872f = new C46474g0("ActiveState", C41063f.m123530q("ACTIVE", "INACTIVE", "UNKNOWN", "USED"));
    }

    public EnumC50802u(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50802u[] m158861a() {
        return new EnumC50802u[]{f201873g, f201874h, f201875i, f201876j, f201877k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50802u> m158863i() {
        return f201879m;
    }

    public static EnumC50802u valueOf(String str) {
        return (EnumC50802u) Enum.valueOf(EnumC50802u.class, str);
    }

    public static EnumC50802u[] values() {
        return (EnumC50802u[]) f201878l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
