package com.expedia.bookings.apollographql.type;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Theme.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\u0081\u0002\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Theme;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", BranchConstants.BRAND_KEYWORD, "BRANDED_DEAL", "DEAL_ADD_ON", "DEAL_BUNDLED", "DEAL_GENERIC", "DEAL_MEMBER", "EMPHASIS", "FAMILY_FRIENDLY", "INFO", "LINK", "LOYALTY", "LOYALTY_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_HIGH_TIER", "LOYALTY_GLOBAL_LOW_TIER", "LOYALTY_GLOBAL_MIDDLE_TIER", "LOYALTY_HIGH_TIER", "LOYALTY_LOW_TIER", "LOYALTY_MIDDLE_TIER", "NOTIFICATION", "PROMOTED", "SAVED", "SPONSORED", "STANDARD", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "SUCCESS_MEDIUM", "SUPPLIER_PROMO", "URGENT", "VIEWED", Constants.HOTEL_FILTER_VIP_VALUE, "VIP_ACCESS", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Theme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Theme[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final Theme BRAND = new Theme(BranchConstants.BRAND_KEYWORD, 0, BranchConstants.BRAND_KEYWORD);
    public static final Theme BRANDED_DEAL = new Theme("BRANDED_DEAL", 1, "BRANDED_DEAL");
    public static final Theme DEAL_ADD_ON = new Theme("DEAL_ADD_ON", 2, "DEAL_ADD_ON");
    public static final Theme DEAL_BUNDLED = new Theme("DEAL_BUNDLED", 3, "DEAL_BUNDLED");
    public static final Theme DEAL_GENERIC = new Theme("DEAL_GENERIC", 4, "DEAL_GENERIC");
    public static final Theme DEAL_MEMBER = new Theme("DEAL_MEMBER", 5, "DEAL_MEMBER");
    public static final Theme EMPHASIS = new Theme("EMPHASIS", 6, "EMPHASIS");
    public static final Theme FAMILY_FRIENDLY = new Theme("FAMILY_FRIENDLY", 7, "FAMILY_FRIENDLY");
    public static final Theme INFO = new Theme("INFO", 8, "INFO");
    public static final Theme LINK = new Theme("LINK", 9, "LINK");
    public static final Theme LOYALTY = new Theme("LOYALTY", 10, "LOYALTY");
    public static final Theme LOYALTY_EXTRA_HIGH_TIER = new Theme("LOYALTY_EXTRA_HIGH_TIER", 11, "LOYALTY_EXTRA_HIGH_TIER");
    public static final Theme LOYALTY_GLOBAL_EXTRA_HIGH_TIER = new Theme("LOYALTY_GLOBAL_EXTRA_HIGH_TIER", 12, "LOYALTY_GLOBAL_EXTRA_HIGH_TIER");
    public static final Theme LOYALTY_GLOBAL_HIGH_TIER = new Theme("LOYALTY_GLOBAL_HIGH_TIER", 13, "LOYALTY_GLOBAL_HIGH_TIER");
    public static final Theme LOYALTY_GLOBAL_LOW_TIER = new Theme("LOYALTY_GLOBAL_LOW_TIER", 14, "LOYALTY_GLOBAL_LOW_TIER");
    public static final Theme LOYALTY_GLOBAL_MIDDLE_TIER = new Theme("LOYALTY_GLOBAL_MIDDLE_TIER", 15, "LOYALTY_GLOBAL_MIDDLE_TIER");
    public static final Theme LOYALTY_HIGH_TIER = new Theme("LOYALTY_HIGH_TIER", 16, "LOYALTY_HIGH_TIER");
    public static final Theme LOYALTY_LOW_TIER = new Theme("LOYALTY_LOW_TIER", 17, "LOYALTY_LOW_TIER");
    public static final Theme LOYALTY_MIDDLE_TIER = new Theme("LOYALTY_MIDDLE_TIER", 18, "LOYALTY_MIDDLE_TIER");
    public static final Theme NOTIFICATION = new Theme("NOTIFICATION", 19, "NOTIFICATION");
    public static final Theme PROMOTED = new Theme("PROMOTED", 20, "PROMOTED");
    public static final Theme SAVED = new Theme("SAVED", 21, "SAVED");
    public static final Theme SPONSORED = new Theme("SPONSORED", 22, "SPONSORED");
    public static final Theme STANDARD = new Theme("STANDARD", 23, "STANDARD");
    public static final Theme SUCCESS = new Theme(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 24, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);
    public static final Theme SUCCESS_MEDIUM = new Theme("SUCCESS_MEDIUM", 25, "SUCCESS_MEDIUM");
    public static final Theme SUPPLIER_PROMO = new Theme("SUPPLIER_PROMO", 26, "SUPPLIER_PROMO");
    public static final Theme URGENT = new Theme("URGENT", 27, "URGENT");
    public static final Theme VIEWED = new Theme("VIEWED", 28, "VIEWED");
    public static final Theme VIP = new Theme(Constants.HOTEL_FILTER_VIP_VALUE, 29, Constants.HOTEL_FILTER_VIP_VALUE);
    public static final Theme VIP_ACCESS = new Theme("VIP_ACCESS", 30, "VIP_ACCESS");
    public static final Theme UNKNOWN__ = new Theme("UNKNOWN__", 31, "UNKNOWN__");

    /* compiled from: Theme.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Theme$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/Theme;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/Theme;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/Theme;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Theme> getKnownEntries() {
            return C41063f.m123530q(Theme.BRAND, Theme.BRANDED_DEAL, Theme.DEAL_ADD_ON, Theme.DEAL_BUNDLED, Theme.DEAL_GENERIC, Theme.DEAL_MEMBER, Theme.EMPHASIS, Theme.FAMILY_FRIENDLY, Theme.INFO, Theme.LINK, Theme.LOYALTY, Theme.LOYALTY_EXTRA_HIGH_TIER, Theme.LOYALTY_GLOBAL_EXTRA_HIGH_TIER, Theme.LOYALTY_GLOBAL_HIGH_TIER, Theme.LOYALTY_GLOBAL_LOW_TIER, Theme.LOYALTY_GLOBAL_MIDDLE_TIER, Theme.LOYALTY_HIGH_TIER, Theme.LOYALTY_LOW_TIER, Theme.LOYALTY_MIDDLE_TIER, Theme.NOTIFICATION, Theme.PROMOTED, Theme.SAVED, Theme.SPONSORED, Theme.STANDARD, Theme.SUCCESS, Theme.SUCCESS_MEDIUM, Theme.SUPPLIER_PROMO, Theme.URGENT, Theme.VIEWED, Theme.VIP, Theme.VIP_ACCESS);
        }

        @NotNull
        public final C46474g0 getType() {
            return Theme.type;
        }

        @Deprecated
        @NotNull
        public final Theme[] knownValues() {
            return (Theme[]) getKnownEntries().toArray(new Theme[0]);
        }

        @NotNull
        public final Theme safeValueOf(@NotNull String rawValue) {
            Theme next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<Theme> it = Theme.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            Theme theme = next;
            return theme == null ? Theme.UNKNOWN__ : theme;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ Theme[] $values() {
        return new Theme[]{BRAND, BRANDED_DEAL, DEAL_ADD_ON, DEAL_BUNDLED, DEAL_GENERIC, DEAL_MEMBER, EMPHASIS, FAMILY_FRIENDLY, INFO, LINK, LOYALTY, LOYALTY_EXTRA_HIGH_TIER, LOYALTY_GLOBAL_EXTRA_HIGH_TIER, LOYALTY_GLOBAL_HIGH_TIER, LOYALTY_GLOBAL_LOW_TIER, LOYALTY_GLOBAL_MIDDLE_TIER, LOYALTY_HIGH_TIER, LOYALTY_LOW_TIER, LOYALTY_MIDDLE_TIER, NOTIFICATION, PROMOTED, SAVED, SPONSORED, STANDARD, SUCCESS, SUCCESS_MEDIUM, SUPPLIER_PROMO, URGENT, VIEWED, VIP, VIP_ACCESS, UNKNOWN__};
    }

    static {
        Theme[] themeArr$values = $values();
        $VALUES = themeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(themeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("Theme", C41063f.m123530q(BranchConstants.BRAND_KEYWORD, "BRANDED_DEAL", "DEAL_ADD_ON", "DEAL_BUNDLED", "DEAL_GENERIC", "DEAL_MEMBER", "EMPHASIS", "FAMILY_FRIENDLY", "INFO", "LINK", "LOYALTY", "LOYALTY_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_HIGH_TIER", "LOYALTY_GLOBAL_LOW_TIER", "LOYALTY_GLOBAL_MIDDLE_TIER", "LOYALTY_HIGH_TIER", "LOYALTY_LOW_TIER", "LOYALTY_MIDDLE_TIER", "NOTIFICATION", "PROMOTED", "SAVED", "SPONSORED", "STANDARD", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "SUCCESS_MEDIUM", "SUPPLIER_PROMO", "URGENT", "VIEWED", Constants.HOTEL_FILTER_VIP_VALUE, "VIP_ACCESS"));
    }

    private Theme(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<Theme> getEntries() {
        return $ENTRIES;
    }

    public static Theme valueOf(String str) {
        return (Theme) Enum.valueOf(Theme.class, str);
    }

    public static Theme[] values() {
        return (Theme[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
