package com.expedia.android.maps.api;

import android.graphics.Color;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: MapFeature.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/maps/api/DefaultPolygonConfiguration;", "", "<init>", "()V", "Landroid/graphics/Color;", "fillColor", "Landroid/graphics/Color;", "getFillColor", "()Landroid/graphics/Color;", "lineColor", "getLineColor", "Ll2/h;", "lineWidth", "F", "getLineWidth-D9Ej5fM", "()F", "", "zIndex", "", "show", "Z", "clickable", "geodesic", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DefaultPolygonConfiguration {
    public static final int $stable;

    @NotNull
    public static final DefaultPolygonConfiguration INSTANCE = new DefaultPolygonConfiguration();
    public static final boolean clickable = true;

    @NotNull
    private static final Color fillColor;
    public static final boolean geodesic = true;

    @NotNull
    private static final Color lineColor;
    private static final float lineWidth;
    public static final boolean show = false;
    public static final float zIndex = 0.0f;

    static {
        Color colorValueOf = Color.valueOf(Color.parseColor("#80E6E6E6"));
        Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
        fillColor = colorValueOf;
        Color colorValueOf2 = Color.valueOf(Color.parseColor("#616161"));
        Intrinsics.checkNotNullExpressionValue(colorValueOf2, "valueOf(...)");
        lineColor = colorValueOf2;
        lineWidth = C42759h.m134762p(1);
        $stable = 8;
    }

    private DefaultPolygonConfiguration() {
    }

    @NotNull
    public final Color getFillColor() {
        return fillColor;
    }

    @NotNull
    public final Color getLineColor() {
        return lineColor;
    }

    /* renamed from: getLineWidth-D9Ej5fM, reason: not valid java name */
    public final float m279834getLineWidthD9Ej5fM() {
        return lineWidth;
    }
}
