package com.expedia.bookings.creditcard.presentation.application.webview.model;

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
/* compiled from: ApplicationSignalType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/model/ApplicationSignalType;", "", "<init>", "(Ljava/lang/String;I)V", "OKCC_APPLICATION_APPROVED", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ApplicationSignalType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ApplicationSignalType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ApplicationSignalType OKCC_APPLICATION_APPROVED = new ApplicationSignalType("OKCC_APPLICATION_APPROVED", 0);

    /* compiled from: ApplicationSignalType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/model/ApplicationSignalType$Companion;", "", "<init>", "()V", "fromString", "Lcom/expedia/bookings/creditcard/presentation/application/webview/model/ApplicationSignalType;", "value", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ApplicationSignalType fromString(@NotNull String value) {
            ApplicationSignalType next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<ApplicationSignalType> it = ApplicationSignalType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.name(), value)) {
                    break;
                }
            }
            return next;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ApplicationSignalType[] $values() {
        return new ApplicationSignalType[]{OKCC_APPLICATION_APPROVED};
    }

    static {
        ApplicationSignalType[] applicationSignalTypeArr$values = $values();
        $VALUES = applicationSignalTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(applicationSignalTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private ApplicationSignalType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ApplicationSignalType> getEntries() {
        return $ENTRIES;
    }

    public static ApplicationSignalType valueOf(String str) {
        return (ApplicationSignalType) Enum.valueOf(ApplicationSignalType.class, str);
    }

    public static ApplicationSignalType[] values() {
        return (ApplicationSignalType[]) $VALUES.clone();
    }
}
