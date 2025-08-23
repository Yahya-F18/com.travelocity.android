package he2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.C24594b;
import ed2.LodgingBadgeData;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingGalleryCarousel;
import p497oy.LodgingMediaItem;
import p497oy.LodgingSaveItem;
import qd2.GalleryData;
import qd2.ImageMediaItem;
import qd2.MediaSectionData;
import re.CompareMediaRowFragment;
import s30.TripsSaveItem;
import s72.C68039o;
import vb3.EnumC77608b;
import ve2.SaveItemData;
import ve2.SaveItemStrings;

/* compiled from: ShoppingCompareTableMappers.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lre/di$d;", "Led2/a;", "b", "(Lre/di$d;)Led2/a;", "Lre/di$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/di$g;)Led2/a;", "Lre/di;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/di;)Led2/a;", "Lqd2/a0;", "d", "(Lre/di;)Lqd2/a0;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: he2.e */
/* loaded from: classes19.dex */
public final class C31975e {
    /* renamed from: a */
    public static final LodgingBadgeData m94681a(@NotNull CompareMediaRowFragment compareMediaRowFragment) {
        CompareMediaRowFragment.SecondaryBadge secondaryBadge;
        CompareMediaRowFragment.PrimaryBadge primaryBadge;
        LodgingBadgeData lodgingBadgeDataM94682b;
        Intrinsics.checkNotNullParameter(compareMediaRowFragment, "<this>");
        CompareMediaRowFragment.Badges badges = compareMediaRowFragment.getBadges();
        if (badges != null && (primaryBadge = badges.getPrimaryBadge()) != null && (lodgingBadgeDataM94682b = m94682b(primaryBadge)) != null) {
            return lodgingBadgeDataM94682b;
        }
        CompareMediaRowFragment.Badges badges2 = compareMediaRowFragment.getBadges();
        if (badges2 == null || (secondaryBadge = badges2.getSecondaryBadge()) == null) {
            return null;
        }
        return m94683c(secondaryBadge);
    }

    @NotNull
    /* renamed from: b */
    public static final LodgingBadgeData m94682b(@NotNull CompareMediaRowFragment.PrimaryBadge primaryBadge) {
        Intrinsics.checkNotNullParameter(primaryBadge, "<this>");
        EgdsStandardBadge.Graphic graphic = primaryBadge.getEgdsStandardBadge().getGraphic();
        return new LodgingBadgeData(primaryBadge.getEgdsStandardBadge().getAccessibility(), primaryBadge.getEgdsStandardBadge().getText(), C68039o.m213522b(primaryBadge.getEgdsStandardBadge().getTheme(), C68039o.m213521a(primaryBadge.getEgdsStandardBadge().getSize(), EnumC77608b.f316456j)), graphic != null ? C24594b.m72663a(graphic) : null, primaryBadge.getEgdsStandardBadge().getTheme(), null, 32, null);
    }

    @NotNull
    /* renamed from: c */
    public static final LodgingBadgeData m94683c(@NotNull CompareMediaRowFragment.SecondaryBadge secondaryBadge) {
        Intrinsics.checkNotNullParameter(secondaryBadge, "<this>");
        EgdsStandardBadge.Graphic graphic = secondaryBadge.getEgdsStandardBadge().getGraphic();
        return new LodgingBadgeData(secondaryBadge.getEgdsStandardBadge().getAccessibility(), secondaryBadge.getEgdsStandardBadge().getText(), C68039o.m213522b(secondaryBadge.getEgdsStandardBadge().getTheme(), C68039o.m213521a(secondaryBadge.getEgdsStandardBadge().getSize(), EnumC77608b.f316456j)), graphic != null ? C24594b.m72663a(graphic) : null, secondaryBadge.getEgdsStandardBadge().getTheme(), null, 32, null);
    }

    @NotNull
    /* renamed from: d */
    public static final MediaSectionData m94684d(@NotNull CompareMediaRowFragment compareMediaRowFragment) {
        SaveItemData saveItemData;
        String str;
        Image image;
        Image image2;
        String strM120543g;
        LodgingSaveItem lodgingSaveItem;
        TripsSaveItem tripsSaveItem;
        Intrinsics.checkNotNullParameter(compareMediaRowFragment, "<this>");
        LodgingBadgeData lodgingBadgeDataM94681a = m94681a(compareMediaRowFragment);
        CompareMediaRowFragment.SaveTripItem saveTripItem = compareMediaRowFragment.getSaveTripItem();
        TripsSaveItemVM tripsSaveItemVMM116910n = (saveTripItem == null || (tripsSaveItem = saveTripItem.getTripsSaveItem()) == null) ? null : C39129y1.m116910n(tripsSaveItem, mt0.f195970l);
        CompareMediaRowFragment.SaveItem saveItem = compareMediaRowFragment.getSaveItem();
        if (saveItem == null || (lodgingSaveItem = saveItem.getLodgingSaveItem()) == null) {
            saveItemData = null;
        } else {
            boolean initialChecked = lodgingSaveItem.getInitialChecked();
            LodgingSaveItem.Labels labels = lodgingSaveItem.getLabels();
            String removeLabel = labels != null ? labels.getRemoveLabel() : null;
            LodgingSaveItem.Labels labels2 = lodgingSaveItem.getLabels();
            SaveItemStrings saveItemStrings = new SaveItemStrings(removeLabel, labels2 != null ? labels2.getSaveLabel() : null);
            LodgingSaveItem.Messages messages = lodgingSaveItem.getMessages();
            String removeMessage = messages != null ? messages.getRemoveMessage() : null;
            LodgingSaveItem.Messages messages2 = lodgingSaveItem.getMessages();
            SaveItemStrings saveItemStrings2 = new SaveItemStrings(removeMessage, messages2 != null ? messages2.getSaveMessage() : null);
            List<LodgingSaveItem.Item> listM184183d = lodgingSaveItem.m184183d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM184183d, 10));
            Iterator<T> it = listM184183d.iterator();
            while (it.hasNext()) {
                arrayList.add(((LodgingSaveItem.Item) it.next()).getItemId());
            }
            saveItemData = new SaveItemData(initialChecked, saveItemStrings, saveItemStrings2, arrayList);
        }
        CompareMediaRowFragment.Gallery gallery = compareMediaRowFragment.getGallery();
        if (gallery == null) {
            return new MediaSectionData(new GalleryData(null, null, null, null, null, null, null, null, null, null, null, 2047, null), null, null, null, null, null);
        }
        LodgingGalleryCarousel lodgingGalleryCarousel = gallery.getLodgingGalleryCarousel();
        LodgingGalleryCarousel.IntersectionAnalytics intersectionAnalytics = lodgingGalleryCarousel.getIntersectionAnalytics();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = intersectionAnalytics != null ? intersectionAnalytics.getUisPrimeClientSideAnalytics() : null;
        String accessibilityHeadingText = lodgingGalleryCarousel.getAccessibilityHeadingText();
        String nextButtonText = lodgingGalleryCarousel.getNextButtonText();
        String previousButtonText = lodgingGalleryCarousel.getPreviousButtonText();
        List<LodgingGalleryCarousel.Medium> listM184238f = lodgingGalleryCarousel.m184238f();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM184238f, 10));
        for (LodgingGalleryCarousel.Medium medium : listM184238f) {
            LodgingMediaItem.OnImage onImage = medium.getLodgingMediaItem().getMedia().getOnImage();
            String id4 = medium.getId();
            String trackingId = medium.getTrackingId();
            if (onImage == null || (image2 = onImage.getImage()) == null || (strM120543g = image2.m120543g()) == null) {
                str = null;
            } else {
                if (strM120543g.length() == 0) {
                    strM120543g = null;
                }
                str = strM120543g;
            }
            String strM120541e = (onImage == null || (image = onImage.getImage()) == null) ? null : image.m120541e();
            if (strM120541e == null) {
                strM120541e = "";
            }
            arrayList2.add(new ImageMediaItem(strM120541e, str, id4, trackingId, null, 16, null));
        }
        return new MediaSectionData(new GalleryData(accessibilityHeadingText, nextButtonText, previousButtonText, arrayList2, null, null, uisPrimeClientSideAnalytics, null, null, null, null, 1968, null), lodgingBadgeDataM94681a, saveItemData, tripsSaveItemVMM116910n, null, null);
    }
}
