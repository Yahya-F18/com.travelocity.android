package s30;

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

/* compiled from: TripsComposableElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/h5;", "Lma/a;", "Ls30/g5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/g5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/g5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.h5 */
/* loaded from: classes16.dex */
public final class C67373h5 implements InterfaceC46460a<TripsComposableElement> {

    /* renamed from: a */
    @NotNull
    public static final C67373h5 f269620a = new C67373h5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsComposableElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsCarouselContainer tripsCarouselContainerFromJson;
        TripsContentCard tripsContentCardM212192a;
        TripsFittedImageCard tripsFittedImageCardM210971a;
        TripsFlightPathMapCard tripsFlightPathMapCardM212202a;
        TripsFullBleedImageCard tripsFullBleedImageCardM212379a;
        TripsIllustrationCard tripsIllustrationCardM211970a;
        TripsImageTopCard tripsImageTopCardM211283a;
        TripsMapCard tripsMapCardM210979a;
        TripsPricePresentation tripsPricePresentationM210784a;
        TripsButton tripsButtonFromJson;
        TripsSlimCard tripsSlimCardFromJson;
        TripsCarouselContainer tripsCarouselContainer;
        TripsValidatedInput tripsValidatedInputM211307a;
        TripsContentCard tripsContentCard;
        TripsImageSlimCard tripsImageSlimCardM210597a;
        TripsCarouselContainer tripsCarouselContainer2;
        TripsAvatarGroup tripsAvatarGroupFromJson;
        TripsContentCard tripsContentCard2;
        TripsMediaGallery tripsMediaGalleryM212079a;
        TripsCarouselContainer tripsCarouselContainer3;
        TripsPriceAlertSwitchCard tripsPriceAlertSwitchCardM213077a;
        TripsContentCard tripsContentCard3;
        TripItemContextualCardsPrimer tripItemContextualCardsPrimerM213014a;
        TripsCarouselContainer tripsCarouselContainer4;
        TripsSlimCardContainer tripsSlimCardContainerM212618a;
        TripsContentCard tripsContentCard4;
        TripsContainerDivider tripsContainerDividerFromJson;
        TripsCarouselContainer tripsCarouselContainer5;
        TripsWishlistPrimer tripsWishlistPrimerFromJson;
        TripsContentCard tripsContentCard5;
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimerFromJson;
        TripsCarouselContainer tripsCarouselContainer6;
        EventRecommendationPrimer eventRecommendationPrimerFromJson;
        TripsContentCard tripsContentCard6;
        TripsEducationCardPrimer tripsEducationCardPrimerFromJson;
        TripsCarouselContainer tripsCarouselContainer7;
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimerFromJson;
        TripCustomerSupportPrimer tripCustomerSupportPrimerFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCarouselContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainerFromJson = C67400i4.f269727a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsContentCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCardM212192a = C67619q5.f270482a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCardM212192a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsFittedImageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFittedImageCardM210971a = C67294ea.f269261a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFittedImageCardM210971a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsFlightPathMapCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFlightPathMapCardM212202a = C67624qa.f270492a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFlightPathMapCardM212202a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsFullBleedImageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFullBleedImageCardM212379a = C67679sb.f270669a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFullBleedImageCardM212379a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsIllustrationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsIllustrationCardM211970a = C67572oc.f270260a.fromJson(reader, customScalarAdapters);
        } else {
            tripsIllustrationCardM211970a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsImageTopCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsImageTopCardM211283a = C67353gd.f269573a.fromJson(reader, customScalarAdapters);
        } else {
            tripsImageTopCardM211283a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsMapCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsMapCardM210979a = C67298ee.f269269a.fromJson(reader, customScalarAdapters);
        } else {
            tripsMapCardM210979a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsPricePresentation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsPricePresentationM210784a = C67248cj.f269074a.fromJson(reader, customScalarAdapters);
        } else {
            tripsPricePresentationM210784a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOverlayButton", "TripsPrimaryButton", "TripsSecondaryButton", "TripsTertiaryButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsButtonFromJson = C67426j3.f269862a.fromJson(reader, customScalarAdapters);
        } else {
            tripsButtonFromJson = null;
        }
        TripsCarouselContainer tripsCarouselContainer8 = tripsCarouselContainerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSlimCardFromJson = C67307en.f269318a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSlimCardFromJson = null;
        }
        TripsContentCard tripsContentCard7 = tripsContentCardM212192a;
        if (C46487n.m146445c(C46487n.m146453k("TripsValidatedInput"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer = tripsCarouselContainer8;
            tripsValidatedInputM211307a = C67365gp.f269597a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer = tripsCarouselContainer8;
            tripsValidatedInputM211307a = null;
        }
        TripsCarouselContainer tripsCarouselContainer9 = tripsCarouselContainer;
        if (C46487n.m146445c(C46487n.m146453k("TripsImageSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard = tripsContentCard7;
            tripsImageSlimCardM210597a = C67186ad.f268887a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard = tripsContentCard7;
            tripsImageSlimCardM210597a = null;
        }
        TripsContentCard tripsContentCard8 = tripsContentCard;
        if (C46487n.m146445c(C46487n.m146453k("TripsAvatarGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer2 = tripsCarouselContainer9;
            tripsAvatarGroupFromJson = C67832y2.f271239a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer2 = tripsCarouselContainer9;
            tripsAvatarGroupFromJson = null;
        }
        TripsCarouselContainer tripsCarouselContainer10 = tripsCarouselContainer2;
        if (C46487n.m146445c(C46487n.m146453k("TripsMediaGallery"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard2 = tripsContentCard8;
            tripsMediaGalleryM212079a = C67601pe.f270369a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard2 = tripsContentCard8;
            tripsMediaGalleryM212079a = null;
        }
        TripsContentCard tripsContentCard9 = tripsContentCard2;
        if (C46487n.m146445c(C46487n.m146453k("TripsPriceAlertSwitchCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer3 = tripsCarouselContainer10;
            tripsPriceAlertSwitchCardM213077a = C67875zi.f271367a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer3 = tripsCarouselContainer10;
            tripsPriceAlertSwitchCardM213077a = null;
        }
        TripsCarouselContainer tripsCarouselContainer11 = tripsCarouselContainer3;
        if (C46487n.m146445c(C46487n.m146453k("TripItemContextualCardsPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard3 = tripsContentCard9;
            tripItemContextualCardsPrimerM213014a = C67858z1.f271304a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard3 = tripsContentCard9;
            tripItemContextualCardsPrimerM213014a = null;
        }
        TripsContentCard tripsContentCard10 = tripsContentCard3;
        if (C46487n.m146445c(C46487n.m146453k("TripsSlimCardContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer4 = tripsCarouselContainer11;
            tripsSlimCardContainerM212618a = C67744um.f270908a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer4 = tripsCarouselContainer11;
            tripsSlimCardContainerM212618a = null;
        }
        TripsCarouselContainer tripsCarouselContainer12 = tripsCarouselContainer4;
        if (C46487n.m146445c(C46487n.m146453k("TripsContainerDivider"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard4 = tripsContentCard10;
            tripsContainerDividerFromJson = C67484l5.f270022a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard4 = tripsContentCard10;
            tripsContainerDividerFromJson = null;
        }
        TripsContentCard tripsContentCard11 = tripsContentCard4;
        if (C46487n.m146445c(C46487n.m146453k("TripsWishlistPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer5 = tripsCarouselContainer12;
            tripsWishlistPrimerFromJson = C67477kq.f270003a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer5 = tripsCarouselContainer12;
            tripsWishlistPrimerFromJson = null;
        }
        TripsCarouselContainer tripsCarouselContainer13 = tripsCarouselContainer5;
        if (C46487n.m146445c(C46487n.m146453k("TripsReviewsCarouselPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard5 = tripsContentCard11;
            tripsReviewsCarouselPrimerFromJson = C67303ej.f269310a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard5 = tripsContentCard11;
            tripsReviewsCarouselPrimerFromJson = null;
        }
        TripsContentCard tripsContentCard12 = tripsContentCard5;
        if (C46487n.m146445c(C46487n.m146453k("EventRecommendationPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer6 = tripsCarouselContainer13;
            eventRecommendationPrimerFromJson = C67748v.f270920a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer6 = tripsCarouselContainer13;
            eventRecommendationPrimerFromJson = null;
        }
        TripsCarouselContainer tripsCarouselContainer14 = tripsCarouselContainer6;
        if (C46487n.m146445c(C46487n.m146453k("TripsEducationCardPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContentCard6 = tripsContentCard12;
            tripsEducationCardPrimerFromJson = C67238c9.f269052a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContentCard6 = tripsContentCard12;
            tripsEducationCardPrimerFromJson = null;
        }
        TripsContentCard tripsContentCard13 = tripsContentCard6;
        if (C46487n.m146445c(C46487n.m146453k("BabyQuipRecommendationPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCarouselContainer7 = tripsCarouselContainer14;
            babyQuipRecommendationPrimerFromJson = C67200b.f268932a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCarouselContainer7 = tripsCarouselContainer14;
            babyQuipRecommendationPrimerFromJson = null;
        }
        TripsCarouselContainer tripsCarouselContainer15 = tripsCarouselContainer7;
        if (C46487n.m146445c(C46487n.m146453k("TripCustomerSupportPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripCustomerSupportPrimerFromJson = C67777w1.f271080a.fromJson(reader, customScalarAdapters);
        } else {
            tripCustomerSupportPrimerFromJson = null;
        }
        return new TripsComposableElement(strFromJson, tripsCarouselContainer15, tripsContentCard13, tripsFittedImageCardM210971a, tripsFlightPathMapCardM212202a, tripsFullBleedImageCardM212379a, tripsIllustrationCardM211970a, tripsImageTopCardM211283a, tripsMapCardM210979a, tripsPricePresentationM210784a, tripsButtonFromJson, tripsSlimCardFromJson, tripsValidatedInputM211307a, tripsImageSlimCardM210597a, tripsAvatarGroupFromJson, tripsMediaGalleryM212079a, tripsPriceAlertSwitchCardM213077a, tripItemContextualCardsPrimerM213014a, tripsSlimCardContainerM212618a, tripsContainerDividerFromJson, tripsWishlistPrimerFromJson, tripsReviewsCarouselPrimerFromJson, eventRecommendationPrimerFromJson, tripsEducationCardPrimerFromJson, babyQuipRecommendationPrimerFromJson, tripCustomerSupportPrimerFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsComposableElement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsCarouselContainer() != null) {
            C67400i4.f269727a.toJson(writer, customScalarAdapters, value.getTripsCarouselContainer());
        }
        if (value.getTripsContentCard() != null) {
            C67619q5.f270482a.toJson(writer, customScalarAdapters, value.getTripsContentCard());
        }
        if (value.getTripsFittedImageCard() != null) {
            C67294ea.f269261a.toJson(writer, customScalarAdapters, value.getTripsFittedImageCard());
        }
        if (value.getTripsFlightPathMapCard() != null) {
            C67624qa.f270492a.toJson(writer, customScalarAdapters, value.getTripsFlightPathMapCard());
        }
        if (value.getTripsFullBleedImageCard() != null) {
            C67679sb.f270669a.toJson(writer, customScalarAdapters, value.getTripsFullBleedImageCard());
        }
        if (value.getTripsIllustrationCard() != null) {
            C67572oc.f270260a.toJson(writer, customScalarAdapters, value.getTripsIllustrationCard());
        }
        if (value.getTripsImageTopCard() != null) {
            C67353gd.f269573a.toJson(writer, customScalarAdapters, value.getTripsImageTopCard());
        }
        if (value.getTripsMapCard() != null) {
            C67298ee.f269269a.toJson(writer, customScalarAdapters, value.getTripsMapCard());
        }
        if (value.getTripsPricePresentation() != null) {
            C67248cj.f269074a.toJson(writer, customScalarAdapters, value.getTripsPricePresentation());
        }
        if (value.getTripsButton() != null) {
            C67426j3.f269862a.toJson(writer, customScalarAdapters, value.getTripsButton());
        }
        if (value.getTripsSlimCard() != null) {
            C67307en.f269318a.toJson(writer, customScalarAdapters, value.getTripsSlimCard());
        }
        if (value.getTripsValidatedInput() != null) {
            C67365gp.f269597a.toJson(writer, customScalarAdapters, value.getTripsValidatedInput());
        }
        if (value.getTripsImageSlimCard() != null) {
            C67186ad.f268887a.toJson(writer, customScalarAdapters, value.getTripsImageSlimCard());
        }
        if (value.getTripsAvatarGroup() != null) {
            C67832y2.f271239a.toJson(writer, customScalarAdapters, value.getTripsAvatarGroup());
        }
        if (value.getTripsMediaGallery() != null) {
            C67601pe.f270369a.toJson(writer, customScalarAdapters, value.getTripsMediaGallery());
        }
        if (value.getTripsPriceAlertSwitchCard() != null) {
            C67875zi.f271367a.toJson(writer, customScalarAdapters, value.getTripsPriceAlertSwitchCard());
        }
        if (value.getTripItemContextualCardsPrimer() != null) {
            C67858z1.f271304a.toJson(writer, customScalarAdapters, value.getTripItemContextualCardsPrimer());
        }
        if (value.getTripsSlimCardContainer() != null) {
            C67744um.f270908a.toJson(writer, customScalarAdapters, value.getTripsSlimCardContainer());
        }
        if (value.getTripsContainerDivider() != null) {
            C67484l5.f270022a.toJson(writer, customScalarAdapters, value.getTripsContainerDivider());
        }
        if (value.getTripsWishlistPrimer() != null) {
            C67477kq.f270003a.toJson(writer, customScalarAdapters, value.getTripsWishlistPrimer());
        }
        if (value.getTripsReviewsCarouselPrimer() != null) {
            C67303ej.f269310a.toJson(writer, customScalarAdapters, value.getTripsReviewsCarouselPrimer());
        }
        if (value.getEventRecommendationPrimer() != null) {
            C67748v.f270920a.toJson(writer, customScalarAdapters, value.getEventRecommendationPrimer());
        }
        if (value.getTripsEducationCardPrimer() != null) {
            C67238c9.f269052a.toJson(writer, customScalarAdapters, value.getTripsEducationCardPrimer());
        }
        if (value.getBabyQuipRecommendationPrimer() != null) {
            C67200b.f268932a.toJson(writer, customScalarAdapters, value.getBabyQuipRecommendationPrimer());
        }
        if (value.getTripCustomerSupportPrimer() != null) {
            C67777w1.f271080a.toJson(writer, customScalarAdapters, value.getTripCustomerSupportPrimer());
        }
    }
}
