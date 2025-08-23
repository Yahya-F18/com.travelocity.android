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
/* compiled from: LodgingPriceInsightTrackingActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/m22;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class m22 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195441f;

    /* renamed from: g */
    public static final m22 f195442g = new m22("SUBSCRIBE_ACTION", 0, "SUBSCRIBE_ACTION");

    /* renamed from: h */
    public static final m22 f195443h = new m22("UNSUBSCRIBE_ACTION", 1, "UNSUBSCRIBE_ACTION");

    /* renamed from: i */
    public static final m22 f195444i = new m22("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ m22[] f195445j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f195446k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LodgingPriceInsightTrackingActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/m22$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/m22;", "b", "(Ljava/lang/String;)Lmd0/m22;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.m22$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153618a() {
            return m22.f195441f;
        }

        @NotNull
        /* renamed from: b */
        public final m22 m153619b(@NotNull String rawValue) {
            m22 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<m22> it = m22.m153616i().iterator();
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
            m22 m22Var = next;
            return m22Var == null ? m22.f195444i : m22Var;
        }

        public Companion() {
        }
    }

    static {
        m22[] m22VarArrM153614a = m153614a();
        f195445j = m22VarArrM153614a;
        f195446k = EnumEntriesKt.m123683a(m22VarArrM153614a);
        INSTANCE = new Companion(null);
        f195441f = new C46474g0("LodgingPriceInsightTrackingActionType", C41063f.m123530q("SUBSCRIBE_ACTION", "UNSUBSCRIBE_ACTION"));
    }

    public m22(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ m22[] m153614a() {
        return new m22[]{f195442g, f195443h, f195444i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<m22> m153616i() {
        return f195446k;
    }

    public static m22 valueOf(String str) {
        return (m22) Enum.valueOf(m22.class, str);
    }

    public static m22[] values() {
        return (m22[]) f195445j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
