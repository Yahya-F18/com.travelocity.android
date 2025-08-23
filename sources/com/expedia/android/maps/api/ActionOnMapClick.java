package com.expedia.android.maps.api;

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
/* compiled from: ActionOnMapClick.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/api/ActionOnMapClick;", "", "<init>", "(Ljava/lang/String;I)V", "CLEAR_SELECTED", "CLOSE_POPUP", "UNKNOWN", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p(with = ActionOnMapClickSerializer.class)
/* loaded from: classes3.dex */
public final class ActionOnMapClick {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionOnMapClick[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @InterfaceC56354o("clearSelection")
    public static final ActionOnMapClick CLEAR_SELECTED = new ActionOnMapClick("CLEAR_SELECTED", 0);

    @InterfaceC56354o("closePopup")
    public static final ActionOnMapClick CLOSE_POPUP = new ActionOnMapClick("CLOSE_POPUP", 1);
    public static final ActionOnMapClick UNKNOWN = new ActionOnMapClick("UNKNOWN", 2);

    /* compiled from: ActionOnMapClick.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/api/ActionOnMapClick$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/api/ActionOnMapClick;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ActionOnMapClick> serializer() {
            return ActionOnMapClickSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ ActionOnMapClick[] $values() {
        return new ActionOnMapClick[]{CLEAR_SELECTED, CLOSE_POPUP, UNKNOWN};
    }

    static {
        ActionOnMapClick[] actionOnMapClickArr$values = $values();
        $VALUES = actionOnMapClickArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(actionOnMapClickArr$values);
        INSTANCE = new Companion(null);
    }

    private ActionOnMapClick(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ActionOnMapClick> getEntries() {
        return $ENTRIES;
    }

    public static ActionOnMapClick valueOf(String str) {
        return (ActionOnMapClick) Enum.valueOf(ActionOnMapClick.class, str);
    }

    public static ActionOnMapClick[] values() {
        return (ActionOnMapClick[]) $VALUES.clone();
    }
}
