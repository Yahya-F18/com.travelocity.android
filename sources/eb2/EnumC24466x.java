package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Leb2/x;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.x */
/* loaded from: classes19.dex */
public final class EnumC24466x {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC24466x f87098f = new EnumC24466x("INLINE", 0, "INLINE");

    /* renamed from: g */
    public static final EnumC24466x f87099g = new EnumC24466x("STACKED", 1, "STACKED");

    /* renamed from: h */
    public static final EnumC24466x f87100h = new EnumC24466x("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC24466x[] f87101i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f87102j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OpenDialogAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/x$a;", "", "<init>", "()V", "", "rawValue", "Leb2/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Leb2/x;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eb2.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC24466x m72282a(@NotNull String rawValue) {
            EnumC24466x enumC24466x;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC24466x[] enumC24466xArrValues = EnumC24466x.values();
            int length = enumC24466xArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC24466x = null;
                    break;
                }
                enumC24466x = enumC24466xArrValues[i14];
                if (Intrinsics.m123810e(enumC24466x.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC24466x == null ? EnumC24466x.f87100h : enumC24466x;
        }

        public Companion() {
        }
    }

    static {
        EnumC24466x[] enumC24466xArrM72280a = m72280a();
        f87101i = enumC24466xArrM72280a;
        f87102j = EnumEntriesKt.m123683a(enumC24466xArrM72280a);
        INSTANCE = new Companion(null);
    }

    public EnumC24466x(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24466x[] m72280a() {
        return new EnumC24466x[]{f87098f, f87099g, f87100h};
    }

    public static EnumC24466x valueOf(String str) {
        return (EnumC24466x) Enum.valueOf(EnumC24466x.class, str);
    }

    public static EnumC24466x[] values() {
        return (EnumC24466x[]) f87101i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
