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
/* compiled from: EGReferrerEventType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/vr0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class vr0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204999f;

    /* renamed from: g */
    public static final vr0 f205000g = new vr0(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, 0, MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK);

    /* renamed from: h */
    public static final vr0 f205001h = new vr0(MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, 1, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION);

    /* renamed from: i */
    public static final vr0 f205002i = new vr0("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ vr0[] f205003j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f205004k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGReferrerEventType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vr0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vr0;", "b", "(Ljava/lang/String;)Lmd0/vr0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vr0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161353a() {
            return vr0.f204999f;
        }

        @NotNull
        /* renamed from: b */
        public final vr0 m161354b(@NotNull String rawValue) {
            vr0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<vr0> it = vr0.m161351i().iterator();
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
            vr0 vr0Var = next;
            return vr0Var == null ? vr0.f205002i : vr0Var;
        }

        public Companion() {
        }
    }

    static {
        vr0[] vr0VarArrM161349a = m161349a();
        f205003j = vr0VarArrM161349a;
        f205004k = EnumEntriesKt.m123683a(vr0VarArrM161349a);
        INSTANCE = new Companion(null);
        f204999f = new C46474g0("EGReferrerEventType", C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION));
    }

    public vr0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ vr0[] m161349a() {
        return new vr0[]{f205000g, f205001h, f205002i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<vr0> m161351i() {
        return f205004k;
    }

    public static vr0 valueOf(String str) {
        return (vr0) Enum.valueOf(vr0.class, str);
    }

    public static vr0[] values() {
        return (vr0[]) f205003j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
