package lf2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BottomBar.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Llf2/a1;", "", "", "serverValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf2.a1 */
/* loaded from: classes19.dex */
public final class EnumC43753a1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC43753a1 f175288f = new EnumC43753a1("SECONDARY_PRICE", 0, "BREAKOUT_TYPE_SECONDARY_PRICE");

    /* renamed from: g */
    public static final EnumC43753a1 f175289g = new EnumC43753a1("AVG_NIGHTLY", 1, "BREAKOUT_TYPE_AVERAGE_NIGHTLY_PRICE");

    /* renamed from: h */
    public static final EnumC43753a1 f175290h = new EnumC43753a1("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC43753a1[] f175291i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f175292j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String serverValue;

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Llf2/a1$a;", "", "<init>", "()V", "", "value", "Llf2/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Llf2/a1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lf2.a1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC43753a1 m137469a(String value) {
            EnumC43753a1 next;
            try {
                Iterator<EnumC43753a1> it = EnumC43753a1.m137467b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.m123810e(value, next.getServerValue())) {
                        break;
                    }
                }
                EnumC43753a1 enumC43753a1 = next;
                return enumC43753a1 == null ? EnumC43753a1.f175290h : enumC43753a1;
            } catch (Exception unused) {
                return EnumC43753a1.f175290h;
            }
        }

        public Companion() {
        }
    }

    static {
        EnumC43753a1[] enumC43753a1ArrM137466a = m137466a();
        f175291i = enumC43753a1ArrM137466a;
        f175292j = EnumEntriesKt.m123683a(enumC43753a1ArrM137466a);
        INSTANCE = new Companion(null);
    }

    public EnumC43753a1(String str, int i14, String str2) {
        this.serverValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43753a1[] m137466a() {
        return new EnumC43753a1[]{f175288f, f175289g, f175290h};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC43753a1> m137467b() {
        return f175292j;
    }

    public static EnumC43753a1 valueOf(String str) {
        return (EnumC43753a1) Enum.valueOf(EnumC43753a1.class, str);
    }

    public static EnumC43753a1[] values() {
        return (EnumC43753a1[]) f175291i.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getServerValue() {
        return this.serverValue;
    }
}
