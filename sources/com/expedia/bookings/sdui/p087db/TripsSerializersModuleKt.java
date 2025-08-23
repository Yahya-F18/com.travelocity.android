package com.expedia.bookings.sdui.p087db;

import com.expedia.bookings.data.sdui.SDUIMark;
import com.expedia.bookings.data.sdui.SDUITripsBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUICarouselContainer;
import com.expedia.bookings.data.sdui.trips.SDUIContentCard;
import com.expedia.bookings.data.sdui.trips.SDUIFittedImageCard;
import com.expedia.bookings.data.sdui.trips.SDUIFlightPathMapCard;
import com.expedia.bookings.data.sdui.trips.SDUIFullBleedImageCard;
import com.expedia.bookings.data.sdui.trips.SDUIIllustrationCard;
import com.expedia.bookings.data.sdui.trips.SDUIImageTopCard;
import com.expedia.bookings.data.sdui.trips.SDUILodgingUpgradesPrimer;
import com.expedia.bookings.data.sdui.trips.SDUIMapCard;
import com.expedia.bookings.data.sdui.trips.SDUIPricePresentationCard;
import com.expedia.bookings.data.sdui.trips.SDUISectionContainer;
import com.expedia.bookings.data.sdui.trips.SDUISlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripItemContextualCards;
import com.expedia.bookings.data.sdui.trips.SDUITripItemCustomerSupport;
import com.expedia.bookings.data.sdui.trips.SDUITripItemEventRecommendation;
import com.expedia.bookings.data.sdui.trips.SDUITripsAvatarGroup;
import com.expedia.bookings.data.sdui.trips.SDUITripsBabyQuipRecommendation;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsContainerDivider;
import com.expedia.bookings.data.sdui.trips.SDUITripsEducationCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsFormContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsMediaGallery;
import com.expedia.bookings.data.sdui.trips.SDUITripsReviewCarousel;
import com.expedia.bookings.data.sdui.trips.SDUITripsSlimCardContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsValidatedInput;
import com.expedia.bookings.data.sdui.trips.SDUITripsWishlistPrimerContainer;
import com.expedia.bookings.sdui.p087db.TripsSerializersModuleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;
import uw3.AbstractC76757e;
import uw3.C76754b;
import uw3.C76758f;

/* compiled from: TripsSerializersModule.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lsw3/b;", "tripsSerializer", "()Lsw3/b;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsSerializersModuleKt {
    @NotNull
    public static final AbstractC70099b tripsSerializer() {
        C76758f c76758f = new C76758f();
        C76754b c76754b = new C76754b(Reflection.m123839c(SDUITripsComposableElement.class), null);
        KClass kClassM123839c = Reflection.m123839c(SDUIButton.class);
        SDUIButton.Companion companion = SDUIButton.INSTANCE;
        c76754b.m240484b(kClassM123839c, companion.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUICarouselContainer.class), SDUICarouselContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIContentCard.class), SDUIContentCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIFittedImageCard.class), SDUIFittedImageCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIFlightPathMapCard.class), SDUIFlightPathMapCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIFullBleedImageCard.class), SDUIFullBleedImageCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIIllustrationCard.class), SDUIIllustrationCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIImageTopCard.class), SDUIImageTopCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIMapCard.class), SDUIMapCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUILodgingUpgradesPrimer.class), SDUILodgingUpgradesPrimer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUIPricePresentationCard.class), SDUIPricePresentationCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUISectionContainer.class), SDUISectionContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUISlimCard.class), SDUISlimCard.INSTANCE.serializer());
        KClass kClassM123839c2 = Reflection.m123839c(SDUITripsAvatarGroup.class);
        SDUITripsAvatarGroup.Companion companion2 = SDUITripsAvatarGroup.INSTANCE;
        c76754b.m240484b(kClassM123839c2, companion2.serializer());
        KClass kClassM123839c3 = Reflection.m123839c(SDUITripsEmbeddedContentCard.class);
        SDUITripsEmbeddedContentCard.Companion companion3 = SDUITripsEmbeddedContentCard.INSTANCE;
        c76754b.m240484b(kClassM123839c3, companion3.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsFlexContainer.class), SDUITripsFlexContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsFormContainer.class), SDUITripsFormContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsImageSlimCard.class), SDUITripsImageSlimCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsMediaGallery.class), SDUITripsMediaGallery.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsValidatedInput.class), SDUITripsValidatedInput.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripItemContextualCards.class), SDUITripItemContextualCards.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsContainerDivider.class), SDUITripsContainerDivider.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsSlimCardContainer.class), SDUITripsSlimCardContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsWishlistPrimerContainer.class), SDUITripsWishlistPrimerContainer.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripItemEventRecommendation.class), SDUITripItemEventRecommendation.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsReviewCarousel.class), SDUITripsReviewCarousel.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsEducationCard.class), SDUITripsEducationCard.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripsBabyQuipRecommendation.class), SDUITripsBabyQuipRecommendation.INSTANCE.serializer());
        c76754b.m240484b(Reflection.m123839c(SDUITripItemCustomerSupport.class), SDUITripItemCustomerSupport.INSTANCE.serializer());
        c76754b.m240483a(c76758f);
        C76754b c76754b2 = new C76754b(Reflection.m123839c(SDUITripsEmblem.class), null);
        c76754b2.m240484b(Reflection.m123839c(SDUIMark.class), SDUIMark.INSTANCE.serializer());
        c76754b2.m240484b(Reflection.m123839c(SDUITripsBadge.class), SDUITripsBadge.INSTANCE.serializer());
        c76754b2.m240484b(Reflection.m123839c(SDUITripsEGDSBadge.class), SDUITripsEGDSBadge.INSTANCE.serializer());
        c76754b2.m240483a(c76758f);
        C76754b c76754b3 = new C76754b(Reflection.m123839c(SDUITripsFlexContainerItem.class), null);
        c76754b3.m240484b(Reflection.m123839c(SDUIButton.class), companion.serializer());
        c76754b3.m240484b(Reflection.m123839c(SDUITripsAvatarGroup.class), companion2.serializer());
        c76754b3.m240484b(Reflection.m123839c(SDUITripsEmbeddedContentCard.class), companion3.serializer());
        c76754b3.m240483a(c76758f);
        final AbstractC76757e abstractC76757eM240493f = c76758f.m240493f();
        return C70127v.m218836b(null, new Function1() { // from class: u63.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsSerializersModuleKt.tripsSerializer$lambda$4(abstractC76757eM240493f, (C70105e) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tripsSerializer$lambda$4(AbstractC76757e abstractC76757e, C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218768f(abstractC76757e);
        return Unit.f159932a;
    }
}
