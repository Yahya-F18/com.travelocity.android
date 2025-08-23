package x03;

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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lx03/l;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.l */
/* loaded from: classes3.dex */
public final class EnumC81319l {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335876f;

    /* renamed from: g */
    public static final EnumC81319l f335877g = new EnumC81319l(TypeaheadConstants.DEVICE, 0, TypeaheadConstants.DEVICE);

    /* renamed from: h */
    public static final EnumC81319l f335878h = new EnumC81319l("APP_TABLET", 1, "APP_TABLET");

    /* renamed from: i */
    public static final EnumC81319l f335879i = new EnumC81319l("CHAT_APP", 2, "CHAT_APP");

    /* renamed from: j */
    public static final EnumC81319l f335880j = new EnumC81319l("DESKTOP", 3, "DESKTOP");

    /* renamed from: k */
    public static final EnumC81319l f335881k = new EnumC81319l("MOBILE_PHONE", 4, "MOBILE_PHONE");

    /* renamed from: l */
    public static final EnumC81319l f335882l = new EnumC81319l("MOBILE_TABLET", 5, "MOBILE_TABLET");

    /* renamed from: m */
    public static final EnumC81319l f335883m = new EnumC81319l("VOICE_APP", 6, "VOICE_APP");

    /* renamed from: n */
    public static final EnumC81319l f335884n = new EnumC81319l("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC81319l[] f335885o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f335886p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DeviceType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx03/l$a;", "", "<init>", "()V", "", "rawValue", "Lx03/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lx03/l;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC81319l m257159a(@NotNull String rawValue) {
            EnumC81319l next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81319l> it = EnumC81319l.m257157b().iterator();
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
            EnumC81319l enumC81319l = next;
            return enumC81319l == null ? EnumC81319l.f335884n : enumC81319l;
        }

        public Companion() {
        }
    }

    static {
        EnumC81319l[] enumC81319lArrM257156a = m257156a();
        f335885o = enumC81319lArrM257156a;
        f335886p = EnumEntriesKt.m123683a(enumC81319lArrM257156a);
        INSTANCE = new Companion(null);
        f335876f = new C46474g0("DeviceType", C41063f.m123530q(TypeaheadConstants.DEVICE, "APP_TABLET", "CHAT_APP", "DESKTOP", "MOBILE_PHONE", "MOBILE_TABLET", "VOICE_APP"));
    }

    public EnumC81319l(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81319l[] m257156a() {
        return new EnumC81319l[]{f335877g, f335878h, f335879i, f335880j, f335881k, f335882l, f335883m, f335884n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC81319l> m257157b() {
        return f335886p;
    }

    public static EnumC81319l valueOf(String str) {
        return (EnumC81319l) Enum.valueOf(EnumC81319l.class, str);
    }

    public static EnumC81319l[] values() {
        return (EnumC81319l[]) f335885o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
