package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapGesturesConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u001b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001cJ\u000e\u0010\u001d\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b J\u000e\u0010!\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\"J1\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\nR\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\n¨\u0006*"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapGesturesConfiguration;", "", "_rotationEnabled", "", "_scrollEnabled", "_tiltEnabled", "_zoomEnabled", "<init>", "(ZZZZ)V", "get_rotationEnabled$com_expedia_android_maps", "()Z", "set_rotationEnabled$com_expedia_android_maps", "(Z)V", "get_scrollEnabled$com_expedia_android_maps", "set_scrollEnabled$com_expedia_android_maps", "get_tiltEnabled$com_expedia_android_maps", "set_tiltEnabled$com_expedia_android_maps", "get_zoomEnabled$com_expedia_android_maps", "set_zoomEnabled$com_expedia_android_maps", "rotationEnabled", "getRotationEnabled", "scrollEnabled", "getScrollEnabled", "tiltEnabled", "getTiltEnabled", "zoomEnabled", "getZoomEnabled", "component1", "component1$com_expedia_android_maps", "component2", "component2$com_expedia_android_maps", "component3", "component3$com_expedia_android_maps", "component4", "component4$com_expedia_android_maps", "copy", "equals", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapGesturesConfiguration {
    public static final int $stable = 8;
    private boolean _rotationEnabled;
    private boolean _scrollEnabled;
    private boolean _tiltEnabled;
    private boolean _zoomEnabled;

    public EGMapGesturesConfiguration() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ EGMapGesturesConfiguration copy$default(EGMapGesturesConfiguration eGMapGesturesConfiguration, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = eGMapGesturesConfiguration._rotationEnabled;
        }
        if ((i14 & 2) != 0) {
            z15 = eGMapGesturesConfiguration._scrollEnabled;
        }
        if ((i14 & 4) != 0) {
            z16 = eGMapGesturesConfiguration._tiltEnabled;
        }
        if ((i14 & 8) != 0) {
            z17 = eGMapGesturesConfiguration._zoomEnabled;
        }
        return eGMapGesturesConfiguration.copy(z14, z15, z16, z17);
    }

    /* renamed from: component1$com_expedia_android_maps, reason: from getter */
    public final boolean get_rotationEnabled() {
        return this._rotationEnabled;
    }

    /* renamed from: component2$com_expedia_android_maps, reason: from getter */
    public final boolean get_scrollEnabled() {
        return this._scrollEnabled;
    }

    /* renamed from: component3$com_expedia_android_maps, reason: from getter */
    public final boolean get_tiltEnabled() {
        return this._tiltEnabled;
    }

    /* renamed from: component4$com_expedia_android_maps, reason: from getter */
    public final boolean get_zoomEnabled() {
        return this._zoomEnabled;
    }

    @NotNull
    public final EGMapGesturesConfiguration copy(boolean _rotationEnabled, boolean _scrollEnabled, boolean _tiltEnabled, boolean _zoomEnabled) {
        return new EGMapGesturesConfiguration(_rotationEnabled, _scrollEnabled, _tiltEnabled, _zoomEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapGesturesConfiguration)) {
            return false;
        }
        EGMapGesturesConfiguration eGMapGesturesConfiguration = (EGMapGesturesConfiguration) other;
        return this._rotationEnabled == eGMapGesturesConfiguration._rotationEnabled && this._scrollEnabled == eGMapGesturesConfiguration._scrollEnabled && this._tiltEnabled == eGMapGesturesConfiguration._tiltEnabled && this._zoomEnabled == eGMapGesturesConfiguration._zoomEnabled;
    }

    public final boolean getRotationEnabled() {
        return this._rotationEnabled;
    }

    public final boolean getScrollEnabled() {
        return this._scrollEnabled;
    }

    public final boolean getTiltEnabled() {
        return this._tiltEnabled;
    }

    public final boolean getZoomEnabled() {
        return this._zoomEnabled;
    }

    public final boolean get_rotationEnabled$com_expedia_android_maps() {
        return this._rotationEnabled;
    }

    public final boolean get_scrollEnabled$com_expedia_android_maps() {
        return this._scrollEnabled;
    }

    public final boolean get_tiltEnabled$com_expedia_android_maps() {
        return this._tiltEnabled;
    }

    public final boolean get_zoomEnabled$com_expedia_android_maps() {
        return this._zoomEnabled;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this._rotationEnabled) * 31) + Boolean.hashCode(this._scrollEnabled)) * 31) + Boolean.hashCode(this._tiltEnabled)) * 31) + Boolean.hashCode(this._zoomEnabled);
    }

    public final void set_rotationEnabled$com_expedia_android_maps(boolean z14) {
        this._rotationEnabled = z14;
    }

    public final void set_scrollEnabled$com_expedia_android_maps(boolean z14) {
        this._scrollEnabled = z14;
    }

    public final void set_tiltEnabled$com_expedia_android_maps(boolean z14) {
        this._tiltEnabled = z14;
    }

    public final void set_zoomEnabled$com_expedia_android_maps(boolean z14) {
        this._zoomEnabled = z14;
    }

    @NotNull
    public String toString() {
        return "EGMapGesturesConfiguration(_rotationEnabled=" + this._rotationEnabled + ", _scrollEnabled=" + this._scrollEnabled + ", _tiltEnabled=" + this._tiltEnabled + ", _zoomEnabled=" + this._zoomEnabled + ")";
    }

    public EGMapGesturesConfiguration(boolean z14, boolean z15, boolean z16, boolean z17) {
        this._rotationEnabled = z14;
        this._scrollEnabled = z15;
        this._tiltEnabled = z16;
        this._zoomEnabled = z17;
    }

    public /* synthetic */ EGMapGesturesConfiguration(boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? true : z16, (i14 & 8) != 0 ? true : z17);
    }
}
