package qs1;

import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationTopBarModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqs1/d0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Las1/c;", "clickAnalytics", "<init>", "(Ljava/lang/String;Las1/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las1/c;", "()Las1/c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.d0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SupplierViewDetailsModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    public SupplierViewDetailsModel(@NotNull String text, AnalyticsUiState analyticsUiState) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.clickAnalytics = analyticsUiState;
    }

    /* renamed from: a, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupplierViewDetailsModel)) {
            return false;
        }
        SupplierViewDetailsModel supplierViewDetailsModel = (SupplierViewDetailsModel) other;
        return Intrinsics.m123810e(this.text, supplierViewDetailsModel.text) && Intrinsics.m123810e(this.clickAnalytics, supplierViewDetailsModel.clickAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        return iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode());
    }

    @NotNull
    public String toString() {
        return "SupplierViewDetailsModel(text=" + this.text + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
