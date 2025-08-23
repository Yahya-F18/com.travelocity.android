package com.expedia.android.maps.view;

import com.expedia.android.maps.BuildConfig;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66234j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapProviderConfig.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/view/MapProviderConfig;", "", "<init>", "(Ljava/lang/String;I)V", "GOOGLE", "MAPBOX", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final class MapProviderConfig {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MapProviderConfig[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @InterfaceC56354o("google-maps")
    public static final MapProviderConfig GOOGLE = new MapProviderConfig("GOOGLE", 0);
    public static final MapProviderConfig MAPBOX = new MapProviderConfig("MAPBOX", 1);

    /* compiled from: MapProviderConfig.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/view/MapProviderConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/view/MapProviderConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) MapProviderConfig.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<MapProviderConfig> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ MapProviderConfig[] $values() {
        return new MapProviderConfig[]{GOOGLE, MAPBOX};
    }

    static {
        MapProviderConfig[] mapProviderConfigArr$values = $values();
        $VALUES = mapProviderConfigArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(mapProviderConfigArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.android.maps.view.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapProviderConfig._init_$_anonymous_();
            }
        });
    }

    private MapProviderConfig(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207738a("com.expedia.android.maps.view.MapProviderConfig", values(), new String[]{"google-maps", null}, new Annotation[][]{null, null}, null);
    }

    @NotNull
    public static EnumEntries<MapProviderConfig> getEntries() {
        return $ENTRIES;
    }

    public static MapProviderConfig valueOf(String str) {
        return (MapProviderConfig) Enum.valueOf(MapProviderConfig.class, str);
    }

    public static MapProviderConfig[] values() {
        return (MapProviderConfig[]) $VALUES.clone();
    }
}
