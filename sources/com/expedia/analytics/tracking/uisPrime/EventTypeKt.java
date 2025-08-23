package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.data.sdui.SDUIEventType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toEventType", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EventTypeKt {

    /* compiled from: EventType.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUIEventType.values().length];
            try {
                iArr[SDUIEventType.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUIEventType.IMPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUIEventType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final EventType toEventType(@NotNull SDUIEventType sDUIEventType) {
        Intrinsics.checkNotNullParameter(sDUIEventType, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[sDUIEventType.ordinal()];
        if (i14 == 1) {
            return EventType.Click.INSTANCE;
        }
        if (i14 == 2) {
            return EventType.Impression.INSTANCE;
        }
        if (i14 == 3) {
            return EventType.Unknown.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
