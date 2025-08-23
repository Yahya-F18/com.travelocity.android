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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesMenuItemActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/wi;", "Lma/a;", "Lkc/vi;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/vi;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/vi;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.wi */
/* loaded from: classes12.dex */
public final class C39963wi implements InterfaceC46460a<AffiliatesMenuItemAction> {

    /* renamed from: a */
    @NotNull
    public static final C39963wi f155340a = new C39963wi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f155342c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesMenuItemAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AffiliatesPinCollectionItemToTopAction affiliatesPinCollectionItemToTopActionFromJson;
        AffiliatesPreviewCollectionAction affiliatesPreviewCollectionActionFromJson;
        AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityActionFromJson;
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormActionFromJson;
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormActionFromJson;
        AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialActionFromJson;
        AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogActionFromJson;
        AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveActionFromJson;
        AffiliatesCreateLinkAction affiliatesCreateLinkActionFromJson;
        AffiliatesViewStatsAction affiliatesViewStatsActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesSelectVideoAction affiliatesSelectVideoActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesPinCollectionItemToTopAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesPinCollectionItemToTopActionFromJson = C39339fl.f152574a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesPinCollectionItemToTopActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesPreviewCollectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesPreviewCollectionActionFromJson = C39449il.f153057a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesPreviewCollectionActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSetCollectionVisibilityAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSetCollectionVisibilityActionFromJson = C39523km.f153405a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesSetCollectionVisibilityActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionFormActionFromJson = C40041ym.f155727a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionFormActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionItemFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionItemFormActionFromJson = C39195bn.f151986a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionItemFormActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionVisibilityInterstitialAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionVisibilityInterstitialActionFromJson = C39451in.f153063a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionVisibilityInterstitialActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowConfirmationDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowConfirmationDialogActionFromJson = C39561ln.f153558a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowConfirmationDialogActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCollectionListForSaveAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowCollectionListForSaveActionFromJson = C39304en.f152438a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesShowCollectionListForSaveActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCreateLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCreateLinkActionFromJson = C39327f9.f152526a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCreateLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesViewStatsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesViewStatsActionFromJson = C39425hx.f152960a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesViewStatsActionFromJson = null;
        }
        AffiliatesPinCollectionItemToTopAction affiliatesPinCollectionItemToTopAction = affiliatesPinCollectionItemToTopActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSelectVideoAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSelectVideoActionFromJson = C39414hm.f152913a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliatesMenuItemAction(strFromJson, affiliatesPinCollectionItemToTopAction, affiliatesPreviewCollectionActionFromJson, affiliatesSetCollectionVisibilityActionFromJson, affiliatesShowCollectionFormActionFromJson, affiliatesShowCollectionItemFormActionFromJson, affiliatesShowCollectionVisibilityInterstitialActionFromJson, affiliatesShowConfirmationDialogActionFromJson, affiliatesShowCollectionListForSaveActionFromJson, affiliatesCreateLinkActionFromJson, affiliatesViewStatsActionFromJson, affiliatesSelectVideoActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesMenuItemAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getAffiliatesPinCollectionItemToTopAction() != null) {
            C39339fl.f152574a.toJson(writer, customScalarAdapters, value.getAffiliatesPinCollectionItemToTopAction());
        }
        if (value.getAffiliatesPreviewCollectionAction() != null) {
            C39449il.f153057a.toJson(writer, customScalarAdapters, value.getAffiliatesPreviewCollectionAction());
        }
        if (value.getAffiliatesSetCollectionVisibilityAction() != null) {
            C39523km.f153405a.toJson(writer, customScalarAdapters, value.getAffiliatesSetCollectionVisibilityAction());
        }
        if (value.getAffiliatesShowCollectionFormAction() != null) {
            C40041ym.f155727a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionFormAction());
        }
        if (value.getAffiliatesShowCollectionItemFormAction() != null) {
            C39195bn.f151986a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionItemFormAction());
        }
        if (value.getAffiliatesShowCollectionVisibilityInterstitialAction() != null) {
            C39451in.f153063a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionVisibilityInterstitialAction());
        }
        if (value.getAffiliatesShowConfirmationDialogAction() != null) {
            C39561ln.f153558a.toJson(writer, customScalarAdapters, value.getAffiliatesShowConfirmationDialogAction());
        }
        if (value.getAffiliatesShowCollectionListForSaveAction() != null) {
            C39304en.f152438a.toJson(writer, customScalarAdapters, value.getAffiliatesShowCollectionListForSaveAction());
        }
        if (value.getAffiliatesCreateLinkAction() != null) {
            C39327f9.f152526a.toJson(writer, customScalarAdapters, value.getAffiliatesCreateLinkAction());
        }
        if (value.getAffiliatesViewStatsAction() != null) {
            C39425hx.f152960a.toJson(writer, customScalarAdapters, value.getAffiliatesViewStatsAction());
        }
        if (value.getAffiliatesSelectVideoAction() != null) {
            C39414hm.f152913a.toJson(writer, customScalarAdapters, value.getAffiliatesSelectVideoAction());
        }
    }
}
