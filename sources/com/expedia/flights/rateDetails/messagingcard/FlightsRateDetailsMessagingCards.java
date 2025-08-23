package com.expedia.flights.rateDetails.messagingcard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoMessagingCardItem;
import com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer;
import com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceMapperKt;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.rateDetails.template.Block;
import com.expedia.flights.rateDetails.template.BlockComposer;
import com.expedia.flights.rateDetails.template.BlockViewType;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expediagroup.egds.tokens.C18515R;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.o81;
import md0.qz0;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsPlacard;
import p415lq.FlightsPlacardFields;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightsRateDetailsMessagingCards.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\b*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJI\u0010+\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\nJ\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\nR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010/R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u00100R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u00101R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R0\u0010:\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020806j\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R0\u0010>\u001a\u001e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=06j\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010?R(\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020)0(8\u0002@\u0002X\u0083.¢\u0006\f\n\u0004\b*\u0010@\u0012\u0004\bA\u0010\n¨\u0006B"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCards;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupSubscriptions", "()V", "Lcom/expedia/android/design/component/UDSMessagingCard;", "udsMessagingCard", "", "url", "handleWhatApiShouldHaveHandled", "(Lcom/expedia/android/design/component/UDSMessagingCard;Ljava/lang/String;)V", "", "size", "", "Llq/p1;", "flightsAction", "setupUDSLinks", "(Lcom/expedia/android/design/component/UDSMessagingCard;ILjava/util/List;)V", "Llq/qc$b;", "toTrackImpressionAnalytics", "(Llq/qc$b;)V", "Llq/qc;", "trackImpressionWithMicroMessages", "(Llq/qc;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "viewModel", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "rateDetailsTracking", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "setup", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;Lkotlin/jvm/functions/Function1;)V", "refreshCompose", "disposeSubscriptions", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "", "isNoChangeFeeChangeFlightVisible", "Z", "Ljava/util/HashMap;", "Lcom/expedia/flights/rateDetails/template/BlockViewType;", "Lcom/expedia/flights/rateDetails/template/BlockComposer;", "Lkotlin/collections/HashMap;", "blockViewMap", "Ljava/util/HashMap;", "Lcom/expedia/flights/rateDetails/template/Block;", "Lcom/expedia/flights/rateDetails/messagingcard/ComposeStateRetentionWrapper;", "messagingCardToPositionMap", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lkotlin/jvm/functions/Function1;", "getChromeTabsHelper$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsMessagingCards extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<BlockViewType, BlockComposer> blockViewMap;
    private Function1<String, ChromeTabsHelper> chromeTabsHelper;
    private boolean isNoChangeFeeChangeFlightVisible;

    @NotNull
    private final HashMap<Block, ComposeStateRetentionWrapper> messagingCardToPositionMap;
    private NamedDrawableFinder namedDrawableFinder;
    private FlightsNavigationSource navigationSource;
    private FlightsMessagingCardTracking rateDetailsTracking;
    private SignInLauncher signInLauncher;
    private FlightsRateDetailsMessagingCardsVM viewModel;

    /* compiled from: FlightsRateDetailsMessagingCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards$setupSubscriptions$1 */
    public static final class C147641<T> implements InterfaceC88517g {
        public C147641() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer accept$lambda$9$lambda$3(FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards, String str) {
            NamedDrawableFinder namedDrawableFinder = flightsRateDetailsMessagingCards.namedDrawableFinder;
            if (namedDrawableFinder == null) {
                Intrinsics.m123828w("namedDrawableFinder");
                namedDrawableFinder = null;
            }
            return namedDrawableFinder.getIconDrawableIdFromName(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            ArrayList arrayList;
            ArrayList arrayList2;
            FlightsPlacardFields.OnViewedAnalytics onViewedAnalytics;
            ArrayList arrayList3;
            FlightsRateDetailsMessagingCards.this.removeAllViews();
            FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = FlightsRateDetailsMessagingCards.this.viewModel;
            if (flightsRateDetailsMessagingCardsVM == null) {
                Intrinsics.m123828w("viewModel");
                flightsRateDetailsMessagingCardsVM = null;
            }
            List<FlightsPlacard> messagingCards = flightsRateDetailsMessagingCardsVM.getMessagingCards();
            if (messagingCards != null) {
                final FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards = FlightsRateDetailsMessagingCards.this;
                int i14 = 0;
                for (T t14 : messagingCards) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    FlightsPlacard flightsPlacard = (FlightsPlacard) t14;
                    FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard = flightsPlacard != null ? flightsPlacard.getOnFlightsIconPlacard() : null;
                    FlightsPlacard.OnFlightsImagePlacard onFlightsImagePlacard = flightsPlacard != null ? flightsPlacard.getOnFlightsImagePlacard() : null;
                    FlightsPlacardFields flightsPlacardFields = flightsPlacard != null ? flightsPlacard.getFlightsPlacardFields() : null;
                    FlightsPlacard.OnFlightsMarkPlacard onFlightsMarkPlacard = flightsPlacard != null ? flightsPlacard.getOnFlightsMarkPlacard() : null;
                    FlightsPlacard.OnFlightsBadgePlacard onFlightsBadgePlacard = flightsPlacard != null ? flightsPlacard.getOnFlightsBadgePlacard() : null;
                    View viewInflate = LayoutInflater.from(flightsRateDetailsMessagingCards.getContext()).inflate(C14424R.layout.frd_messaging_card, (ViewGroup) flightsRateDetailsMessagingCards, false);
                    Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSMessagingCard");
                    UDSMessagingCard uDSMessagingCard = (UDSMessagingCard) viewInflate;
                    if ((flightsPlacardFields != null ? flightsPlacardFields.getBackgroundTheme() : null) == o81.f196905g) {
                        uDSMessagingCard.highlightCard();
                    } else if ((flightsPlacardFields != null ? flightsPlacardFields.getBackgroundTheme() : null) == o81.f196908j) {
                        uDSMessagingCard.secondaryCardBackground();
                    } else {
                        uDSMessagingCard.primaryColorBackground();
                    }
                    if (onFlightsIconPlacard == null || flightsPlacardFields == null) {
                        if (onFlightsImagePlacard != null && flightsPlacardFields != null) {
                            uDSMessagingCard.setHeading(flightsPlacardFields.getHeading());
                            uDSMessagingCard.setBody(flightsPlacardFields.getMessage());
                            uDSMessagingCard.getLeftIcon().setVisibility(0);
                            List<FlightsPlacardFields.Action> listM141537a = flightsPlacardFields.m141537a();
                            int size = listM141537a != null ? listM141537a.size() : 0;
                            List<FlightsPlacardFields.Action> listM141537a2 = flightsPlacardFields.m141537a();
                            if (listM141537a2 != null) {
                                List<FlightsPlacardFields.Action> list = listM141537a2;
                                arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((FlightsPlacardFields.Action) it.next()).getFlightsAction());
                                }
                            } else {
                                arrayList2 = null;
                            }
                            flightsRateDetailsMessagingCards.setupUDSLinks(uDSMessagingCard, size, arrayList2);
                            flightsRateDetailsMessagingCards.handleWhatApiShouldHaveHandled(uDSMessagingCard, onFlightsImagePlacard.getImage().getUrl());
                        } else if (onFlightsMarkPlacard != null && flightsPlacardFields != null) {
                            uDSMessagingCard.setHeading(flightsPlacardFields.getHeading());
                            uDSMessagingCard.setBody(flightsPlacardFields.getMessage());
                            uDSMessagingCard.getLeftIcon().setVisibility(0);
                            List<FlightsPlacardFields.Action> listM141537a3 = flightsPlacardFields.m141537a();
                            int size2 = listM141537a3 != null ? listM141537a3.size() : 0;
                            List<FlightsPlacardFields.Action> listM141537a4 = flightsPlacardFields.m141537a();
                            if (listM141537a4 != null) {
                                List<FlightsPlacardFields.Action> list2 = listM141537a4;
                                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                                Iterator<T> it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    arrayList.add(((FlightsPlacardFields.Action) it4.next()).getFlightsAction());
                                }
                            } else {
                                arrayList = null;
                            }
                            flightsRateDetailsMessagingCards.setupUDSLinks(uDSMessagingCard, size2, arrayList);
                            Context context = uDSMessagingCard.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            NamedDrawableFinder namedDrawableFinder = new NamedDrawableFinder(context);
                            FlightsPlacard.Mark mark = onFlightsMarkPlacard.getMark();
                            Integer markDrawableIdFromName = namedDrawableFinder.getMarkDrawableIdFromName(String.valueOf(mark != null ? mark.getId() : null));
                            uDSMessagingCard.setLeftIconImage(C0149a.getDrawable(uDSMessagingCard.getContext(), markDrawableIdFromName != null ? markDrawableIdFromName.intValue() : C18515R.drawable.mark__mod_exp));
                        } else if (onFlightsBadgePlacard == null || flightsPlacardFields == null) {
                            uDSMessagingCard = null;
                        } else {
                            CkoMessagingCardItem uiModel = CkoReassuranceMapperKt.toUiModel(onFlightsBadgePlacard, flightsPlacardFields);
                            View viewInflate2 = LayoutInflater.from(flightsRateDetailsMessagingCards.getContext()).inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) flightsRateDetailsMessagingCards, false);
                            Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
                            ComposeStateRetentionWrapper composeStateRetentionWrapper = (ComposeStateRetentionWrapper) viewInflate2;
                            ComposeStateRetentionWrapper.setContent$default(composeStateRetentionWrapper, uiModel, (BlockComposer) flightsRateDetailsMessagingCards.blockViewMap.get(uiModel.getBlockViewType()), null, null, null, 28, null);
                            flightsRateDetailsMessagingCards.messagingCardToPositionMap.put(uiModel, composeStateRetentionWrapper);
                            uDSMessagingCard = composeStateRetentionWrapper;
                        }
                    } else if (onFlightsIconPlacard.getHeadingWithMoreInfo() == null) {
                        FlightsPlacard.Icon icon = onFlightsIconPlacard.getIcon();
                        uDSMessagingCard.setHeading(flightsPlacardFields.getHeading());
                        uDSMessagingCard.setBody(flightsPlacardFields.getMessage());
                        NamedDrawableFinder namedDrawableFinder2 = flightsRateDetailsMessagingCards.namedDrawableFinder;
                        if (namedDrawableFinder2 == null) {
                            Intrinsics.m123828w("namedDrawableFinder");
                            namedDrawableFinder2 = null;
                        }
                        uDSMessagingCard.setLeftIconImageWithBackground(namedDrawableFinder2.getIconDrawableFromName(icon != null ? icon.getId() : null));
                        Drawable leftIconImageWithBackground = uDSMessagingCard.getLeftIconImageWithBackground();
                        if (leftIconImageWithBackground != null) {
                            leftIconImageWithBackground.setTint(uDSMessagingCard.getContext().getColor(C18515R.color.light_1__on_positive_container));
                        }
                        uDSMessagingCard.getLeftIconWithBackground().setBackground(C0149a.getDrawable(uDSMessagingCard.getContext(), C9671R.drawable.uds_pill_positive_background));
                        List<FlightsPlacardFields.Action> listM141537a5 = flightsPlacardFields.m141537a();
                        int size3 = listM141537a5 != null ? listM141537a5.size() : 0;
                        List<FlightsPlacardFields.Action> listM141537a6 = flightsPlacardFields.m141537a();
                        if (listM141537a6 != null) {
                            List<FlightsPlacardFields.Action> list3 = listM141537a6;
                            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                            Iterator<T> it5 = list3.iterator();
                            while (it5.hasNext()) {
                                arrayList3.add(((FlightsPlacardFields.Action) it5.next()).getFlightsAction());
                            }
                        } else {
                            arrayList3 = null;
                        }
                        flightsRateDetailsMessagingCards.setupUDSLinks(uDSMessagingCard, size3, arrayList3);
                    } else {
                        CkoMessagingCardItem uiModel2 = CkoReassuranceMapperKt.toUiModel(onFlightsIconPlacard, flightsPlacardFields, new Function1() { // from class: com.expedia.flights.rateDetails.messagingcard.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FlightsRateDetailsMessagingCards.C147641.accept$lambda$9$lambda$3(flightsRateDetailsMessagingCards, (String) obj);
                            }
                        });
                        View viewInflate3 = LayoutInflater.from(flightsRateDetailsMessagingCards.getContext()).inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) flightsRateDetailsMessagingCards, false);
                        Intrinsics.m123813h(viewInflate3, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
                        ComposeStateRetentionWrapper composeStateRetentionWrapper2 = (ComposeStateRetentionWrapper) viewInflate3;
                        ComposeStateRetentionWrapper.setContent$default(composeStateRetentionWrapper2, uiModel2, (BlockComposer) flightsRateDetailsMessagingCards.blockViewMap.get(uiModel2.getBlockViewType()), null, null, null, 28, null);
                        flightsRateDetailsMessagingCards.messagingCardToPositionMap.put(uiModel2, composeStateRetentionWrapper2);
                        uDSMessagingCard = composeStateRetentionWrapper2;
                    }
                    if (uDSMessagingCard != null) {
                        if (i14 != 0) {
                            ViewGroup.LayoutParams layoutParams = uDSMessagingCard.getLayoutParams();
                            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) flightsRateDetailsMessagingCards.getContext().getResources().getDimension(C18515R.dimen.spacing__3x);
                        }
                        flightsRateDetailsMessagingCards.addView(uDSMessagingCard);
                    }
                    if (flightsPlacardFields != null && (onViewedAnalytics = flightsPlacardFields.getOnViewedAnalytics()) != null) {
                        flightsRateDetailsMessagingCards.toTrackImpressionAnalytics(onViewedAnalytics);
                    }
                    if (flightsPlacardFields != null) {
                        flightsRateDetailsMessagingCards.trackImpressionWithMicroMessages(flightsPlacardFields);
                    }
                    i14 = i15;
                }
            }
            FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards2 = FlightsRateDetailsMessagingCards.this;
            ViewExtensionsKt.setVisibility(flightsRateDetailsMessagingCards2, flightsRateDetailsMessagingCards2.getChildCount() != 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsRateDetailsMessagingCards(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isNoChangeFeeChangeFlightVisible = true;
        this.blockViewMap = new HashMap<>();
        this.messagingCardToPositionMap = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleWhatApiShouldHaveHandled(UDSMessagingCard udsMessagingCard, String url) {
        if (Intrinsics.m123810e(CollectionsKt.m123304G0(StringsKt.split$default(url, new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null)), FlightsConstants.NO_CHANGE_FEE_IMAGE_NAME)) {
            udsMessagingCard.setLeftIconImage(getContext().getDrawable(C14424R.drawable.no_change_fee));
        } else {
            new PicassoHelper.Builder(udsMessagingCard.getLeftIcon()).build().load(url);
        }
    }

    private final void setupSubscriptions() {
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = this.viewModel;
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM2 = null;
        if (flightsRateDetailsMessagingCardsVM == null) {
            Intrinsics.m123828w("viewModel");
            flightsRateDetailsMessagingCardsVM = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = flightsRateDetailsMessagingCardsVM.getFlightsRateDetailsResponseReceived().subscribe(new C147641());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM3 = this.viewModel;
        if (flightsRateDetailsMessagingCardsVM3 == null) {
            Intrinsics.m123828w("viewModel");
        } else {
            flightsRateDetailsMessagingCardsVM2 = flightsRateDetailsMessagingCardsVM3;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, flightsRateDetailsMessagingCardsVM2.getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupUDSLinks(final UDSMessagingCard udsMessagingCard, int size, final List<FlightsAction> flightsAction) {
        FlightsAction flightsAction2;
        FlightsAction flightsAction3;
        String displayAction = null;
        if (size > 0) {
            udsMessagingCard.setBottomLink(this.isNoChangeFeeChangeFlightVisible ? (flightsAction == null || (flightsAction3 = flightsAction.get(0)) == null) ? null : flightsAction3.getDisplayAction() : "");
            udsMessagingCard.setBottomLinkClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.messagingcard.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsRateDetailsMessagingCards.setupUDSLinks$lambda$10$lambda$5(flightsAction, this, udsMessagingCard, view);
                }
            });
        }
        if (size > 1) {
            if (flightsAction != null && (flightsAction2 = flightsAction.get(1)) != null) {
                displayAction = flightsAction2.getDisplayAction();
            }
            udsMessagingCard.setBottomLinkSecondary(displayAction);
            udsMessagingCard.setBottomLinkSecondaryClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.messagingcard.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsRateDetailsMessagingCards.setupUDSLinks$lambda$10$lambda$9(flightsAction, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUDSLinks$lambda$10$lambda$5(List list, FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards, UDSMessagingCard uDSMessagingCard, View view) {
        FlightsAction.RelativeURI relativeURI;
        String value;
        FlightsAction flightsAction;
        FlightsAction flightsAction2;
        FlightsAction flightsAction3;
        List<FlightsAction.AnalyticsList> listM141397b;
        Function1<String, ChromeTabsHelper> function1 = null;
        if (list != null && (flightsAction3 = (FlightsAction) CollectionsKt.m123365x0(list, 0)) != null && (listM141397b = flightsAction3.m141397b()) != null) {
            List<FlightsAction.AnalyticsList> list2 = listM141397b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics());
            }
            FlightsMessagingCardTracking flightsMessagingCardTracking = flightsRateDetailsMessagingCards.rateDetailsTracking;
            if (flightsMessagingCardTracking == null) {
                Intrinsics.m123828w("rateDetailsTracking");
                flightsMessagingCardTracking = null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(arrayList2, FlightsSearchGraphQLExtensionsKt.toAnalytics((FlightsAnalytics) it4.next()));
            }
            flightsMessagingCardTracking.trackClickEvent(arrayList2);
        }
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = flightsRateDetailsMessagingCards.viewModel;
        if (flightsRateDetailsMessagingCardsVM == null) {
            Intrinsics.m123828w("viewModel");
            flightsRateDetailsMessagingCardsVM = null;
        }
        FlightsAction flightsAction4 = list != null ? (FlightsAction) list.get(0) : null;
        FlightsNavigationSource flightsNavigationSource = flightsRateDetailsMessagingCards.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsRateDetailsMessagingCardsVM.handleMessagingCardClicks(flightsAction4, flightsNavigationSource);
        if (((list == null || (flightsAction2 = (FlightsAction) list.get(0)) == null) ? null : flightsAction2.getType()) == qz0.f198797r) {
            SignInLauncher signInLauncher = flightsRateDetailsMessagingCards.signInLauncher;
            if (signInLauncher == null) {
                Intrinsics.m123828w("signInLauncher");
                signInLauncher = null;
            }
            Context context = uDSMessagingCard.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
        }
        if (((list == null || (flightsAction = (FlightsAction) list.get(0)) == null) ? null : flightsAction.getType()) != qz0.f198796q || (relativeURI = ((FlightsAction) list.get(0)).getRelativeURI()) == null || (value = relativeURI.getValue()) == null) {
            return;
        }
        Function1<String, ChromeTabsHelper> function12 = flightsRateDetailsMessagingCards.chromeTabsHelper;
        if (function12 == null) {
            Intrinsics.m123828w("chromeTabsHelper");
        } else {
            function1 = function12;
        }
        ChromeTabsHelper chromeTabsHelperInvoke = function1.invoke(value);
        Context context2 = uDSMessagingCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        chromeTabsHelperInvoke.showInfoInChromeTab(context2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUDSLinks$lambda$10$lambda$9(List list, FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards, View view) {
        FlightsAction flightsAction;
        List<FlightsAction.AnalyticsList> listM141397b;
        FlightsNavigationSource flightsNavigationSource = null;
        if (list != null && (flightsAction = (FlightsAction) list.get(1)) != null && (listM141397b = flightsAction.m141397b()) != null) {
            List<FlightsAction.AnalyticsList> list2 = listM141397b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics());
            }
            FlightsMessagingCardTracking flightsMessagingCardTracking = flightsRateDetailsMessagingCards.rateDetailsTracking;
            if (flightsMessagingCardTracking == null) {
                Intrinsics.m123828w("rateDetailsTracking");
                flightsMessagingCardTracking = null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(arrayList2, FlightsSearchGraphQLExtensionsKt.toAnalytics((FlightsAnalytics) it4.next()));
            }
            flightsMessagingCardTracking.trackClickEvent(arrayList2);
        }
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = flightsRateDetailsMessagingCards.viewModel;
        if (flightsRateDetailsMessagingCardsVM == null) {
            Intrinsics.m123828w("viewModel");
            flightsRateDetailsMessagingCardsVM = null;
        }
        FlightsAction flightsAction2 = list != null ? (FlightsAction) list.get(1) : null;
        FlightsNavigationSource flightsNavigationSource2 = flightsRateDetailsMessagingCards.navigationSource;
        if (flightsNavigationSource2 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource2;
        }
        flightsRateDetailsMessagingCardsVM.handleMessagingCardClicks(flightsAction2, flightsNavigationSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toTrackImpressionAnalytics(FlightsPlacardFields.OnViewedAnalytics onViewedAnalytics) {
        FlightsMessagingCardTracking flightsMessagingCardTracking = this.rateDetailsTracking;
        if (flightsMessagingCardTracking == null) {
            Intrinsics.m123828w("rateDetailsTracking");
            flightsMessagingCardTracking = null;
        }
        flightsMessagingCardTracking.trackImpressionEvent(C41062e.m123518e(new Pair(onViewedAnalytics.getFlightsAnalytics().getReferrerId(), onViewedAnalytics.getFlightsAnalytics().getLinkName())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackImpressionWithMicroMessages(FlightsPlacardFields flightsPlacardFields) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = flightsPlacardFields.m141542f().iterator();
        while (it.hasNext()) {
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((FlightsPlacardFields.OnViewedAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
            arrayList.add(new Pair(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName()));
            List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = uisPrimeClientSideAnalytics.m120756c();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM120756c, 10));
            for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM120756c) {
                arrayList3.add(new Pair(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent()));
            }
            C41068k.m123544E(arrayList2, arrayList3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        FlightsMessagingCardTracking flightsMessagingCardTracking = this.rateDetailsTracking;
        if (flightsMessagingCardTracking == null) {
            Intrinsics.m123828w("rateDetailsTracking");
            flightsMessagingCardTracking = null;
        }
        flightsMessagingCardTracking.trackMicroMessageWithReferrer(arrayList, arrayList2, EventType.Impression.INSTANCE);
    }

    public final void disposeSubscriptions() {
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = this.viewModel;
        if (flightsRateDetailsMessagingCardsVM == null) {
            Intrinsics.m123828w("viewModel");
            flightsRateDetailsMessagingCardsVM = null;
        }
        flightsRateDetailsMessagingCardsVM.getCompositeDisposable().dispose();
    }

    public final void refreshCompose() {
        for (Map.Entry<Block, ComposeStateRetentionWrapper> entry : this.messagingCardToPositionMap.entrySet()) {
            Block key = entry.getKey();
            ComposeStateRetentionWrapper.setContent$default(entry.getValue(), key, this.blockViewMap.get(key.getBlockViewType()), null, null, null, 28, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setup(@NotNull FlightsNavigationSource navigationSource, @NotNull SignInLauncher signInLauncher, @NotNull FlightsRateDetailsMessagingCardsVM viewModel, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull FlightsMessagingCardTracking rateDetailsTracking, @NotNull Function1<? super String, ChromeTabsHelper> chromeTabsHelper) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        this.chromeTabsHelper = chromeTabsHelper;
        this.signInLauncher = signInLauncher;
        this.viewModel = viewModel;
        this.namedDrawableFinder = namedDrawableFinder;
        this.rateDetailsTracking = rateDetailsTracking;
        this.blockViewMap.put(BlockViewType.CKOREASSURANCE, new CkoReassuranceCardComposer());
        setupSubscriptions();
        this.navigationSource = navigationSource;
    }

    @JvmSuppressWildcards
    private static /* synthetic */ void getChromeTabsHelper$annotations() {
    }
}
