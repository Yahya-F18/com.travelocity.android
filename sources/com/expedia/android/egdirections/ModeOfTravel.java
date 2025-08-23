package com.expedia.android.egdirections;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ModeOfTravel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/android/egdirections/ModeOfTravel;", "", "qualifierLabel", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getQualifierLabel", "()Ljava/lang/String;", "DRIVING", "WALKING", "CYCLING", "UNKNOWN", "toModeOfTravel", "toModeOfTravel$com_expedia_android_maps", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p(with = ModeOfTravelSerializer.class)
/* loaded from: classes3.dex */
public final class ModeOfTravel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ModeOfTravel[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String qualifierLabel;

    @InterfaceC56354o("driving")
    public static final ModeOfTravel DRIVING = new ModeOfTravel("DRIVING", 0, "generatedDriving");

    @InterfaceC56354o("walking")
    public static final ModeOfTravel WALKING = new ModeOfTravel("WALKING", 1, "generatedWalking");

    @InterfaceC56354o("cycling")
    public static final ModeOfTravel CYCLING = new ModeOfTravel("CYCLING", 2, "generatedCycling");
    public static final ModeOfTravel UNKNOWN = new ModeOfTravel("UNKNOWN", 3, "unknown");

    /* compiled from: ModeOfTravel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/ModeOfTravel$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/egdirections/ModeOfTravel;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ModeOfTravel> serializer() {
            return ModeOfTravelSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ModeOfTravel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModeOfTravel.values().length];
            try {
                iArr[ModeOfTravel.WALKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModeOfTravel.DRIVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModeOfTravel.CYCLING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ModeOfTravel.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ ModeOfTravel[] $values() {
        return new ModeOfTravel[]{DRIVING, WALKING, CYCLING, UNKNOWN};
    }

    static {
        ModeOfTravel[] modeOfTravelArr$values = $values();
        $VALUES = modeOfTravelArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(modeOfTravelArr$values);
        INSTANCE = new Companion(null);
    }

    private ModeOfTravel(String str, int i14, String str2) {
        this.qualifierLabel = str2;
    }

    @NotNull
    public static EnumEntries<ModeOfTravel> getEntries() {
        return $ENTRIES;
    }

    public static ModeOfTravel valueOf(String str) {
        return (ModeOfTravel) Enum.valueOf(ModeOfTravel.class, str);
    }

    public static ModeOfTravel[] values() {
        return (ModeOfTravel[]) $VALUES.clone();
    }

    @NotNull
    public final String getQualifierLabel() {
        return this.qualifierLabel;
    }

    @NotNull
    public final String toModeOfTravel$com_expedia_android_maps() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i14 == 1) {
            return "walking";
        }
        if (i14 == 2) {
            return "driving";
        }
        if (i14 == 3) {
            return "cycling";
        }
        if (i14 == 4) {
            return "unknown";
        }
        throw new NoWhenBranchMatchedException();
    }
}
