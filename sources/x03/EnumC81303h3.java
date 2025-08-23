package x03;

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
/* compiled from: PrivacyTrackingState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lx03/h3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.h3 */
/* loaded from: classes3.dex */
public final class EnumC81303h3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335794f;

    /* renamed from: g */
    public static final EnumC81303h3 f335795g = new EnumC81303h3("CAN_NOT_TRACK", 0, "CAN_NOT_TRACK");

    /* renamed from: h */
    public static final EnumC81303h3 f335796h = new EnumC81303h3("CAN_TRACK", 1, "CAN_TRACK");

    /* renamed from: i */
    public static final EnumC81303h3 f335797i = new EnumC81303h3("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC81303h3[] f335798j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f335799k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PrivacyTrackingState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx03/h3$a;", "", "<init>", "()V", "", "rawValue", "Lx03/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lx03/h3;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.h3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC81303h3 m257093a(@NotNull String rawValue) {
            EnumC81303h3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81303h3> it = EnumC81303h3.m257091b().iterator();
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
            EnumC81303h3 enumC81303h3 = next;
            return enumC81303h3 == null ? EnumC81303h3.f335797i : enumC81303h3;
        }

        public Companion() {
        }
    }

    static {
        EnumC81303h3[] enumC81303h3ArrM257090a = m257090a();
        f335798j = enumC81303h3ArrM257090a;
        f335799k = EnumEntriesKt.m123683a(enumC81303h3ArrM257090a);
        INSTANCE = new Companion(null);
        f335794f = new C46474g0("PrivacyTrackingState", C41063f.m123530q("CAN_NOT_TRACK", "CAN_TRACK"));
    }

    public EnumC81303h3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81303h3[] m257090a() {
        return new EnumC81303h3[]{f335795g, f335796h, f335797i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC81303h3> m257091b() {
        return f335799k;
    }

    public static EnumC81303h3 valueOf(String str) {
        return (EnumC81303h3) Enum.valueOf(EnumC81303h3.class, str);
    }

    public static EnumC81303h3[] values() {
        return (EnumC81303h3[]) f335798j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
