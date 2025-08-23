package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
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
/* compiled from: LodgingSubscriptionStatusType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/p32;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class p32 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197465f;

    /* renamed from: g */
    public static final p32 f197466g = new p32("SUBSCRIBED", 0, "SUBSCRIBED");

    /* renamed from: h */
    public static final p32 f197467h = new p32("UNKNOWN", 1, "UNKNOWN");

    /* renamed from: i */
    public static final p32 f197468i = new p32("UNSUBSCRIBED", 2, "UNSUBSCRIBED");

    /* renamed from: j */
    public static final p32 f197469j = new p32("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ p32[] f197470k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f197471l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LodgingSubscriptionStatusType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/p32$a;", "", "<init>", "()V", "", "Lmd0/p32;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/p32;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/p32;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.p32$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<p32> m155385a() {
            return C41063f.m123530q(p32.f197466g, p32.f197467h, p32.f197468i);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m155386b() {
            return p32.f197465f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final p32[] m155387c() {
            return (p32[]) m155385a().toArray(new p32[0]);
        }

        @NotNull
        /* renamed from: d */
        public final p32 m155388d(@NotNull String rawValue) {
            p32 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<p32> it = p32.m155383i().iterator();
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
            p32 p32Var = next;
            return p32Var == null ? p32.f197469j : p32Var;
        }

        public Companion() {
        }
    }

    static {
        p32[] p32VarArrM155381a = m155381a();
        f197470k = p32VarArrM155381a;
        f197471l = EnumEntriesKt.m123683a(p32VarArrM155381a);
        INSTANCE = new Companion(null);
        f197465f = new C46474g0("LodgingSubscriptionStatusType", C41063f.m123530q("SUBSCRIBED", "UNKNOWN", "UNSUBSCRIBED"));
    }

    public p32(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ p32[] m155381a() {
        return new p32[]{f197466g, f197467h, f197468i, f197469j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<p32> m155383i() {
        return f197471l;
    }

    public static p32 valueOf(String str) {
        return (p32) Enum.valueOf(p32.class, str);
    }

    public static p32[] values() {
        return (p32[]) f197470k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
