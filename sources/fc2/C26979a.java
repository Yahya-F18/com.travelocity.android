package fc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import com.google.gson.JsonParseException;
import com.p063eg.shareduicomponents.lodging.dynamicOffer.data.PropertyNaturalKey;
import gc2.FlightDetailsCardData;
import gc2.ProductContentsPrimary;
import gc2.SelectedBundlePrimarySection;
import gc2.SelectedBundleProducts;
import ge.EgdsSpannableText;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import hc2.FlightDetailsCardHeader;
import hc2.FlightDetailsHeaderRowData;
import hc2.FlightDetailsPopnoteContents;
import hc2.FlightDetailsShoppingNavigateToOverlay;
import hc2.ShoppingJoinListContainerOverlayData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p415lq.UIGraphicFragment;
import p519pv.DisclaimerCardFragment;
import p519pv.PackageProductCard;
import p519pv.ProductActionParamFragment;
import p519pv.SelectedBundleProductCardFragment;
import p519pv.SelectedBundleProductContentSecondarySectionFragment;
import p519pv.ShoppingButtonFragment;
import p714wr.EGDSStandardMessagingCardFragment;
import p714wr.EGDSStylizedTextFragment;
import p714wr.MarkFragments;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import vx3.C78546a;

/* compiled from: DynamicOfferData.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b*\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lfc2/a;", "", "<init>", "()V", "Liv/b$y;", "Lgc2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Liv/b$y;)Lgc2/a;", "Lhc2/b;", "d", "(Liv/b$y;)Lhc2/b;", "", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "i", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "Lwr/oi;", "Llq/fi$c;", "h", "(Lwr/oi;)Llq/fi$c;", "Lpv/b2$a;", "Lge/r7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpv/b2$a;)Lge/r7;", "Lwr/h1;", "Lge/c9;", "b", "(Lwr/h1;)Lge/c9;", "", "Lge/n7$b;", "g", "(Ljava/util/List;)Ljava/util/List;", "Lzx/k0$c;", "Lhc2/j;", PhoneLaunchActivity.TAG, "(Lzx/k0$c;)Lhc2/j;", "Lpv/d0$d;", "Lhc2/i;", "e", "(Lpv/d0$d;)Lhc2/i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fc2.a */
/* loaded from: classes19.dex */
public final class C26979a {

    /* renamed from: a */
    @NotNull
    public static final C26979a f98896a = new C26979a();

    /* renamed from: a */
    public final EgdsStandardBadge m80080a(SelectedBundleProductCardFragment.Badge badge) {
        EgdsStandardBadge egdsStandardBadge = badge.getEgdsStandardBadge();
        String text = egdsStandardBadge != null ? egdsStandardBadge.getText() : null;
        EgdsStandardBadge egdsStandardBadge2 = badge.getEgdsStandardBadge();
        String theme = egdsStandardBadge2 != null ? egdsStandardBadge2.getTheme() : null;
        EgdsStandardBadge egdsStandardBadge3 = badge.getEgdsStandardBadge();
        return new EgdsStandardBadge(null, null, text, theme, egdsStandardBadge3 != null ? egdsStandardBadge3.getSize() : null, null, null);
    }

    /* renamed from: b */
    public final EgdsStylizedText m80081b(EGDSStylizedTextFragment eGDSStylizedTextFragment) {
        return new EgdsStylizedText(eGDSStylizedTextFragment.getText(), eGDSStylizedTextFragment.getTheme(), eGDSStylizedTextFragment.getWeight(), null);
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [lq.fi$a, lq.fi$b] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @NotNull
    /* renamed from: c */
    public final FlightDetailsCardData m80082c(@NotNull PropertySearchQuery.PackageProductCard packageProductCard) {
        ProductActionParamFragment.KeyValueParam keyValueParam;
        ProductActionParamFragment.KeyValueParam keyValueParam2;
        String value;
        ProductActionParamFragment.KeyValueParam keyValueParam3;
        ProductActionParamFragment.KeyValueParam keyValueParam4;
        List<SelectedBundleProductCardFragment.ProductContent> listM190726a;
        SelectedBundleProductCardFragment.SecondarySection secondarySection;
        SelectedBundleProductContentSecondarySectionFragment selectedBundleProductContentSecondarySectionFragment;
        SelectedBundleProductContentSecondarySectionFragment.Secondary secondary;
        SelectedBundleProductCardFragment.SecondarySection secondarySection2;
        SelectedBundleProductContentSecondarySectionFragment selectedBundleProductContentSecondarySectionFragment2;
        SelectedBundleProductContentSecondarySectionFragment.Primary primary;
        SelectedBundleProductCardFragment.SecondarySection secondarySection3;
        SelectedBundleProductContentSecondarySectionFragment selectedBundleProductContentSecondarySectionFragment3;
        SelectedBundleProductContentSecondarySectionFragment.Secondary secondary2;
        SelectedBundleProductCardFragment.SecondarySection secondarySection4;
        SelectedBundleProductContentSecondarySectionFragment selectedBundleProductContentSecondarySectionFragment4;
        SelectedBundleProductContentSecondarySectionFragment.Primary primary2;
        SelectedBundleProductCardFragment.Graphic graphic;
        List<PackageProductCard.Card> listM190796a;
        PackageProductCard.Card card;
        List<PackageProductCard.Action> listM190804a;
        PackageProductCard.Action action;
        List<PackageProductCard.Card> listM190796a2;
        PackageProductCard.Card card2;
        List<PackageProductCard.Param> listM190800e;
        PackageProductCard.Param param;
        List<ShoppingProductJoinListContainer.Action> listM279274a;
        ShoppingProductJoinListContainer.Action action2;
        PackageProductCard.ShoppingJoinListContainer shoppingJoinListContainer;
        Intrinsics.checkNotNullParameter(packageProductCard, "<this>");
        PackageProductCard packageProductCard2 = packageProductCard.getPackageProductCard();
        ?? r14 = 0;
        ShoppingProductJoinListContainer shoppingProductJoinListContainer = (packageProductCard2 == null || (shoppingJoinListContainer = packageProductCard2.getShoppingJoinListContainer()) == null) ? null : shoppingJoinListContainer.getShoppingProductJoinListContainer();
        int i14 = 0;
        ShoppingProductJoinListContainer.OnShoppingInvokeFunction onShoppingInvokeFunction = (shoppingProductJoinListContainer == null || (listM279274a = shoppingProductJoinListContainer.m279274a()) == null || (action2 = (ShoppingProductJoinListContainer.Action) CollectionsKt.m123365x0(listM279274a, 0)) == null) ? null : action2.getOnShoppingInvokeFunction();
        ProductActionParamFragment productActionParamFragment = (packageProductCard2 == null || (listM190800e = packageProductCard2.m190800e()) == null || (param = (PackageProductCard.Param) CollectionsKt.m123365x0(listM190800e, 0)) == null) ? null : param.getProductActionParamFragment();
        List<ProductActionParamFragment.KeyValueParam> listM191006a = productActionParamFragment != null ? productActionParamFragment.m191006a() : null;
        SelectedBundleProductCardFragment selectedBundleProductCardFragment = (packageProductCard2 == null || (listM190796a2 = packageProductCard2.m190796a()) == null || (card2 = (PackageProductCard.Card) CollectionsKt.m123365x0(listM190796a2, 0)) == null) ? null : card2.getSelectedBundleProductCardFragment();
        ShoppingButtonFragment shoppingButtonFragment = (packageProductCard2 == null || (listM190796a = packageProductCard2.m190796a()) == null || (card = (PackageProductCard.Card) CollectionsKt.m123365x0(listM190796a, 0)) == null || (listM190804a = card.m190804a()) == null || (action = (PackageProductCard.Action) CollectionsKt.m123365x0(listM190804a, 0)) == null) ? null : action.getShoppingButtonFragment();
        ArrayList arrayList = new ArrayList();
        int i15 = 1;
        if (selectedBundleProductCardFragment != null && (listM190726a = selectedBundleProductCardFragment.m190726a()) != null) {
            Iterator it = listM190726a.iterator();
            while (it.hasNext()) {
                SelectedBundleProductCardFragment.ProductContent productContent = (SelectedBundleProductCardFragment.ProductContent) it.next();
                List<SelectedBundleProductCardFragment.Graphic> listM190731a = productContent.getOnSelectedBundleProductContent().m190731a();
                MarkFragments markFragments = (listM190731a == null || (graphic = (SelectedBundleProductCardFragment.Graphic) CollectionsKt.m123365x0(listM190731a, i14)) == null) ? r14 : graphic.getMarkFragments();
                SelectedBundleProductCardFragment.PrimarySection primarySection = productContent.getOnSelectedBundleProductContent().getPrimarySection();
                List<SelectedBundleProductCardFragment.SecondarySection> listM190733c = productContent.getOnSelectedBundleProductContent().m190733c();
                EgdsSpannableText egdsSpannableText = productContent.getOnSelectedBundleProductContent().getPrimarySection().getPrimary().getEgdsSpannableText();
                List<EgdsSpannableText.InlineContent> listM87961d = egdsSpannableText != null ? egdsSpannableText.m87961d() : r14;
                EGDSStylizedTextFragment eGDSStylizedTextFragment = (listM190733c == null || (secondarySection4 = (SelectedBundleProductCardFragment.SecondarySection) CollectionsKt.m123365x0(listM190733c, i14)) == null || (selectedBundleProductContentSecondarySectionFragment4 = secondarySection4.getSelectedBundleProductContentSecondarySectionFragment()) == null || (primary2 = selectedBundleProductContentSecondarySectionFragment4.getPrimary()) == null) ? r14 : primary2.getEGDSStylizedTextFragment();
                EGDSStylizedTextFragment eGDSStylizedTextFragment2 = (listM190733c == null || (secondarySection3 = (SelectedBundleProductCardFragment.SecondarySection) CollectionsKt.m123365x0(listM190733c, i14)) == null || (selectedBundleProductContentSecondarySectionFragment3 = secondarySection3.getSelectedBundleProductContentSecondarySectionFragment()) == null || (secondary2 = selectedBundleProductContentSecondarySectionFragment3.getSecondary()) == null) ? r14 : secondary2.getEGDSStylizedTextFragment();
                EGDSStylizedTextFragment eGDSStylizedTextFragment3 = (listM190733c == null || (secondarySection2 = (SelectedBundleProductCardFragment.SecondarySection) CollectionsKt.m123365x0(listM190733c, i15)) == null || (selectedBundleProductContentSecondarySectionFragment2 = secondarySection2.getSelectedBundleProductContentSecondarySectionFragment()) == null || (primary = selectedBundleProductContentSecondarySectionFragment2.getPrimary()) == null) ? r14 : primary.getEGDSStylizedTextFragment();
                SelectedBundleProductCardFragment.Secondary secondary3 = primarySection.getSecondary();
                EGDSStylizedTextFragment eGDSStylizedTextFragment4 = secondary3 != null ? secondary3.getEGDSStylizedTextFragment() : r14;
                EGDSStylizedTextFragment eGDSStylizedTextFragment5 = (listM190733c == null || (secondarySection = (SelectedBundleProductCardFragment.SecondarySection) CollectionsKt.m123365x0(listM190733c, i15)) == null || (selectedBundleProductContentSecondarySectionFragment = secondarySection.getSelectedBundleProductContentSecondarySectionFragment()) == null || (secondary = selectedBundleProductContentSecondarySectionFragment.getSecondary()) == null) ? r14 : secondary.getEGDSStylizedTextFragment();
                ProductActionParamFragment productActionParamFragment2 = productActionParamFragment;
                UIGraphicFragment uIGraphicFragment = new UIGraphicFragment("", r14, r14, markFragments != null ? f98896a.m80087h(markFragments) : r14);
                SelectedBundleProductCardFragment.Badge badge = primarySection.getBadge();
                Iterator it4 = it;
                arrayList.add(new SelectedBundleProducts(uIGraphicFragment, new SelectedBundlePrimarySection(badge != null ? f98896a.m80080a(badge) : null, new ProductContentsPrimary("", listM87961d != null ? f98896a.m80086g(listM87961d) : null), eGDSStylizedTextFragment2 != null ? f98896a.m80081b(eGDSStylizedTextFragment2) : null), eGDSStylizedTextFragment4 != null ? f98896a.m80081b(eGDSStylizedTextFragment4) : null, eGDSStylizedTextFragment5 != null ? f98896a.m80081b(eGDSStylizedTextFragment5) : null, eGDSStylizedTextFragment3 != null ? f98896a.m80081b(eGDSStylizedTextFragment3) : null, eGDSStylizedTextFragment != null ? f98896a.m80081b(eGDSStylizedTextFragment) : null));
                productActionParamFragment = productActionParamFragment2;
                it = it4;
                r14 = 0;
                i14 = 0;
                i15 = 1;
            }
        }
        ProductActionParamFragment productActionParamFragment3 = productActionParamFragment;
        return new FlightDetailsCardData(onShoppingInvokeFunction, new gc2.ProductActionParamFragment((listM191006a == null || (keyValueParam4 = (ProductActionParamFragment.KeyValueParam) CollectionsKt.m123365x0(listM191006a, 0)) == null) ? null : keyValueParam4.getValue(), (listM191006a == null || (keyValueParam3 = (ProductActionParamFragment.KeyValueParam) CollectionsKt.m123365x0(listM191006a, 1)) == null) ? null : keyValueParam3.getValue(), (listM191006a == null || (keyValueParam2 = (ProductActionParamFragment.KeyValueParam) CollectionsKt.m123365x0(listM191006a, 2)) == null || (value = keyValueParam2.getValue()) == null) ? null : m80088i(value), (listM191006a == null || (keyValueParam = (ProductActionParamFragment.KeyValueParam) CollectionsKt.m123365x0(listM191006a, 3)) == null) ? null : keyValueParam.getValue(), productActionParamFragment3 != null ? productActionParamFragment3.getParamsId() : null), new gc2.SelectedBundleProductCardFragment(arrayList, shoppingButtonFragment));
    }

    @NotNull
    /* renamed from: d */
    public final FlightDetailsHeaderRowData m80083d(@NotNull PropertySearchQuery.PackageProductCard packageProductCard) {
        List<PackageProductCard.Content> listM190797b;
        PackageProductCard.Content content;
        PackageProductCard.Header header;
        PackageProductCard.Header header2;
        List<ShoppingProductJoinListContainer.Action> listM279274a;
        ShoppingProductJoinListContainer.Action action;
        List<ShoppingProductJoinListContainer.Overlay> listM279275b;
        PackageProductCard.ShoppingJoinListContainer shoppingJoinListContainer;
        List<PackageProductCard.Disclaimer> listM190798c;
        PackageProductCard.Disclaimer disclaimer;
        DisclaimerCardFragment disclaimerCardFragment;
        Intrinsics.checkNotNullParameter(packageProductCard, "<this>");
        PackageProductCard packageProductCard2 = packageProductCard.getPackageProductCard();
        List<PackageProductCard.Header> listM190799d = packageProductCard2 != null ? packageProductCard2.m190799d() : null;
        EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment = (packageProductCard2 == null || (listM190798c = packageProductCard2.m190798c()) == null || (disclaimer = (PackageProductCard.Disclaimer) CollectionsKt.m123365x0(listM190798c, 0)) == null || (disclaimerCardFragment = disclaimer.getDisclaimerCardFragment()) == null) ? null : disclaimerCardFragment.getEGDSStandardMessagingCardFragment();
        ShoppingProductJoinListContainer shoppingProductJoinListContainer = (packageProductCard2 == null || (shoppingJoinListContainer = packageProductCard2.getShoppingJoinListContainer()) == null) ? null : shoppingJoinListContainer.getShoppingProductJoinListContainer();
        ShoppingProductJoinListContainer.Overlay overlay = (shoppingProductJoinListContainer == null || (listM279275b = shoppingProductJoinListContainer.m279275b()) == null) ? null : (ShoppingProductJoinListContainer.Overlay) CollectionsKt.m123365x0(listM279275b, 0);
        ShoppingOverlayContainer shoppingOverlayContainer = overlay != null ? overlay.getShoppingOverlayContainer() : null;
        ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = (shoppingProductJoinListContainer == null || (listM279274a = shoppingProductJoinListContainer.m279274a()) == null || (action = (ShoppingProductJoinListContainer.Action) CollectionsKt.m123365x0(listM279274a, 1)) == null) ? null : action.getOnShoppingNavigateToOverlay();
        return new FlightDetailsHeaderRowData(new FlightDetailsCardHeader((listM190799d == null || (header2 = (PackageProductCard.Header) CollectionsKt.m123365x0(listM190799d, 0)) == null) ? null : header2.getShoppingLinkFragment(), (listM190799d == null || (header = (PackageProductCard.Header) CollectionsKt.m123365x0(listM190799d, 0)) == null) ? null : header.getEGDSHeadingFragment()), eGDSStandardMessagingCardFragment, (packageProductCard2 == null || (listM190797b = packageProductCard2.m190797b()) == null || (content = (PackageProductCard.Content) CollectionsKt.m123365x0(listM190797b, 0)) == null) ? null : m80084e(content), new ShoppingJoinListContainerOverlayData(shoppingOverlayContainer, onShoppingNavigateToOverlay != null ? m80085f(onShoppingNavigateToOverlay) : null));
    }

    /* renamed from: e */
    public final FlightDetailsPopnoteContents m80084e(PackageProductCard.Content content) {
        String contentId = content.getOnShoppingProductCardContentContainer().getContentId();
        PackageProductCard.OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent = content.getOnShoppingProductCardContentContainer().getContent().getOnShoppingProductCardSheetListContent();
        String title = onShoppingProductCardSheetListContent != null ? onShoppingProductCardSheetListContent.getTitle() : null;
        if (title == null) {
            title = "";
        }
        PackageProductCard.OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent2 = content.getOnShoppingProductCardContentContainer().getContent().getOnShoppingProductCardSheetListContent();
        String subtitle = onShoppingProductCardSheetListContent2 != null ? onShoppingProductCardSheetListContent2.getSubtitle() : null;
        return new FlightDetailsPopnoteContents(contentId, title, subtitle != null ? subtitle : "");
    }

    /* renamed from: f */
    public final FlightDetailsShoppingNavigateToOverlay m80085f(ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay) {
        return new FlightDetailsShoppingNavigateToOverlay(onShoppingNavigateToOverlay.getShoppingNavigateToOverlay().getAccessibility(), onShoppingNavigateToOverlay.getShoppingNavigateToOverlay().getAnalytics().getClientSideAnalytics(), onShoppingNavigateToOverlay.getShoppingNavigateToOverlay().getActionId(), onShoppingNavigateToOverlay.getShoppingNavigateToOverlay().getOverlayId());
    }

    /* renamed from: g */
    public final List<EgdsStylizedText> m80086g(List<EgdsSpannableText.InlineContent> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<EgdsSpannableText.InlineContent> it = list.iterator();
        while (it.hasNext()) {
            EgdsStylizedText egdsStylizedText = it.next().getEgdsStylizedText();
            if (egdsStylizedText != null) {
                arrayList.add(egdsStylizedText);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final UIGraphicFragment.OnMark m80087h(MarkFragments markFragments) {
        MarkFragments.OnHttpURI onHttpURI;
        MarkFragments.OnHttpURI onHttpURI2;
        String str = markFragments.get__typename();
        String description = markFragments.getDescription();
        MarkFragments.Url url = markFragments.getUrl();
        String relativePath = null;
        String value = (url == null || (onHttpURI2 = url.getOnHttpURI()) == null) ? null : onHttpURI2.getValue();
        if (value == null) {
            value = "";
        }
        MarkFragments.Url url2 = markFragments.getUrl();
        if (url2 != null && (onHttpURI = url2.getOnHttpURI()) != null) {
            relativePath = onHttpURI.getRelativePath();
        }
        if (relativePath == null) {
            relativePath = "";
        }
        return new UIGraphicFragment.OnMark(str, new Mark("", description, "", new Mark.Url("", new HttpURI(value, relativePath)), markFragments.getMarkSize()));
    }

    /* renamed from: i */
    public final PropertyNaturalKey m80088i(String str) {
        try {
            return (PropertyNaturalKey) new C19427e().m53906l(str, PropertyNaturalKey.class);
        } catch (JsonParseException e14) {
            C78546a.INSTANCE.m246645k("JsonParseException").mo246636a(String.valueOf(e14), new Object[0]);
            return null;
        } catch (Exception e15) {
            C78546a.INSTANCE.m246645k("Exception").mo246636a(String.valueOf(e15), new Object[0]);
            return null;
        }
    }
}
