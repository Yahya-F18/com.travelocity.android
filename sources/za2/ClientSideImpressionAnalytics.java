package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideImpressionAnalytics.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lza2/c;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lza2/r;", "uisPrimeClientSideAnalytics", "<init>", "(Lmd0/vr0;Lza2/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Lza2/r;", "()Lza2/r;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ClientSideImpressionAnalytics {

    /* renamed from: c */
    public static final int f359297c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

    public ClientSideImpressionAnalytics(vr0 vr0Var, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
        this.eventType = vr0Var;
        this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
        return this.uisPrimeClientSideAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideImpressionAnalytics)) {
            return false;
        }
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = (ClientSideImpressionAnalytics) other;
        return this.eventType == clientSideImpressionAnalytics.eventType && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, clientSideImpressionAnalytics.uisPrimeClientSideAnalytics);
    }

    public int hashCode() {
        vr0 vr0Var = this.eventType;
        return ((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.uisPrimeClientSideAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientSideImpressionAnalytics(eventType=" + this.eventType + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
    }
}
