package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapTileServerConfiguration.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0014\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R+\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultTileServerConfiguration;", "", "<init>", "()V", "TileServerEnabled", "", "MaxZoomLevelTileServer", "", "getMaxZoomLevelTileServer$annotations", "MinZoomLevelTileServer", "getMinZoomLevelTileServer$annotations", "tileset", "Lcom/expedia/android/maps/api/configuration/Tilesets;", "getTileset", "()Lcom/expedia/android/maps/api/configuration/Tilesets;", "query", "", "", "getQuery", "()Ljava/util/Map;", "timeout", "", "queryByZoom", "getQueryByZoom", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultTileServerConfiguration {
    public static final int MaxZoomLevelTileServer = 19;
    public static final int MinZoomLevelTileServer = 9;
    public static final boolean TileServerEnabled = false;
    private static final Map<String, String> query = null;
    private static final Map<Integer, Map<String, String>> queryByZoom = null;
    public static final long timeout = 2000;

    @NotNull
    public static final DefaultTileServerConfiguration INSTANCE = new DefaultTileServerConfiguration();

    @NotNull
    private static final Tilesets tileset = Tilesets.BASIC;
    public static final int $stable = 8;

    private DefaultTileServerConfiguration() {
    }

    public final Map<String, String> getQuery() {
        return query;
    }

    public final Map<Integer, Map<String, String>> getQueryByZoom() {
        return queryByZoom;
    }

    @NotNull
    public final Tilesets getTileset() {
        return tileset;
    }

    public static /* synthetic */ void getMaxZoomLevelTileServer$annotations() {
    }

    public static /* synthetic */ void getMinZoomLevelTileServer$annotations() {
    }
}
