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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Leb2/y;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.y */
/* loaded from: classes19.dex */
public final class EnumC24467y {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC24467y f87105f = new EnumC24467y("BULLETS", 0, "BULLETS");

    /* renamed from: g */
    public static final EnumC24467y f87106g = new EnumC24467y("NO_BULLETS", 1, "NO_BULLETS");

    /* renamed from: h */
    public static final EnumC24467y f87107h = new EnumC24467y("ORDERED", 2, "ORDERED");

    /* renamed from: i */
    public static final EnumC24467y f87108i = new EnumC24467y("PARAGRAPH", 3, "PARAGRAPH");

    /* renamed from: j */
    public static final EnumC24467y f87109j = new EnumC24467y("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC24467y[] f87110k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f87111l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OpenDialogAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/y$a;", "", "<init>", "()V", "", "rawValue", "Leb2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Leb2/y;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eb2.y$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC24467y m72285a(@NotNull String rawValue) {
            EnumC24467y enumC24467y;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC24467y[] enumC24467yArrValues = EnumC24467y.values();
            int length = enumC24467yArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC24467y = null;
                    break;
                }
                enumC24467y = enumC24467yArrValues[i14];
                if (Intrinsics.m123810e(enumC24467y.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC24467y == null ? EnumC24467y.f87109j : enumC24467y;
        }

        public Companion() {
        }
    }

    static {
        EnumC24467y[] enumC24467yArrM72283a = m72283a();
        f87110k = enumC24467yArrM72283a;
        f87111l = EnumEntriesKt.m123683a(enumC24467yArrM72283a);
        INSTANCE = new Companion(null);
    }

    public EnumC24467y(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24467y[] m72283a() {
        return new EnumC24467y[]{f87105f, f87106g, f87107h, f87108i, f87109j};
    }

    public static EnumC24467y valueOf(String str) {
        return (EnumC24467y) Enum.valueOf(EnumC24467y.class, str);
    }

    public static EnumC24467y[] values() {
        return (EnumC24467y[]) f87110k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
