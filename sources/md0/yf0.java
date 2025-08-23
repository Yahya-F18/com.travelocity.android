package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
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
/* compiled from: DeviceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/yf0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class yf0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206727f;

    /* renamed from: g */
    public static final yf0 f206728g = new yf0(TypeaheadConstants.DEVICE, 0, TypeaheadConstants.DEVICE);

    /* renamed from: h */
    public static final yf0 f206729h = new yf0("APP_TABLET", 1, "APP_TABLET");

    /* renamed from: i */
    public static final yf0 f206730i = new yf0("CHAT_APP", 2, "CHAT_APP");

    /* renamed from: j */
    public static final yf0 f206731j = new yf0("DESKTOP", 3, "DESKTOP");

    /* renamed from: k */
    public static final yf0 f206732k = new yf0("MOBILE_PHONE", 4, "MOBILE_PHONE");

    /* renamed from: l */
    public static final yf0 f206733l = new yf0("MOBILE_TABLET", 5, "MOBILE_TABLET");

    /* renamed from: m */
    public static final yf0 f206734m = new yf0("VOICE_APP", 6, "VOICE_APP");

    /* renamed from: n */
    public static final yf0 f206735n = new yf0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ yf0[] f206736o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f206737p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DeviceType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/yf0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/yf0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/yf0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.yf0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final yf0 m162806a(@NotNull String rawValue) {
            yf0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<yf0> it = yf0.m162804b().iterator();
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
            yf0 yf0Var = next;
            return yf0Var == null ? yf0.f206735n : yf0Var;
        }

        public Companion() {
        }
    }

    static {
        yf0[] yf0VarArrM162803a = m162803a();
        f206736o = yf0VarArrM162803a;
        f206737p = EnumEntriesKt.m123683a(yf0VarArrM162803a);
        INSTANCE = new Companion(null);
        f206727f = new C46474g0("DeviceType", C41063f.m123530q(TypeaheadConstants.DEVICE, "APP_TABLET", "CHAT_APP", "DESKTOP", "MOBILE_PHONE", "MOBILE_TABLET", "VOICE_APP"));
    }

    public yf0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ yf0[] m162803a() {
        return new yf0[]{f206728g, f206729h, f206730i, f206731j, f206732k, f206733l, f206734m, f206735n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<yf0> m162804b() {
        return f206737p;
    }

    public static yf0 valueOf(String str) {
        return (yf0) Enum.valueOf(yf0.class, str);
    }

    public static yf0[] values() {
        return (yf0[]) f206736o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
