package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BookingServicingChangeViews.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qp;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qp */
/* loaded from: classes17.dex */
public final class EnumC50124qp {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198528f;

    /* renamed from: g */
    public static final EnumC50124qp f198529g = new EnumC50124qp("CHANGE_FORM", 0, "CHANGE_FORM");

    /* renamed from: h */
    public static final EnumC50124qp f198530h = new EnumC50124qp("UNKNOWN__", 1, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC50124qp[] f198531i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f198532j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingChangeViews.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qp$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qp;", "b", "(Ljava/lang/String;)Lmd0/qp;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156320a() {
            return EnumC50124qp.f198528f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50124qp m156321b(@NotNull String rawValue) {
            EnumC50124qp next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50124qp> it = EnumC50124qp.m156318i().iterator();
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
            EnumC50124qp enumC50124qp = next;
            return enumC50124qp == null ? EnumC50124qp.f198530h : enumC50124qp;
        }

        public Companion() {
        }
    }

    static {
        EnumC50124qp[] enumC50124qpArrM156316a = m156316a();
        f198531i = enumC50124qpArrM156316a;
        f198532j = EnumEntriesKt.m123683a(enumC50124qpArrM156316a);
        INSTANCE = new Companion(null);
        f198528f = new C46474g0("BookingServicingChangeViews", C41062e.m123518e("CHANGE_FORM"));
    }

    public EnumC50124qp(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50124qp[] m156316a() {
        return new EnumC50124qp[]{f198529g, f198530h};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50124qp> m156318i() {
        return f198532j;
    }

    public static EnumC50124qp valueOf(String str) {
        return (EnumC50124qp) Enum.valueOf(EnumC50124qp.class, str);
    }

    public static EnumC50124qp[] values() {
        return (EnumC50124qp[]) f198531i.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
