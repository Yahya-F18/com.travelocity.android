package com.expedia.android.maps.compose;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/compose/EGMapEvent;", "", "FeatureSelect", "FeatureDeselect", "Lcom/expedia/android/maps/compose/EGMapEvent$FeatureDeselect;", "Lcom/expedia/android/maps/compose/EGMapEvent$FeatureSelect;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapEvent {

    /* compiled from: EGMapEvent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/android/maps/compose/EGMapEvent$FeatureDeselect;", "Lcom/expedia/android/maps/compose/EGMapEvent;", "<init>", "()V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FeatureDeselect implements EGMapEvent {
        public static final int $stable = 0;

        @NotNull
        public static final FeatureDeselect INSTANCE = new FeatureDeselect();

        private FeatureDeselect() {
        }
    }

    /* compiled from: EGMapEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/compose/EGMapEvent$FeatureSelect;", "Lcom/expedia/android/maps/compose/EGMapEvent;", "feature", "Lcom/expedia/android/maps/api/MapFeature;", "<init>", "(Lcom/expedia/android/maps/api/MapFeature;)V", "getFeature", "()Lcom/expedia/android/maps/api/MapFeature;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FeatureSelect implements EGMapEvent {
        public static final int $stable = 8;

        @NotNull
        private final MapFeature feature;

        public FeatureSelect(@NotNull MapFeature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            this.feature = feature;
        }

        public static /* synthetic */ FeatureSelect copy$default(FeatureSelect featureSelect, MapFeature mapFeature, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                mapFeature = featureSelect.feature;
            }
            return featureSelect.copy(mapFeature);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final MapFeature getFeature() {
            return this.feature;
        }

        @NotNull
        public final FeatureSelect copy(@NotNull MapFeature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return new FeatureSelect(feature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeatureSelect) && Intrinsics.m123810e(this.feature, ((FeatureSelect) other).feature);
        }

        @NotNull
        public final MapFeature getFeature() {
            return this.feature;
        }

        public int hashCode() {
            return this.feature.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeatureSelect(feature=" + this.feature + ")";
        }
    }
}
