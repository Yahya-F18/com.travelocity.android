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
/* compiled from: IconSize.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/IconSize;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "EXTRA_SMALL", "LARGE", "MEDIUM", "MEDIUM_LARGE", "SMALL", "XLARGE", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class IconSize {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IconSize[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final IconSize EXTRA_SMALL = new IconSize("EXTRA_SMALL", 0, "EXTRA_SMALL");
    public static final IconSize LARGE = new IconSize("LARGE", 1, "LARGE");
    public static final IconSize MEDIUM = new IconSize("MEDIUM", 2, "MEDIUM");

    @Deprecated
    public static final IconSize MEDIUM_LARGE = new IconSize("MEDIUM_LARGE", 3, "MEDIUM_LARGE");
    public static final IconSize SMALL = new IconSize("SMALL", 4, "SMALL");
    public static final IconSize XLARGE = new IconSize("XLARGE", 5, "XLARGE");
    public static final IconSize UNKNOWN__ = new IconSize("UNKNOWN__", 6, "UNKNOWN__");

    /* compiled from: IconSize.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f8F¢\u0006\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/IconSize$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/IconSize;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/IconSize;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/IconSize;", "", "getKnownEntries", "()Ljava/util/List;", "getKnownEntries$annotations", "knownEntries", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<IconSize> getKnownEntries() {
            return C41063f.m123530q(IconSize.EXTRA_SMALL, IconSize.LARGE, IconSize.MEDIUM, IconSize.MEDIUM_LARGE, IconSize.SMALL, IconSize.XLARGE);
        }

        @NotNull
        public final C46474g0 getType() {
            return IconSize.type;
        }

        @Deprecated
        @NotNull
        public final IconSize[] knownValues() {
            return (IconSize[]) getKnownEntries().toArray(new IconSize[0]);
        }

        @NotNull
        public final IconSize safeValueOf(@NotNull String rawValue) {
            IconSize next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<IconSize> it = IconSize.getEntries().iterator();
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
            IconSize iconSize = next;
            return iconSize == null ? IconSize.UNKNOWN__ : iconSize;
        }

        private Companion() {
        }

        public static /* synthetic */ void getKnownEntries$annotations() {
        }
    }

    private static final /* synthetic */ IconSize[] $values() {
        return new IconSize[]{EXTRA_SMALL, LARGE, MEDIUM, MEDIUM_LARGE, SMALL, XLARGE, UNKNOWN__};
    }

    static {
        IconSize[] iconSizeArr$values = $values();
        $VALUES = iconSizeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(iconSizeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("IconSize", C41063f.m123530q("EXTRA_SMALL", "LARGE", "MEDIUM", "MEDIUM_LARGE", "SMALL", "XLARGE"));
    }

    private IconSize(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<IconSize> getEntries() {
        return $ENTRIES;
    }

    public static IconSize valueOf(String str) {
        return (IconSize) Enum.valueOf(IconSize.class, str);
    }

    public static IconSize[] values() {
        return (IconSize[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
