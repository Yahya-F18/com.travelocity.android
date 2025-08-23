package com.p063eg.clickstream.debugger;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidatedEvent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0016\u0010#\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010%\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010\u000fR\u0013\u0010'\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010\u000fR\u0013\u0010)\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010\u000fR\u0013\u0010+\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010\u000fR\u0011\u0010,\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/eg/clickstream/debugger/ValidatedEvent;", "", "Lcom/google/gson/k;", "requestPayload", "Lcom/eg/clickstream/debugger/EventValidationResult;", ReqResponseLog.KEY_RESPONSE, "", "error", "<init>", "(Lcom/google/gson/k;Lcom/eg/clickstream/debugger/EventValidationResult;Ljava/lang/String;)V", "component1", "()Lcom/google/gson/k;", "component2", "()Lcom/eg/clickstream/debugger/EventValidationResult;", "component3", "()Ljava/lang/String;", "copy", "(Lcom/google/gson/k;Lcom/eg/clickstream/debugger/EventValidationResult;Ljava/lang/String;)Lcom/eg/clickstream/debugger/ValidatedEvent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/gson/k;", "getRequestPayload", "Lcom/eg/clickstream/debugger/EventValidationResult;", "getResponse", "Ljava/lang/String;", "getError", "Lcom/google/gson/m;", "getEvent", "()Lcom/google/gson/m;", "event", "getEventName", "eventName", "getEventVersion", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "getEventType", ProductTemplateFailureEventKeys.EVENT_TYPE, "getEventCategory", "eventCategory", "isExposureEvent", "()Z", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class ValidatedEvent {
    private final String error;

    @NotNull
    private final AbstractC19433k requestPayload;
    private final EventValidationResult response;

    public ValidatedEvent(@NotNull AbstractC19433k requestPayload, EventValidationResult eventValidationResult, String str) {
        Intrinsics.checkNotNullParameter(requestPayload, "requestPayload");
        this.requestPayload = requestPayload;
        this.response = eventValidationResult;
        this.error = str;
    }

    public static /* synthetic */ ValidatedEvent copy$default(ValidatedEvent validatedEvent, AbstractC19433k abstractC19433k, EventValidationResult eventValidationResult, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC19433k = validatedEvent.requestPayload;
        }
        if ((i14 & 2) != 0) {
            eventValidationResult = validatedEvent.response;
        }
        if ((i14 & 4) != 0) {
            str = validatedEvent.error;
        }
        return validatedEvent.copy(abstractC19433k, eventValidationResult, str);
    }

    private final C19435m getEvent() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m c19435mM53956k = this.requestPayload.m53956k();
        if (c19435mM53956k == null || (abstractC19433kM53965D = c19435mM53956k.m53965D("event")) == null) {
            return null;
        }
        return abstractC19433kM53965D.m53956k();
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AbstractC19433k getRequestPayload() {
        return this.requestPayload;
    }

    /* renamed from: component2, reason: from getter */
    public final EventValidationResult getResponse() {
        return this.response;
    }

    /* renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final ValidatedEvent copy(@NotNull AbstractC19433k requestPayload, EventValidationResult response, String error) {
        Intrinsics.checkNotNullParameter(requestPayload, "requestPayload");
        return new ValidatedEvent(requestPayload, response, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidatedEvent)) {
            return false;
        }
        ValidatedEvent validatedEvent = (ValidatedEvent) other;
        return Intrinsics.m123810e(this.requestPayload, validatedEvent.requestPayload) && Intrinsics.m123810e(this.response, validatedEvent.response) && Intrinsics.m123810e(this.error, validatedEvent.error);
    }

    public final String getError() {
        return this.error;
    }

    public final String getEventCategory() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m event = getEvent();
        if (event == null || (abstractC19433kM53965D = event.m53965D("event_category")) == null) {
            return null;
        }
        return abstractC19433kM53965D.mo53949o();
    }

    public final String getEventName() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m event = getEvent();
        if (event == null || (abstractC19433kM53965D = event.m53965D(Key.EVENT_NAME)) == null) {
            return null;
        }
        return abstractC19433kM53965D.mo53949o();
    }

    public final String getEventType() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m event = getEvent();
        if (event == null || (abstractC19433kM53965D = event.m53965D(GoogleEngageTelemetry.EVENT_TYPE)) == null) {
            return null;
        }
        return abstractC19433kM53965D.mo53949o();
    }

    public final String getEventVersion() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m event = getEvent();
        if (event == null || (abstractC19433kM53965D = event.m53965D(Key.EVENT_VERSION)) == null) {
            return null;
        }
        return abstractC19433kM53965D.mo53949o();
    }

    @NotNull
    public final AbstractC19433k getRequestPayload() {
        return this.requestPayload;
    }

    public final EventValidationResult getResponse() {
        return this.response;
    }

    public int hashCode() {
        int iHashCode = this.requestPayload.hashCode() * 31;
        EventValidationResult eventValidationResult = this.response;
        int iHashCode2 = (iHashCode + (eventValidationResult == null ? 0 : eventValidationResult.hashCode())) * 31;
        String str = this.error;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isExposureEvent() {
        AbstractC19433k abstractC19433kM53965D;
        C19435m event = getEvent();
        return Intrinsics.m123810e((event == null || (abstractC19433kM53965D = event.m53965D(GoogleEngageTelemetry.EVENT_TYPE)) == null) ? null : abstractC19433kM53965D.mo53949o(), "EvaluationData");
    }

    @NotNull
    public String toString() {
        return "ValidatedEvent(requestPayload=" + this.requestPayload + ", response=" + this.response + ", error=" + this.error + ")";
    }

    public /* synthetic */ ValidatedEvent(AbstractC19433k abstractC19433k, EventValidationResult eventValidationResult, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC19433k, (i14 & 2) != 0 ? null : eventValidationResult, (i14 & 4) != 0 ? null : str);
    }
}
