package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66234j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsBadge.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "", "<init>", "(Ljava/lang/String;I)V", "LOYALTY_HIGH_TIER", "LOYALTY_LOW_TIER", "LOYALTY_MIDDLE_TIER", "SAVED", "STATUS_NEGATIVE", "STATUS_POSITIVE", Constants.HOTEL_FILTER_VIP_VALUE, "UNKNOWN", "UTILITY_STANDARD", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class SDUITripsBadgeTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsBadgeTheme[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUITripsBadgeTheme LOYALTY_HIGH_TIER = new SDUITripsBadgeTheme("LOYALTY_HIGH_TIER", 0);
    public static final SDUITripsBadgeTheme LOYALTY_LOW_TIER = new SDUITripsBadgeTheme("LOYALTY_LOW_TIER", 1);
    public static final SDUITripsBadgeTheme LOYALTY_MIDDLE_TIER = new SDUITripsBadgeTheme("LOYALTY_MIDDLE_TIER", 2);
    public static final SDUITripsBadgeTheme SAVED = new SDUITripsBadgeTheme("SAVED", 3);
    public static final SDUITripsBadgeTheme STATUS_NEGATIVE = new SDUITripsBadgeTheme("STATUS_NEGATIVE", 4);
    public static final SDUITripsBadgeTheme STATUS_POSITIVE = new SDUITripsBadgeTheme("STATUS_POSITIVE", 5);
    public static final SDUITripsBadgeTheme VIP = new SDUITripsBadgeTheme(Constants.HOTEL_FILTER_VIP_VALUE, 6);
    public static final SDUITripsBadgeTheme UNKNOWN = new SDUITripsBadgeTheme("UNKNOWN", 7);
    public static final SDUITripsBadgeTheme UTILITY_STANDARD = new SDUITripsBadgeTheme("UTILITY_STANDARD", 8);

    /* compiled from: SDUITripsBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsBadgeTheme.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsBadgeTheme> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SDUITripsBadgeTheme[] $values() {
        return new SDUITripsBadgeTheme[]{LOYALTY_HIGH_TIER, LOYALTY_LOW_TIER, LOYALTY_MIDDLE_TIER, SAVED, STATUS_NEGATIVE, STATUS_POSITIVE, VIP, UNKNOWN, UTILITY_STANDARD};
    }

    static {
        SDUITripsBadgeTheme[] sDUITripsBadgeThemeArr$values = $values();
        $VALUES = sDUITripsBadgeThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsBadgeThemeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDUITripsBadgeTheme._init_$_anonymous_();
            }
        });
    }

    private SDUITripsBadgeTheme(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUITripsBadgeTheme", values());
    }

    @NotNull
    public static EnumEntries<SDUITripsBadgeTheme> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsBadgeTheme valueOf(String str) {
        return (SDUITripsBadgeTheme) Enum.valueOf(SDUITripsBadgeTheme.class, str);
    }

    public static SDUITripsBadgeTheme[] values() {
        return (SDUITripsBadgeTheme[]) $VALUES.clone();
    }
}
