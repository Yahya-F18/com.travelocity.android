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
/* compiled from: VirtualAgentControlMessageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/a35;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class a35 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187616f;

    /* renamed from: g */
    public static final a35 f187617g = new a35("FILE", 0, "FILE");

    /* renamed from: h */
    public static final a35 f187618h = new a35("INTENT", 1, "INTENT");

    /* renamed from: i */
    public static final a35 f187619i = new a35("POSTBACK", 2, "POSTBACK");

    /* renamed from: j */
    public static final a35 f187620j = new a35("TEXT", 3, "TEXT");

    /* renamed from: k */
    public static final a35 f187621k = new a35("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ a35[] f187622l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f187623m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: VirtualAgentControlMessageType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/a35$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/a35;", "b", "(Ljava/lang/String;)Lmd0/a35;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.a35$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147064a() {
            return a35.f187616f;
        }

        @NotNull
        /* renamed from: b */
        public final a35 m147065b(@NotNull String rawValue) {
            a35 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<a35> it = a35.m147062i().iterator();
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
            a35 a35Var = next;
            return a35Var == null ? a35.f187621k : a35Var;
        }

        public Companion() {
        }
    }

    static {
        a35[] a35VarArrM147060a = m147060a();
        f187622l = a35VarArrM147060a;
        f187623m = EnumEntriesKt.m123683a(a35VarArrM147060a);
        INSTANCE = new Companion(null);
        f187616f = new C46474g0("VirtualAgentControlMessageType", C41063f.m123530q("FILE", "INTENT", "POSTBACK", "TEXT"));
    }

    public a35(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ a35[] m147060a() {
        return new a35[]{f187617g, f187618h, f187619i, f187620j, f187621k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<a35> m147062i() {
        return f187623m;
    }

    public static a35 valueOf(String str) {
        return (a35) Enum.valueOf(a35.class, str);
    }

    public static a35[] values() {
        return (a35[]) f187622l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
