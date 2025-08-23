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
/* compiled from: TripsUIManageExternalItemsCheckboxCardActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/of4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class of4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197042f;

    /* renamed from: g */
    public static final of4 f197043g = new of4("TOGGLE_ADD_LIST", 0, "TOGGLE_ADD_LIST");

    /* renamed from: h */
    public static final of4 f197044h = new of4("TOGGLE_REMOVE_LIST", 1, "TOGGLE_REMOVE_LIST");

    /* renamed from: i */
    public static final of4 f197045i = new of4("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ of4[] f197046j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f197047k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsUIManageExternalItemsCheckboxCardActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/of4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/of4;", "b", "(Ljava/lang/String;)Lmd0/of4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.of4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155021a() {
            return of4.f197042f;
        }

        @NotNull
        /* renamed from: b */
        public final of4 m155022b(@NotNull String rawValue) {
            of4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<of4> it = of4.m155019i().iterator();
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
            of4 of4Var = next;
            return of4Var == null ? of4.f197045i : of4Var;
        }

        public Companion() {
        }
    }

    static {
        of4[] of4VarArrM155017a = m155017a();
        f197046j = of4VarArrM155017a;
        f197047k = EnumEntriesKt.m123683a(of4VarArrM155017a);
        INSTANCE = new Companion(null);
        f197042f = new C46474g0("TripsUIManageExternalItemsCheckboxCardActionType", C41063f.m123530q("TOGGLE_ADD_LIST", "TOGGLE_REMOVE_LIST"));
    }

    public of4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ of4[] m155017a() {
        return new of4[]{f197043g, f197044h, f197045i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<of4> m155019i() {
        return f197047k;
    }

    public static of4 valueOf(String str) {
        return (of4) Enum.valueOf(of4.class, str);
    }

    public static of4[] values() {
        return (of4[]) f197046j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
