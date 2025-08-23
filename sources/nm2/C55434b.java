package nm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import ge.EgdsLoyaltyBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p214em.EgdsStandardBadgeSupportingMessage;
import p415lq.UIGraphicFragment;

/* compiled from: Extension.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lem/a$a;", "Lge/d5$b;", "b", "(Lem/a$a;)Lge/d5$b;", "Lge/d5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lem/a$a;)Lge/d5$c;", "Lem/a;", "Lge/d5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lem/a;)Lge/d5$a;", "Lge/i4$a;", "", "d", "(Lge/i4$a;)Z", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nm2.b */
/* loaded from: classes2.dex */
public final class C55434b {
    /* renamed from: a */
    public static final EgdsLoyaltyBadge.Graphic m172636a(@NotNull EgdsStandardBadgeSupportingMessage egdsStandardBadgeSupportingMessage) {
        Intrinsics.checkNotNullParameter(egdsStandardBadgeSupportingMessage, "<this>");
        EgdsStandardBadgeSupportingMessage.BadgeGraphic badgeGraphic = egdsStandardBadgeSupportingMessage.getBadgeGraphic();
        if (badgeGraphic != null) {
            return new EgdsLoyaltyBadge.Graphic(badgeGraphic.get__typename(), m172637b(badgeGraphic), m172638c(badgeGraphic));
        }
        return null;
    }

    /* renamed from: b */
    public static final EgdsLoyaltyBadge.OnIcon m172637b(EgdsStandardBadgeSupportingMessage.BadgeGraphic badgeGraphic) {
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        if (badgeGraphic == null || (uIGraphicFragment = badgeGraphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return new EgdsLoyaltyBadge.OnIcon(onIcon.get__typename(), onIcon.getIcon());
    }

    /* renamed from: c */
    public static final EgdsLoyaltyBadge.OnMark m172638c(EgdsStandardBadgeSupportingMessage.BadgeGraphic badgeGraphic) {
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        if (badgeGraphic == null || (uIGraphicFragment = badgeGraphic.getUIGraphicFragment()) == null || (onMark = uIGraphicFragment.getOnMark()) == null) {
            return null;
        }
        return new EgdsLoyaltyBadge.OnMark(onMark.get__typename(), onMark.getMark());
    }

    /* renamed from: d */
    public static final boolean m172639d(@NotNull EgdsIconRating.Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        return icon.getIcon().getToken().contentEquals("alternate");
    }
}
