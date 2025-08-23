package com.expedia.hotels.badges;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.apollographql.type.Theme;
import com.expedia.bookings.data.Icon;
import com.expedia.bookings.data.Mark;
import com.expedia.bookings.data.hotels.PropertyBadge;
import com.expedia.hotels.badges.HotelBadgeViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n23.InterfaceC53628a;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import x23.BadgeInfo;
import x23.IconInfo;

/* compiled from: HotelBadgeViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R7\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0019j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r`\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/hotels/badges/HotelBadgeViewModel;", "Ln23/a;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lcom/expedia/bookings/data/hotels/PropertyBadge;", "badge", "", "setDiscountInfo", "(Lcom/expedia/bookings/data/hotels/PropertyBadge;)V", "Lcom/expedia/bookings/apollographql/type/Theme;", "theme", "", "style", "(Lcom/expedia/bookings/apollographql/type/Theme;)I", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "Lx23/a;", "badgeInfo", "Lvt3/b;", "getBadgeInfo", "()Lvt3/b;", "hideBadge", "getHideBadge", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "themeStyleMap$delegate", "Lkotlin/Lazy;", "getThemeStyleMap", "()Ljava/util/HashMap;", "themeStyleMap", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelBadgeViewModel implements InterfaceC53628a {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<BadgeInfo> badgeInfo;

    @NotNull
    private final C78332b<Unit> hideBadge;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    /* renamed from: themeStyleMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy themeStyleMap;

    public HotelBadgeViewModel(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.namedDrawableFinder = namedDrawableFinder;
        C78332b<BadgeInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.badgeInfo = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hideBadge = c78332bM246056c2;
        this.themeStyleMap = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: s73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelBadgeViewModel.themeStyleMap_delegate$lambda$0();
            }
        });
    }

    private final HashMap<Theme, Integer> getThemeStyleMap() {
        return (HashMap) this.themeStyleMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap themeStyleMap_delegate$lambda$0() {
        return C41077t.m123592l(TuplesKt.m122991a(Theme.DEAL_ADD_ON, Integer.valueOf(C9671R.style.UDSBadge_Deal_AddOn)), TuplesKt.m122991a(Theme.DEAL_BUNDLED, Integer.valueOf(C9671R.style.UDSBadge_Bundled)), TuplesKt.m122991a(Theme.DEAL_MEMBER, Integer.valueOf(C9671R.style.UDSBadge_Deal_Member)), TuplesKt.m122991a(Theme.DEAL_GENERIC, Integer.valueOf(C9671R.style.UDSBadge_Deal_Generic)), TuplesKt.m122991a(Theme.FAMILY_FRIENDLY, Integer.valueOf(C9671R.style.UDSBadge_FamilyFriendly)), TuplesKt.m122991a(Theme.LOYALTY_HIGH_TIER, Integer.valueOf(C9671R.style.UDSBadge_Loyalty_HighTier)), TuplesKt.m122991a(Theme.LOYALTY_LOW_TIER, Integer.valueOf(C9671R.style.UDSBadge_Loyalty_LowTier)), TuplesKt.m122991a(Theme.LOYALTY_MIDDLE_TIER, Integer.valueOf(C9671R.style.UDSBadge_Loyalty_MiddleTier)), TuplesKt.m122991a(Theme.NOTIFICATION, Integer.valueOf(C9671R.style.UDSBadge_Notification)), TuplesKt.m122991a(Theme.SAVED, Integer.valueOf(C9671R.style.UDSBadge_Saved)), TuplesKt.m122991a(Theme.SPONSORED, Integer.valueOf(C9671R.style.UDSBadge_Sponsored)), TuplesKt.m122991a(Theme.SUCCESS, Integer.valueOf(C9671R.style.UDSBadge_Status_Positive)), TuplesKt.m122991a(Theme.SUPPLIER_PROMO, Integer.valueOf(C9671R.style.UDSBadge_SupplierPromo)), TuplesKt.m122991a(Theme.VIEWED, Integer.valueOf(C9671R.style.UDSBadge_Viewed)), TuplesKt.m122991a(Theme.VIP_ACCESS, Integer.valueOf(C9671R.style.UDSBadge_Vip)), TuplesKt.m122991a(Theme.VIP, Integer.valueOf(C9671R.style.UDSBadge_Vip)), TuplesKt.m122991a(Theme.BRANDED_DEAL, Integer.valueOf(C9671R.style.UDSBadge_Deal_Branded)));
    }

    @Override // n23.InterfaceC53628a
    @NotNull
    public C78332b<BadgeInfo> getBadgeInfo() {
        return this.badgeInfo;
    }

    @Override // n23.InterfaceC53628a
    @NotNull
    public C78332b<Unit> getHideBadge() {
        return this.hideBadge;
    }

    public final void setDiscountInfo(@NotNull PropertyBadge badge) {
        String str;
        Intrinsics.checkNotNullParameter(badge, "badge");
        if (getThemeStyleMap().containsKey(badge.getTheme())) {
            NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
            Icon icon = badge.getIcon();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName(icon != null ? icon.getId() : null);
            NamedDrawableFinder namedDrawableFinder2 = this.namedDrawableFinder;
            Mark mark = badge.getMark();
            Integer markDrawableIdFromName = namedDrawableFinder2.getMarkDrawableIdFromName(mark != null ? mark.getId() : null);
            Mark mark2 = badge.getMark();
            if (mark2 == null || (description = mark2.getDescription()) == null) {
                Icon icon2 = badge.getIcon();
                if (icon2 != null) {
                    String description = icon2.getDescription();
                    str = description;
                } else {
                    str = null;
                }
            } else {
                str = description;
            }
            C78332b<BadgeInfo> badgeInfo = getBadgeInfo();
            int iStyle = style(badge.getTheme());
            String text = badge.getText();
            if (text == null) {
                text = "";
            }
            badgeInfo.onNext(new BadgeInfo(iStyle, markDrawableIdFromName, new IconInfo(iconDrawableIdFromName, null, 2, null), text, str));
        }
    }

    public final int style(@NotNull Theme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Integer orDefault = getThemeStyleMap().getOrDefault(theme, 0);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return orDefault.intValue();
    }
}
