package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.externalConfig.EnumIgnoreUnknownSerializer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClusterEnum.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ClusterAlgorithmSerializer;", "Lcom/expedia/android/maps/externalConfig/EnumIgnoreUnknownSerializer;", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "<init>", "()V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClusterAlgorithmSerializer extends EnumIgnoreUnknownSerializer<ClusterAlgorithm> {
    public static final int $stable = 0;

    @NotNull
    public static final ClusterAlgorithmSerializer INSTANCE = new ClusterAlgorithmSerializer();

    private ClusterAlgorithmSerializer() {
        super(ClusterAlgorithm.values(), ClusterAlgorithm.NONE);
    }
}
