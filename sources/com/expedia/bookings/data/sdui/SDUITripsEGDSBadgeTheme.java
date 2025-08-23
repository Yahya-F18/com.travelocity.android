package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.BranchConstants;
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
/* compiled from: SDUITripsEGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "", "<init>", "(Ljava/lang/String;I)V", "HIGHTIER", "MIDTIER", "LOWTIER", Constants.HOTEL_FILTER_VIP_VALUE, "STANDARD", "EMPHASIS", "INFO", "FEATURED", BranchConstants.BRAND_KEYWORD, "WARNING", "POSITIVE", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class SDUITripsEGDSBadgeTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsEGDSBadgeTheme[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUITripsEGDSBadgeTheme HIGHTIER = new SDUITripsEGDSBadgeTheme("HIGHTIER", 0);
    public static final SDUITripsEGDSBadgeTheme MIDTIER = new SDUITripsEGDSBadgeTheme("MIDTIER", 1);
    public static final SDUITripsEGDSBadgeTheme LOWTIER = new SDUITripsEGDSBadgeTheme("LOWTIER", 2);
    public static final SDUITripsEGDSBadgeTheme VIP = new SDUITripsEGDSBadgeTheme(Constants.HOTEL_FILTER_VIP_VALUE, 3);
    public static final SDUITripsEGDSBadgeTheme STANDARD = new SDUITripsEGDSBadgeTheme("STANDARD", 4);
    public static final SDUITripsEGDSBadgeTheme EMPHASIS = new SDUITripsEGDSBadgeTheme("EMPHASIS", 5);
    public static final SDUITripsEGDSBadgeTheme INFO = new SDUITripsEGDSBadgeTheme("INFO", 6);
    public static final SDUITripsEGDSBadgeTheme FEATURED = new SDUITripsEGDSBadgeTheme("FEATURED", 7);
    public static final SDUITripsEGDSBadgeTheme BRAND = new SDUITripsEGDSBadgeTheme(BranchConstants.BRAND_KEYWORD, 8);
    public static final SDUITripsEGDSBadgeTheme WARNING = new SDUITripsEGDSBadgeTheme("WARNING", 9);
    public static final SDUITripsEGDSBadgeTheme POSITIVE = new SDUITripsEGDSBadgeTheme("POSITIVE", 10);

    /* compiled from: SDUITripsEGDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsEGDSBadgeTheme.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsEGDSBadgeTheme> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SDUITripsEGDSBadgeTheme[] $values() {
        return new SDUITripsEGDSBadgeTheme[]{HIGHTIER, MIDTIER, LOWTIER, VIP, STANDARD, EMPHASIS, INFO, FEATURED, BRAND, WARNING, POSITIVE};
    }

    static {
        SDUITripsEGDSBadgeTheme[] sDUITripsEGDSBadgeThemeArr$values = $values();
        $VALUES = sDUITripsEGDSBadgeThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsEGDSBadgeThemeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDUITripsEGDSBadgeTheme._init_$_anonymous_();
            }
        });
    }

    private SDUITripsEGDSBadgeTheme(String str, int i14) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUITripsEGDSBadgeTheme", values());
    }

    @NotNull
    public static EnumEntries<SDUITripsEGDSBadgeTheme> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsEGDSBadgeTheme valueOf(String str) {
        return (SDUITripsEGDSBadgeTheme) Enum.valueOf(SDUITripsEGDSBadgeTheme.class, str);
    }

    public static SDUITripsEGDSBadgeTheme[] values() {
        return (SDUITripsEGDSBadgeTheme[]) $VALUES.clone();
    }
}
