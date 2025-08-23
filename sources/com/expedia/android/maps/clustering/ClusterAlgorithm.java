package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ClusterEnum.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "NON_HIERARCHICAL_DISTANCE_BASED", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p(with = ClusterAlgorithmSerializer.class)
/* loaded from: classes3.dex */
public final class ClusterAlgorithm {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClusterAlgorithm[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ClusterAlgorithm NONE = new ClusterAlgorithm(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    @InterfaceC56354o("supercluster")
    public static final ClusterAlgorithm NON_HIERARCHICAL_DISTANCE_BASED = new ClusterAlgorithm("NON_HIERARCHICAL_DISTANCE_BASED", 1);

    /* compiled from: ClusterEnum.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ClusterAlgorithm$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ClusterAlgorithm> serializer() {
            return ClusterAlgorithmSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ ClusterAlgorithm[] $values() {
        return new ClusterAlgorithm[]{NONE, NON_HIERARCHICAL_DISTANCE_BASED};
    }

    static {
        ClusterAlgorithm[] clusterAlgorithmArr$values = $values();
        $VALUES = clusterAlgorithmArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(clusterAlgorithmArr$values);
        INSTANCE = new Companion(null);
    }

    private ClusterAlgorithm(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ClusterAlgorithm> getEntries() {
        return $ENTRIES;
    }

    public static ClusterAlgorithm valueOf(String str) {
        return (ClusterAlgorithm) Enum.valueOf(ClusterAlgorithm.class, str);
    }

    public static ClusterAlgorithm[] values() {
        return (ClusterAlgorithm[]) $VALUES.clone();
    }
}
