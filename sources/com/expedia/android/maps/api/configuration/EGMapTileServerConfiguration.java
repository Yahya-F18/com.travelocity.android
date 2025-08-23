package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapTileServerConfiguration.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\"\b\u0002\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J#\u0010/\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\nHÆ\u0003Jw\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\"\b\u0002\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\nHÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0005HÖ\u0001J\t\u00104\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R4\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u00065"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapTileServerConfiguration;", "", "tileServerEnabled", "", "maxZoomTileServer", "", "minZoomTileServer", "tileset", "Lcom/expedia/android/maps/api/configuration/Tilesets;", "query", "", "", "timeout", "", "queryByZoom", "<init>", "(ZIILcom/expedia/android/maps/api/configuration/Tilesets;Ljava/util/Map;JLjava/util/Map;)V", "getTileServerEnabled", "()Z", "setTileServerEnabled", "(Z)V", "getMaxZoomTileServer", "()I", "setMaxZoomTileServer", "(I)V", "getMinZoomTileServer", "setMinZoomTileServer", "getTileset", "()Lcom/expedia/android/maps/api/configuration/Tilesets;", "setTileset", "(Lcom/expedia/android/maps/api/configuration/Tilesets;)V", "getQuery", "()Ljava/util/Map;", "setQuery", "(Ljava/util/Map;)V", "getTimeout", "()J", "setTimeout", "(J)V", "getQueryByZoom", "setQueryByZoom", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapTileServerConfiguration {
    public static final int $stable = 8;
    private int maxZoomTileServer;
    private int minZoomTileServer;
    private Map<String, String> query;
    private Map<Integer, ? extends Map<String, String>> queryByZoom;
    private boolean tileServerEnabled;

    @NotNull
    private Tilesets tileset;
    private long timeout;

    public EGMapTileServerConfiguration() {
        this(false, 0, 0, null, null, 0L, null, 127, null);
    }

    public static /* synthetic */ EGMapTileServerConfiguration copy$default(EGMapTileServerConfiguration eGMapTileServerConfiguration, boolean z14, int i14, int i15, Tilesets tilesets, Map map, long j14, Map map2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z14 = eGMapTileServerConfiguration.tileServerEnabled;
        }
        if ((i16 & 2) != 0) {
            i14 = eGMapTileServerConfiguration.maxZoomTileServer;
        }
        if ((i16 & 4) != 0) {
            i15 = eGMapTileServerConfiguration.minZoomTileServer;
        }
        if ((i16 & 8) != 0) {
            tilesets = eGMapTileServerConfiguration.tileset;
        }
        if ((i16 & 16) != 0) {
            map = eGMapTileServerConfiguration.query;
        }
        if ((i16 & 32) != 0) {
            j14 = eGMapTileServerConfiguration.timeout;
        }
        if ((i16 & 64) != 0) {
            map2 = eGMapTileServerConfiguration.queryByZoom;
        }
        Map map3 = map2;
        long j15 = j14;
        Map map4 = map;
        int i17 = i15;
        return eGMapTileServerConfiguration.copy(z14, i14, i17, tilesets, map4, j15, map3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getTileServerEnabled() {
        return this.tileServerEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxZoomTileServer() {
        return this.maxZoomTileServer;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMinZoomTileServer() {
        return this.minZoomTileServer;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Tilesets getTileset() {
        return this.tileset;
    }

    public final Map<String, String> component5() {
        return this.query;
    }

    /* renamed from: component6, reason: from getter */
    public final long getTimeout() {
        return this.timeout;
    }

    public final Map<Integer, Map<String, String>> component7() {
        return this.queryByZoom;
    }

    @NotNull
    public final EGMapTileServerConfiguration copy(boolean tileServerEnabled, int maxZoomTileServer, int minZoomTileServer, @NotNull Tilesets tileset, Map<String, String> query, long timeout, Map<Integer, ? extends Map<String, String>> queryByZoom) {
        Intrinsics.checkNotNullParameter(tileset, "tileset");
        return new EGMapTileServerConfiguration(tileServerEnabled, maxZoomTileServer, minZoomTileServer, tileset, query, timeout, queryByZoom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapTileServerConfiguration)) {
            return false;
        }
        EGMapTileServerConfiguration eGMapTileServerConfiguration = (EGMapTileServerConfiguration) other;
        return this.tileServerEnabled == eGMapTileServerConfiguration.tileServerEnabled && this.maxZoomTileServer == eGMapTileServerConfiguration.maxZoomTileServer && this.minZoomTileServer == eGMapTileServerConfiguration.minZoomTileServer && this.tileset == eGMapTileServerConfiguration.tileset && Intrinsics.m123810e(this.query, eGMapTileServerConfiguration.query) && this.timeout == eGMapTileServerConfiguration.timeout && Intrinsics.m123810e(this.queryByZoom, eGMapTileServerConfiguration.queryByZoom);
    }

    public final int getMaxZoomTileServer() {
        return this.maxZoomTileServer;
    }

    public final int getMinZoomTileServer() {
        return this.minZoomTileServer;
    }

    public final Map<String, String> getQuery() {
        return this.query;
    }

    public final Map<Integer, Map<String, String>> getQueryByZoom() {
        return this.queryByZoom;
    }

    public final boolean getTileServerEnabled() {
        return this.tileServerEnabled;
    }

    @NotNull
    public final Tilesets getTileset() {
        return this.tileset;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.tileServerEnabled) * 31) + Integer.hashCode(this.maxZoomTileServer)) * 31) + Integer.hashCode(this.minZoomTileServer)) * 31) + this.tileset.hashCode()) * 31;
        Map<String, String> map = this.query;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + Long.hashCode(this.timeout)) * 31;
        Map<Integer, ? extends Map<String, String>> map2 = this.queryByZoom;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final void setMaxZoomTileServer(int i14) {
        this.maxZoomTileServer = i14;
    }

    public final void setMinZoomTileServer(int i14) {
        this.minZoomTileServer = i14;
    }

    public final void setQuery(Map<String, String> map) {
        this.query = map;
    }

    public final void setQueryByZoom(Map<Integer, ? extends Map<String, String>> map) {
        this.queryByZoom = map;
    }

    public final void setTileServerEnabled(boolean z14) {
        this.tileServerEnabled = z14;
    }

    public final void setTileset(@NotNull Tilesets tilesets) {
        Intrinsics.checkNotNullParameter(tilesets, "<set-?>");
        this.tileset = tilesets;
    }

    public final void setTimeout(long j14) {
        this.timeout = j14;
    }

    @NotNull
    public String toString() {
        return "EGMapTileServerConfiguration(tileServerEnabled=" + this.tileServerEnabled + ", maxZoomTileServer=" + this.maxZoomTileServer + ", minZoomTileServer=" + this.minZoomTileServer + ", tileset=" + this.tileset + ", query=" + this.query + ", timeout=" + this.timeout + ", queryByZoom=" + this.queryByZoom + ")";
    }

    public EGMapTileServerConfiguration(boolean z14, int i14, int i15, @NotNull Tilesets tileset, Map<String, String> map, long j14, Map<Integer, ? extends Map<String, String>> map2) {
        Intrinsics.checkNotNullParameter(tileset, "tileset");
        this.tileServerEnabled = z14;
        this.maxZoomTileServer = i14;
        this.minZoomTileServer = i15;
        this.tileset = tileset;
        this.query = map;
        this.timeout = j14;
        this.queryByZoom = map2;
    }

    public /* synthetic */ EGMapTileServerConfiguration(boolean z14, int i14, int i15, Tilesets tilesets, Map map, long j14, Map map2, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? false : z14, (i16 & 2) != 0 ? 19 : i14, (i16 & 4) != 0 ? 9 : i15, (i16 & 8) != 0 ? DefaultTileServerConfiguration.INSTANCE.getTileset() : tilesets, (i16 & 16) != 0 ? DefaultTileServerConfiguration.INSTANCE.getQuery() : map, (i16 & 32) != 0 ? DefaultTileServerConfiguration.timeout : j14, (i16 & 64) != 0 ? DefaultTileServerConfiguration.INSTANCE.getQueryByZoom() : map2);
    }
}
