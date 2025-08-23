package com.expedia.analytics.uisprime;

import com.expedia.analytics.tracking.uisPrime.UISPrimePayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeEventStorageModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeEventStorageModel;", "", "payload", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "pageId", "", "viewId", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;Ljava/lang/String;Ljava/lang/String;)V", "getPayload", "()Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "getPageId", "()Ljava/lang/String;", "getViewId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeEventStorageModel {
    private final String pageId;

    @NotNull
    private final UISPrimePayload payload;
    private final String viewId;

    public UISPrimeEventStorageModel(@NotNull UISPrimePayload payload, String str, String str2) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.pageId = str;
        this.viewId = str2;
    }

    public static /* synthetic */ UISPrimeEventStorageModel copy$default(UISPrimeEventStorageModel uISPrimeEventStorageModel, UISPrimePayload uISPrimePayload, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uISPrimePayload = uISPrimeEventStorageModel.payload;
        }
        if ((i14 & 2) != 0) {
            str = uISPrimeEventStorageModel.pageId;
        }
        if ((i14 & 4) != 0) {
            str2 = uISPrimeEventStorageModel.viewId;
        }
        return uISPrimeEventStorageModel.copy(uISPrimePayload, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UISPrimePayload getPayload() {
        return this.payload;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    @NotNull
    public final UISPrimeEventStorageModel copy(@NotNull UISPrimePayload payload, String pageId, String viewId) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new UISPrimeEventStorageModel(payload, pageId, viewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeEventStorageModel)) {
            return false;
        }
        UISPrimeEventStorageModel uISPrimeEventStorageModel = (UISPrimeEventStorageModel) other;
        return Intrinsics.m123810e(this.payload, uISPrimeEventStorageModel.payload) && Intrinsics.m123810e(this.pageId, uISPrimeEventStorageModel.pageId) && Intrinsics.m123810e(this.viewId, uISPrimeEventStorageModel.viewId);
    }

    public final String getPageId() {
        return this.pageId;
    }

    @NotNull
    public final UISPrimePayload getPayload() {
        return this.payload;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        int iHashCode = this.payload.hashCode() * 31;
        String str = this.pageId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.viewId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UISPrimeEventStorageModel(payload=" + this.payload + ", pageId=" + this.pageId + ", viewId=" + this.viewId + ")";
    }
}
