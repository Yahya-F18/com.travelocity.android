package com.expedia.android.maps.api.configuration;

import android.graphics.Color;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapPolygonConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGMapPolygonConfiguration.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u00012BË\u0001\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002\u0012\u001a\b\u0002\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u000e0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\"\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\"\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\"\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\"\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\"\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u000e0\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013JÔ\u0001\u0010\u001a\u001a\u00020\u00002\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u001a\b\u0002\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00022\u001a\b\u0002\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00022\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00022\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u000e0\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R)\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0013R)\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u0013R)\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010\u0013R)\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b(\u0010\u0013R)\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b)\u0010\u0013R)\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b*\u0010\u0013R)\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u000e0\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b+\u0010\u0013R\u001b\u00101\u001a\u00020,8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration;", "", "", "", "", "Ll2/h;", "lineWidth", "Landroid/graphics/Color;", "lineColor", "fillColor", "", "show", "clickable", "geodesic", "", "zIndex", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getLineWidth", "getLineColor", "getFillColor", "getShow", "getClickable", "getGeodesic", "getZIndex", "Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration$EGMapPolygonConfigurationInternal;", "internalConfig$delegate", "Lkotlin/Lazy;", "getInternalConfig$com_expedia_android_maps", "()Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration$EGMapPolygonConfigurationInternal;", "internalConfig", "EGMapPolygonConfigurationInternal", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapPolygonConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final Map<Set<String>, Boolean> clickable;

    @NotNull
    private final Map<Set<String>, Color> fillColor;

    @NotNull
    private final Map<Set<String>, Boolean> geodesic;

    /* renamed from: internalConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy internalConfig;

    @NotNull
    private final Map<Set<String>, Color> lineColor;

    @NotNull
    private final Map<Set<String>, C42759h> lineWidth;

    @NotNull
    private final Map<Set<String>, Boolean> show;

    @NotNull
    private final Map<Set<String>, Float> zIndex;

    public EGMapPolygonConfiguration() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ EGMapPolygonConfiguration copy$default(EGMapPolygonConfiguration eGMapPolygonConfiguration, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = eGMapPolygonConfiguration.lineWidth;
        }
        if ((i14 & 2) != 0) {
            map2 = eGMapPolygonConfiguration.lineColor;
        }
        if ((i14 & 4) != 0) {
            map3 = eGMapPolygonConfiguration.fillColor;
        }
        if ((i14 & 8) != 0) {
            map4 = eGMapPolygonConfiguration.show;
        }
        if ((i14 & 16) != 0) {
            map5 = eGMapPolygonConfiguration.clickable;
        }
        if ((i14 & 32) != 0) {
            map6 = eGMapPolygonConfiguration.geodesic;
        }
        if ((i14 & 64) != 0) {
            map7 = eGMapPolygonConfiguration.zIndex;
        }
        Map map8 = map6;
        Map map9 = map7;
        Map map10 = map5;
        Map map11 = map3;
        return eGMapPolygonConfiguration.copy(map, map2, map11, map4, map10, map8, map9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGMapPolygonConfigurationInternal internalConfig_delegate$lambda$0(EGMapPolygonConfiguration eGMapPolygonConfiguration) {
        return new EGMapPolygonConfigurationInternal(eGMapPolygonConfiguration);
    }

    @NotNull
    public final Map<Set<String>, C42759h> component1() {
        return this.lineWidth;
    }

    @NotNull
    public final Map<Set<String>, Color> component2() {
        return this.lineColor;
    }

    @NotNull
    public final Map<Set<String>, Color> component3() {
        return this.fillColor;
    }

    @NotNull
    public final Map<Set<String>, Boolean> component4() {
        return this.show;
    }

    @NotNull
    public final Map<Set<String>, Boolean> component5() {
        return this.clickable;
    }

    @NotNull
    public final Map<Set<String>, Boolean> component6() {
        return this.geodesic;
    }

    @NotNull
    public final Map<Set<String>, Float> component7() {
        return this.zIndex;
    }

    @NotNull
    public final EGMapPolygonConfiguration copy(@NotNull Map<Set<String>, C42759h> lineWidth, @NotNull Map<Set<String>, ? extends Color> lineColor, @NotNull Map<Set<String>, ? extends Color> fillColor, @NotNull Map<Set<String>, Boolean> show, @NotNull Map<Set<String>, Boolean> clickable, @NotNull Map<Set<String>, Boolean> geodesic, @NotNull Map<Set<String>, Float> zIndex) {
        Intrinsics.checkNotNullParameter(lineWidth, "lineWidth");
        Intrinsics.checkNotNullParameter(lineColor, "lineColor");
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(clickable, "clickable");
        Intrinsics.checkNotNullParameter(geodesic, "geodesic");
        Intrinsics.checkNotNullParameter(zIndex, "zIndex");
        return new EGMapPolygonConfiguration(lineWidth, lineColor, fillColor, show, clickable, geodesic, zIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapPolygonConfiguration)) {
            return false;
        }
        EGMapPolygonConfiguration eGMapPolygonConfiguration = (EGMapPolygonConfiguration) other;
        return Intrinsics.m123810e(this.lineWidth, eGMapPolygonConfiguration.lineWidth) && Intrinsics.m123810e(this.lineColor, eGMapPolygonConfiguration.lineColor) && Intrinsics.m123810e(this.fillColor, eGMapPolygonConfiguration.fillColor) && Intrinsics.m123810e(this.show, eGMapPolygonConfiguration.show) && Intrinsics.m123810e(this.clickable, eGMapPolygonConfiguration.clickable) && Intrinsics.m123810e(this.geodesic, eGMapPolygonConfiguration.geodesic) && Intrinsics.m123810e(this.zIndex, eGMapPolygonConfiguration.zIndex);
    }

    @NotNull
    public final Map<Set<String>, Boolean> getClickable() {
        return this.clickable;
    }

    @NotNull
    public final Map<Set<String>, Color> getFillColor() {
        return this.fillColor;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final EGMapPolygonConfigurationInternal getInternalConfig$com_expedia_android_maps() {
        return (EGMapPolygonConfigurationInternal) this.internalConfig.getValue();
    }

    @NotNull
    public final Map<Set<String>, Color> getLineColor() {
        return this.lineColor;
    }

    @NotNull
    public final Map<Set<String>, C42759h> getLineWidth() {
        return this.lineWidth;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getShow() {
        return this.show;
    }

    @NotNull
    public final Map<Set<String>, Float> getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((this.lineWidth.hashCode() * 31) + this.lineColor.hashCode()) * 31) + this.fillColor.hashCode()) * 31) + this.show.hashCode()) * 31) + this.clickable.hashCode()) * 31) + this.geodesic.hashCode()) * 31) + this.zIndex.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGMapPolygonConfiguration(lineWidth=" + this.lineWidth + ", lineColor=" + this.lineColor + ", fillColor=" + this.fillColor + ", show=" + this.show + ", clickable=" + this.clickable + ", geodesic=" + this.geodesic + ", zIndex=" + this.zIndex + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGMapPolygonConfiguration(@NotNull Map<Set<String>, C42759h> lineWidth, @NotNull Map<Set<String>, ? extends Color> lineColor, @NotNull Map<Set<String>, ? extends Color> fillColor, @NotNull Map<Set<String>, Boolean> show, @NotNull Map<Set<String>, Boolean> clickable, @NotNull Map<Set<String>, Boolean> geodesic, @NotNull Map<Set<String>, Float> zIndex) {
        Intrinsics.checkNotNullParameter(lineWidth, "lineWidth");
        Intrinsics.checkNotNullParameter(lineColor, "lineColor");
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(clickable, "clickable");
        Intrinsics.checkNotNullParameter(geodesic, "geodesic");
        Intrinsics.checkNotNullParameter(zIndex, "zIndex");
        this.lineWidth = lineWidth;
        this.lineColor = lineColor;
        this.fillColor = fillColor;
        this.show = show;
        this.clickable = clickable;
        this.geodesic = geodesic;
        this.zIndex = zIndex;
        this.internalConfig = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n53.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EGMapPolygonConfiguration.internalConfig_delegate$lambda$0(this.f215197d);
            }
        });
    }

    /* compiled from: EGMapPolygonConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001Bç\u0001\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u0002\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u0002\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002\u0012\u001e\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002\u0012\u001e\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u00030\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J(\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J(\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J(\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J(\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J(\u0010\u001c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J(\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017Jþ\u0001\u0010\u001e\u001a\u00020\u00002 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u00022 \b\u0002\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u00022 \b\u0002\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00022 \b\u0002\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00022 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00022 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R/\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0017R/\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b*\u0010\u0017R/\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b+\u0010\u0017R/\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b,\u0010\u0017R/\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b-\u0010\u0017R/\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b.\u0010\u0017R/\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b/\u0010\u0017¨\u00060"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration$EGMapPolygonConfigurationInternal;", "", "", "Lkotlin/Pair;", "", "", "Ll2/h;", "lineWidth", "Landroid/graphics/Color;", "lineColor", "fillColor", "", "show", "clickable", "geodesic", "", "zIndex", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration;", "config", "(Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/expedia/android/maps/api/configuration/EGMapPolygonConfiguration$EGMapPolygonConfigurationInternal;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getLineWidth", "getLineColor", "getFillColor", "getShow", "getClickable", "getGeodesic", "getZIndex", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class EGMapPolygonConfigurationInternal {
        public static final int $stable = 8;

        @NotNull
        private final List<Pair<Set<String>, Boolean>> clickable;

        @NotNull
        private final List<Pair<Set<String>, Color>> fillColor;

        @NotNull
        private final List<Pair<Set<String>, Boolean>> geodesic;

        @NotNull
        private final List<Pair<Set<String>, Color>> lineColor;

        @NotNull
        private final List<Pair<Set<String>, C42759h>> lineWidth;

        @NotNull
        private final List<Pair<Set<String>, Boolean>> show;

        @NotNull
        private final List<Pair<Set<String>, Float>> zIndex;

        /* JADX WARN: Multi-variable type inference failed */
        public EGMapPolygonConfigurationInternal(@NotNull List<? extends Pair<? extends Set<String>, C42759h>> lineWidth, @NotNull List<? extends Pair<? extends Set<String>, ? extends Color>> lineColor, @NotNull List<? extends Pair<? extends Set<String>, ? extends Color>> fillColor, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> show, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> clickable, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> geodesic, @NotNull List<? extends Pair<? extends Set<String>, Float>> zIndex) {
            Intrinsics.checkNotNullParameter(lineWidth, "lineWidth");
            Intrinsics.checkNotNullParameter(lineColor, "lineColor");
            Intrinsics.checkNotNullParameter(fillColor, "fillColor");
            Intrinsics.checkNotNullParameter(show, "show");
            Intrinsics.checkNotNullParameter(clickable, "clickable");
            Intrinsics.checkNotNullParameter(geodesic, "geodesic");
            Intrinsics.checkNotNullParameter(zIndex, "zIndex");
            this.lineWidth = lineWidth;
            this.lineColor = lineColor;
            this.fillColor = fillColor;
            this.show = show;
            this.clickable = clickable;
            this.geodesic = geodesic;
            this.zIndex = zIndex;
        }

        public static /* synthetic */ EGMapPolygonConfigurationInternal copy$default(EGMapPolygonConfigurationInternal eGMapPolygonConfigurationInternal, List list, List list2, List list3, List list4, List list5, List list6, List list7, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = eGMapPolygonConfigurationInternal.lineWidth;
            }
            if ((i14 & 2) != 0) {
                list2 = eGMapPolygonConfigurationInternal.lineColor;
            }
            if ((i14 & 4) != 0) {
                list3 = eGMapPolygonConfigurationInternal.fillColor;
            }
            if ((i14 & 8) != 0) {
                list4 = eGMapPolygonConfigurationInternal.show;
            }
            if ((i14 & 16) != 0) {
                list5 = eGMapPolygonConfigurationInternal.clickable;
            }
            if ((i14 & 32) != 0) {
                list6 = eGMapPolygonConfigurationInternal.geodesic;
            }
            if ((i14 & 64) != 0) {
                list7 = eGMapPolygonConfigurationInternal.zIndex;
            }
            List list8 = list6;
            List list9 = list7;
            List list10 = list5;
            List list11 = list3;
            return eGMapPolygonConfigurationInternal.copy(list, list2, list11, list4, list10, list8, list9);
        }

        @NotNull
        public final List<Pair<Set<String>, C42759h>> component1() {
            return this.lineWidth;
        }

        @NotNull
        public final List<Pair<Set<String>, Color>> component2() {
            return this.lineColor;
        }

        @NotNull
        public final List<Pair<Set<String>, Color>> component3() {
            return this.fillColor;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> component4() {
            return this.show;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> component5() {
            return this.clickable;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> component6() {
            return this.geodesic;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> component7() {
            return this.zIndex;
        }

        @NotNull
        public final EGMapPolygonConfigurationInternal copy(@NotNull List<? extends Pair<? extends Set<String>, C42759h>> lineWidth, @NotNull List<? extends Pair<? extends Set<String>, ? extends Color>> lineColor, @NotNull List<? extends Pair<? extends Set<String>, ? extends Color>> fillColor, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> show, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> clickable, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> geodesic, @NotNull List<? extends Pair<? extends Set<String>, Float>> zIndex) {
            Intrinsics.checkNotNullParameter(lineWidth, "lineWidth");
            Intrinsics.checkNotNullParameter(lineColor, "lineColor");
            Intrinsics.checkNotNullParameter(fillColor, "fillColor");
            Intrinsics.checkNotNullParameter(show, "show");
            Intrinsics.checkNotNullParameter(clickable, "clickable");
            Intrinsics.checkNotNullParameter(geodesic, "geodesic");
            Intrinsics.checkNotNullParameter(zIndex, "zIndex");
            return new EGMapPolygonConfigurationInternal(lineWidth, lineColor, fillColor, show, clickable, geodesic, zIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EGMapPolygonConfigurationInternal)) {
                return false;
            }
            EGMapPolygonConfigurationInternal eGMapPolygonConfigurationInternal = (EGMapPolygonConfigurationInternal) other;
            return Intrinsics.m123810e(this.lineWidth, eGMapPolygonConfigurationInternal.lineWidth) && Intrinsics.m123810e(this.lineColor, eGMapPolygonConfigurationInternal.lineColor) && Intrinsics.m123810e(this.fillColor, eGMapPolygonConfigurationInternal.fillColor) && Intrinsics.m123810e(this.show, eGMapPolygonConfigurationInternal.show) && Intrinsics.m123810e(this.clickable, eGMapPolygonConfigurationInternal.clickable) && Intrinsics.m123810e(this.geodesic, eGMapPolygonConfigurationInternal.geodesic) && Intrinsics.m123810e(this.zIndex, eGMapPolygonConfigurationInternal.zIndex);
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> getClickable() {
            return this.clickable;
        }

        @NotNull
        public final List<Pair<Set<String>, Color>> getFillColor() {
            return this.fillColor;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> getGeodesic() {
            return this.geodesic;
        }

        @NotNull
        public final List<Pair<Set<String>, Color>> getLineColor() {
            return this.lineColor;
        }

        @NotNull
        public final List<Pair<Set<String>, C42759h>> getLineWidth() {
            return this.lineWidth;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> getShow() {
            return this.show;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> getZIndex() {
            return this.zIndex;
        }

        public int hashCode() {
            return (((((((((((this.lineWidth.hashCode() * 31) + this.lineColor.hashCode()) * 31) + this.fillColor.hashCode()) * 31) + this.show.hashCode()) * 31) + this.clickable.hashCode()) * 31) + this.geodesic.hashCode()) * 31) + this.zIndex.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGMapPolygonConfigurationInternal(lineWidth=" + this.lineWidth + ", lineColor=" + this.lineColor + ", fillColor=" + this.fillColor + ", show=" + this.show + ", clickable=" + this.clickable + ", geodesic=" + this.geodesic + ", zIndex=" + this.zIndex + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EGMapPolygonConfigurationInternal(@NotNull EGMapPolygonConfiguration config) {
            this(ExtensionsAndHelpersKt.toSortedPairList(config.getLineWidth()), ExtensionsAndHelpersKt.toSortedPairList(config.getLineColor()), ExtensionsAndHelpersKt.toSortedPairList(config.getFillColor()), ExtensionsAndHelpersKt.toSortedPairList(config.getShow()), ExtensionsAndHelpersKt.toSortedPairList(config.getClickable()), ExtensionsAndHelpersKt.toSortedPairList(config.getGeodesic()), ExtensionsAndHelpersKt.toSortedPairList(config.getZIndex()));
            Intrinsics.checkNotNullParameter(config, "config");
        }
    }

    public /* synthetic */ EGMapPolygonConfiguration(Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getLineWidth() : map, (i14 & 2) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getLineColor() : map2, (i14 & 4) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getFillColor() : map3, (i14 & 8) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getShow() : map4, (i14 & 16) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getClickable() : map5, (i14 & 32) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getGeodesic() : map6, (i14 & 64) != 0 ? DefaultEGMapPolygonConfiguration.INSTANCE.getZIndex() : map7);
    }
}
