package md0;

import com.expedia.bookings.webview.WebViewConstants;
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
/* compiled from: PackageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/ak2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ak2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187877f;

    /* renamed from: g */
    public static final ak2 f187878g = new ak2(WebViewConstants.FLIGHT_CAR, 0, WebViewConstants.FLIGHT_CAR);

    /* renamed from: h */
    public static final ak2 f187879h = new ak2("FLIGHT_HOTEL", 1, "FLIGHT_HOTEL");

    /* renamed from: i */
    public static final ak2 f187880i = new ak2(WebViewConstants.FLIGHT_HOTEL_CAR, 2, WebViewConstants.FLIGHT_HOTEL_CAR);

    /* renamed from: j */
    public static final ak2 f187881j = new ak2("HOTEL_ACTIVITY", 3, "HOTEL_ACTIVITY");

    /* renamed from: k */
    public static final ak2 f187882k = new ak2(WebViewConstants.HOTEL_CAR, 4, WebViewConstants.HOTEL_CAR);

    /* renamed from: l */
    public static final ak2 f187883l = new ak2("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ ak2[] f187884m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f187885n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PackageType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/ak2$a;", "", "<init>", "()V", "", "Lmd0/ak2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/ak2;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/ak2;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ak2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<ak2> m147294a() {
            return C41063f.m123530q(ak2.f187878g, ak2.f187879h, ak2.f187880i, ak2.f187881j, ak2.f187882k);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m147295b() {
            return ak2.f187877f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final ak2[] m147296c() {
            return (ak2[]) m147294a().toArray(new ak2[0]);
        }

        @NotNull
        /* renamed from: d */
        public final ak2 m147297d(@NotNull String rawValue) {
            ak2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ak2> it = ak2.m147292i().iterator();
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
            ak2 ak2Var = next;
            return ak2Var == null ? ak2.f187883l : ak2Var;
        }

        public Companion() {
        }
    }

    static {
        ak2[] ak2VarArrM147290a = m147290a();
        f187884m = ak2VarArrM147290a;
        f187885n = EnumEntriesKt.m123683a(ak2VarArrM147290a);
        INSTANCE = new Companion(null);
        f187877f = new C46474g0("PackageType", C41063f.m123530q(WebViewConstants.FLIGHT_CAR, "FLIGHT_HOTEL", WebViewConstants.FLIGHT_HOTEL_CAR, "HOTEL_ACTIVITY", WebViewConstants.HOTEL_CAR));
    }

    public ak2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ak2[] m147290a() {
        return new ak2[]{f187878g, f187879h, f187880i, f187881j, f187882k, f187883l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ak2> m147292i() {
        return f187885n;
    }

    public static ak2 valueOf(String str) {
        return (ak2) Enum.valueOf(ak2.class, str);
    }

    public static ak2[] values() {
        return (ak2[]) f187884m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
