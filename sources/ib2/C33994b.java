package ib2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db2.C21565v;
import kb2.C39048b1;
import kb2.C39049b2;
import kb2.C39081j2;
import kb2.C39088l1;
import kb2.C39095n0;
import kb2.C39131z0;
import kb2.InterfaceC39110s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsAvatarGroup;
import s30.TripsButton;
import s30.TripsCarouselContainer;
import s30.TripsComposableElement;
import s30.TripsContentCard;
import s30.TripsFittedImageCard;
import s30.TripsFlightPathMapCard;
import s30.TripsFullBleedImageCard;
import s30.TripsIllustrationCard;
import s30.TripsImageSlimCard;
import s30.TripsImageTopCard;
import s30.TripsMapCard;
import s30.TripsMediaGallery;
import s30.TripsPriceAlertSwitchCard;
import s30.TripsPricePresentation;
import s30.TripsSlimCard;
import s30.TripsValidatedInput;

/* compiled from: TripsComposableElementFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lib2/b;", "", "<init>", "()V", "Ls30/g5;", "data", "Lkb2/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/g5;)Lkb2/s0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ib2.b */
/* loaded from: classes19.dex */
public final class C33994b {

    /* renamed from: a */
    @NotNull
    public static final C33994b f128973a = new C33994b();

    /* renamed from: a */
    public InterfaceC39110s0 m101152a(@NotNull TripsComposableElement data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TripsFullBleedImageCard tripsFullBleedImageCard = data.getTripsFullBleedImageCard();
        TripsButton tripsButton = data.getTripsButton();
        TripsSlimCard tripsSlimCard = data.getTripsSlimCard();
        TripsContentCard tripsContentCard = data.getTripsContentCard();
        TripsMapCard tripsMapCard = data.getTripsMapCard();
        TripsImageTopCard tripsImageTopCard = data.getTripsImageTopCard();
        TripsCarouselContainer tripsCarouselContainer = data.getTripsCarouselContainer();
        TripsIllustrationCard tripsIllustrationCard = data.getTripsIllustrationCard();
        TripsFlightPathMapCard tripsFlightPathMapCard = data.getTripsFlightPathMapCard();
        TripsPricePresentation tripsPricePresentation = data.getTripsPricePresentation();
        TripsFittedImageCard tripsFittedImageCard = data.getTripsFittedImageCard();
        TripsValidatedInput tripsValidatedInput = data.getTripsValidatedInput();
        TripsImageSlimCard tripsImageSlimCard = data.getTripsImageSlimCard();
        TripsAvatarGroup tripsAvatarGroup = data.getTripsAvatarGroup();
        TripsMediaGallery tripsMediaGallery = data.getTripsMediaGallery();
        TripsPriceAlertSwitchCard tripsPriceAlertSwitchCard = data.getTripsPriceAlertSwitchCard();
        if (tripsFullBleedImageCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsFullBleedImageCard.get__typename());
        }
        if (tripsButton != null) {
            return C39095n0.m116772a(tripsButton);
        }
        if (tripsSlimCard != null) {
            return C39049b2.m116608a(tripsSlimCard);
        }
        if (tripsContentCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsContentCard.get__typename());
        }
        if (tripsMapCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsMapCard.get__typename());
        }
        if (tripsImageTopCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsImageTopCard.get__typename());
        }
        if (tripsCarouselContainer != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsCarouselContainer.get__typename());
        }
        if (tripsIllustrationCard != null) {
            return C39131z0.m116925a(tripsIllustrationCard);
        }
        if (tripsFlightPathMapCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsFlightPathMapCard.get__typename());
        }
        if (tripsPricePresentation != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsPricePresentation.get__typename());
        }
        if (tripsFittedImageCard != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsFittedImageCard.get__typename());
        }
        if (tripsImageSlimCard != null) {
            return C39048b1.m116607b(tripsImageSlimCard);
        }
        if (tripsValidatedInput != null) {
            return C39081j2.m116717b(tripsValidatedInput);
        }
        if (tripsAvatarGroup != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsAvatarGroup.get__typename());
        }
        if (tripsMediaGallery != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsMediaGallery.get__typename());
        }
        if (tripsPriceAlertSwitchCard != null) {
            return C39088l1.m116747a(tripsPriceAlertSwitchCard);
        }
        return null;
    }
}
