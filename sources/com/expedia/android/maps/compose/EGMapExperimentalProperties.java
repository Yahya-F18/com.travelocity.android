package com.expedia.android.maps.compose;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapExperimentalProperties.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/compose/EGMapExperimentalProperties;", "", "useAdvancedMarkers", "", "useLegacyRenderer", "<init>", "(ZZ)V", "getUseAdvancedMarkers", "()Z", "getUseLegacyRenderer", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapExperimentalProperties {
    public static final int $stable = 0;
    private final boolean useAdvancedMarkers;
    private final boolean useLegacyRenderer;

    /* JADX WARN: Illegal instructions before constructor call */
    public EGMapExperimentalProperties() {
        boolean z14 = false;
        this(z14, z14, 3, null);
    }

    public static /* synthetic */ EGMapExperimentalProperties copy$default(EGMapExperimentalProperties eGMapExperimentalProperties, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = eGMapExperimentalProperties.useAdvancedMarkers;
        }
        if ((i14 & 2) != 0) {
            z15 = eGMapExperimentalProperties.useLegacyRenderer;
        }
        return eGMapExperimentalProperties.copy(z14, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getUseAdvancedMarkers() {
        return this.useAdvancedMarkers;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getUseLegacyRenderer() {
        return this.useLegacyRenderer;
    }

    @NotNull
    public final EGMapExperimentalProperties copy(boolean useAdvancedMarkers, boolean useLegacyRenderer) {
        return new EGMapExperimentalProperties(useAdvancedMarkers, useLegacyRenderer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapExperimentalProperties)) {
            return false;
        }
        EGMapExperimentalProperties eGMapExperimentalProperties = (EGMapExperimentalProperties) other;
        return this.useAdvancedMarkers == eGMapExperimentalProperties.useAdvancedMarkers && this.useLegacyRenderer == eGMapExperimentalProperties.useLegacyRenderer;
    }

    public final boolean getUseAdvancedMarkers() {
        return this.useAdvancedMarkers;
    }

    public final boolean getUseLegacyRenderer() {
        return this.useLegacyRenderer;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.useAdvancedMarkers) * 31) + Boolean.hashCode(this.useLegacyRenderer);
    }

    @NotNull
    public String toString() {
        return "EGMapExperimentalProperties(useAdvancedMarkers=" + this.useAdvancedMarkers + ", useLegacyRenderer=" + this.useLegacyRenderer + ")";
    }

    public EGMapExperimentalProperties(boolean z14, boolean z15) {
        this.useAdvancedMarkers = z14;
        this.useLegacyRenderer = z15;
    }

    public /* synthetic */ EGMapExperimentalProperties(boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15);
    }
}
