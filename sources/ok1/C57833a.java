package ok1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import ge.EgdsButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesCollectionItemRequestInput;
import md0.AffiliatesCreateCollectionRequestInput;
import md0.AffiliatesPropertyContextInput;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p378kc.AffiliateButton;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesCollectionItemLodgingInfo;
import p378kc.AffiliatesCreateCollectionWithItemAction;
import p378kc.AffiliatesCreateLinkAction;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesOpenMenuAction;
import p378kc.AffiliatesOpenToolboxAction;
import p378kc.AffiliatesPreviewCollectionAction;
import p378kc.AffiliatesPreviewCollectionSuccessResponse;
import p378kc.AffiliatesSelectVideoAction;
import p378kc.AffiliatesSetCollectionVisibilityAction;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesShowCollectionFormAction;
import p378kc.AffiliatesShowCollectionItemFormAction;
import p378kc.AffiliatesShowCollectionListForSaveAction;
import p378kc.AffiliatesShowCollectionVisibilityInterstitialAction;
import p378kc.AffiliatesShowConfirmationDialogAction;
import p378kc.AffiliatesShowInitiateAddOrRemoveCollectionItemAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffiliatesViewStatsAction;
import qc3.AbstractC62206h;

/* compiled from: Helper.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017*\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001d\u001a\u00020\u001c*\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001c*\u00020\u001f¢\u0006\u0004\b \u0010!\u001a\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0#*\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0#*\u00020&¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0#*\u00020)¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lkc/ol;", "Lfc/d2;", "m", "(Lkc/ol;)Lfc/d2;", "Lmd0/g9;", "Lkc/dn;", "l", "(Lmd0/g9;)Lkc/dn;", "Lkc/bd;", "d", "()Lkc/bd;", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lkc/hc;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lkc/hc;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/hc;", "Lkc/f;", "b", "()Lkc/f;", "Lkc/d3;", "Lma/w0;", "Lmd0/m8;", "k", "(Lkc/d3;)Lma/w0;", "Lkc/qh;", "Lkc/o2;", "j", "(Lkc/qh;)Lkc/o2;", "Lkc/ke;", "i", "(Lkc/ke;)Lkc/o2;", "Lkc/c3;", "", "g", "(Lkc/c3;)Ljava/util/List;", "Lkc/f$a;", PhoneLaunchActivity.TAG, "(Lkc/f$a;)Ljava/util/List;", "Lkc/oi$a;", "h", "(Lkc/oi$a;)Ljava/util/List;", "imageUrl", "Lqc3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lqc3/h;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ok1.a */
/* loaded from: classes18.dex */
public final class C57833a {
    @NotNull
    /* renamed from: a */
    public static final AbstractC62206h m180924a(String str) {
        return str != null ? new AbstractC62206h.Remote(str, false, null, false, 14, null) : new AbstractC62206h.Local(C18515R.drawable.image__missing__fill, false, 2, null);
    }

    @NotNull
    /* renamed from: b */
    public static final AffiliateButton m180925b() {
        return new AffiliateButton(new AffiliateButton.Action("Action", new AffiliatesButtonAction("AffiliatesButtonAction", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null)), new AffiliateButton.Button(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, new EgdsButton(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, null, false, new EgdsButton.Icon("Icon", new Icon("", "", uh1.MEDIUM, "close", null, null, null)), null, null)), null);
    }

    @NotNull
    /* renamed from: c */
    public static final AffiliatesErrorView m180926c() {
        return new AffiliatesErrorView("", new AffiliatesErrorView.Icon("Icon", new Icon("", "", null, "error", null, null, null)), C41062e.m123518e(new AffiliatesErrorView.Message("Message", new AffiliatesSpannableText(C41062e.m123518e(new AffiliatesSpannableText.InlineContent("InlineContent", null, null))))));
    }

    @NotNull
    /* renamed from: d */
    public static final AffiliatesFormError m180927d() {
        return new AffiliatesFormError(new AffiliatesFormError.ErrorMessage("ErrorMessage", new AffiliatesSpannableText(C41062e.m123518e(new AffiliatesSpannableText.InlineContent("InlineContent", null, null)))), C41063f.m123527n());
    }

    @NotNull
    /* renamed from: e */
    public static final AffiliatesErrorView m180928e(@NotNull String heading, @NotNull String message) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        return new AffiliatesErrorView(heading, new AffiliatesErrorView.Icon("Icon", new Icon("", "", null, "error", null, null, null)), C41062e.m123518e(new AffiliatesErrorView.Message("Message", new AffiliatesSpannableText(C41062e.m123518e(new AffiliatesSpannableText.InlineContent("InlineContent", new AffiliatesText(message), null))))));
    }

    @NotNull
    /* renamed from: f */
    public static final List<AffiliatesAnalyticEvent> m180929f(@NotNull AffiliateButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        ArrayList arrayList = new ArrayList();
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = action.getAffiliatesButtonAction().getAffiliatesShowCollectionFormAction();
        if (affiliatesShowCollectionFormAction != null) {
            List<AffiliatesShowCollectionFormAction.Analytic> listM120022a = affiliatesShowCollectionFormAction.m120022a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM120022a, 10));
            Iterator<T> it = listM120022a.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((AffiliatesShowCollectionFormAction.Analytic) it.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesOpenMenuAction affiliatesOpenMenuAction = action.getAffiliatesButtonAction().getAffiliatesOpenMenuAction();
        if (affiliatesOpenMenuAction != null) {
            List<AffiliatesOpenMenuAction.Analytic> listM120318a = affiliatesOpenMenuAction.m120318a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM120318a, 10));
            Iterator<T> it4 = listM120318a.iterator();
            while (it4.hasNext()) {
                arrayList3.add(Boolean.valueOf(arrayList.add(((AffiliatesOpenMenuAction.Analytic) it4.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShareLinkAction affiliatesShareLinkAction = action.getAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction != null) {
            List<AffiliatesShareLinkAction.Analytic> listM118497a = affiliatesShareLinkAction.m118497a();
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM118497a, 10));
            Iterator<T> it5 = listM118497a.iterator();
            while (it5.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShareLinkAction.Analytic) it5.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList4.add(affiliatesInteractionAnalyticEvent != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent))) : null);
            }
        }
        AffiliatesShowInitiateAddOrRemoveCollectionItemAction affiliatesShowInitiateAddOrRemoveCollectionItemAction = action.getAffiliatesButtonAction().getAffiliatesShowInitiateAddOrRemoveCollectionItemAction();
        if (affiliatesShowInitiateAddOrRemoveCollectionItemAction != null) {
            List<AffiliatesShowInitiateAddOrRemoveCollectionItemAction.Analytic> listM117240a = affiliatesShowInitiateAddOrRemoveCollectionItemAction.m117240a();
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM117240a, 10));
            Iterator<T> it6 = listM117240a.iterator();
            while (it6.hasNext()) {
                arrayList5.add(Boolean.valueOf(arrayList.add(((AffiliatesShowInitiateAddOrRemoveCollectionItemAction.Analytic) it6.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShareLinkAction affiliatesShareLinkAction2 = action.getAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction2 != null) {
            List<AffiliatesShareLinkAction.Analytic> listM118497a2 = affiliatesShareLinkAction2.m118497a();
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM118497a2, 10));
            Iterator<T> it7 = listM118497a2.iterator();
            while (it7.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesShareLinkAction.Analytic) it7.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList6.add(affiliatesInteractionAnalyticEvent2 != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent2))) : null);
            }
        }
        AffiliatesCloseAction affiliatesCloseAction = action.getAffiliatesButtonAction().getAffiliatesCloseAction();
        if (affiliatesCloseAction != null) {
            List<AffiliatesCloseAction.Analytic> listM117176a = affiliatesCloseAction.m117176a();
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(listM117176a, 10));
            Iterator<T> it8 = listM117176a.iterator();
            while (it8.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent3 = ((AffiliatesCloseAction.Analytic) it8.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList7.add(affiliatesInteractionAnalyticEvent3 != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent3))) : null);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final List<AffiliatesAnalyticEvent> m180930g(@NotNull AffiliatesButton affiliatesButton) {
        Intrinsics.checkNotNullParameter(affiliatesButton, "<this>");
        ArrayList arrayList = new ArrayList();
        AffiliatesOpenToolboxAction affiliatesOpenToolboxAction = affiliatesButton.getAction().getAffiliatesButtonAction().getAffiliatesOpenToolboxAction();
        if (affiliatesOpenToolboxAction != null) {
            List<AffiliatesOpenToolboxAction.Analytic> listM117973a = affiliatesOpenToolboxAction.m117973a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM117973a, 10));
            Iterator<T> it = listM117973a.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((AffiliatesOpenToolboxAction.Analytic) it.next()).getAffiliatesAnalyticEvent())));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static final List<AffiliatesAnalyticEvent> m180931h(@NotNull AffiliatesMenu.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        ArrayList arrayList = new ArrayList();
        AffiliatesPreviewCollectionAction affiliatesPreviewCollectionAction = action.getAffiliatesMenuItemAction().getAffiliatesPreviewCollectionAction();
        if (affiliatesPreviewCollectionAction != null) {
            List<AffiliatesPreviewCollectionAction.Analytic> listM117852a = affiliatesPreviewCollectionAction.m117852a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM117852a, 10));
            Iterator<T> it = listM117852a.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((AffiliatesPreviewCollectionAction.Analytic) it.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction = action.getAffiliatesMenuItemAction().getAffiliatesSetCollectionVisibilityAction();
        if (affiliatesSetCollectionVisibilityAction != null) {
            List<AffiliatesSetCollectionVisibilityAction.Analytic> listM118168a = affiliatesSetCollectionVisibilityAction.m118168a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM118168a, 10));
            Iterator<T> it4 = listM118168a.iterator();
            while (it4.hasNext()) {
                arrayList3.add(Boolean.valueOf(arrayList.add(((AffiliatesSetCollectionVisibilityAction.Analytic) it4.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionFormAction();
        if (affiliatesShowCollectionFormAction != null) {
            List<AffiliatesShowCollectionFormAction.Analytic> listM120022a = affiliatesShowCollectionFormAction.m120022a();
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM120022a, 10));
            Iterator<T> it5 = listM120022a.iterator();
            while (it5.hasNext()) {
                arrayList4.add(Boolean.valueOf(arrayList.add(((AffiliatesShowCollectionFormAction.Analytic) it5.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction = action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionItemFormAction();
        if (affiliatesShowCollectionItemFormAction != null) {
            List<AffiliatesShowCollectionItemFormAction.Analytic> listM116996a = affiliatesShowCollectionItemFormAction.m116996a();
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM116996a, 10));
            Iterator<T> it6 = listM116996a.iterator();
            while (it6.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShowCollectionItemFormAction.Analytic) it6.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList5.add(affiliatesInteractionAnalyticEvent != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent))) : null);
            }
        }
        AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction = action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionListForSaveAction();
        if (affiliatesShowCollectionListForSaveAction != null) {
            List<AffiliatesShowCollectionListForSaveAction.Analytic> listM117371a = affiliatesShowCollectionListForSaveAction.m117371a();
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM117371a, 10));
            Iterator<T> it7 = listM117371a.iterator();
            while (it7.hasNext()) {
                arrayList6.add(Boolean.valueOf(arrayList.add(((AffiliatesShowCollectionListForSaveAction.Analytic) it7.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogAction = action.getAffiliatesMenuItemAction().getAffiliatesShowConfirmationDialogAction();
        if (affiliatesShowConfirmationDialogAction != null) {
            List<AffiliatesShowConfirmationDialogAction.Analytic> listM118263a = affiliatesShowConfirmationDialogAction.m118263a();
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(listM118263a, 10));
            Iterator<T> it8 = listM118263a.iterator();
            while (it8.hasNext()) {
                arrayList7.add(Boolean.valueOf(arrayList.add(((AffiliatesShowConfirmationDialogAction.Analytic) it8.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialAction = action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionVisibilityInterstitialAction();
        if (affiliatesShowCollectionVisibilityInterstitialAction != null) {
            List<AffiliatesShowCollectionVisibilityInterstitialAction.Analytic> listM117859a = affiliatesShowCollectionVisibilityInterstitialAction.m117859a();
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(listM117859a, 10));
            Iterator<T> it9 = listM117859a.iterator();
            while (it9.hasNext()) {
                arrayList8.add(Boolean.valueOf(arrayList.add(((AffiliatesShowCollectionVisibilityInterstitialAction.Analytic) it9.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesCreateLinkAction affiliatesCreateLinkAction = action.getAffiliatesMenuItemAction().getAffiliatesCreateLinkAction();
        if (affiliatesCreateLinkAction != null) {
            List<AffiliatesCreateLinkAction.Analytic> listM117438a = affiliatesCreateLinkAction.m117438a();
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(listM117438a, 10));
            Iterator<T> it10 = listM117438a.iterator();
            while (it10.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesCreateLinkAction.Analytic) it10.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList9.add(affiliatesInteractionAnalyticEvent2 != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent2))) : null);
            }
        }
        AffiliatesViewStatsAction affiliatesViewStatsAction = action.getAffiliatesMenuItemAction().getAffiliatesViewStatsAction();
        if (affiliatesViewStatsAction != null) {
            List<AffiliatesViewStatsAction.Analytic> listM117760a = affiliatesViewStatsAction.m117760a();
            ArrayList arrayList10 = new ArrayList(C41064g.m123540y(listM117760a, 10));
            Iterator<T> it11 = listM117760a.iterator();
            while (it11.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent3 = ((AffiliatesViewStatsAction.Analytic) it11.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList10.add(affiliatesInteractionAnalyticEvent3 != null ? Boolean.valueOf(arrayList.add(m180933j(affiliatesInteractionAnalyticEvent3))) : null);
            }
        }
        AffiliatesSelectVideoAction affiliatesSelectVideoAction = action.getAffiliatesMenuItemAction().getAffiliatesSelectVideoAction();
        if (affiliatesSelectVideoAction != null) {
            List<AffiliatesSelectVideoAction.Analytic> listM117737a = affiliatesSelectVideoAction.m117737a();
            ArrayList arrayList11 = new ArrayList(C41064g.m123540y(listM117737a, 10));
            Iterator<T> it12 = listM117737a.iterator();
            while (it12.hasNext()) {
                arrayList11.add(Boolean.valueOf(arrayList.add(((AffiliatesSelectVideoAction.Analytic) it12.next()).getAffiliatesAnalyticEvent())));
            }
        }
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction2 = action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionFormAction();
        if (affiliatesShowCollectionFormAction2 != null) {
            List<AffiliatesShowCollectionFormAction.Analytic> listM120022a2 = affiliatesShowCollectionFormAction2.m120022a();
            ArrayList arrayList12 = new ArrayList(C41064g.m123540y(listM120022a2, 10));
            Iterator<T> it13 = listM120022a2.iterator();
            while (it13.hasNext()) {
                arrayList12.add(Boolean.valueOf(arrayList.add(((AffiliatesShowCollectionFormAction.Analytic) it13.next()).getAffiliatesAnalyticEvent())));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: i */
    public static final AffiliatesAnalyticEvent m180932i(@NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "<this>");
        return new AffiliatesAnalyticEvent("AffiliatesAnalyticEvent", affiliatesImpressionAnalyticEvent.getEventVersion(), affiliatesImpressionAnalyticEvent.getEventName(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    @NotNull
    /* renamed from: j */
    public static final AffiliatesAnalyticEvent m180933j(@NotNull AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(affiliatesInteractionAnalyticEvent, "<this>");
        return new AffiliatesAnalyticEvent("AffiliatesAnalyticEvent", affiliatesInteractionAnalyticEvent.getEventVersion(), affiliatesInteractionAnalyticEvent.getEventName(), affiliatesInteractionAnalyticEvent.getPayload());
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC46506w0<AffiliatesCollectionItemRequestInput> m180934k(@NotNull AffiliatesButtonAction affiliatesButtonAction) {
        Intrinsics.checkNotNullParameter(affiliatesButtonAction, "<this>");
        AffiliatesCreateCollectionWithItemAction affiliatesCreateCollectionWithItemAction = affiliatesButtonAction.getAffiliatesCreateCollectionWithItemAction();
        if (affiliatesCreateCollectionWithItemAction == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(affiliatesCreateCollectionWithItemAction.getItemDescription());
        String itemName = affiliatesCreateCollectionWithItemAction.getItemName();
        AffiliatesCollectionItemLodgingInfo affiliatesCollectionItemLodgingInfo = affiliatesCreateCollectionWithItemAction.getProductInfo().getAffiliatesCollectionItemLodgingInfo();
        return companion.m146518b(new AffiliatesCollectionItemRequestInput(presentM146518b, itemName, companion.m146518b(new AffiliatesPropertyContextInput(companion.m146519c(affiliatesCollectionItemLodgingInfo != null ? affiliatesCollectionItemLodgingInfo.getEgPropertyId() : null), null, 2, null)), null, 8, null));
    }

    @NotNull
    /* renamed from: l */
    public static final AffiliatesShowCollectionListForSaveAction m180935l(@NotNull AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
        AbstractC46506w0<AffiliatesPropertyContextInput> abstractC46506w0M153725c;
        AffiliatesPropertyContextInput affiliatesPropertyContextInputM146515a;
        AbstractC46506w0<String> abstractC46506w0M163341a;
        AbstractC46506w0<String> abstractC46506w0M153723a;
        Intrinsics.checkNotNullParameter(affiliatesCreateCollectionRequestInput, "<this>");
        AffiliatesCollectionItemRequestInput affiliatesCollectionItemRequestInputM146515a = affiliatesCreateCollectionRequestInput.m150402b().m146515a();
        String strM146515a = null;
        String strM146515a2 = (affiliatesCollectionItemRequestInputM146515a == null || (abstractC46506w0M153723a = affiliatesCollectionItemRequestInputM146515a.m153723a()) == null) ? null : abstractC46506w0M153723a.m146515a();
        if (strM146515a2 == null) {
            strM146515a2 = "";
        }
        AffiliatesCollectionItemRequestInput affiliatesCollectionItemRequestInputM146515a2 = affiliatesCreateCollectionRequestInput.m150402b().m146515a();
        String name = affiliatesCollectionItemRequestInputM146515a2 != null ? affiliatesCollectionItemRequestInputM146515a2.getName() : null;
        if (name == null) {
            name = "";
        }
        AffiliatesCollectionItemRequestInput affiliatesCollectionItemRequestInputM146515a3 = affiliatesCreateCollectionRequestInput.m150402b().m146515a();
        if (affiliatesCollectionItemRequestInputM146515a3 != null && (abstractC46506w0M153725c = affiliatesCollectionItemRequestInputM146515a3.m153725c()) != null && (affiliatesPropertyContextInputM146515a = abstractC46506w0M153725c.m146515a()) != null && (abstractC46506w0M163341a = affiliatesPropertyContextInputM146515a.m163341a()) != null) {
            strM146515a = abstractC46506w0M163341a.m146515a();
        }
        return new AffiliatesShowCollectionListForSaveAction("AffiliatesShowCollectionListForSaveAction", strM146515a2, name, new AffiliatesShowCollectionListForSaveAction.ProductInfo("ProductInfo", new AffiliatesCollectionItemLodgingInfo("AffiliatesCollectionItemLodgingInfo", strM146515a != null ? strM146515a : "")), C41063f.m123527n());
    }

    @NotNull
    /* renamed from: m */
    public static final AffiliatesTravelerCollectionDetailsSuccessResponseFragment m180936m(@NotNull AffiliatesPreviewCollectionSuccessResponse affiliatesPreviewCollectionSuccessResponse) {
        Intrinsics.checkNotNullParameter(affiliatesPreviewCollectionSuccessResponse, "<this>");
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails = new AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails(affiliatesPreviewCollectionSuccessResponse.getShopDetails().get__typename(), affiliatesPreviewCollectionSuccessResponse.getShopDetails().getAffiliatesCreatorShopFragment());
        List<AffiliatesPreviewCollectionSuccessResponse.ImpressionAnalytic> listM118792d = affiliatesPreviewCollectionSuccessResponse.m118792d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM118792d, 10));
        for (AffiliatesPreviewCollectionSuccessResponse.ImpressionAnalytic impressionAnalytic : listM118792d) {
            String str = impressionAnalytic.get__typename();
            AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = impressionAnalytic.getAffiliatesImpressionAnalyticEvent();
            Intrinsics.m123812g(affiliatesImpressionAnalyticEvent);
            arrayList.add(new AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ImpressionAnalytic(str, affiliatesImpressionAnalyticEvent));
        }
        return new AffiliatesTravelerCollectionDetailsSuccessResponseFragment(shopDetails, new AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails(affiliatesPreviewCollectionSuccessResponse.getCollectionDetails().get__typename(), affiliatesPreviewCollectionSuccessResponse.getCollectionDetails().getAffiliatesTravelerCollectionFragment()), new AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CloseAction(affiliatesPreviewCollectionSuccessResponse.getCloseAction().get__typename(), affiliatesPreviewCollectionSuccessResponse.getCloseAction().getAffiliatesCloseAction()), arrayList, new AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader(affiliatesPreviewCollectionSuccessResponse.getCollectionHeader().get__typename(), affiliatesPreviewCollectionSuccessResponse.getCollectionHeader().getAffiliatesTravelerCommonHeader()), null);
    }
}
