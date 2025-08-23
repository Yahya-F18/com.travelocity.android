package com.expedia.bookings.deeplink;

import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkSourceInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "Ljava/io/Serializable;", "screenId", "", "componentId", ReqResponseLog.KEY_TRACE_ID, "isSponsoredContent", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)V", "getScreenId", "()Ljava/lang/String;", "getComponentId", "getTraceId", "()Z", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "equals", "other", "", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DeeplinkSourceInfo implements Serializable {
    private final String componentId;
    private final Integer index;
    private final boolean isSponsoredContent;
    private final String screenId;
    private final String traceId;

    public DeeplinkSourceInfo(String str, String str2, String str3, boolean z14, Integer num) {
        this.screenId = str;
        this.componentId = str2;
        this.traceId = str3;
        this.isSponsoredContent = z14;
        this.index = num;
    }

    public static /* synthetic */ DeeplinkSourceInfo copy$default(DeeplinkSourceInfo deeplinkSourceInfo, String str, String str2, String str3, boolean z14, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = deeplinkSourceInfo.screenId;
        }
        if ((i14 & 2) != 0) {
            str2 = deeplinkSourceInfo.componentId;
        }
        if ((i14 & 4) != 0) {
            str3 = deeplinkSourceInfo.traceId;
        }
        if ((i14 & 8) != 0) {
            z14 = deeplinkSourceInfo.isSponsoredContent;
        }
        if ((i14 & 16) != 0) {
            num = deeplinkSourceInfo.index;
        }
        Integer num2 = num;
        String str4 = str3;
        return deeplinkSourceInfo.copy(str, str2, str4, z14, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getScreenId() {
        return this.screenId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSponsoredContent() {
        return this.isSponsoredContent;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    @NotNull
    public final DeeplinkSourceInfo copy(String screenId, String componentId, String traceId, boolean isSponsoredContent, Integer index) {
        return new DeeplinkSourceInfo(screenId, componentId, traceId, isSponsoredContent, index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkSourceInfo)) {
            return false;
        }
        DeeplinkSourceInfo deeplinkSourceInfo = (DeeplinkSourceInfo) other;
        return Intrinsics.m123810e(this.screenId, deeplinkSourceInfo.screenId) && Intrinsics.m123810e(this.componentId, deeplinkSourceInfo.componentId) && Intrinsics.m123810e(this.traceId, deeplinkSourceInfo.traceId) && this.isSponsoredContent == deeplinkSourceInfo.isSponsoredContent && Intrinsics.m123810e(this.index, deeplinkSourceInfo.index);
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getScreenId() {
        return this.screenId;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        String str = this.screenId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.traceId;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSponsoredContent)) * 31;
        Integer num = this.index;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isSponsoredContent() {
        return this.isSponsoredContent;
    }

    @NotNull
    public String toString() {
        return "DeeplinkSourceInfo(screenId=" + this.screenId + ", componentId=" + this.componentId + ", traceId=" + this.traceId + ", isSponsoredContent=" + this.isSponsoredContent + ", index=" + this.index + ")";
    }
}
