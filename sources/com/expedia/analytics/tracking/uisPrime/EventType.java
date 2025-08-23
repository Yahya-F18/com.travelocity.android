package com.expedia.analytics.tracking.uisPrime;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventType.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType;", "", "type", "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "Click", "Impression", "Outcome", "Unknown", "Companion", "Lcom/expedia/analytics/tracking/uisPrime/EventType$Click;", "Lcom/expedia/analytics/tracking/uisPrime/EventType$Impression;", "Lcom/expedia/analytics/tracking/uisPrime/EventType$Outcome;", "Lcom/expedia/analytics/tracking/uisPrime/EventType$Unknown;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class EventType {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String type;

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType$Click;", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "<init>", "()V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Click extends EventType {

        @NotNull
        public static final Click INSTANCE = new Click();

        private Click() {
            super("click", null);
        }
    }

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType$Companion;", "", "<init>", "()V", "fromString", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EventType fromString(@NotNull String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            String lowerCase = eventType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Click click = Click.INSTANCE;
            if (Intrinsics.m123810e(lowerCase, click.getType())) {
                return click;
            }
            Impression impression = Impression.INSTANCE;
            if (Intrinsics.m123810e(lowerCase, impression.getType())) {
                return impression;
            }
            Outcome outcome = Outcome.INSTANCE;
            return Intrinsics.m123810e(lowerCase, outcome.getType()) ? outcome : Unknown.INSTANCE;
        }

        private Companion() {
        }
    }

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType$Impression;", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "<init>", "()V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Impression extends EventType {

        @NotNull
        public static final Impression INSTANCE = new Impression();

        private Impression() {
            super("impression", null);
        }
    }

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType$Outcome;", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "<init>", "()V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Outcome extends EventType {

        @NotNull
        public static final Outcome INSTANCE = new Outcome();

        private Outcome() {
            super("outcome", null);
        }
    }

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/EventType$Unknown;", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "<init>", "()V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Unknown extends EventType {

        @NotNull
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super("unknown", null);
        }
    }

    public /* synthetic */ EventType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    private EventType(String str) {
        this.type = str;
    }
}
