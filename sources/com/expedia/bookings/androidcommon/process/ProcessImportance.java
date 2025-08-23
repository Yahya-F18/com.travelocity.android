package com.expedia.bookings.androidcommon.process;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProcessImportance.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "", "importance", "", "<init>", "(Ljava/lang/String;II)V", "getImportance", "()I", "FOREGROUND", "FOREGROUND_SERVICE", "VISIBLE", "SERVICE", "TOP_SLEEPING", "CACHED", "GONE", "UNKNOWN", "getSimpleName", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ProcessImportance {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProcessImportance[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int importance;
    public static final ProcessImportance FOREGROUND = new ProcessImportance("FOREGROUND", 0, 100);
    public static final ProcessImportance FOREGROUND_SERVICE = new ProcessImportance("FOREGROUND_SERVICE", 1, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);
    public static final ProcessImportance VISIBLE = new ProcessImportance("VISIBLE", 2, 200);
    public static final ProcessImportance SERVICE = new ProcessImportance("SERVICE", 3, 300);
    public static final ProcessImportance TOP_SLEEPING = new ProcessImportance("TOP_SLEEPING", 4, 325);
    public static final ProcessImportance CACHED = new ProcessImportance("CACHED", 5, 400);
    public static final ProcessImportance GONE = new ProcessImportance("GONE", 6, 1000);
    public static final ProcessImportance UNKNOWN = new ProcessImportance("UNKNOWN", 7, -1);

    /* compiled from: ProcessImportance.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/process/ProcessImportance$Companion;", "", "<init>", "()V", "get", "Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "importance", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProcessImportance get(int importance) {
            ProcessImportance next;
            Iterator<ProcessImportance> it = ProcessImportance.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getImportance() == importance) {
                    break;
                }
            }
            ProcessImportance processImportance = next;
            return processImportance == null ? ProcessImportance.UNKNOWN : processImportance;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ProcessImportance[] $values() {
        return new ProcessImportance[]{FOREGROUND, FOREGROUND_SERVICE, VISIBLE, SERVICE, TOP_SLEEPING, CACHED, GONE, UNKNOWN};
    }

    static {
        ProcessImportance[] processImportanceArr$values = $values();
        $VALUES = processImportanceArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(processImportanceArr$values);
        INSTANCE = new Companion(null);
    }

    private ProcessImportance(String str, int i14, int i15) {
        this.importance = i15;
    }

    @NotNull
    public static EnumEntries<ProcessImportance> getEntries() {
        return $ENTRIES;
    }

    public static ProcessImportance valueOf(String str) {
        return (ProcessImportance) Enum.valueOf(ProcessImportance.class, str);
    }

    public static ProcessImportance[] values() {
        return (ProcessImportance[]) $VALUES.clone();
    }

    public final int getImportance() {
        return this.importance;
    }

    @NotNull
    public final String getSimpleName() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.m130280D0(lowerCase, "importance_");
    }
}
