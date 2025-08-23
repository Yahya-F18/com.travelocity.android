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
/* compiled from: InsurtechProductTypeInput.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/lu1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lu1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195274f;

    /* renamed from: g */
    public static final lu1 f195275g = new lu1("CANCEL_FOR_ANY_REASON", 0, "CANCEL_FOR_ANY_REASON");

    /* renamed from: h */
    public static final lu1 f195276h = new lu1("INSURANCE", 1, "INSURANCE");

    /* renamed from: i */
    public static final lu1 f195277i = new lu1("PRICE_DROP_PROTECTION", 2, "PRICE_DROP_PROTECTION");

    /* renamed from: j */
    public static final lu1 f195278j = new lu1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ lu1[] f195279k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f195280l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: InsurtechProductTypeInput.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/lu1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lu1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/lu1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lu1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final lu1 m153480a(@NotNull String rawValue) {
            lu1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lu1> it = lu1.m153478b().iterator();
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
            lu1 lu1Var = next;
            return lu1Var == null ? lu1.f195278j : lu1Var;
        }

        public Companion() {
        }
    }

    static {
        lu1[] lu1VarArrM153477a = m153477a();
        f195279k = lu1VarArrM153477a;
        f195280l = EnumEntriesKt.m123683a(lu1VarArrM153477a);
        INSTANCE = new Companion(null);
        f195274f = new C46474g0("InsurtechProductTypeInput", C41063f.m123530q("CANCEL_FOR_ANY_REASON", "INSURANCE", "PRICE_DROP_PROTECTION"));
    }

    public lu1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lu1[] m153477a() {
        return new lu1[]{f195275g, f195276h, f195277i, f195278j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<lu1> m153478b() {
        return f195280l;
    }

    public static lu1 valueOf(String str) {
        return (lu1) Enum.valueOf(lu1.class, str);
    }

    public static lu1[] values() {
        return (lu1[]) f195279k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
