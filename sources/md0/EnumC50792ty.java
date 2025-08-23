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
/* compiled from: CardStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ty;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ty */
/* loaded from: classes17.dex */
public final class EnumC50792ty {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201841f;

    /* renamed from: g */
    public static final EnumC50792ty f201842g = new EnumC50792ty("NOT_UPGRADED", 0, "NOT_UPGRADED");

    /* renamed from: h */
    public static final EnumC50792ty f201843h = new EnumC50792ty("REFUNDABLE", 1, "REFUNDABLE");

    /* renamed from: i */
    public static final EnumC50792ty f201844i = new EnumC50792ty("UPDATED", 2, "UPDATED");

    /* renamed from: j */
    public static final EnumC50792ty f201845j = new EnumC50792ty("UPGRADED", 3, "UPGRADED");

    /* renamed from: k */
    public static final EnumC50792ty f201846k = new EnumC50792ty("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC50792ty[] f201847l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f201848m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CardStatus.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ty$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ty;", "b", "(Ljava/lang/String;)Lmd0/ty;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ty$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158836a() {
            return EnumC50792ty.f201841f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50792ty m158837b(@NotNull String rawValue) {
            EnumC50792ty next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50792ty> it = EnumC50792ty.m158834i().iterator();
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
            EnumC50792ty enumC50792ty = next;
            return enumC50792ty == null ? EnumC50792ty.f201846k : enumC50792ty;
        }

        public Companion() {
        }
    }

    static {
        EnumC50792ty[] enumC50792tyArrM158832a = m158832a();
        f201847l = enumC50792tyArrM158832a;
        f201848m = EnumEntriesKt.m123683a(enumC50792tyArrM158832a);
        INSTANCE = new Companion(null);
        f201841f = new C46474g0("CardStatus", C41063f.m123530q("NOT_UPGRADED", "REFUNDABLE", "UPDATED", "UPGRADED"));
    }

    public EnumC50792ty(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50792ty[] m158832a() {
        return new EnumC50792ty[]{f201842g, f201843h, f201844i, f201845j, f201846k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50792ty> m158834i() {
        return f201848m;
    }

    public static EnumC50792ty valueOf(String str) {
        return (EnumC50792ty) Enum.valueOf(EnumC50792ty.class, str);
    }

    public static EnumC50792ty[] values() {
        return (EnumC50792ty[]) f201847l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
