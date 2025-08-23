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
/* compiled from: EGDSParagraphStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "P1", "P2", "P3", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGDSParagraphStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EGDSParagraphStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: P1 */
    public static final EGDSParagraphStyle f48185P1 = new EGDSParagraphStyle("P1", 0, "P1");

    /* renamed from: P2 */
    public static final EGDSParagraphStyle f48186P2 = new EGDSParagraphStyle("P2", 1, "P2");

    /* renamed from: P3 */
    public static final EGDSParagraphStyle f48187P3 = new EGDSParagraphStyle("P3", 2, "P3");
    public static final EGDSParagraphStyle UNKNOWN__ = new EGDSParagraphStyle("UNKNOWN__", 3, "UNKNOWN__");

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;

    /* compiled from: EGDSParagraphStyle.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<EGDSParagraphStyle> getKnownEntries() {
            return C41063f.m123530q(EGDSParagraphStyle.f48185P1, EGDSParagraphStyle.f48186P2, EGDSParagraphStyle.f48187P3);
        }

        @NotNull
        public final C46474g0 getType() {
            return EGDSParagraphStyle.type;
        }

        @Deprecated
        @NotNull
        public final EGDSParagraphStyle[] knownValues() {
            return (EGDSParagraphStyle[]) getKnownEntries().toArray(new EGDSParagraphStyle[0]);
        }

        @NotNull
        public final EGDSParagraphStyle safeValueOf(@NotNull String rawValue) {
            EGDSParagraphStyle next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EGDSParagraphStyle> it = EGDSParagraphStyle.getEntries().iterator();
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
            EGDSParagraphStyle eGDSParagraphStyle = next;
            return eGDSParagraphStyle == null ? EGDSParagraphStyle.UNKNOWN__ : eGDSParagraphStyle;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EGDSParagraphStyle[] $values() {
        return new EGDSParagraphStyle[]{f48185P1, f48186P2, f48187P3, UNKNOWN__};
    }

    static {
        EGDSParagraphStyle[] eGDSParagraphStyleArr$values = $values();
        $VALUES = eGDSParagraphStyleArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(eGDSParagraphStyleArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("EGDSParagraphStyle", C41063f.m123530q("P1", "P2", "P3"));
    }

    private EGDSParagraphStyle(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<EGDSParagraphStyle> getEntries() {
        return $ENTRIES;
    }

    public static EGDSParagraphStyle valueOf(String str) {
        return (EGDSParagraphStyle) Enum.valueOf(EGDSParagraphStyle.class, str);
    }

    public static EGDSParagraphStyle[] values() {
        return (EGDSParagraphStyle[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
