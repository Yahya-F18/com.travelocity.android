package com.expedia.bookings.data.sdui;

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
/* compiled from: SDUITripsEGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "", "<init>", "(Ljava/lang/String;I)V", "SMALL", "LARGE", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class SDUITripsEGDSBadgeSize {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsEGDSBadgeSize[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUITripsEGDSBadgeSize SMALL = new SDUITripsEGDSBadgeSize("SMALL", 0);
    public static final SDUITripsEGDSBadgeSize LARGE = new SDUITripsEGDSBadgeSize("LARGE", 1);

    /* compiled from: SDUITripsEGDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsEGDSBadgeSize.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsEGDSBadgeSize> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SDUITripsEGDSBadgeSize[] $values() {
        return new SDUITripsEGDSBadgeSize[]{SMALL, LARGE};
    }

    static {
        SDUITripsEGDSBadgeSize[] sDUITripsEGDSBadgeSizeArr$values = $values();
        $VALUES = sDUITripsEGDSBadgeSizeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsEGDSBadgeSizeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDUITripsEGDSBadgeSize._init_$_anonymous_();
            }
        });
    }

    private SDUITripsEGDSBadgeSize(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUITripsEGDSBadgeSize", values());
    }

    @NotNull
    public static EnumEntries<SDUITripsEGDSBadgeSize> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsEGDSBadgeSize valueOf(String str) {
        return (SDUITripsEGDSBadgeSize) Enum.valueOf(SDUITripsEGDSBadgeSize.class, str);
    }

    public static SDUITripsEGDSBadgeSize[] values() {
        return (SDUITripsEGDSBadgeSize[]) $VALUES.clone();
    }
}
