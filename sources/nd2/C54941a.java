package nd2;

import cd2.LodgingFeaturedElementsData;
import cd2.LodgingFeaturedMessageData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardFeaturedElement;
import p497oy.LodgingCardFeaturedMessage;
import qr1.C62963h;
import sq1.FeaturedBadgeData;
import z20.AdTransparencyButton;

/* compiled from: LodgingFeaturedMessageData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000e\u001a\u00020\r*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0012\u001a\u00020\u0011*\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Loy/c1$r;", "Lcd2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/c1$r;)Lcd2/n;", "Loy/z1;", "d", "(Loy/z1;)Lcd2/n;", "Loy/c1$p;", "Loy/c1$u0;", "shoppingJoinListContainer", "", "Loy/c1$l;", "contents", "Lcd2/m;", "b", "(Loy/c1$p;Loy/c1$u0;Ljava/util/List;)Lcd2/m;", "Lz20/a;", "Lsq1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz20/a;Loy/c1$u0;Ljava/util/List;)Lsq1/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nd2.a */
/* loaded from: classes19.dex */
public final class C54941a {
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e4  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final sq1.FeaturedBadgeData m170992a(@org.jetbrains.annotations.NotNull z20.AdTransparencyButton r7, p497oy.LodgingCard.ShoppingJoinListContainer r8, java.util.List<p497oy.LodgingCard.Content> r9) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd2.C54941a.m170992a(z20.a, oy.c1$u0, java.util.List):sq1.a");
    }

    @NotNull
    /* renamed from: b */
    public static final LodgingFeaturedElementsData m170993b(@NotNull LodgingCard.FeaturedElement featuredElement, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List<LodgingCard.Content> list) {
        AdTransparencyButton adTransparencyButton;
        LodgingCardFeaturedMessage lodgingCardFeaturedMessage;
        Intrinsics.checkNotNullParameter(featuredElement, "<this>");
        LodgingCardFeaturedElement.OnLodgingCardFeaturedMessage onLodgingCardFeaturedMessage = featuredElement.getLodgingCardFeaturedElement().getOnLodgingCardFeaturedMessage();
        FeaturedBadgeData featuredBadgeDataM170992a = null;
        LodgingFeaturedMessageData lodgingFeaturedMessageDataM170995d = (onLodgingCardFeaturedMessage == null || (lodgingCardFeaturedMessage = onLodgingCardFeaturedMessage.getLodgingCardFeaturedMessage()) == null) ? null : m170995d(lodgingCardFeaturedMessage);
        LodgingCardFeaturedElement.OnAdTransparencyButton onAdTransparencyButton = featuredElement.getLodgingCardFeaturedElement().getOnAdTransparencyButton();
        if (onAdTransparencyButton != null && (adTransparencyButton = onAdTransparencyButton.getAdTransparencyButton()) != null) {
            featuredBadgeDataM170992a = m170992a(adTransparencyButton, shoppingJoinListContainer, list);
        }
        return new LodgingFeaturedElementsData(lodgingFeaturedMessageDataM170995d, featuredBadgeDataM170992a);
    }

    @NotNull
    /* renamed from: c */
    public static final LodgingFeaturedMessageData m170994c(@NotNull LodgingCard.FeaturedMessage featuredMessage) {
        Intrinsics.checkNotNullParameter(featuredMessage, "<this>");
        String text = featuredMessage.getLodgingCardFeaturedMessage().getText();
        LodgingCardFeaturedMessage.Icon icon = featuredMessage.getLodgingCardFeaturedMessage().getIcon();
        return new LodgingFeaturedMessageData(text, icon != null ? C62963h.m195969j(icon.getIcon(), null, null, 3, null) : null);
    }

    @NotNull
    /* renamed from: d */
    public static final LodgingFeaturedMessageData m170995d(@NotNull LodgingCardFeaturedMessage lodgingCardFeaturedMessage) {
        Intrinsics.checkNotNullParameter(lodgingCardFeaturedMessage, "<this>");
        String text = lodgingCardFeaturedMessage.getText();
        LodgingCardFeaturedMessage.Icon icon = lodgingCardFeaturedMessage.getIcon();
        return new LodgingFeaturedMessageData(text, icon != null ? C62963h.m195969j(icon.getIcon(), null, null, 3, null) : null);
    }
}
