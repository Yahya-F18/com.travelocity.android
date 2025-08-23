package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.Route;
import com.expedia.android.maps.api.configuration.EGMapRoutesConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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

/* compiled from: EGMapRoutesConfiguration.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0001=BÍ\u0002\u0012 \b\u0002\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0003\u0012 \b\u0002\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u0003\u0012\u001a\b\u0002\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\r0\u0003\u0012\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00110\u0003\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u001a\b\u0002\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00180\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010-\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003HÆ\u0003J!\u0010.\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0003HÆ\u0003J!\u0010/\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u0003HÆ\u0003J\u001b\u00100\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\r0\u0003HÆ\u0003J\u001b\u00101\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u0003HÆ\u0003J\u001b\u00102\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00110\u0003HÆ\u0003J\u001b\u00103\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003HÆ\u0003J\u001b\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003HÆ\u0003J\u001b\u00105\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003HÆ\u0003J\u001b\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003HÆ\u0003J\u001b\u00107\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00180\u0003HÆ\u0003JÏ\u0002\u00108\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032 \b\u0002\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u00032 \b\u0002\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00032\u001a\b\u0002\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\r0\u00032\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u00032\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00110\u00032\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u00032\u001a\b\u0002\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u00032\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u00032\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u00032\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00180\u0003HÆ\u0001J\u0013\u00109\u001a\u00020\u00182\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0011HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R)\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR)\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR)\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR#\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR#\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR#\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00110\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR#\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR#\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR#\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR#\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00130\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR#\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00180\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u001b\u0010'\u001a\u00020(8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u0006>"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "", "actionOnClick", "", "", "", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "actionOnFeatureSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "actionOnFeatureDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "lineStyle", "Lcom/expedia/android/maps/api/Route$LineStyle;", "lineType", "Lcom/expedia/android/maps/api/Route$LineType;", "color", "", OTUXParamsKeys.OT_UX_WIDTH, "", "dashLength", "gapLength", "zIndex", "show", "", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getActionOnClick", "()Ljava/util/Map;", "getActionOnFeatureSelect", "getActionOnFeatureDeselect", "getLineStyle", "getLineType", "getColor", "getWidth", "getDashLength", "getGapLength", "getZIndex", "getShow", "internalConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration$EGMapRoutesConfigurationInternal;", "getInternalConfiguration$com_expedia_android_maps", "()Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration$EGMapRoutesConfigurationInternal;", "internalConfiguration$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "EGMapRoutesConfigurationInternal", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapRoutesConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final Map<Set<String>, List<MapIdentifiable.ActionOnClick>> actionOnClick;

    @NotNull
    private final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> actionOnFeatureDeselect;

    @NotNull
    private final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> actionOnFeatureSelect;

    @NotNull
    private final Map<Set<String>, Integer> color;

    @NotNull
    private final Map<Set<String>, Float> dashLength;

    @NotNull
    private final Map<Set<String>, Float> gapLength;

    /* renamed from: internalConfiguration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy internalConfiguration;

    @NotNull
    private final Map<Set<String>, Route.LineStyle> lineStyle;

    @NotNull
    private final Map<Set<String>, Route.LineType> lineType;

    @NotNull
    private final Map<Set<String>, Boolean> show;

    @NotNull
    private final Map<Set<String>, Float> width;

    @NotNull
    private final Map<Set<String>, Float> zIndex;

    public EGMapRoutesConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ EGMapRoutesConfiguration copy$default(EGMapRoutesConfiguration eGMapRoutesConfiguration, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, Map map10, Map map11, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = eGMapRoutesConfiguration.actionOnClick;
        }
        if ((i14 & 2) != 0) {
            map2 = eGMapRoutesConfiguration.actionOnFeatureSelect;
        }
        if ((i14 & 4) != 0) {
            map3 = eGMapRoutesConfiguration.actionOnFeatureDeselect;
        }
        if ((i14 & 8) != 0) {
            map4 = eGMapRoutesConfiguration.lineStyle;
        }
        if ((i14 & 16) != 0) {
            map5 = eGMapRoutesConfiguration.lineType;
        }
        if ((i14 & 32) != 0) {
            map6 = eGMapRoutesConfiguration.color;
        }
        if ((i14 & 64) != 0) {
            map7 = eGMapRoutesConfiguration.width;
        }
        if ((i14 & 128) != 0) {
            map8 = eGMapRoutesConfiguration.dashLength;
        }
        if ((i14 & 256) != 0) {
            map9 = eGMapRoutesConfiguration.gapLength;
        }
        if ((i14 & 512) != 0) {
            map10 = eGMapRoutesConfiguration.zIndex;
        }
        if ((i14 & 1024) != 0) {
            map11 = eGMapRoutesConfiguration.show;
        }
        Map map12 = map10;
        Map map13 = map11;
        Map map14 = map8;
        Map map15 = map9;
        Map map16 = map6;
        Map map17 = map7;
        Map map18 = map5;
        Map map19 = map3;
        return eGMapRoutesConfiguration.copy(map, map2, map19, map4, map18, map16, map17, map14, map15, map12, map13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGMapRoutesConfigurationInternal internalConfiguration_delegate$lambda$0(EGMapRoutesConfiguration eGMapRoutesConfiguration) {
        return new EGMapRoutesConfigurationInternal(eGMapRoutesConfiguration);
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnClick>> component1() {
        return this.actionOnClick;
    }

    @NotNull
    public final Map<Set<String>, Float> component10() {
        return this.zIndex;
    }

    @NotNull
    public final Map<Set<String>, Boolean> component11() {
        return this.show;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> component2() {
        return this.actionOnFeatureSelect;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> component3() {
        return this.actionOnFeatureDeselect;
    }

    @NotNull
    public final Map<Set<String>, Route.LineStyle> component4() {
        return this.lineStyle;
    }

    @NotNull
    public final Map<Set<String>, Route.LineType> component5() {
        return this.lineType;
    }

    @NotNull
    public final Map<Set<String>, Integer> component6() {
        return this.color;
    }

    @NotNull
    public final Map<Set<String>, Float> component7() {
        return this.width;
    }

    @NotNull
    public final Map<Set<String>, Float> component8() {
        return this.dashLength;
    }

    @NotNull
    public final Map<Set<String>, Float> component9() {
        return this.gapLength;
    }

    @NotNull
    public final EGMapRoutesConfiguration copy(@NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>> actionOnClick, @NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>> actionOnFeatureSelect, @NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>> actionOnFeatureDeselect, @NotNull Map<Set<String>, ? extends Route.LineStyle> lineStyle, @NotNull Map<Set<String>, ? extends Route.LineType> lineType, @NotNull Map<Set<String>, Integer> color, @NotNull Map<Set<String>, Float> width, @NotNull Map<Set<String>, Float> dashLength, @NotNull Map<Set<String>, Float> gapLength, @NotNull Map<Set<String>, Float> zIndex, @NotNull Map<Set<String>, Boolean> show) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
        Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
        Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
        Intrinsics.checkNotNullParameter(lineType, "lineType");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(dashLength, "dashLength");
        Intrinsics.checkNotNullParameter(gapLength, "gapLength");
        Intrinsics.checkNotNullParameter(zIndex, "zIndex");
        Intrinsics.checkNotNullParameter(show, "show");
        return new EGMapRoutesConfiguration(actionOnClick, actionOnFeatureSelect, actionOnFeatureDeselect, lineStyle, lineType, color, width, dashLength, gapLength, zIndex, show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapRoutesConfiguration)) {
            return false;
        }
        EGMapRoutesConfiguration eGMapRoutesConfiguration = (EGMapRoutesConfiguration) other;
        return Intrinsics.m123810e(this.actionOnClick, eGMapRoutesConfiguration.actionOnClick) && Intrinsics.m123810e(this.actionOnFeatureSelect, eGMapRoutesConfiguration.actionOnFeatureSelect) && Intrinsics.m123810e(this.actionOnFeatureDeselect, eGMapRoutesConfiguration.actionOnFeatureDeselect) && Intrinsics.m123810e(this.lineStyle, eGMapRoutesConfiguration.lineStyle) && Intrinsics.m123810e(this.lineType, eGMapRoutesConfiguration.lineType) && Intrinsics.m123810e(this.color, eGMapRoutesConfiguration.color) && Intrinsics.m123810e(this.width, eGMapRoutesConfiguration.width) && Intrinsics.m123810e(this.dashLength, eGMapRoutesConfiguration.dashLength) && Intrinsics.m123810e(this.gapLength, eGMapRoutesConfiguration.gapLength) && Intrinsics.m123810e(this.zIndex, eGMapRoutesConfiguration.zIndex) && Intrinsics.m123810e(this.show, eGMapRoutesConfiguration.show);
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnClick>> getActionOnClick() {
        return this.actionOnClick;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> getActionOnFeatureDeselect() {
        return this.actionOnFeatureDeselect;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> getActionOnFeatureSelect() {
        return this.actionOnFeatureSelect;
    }

    @NotNull
    public final Map<Set<String>, Integer> getColor() {
        return this.color;
    }

    @NotNull
    public final Map<Set<String>, Float> getDashLength() {
        return this.dashLength;
    }

    @NotNull
    public final Map<Set<String>, Float> getGapLength() {
        return this.gapLength;
    }

    @NotNull
    public final EGMapRoutesConfigurationInternal getInternalConfiguration$com_expedia_android_maps() {
        return (EGMapRoutesConfigurationInternal) this.internalConfiguration.getValue();
    }

    @NotNull
    public final Map<Set<String>, Route.LineStyle> getLineStyle() {
        return this.lineStyle;
    }

    @NotNull
    public final Map<Set<String>, Route.LineType> getLineType() {
        return this.lineType;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getShow() {
        return this.show;
    }

    @NotNull
    public final Map<Set<String>, Float> getWidth() {
        return this.width;
    }

    @NotNull
    public final Map<Set<String>, Float> getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((((((((((this.actionOnClick.hashCode() * 31) + this.actionOnFeatureSelect.hashCode()) * 31) + this.actionOnFeatureDeselect.hashCode()) * 31) + this.lineStyle.hashCode()) * 31) + this.lineType.hashCode()) * 31) + this.color.hashCode()) * 31) + this.width.hashCode()) * 31) + this.dashLength.hashCode()) * 31) + this.gapLength.hashCode()) * 31) + this.zIndex.hashCode()) * 31) + this.show.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGMapRoutesConfiguration(actionOnClick=" + this.actionOnClick + ", actionOnFeatureSelect=" + this.actionOnFeatureSelect + ", actionOnFeatureDeselect=" + this.actionOnFeatureDeselect + ", lineStyle=" + this.lineStyle + ", lineType=" + this.lineType + ", color=" + this.color + ", width=" + this.width + ", dashLength=" + this.dashLength + ", gapLength=" + this.gapLength + ", zIndex=" + this.zIndex + ", show=" + this.show + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGMapRoutesConfiguration(@NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>> actionOnClick, @NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>> actionOnFeatureSelect, @NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>> actionOnFeatureDeselect, @NotNull Map<Set<String>, ? extends Route.LineStyle> lineStyle, @NotNull Map<Set<String>, ? extends Route.LineType> lineType, @NotNull Map<Set<String>, Integer> color, @NotNull Map<Set<String>, Float> width, @NotNull Map<Set<String>, Float> dashLength, @NotNull Map<Set<String>, Float> gapLength, @NotNull Map<Set<String>, Float> zIndex, @NotNull Map<Set<String>, Boolean> show) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
        Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
        Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
        Intrinsics.checkNotNullParameter(lineType, "lineType");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(dashLength, "dashLength");
        Intrinsics.checkNotNullParameter(gapLength, "gapLength");
        Intrinsics.checkNotNullParameter(zIndex, "zIndex");
        Intrinsics.checkNotNullParameter(show, "show");
        this.actionOnClick = actionOnClick;
        this.actionOnFeatureSelect = actionOnFeatureSelect;
        this.actionOnFeatureDeselect = actionOnFeatureDeselect;
        this.lineStyle = lineStyle;
        this.lineType = lineType;
        this.color = color;
        this.width = width;
        this.dashLength = dashLength;
        this.gapLength = gapLength;
        this.zIndex = zIndex;
        this.show = show;
        this.internalConfiguration = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n53.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EGMapRoutesConfiguration.internalConfiguration_delegate$lambda$0(this.f215198d);
            }
        });
    }

    /* compiled from: EGMapRoutesConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001Bù\u0002\u0012$\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u0003\u0012$\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00040\u0003\u0012$\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\u00040\u0003\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\r0\u00040\u0003\u0012\u001e\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u000f0\u00040\u0003\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00040\u0003\u0012\u001e\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u0012\u001e\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u0012\u001e\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u0012\u001e\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u0012\u001e\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00180\u00040\u0003¢\u0006\u0004\b\u0019\u0010\u001aB\u0011\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u0019\u0010\u001dJ'\u0010*\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u0003HÆ\u0003J'\u0010+\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00040\u0003HÆ\u0003J'\u0010,\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\u00040\u0003HÆ\u0003J!\u0010-\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\r0\u00040\u0003HÆ\u0003J!\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u000f0\u00040\u0003HÆ\u0003J!\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00040\u0003HÆ\u0003J!\u00100\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003HÆ\u0003J!\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003HÆ\u0003J!\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003HÆ\u0003J!\u00103\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003HÆ\u0003J!\u00104\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00180\u00040\u0003HÆ\u0003J\u0091\u0003\u00105\u001a\u00020\u00002&\b\u0002\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u00032&\b\u0002\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00040\u00032&\b\u0002\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\u00040\u00032 \b\u0002\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\r0\u00040\u00032 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u000f0\u00040\u00032 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00040\u00032 \b\u0002\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u00032 \b\u0002\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u00032 \b\u0002\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u00032 \b\u0002\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u00032 \b\u0002\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00180\u00040\u0003HÆ\u0001J\u0013\u00106\u001a\u00020\u00182\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0011HÖ\u0001J\t\u00109\u001a\u00020\u0006HÖ\u0001R/\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR/\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR/\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR)\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\r0\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR)\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u000f0\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR)\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR)\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR)\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR)\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR)\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00130\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR)\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00180\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001f¨\u0006:"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration$EGMapRoutesConfigurationInternal;", "", "actionOnClick", "", "Lkotlin/Pair;", "", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "actionOnFeatureSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "actionOnFeatureDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "lineStyle", "Lcom/expedia/android/maps/api/Route$LineStyle;", "lineType", "Lcom/expedia/android/maps/api/Route$LineType;", "color", "", OTUXParamsKeys.OT_UX_WIDTH, "", "dashLength", "gapLength", "zIndex", "show", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "config", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "(Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;)V", "getActionOnClick", "()Ljava/util/List;", "getActionOnFeatureSelect", "getActionOnFeatureDeselect", "getLineStyle", "getLineType", "getColor", "getWidth", "getDashLength", "getGapLength", "getZIndex", "getShow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class EGMapRoutesConfigurationInternal {
        public static final int $stable = 8;

        @NotNull
        private final List<Pair<Set<String>, List<MapIdentifiable.ActionOnClick>>> actionOnClick;

        @NotNull
        private final List<Pair<Set<String>, List<MapIdentifiable.ActionOnDeselect>>> actionOnFeatureDeselect;

        @NotNull
        private final List<Pair<Set<String>, List<MapIdentifiable.ActionOnSelect>>> actionOnFeatureSelect;

        @NotNull
        private final List<Pair<Set<String>, Integer>> color;

        @NotNull
        private final List<Pair<Set<String>, Float>> dashLength;

        @NotNull
        private final List<Pair<Set<String>, Float>> gapLength;

        @NotNull
        private final List<Pair<Set<String>, Route.LineStyle>> lineStyle;

        @NotNull
        private final List<Pair<Set<String>, Route.LineType>> lineType;

        @NotNull
        private final List<Pair<Set<String>, Boolean>> show;

        @NotNull
        private final List<Pair<Set<String>, Float>> width;

        @NotNull
        private final List<Pair<Set<String>, Float>> zIndex;

        /* JADX WARN: Multi-variable type inference failed */
        public EGMapRoutesConfigurationInternal(@NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>>> actionOnClick, @NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>>> actionOnFeatureSelect, @NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>>> actionOnFeatureDeselect, @NotNull List<? extends Pair<? extends Set<String>, ? extends Route.LineStyle>> lineStyle, @NotNull List<? extends Pair<? extends Set<String>, ? extends Route.LineType>> lineType, @NotNull List<? extends Pair<? extends Set<String>, Integer>> color, @NotNull List<? extends Pair<? extends Set<String>, Float>> width, @NotNull List<? extends Pair<? extends Set<String>, Float>> dashLength, @NotNull List<? extends Pair<? extends Set<String>, Float>> gapLength, @NotNull List<? extends Pair<? extends Set<String>, Float>> zIndex, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> show) {
            Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
            Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
            Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
            Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
            Intrinsics.checkNotNullParameter(lineType, "lineType");
            Intrinsics.checkNotNullParameter(color, "color");
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(dashLength, "dashLength");
            Intrinsics.checkNotNullParameter(gapLength, "gapLength");
            Intrinsics.checkNotNullParameter(zIndex, "zIndex");
            Intrinsics.checkNotNullParameter(show, "show");
            this.actionOnClick = actionOnClick;
            this.actionOnFeatureSelect = actionOnFeatureSelect;
            this.actionOnFeatureDeselect = actionOnFeatureDeselect;
            this.lineStyle = lineStyle;
            this.lineType = lineType;
            this.color = color;
            this.width = width;
            this.dashLength = dashLength;
            this.gapLength = gapLength;
            this.zIndex = zIndex;
            this.show = show;
        }

        public static /* synthetic */ EGMapRoutesConfigurationInternal copy$default(EGMapRoutesConfigurationInternal eGMapRoutesConfigurationInternal, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = eGMapRoutesConfigurationInternal.actionOnClick;
            }
            if ((i14 & 2) != 0) {
                list2 = eGMapRoutesConfigurationInternal.actionOnFeatureSelect;
            }
            if ((i14 & 4) != 0) {
                list3 = eGMapRoutesConfigurationInternal.actionOnFeatureDeselect;
            }
            if ((i14 & 8) != 0) {
                list4 = eGMapRoutesConfigurationInternal.lineStyle;
            }
            if ((i14 & 16) != 0) {
                list5 = eGMapRoutesConfigurationInternal.lineType;
            }
            if ((i14 & 32) != 0) {
                list6 = eGMapRoutesConfigurationInternal.color;
            }
            if ((i14 & 64) != 0) {
                list7 = eGMapRoutesConfigurationInternal.width;
            }
            if ((i14 & 128) != 0) {
                list8 = eGMapRoutesConfigurationInternal.dashLength;
            }
            if ((i14 & 256) != 0) {
                list9 = eGMapRoutesConfigurationInternal.gapLength;
            }
            if ((i14 & 512) != 0) {
                list10 = eGMapRoutesConfigurationInternal.zIndex;
            }
            if ((i14 & 1024) != 0) {
                list11 = eGMapRoutesConfigurationInternal.show;
            }
            List list12 = list10;
            List list13 = list11;
            List list14 = list8;
            List list15 = list9;
            List list16 = list6;
            List list17 = list7;
            List list18 = list5;
            List list19 = list3;
            return eGMapRoutesConfigurationInternal.copy(list, list2, list19, list4, list18, list16, list17, list14, list15, list12, list13);
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnClick>>> component1() {
            return this.actionOnClick;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> component10() {
            return this.zIndex;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> component11() {
            return this.show;
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnSelect>>> component2() {
            return this.actionOnFeatureSelect;
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnDeselect>>> component3() {
            return this.actionOnFeatureDeselect;
        }

        @NotNull
        public final List<Pair<Set<String>, Route.LineStyle>> component4() {
            return this.lineStyle;
        }

        @NotNull
        public final List<Pair<Set<String>, Route.LineType>> component5() {
            return this.lineType;
        }

        @NotNull
        public final List<Pair<Set<String>, Integer>> component6() {
            return this.color;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> component7() {
            return this.width;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> component8() {
            return this.dashLength;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> component9() {
            return this.gapLength;
        }

        @NotNull
        public final EGMapRoutesConfigurationInternal copy(@NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>>> actionOnClick, @NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>>> actionOnFeatureSelect, @NotNull List<? extends Pair<? extends Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>>> actionOnFeatureDeselect, @NotNull List<? extends Pair<? extends Set<String>, ? extends Route.LineStyle>> lineStyle, @NotNull List<? extends Pair<? extends Set<String>, ? extends Route.LineType>> lineType, @NotNull List<? extends Pair<? extends Set<String>, Integer>> color, @NotNull List<? extends Pair<? extends Set<String>, Float>> width, @NotNull List<? extends Pair<? extends Set<String>, Float>> dashLength, @NotNull List<? extends Pair<? extends Set<String>, Float>> gapLength, @NotNull List<? extends Pair<? extends Set<String>, Float>> zIndex, @NotNull List<? extends Pair<? extends Set<String>, Boolean>> show) {
            Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
            Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
            Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
            Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
            Intrinsics.checkNotNullParameter(lineType, "lineType");
            Intrinsics.checkNotNullParameter(color, "color");
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(dashLength, "dashLength");
            Intrinsics.checkNotNullParameter(gapLength, "gapLength");
            Intrinsics.checkNotNullParameter(zIndex, "zIndex");
            Intrinsics.checkNotNullParameter(show, "show");
            return new EGMapRoutesConfigurationInternal(actionOnClick, actionOnFeatureSelect, actionOnFeatureDeselect, lineStyle, lineType, color, width, dashLength, gapLength, zIndex, show);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EGMapRoutesConfigurationInternal)) {
                return false;
            }
            EGMapRoutesConfigurationInternal eGMapRoutesConfigurationInternal = (EGMapRoutesConfigurationInternal) other;
            return Intrinsics.m123810e(this.actionOnClick, eGMapRoutesConfigurationInternal.actionOnClick) && Intrinsics.m123810e(this.actionOnFeatureSelect, eGMapRoutesConfigurationInternal.actionOnFeatureSelect) && Intrinsics.m123810e(this.actionOnFeatureDeselect, eGMapRoutesConfigurationInternal.actionOnFeatureDeselect) && Intrinsics.m123810e(this.lineStyle, eGMapRoutesConfigurationInternal.lineStyle) && Intrinsics.m123810e(this.lineType, eGMapRoutesConfigurationInternal.lineType) && Intrinsics.m123810e(this.color, eGMapRoutesConfigurationInternal.color) && Intrinsics.m123810e(this.width, eGMapRoutesConfigurationInternal.width) && Intrinsics.m123810e(this.dashLength, eGMapRoutesConfigurationInternal.dashLength) && Intrinsics.m123810e(this.gapLength, eGMapRoutesConfigurationInternal.gapLength) && Intrinsics.m123810e(this.zIndex, eGMapRoutesConfigurationInternal.zIndex) && Intrinsics.m123810e(this.show, eGMapRoutesConfigurationInternal.show);
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnClick>>> getActionOnClick() {
            return this.actionOnClick;
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnDeselect>>> getActionOnFeatureDeselect() {
            return this.actionOnFeatureDeselect;
        }

        @NotNull
        public final List<Pair<Set<String>, List<MapIdentifiable.ActionOnSelect>>> getActionOnFeatureSelect() {
            return this.actionOnFeatureSelect;
        }

        @NotNull
        public final List<Pair<Set<String>, Integer>> getColor() {
            return this.color;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> getDashLength() {
            return this.dashLength;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> getGapLength() {
            return this.gapLength;
        }

        @NotNull
        public final List<Pair<Set<String>, Route.LineStyle>> getLineStyle() {
            return this.lineStyle;
        }

        @NotNull
        public final List<Pair<Set<String>, Route.LineType>> getLineType() {
            return this.lineType;
        }

        @NotNull
        public final List<Pair<Set<String>, Boolean>> getShow() {
            return this.show;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> getWidth() {
            return this.width;
        }

        @NotNull
        public final List<Pair<Set<String>, Float>> getZIndex() {
            return this.zIndex;
        }

        public int hashCode() {
            return (((((((((((((((((((this.actionOnClick.hashCode() * 31) + this.actionOnFeatureSelect.hashCode()) * 31) + this.actionOnFeatureDeselect.hashCode()) * 31) + this.lineStyle.hashCode()) * 31) + this.lineType.hashCode()) * 31) + this.color.hashCode()) * 31) + this.width.hashCode()) * 31) + this.dashLength.hashCode()) * 31) + this.gapLength.hashCode()) * 31) + this.zIndex.hashCode()) * 31) + this.show.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGMapRoutesConfigurationInternal(actionOnClick=" + this.actionOnClick + ", actionOnFeatureSelect=" + this.actionOnFeatureSelect + ", actionOnFeatureDeselect=" + this.actionOnFeatureDeselect + ", lineStyle=" + this.lineStyle + ", lineType=" + this.lineType + ", color=" + this.color + ", width=" + this.width + ", dashLength=" + this.dashLength + ", gapLength=" + this.gapLength + ", zIndex=" + this.zIndex + ", show=" + this.show + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EGMapRoutesConfigurationInternal(@NotNull EGMapRoutesConfiguration config) {
            this(ExtensionsAndHelpersKt.toSortedPairList(config.getActionOnClick()), ExtensionsAndHelpersKt.toSortedPairList(config.getActionOnFeatureSelect()), ExtensionsAndHelpersKt.toSortedPairList(config.getActionOnFeatureDeselect()), ExtensionsAndHelpersKt.toSortedPairList(config.getLineStyle()), ExtensionsAndHelpersKt.toSortedPairList(config.getLineType()), ExtensionsAndHelpersKt.toSortedPairList(config.getColor()), ExtensionsAndHelpersKt.toSortedPairList(config.getWidth()), ExtensionsAndHelpersKt.toSortedPairList(config.getDashLength()), ExtensionsAndHelpersKt.toSortedPairList(config.getGapLength()), ExtensionsAndHelpersKt.toSortedPairList(config.getZIndex()), ExtensionsAndHelpersKt.toSortedPairList(config.getShow()));
            Intrinsics.checkNotNullParameter(config, "config");
        }
    }

    public /* synthetic */ EGMapRoutesConfiguration(Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, Map map10, Map map11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getActionOnClick() : map, (i14 & 2) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getActionOnFeatureSelect() : map2, (i14 & 4) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getActionOnFeatureDeselect() : map3, (i14 & 8) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getLineStyle() : map4, (i14 & 16) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getLineType() : map5, (i14 & 32) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getColor() : map6, (i14 & 64) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getWidth() : map7, (i14 & 128) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getDashLength() : map8, (i14 & 256) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getGapLength() : map9, (i14 & 512) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getZIndex() : map10, (i14 & 1024) != 0 ? DefaultEGMapRoutesConfiguration.INSTANCE.getShow() : map11);
    }
}
