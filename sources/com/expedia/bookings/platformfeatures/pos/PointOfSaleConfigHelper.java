package com.expedia.bookings.platformfeatures.pos;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointOfSaleConfigHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleConfigHelper;", "", "assetSource", "Lcom/expedia/bookings/platformfeatures/pos/AssetSource;", "posConfigFilename", "", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/AssetSource;Ljava/lang/String;)V", "openPointOfSaleConfiguration", "Ljava/io/InputStream;", "openExpediaSuggestSupportedLocalesConfig", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PointOfSaleConfigHelper {

    @NotNull
    private final AssetSource assetSource;

    @NotNull
    private final String posConfigFilename;

    public PointOfSaleConfigHelper(@NotNull AssetSource assetSource, @NotNull String posConfigFilename) {
        Intrinsics.checkNotNullParameter(assetSource, "assetSource");
        Intrinsics.checkNotNullParameter(posConfigFilename, "posConfigFilename");
        this.assetSource = assetSource;
        this.posConfigFilename = posConfigFilename;
    }

    @NotNull
    public final InputStream openExpediaSuggestSupportedLocalesConfig() {
        return this.assetSource.open("ExpediaSharedData/Sources/ExpediaSharedData/Resources/ExpediaSuggestSupportedLocales.json");
    }

    @NotNull
    public final InputStream openPointOfSaleConfiguration() {
        return this.assetSource.open(this.posConfigFilename);
    }
}
