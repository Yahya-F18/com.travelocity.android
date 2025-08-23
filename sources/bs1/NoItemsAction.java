package bs1;

import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoItemsAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lbs1/c;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lbs1/d;", "type", "Las1/c;", "clickAnalytics", "impressionAnalytics", "<init>", "(Ljava/lang/String;Lbs1/d;Las1/c;Las1/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbs1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbs1/d;", "Las1/c;", "()Las1/c;", "d", "getImpressionAnalytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bs1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NoItemsAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC6984d type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    public NoItemsAction(@NotNull String label, @NotNull InterfaceC6984d type, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        this.label = label;
        this.type = type;
        this.clickAnalytics = analyticsUiState;
        this.impressionAnalytics = analyticsUiState2;
    }

    /* renamed from: a, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC6984d getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoItemsAction)) {
            return false;
        }
        NoItemsAction noItemsAction = (NoItemsAction) other;
        return Intrinsics.m123810e(this.label, noItemsAction.label) && Intrinsics.m123810e(this.type, noItemsAction.type) && Intrinsics.m123810e(this.clickAnalytics, noItemsAction.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, noItemsAction.impressionAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + this.type.hashCode()) * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        int iHashCode2 = (iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.impressionAnalytics;
        return iHashCode2 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NoItemsAction(label=" + this.label + ", type=" + this.type + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
