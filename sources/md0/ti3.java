package md0;

import com.expedia.bookings.utils.Constants;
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
/* compiled from: SocialConnectionsManageConnectionRequestType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ti3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ti3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201563f;

    /* renamed from: g */
    public static final ti3 f201564g = new ti3("ACCEPT", 0, "ACCEPT");

    /* renamed from: h */
    public static final ti3 f201565h = new ti3("REJECT", 1, "REJECT");

    /* renamed from: i */
    public static final ti3 f201566i = new ti3("REMOVE", 2, "REMOVE");

    /* renamed from: j */
    public static final ti3 f201567j = new ti3(Constants.REQUEST, 3, Constants.REQUEST);

    /* renamed from: k */
    public static final ti3 f201568k = new ti3("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ ti3[] f201569l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f201570m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SocialConnectionsManageConnectionRequestType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ti3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ti3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ti3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ti3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ti3 m158610a(@NotNull String rawValue) {
            ti3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ti3> it = ti3.m158608b().iterator();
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
            ti3 ti3Var = next;
            return ti3Var == null ? ti3.f201568k : ti3Var;
        }

        public Companion() {
        }
    }

    static {
        ti3[] ti3VarArrM158607a = m158607a();
        f201569l = ti3VarArrM158607a;
        f201570m = EnumEntriesKt.m123683a(ti3VarArrM158607a);
        INSTANCE = new Companion(null);
        f201563f = new C46474g0("SocialConnectionsManageConnectionRequestType", C41063f.m123530q("ACCEPT", "REJECT", "REMOVE", Constants.REQUEST));
    }

    public ti3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ti3[] m158607a() {
        return new ti3[]{f201564g, f201565h, f201566i, f201567j, f201568k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ti3> m158608b() {
        return f201570m;
    }

    public static ti3 valueOf(String str) {
        return (ti3) Enum.valueOf(ti3.class, str);
    }

    public static ti3[] values() {
        return (ti3[]) f201569l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
