package com.expedia.bookings.engagement.google;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageComponent;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageException.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorEvent", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageComponent;", "<init>", "(Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageComponent;)V", "getErrorEvent", "()Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", "getComponent", "()Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageComponent;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageException extends Exception {
    public static final int $stable = 0;

    @NotNull
    private final GoogleEngageComponent component;

    @NotNull
    private final GoogleEngageEventType errorEvent;

    public GoogleEngageException(@NotNull GoogleEngageEventType errorEvent, @NotNull GoogleEngageComponent component) {
        Intrinsics.checkNotNullParameter(errorEvent, "errorEvent");
        Intrinsics.checkNotNullParameter(component, "component");
        this.errorEvent = errorEvent;
        this.component = component;
    }

    @NotNull
    public final GoogleEngageComponent getComponent() {
        return this.component;
    }

    @NotNull
    public final GoogleEngageEventType getErrorEvent() {
        return this.errorEvent;
    }
}
