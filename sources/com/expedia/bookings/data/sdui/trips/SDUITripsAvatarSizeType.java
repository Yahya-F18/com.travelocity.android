package com.expedia.bookings.data.sdui.trips;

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
/* compiled from: SDUITripsAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "", "<init>", "(Ljava/lang/String;I)V", "SMALL", "MEDIUM", "LARGE", "EXTRA_LARGE", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class SDUITripsAvatarSizeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsAvatarSizeType[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUITripsAvatarSizeType SMALL = new SDUITripsAvatarSizeType("SMALL", 0);
    public static final SDUITripsAvatarSizeType MEDIUM = new SDUITripsAvatarSizeType("MEDIUM", 1);
    public static final SDUITripsAvatarSizeType LARGE = new SDUITripsAvatarSizeType("LARGE", 2);
    public static final SDUITripsAvatarSizeType EXTRA_LARGE = new SDUITripsAvatarSizeType("EXTRA_LARGE", 3);
    public static final SDUITripsAvatarSizeType UNKNOWN__ = new SDUITripsAvatarSizeType("UNKNOWN__", 4);

    /* compiled from: SDUITripsAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsAvatarSizeType.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsAvatarSizeType> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SDUITripsAvatarSizeType[] $values() {
        return new SDUITripsAvatarSizeType[]{SMALL, MEDIUM, LARGE, EXTRA_LARGE, UNKNOWN__};
    }

    static {
        SDUITripsAvatarSizeType[] sDUITripsAvatarSizeTypeArr$values = $values();
        $VALUES = sDUITripsAvatarSizeTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsAvatarSizeTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.trips.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDUITripsAvatarSizeType._init_$_anonymous_();
            }
        });
    }

    private SDUITripsAvatarSizeType(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITripsAvatarSizeType", values());
    }

    @NotNull
    public static EnumEntries<SDUITripsAvatarSizeType> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsAvatarSizeType valueOf(String str) {
        return (SDUITripsAvatarSizeType) Enum.valueOf(SDUITripsAvatarSizeType.class, str);
    }

    public static SDUITripsAvatarSizeType[] values() {
        return (SDUITripsAvatarSizeType[]) $VALUES.clone();
    }
}
