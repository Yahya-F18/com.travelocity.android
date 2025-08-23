package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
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
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "", "<init>", "(Ljava/lang/String;I)V", "ZOOM_TO_EXTENT", "UNKNOWN", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p(with = ActionOnClusterClickSerializer.class)
/* loaded from: classes3.dex */
public final class ActionOnClusterClick {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionOnClusterClick[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @InterfaceC56354o("zoomToExtent")
    public static final ActionOnClusterClick ZOOM_TO_EXTENT = new ActionOnClusterClick("ZOOM_TO_EXTENT", 0);
    public static final ActionOnClusterClick UNKNOWN = new ActionOnClusterClick("UNKNOWN", 1);

    /* compiled from: ClusterEnum.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ActionOnClusterClick$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ActionOnClusterClick> serializer() {
            return ActionOnClusterClickSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ ActionOnClusterClick[] $values() {
        return new ActionOnClusterClick[]{ZOOM_TO_EXTENT, UNKNOWN};
    }

    static {
        ActionOnClusterClick[] actionOnClusterClickArr$values = $values();
        $VALUES = actionOnClusterClickArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(actionOnClusterClickArr$values);
        INSTANCE = new Companion(null);
    }

    private ActionOnClusterClick(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ActionOnClusterClick> getEntries() {
        return $ENTRIES;
    }

    public static ActionOnClusterClick valueOf(String str) {
        return (ActionOnClusterClick) Enum.valueOf(ActionOnClusterClick.class, str);
    }

    public static ActionOnClusterClick[] values() {
        return (ActionOnClusterClick[]) $VALUES.clone();
    }
}
