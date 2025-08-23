package com.expedia.bookings.sdui.factory;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.AccessibilityExtensionsKt;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIconTheme;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.trips.SDUISavedItemPricePrimer;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsCardIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsCardState;
import com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsPriceAlertToggle;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignal;
import com.expedia.bookings.sdui.TripsImageSlimCardViewModel;
import com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt;
import com.expedia.bookings.sdui.signal.TripsSignalProvider;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Signal;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l33.EnumC42950a;
import ma.AbstractC46506w0;
import md0.TripItemInput;
import o33.EGIconToggle;
import o33.EGItemPricePrimer;
import o33.EnumC56956c;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TripsImageSlimCardFactory.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "drawableResIdHolderFactory", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;", "signalProvider", "Lo33/g;", "Lmd0/ir3;", "tripsItemPriceCache", "Ltz2/v;", "tracking", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;Lo33/g;Ltz2/v;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "card", "", "getContentDescription", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;)Ljava/lang/String;", "slimCard", "Lj23/d$l;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;)Lj23/d$l;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;", "Lo33/g;", "Ltz2/v;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsImageSlimCardFactoryImpl implements TripsImageSlimCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResIdHolderFactory drawableResIdHolderFactory;

    @NotNull
    private final ResourceFinder resourceFinder;

    @NotNull
    private final TripsSignalProvider signalProvider;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final InterfaceC74590v tracking;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final InterfaceC56960g<TripItemInput> tripsItemPriceCache;

    public TripsImageSlimCardFactoryImpl(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsActionFactory tripsActionFactory, @NotNull DrawableResIdHolderFactory drawableResIdHolderFactory, @NotNull StringSource stringSource, @NotNull ResourceFinder resourceFinder, @NotNull TripsSignalProvider signalProvider, @NotNull InterfaceC56960g<TripItemInput> tripsItemPriceCache, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        Intrinsics.checkNotNullParameter(drawableResIdHolderFactory, "drawableResIdHolderFactory");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(tripsItemPriceCache, "tripsItemPriceCache");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsActionFactory = tripsActionFactory;
        this.drawableResIdHolderFactory = drawableResIdHolderFactory;
        this.stringSource = stringSource;
        this.resourceFinder = resourceFinder;
        this.signalProvider = signalProvider;
        this.tripsItemPriceCache = tripsItemPriceCache;
        this.tracking = tracking;
    }

    private final String getContentDescription(SDUITripsImageSlimCard card) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(AccessibilityExtensionsKt.toContentDescription(card.getBadgeList(), new Function1() { // from class: com.expedia.bookings.sdui.factory.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsImageSlimCardFactoryImpl.getContentDescription$lambda$6$lambda$5$lambda$4((SDUITripsEGDSBadge) obj);
            }
        }));
        sb4.append(card.getPrimary() + ". ");
        sb4.append(AccessibilityExtensionsKt.toContentDescription$default(card.getSecondaries(), null, 1, null));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", string).format().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentDescription$lambda$6$lambda$5$lambda$4(SDUITripsEGDSBadge it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String text = it.getText();
        return text != null ? text : "";
    }

    @Override // com.expedia.bookings.sdui.factory.TripsImageSlimCardFactory
    @NotNull
    public AbstractC36062d.EGImageSlimCard create(@NotNull SDUITripsImageSlimCard slimCard) {
        ArrayList arrayList;
        EGIconToggle eGIconToggle;
        EGItemPricePrimer eGItemPricePrimer;
        SDUIIcon icon;
        SDUIIconTheme theme;
        SDUIIcon icon2;
        Intrinsics.checkNotNullParameter(slimCard, "slimCard");
        String primary = slimCard.getPrimary();
        List<String> secondaries = slimCard.getSecondaries();
        SDUIImpressionAnalytics impressionAnalytics = slimCard.getImpressionAnalytics();
        String contentDescription = getContentDescription(slimCard);
        SDUITripsAction primaryAction = slimCard.getPrimaryAction();
        SDUITripsCardIcon cardIcon = slimCard.getCardIcon();
        SDUITripsAction action = cardIcon != null ? cardIcon.getAction() : null;
        SDUITripsAction secondaryAction = slimCard.getSecondaryAction();
        SDUITripsPriceAlertToggle priceAlertToggle = slimCard.getPriceAlertToggle();
        SDUITripsAction action2 = priceAlertToggle != null ? priceAlertToggle.getAction() : null;
        SDUITripsCardIcon cardIcon2 = slimCard.getCardIcon();
        DrawableResource.ResIdHolder resIdHolderCreate = (cardIcon2 == null || (icon2 = cardIcon2.getIcon()) == null) ? null : this.drawableResIdHolderFactory.create(icon2);
        SDUITripsCardIcon cardIcon3 = slimCard.getCardIcon();
        EnumC42950a eGIconTheme = (cardIcon3 == null || (icon = cardIcon3.getIcon()) == null || (theme = icon.getTheme()) == null) ? null : TripsSDUIExtensionsKt.toEGIconTheme(theme);
        List<SDUITripsEGDSBadge> badgeList = slimCard.getBadgeList();
        if (badgeList != null) {
            List<SDUITripsEGDSBadge> list = badgeList;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(TripsSDUIExtensionsKt.toEGDSBadgeInfo((SDUITripsEGDSBadge) it.next(), this.resourceFinder));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        SDUIImage thumbnail = slimCard.getThumbnail();
        DrawableResource drawableResource = thumbnail != null ? TripsSDUIExtensionsKt.toDrawableResource(thumbnail) : null;
        TripsActionHandler tripsActionHandler = this.tripsActionHandler;
        TripsActionFactory tripsActionFactory = this.tripsActionFactory;
        SDUITripsCardState state = slimCard.getState();
        EnumC56956c eGImageSlimCardState = state != null ? TripsSDUIExtensionsKt.toEGImageSlimCardState(state) : null;
        SDUITripsCardIcon cardIcon4 = slimCard.getCardIcon();
        String label = cardIcon4 != null ? cardIcon4.getLabel() : null;
        SDUITripsSignal signal = slimCard.getSignal();
        Signal signalRegisterSignal = signal != null ? this.signalProvider.registerSignal(signal) : null;
        SDUITripsPriceAlertToggle priceAlertToggle2 = slimCard.getPriceAlertToggle();
        DrawableResource.ResIdHolder resIdHolder = resIdHolderCreate;
        EGIconToggle eGIconToggle2 = priceAlertToggle2 != null ? TripsSDUIExtensionsKt.toEGIconToggle(priceAlertToggle2, this.drawableResIdHolderFactory, this.signalProvider) : null;
        SDUISavedItemPricePrimer itemPricePrimer = slimCard.getItemPricePrimer();
        if (itemPricePrimer != null) {
            eGIconToggle = eGIconToggle2;
            eGItemPricePrimer = new EGItemPricePrimer(new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(itemPricePrimer.getItem().getFilter()), null, null, itemPricePrimer.getItem().getItemId(), itemPricePrimer.getItem().getViewId(), null, 38, null), this.tripsItemPriceCache);
        } else {
            eGIconToggle = eGIconToggle2;
            eGItemPricePrimer = null;
        }
        InterfaceC74590v interfaceC74590v = this.tracking;
        SDUILayoutTheme containerTheme = slimCard.getContainerTheme();
        return new AbstractC36062d.EGImageSlimCard(new TripsImageSlimCardViewModel(primary, secondaries, resIdHolder, arrayList, drawableResource, impressionAnalytics, contentDescription, eGImageSlimCardState, label, eGIconTheme, signalRegisterSignal, eGIconToggle, eGItemPricePrimer, primaryAction, action, secondaryAction, action2, tripsActionHandler, tripsActionFactory, interfaceC74590v, containerTheme != null ? TripsSDUIExtensionsKt.toEGLayoutTheme(containerTheme) : null));
    }
}
