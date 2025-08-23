package com.expedia.bookings.apollographql.type;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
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
/* compiled from: AlterMode.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/AlterMode;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "DEBUG", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PREVIEW", "RELEASED", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AlterMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AlterMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final AlterMode DEBUG = new AlterMode("DEBUG", 0, "DEBUG");
    public static final AlterMode NONE = new AlterMode(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);
    public static final AlterMode PREVIEW = new AlterMode("PREVIEW", 2, "PREVIEW");
    public static final AlterMode RELEASED = new AlterMode("RELEASED", 3, "RELEASED");
    public static final AlterMode UNKNOWN__ = new AlterMode("UNKNOWN__", 4, "UNKNOWN__");

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;

    /* compiled from: AlterMode.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/AlterMode$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/AlterMode;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/AlterMode;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/AlterMode;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<AlterMode> getKnownEntries() {
            return C41063f.m123530q(AlterMode.DEBUG, AlterMode.NONE, AlterMode.PREVIEW, AlterMode.RELEASED);
        }

        @NotNull
        public final C46474g0 getType() {
            return AlterMode.type;
        }

        @Deprecated
        @NotNull
        public final AlterMode[] knownValues() {
            return (AlterMode[]) getKnownEntries().toArray(new AlterMode[0]);
        }

        @NotNull
        public final AlterMode safeValueOf(@NotNull String rawValue) {
            AlterMode next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<AlterMode> it = AlterMode.getEntries().iterator();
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
            AlterMode alterMode = next;
            return alterMode == null ? AlterMode.UNKNOWN__ : alterMode;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AlterMode[] $values() {
        return new AlterMode[]{DEBUG, NONE, PREVIEW, RELEASED, UNKNOWN__};
    }

    static {
        AlterMode[] alterModeArr$values = $values();
        $VALUES = alterModeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(alterModeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("AlterMode", C41063f.m123530q("DEBUG", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PREVIEW", "RELEASED"));
    }

    private AlterMode(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<AlterMode> getEntries() {
        return $ENTRIES;
    }

    public static AlterMode valueOf(String str) {
        return (AlterMode) Enum.valueOf(AlterMode.class, str);
    }

    public static AlterMode[] values() {
        return (AlterMode[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
