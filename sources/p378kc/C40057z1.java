package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesActionButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesActionButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/z1;", "Lma/a;", "Lkc/y1$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/y1$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/y1$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.z1 */
/* loaded from: classes12.dex */
public final class C40057z1 implements InterfaceC46460a<AffiliatesActionButton.Action> {

    /* renamed from: a */
    @NotNull
    public static final C40057z1 f155828a = new C40057z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f155830c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesActionButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AffiliatesStatsBackAction affiliatesStatsBackActionFromJson;
        AffiliatesStatsCancelAction affiliatesStatsCancelActionFromJson;
        AffiliatesCloseAction affiliatesCloseActionFromJson;
        AffiliatesCloseToolbarAction affiliatesCloseToolbarActionM117644a;
        AffiliatesCopyLinkAction affiliatesCopyLinkActionM119406a;
        AffiliatesCreateLinkAction affiliatesCreateLinkActionFromJson;
        AffiliatesCreateTagSaveAction affiliatesCreateTagSaveActionFromJson;
        AffiliatesDeleteAction affiliatesDeleteActionFromJson;
        AffiliatesDownloadImageAction affiliatesDownloadImageActionFromJson;
        AffiliatesLinkAccountAction affiliatesLinkAccountActionM119426a;
        AffiliatesNavigateAction affiliatesNavigateActionFromJson;
        AffiliatesOpenMenuAction affiliatesOpenMenuActionFromJson;
        AffiliatesOpenCloseToolbarDialogAction affiliatesOpenCloseToolbarDialogActionFromJson;
        AffiliatesOpenPartnerDetailsAction affiliatesOpenPartnerDetailsActionFromJson;
        AffiliatesOpenToolboxAction affiliatesOpenToolboxActionFromJson;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkActionFromJson;
        AffiliatesSaveAction affiliatesSaveActionFromJson;
        AffiliatesShareLinkAction affiliatesShareLinkActionFromJson;
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormActionFromJson;
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormActionFromJson;
        AffiliatesShowDownloadImagesGalleryFormAction affiliatesShowDownloadImagesGalleryFormActionFromJson;
        AffiliatesShowHighlightedReviewsInfoAction affiliatesShowHighlightedReviewsInfoActionFromJson;
        AffiliatesSignInFirstAction affiliatesSignInFirstActionFromJson;
        AffiliatesVanityLinkSaveAction affiliatesVanityLinkSaveActionM119564a;
        AffiliatesViewStatsAction affiliatesViewStatsActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesBackAction affiliatesBackActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesBackAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesStatsBackActionFromJson = C39637np.f153907a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesStatsBackActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCancelAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesStatsCancelActionFromJson = C39748qp.f154383a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesStatsCancelActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCloseAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCloseActionFromJson = C39249d4.f152237a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCloseActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCloseToolbarAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCloseToolbarActionM117644a = C39359g4.f152653a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCloseToolbarActionM117644a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCopyLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCopyLinkActionM119406a = C39841t7.f154799a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCopyLinkActionM119406a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCreateLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCreateLinkActionFromJson = C39327f9.f152526a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCreateLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCreateTagSaveAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCreateTagSaveActionFromJson = C39843t9.f154805a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCreateTagSaveActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesDeleteAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesDeleteActionFromJson = C39255da.f152262a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesDeleteActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesDownloadImageAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesDownloadImageActionFromJson = C40066za.f155858a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesDownloadImageActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesLinkAccountAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesLinkAccountActionM119426a = C39851th.f154829a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesLinkAccountActionM119426a = null;
        }
        AffiliatesStatsBackAction affiliatesStatsBackAction = affiliatesStatsBackActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesNavigateAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesNavigateActionFromJson = C39374gj.f152752a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesNavigateActionFromJson = null;
        }
        AffiliatesStatsCancelAction affiliatesStatsCancelAction = affiliatesStatsCancelActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenMenuAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenMenuActionFromJson = C39155ak.f151836a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenMenuActionFromJson = null;
        }
        AffiliatesOpenMenuAction affiliatesOpenMenuAction = affiliatesOpenMenuActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenCloseToolbarDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenCloseToolbarDialogActionFromJson = C39779rj.f154518a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenCloseToolbarDialogActionFromJson = null;
        }
        AffiliatesOpenCloseToolbarDialogAction affiliatesOpenCloseToolbarDialogAction = affiliatesOpenCloseToolbarDialogActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenPartnerDetailsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenPartnerDetailsActionFromJson = C39375gk.f152755a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenPartnerDetailsActionFromJson = null;
        }
        AffiliatesOpenPartnerDetailsAction affiliatesOpenPartnerDetailsAction = affiliatesOpenPartnerDetailsActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenToolboxAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenToolboxActionFromJson = C39484jk.f153273a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenToolboxActionFromJson = null;
        }
        AffiliatesOpenToolboxAction affiliatesOpenToolboxAction = affiliatesOpenToolboxActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOutwardLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOutwardLinkActionFromJson = C39595mk.f153699a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOutwardLinkActionFromJson = null;
        }
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = affiliatesOutwardLinkActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSaveAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSaveActionFromJson = C39303em.f152435a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesSaveActionFromJson = null;
        }
        AffiliatesSaveAction affiliatesSaveAction = affiliatesSaveActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShareLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShareLinkActionFromJson = C39634nm.f153888a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShareLinkActionFromJson = null;
        }
        AffiliatesShareLinkAction affiliatesShareLinkAction = affiliatesShareLinkActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionFormActionFromJson = C40041ym.f155727a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionFormActionFromJson = null;
        }
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = affiliatesShowCollectionFormActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionItemFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionItemFormActionFromJson = C39195bn.f151986a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionItemFormActionFromJson = null;
        }
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction = affiliatesShowCollectionItemFormActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowDownloadImagesGalleryFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowDownloadImagesGalleryFormActionFromJson = C40005xn.f155546a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowDownloadImagesGalleryFormActionFromJson = null;
        }
        AffiliatesShowDownloadImagesGalleryFormAction affiliatesShowDownloadImagesGalleryFormAction = affiliatesShowDownloadImagesGalleryFormActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowHighlightedReviewsInfoAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowHighlightedReviewsInfoActionFromJson = C39159ao.f151850a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowHighlightedReviewsInfoActionFromJson = null;
        }
        AffiliatesShowHighlightedReviewsInfoAction affiliatesShowHighlightedReviewsInfoAction = affiliatesShowHighlightedReviewsInfoActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSignInFirstAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSignInFirstActionFromJson = C39562lo.f153561a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesSignInFirstActionFromJson = null;
        }
        AffiliatesSignInFirstAction affiliatesSignInFirstAction = affiliatesSignInFirstActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesVanityLinkSaveAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesVanityLinkSaveActionM119564a = C39901uu.f155007a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesVanityLinkSaveActionM119564a = null;
        }
        AffiliatesVanityLinkSaveAction affiliatesVanityLinkSaveAction = affiliatesVanityLinkSaveActionM119564a;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesViewStatsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesViewStatsActionFromJson = C39425hx.f152960a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesViewStatsActionFromJson = null;
        }
        AffiliatesViewStatsAction affiliatesViewStatsAction = affiliatesViewStatsActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesBackAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesBackActionFromJson = C39984x2.f155428a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliatesActionButton.Action(strFromJson, affiliatesStatsBackAction, affiliatesStatsCancelAction, affiliatesCloseActionFromJson, affiliatesCloseToolbarActionM117644a, affiliatesCopyLinkActionM119406a, affiliatesCreateLinkActionFromJson, affiliatesCreateTagSaveActionFromJson, affiliatesDeleteActionFromJson, affiliatesDownloadImageActionFromJson, affiliatesLinkAccountActionM119426a, affiliatesNavigateActionFromJson, affiliatesOpenMenuAction, affiliatesOpenCloseToolbarDialogAction, affiliatesOpenPartnerDetailsAction, affiliatesOpenToolboxAction, affiliatesOutwardLinkAction, affiliatesSaveAction, affiliatesShareLinkAction, affiliatesShowCollectionFormAction, affiliatesShowCollectionItemFormAction, affiliatesShowDownloadImagesGalleryFormAction, affiliatesShowHighlightedReviewsInfoAction, affiliatesSignInFirstAction, affiliatesVanityLinkSaveAction, affiliatesViewStatsAction, affiliatesBackActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesActionButton.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getAffiliatesStatsBackAction() != null) {
            C39637np.f153907a.toJson(writer, customScalarAdapters, value.getAffiliatesStatsBackAction());
        }
        if (value.getAffiliatesStatsCancelAction() != null) {
            C39748qp.f154383a.toJson(writer, customScalarAdapters, value.getAffiliatesStatsCancelAction());
        }
        if (value.getAffiliatesCloseAction() != null) {
            C39249d4.f152237a.toJson(writer, customScalarAdapters, value.getAffiliatesCloseAction());
        }
        if (value.getAffiliatesCloseToolbarAction() != null) {
            C39359g4.f152653a.toJson(writer, customScalarAdapters, value.getAffiliatesCloseToolbarAction());
        }
        if (value.getAffiliatesCopyLinkAction() != null) {
            C39841t7.f154799a.toJson(writer, customScalarAdapters, value.getAffiliatesCopyLinkAction());
        }
        if (value.getAffiliatesCreateLinkAction() != null) {
            C39327f9.f152526a.toJson(writer, customScalarAdapters, value.getAffiliatesCreateLinkAction());
        }
        if (value.getAffiliatesCreateTagSaveAction() != null) {
            C39843t9.f154805a.toJson(writer, customScalarAdapters, value.getAffiliatesCreateTagSaveAction());
        }
        if (value.getAffiliatesDeleteAction() != null) {
            C39255da.f152262a.toJson(writer, customScalarAdapters, value.getAffiliatesDeleteAction());
        }
        if (value.getAffiliatesDownloadImageAction() != null) {
            C40066za.f155858a.toJson(writer, customScalarAdapters, value.getAffiliatesDownloadImageAction());
        }
        if (value.getAffiliatesLinkAccountAction() != null) {
            C39851th.f154829a.toJson(writer, customScalarAdapters, value.getAffiliatesLinkAccountAction());
        }
        if (value.getAffiliatesNavigateAction() != null) {
            C39374gj.f152752a.toJson(writer, customScalarAdapters, value.getAffiliatesNavigateAction());
        }
        if (value.getAffiliatesOpenMenuAction() != null) {
            C39155ak.f151836a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenMenuAction());
        }
        if (value.getAffiliatesOpenCloseToolbarDialogAction() != null) {
            C39779rj.f154518a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenCloseToolbarDialogAction());
        }
        if (value.getAffiliatesOpenPartnerDetailsAction() != null) {
            C39375gk.f152755a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenPartnerDetailsAction());
        }
        if (value.getAffiliatesOpenToolboxAction() != null) {
            C39484jk.f153273a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenToolboxAction());
        }
        if (value.getAffiliatesOutwardLinkAction() != null) {
            C39595mk.f153699a.toJson(writer, customScalarAdapters, value.getAffiliatesOutwardLinkAction());
        }
        if (value.getAffiliatesSaveAction() != null) {
            C39303em.f152435a.toJson(writer, customScalarAdapters, value.getAffiliatesSaveAction());
        }
        if (value.getAffiliatesShareLinkAction() != null) {
            C39634nm.f153888a.toJson(writer, customScalarAdapters, value.getAffiliatesShareLinkAction());
        }
        if (value.getAffiliatesShowCollectionFormAction() != null) {
            C40041ym.f155727a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionFormAction());
        }
        if (value.getAffiliatesShowCollectionItemFormAction() != null) {
            C39195bn.f151986a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionItemFormAction());
        }
        if (value.getAffiliatesShowDownloadImagesGalleryFormAction() != null) {
            C40005xn.f155546a.toJson(writer, customScalarAdapters, value.getAffiliatesShowDownloadImagesGalleryFormAction());
        }
        if (value.getAffiliatesShowHighlightedReviewsInfoAction() != null) {
            C39159ao.f151850a.toJson(writer, customScalarAdapters, value.getAffiliatesShowHighlightedReviewsInfoAction());
        }
        if (value.getAffiliatesSignInFirstAction() != null) {
            C39562lo.f153561a.toJson(writer, customScalarAdapters, value.getAffiliatesSignInFirstAction());
        }
        if (value.getAffiliatesVanityLinkSaveAction() != null) {
            C39901uu.f155007a.toJson(writer, customScalarAdapters, value.getAffiliatesVanityLinkSaveAction());
        }
        if (value.getAffiliatesViewStatsAction() != null) {
            C39425hx.f152960a.toJson(writer, customScalarAdapters, value.getAffiliatesViewStatsAction());
        }
        if (value.getAffiliatesBackAction() != null) {
            C39984x2.f155428a.toJson(writer, customScalarAdapters, value.getAffiliatesBackAction());
        }
    }
}
