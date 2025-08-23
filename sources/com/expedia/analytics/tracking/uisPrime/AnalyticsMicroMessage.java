package com.expedia.analytics.tracking.uisPrime;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsMicroMessage.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "", UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getSchemaName", "()Ljava/lang/String;", "getMessageContent", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AnalyticsMicroMessage {

    @NotNull
    private final Object messageContent;

    @NotNull
    private final String schemaName;

    public AnalyticsMicroMessage(@NotNull String schemaName, @NotNull Object messageContent) {
        Intrinsics.checkNotNullParameter(schemaName, "schemaName");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        this.schemaName = schemaName;
        this.messageContent = messageContent;
    }

    public static /* synthetic */ AnalyticsMicroMessage copy$default(AnalyticsMicroMessage analyticsMicroMessage, String str, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            str = analyticsMicroMessage.schemaName;
        }
        if ((i14 & 2) != 0) {
            obj = analyticsMicroMessage.messageContent;
        }
        return analyticsMicroMessage.copy(str, obj);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSchemaName() {
        return this.schemaName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Object getMessageContent() {
        return this.messageContent;
    }

    @NotNull
    public final AnalyticsMicroMessage copy(@NotNull String schemaName, @NotNull Object messageContent) {
        Intrinsics.checkNotNullParameter(schemaName, "schemaName");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        return new AnalyticsMicroMessage(schemaName, messageContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsMicroMessage)) {
            return false;
        }
        AnalyticsMicroMessage analyticsMicroMessage = (AnalyticsMicroMessage) other;
        return Intrinsics.m123810e(this.schemaName, analyticsMicroMessage.schemaName) && Intrinsics.m123810e(this.messageContent, analyticsMicroMessage.messageContent);
    }

    @NotNull
    public final Object getMessageContent() {
        return this.messageContent;
    }

    @NotNull
    public final String getSchemaName() {
        return this.schemaName;
    }

    public int hashCode() {
        return (this.schemaName.hashCode() * 31) + this.messageContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsMicroMessage(schemaName=" + this.schemaName + ", messageContent=" + this.messageContent + ")";
    }
}
