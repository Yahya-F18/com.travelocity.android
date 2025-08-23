package jh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewInitializationMetricsState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ljh0/g;", "", "", "initializationTime", "Ljh0/f;", "config", "Ljh0/a;", "noValueReason", "<init>", "(Ljava/lang/Long;Ljh0/f;Ljh0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "Ljh0/f;", "()Ljh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljh0/a;", "()Ljh0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: jh0.g, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ViewInitializationMetricsState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Long initializationTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC36631f config;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final InterfaceC36626a noValueReason;

    public ViewInitializationMetricsState(Long l14, @NotNull EnumC36631f config, InterfaceC36626a interfaceC36626a) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.initializationTime = l14;
        this.config = config;
        this.noValueReason = interfaceC36626a;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC36631f getConfig() {
        return this.config;
    }

    /* renamed from: b, reason: from getter */
    public final Long getInitializationTime() {
        return this.initializationTime;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC36626a getNoValueReason() {
        return this.noValueReason;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewInitializationMetricsState)) {
            return false;
        }
        ViewInitializationMetricsState viewInitializationMetricsState = (ViewInitializationMetricsState) other;
        return Intrinsics.m123810e(this.initializationTime, viewInitializationMetricsState.initializationTime) && this.config == viewInitializationMetricsState.config && Intrinsics.m123810e(this.noValueReason, viewInitializationMetricsState.noValueReason);
    }

    public int hashCode() {
        Long l14 = this.initializationTime;
        int iHashCode = (((l14 == null ? 0 : l14.hashCode()) * 31) + this.config.hashCode()) * 31;
        InterfaceC36626a interfaceC36626a = this.noValueReason;
        return iHashCode + (interfaceC36626a != null ? interfaceC36626a.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ViewInitializationMetricsState(initializationTime=" + this.initializationTime + ", config=" + this.config + ", noValueReason=" + this.noValueReason + ")";
    }
}
