package md0;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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
/* compiled from: ShoppingTriggerType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ef3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ef3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190382f;

    /* renamed from: g */
    public static final ef3 f190383g = new ef3(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, 0, MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK);

    /* renamed from: h */
    public static final ef3 f190384h = new ef3("HOVER", 1, "HOVER");

    /* renamed from: i */
    public static final ef3 f190385i = new ef3("LOAD", 2, "LOAD");

    /* renamed from: j */
    public static final ef3 f190386j = new ef3("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ ef3[] f190387k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f190388l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ShoppingTriggerType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ef3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ef3;", "b", "(Ljava/lang/String;)Lmd0/ef3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ef3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m149386a() {
            return ef3.f190382f;
        }

        @NotNull
        /* renamed from: b */
        public final ef3 m149387b(@NotNull String rawValue) {
            ef3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ef3> it = ef3.m149384i().iterator();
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
            ef3 ef3Var = next;
            return ef3Var == null ? ef3.f190386j : ef3Var;
        }

        public Companion() {
        }
    }

    static {
        ef3[] ef3VarArrM149382a = m149382a();
        f190387k = ef3VarArrM149382a;
        f190388l = EnumEntriesKt.m123683a(ef3VarArrM149382a);
        INSTANCE = new Companion(null);
        f190382f = new C46474g0("ShoppingTriggerType", C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, "HOVER", "LOAD"));
    }

    public ef3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ef3[] m149382a() {
        return new ef3[]{f190383g, f190384h, f190385i, f190386j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ef3> m149384i() {
        return f190388l;
    }

    public static ef3 valueOf(String str) {
        return (ef3) Enum.valueOf(ef3.class, str);
    }

    public static ef3[] values() {
        return (ef3[]) f190387k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
