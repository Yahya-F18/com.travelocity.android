package com.expedia.android.maps.extensions.gestures;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GesturesExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/extensions/gestures/EGMapGesture;", "", "<init>", "(Ljava/lang/String;I)V", "ROTATION", "SCROLL", "TILT", "ZOOM", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGMapGesture {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EGMapGesture[] $VALUES;
    public static final EGMapGesture ROTATION = new EGMapGesture("ROTATION", 0);
    public static final EGMapGesture SCROLL = new EGMapGesture("SCROLL", 1);
    public static final EGMapGesture TILT = new EGMapGesture("TILT", 2);
    public static final EGMapGesture ZOOM = new EGMapGesture("ZOOM", 3);

    private static final /* synthetic */ EGMapGesture[] $values() {
        return new EGMapGesture[]{ROTATION, SCROLL, TILT, ZOOM};
    }

    static {
        EGMapGesture[] eGMapGestureArr$values = $values();
        $VALUES = eGMapGestureArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(eGMapGestureArr$values);
    }

    private EGMapGesture(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<EGMapGesture> getEntries() {
        return $ENTRIES;
    }

    public static EGMapGesture valueOf(String str) {
        return (EGMapGesture) Enum.valueOf(EGMapGesture.class, str);
    }

    public static EGMapGesture[] values() {
        return (EGMapGesture[]) $VALUES.clone();
    }
}
