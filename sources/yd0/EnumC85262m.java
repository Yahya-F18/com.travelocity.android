package yd0;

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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lyd0/m;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.m */
/* loaded from: classes17.dex */
public final class EnumC85262m {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351816f;

    /* renamed from: g */
    public static final EnumC85262m f351817g = new EnumC85262m(TypeaheadConstants.DEVICE, 0, TypeaheadConstants.DEVICE);

    /* renamed from: h */
    public static final EnumC85262m f351818h = new EnumC85262m("APP_TABLET", 1, "APP_TABLET");

    /* renamed from: i */
    public static final EnumC85262m f351819i = new EnumC85262m("CHAT_APP", 2, "CHAT_APP");

    /* renamed from: j */
    public static final EnumC85262m f351820j = new EnumC85262m("DESKTOP", 3, "DESKTOP");

    /* renamed from: k */
    public static final EnumC85262m f351821k = new EnumC85262m("MOBILE_PHONE", 4, "MOBILE_PHONE");

    /* renamed from: l */
    public static final EnumC85262m f351822l = new EnumC85262m("MOBILE_TABLET", 5, "MOBILE_TABLET");

    /* renamed from: m */
    public static final EnumC85262m f351823m = new EnumC85262m("VOICE_APP", 6, "VOICE_APP");

    /* renamed from: n */
    public static final EnumC85262m f351824n = new EnumC85262m("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC85262m[] f351825o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f351826p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DeviceType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyd0/m$a;", "", "<init>", "()V", "", "rawValue", "Lyd0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lyd0/m;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yd0.m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC85262m m268001a(@NotNull String rawValue) {
            EnumC85262m next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC85262m> it = EnumC85262m.m267999b().iterator();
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
            EnumC85262m enumC85262m = next;
            return enumC85262m == null ? EnumC85262m.f351824n : enumC85262m;
        }

        public Companion() {
        }
    }

    static {
        EnumC85262m[] enumC85262mArrM267998a = m267998a();
        f351825o = enumC85262mArrM267998a;
        f351826p = EnumEntriesKt.m123683a(enumC85262mArrM267998a);
        INSTANCE = new Companion(null);
        f351816f = new C46474g0("DeviceType", C41063f.m123530q(TypeaheadConstants.DEVICE, "APP_TABLET", "CHAT_APP", "DESKTOP", "MOBILE_PHONE", "MOBILE_TABLET", "VOICE_APP"));
    }

    public EnumC85262m(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85262m[] m267998a() {
        return new EnumC85262m[]{f351817g, f351818h, f351819i, f351820j, f351821k, f351822l, f351823m, f351824n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC85262m> m267999b() {
        return f351826p;
    }

    public static EnumC85262m valueOf(String str) {
        return (EnumC85262m) Enum.valueOf(EnumC85262m.class, str);
    }

    public static EnumC85262m[] values() {
        return (EnumC85262m[]) f351825o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
