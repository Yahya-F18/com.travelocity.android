package com.expedia.bookings.apollographql.type;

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
/* compiled from: EGDSHeadingStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGDSHeadingStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EGDSHeadingStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: H1 */
    public static final EGDSHeadingStyle f48177H1 = new EGDSHeadingStyle("H1", 0, "H1");

    /* renamed from: H2 */
    public static final EGDSHeadingStyle f48178H2 = new EGDSHeadingStyle("H2", 1, "H2");

    /* renamed from: H3 */
    public static final EGDSHeadingStyle f48179H3 = new EGDSHeadingStyle("H3", 2, "H3");

    /* renamed from: H4 */
    public static final EGDSHeadingStyle f48180H4 = new EGDSHeadingStyle("H4", 3, "H4");

    /* renamed from: H5 */
    public static final EGDSHeadingStyle f48181H5 = new EGDSHeadingStyle("H5", 4, "H5");

    /* renamed from: H6 */
    public static final EGDSHeadingStyle f48182H6 = new EGDSHeadingStyle("H6", 5, "H6");

    /* renamed from: H7 */
    public static final EGDSHeadingStyle f48183H7 = new EGDSHeadingStyle("H7", 6, "H7");

    /* renamed from: H8 */
    public static final EGDSHeadingStyle f48184H8 = new EGDSHeadingStyle("H8", 7, "H8");
    public static final EGDSHeadingStyle UNKNOWN__ = new EGDSHeadingStyle("UNKNOWN__", 8, "UNKNOWN__");

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;

    /* compiled from: EGDSHeadingStyle.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<EGDSHeadingStyle> getKnownEntries() {
            return C41063f.m123530q(EGDSHeadingStyle.f48177H1, EGDSHeadingStyle.f48178H2, EGDSHeadingStyle.f48179H3, EGDSHeadingStyle.f48180H4, EGDSHeadingStyle.f48181H5, EGDSHeadingStyle.f48182H6, EGDSHeadingStyle.f48183H7, EGDSHeadingStyle.f48184H8);
        }

        @NotNull
        public final C46474g0 getType() {
            return EGDSHeadingStyle.type;
        }

        @Deprecated
        @NotNull
        public final EGDSHeadingStyle[] knownValues() {
            return (EGDSHeadingStyle[]) getKnownEntries().toArray(new EGDSHeadingStyle[0]);
        }

        @NotNull
        public final EGDSHeadingStyle safeValueOf(@NotNull String rawValue) {
            EGDSHeadingStyle next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EGDSHeadingStyle> it = EGDSHeadingStyle.getEntries().iterator();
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
            EGDSHeadingStyle eGDSHeadingStyle = next;
            return eGDSHeadingStyle == null ? EGDSHeadingStyle.UNKNOWN__ : eGDSHeadingStyle;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EGDSHeadingStyle[] $values() {
        return new EGDSHeadingStyle[]{f48177H1, f48178H2, f48179H3, f48180H4, f48181H5, f48182H6, f48183H7, f48184H8, UNKNOWN__};
    }

    static {
        EGDSHeadingStyle[] eGDSHeadingStyleArr$values = $values();
        $VALUES = eGDSHeadingStyleArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(eGDSHeadingStyleArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("EGDSHeadingStyle", C41063f.m123530q("H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8"));
    }

    private EGDSHeadingStyle(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<EGDSHeadingStyle> getEntries() {
        return $ENTRIES;
    }

    public static EGDSHeadingStyle valueOf(String str) {
        return (EGDSHeadingStyle) Enum.valueOf(EGDSHeadingStyle.class, str);
    }

    public static EGDSHeadingStyle[] values() {
        return (EGDSHeadingStyle[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
