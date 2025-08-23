package kotlin;

import a41.Identifiers;
import a41.MapObj;
import ac.AffiliatesButtonFragment;
import ac.AffiliatesCloseActionFragment;
import ac.AffiliatesCuratedTripItineraryItemCardFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesInteractionAnalyticEventFragment;
import ac.AffiliatesShowDialogActionFragment;
import ac.AffiliatesStubTripsSaveItemFragment;
import android.content.Context;
import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.Resource;
import cj2.C8290c;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ir1.EnumC35430a;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC48792ka;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesInwardLinkAction;
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesShareLinkAction;
import tc2.C72096b;
import tv1.C74219r;
import tv1.SelectedItem;
import tv1.WebViewHandler;
import tz2.InterfaceC74590v;
import uk1.C75879b;

/* compiled from: CuratedTripTrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a3\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\r\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u001a\u0010\u0019\u001aM\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0015H\u0000¢\u0006\u0004\b!\u0010\"\u001a/\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010(\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0000¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lac/w0;", "tripsSaveItemFragment", "Lkc/ra;", "affiliatesDialog", "Lac/o2;", "affiliatesCuratedTripSuccessResponseFragment", "Ltz2/v;", "tracking", "", "h", "(Lac/w0;Lkc/ra;Lac/o2;Ltz2/v;)V", "Landroid/content/Context;", "context", "i", "(Lac/w0;Lkc/ra;Lac/o2;Ltz2/v;Landroid/content/Context;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lac/o2;Lac/w0;Ltz2/v;)V", "", "payload", "b", "(Ljava/lang/String;Ltz2/v;)V", "Ln0/i1;", "Ltv1/w;", "isContentShow", "d", "(Ltz2/v;Ln0/i1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/j1;", "listInteraction", "Lcj2/c;", "intentLauncher", "Ltv1/x;", "openWebView", "e", "(Lcd2/j1;Landroid/content/Context;Lcj2/c;Ln0/i1;Ltz2/v;Ln0/i1;)V", "selectedItem", "qualifier", "j", "(Ltz2/v;Ln0/i1;Ljava/lang/String;)V", "item", "g", "(Ltz2/v;Lac/w0;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.f */
/* loaded from: classes18.dex */
public final class C69881f {

    /* compiled from: CuratedTripTrackingUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f279866a;

        static {
            int[] iArr = new int[EnumC48792ka.values().length];
            try {
                iArr[EnumC48792ka.f194213i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC48792ka.f194214j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f279866a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m218008a(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, @NotNull InterfaceC74590v tracking) {
        AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment;
        AffiliatesStubTripsSaveItemFragment.SaveButton saveButton;
        AffiliatesButtonFragment affiliatesButtonFragment;
        AffiliatesButtonFragment.Action action;
        AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment;
        List<AffiliatesShowDialogActionFragment.Analytic> listM1602a;
        AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment2;
        AffiliatesStubTripsSaveItemFragment.SaveButton saveButton2;
        AffiliatesButtonFragment affiliatesButtonFragment2;
        AffiliatesButtonFragment.Action action2;
        AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment2;
        List<AffiliatesShowDialogActionFragment.Analytic> listM1602a2;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryButton saveItineraryButton;
        AffiliatesCuratedTripSuccessResponseFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripSuccessResponseFragment.Action1 action3;
        AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment3;
        List<AffiliatesShowDialogActionFragment.Analytic> listM1602a3;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        EnumC48792ka type = affiliatesCuratedTripItineraryItemCardFragment != null ? affiliatesCuratedTripItineraryItemCardFragment.getType() : null;
        int i14 = type == null ? -1 : a.f279866a[type.ordinal()];
        if (i14 == 1) {
            AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem = affiliatesCuratedTripItineraryItemCardFragment.getTripsSaveItem();
            if (tripsSaveItem == null || (affiliatesStubTripsSaveItemFragment = tripsSaveItem.getAffiliatesStubTripsSaveItemFragment()) == null || (saveButton = affiliatesStubTripsSaveItemFragment.getSaveButton()) == null || (affiliatesButtonFragment = saveButton.getAffiliatesButtonFragment()) == null || (action = affiliatesButtonFragment.getAction()) == null || (affiliatesShowDialogActionFragment = action.getAffiliatesShowDialogActionFragment()) == null || (listM1602a = affiliatesShowDialogActionFragment.m1602a()) == null) {
                return;
            }
            Iterator<T> it = listM1602a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment = ((AffiliatesShowDialogActionFragment.Analytic) it.next()).getAffiliatesInteractionAnalyticEventFragment();
                C75879b.m237813j0(tracking, null, affiliatesInteractionAnalyticEventFragment != null ? affiliatesInteractionAnalyticEventFragment.getPayload() : null, 1, null);
            }
            return;
        }
        if (i14 != 2) {
            if (affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryButton = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryButton()) == null || (onAffiliatesButton = saveItineraryButton.getOnAffiliatesButton()) == null || (action3 = onAffiliatesButton.getAction()) == null || (affiliatesShowDialogActionFragment3 = action3.getAffiliatesShowDialogActionFragment()) == null || (listM1602a3 = affiliatesShowDialogActionFragment3.m1602a()) == null) {
                return;
            }
            Iterator<T> it4 = listM1602a3.iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment2 = ((AffiliatesShowDialogActionFragment.Analytic) it4.next()).getAffiliatesInteractionAnalyticEventFragment();
                C75879b.m237743P(tracking, null, affiliatesInteractionAnalyticEventFragment2 != null ? affiliatesInteractionAnalyticEventFragment2.getPayload() : null, 1, null);
            }
            return;
        }
        AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem2 = affiliatesCuratedTripItineraryItemCardFragment.getTripsSaveItem();
        if (tripsSaveItem2 == null || (affiliatesStubTripsSaveItemFragment2 = tripsSaveItem2.getAffiliatesStubTripsSaveItemFragment()) == null || (saveButton2 = affiliatesStubTripsSaveItemFragment2.getSaveButton()) == null || (affiliatesButtonFragment2 = saveButton2.getAffiliatesButtonFragment()) == null || (action2 = affiliatesButtonFragment2.getAction()) == null || (affiliatesShowDialogActionFragment2 = action2.getAffiliatesShowDialogActionFragment()) == null || (listM1602a2 = affiliatesShowDialogActionFragment2.m1602a()) == null) {
            return;
        }
        Iterator<T> it5 = listM1602a2.iterator();
        while (it5.hasNext()) {
            AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment3 = ((AffiliatesShowDialogActionFragment.Analytic) it5.next()).getAffiliatesInteractionAnalyticEventFragment();
            C75879b.m237852t0(tracking, null, affiliatesInteractionAnalyticEventFragment3 != null ? affiliatesInteractionAnalyticEventFragment3.getPayload() : null, 1, null);
        }
    }

    /* renamed from: b */
    public static final void m218009b(@NotNull String payload, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C75879b.m237749R(tracking, null, payload, 1, null);
    }

    /* renamed from: c */
    public static final void m218010c(@NotNull InterfaceC74590v tracking, @NotNull InterfaceC53449i1<SelectedItem> isContentShow) {
        String id4;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(isContentShow, "isContentShow");
        Identifiers identifiers = new Identifiers(null, null, 3, null);
        MapFeature mapFeature = isContentShow.getValue().getMapFeature();
        if (mapFeature == null || (id4 = mapFeature.getId()) == null) {
            id4 = "";
        }
        C75879b.m237781b0(tracking, null, new MapObj(id4, EnumC35430a.f135346g.getValue(), null, 4, null), identifiers, 1, null);
    }

    /* renamed from: d */
    public static final void m218011d(@NotNull InterfaceC74590v tracking, @NotNull InterfaceC53449i1<SelectedItem> isContentShow) {
        String id4;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(isContentShow, "isContentShow");
        Identifiers identifiers = new Identifiers(null, null, 3, null);
        MapFeature mapFeature = isContentShow.getValue().getMapFeature();
        if (mapFeature == null || (id4 = mapFeature.getId()) == null) {
            id4 = "";
        }
        C75879b.m237781b0(tracking, null, new MapObj(id4, EnumC35430a.f135354o.getValue(), null, 4, null), identifiers, 1, null);
    }

    /* renamed from: e */
    public static final void m218012e(@NotNull AbstractC7918j1 listInteraction, @NotNull Context context, @NotNull C8290c intentLauncher, @NotNull InterfaceC53449i1<SelectedItem> isContentShow, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC53449i1<WebViewHandler> openWebView) {
        Resource resource;
        String value;
        Set<String> qualifiers;
        Intrinsics.checkNotNullParameter(listInteraction, "listInteraction");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        Intrinsics.checkNotNullParameter(isContentShow, "isContentShow");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(openWebView, "openWebView");
        if (!(listInteraction instanceof AbstractC7918j1.e)) {
            if (listInteraction instanceof AbstractC7918j1.r) {
                openWebView.setValue(new WebViewHandler(true, ((AbstractC7918j1.r) listInteraction).getLinkAction().getResource().getValue()));
                return;
            }
            return;
        }
        MapFeature mapFeature = isContentShow.getValue().getMapFeature();
        String str = (mapFeature == null || (qualifiers = mapFeature.getQualifiers()) == null) ? null : (String) CollectionsKt.m123363w0(qualifiers);
        if (Intrinsics.m123810e(str, EnumC35430a.f135346g.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135354o.getValue())) {
            m218017j(tracking, isContentShow, str);
            CardLinkData cardLink = ((AbstractC7918j1.e) listInteraction).getData().getCardLink();
            if (cardLink == null || (resource = cardLink.getResource()) == null || (value = resource.getValue()) == null) {
                return;
            }
            C8290c.m33987b(intentLauncher, context, value, false, false, false, false, false, 124, null);
            return;
        }
        if (Intrinsics.m123810e(str, EnumC35430a.f135363x.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135364y.getValue()) || Intrinsics.m123810e(str, "minipin")) {
            AbstractC7918j1.e eVar = (AbstractC7918j1.e) listInteraction;
            C72096b analyticsData = eVar.getAnalyticsData();
            if (analyticsData != null) {
                C75879b.m237738N0(tracking, analyticsData);
            }
            C74219r.m233894P(openWebView, eVar);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m218013f(AbstractC7918j1 abstractC7918j1, Context context, C8290c c8290c, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            c8290c = C8290c.f42521a;
        }
        m218012e(abstractC7918j1, context, c8290c, interfaceC53449i1, interfaceC74590v, interfaceC53449i12);
    }

    /* renamed from: g */
    public static final void m218014g(@NotNull InterfaceC74590v tracking, @NotNull AffiliatesCuratedTripItineraryItemCardFragment item) {
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripItineraryItemCardFragment.Action action;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction;
        List<AffiliatesInwardLinkAction.Analytic> listM79414a;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton2;
        AffiliatesCuratedTripItineraryItemCardFragment.Action action2;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction2;
        List<AffiliatesInwardLinkAction.Analytic> listM79414a2;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton3;
        AffiliatesCuratedTripItineraryItemCardFragment.Action action3;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction3;
        List<AffiliatesInwardLinkAction.Analytic> listM79414a3;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(item, "item");
        int i14 = a.f279866a[item.getType().ordinal()];
        if (i14 == 1) {
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton = item.getCtaButton();
            if (ctaButton == null || (onAffiliatesButton = ctaButton.getOnAffiliatesButton()) == null || (action = onAffiliatesButton.getAction()) == null || (affiliatesInwardLinkAction = action.getAffiliatesInwardLinkAction()) == null || (listM79414a = affiliatesInwardLinkAction.m79414a()) == null) {
                return;
            }
            Iterator<T> it = listM79414a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesInwardLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                if (payload == null) {
                    payload = "";
                }
                C75879b.m237821l0(tracking, null, payload, 1, null);
            }
            return;
        }
        if (i14 != 2) {
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton2 = item.getCtaButton();
            if (ctaButton2 == null || (onAffiliatesButton3 = ctaButton2.getOnAffiliatesButton()) == null || (action3 = onAffiliatesButton3.getAction()) == null || (affiliatesInwardLinkAction3 = action3.getAffiliatesInwardLinkAction()) == null || (listM79414a3 = affiliatesInwardLinkAction3.m79414a()) == null) {
                return;
            }
            Iterator<T> it4 = listM79414a3.iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesInwardLinkAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                String payload2 = affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null;
                if (payload2 == null) {
                    payload2 = "";
                }
                C75879b.m237829n0(tracking, null, payload2, 1, null);
            }
            return;
        }
        AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton3 = item.getCtaButton();
        if (ctaButton3 == null || (onAffiliatesButton2 = ctaButton3.getOnAffiliatesButton()) == null || (action2 = onAffiliatesButton2.getAction()) == null || (affiliatesInwardLinkAction2 = action2.getAffiliatesInwardLinkAction()) == null || (listM79414a2 = affiliatesInwardLinkAction2.m79414a()) == null) {
            return;
        }
        Iterator<T> it5 = listM79414a2.iterator();
        while (it5.hasNext()) {
            AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent3 = ((AffiliatesInwardLinkAction.Analytic) it5.next()).getAffiliatesInteractionAnalyticEvent();
            String payload3 = affiliatesInteractionAnalyticEvent3 != null ? affiliatesInteractionAnalyticEvent3.getPayload() : null;
            if (payload3 == null) {
                payload3 = "";
            }
            C75879b.m237858v0(tracking, null, payload3, 1, null);
        }
    }

    /* renamed from: h */
    public static final void m218015h(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, @NotNull AffiliatesDialog affiliatesDialog, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull InterfaceC74590v tracking) {
        AffiliatesCloseActionFragment affiliatesCloseActionFragment;
        List<AffiliatesCloseActionFragment.Analytic> listM1923a;
        AffiliatesCloseActionFragment affiliatesCloseActionFragment2;
        List<AffiliatesCloseActionFragment.Analytic> listM1923a2;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog saveItineraryDialog;
        AffiliatesDialog affiliatesDialog2;
        AffiliatesDialog.CloseAction closeAction;
        AffiliatesCloseActionFragment affiliatesCloseActionFragment3;
        List<AffiliatesCloseActionFragment.Analytic> listM1923a3;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        EnumC48792ka type = affiliatesCuratedTripItineraryItemCardFragment != null ? affiliatesCuratedTripItineraryItemCardFragment.getType() : null;
        int i14 = type == null ? -1 : a.f279866a[type.ordinal()];
        if (i14 == 1) {
            AffiliatesDialog.CloseAction closeAction2 = affiliatesDialog.getCloseAction();
            if (closeAction2 == null || (affiliatesCloseActionFragment = closeAction2.getAffiliatesCloseActionFragment()) == null || (listM1923a = affiliatesCloseActionFragment.m1923a()) == null) {
                return;
            }
            Iterator<T> it = listM1923a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment = ((AffiliatesCloseActionFragment.Analytic) it.next()).getAffiliatesInteractionAnalyticEventFragment();
                String payload = affiliatesInteractionAnalyticEventFragment != null ? affiliatesInteractionAnalyticEventFragment.getPayload() : null;
                if (payload == null) {
                    payload = "";
                }
                C75879b.m237813j0(tracking, null, payload, 1, null);
            }
            return;
        }
        if (i14 == 2) {
            AffiliatesDialog.CloseAction closeAction3 = affiliatesDialog.getCloseAction();
            if (closeAction3 == null || (affiliatesCloseActionFragment2 = closeAction3.getAffiliatesCloseActionFragment()) == null || (listM1923a2 = affiliatesCloseActionFragment2.m1923a()) == null) {
                return;
            }
            Iterator<T> it4 = listM1923a2.iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment2 = ((AffiliatesCloseActionFragment.Analytic) it4.next()).getAffiliatesInteractionAnalyticEventFragment();
                String payload2 = affiliatesInteractionAnalyticEventFragment2 != null ? affiliatesInteractionAnalyticEventFragment2.getPayload() : null;
                if (payload2 == null) {
                    payload2 = "";
                }
                C75879b.m237852t0(tracking, null, payload2, 1, null);
            }
            return;
        }
        if (affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryDialog = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryDialog()) == null || (affiliatesDialog2 = saveItineraryDialog.getAffiliatesDialog()) == null || (closeAction = affiliatesDialog2.getCloseAction()) == null || (affiliatesCloseActionFragment3 = closeAction.getAffiliatesCloseActionFragment()) == null || (listM1923a3 = affiliatesCloseActionFragment3.m1923a()) == null) {
            return;
        }
        Iterator<T> it5 = listM1923a3.iterator();
        while (it5.hasNext()) {
            AffiliatesInteractionAnalyticEventFragment affiliatesInteractionAnalyticEventFragment3 = ((AffiliatesCloseActionFragment.Analytic) it5.next()).getAffiliatesInteractionAnalyticEventFragment();
            String payload3 = affiliatesInteractionAnalyticEventFragment3 != null ? affiliatesInteractionAnalyticEventFragment3.getPayload() : null;
            if (payload3 == null) {
                payload3 = "";
            }
            C75879b.m237743P(tracking, null, payload3, 1, null);
        }
    }

    /* renamed from: i */
    public static final void m218016i(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, @NotNull AffiliatesDialog affiliatesDialog, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull InterfaceC74590v tracking, @NotNull Context context) {
        String url;
        String url2;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog saveItineraryDialog;
        AffiliatesDialog affiliatesDialog2;
        AffiliatesDialog.PrimaryButton primaryButton;
        AffiliateButton affiliateButton;
        AffiliateButton.Action action;
        AffiliatesButtonAction affiliatesButtonAction;
        AffiliatesShareLinkAction affiliatesShareLinkAction;
        String url3;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog saveItineraryDialog2;
        AffiliatesDialog affiliatesDialog3;
        AffiliatesDialog.PrimaryButton primaryButton2;
        AffiliateButton affiliateButton2;
        AffiliateButton.Action action2;
        AffiliatesButtonAction affiliatesButtonAction2;
        AffiliatesShareLinkAction affiliatesShareLinkAction2;
        List<AffiliatesShareLinkAction.Analytic> listM118497a;
        Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(context, "context");
        EnumC48792ka type = affiliatesCuratedTripItineraryItemCardFragment != null ? affiliatesCuratedTripItineraryItemCardFragment.getType() : null;
        int i14 = type == null ? -1 : a.f279866a[type.ordinal()];
        if (i14 == 1) {
            AffiliatesShareLinkAction affiliatesShareLinkAction3 = affiliatesDialog.getPrimaryButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction3 != null) {
                Iterator<T> it = affiliatesShareLinkAction3.m118497a().iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShareLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                    if (payload == null) {
                        payload = "";
                    }
                    C75879b.m237813j0(tracking, null, payload, 1, null);
                }
            }
            AffiliatesShareLinkAction affiliatesShareLinkAction4 = affiliatesDialog.getPrimaryButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction4 == null || (url = affiliatesShareLinkAction4.getUrl()) == null) {
                return;
            }
            C70006w5.m218474B(url, context);
            return;
        }
        if (i14 == 2) {
            AffiliatesShareLinkAction affiliatesShareLinkAction5 = affiliatesDialog.getPrimaryButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction5 != null) {
                Iterator<T> it4 = affiliatesShareLinkAction5.m118497a().iterator();
                while (it4.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesShareLinkAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload2 = affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null;
                    if (payload2 == null) {
                        payload2 = "";
                    }
                    C75879b.m237852t0(tracking, null, payload2, 1, null);
                }
            }
            AffiliatesShareLinkAction affiliatesShareLinkAction6 = affiliatesDialog.getPrimaryButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction6 == null || (url2 = affiliatesShareLinkAction6.getUrl()) == null) {
                return;
            }
            C70006w5.m218474B(url2, context);
            return;
        }
        if (affiliatesCuratedTripSuccessResponseFragment != null && (saveItineraryDialog2 = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryDialog()) != null && (affiliatesDialog3 = saveItineraryDialog2.getAffiliatesDialog()) != null && (primaryButton2 = affiliatesDialog3.getPrimaryButton()) != null && (affiliateButton2 = primaryButton2.getAffiliateButton()) != null && (action2 = affiliateButton2.getAction()) != null && (affiliatesButtonAction2 = action2.getAffiliatesButtonAction()) != null && (affiliatesShareLinkAction2 = affiliatesButtonAction2.getAffiliatesShareLinkAction()) != null && (listM118497a = affiliatesShareLinkAction2.m118497a()) != null) {
            Iterator<T> it5 = listM118497a.iterator();
            while (it5.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent3 = ((AffiliatesShareLinkAction.Analytic) it5.next()).getAffiliatesInteractionAnalyticEvent();
                String payload3 = affiliatesInteractionAnalyticEvent3 != null ? affiliatesInteractionAnalyticEvent3.getPayload() : null;
                if (payload3 == null) {
                    payload3 = "";
                }
                C75879b.m237743P(tracking, null, payload3, 1, null);
            }
        }
        if (affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryDialog = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryDialog()) == null || (affiliatesDialog2 = saveItineraryDialog.getAffiliatesDialog()) == null || (primaryButton = affiliatesDialog2.getPrimaryButton()) == null || (affiliateButton = primaryButton.getAffiliateButton()) == null || (action = affiliateButton.getAction()) == null || (affiliatesButtonAction = action.getAffiliatesButtonAction()) == null || (affiliatesShareLinkAction = affiliatesButtonAction.getAffiliatesShareLinkAction()) == null || (url3 = affiliatesShareLinkAction.getUrl()) == null) {
            return;
        }
        C70006w5.m218474B(url3, context);
    }

    /* renamed from: j */
    public static final void m218017j(InterfaceC74590v interfaceC74590v, InterfaceC53449i1<SelectedItem> interfaceC53449i1, String str) {
        if (Intrinsics.m123810e(str, EnumC35430a.f135346g.getValue())) {
            m218010c(interfaceC74590v, interfaceC53449i1);
        } else if (Intrinsics.m123810e(str, EnumC35430a.f135354o.getValue())) {
            m218011d(interfaceC74590v, interfaceC53449i1);
        }
    }
}
