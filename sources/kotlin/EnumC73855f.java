package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingTemplate.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\b¨\u0006\u000f"}, m122960d2 = {"Ltp1/f;", "", "", "serverValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.f */
/* loaded from: classes18.dex */
public final class EnumC73855f {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC73855f f298395f = new EnumC73855f("CONVENTIONAL_LODGING", 0, "CONVENTIONAL_LODGING");

    /* renamed from: g */
    public static final EnumC73855f f298396g = new EnumC73855f("SINGLE_UNIT_VR", 1, "SINGLE_UNIT_VR");

    /* renamed from: h */
    public static final EnumC73855f f298397h = new EnumC73855f("MULTI_UNIT_VR", 2, "MULTI_UNIT_VR");

    /* renamed from: i */
    public static final EnumC73855f f298398i = new EnumC73855f("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC73855f[] f298399j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f298400k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String serverValue;

    /* compiled from: LodgingTemplate.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltp1/f$a;", "", "<init>", "()V", "", "rawValue", "Ltp1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ltp1/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp1.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final EnumC73855f m232951a(@NotNull String rawValue) {
            EnumC73855f next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC73855f> it = EnumC73855f.m232949b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getServerValue(), rawValue)) {
                    break;
                }
            }
            EnumC73855f enumC73855f = next;
            return enumC73855f == null ? EnumC73855f.f298398i : enumC73855f;
        }

        public Companion() {
        }
    }

    static {
        EnumC73855f[] enumC73855fArrM232948a = m232948a();
        f298399j = enumC73855fArrM232948a;
        f298400k = EnumEntriesKt.m123683a(enumC73855fArrM232948a);
        INSTANCE = new Companion(null);
    }

    public EnumC73855f(String str, int i14, String str2) {
        this.serverValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC73855f[] m232948a() {
        return new EnumC73855f[]{f298395f, f298396g, f298397h, f298398i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC73855f> m232949b() {
        return f298400k;
    }

    public static EnumC73855f valueOf(String str) {
        return (EnumC73855f) Enum.valueOf(EnumC73855f.class, str);
    }

    public static EnumC73855f[] values() {
        return (EnumC73855f[]) f298399j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getServerValue() {
        return this.serverValue;
    }
}
