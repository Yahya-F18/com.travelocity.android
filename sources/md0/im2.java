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
/* compiled from: ParticipantState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/im2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class im2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193052f;

    /* renamed from: g */
    public static final im2 f193053g = new im2("EXPIRED", 0, "EXPIRED");

    /* renamed from: h */
    public static final im2 f193054h = new im2("INVITED", 1, "INVITED");

    /* renamed from: i */
    public static final im2 f193055i = new im2("JOINED", 2, "JOINED");

    /* renamed from: j */
    public static final im2 f193056j = new im2("LEFT", 3, "LEFT");

    /* renamed from: k */
    public static final im2 f193057k = new im2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ im2[] f193058l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f193059m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ParticipantState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/im2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/im2;", "b", "(Ljava/lang/String;)Lmd0/im2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.im2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151690a() {
            return im2.f193052f;
        }

        @NotNull
        /* renamed from: b */
        public final im2 m151691b(@NotNull String rawValue) {
            im2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<im2> it = im2.m151688i().iterator();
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
            im2 im2Var = next;
            return im2Var == null ? im2.f193057k : im2Var;
        }

        public Companion() {
        }
    }

    static {
        im2[] im2VarArrM151686a = m151686a();
        f193058l = im2VarArrM151686a;
        f193059m = EnumEntriesKt.m123683a(im2VarArrM151686a);
        INSTANCE = new Companion(null);
        f193052f = new C46474g0("ParticipantState", C41063f.m123530q("EXPIRED", "INVITED", "JOINED", "LEFT"));
    }

    public im2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ im2[] m151686a() {
        return new im2[]{f193053g, f193054h, f193055i, f193056j, f193057k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<im2> m151688i() {
        return f193059m;
    }

    public static im2 valueOf(String str) {
        return (im2) Enum.valueOf(im2.class, str);
    }

    public static im2[] values() {
        return (im2[]) f193058l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
