package com.expedia.bookings.server;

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
/* compiled from: EndPoint.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/server/EndPoint;", "", "<init>", "(Ljava/lang/String;I)V", "PRODUCTION", "INTEGRATION", "STAGE", "PUBLIC_INTEGRATION", "TRUNK", "DEV", "MOCK_MODE", "CUSTOM_SERVER", "LOCAL_SPINNER", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EndPoint {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EndPoint[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final EndPoint PRODUCTION = new EndPoint("PRODUCTION", 0);
    public static final EndPoint INTEGRATION = new EndPoint("INTEGRATION", 1);
    public static final EndPoint STAGE = new EndPoint("STAGE", 2);
    public static final EndPoint PUBLIC_INTEGRATION = new EndPoint("PUBLIC_INTEGRATION", 3);
    public static final EndPoint TRUNK = new EndPoint("TRUNK", 4);
    public static final EndPoint DEV = new EndPoint("DEV", 5);
    public static final EndPoint MOCK_MODE = new EndPoint("MOCK_MODE", 6);
    public static final EndPoint CUSTOM_SERVER = new EndPoint("CUSTOM_SERVER", 7);
    public static final EndPoint LOCAL_SPINNER = new EndPoint("LOCAL_SPINNER", 8);

    /* compiled from: EndPoint.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/server/EndPoint$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/expedia/bookings/server/EndPoint;", "name", "", "default", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ EndPoint safeValueOf$default(Companion companion, String str, EndPoint endPoint, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                endPoint = EndPoint.PRODUCTION;
            }
            return companion.safeValueOf(str, endPoint);
        }

        @NotNull
        public final EndPoint safeValueOf(@NotNull String name, @NotNull EndPoint endPoint) {
            EndPoint next;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(endPoint, "default");
            Iterator<EndPoint> it = EndPoint.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(name, next.name())) {
                    break;
                }
            }
            EndPoint endPoint2 = next;
            return endPoint2 == null ? endPoint : endPoint2;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EndPoint[] $values() {
        return new EndPoint[]{PRODUCTION, INTEGRATION, STAGE, PUBLIC_INTEGRATION, TRUNK, DEV, MOCK_MODE, CUSTOM_SERVER, LOCAL_SPINNER};
    }

    static {
        EndPoint[] endPointArr$values = $values();
        $VALUES = endPointArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(endPointArr$values);
        INSTANCE = new Companion(null);
    }

    private EndPoint(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<EndPoint> getEntries() {
        return $ENTRIES;
    }

    public static EndPoint valueOf(String str) {
        return (EndPoint) Enum.valueOf(EndPoint.class, str);
    }

    public static EndPoint[] values() {
        return (EndPoint[]) $VALUES.clone();
    }
}
