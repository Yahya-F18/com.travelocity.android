package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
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
/* compiled from: SDUILineOfBusinessDomain.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVITIES", "CAR", "CRUISES", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "GROUNDTRANSFERS", Constants.LODGING_LOB_SURVEY, Constants.PACKAGES_LOB_SURVEY, "RAILS", "UNCLASSIFIED", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class SDUILineOfBusinessDomain {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUILineOfBusinessDomain[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUILineOfBusinessDomain ACTIVITIES = new SDUILineOfBusinessDomain("ACTIVITIES", 0);
    public static final SDUILineOfBusinessDomain CAR = new SDUILineOfBusinessDomain("CAR", 1);
    public static final SDUILineOfBusinessDomain CRUISES = new SDUILineOfBusinessDomain("CRUISES", 2);
    public static final SDUILineOfBusinessDomain FLIGHT = new SDUILineOfBusinessDomain(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 3);
    public static final SDUILineOfBusinessDomain GROUNDTRANSFERS = new SDUILineOfBusinessDomain("GROUNDTRANSFERS", 4);
    public static final SDUILineOfBusinessDomain LODGING = new SDUILineOfBusinessDomain(Constants.LODGING_LOB_SURVEY, 5);
    public static final SDUILineOfBusinessDomain PACKAGES = new SDUILineOfBusinessDomain(Constants.PACKAGES_LOB_SURVEY, 6);
    public static final SDUILineOfBusinessDomain RAILS = new SDUILineOfBusinessDomain("RAILS", 7);
    public static final SDUILineOfBusinessDomain UNCLASSIFIED = new SDUILineOfBusinessDomain("UNCLASSIFIED", 8);
    public static final SDUILineOfBusinessDomain UNKNOWN__ = new SDUILineOfBusinessDomain("UNKNOWN__", 9);

    /* compiled from: SDUILineOfBusinessDomain.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUILineOfBusinessDomain.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUILineOfBusinessDomain> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SDUILineOfBusinessDomain[] $values() {
        return new SDUILineOfBusinessDomain[]{ACTIVITIES, CAR, CRUISES, FLIGHT, GROUNDTRANSFERS, LODGING, PACKAGES, RAILS, UNCLASSIFIED, UNKNOWN__};
    }

    static {
        SDUILineOfBusinessDomain[] sDUILineOfBusinessDomainArr$values = $values();
        $VALUES = sDUILineOfBusinessDomainArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUILineOfBusinessDomainArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDUILineOfBusinessDomain._init_$_anonymous_();
            }
        });
    }

    private SDUILineOfBusinessDomain(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain", values());
    }

    @NotNull
    public static EnumEntries<SDUILineOfBusinessDomain> getEntries() {
        return $ENTRIES;
    }

    public static SDUILineOfBusinessDomain valueOf(String str) {
        return (SDUILineOfBusinessDomain) Enum.valueOf(SDUILineOfBusinessDomain.class, str);
    }

    public static SDUILineOfBusinessDomain[] values() {
        return (SDUILineOfBusinessDomain[]) $VALUES.clone();
    }
}
