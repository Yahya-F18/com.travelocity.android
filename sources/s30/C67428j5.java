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

/* compiled from: TripsComposableElementOrContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/j5;", "Lma/a;", "Ls30/i5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/i5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/i5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.j5 */
/* loaded from: classes16.dex */
public final class C67428j5 implements InterfaceC46460a<TripsComposableElementOrContainer> {

    /* renamed from: a */
    @NotNull
    public static final C67428j5 f269867a = new C67428j5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsComposableElementOrContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripItemContextualCardsPrimer tripItemContextualCardsPrimerFromJson;
        EventRecommendationPrimer eventRecommendationPrimerFromJson;
        TripsContainerDivider tripsContainerDividerFromJson;
        TripsSectionContainer tripsSectionContainerFromJson;
        TripsFormContainer tripsFormContainerFromJson;
        TripsFlexContainer tripsFlexContainerFromJson;
        TripsSlimCardContainer tripsSlimCardContainerFromJson;
        TripsImageSlimCard tripsImageSlimCardFromJson;
        TripsSlimCard tripsSlimCardFromJson;
        LodgingUpgradesPrimer lodgingUpgradesPrimerFromJson;
        TripsEducationCardPrimer tripsEducationCardPrimerFromJson;
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimerFromJson;
        TripsWishlistPrimer tripsWishlistPrimerFromJson;
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimerFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripCustomerSupportPrimer tripCustomerSupportPrimerFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripItemContextualCardsPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripItemContextualCardsPrimerFromJson = C67858z1.f271304a.fromJson(reader, customScalarAdapters);
        } else {
            tripItemContextualCardsPrimerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EventRecommendationPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eventRecommendationPrimerFromJson = C67748v.f270920a.fromJson(reader, customScalarAdapters);
        } else {
            eventRecommendationPrimerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsContainerDivider"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsContainerDividerFromJson = C67484l5.f270022a.fromJson(reader, customScalarAdapters);
        } else {
            tripsContainerDividerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSectionContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSectionContainerFromJson = C67797wl.f271153a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSectionContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsFormContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFormContainerFromJson = C67295eb.f269263a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFormContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsFlexContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFlexContainerFromJson = C67378ha.f269666a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFlexContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSlimCardContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSlimCardContainerFromJson = C67744um.f270908a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSlimCardContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsImageSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsImageSlimCardFromJson = C67186ad.f268887a.fromJson(reader, customScalarAdapters);
        } else {
            tripsImageSlimCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSlimCardFromJson = C67307en.f269318a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSlimCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsLodgingUpgradesPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            lodgingUpgradesPrimerFromJson = C67368h0.f269610a.fromJson(reader, customScalarAdapters);
        } else {
            lodgingUpgradesPrimerFromJson = null;
        }
        TripItemContextualCardsPrimer tripItemContextualCardsPrimer = tripItemContextualCardsPrimerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsEducationCardPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsEducationCardPrimerFromJson = C67238c9.f269052a.fromJson(reader, customScalarAdapters);
        } else {
            tripsEducationCardPrimerFromJson = null;
        }
        EventRecommendationPrimer eventRecommendationPrimer = eventRecommendationPrimerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsReviewsCarouselPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsReviewsCarouselPrimerFromJson = C67303ej.f269310a.fromJson(reader, customScalarAdapters);
        } else {
            tripsReviewsCarouselPrimerFromJson = null;
        }
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer = tripsReviewsCarouselPrimerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsWishlistPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsWishlistPrimerFromJson = C67477kq.f270003a.fromJson(reader, customScalarAdapters);
        } else {
            tripsWishlistPrimerFromJson = null;
        }
        TripsWishlistPrimer tripsWishlistPrimer = tripsWishlistPrimerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("BabyQuipRecommendationPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            babyQuipRecommendationPrimerFromJson = C67200b.f268932a.fromJson(reader, customScalarAdapters);
        } else {
            babyQuipRecommendationPrimerFromJson = null;
        }
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimer = babyQuipRecommendationPrimerFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripCustomerSupportPrimer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripCustomerSupportPrimerFromJson = C67777w1.f271080a.fromJson(reader, customScalarAdapters);
        }
        return new TripsComposableElementOrContainer(strFromJson, tripItemContextualCardsPrimer, eventRecommendationPrimer, tripsContainerDividerFromJson, tripsSectionContainerFromJson, tripsFormContainerFromJson, tripsFlexContainerFromJson, tripsSlimCardContainerFromJson, tripsImageSlimCardFromJson, tripsSlimCardFromJson, lodgingUpgradesPrimerFromJson, tripsEducationCardPrimerFromJson, tripsReviewsCarouselPrimer, tripsWishlistPrimer, babyQuipRecommendationPrimer, tripCustomerSupportPrimerFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsComposableElementOrContainer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripItemContextualCardsPrimer() != null) {
            C67858z1.f271304a.toJson(writer, customScalarAdapters, value.getTripItemContextualCardsPrimer());
        }
        if (value.getEventRecommendationPrimer() != null) {
            C67748v.f270920a.toJson(writer, customScalarAdapters, value.getEventRecommendationPrimer());
        }
        if (value.getTripsContainerDivider() != null) {
            C67484l5.f270022a.toJson(writer, customScalarAdapters, value.getTripsContainerDivider());
        }
        if (value.getTripsSectionContainer() != null) {
            C67797wl.f271153a.toJson(writer, customScalarAdapters, value.getTripsSectionContainer());
        }
        if (value.getTripsFormContainer() != null) {
            C67295eb.f269263a.toJson(writer, customScalarAdapters, value.getTripsFormContainer());
        }
        if (value.getTripsFlexContainer() != null) {
            C67378ha.f269666a.toJson(writer, customScalarAdapters, value.getTripsFlexContainer());
        }
        if (value.getTripsSlimCardContainer() != null) {
            C67744um.f270908a.toJson(writer, customScalarAdapters, value.getTripsSlimCardContainer());
        }
        if (value.getTripsImageSlimCard() != null) {
            C67186ad.f268887a.toJson(writer, customScalarAdapters, value.getTripsImageSlimCard());
        }
        if (value.getTripsSlimCard() != null) {
            C67307en.f269318a.toJson(writer, customScalarAdapters, value.getTripsSlimCard());
        }
        if (value.getLodgingUpgradesPrimer() != null) {
            C67368h0.f269610a.toJson(writer, customScalarAdapters, value.getLodgingUpgradesPrimer());
        }
        if (value.getTripsEducationCardPrimer() != null) {
            C67238c9.f269052a.toJson(writer, customScalarAdapters, value.getTripsEducationCardPrimer());
        }
        if (value.getTripsReviewsCarouselPrimer() != null) {
            C67303ej.f269310a.toJson(writer, customScalarAdapters, value.getTripsReviewsCarouselPrimer());
        }
        if (value.getTripsWishlistPrimer() != null) {
            C67477kq.f270003a.toJson(writer, customScalarAdapters, value.getTripsWishlistPrimer());
        }
        if (value.getBabyQuipRecommendationPrimer() != null) {
            C67200b.f268932a.toJson(writer, customScalarAdapters, value.getBabyQuipRecommendationPrimer());
        }
        if (value.getTripCustomerSupportPrimer() != null) {
            C67777w1.f271080a.toJson(writer, customScalarAdapters, value.getTripCustomerSupportPrimer());
        }
    }
}
