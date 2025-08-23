package com.expedia.bookings.launch.signin;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInCardTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/signin/SignInCardTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackSignIn", "", "valueProp", "Lcom/expedia/bookings/launch/signin/SignInCardTracking$ValueProp;", "trackCreateAccount", "ValueProp", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SignInCardTracking extends OmnitureTracking {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SignInCardTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/signin/SignInCardTracking$ValueProp;", "", "trackName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTrackName", "()Ljava/lang/String;", "SAVE_MORE", "TRIP_PLANNING", "TRIP_SHOPPING", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ValueProp {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ValueProp[] $VALUES;
        public static final ValueProp SAVE_MORE = new ValueProp("SAVE_MORE", 0, "SaveMore");
        public static final ValueProp TRIP_PLANNING = new ValueProp("TRIP_PLANNING", 1, "TripPlanning");
        public static final ValueProp TRIP_SHOPPING = new ValueProp("TRIP_SHOPPING", 2, "TripShopping");

        @NotNull
        private final String trackName;

        private static final /* synthetic */ ValueProp[] $values() {
            return new ValueProp[]{SAVE_MORE, TRIP_PLANNING, TRIP_SHOPPING};
        }

        static {
            ValueProp[] valuePropArr$values = $values();
            $VALUES = valuePropArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(valuePropArr$values);
        }

        private ValueProp(String str, int i14, String str2) {
            this.trackName = str2;
        }

        @NotNull
        public static EnumEntries<ValueProp> getEntries() {
            return $ENTRIES;
        }

        public static ValueProp valueOf(String str) {
            return (ValueProp) Enum.valueOf(ValueProp.class, str);
        }

        public static ValueProp[] values() {
            return (ValueProp[]) $VALUES.clone();
        }

        @NotNull
        public final String getTrackName() {
            return this.trackName;
        }
    }

    public final void trackCreateAccount(@NotNull ValueProp valueProp) {
        Intrinsics.checkNotNullParameter(valueProp, "valueProp");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.CreateNew." + valueProp.getTrackName()), "App Landing", null, false, null, 14, null);
    }

    public final void trackSignIn(@NotNull ValueProp valueProp) {
        Intrinsics.checkNotNullParameter(valueProp, "valueProp");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.SignIn." + valueProp.getTrackName()), "App Landing", null, false, null, 14, null);
    }
}
