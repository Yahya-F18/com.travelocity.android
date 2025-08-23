package r02;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import ge.EgdsBadge;
import ge.EgdsButton;
import ge.EgdsCarousel;
import ge.EgdsGalleryCarousel;
import ge.IncentivesMediaItemFragment;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jo.DiscoveryCard;
import jo.DiscoveryCardBadges;
import jo.DiscoveryCardMedia;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryFooter;
import jo.DiscoveryFooterSection;
import jo.DiscoveryHeading;
import jo.DiscoveryIncentivesMediaTileFragment;
import jo.DiscoveryItemsGroup;
import jo.DiscoveryMediaGallery;
import jo.DiscoveryMediaItem;
import jo.DiscoveryRatingSummary;
import jo.DiscoveryStandardLink;
import jo.DiscoveryUILinkAction;
import ke.Image;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.EnumC46996bm;
import md0.hn0;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p189du.IncentivesActionLinkFragment;
import p189du.IncentivesAnalytics;
import p497oy.LodgingEnrichedMessage;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;

/* compiled from: CollectionToDiscoveryResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006*\b\u0012\u0004\u0012\u00020\u001f0\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b \u0010\n\u001a'\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006*\b\u0012\u0004\u0012\u00020\u001f0\u00062\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u00020&*\u00020%H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020)*\u00020\u0007H\u0000¢\u0006\u0004\b*\u0010+\u001a#\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010,\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b.\u0010/\u001a#\u00102\u001a\u0004\u0018\u00010-*\b\u0012\u0004\u0012\u0002000\u00062\u0006\u00101\u001a\u00020!H\u0002¢\u0006\u0004\b2\u00103\u001a\u001d\u00105\u001a\u000200*\u0002042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b5\u00106\u001a\u001b\u0010:\u001a\u000209*\u0002072\b\b\u0002\u00108\u001a\u00020\u0013¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010?\u001a\u00020>2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!H\u0002¢\u0006\u0004\b?\u0010@\u001a!\u0010A\u001a\u0004\u0018\u00010-2\u0006\u0010,\u001a\u0002072\u0006\u00108\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010B\u001a\u001d\u0010D\u001a\u000200*\u0004\u0018\u00010C2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010E\u001aU\u0010O\u001a\u00020N2\b\u0010F\u001a\u0004\u0018\u00010!2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010!¢\u0006\u0004\bO\u0010P\u001a\u0011\u0010S\u001a\u00020R*\u00020Q¢\u0006\u0004\bS\u0010T¨\u0006U"}, m122960d2 = {"Lfo/b$m;", "", "keepPriceOrder", "Ljo/y5;", "l", "(Lfo/b$m;Z)Ljo/y5;", "", "Lfo/b$q1;", "Ljo/y5$a;", "t", "(Ljava/util/List;Z)Ljava/util/List;", "Lfo/b$l;", "Ljo/y5$c;", "g", "(Lfo/b$l;)Ljo/y5$c;", "Lfo/b$g;", "Ljo/t4$a;", "r", "(Lfo/b$g;)Ljo/t4$a;", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "s", "(Lfo/b$q1;ZLmd0/bm;)Ljo/y5$a;", "Lfo/b$b;", "Ljo/c2$c;", "o", "(Lfo/b$b;)Ljo/c2$c;", "Lfo/b$o1;", "Lr02/h;", "k", "(Lfo/b$o1;)Lr02/h;", "Lrx/ha$a;", "i", "", "role", "h", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lfo/b$c;", "Ljo/c2$b;", "n", "(Lfo/b$c;)Ljo/c2$b;", "Ljo/b2$l;", "j", "(Lfo/b$q1;)Ljo/b2$l;", "tile", "Ljo/b2$g;", PhoneLaunchActivity.TAG, "(Lfo/b$q1;Lmd0/bm;)Ljo/b2$g;", "Ljo/n6;", "carouselId", "e", "(Ljava/util/List;Ljava/lang/String;)Ljo/b2$g;", "Lfo/b$q0;", "u", "(Lfo/b$q0;Lmd0/bm;)Ljo/n6;", "Ljo/l5;", "fallbackAspectRatio", "Ljo/b2;", "p", "(Ljo/l5;Lmd0/bm;)Ljo/b2;", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Ljo/b2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljo/b2$e;", "b", "(Ljo/l5;Lmd0/bm;)Ljo/b2$g;", "Lke/c2;", Defaults.ABLY_VERSION_PARAM, "(Lke/c2;Lmd0/bm;)Ljo/n6;", "primary", "Ljo/r7$d;", "supportingMessages", "secondary", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Ljo/r7$a;", IconElement.JSON_PROPERTY_ICON, "theme", "Ljo/r7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljo/r7$a;Ljava/lang/String;)Ljo/r7;", "Ljo/l5$a;", "Ljo/b2$b;", "m", "(Ljo/l5$a;)Ljo/b2$b;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r02.g */
/* loaded from: classes19.dex */
public final class C63526g {
    /* renamed from: a */
    public static final DiscoveryCard.Impression m197786a(String str, String str2) {
        return new DiscoveryCard.Impression("", new DiscoveryClientSideAnalytics(vr0.f205001h, str2, str, C41063f.m123527n(), C41063f.m123527n()));
    }

    /* renamed from: b */
    public static final DiscoveryCard.Media m197787b(DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, EnumC46996bm enumC46996bm) {
        IncentivesMediaItemFragment.Media media;
        Image image;
        EgdsGalleryCarousel egdsGalleryCarousel = discoveryIncentivesMediaTileFragment.getMedia().getDiscoveryIncentivesMediaFragment().getGallery().getEgdsGalleryCarousel();
        List<EgdsGalleryCarousel.Medium> listM88563b = egdsGalleryCarousel.m88563b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM88563b.iterator();
        while (it.hasNext()) {
            IncentivesMediaItemFragment incentivesMediaItemFragment = ((EgdsGalleryCarousel.Medium) it.next()).getIncentivesMediaItemFragment();
            DiscoveryMediaItem discoveryMediaItemM197807v = (incentivesMediaItemFragment == null || (media = incentivesMediaItemFragment.getMedia()) == null || (image = media.getImage()) == null) ? null : m197807v(image, enumC46996bm);
            if (discoveryMediaItemM197807v != null) {
                arrayList.add(discoveryMediaItemM197807v);
            }
        }
        return m197790e(arrayList, egdsGalleryCarousel.getAccessibilityHeadingText());
    }

    @NotNull
    /* renamed from: c */
    public static final DiscoveryRatingSummary m197788c(String str, @NotNull List<DiscoveryRatingSummary.SupportingMessage> supportingMessages, String str2, String str3, DiscoveryRatingSummary.Icon icon, String str4) {
        Intrinsics.checkNotNullParameter(supportingMessages, "supportingMessages");
        List<DiscoveryRatingSummary.SupportingMessage> list = supportingMessages;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            DiscoveryRatingSummary.OnEGDSPlainText onEGDSPlainText = ((DiscoveryRatingSummary.SupportingMessage) it.next()).getOnEGDSPlainText();
            String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new DiscoveryRatingSummary.SupportingMessage("", new DiscoveryRatingSummary.OnEGDSPlainText(text), null));
        }
        return new DiscoveryRatingSummary(str3, icon, str, str2, arrayList, str4);
    }

    /* renamed from: d */
    public static /* synthetic */ DiscoveryRatingSummary m197789d(String str, List list, String str2, String str3, DiscoveryRatingSummary.Icon icon, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        if ((i14 & 16) != 0) {
            icon = null;
        }
        if ((i14 & 32) != 0) {
            str4 = null;
        }
        return m197788c(str, list, str2, str3, icon, str4);
    }

    /* renamed from: e */
    public static final DiscoveryCard.Media m197790e(List<DiscoveryMediaItem> list, String str) {
        int size = list.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return new DiscoveryCard.Media("", new DiscoveryCardMedia("", new DiscoveryCardMedia.OnDiscoveryMediaItem("", (DiscoveryMediaItem) CollectionsKt.m123361v0(list)), null));
        }
        DiscoveryMediaGallery.Carousel carousel = new DiscoveryMediaGallery.Carousel("", new EgdsCarousel(str, C41063f.m123527n(), null, null));
        List<DiscoveryMediaItem> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new DiscoveryMediaGallery.Item("", (DiscoveryMediaItem) it.next()));
        }
        return new DiscoveryCard.Media("", new DiscoveryCardMedia("", null, new DiscoveryCardMedia.OnDiscoveryMediaGallery("", new DiscoveryMediaGallery(carousel, arrayList))));
    }

    /* renamed from: f */
    public static final DiscoveryCard.Media m197791f(CollectionLodgingCarouselComponentLoadQuery.Tile tile, EnumC46996bm enumC46996bm) {
        ArrayList arrayList;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSGalleryCarousel onEGDSGalleryCarousel = tile.getOnIncentivesMediaTile().getMedia().getOnIncentivesMedia().getGallery().getOnEGDSGalleryCarousel();
        List<CollectionLodgingCarouselComponentLoadQuery.Medium> listM82313b = onEGDSGalleryCarousel.m82313b();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM82313b.iterator();
        while (it.hasNext()) {
            CollectionLodgingCarouselComponentLoadQuery.OnImage onImage = ((CollectionLodgingCarouselComponentLoadQuery.Medium) it.next()).getOnMediaItem().getOnMediaItem().getMedia().getOnImage();
            if (onImage != null) {
                arrayList2.add(onImage);
            }
        }
        if (arrayList2.size() == 1) {
            arrayList = new ArrayList(C41064g.m123540y(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList.add(m197806u((CollectionLodgingCarouselComponentLoadQuery.OnImage) it4.next(), enumC46996bm));
            }
        } else {
            arrayList = new ArrayList(C41064g.m123540y(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList.add(m197806u((CollectionLodgingCarouselComponentLoadQuery.OnImage) it5.next(), enumC46996bm == null ? EnumC46996bm.f188596h : enumC46996bm));
            }
        }
        return m197790e(arrayList, onEGDSGalleryCarousel.getAccessibilityHeadingText());
    }

    /* renamed from: g */
    public static final DiscoveryItemsGroup.Footer m197792g(CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader) {
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesCollectionHeader onIncentivesCollectionHeader;
        CollectionLodgingCarouselComponentLoadQuery.CarouselCTAButton carouselCTAButton;
        if (collectionHeader == null || (onIncentivesCollectionHeader = collectionHeader.getOnIncentivesCollectionHeader()) == null || (carouselCTAButton = onIncentivesCollectionHeader.getCarouselCTAButton()) == null) {
            return null;
        }
        return new DiscoveryItemsGroup.Footer("Footer", new DiscoveryFooter("DiscoveryFooter", new DiscoveryFooter.OnDiscoveryFooterSection("OnDiscoveryFooterSection", new DiscoveryFooterSection(m197803r(carouselCTAButton), null, null, null)), null));
    }

    @NotNull
    /* renamed from: h */
    public static final List<PriceDisplayMessage.LineItem> m197793h(@NotNull List<PriceDisplayMessage.LineItem> list, @NotNull String role) {
        DisplayPrice.Price price;
        String formatted;
        DisplayPrice.Price price2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        List<PriceDisplayMessage.LineItem> list2 = list;
        for (PriceDisplayMessage.LineItem lineItem : list2) {
            DisplayPrice displayPrice = lineItem.getDisplayPrice();
            if (C41405k.m130399B(displayPrice != null ? displayPrice.getRole() : null, role, false, 2, null)) {
                DisplayPrice displayPrice2 = lineItem.getDisplayPrice();
                String accessibilityLabel = (displayPrice2 == null || (price2 = displayPrice2.getPrice()) == null) ? null : price2.getAccessibilityLabel();
                for (PriceDisplayMessage.LineItem lineItem2 : list2) {
                    DisplayPrice displayPrice3 = lineItem2.getDisplayPrice();
                    if (C41405k.m130399B(displayPrice3 != null ? displayPrice3.getRole() : null, role, false, 2, null)) {
                        DisplayPrice displayPrice4 = lineItem2.getDisplayPrice();
                        return C41062e.m123518e(new PriceDisplayMessage.LineItem("", null, new LodgingEnrichedMessage(accessibilityLabel, null, null, null, null, (displayPrice4 == null || (price = displayPrice4.getPrice()) == null || (formatted = price.getFormatted()) == null) ? "" : formatted, null)));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: i */
    public static final List<PriceDisplayMessage.LineItem> m197794i(@NotNull List<PriceDisplayMessage.LineItem> list, boolean z14) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (z14) {
            return list;
        }
        List<PriceDisplayMessage.LineItem> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            DisplayPrice displayPrice = ((PriceDisplayMessage.LineItem) it.next()).getDisplayPrice();
            if (displayPrice != null) {
                arrayList.add(displayPrice);
            }
        }
        if (arrayList.isEmpty()) {
            return list;
        }
        Object obj = null;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                DisplayPrice displayPrice2 = ((PriceDisplayMessage.LineItem) it4.next()).getDisplayPrice();
                if (C41405k.m130399B(displayPrice2 != null ? displayPrice2.getRole() : null, "INFORMATIVE", false, 2, null)) {
                    return m197793h(list, "INFORMATIVE");
                }
            }
        }
        PriceDisplayMessage.LineItem[] lineItemArr = new PriceDisplayMessage.LineItem[2];
        Iterator<T> it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            DisplayPrice displayPrice3 = ((PriceDisplayMessage.LineItem) next).getDisplayPrice();
            if (C41405k.m130399B(displayPrice3 != null ? displayPrice3.getRole() : null, "STRIKEOUT", false, 2, null)) {
                break;
            }
        }
        lineItemArr[0] = next;
        Iterator<T> it6 = list2.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            DisplayPrice displayPrice4 = ((PriceDisplayMessage.LineItem) next2).getDisplayPrice();
            if (C41405k.m130399B(displayPrice4 != null ? displayPrice4.getRole() : null, "LEAD", false, 2, null)) {
                obj = next2;
                break;
            }
        }
        lineItemArr[1] = obj;
        return C41063f.m123532s(lineItemArr);
    }

    @NotNull
    /* renamed from: j */
    public static final DiscoveryCard.Rating m197795j(@NotNull CollectionLodgingCarouselComponentLoadQuery.Tile tile) {
        Object next;
        Object next2;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSText onEGDSText;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSPlainText onEGDSPlainText;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSText onEGDSText2;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSStylizedText onEGDSStylizedText;
        Intrinsics.checkNotNullParameter(tile, "<this>");
        CollectionLodgingCarouselComponentLoadQuery.ProductRatingSummary productRatingSummary = tile.getOnIncentivesMediaTile().getProductRatingSummary();
        String text = null;
        DiscoveryRatingSummary discoveryRatingSummary = productRatingSummary != null ? productRatingSummary.getDiscoveryRatingSummary() : null;
        if (discoveryRatingSummary != null) {
            return new DiscoveryCard.Rating("", discoveryRatingSummary);
        }
        String str = tile.getOnIncentivesMediaTile().getRating().get__typename();
        String text2 = tile.getOnIncentivesMediaTile().getRating().getOnEGDSSpannableText().getText();
        Iterator<T> it = tile.getOnIncentivesMediaTile().getRating().getOnEGDSSpannableText().m82336a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((CollectionLodgingCarouselComponentLoadQuery.Content) next).get__typename(), "EGDSStylizedText")) {
                break;
            }
        }
        CollectionLodgingCarouselComponentLoadQuery.Content content = (CollectionLodgingCarouselComponentLoadQuery.Content) next;
        String text3 = (content == null || (onEGDSText2 = content.getOnEGDSText()) == null || (onEGDSStylizedText = onEGDSText2.getOnEGDSStylizedText()) == null) ? null : onEGDSStylizedText.getText();
        Iterator<T> it4 = tile.getOnIncentivesMediaTile().getRating().getOnEGDSSpannableText().m82336a().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            if (Intrinsics.m123810e(((CollectionLodgingCarouselComponentLoadQuery.Content) next2).get__typename(), "EGDSPlainText")) {
                break;
            }
        }
        CollectionLodgingCarouselComponentLoadQuery.Content content2 = (CollectionLodgingCarouselComponentLoadQuery.Content) next2;
        if (content2 != null && (onEGDSText = content2.getOnEGDSText()) != null && (onEGDSPlainText = onEGDSText.getOnEGDSPlainText()) != null) {
            text = onEGDSPlainText.getText();
        }
        return new DiscoveryCard.Rating(str, m197788c(text3, C41063f.m123527n(), text, text2, null, null));
    }

    @NotNull
    /* renamed from: k */
    public static final SummaryData m197796k(@NotNull CollectionLodgingCarouselComponentLoadQuery.Summary summary) {
        Object next;
        Object next2;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSText1 onEGDSText;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSStylizedText1 onEGDSStylizedText;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSText1 onEGDSText2;
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSPlainText1 onEGDSPlainText;
        Intrinsics.checkNotNullParameter(summary, "<this>");
        CollectionLodgingCarouselComponentLoadQuery.OnEGDSSpannableText1 onEGDSSpannableText = summary.getOnIncentivesResultsSummary().getDealsDate().getOnEGDSSpannableText();
        Iterator<T> it = onEGDSSpannableText.m82330a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((CollectionLodgingCarouselComponentLoadQuery.Content2) next).get__typename(), "EGDSPlainText")) {
                break;
            }
        }
        CollectionLodgingCarouselComponentLoadQuery.Content2 content2 = (CollectionLodgingCarouselComponentLoadQuery.Content2) next;
        String text = (content2 == null || (onEGDSText2 = content2.getOnEGDSText()) == null || (onEGDSPlainText = onEGDSText2.getOnEGDSPlainText()) == null) ? null : onEGDSPlainText.getText();
        Iterator<T> it4 = onEGDSSpannableText.m82330a().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            if (Intrinsics.m123810e(((CollectionLodgingCarouselComponentLoadQuery.Content2) next2).get__typename(), "EGDSStylizedText")) {
                break;
            }
        }
        CollectionLodgingCarouselComponentLoadQuery.Content2 content22 = (CollectionLodgingCarouselComponentLoadQuery.Content2) next2;
        String str = text + " " + ((content22 == null || (onEGDSText = content22.getOnEGDSText()) == null || (onEGDSStylizedText = onEGDSText.getOnEGDSStylizedText()) == null) ? null : onEGDSStylizedText.getText());
        String text2 = onEGDSSpannableText.getText();
        String str2 = text2.length() > 0 ? text2 : null;
        if (str2 == null) {
            str2 = str;
        }
        return new SummaryData(str, str2);
    }

    /* renamed from: l */
    public static final DiscoveryItemsGroup m197797l(@NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, boolean z14) {
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d;
        List<DiscoveryItemsGroup.Card> listM197805t;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesCollectionHeader onIncentivesCollectionHeader;
        String title;
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody2;
        CollectionLodgingCarouselComponentLoadQuery.Summary summary;
        Intrinsics.checkNotNullParameter(collectionLodgingCarousel, "<this>");
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = collectionLodgingCarousel.getCollectionBody();
        if (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (listM82291d = onCollectionCarouselMediaTilesBody.m82291d()) == null || (listM197805t = m197805t(listM82291d, z14)) == null) {
            return null;
        }
        CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader = collectionLodgingCarousel.getCollectionHeader();
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody2 = collectionLodgingCarousel.getCollectionBody();
        SummaryData summaryDataM197796k = (collectionBody2 == null || (onCollectionCarouselMediaTilesBody2 = collectionBody2.getOnCollectionCarouselMediaTilesBody()) == null || (summary = onCollectionCarouselMediaTilesBody2.getSummary()) == null) ? null : m197796k(summary);
        return new DiscoveryItemsGroup(new DiscoveryItemsGroup.Heading("", new DiscoveryHeading((collectionHeader == null || (onIncentivesCollectionHeader = collectionHeader.getOnIncentivesCollectionHeader()) == null || (title = onIncentivesCollectionHeader.getTitle()) == null) ? "" : title, "", summaryDataM197796k != null ? summaryDataM197796k.getText() : null, summaryDataM197796k != null ? summaryDataM197796k.getAccessibilityLabel() : null, null, null)), null, null, listM197805t, null, m197792g(collectionLodgingCarousel.getCollectionHeader()), null);
    }

    @NotNull
    /* renamed from: m */
    public static final DiscoveryCard.CardAction m197798m(@NotNull DiscoveryIncentivesMediaTileFragment.CardLink cardLink) {
        Intrinsics.checkNotNullParameter(cardLink, "<this>");
        return new DiscoveryCard.CardAction("", new DiscoveryUILinkAction(null, new DiscoveryUILinkAction.Analytics("", new DiscoveryClientSideAnalytics(vr0.f205000g, cardLink.getIncentivesActionLinkFragment().getClickAnalytics().getIncentivesAnalytics().getLinkName(), cardLink.getIncentivesActionLinkFragment().getClickAnalytics().getIncentivesAnalytics().getReferrerId(), C41063f.m123527n(), C41063f.m123527n())), new DiscoveryUILinkAction.Resource(cardLink.get__typename(), new Uri("HttpURI", cardLink.getIncentivesActionLinkFragment().getResource().getValue(), null, null, null, null)), uq4.f202408i, false));
    }

    @NotNull
    /* renamed from: n */
    public static final DiscoveryCardBadges.Heading m197799n(@NotNull CollectionLodgingCarouselComponentLoadQuery.Badge badge) {
        Intrinsics.checkNotNullParameter(badge, "<this>");
        EgdsBadge egdsBadge = badge.getEgdsBadge();
        return new DiscoveryCardBadges.Heading("", new EgdsBadge("", egdsBadge.getEgdsStandardBadge(), egdsBadge.getEgdsLoyaltyBadge()));
    }

    @NotNull
    /* renamed from: o */
    public static final DiscoveryCardBadges.Price m197800o(@NotNull CollectionLodgingCarouselComponentLoadQuery.Badge1 badge1) {
        Intrinsics.checkNotNullParameter(badge1, "<this>");
        EgdsBadge egdsBadge = badge1.getEgdsBadge();
        return new DiscoveryCardBadges.Price("", new EgdsBadge("", egdsBadge.getEgdsStandardBadge(), egdsBadge.getEgdsLoyaltyBadge()));
    }

    @NotNull
    /* renamed from: p */
    public static final DiscoveryCard m197801p(@NotNull DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, @NotNull EnumC46996bm fallbackAspectRatio) {
        Intrinsics.checkNotNullParameter(discoveryIncentivesMediaTileFragment, "<this>");
        Intrinsics.checkNotNullParameter(fallbackAspectRatio, "fallbackAspectRatio");
        DiscoveryCard.CardAction cardActionM197798m = m197798m(discoveryIncentivesMediaTileFragment.getCardLink());
        IncentivesAnalytics incentivesAnalytics = discoveryIncentivesMediaTileFragment.getCardLink().getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics();
        return new DiscoveryCard("", new DiscoveryCard.OnGenericDiscoveryCard("", "", null, m197787b(discoveryIncentivesMediaTileFragment, fallbackAspectRatio), null, null, null, null, null, m197786a(incentivesAnalytics.getReferrerId(), incentivesAnalytics.getLinkName()), null, cardActionM197798m, null, null), null, null, null);
    }

    /* renamed from: q */
    public static /* synthetic */ DiscoveryCard m197802q(DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, EnumC46996bm enumC46996bm, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC46996bm = EnumC46996bm.f188600l;
        }
        return m197801p(discoveryIncentivesMediaTileFragment, enumC46996bm);
    }

    /* renamed from: r */
    public static final DiscoveryFooterSection.Action m197803r(CollectionLodgingCarouselComponentLoadQuery.CarouselCTAButton carouselCTAButton) {
        EgdsButton egdsButton;
        EgdsButton egdsButton2;
        IncentivesActionLinkFragment incentivesActionLinkFragment = carouselCTAButton.getIncentivesActionLinkFragment();
        String primary = null;
        DiscoveryStandardLink.Action action = new DiscoveryStandardLink.Action(null, new DiscoveryStandardLink.Resource("Resource", new Uri("Uri", incentivesActionLinkFragment.getResource().getValue(), null, null, null, null)), uq4.f202408i, new DiscoveryStandardLink.Analytics("Analytics", new DiscoveryClientSideAnalytics(vr0.f205000g, incentivesActionLinkFragment.getClickAnalytics().getIncentivesAnalytics().getLinkName(), incentivesActionLinkFragment.getClickAnalytics().getIncentivesAnalytics().getReferrerId(), C41063f.m123527n(), C41063f.m123527n())));
        IncentivesActionLinkFragment.Button button = incentivesActionLinkFragment.getButton();
        if (button != null && (egdsButton2 = button.getEgdsButton()) != null) {
            primary = egdsButton2.getPrimary();
        }
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        hn0 hn0Var = hn0.f192393i;
        IncentivesActionLinkFragment.Button button2 = incentivesActionLinkFragment.getButton();
        return new DiscoveryFooterSection.Action("Action", new DiscoveryFooterSection.OnEGDSStandardLink("OnEGDSStandardLink", new DiscoveryStandardLink(str, (button2 == null || (egdsButton = button2.getEgdsButton()) == null) ? false : egdsButton.getDisabled(), hn0Var, null, null, action)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01f1  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final jo.DiscoveryItemsGroup.Card m197804s(@org.jetbrains.annotations.NotNull fo.CollectionLodgingCarouselComponentLoadQuery.Tile r30, boolean r31, md0.EnumC46996bm r32) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63526g.m197804s(fo.b$q1, boolean, md0.bm):jo.y5$a");
    }

    @NotNull
    /* renamed from: t */
    public static final List<DiscoveryItemsGroup.Card> m197805t(@NotNull List<CollectionLodgingCarouselComponentLoadQuery.Tile> list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m197804s((CollectionLodgingCarouselComponentLoadQuery.Tile) it.next(), z14, null));
        }
        return arrayList;
    }

    /* renamed from: u */
    public static final DiscoveryMediaItem m197806u(CollectionLodgingCarouselComponentLoadQuery.OnImage onImage, EnumC46996bm enumC46996bm) {
        return new DiscoveryMediaItem(null, new DiscoveryMediaItem.Media("", new DiscoveryMediaItem.OnImage("", new Image(enumC46996bm, onImage.getOnImage().getDescription(), onImage.getOnImage().getUrl(), null))));
    }

    /* renamed from: v */
    public static final DiscoveryMediaItem m197807v(Image image, EnumC46996bm enumC46996bm) {
        EnumC46996bm enumC46996bmM120540d;
        if (image != null && (enumC46996bmM120540d = image.m120540d()) != null) {
            enumC46996bm = enumC46996bmM120540d;
        }
        String strM120541e = image != null ? image.m120541e() : null;
        if (strM120541e == null) {
            strM120541e = "";
        }
        String strM120543g = image != null ? image.m120543g() : null;
        if (strM120543g == null) {
            strM120543g = "";
        }
        return new DiscoveryMediaItem(null, new DiscoveryMediaItem.Media("", new DiscoveryMediaItem.OnImage("", new Image(enumC46996bm, strM120541e, strM120543g, null))));
    }
}
