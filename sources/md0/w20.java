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
/* compiled from: CommunicationCenterMessageAlignment.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/w20;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class w20 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205202f;

    /* renamed from: g */
    public static final w20 f205203g = new w20("FULL", 0, "FULL");

    /* renamed from: h */
    public static final w20 f205204h = new w20("LEFT", 1, "LEFT");

    /* renamed from: i */
    public static final w20 f205205i = new w20("RIGHT", 2, "RIGHT");

    /* renamed from: j */
    public static final w20 f205206j = new w20("CENTER", 3, "CENTER");

    /* renamed from: k */
    public static final w20 f205207k = new w20("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ w20[] f205208l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f205209m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CommunicationCenterMessageAlignment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/w20$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/w20;", "b", "(Ljava/lang/String;)Lmd0/w20;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.w20$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161528a() {
            return w20.f205202f;
        }

        @NotNull
        /* renamed from: b */
        public final w20 m161529b(@NotNull String rawValue) {
            w20 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<w20> it = w20.m161526i().iterator();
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
            w20 w20Var = next;
            return w20Var == null ? w20.f205207k : w20Var;
        }

        public Companion() {
        }
    }

    static {
        w20[] w20VarArrM161524a = m161524a();
        f205208l = w20VarArrM161524a;
        f205209m = EnumEntriesKt.m123683a(w20VarArrM161524a);
        INSTANCE = new Companion(null);
        f205202f = new C46474g0("CommunicationCenterMessageAlignment", C41063f.m123530q("FULL", "LEFT", "RIGHT", "CENTER"));
    }

    public w20(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ w20[] m161524a() {
        return new w20[]{f205203g, f205204h, f205205i, f205206j, f205207k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<w20> m161526i() {
        return f205209m;
    }

    public static w20 valueOf(String str) {
        return (w20) Enum.valueOf(w20.class, str);
    }

    public static w20[] values() {
        return (w20[]) f205208l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
