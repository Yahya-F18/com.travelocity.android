package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsImageSlimCard.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0002gfB\u0095\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dB©\u0001\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001c\u0010\"J'\u0010+\u001a\u00020(2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b)\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b2\u00101J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0012\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bB\u0010CJ¸\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bF\u0010-J\u0010\u0010G\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010L\u001a\u00020K2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bL\u0010MR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010N\u001a\u0004\bO\u0010-R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010P\u001a\u0004\bQ\u0010/R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010R\u001a\u0004\bS\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010R\u001a\u0004\bT\u00101R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010P\u001a\u0004\bU\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010V\u001a\u0004\bW\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010X\u001a\u0004\bY\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\b[\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\\\u001a\u0004\b]\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u0010=R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010`\u001a\u0004\ba\u0010?R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010b\u001a\u0004\bc\u0010AR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010d\u001a\u0004\be\u0010C¨\u0006h"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "primaryAction", "secondaryAction", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "badgeList", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "thumbnail", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "state", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "cardIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "priceAlertToggle", "Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;", "itemPricePrimer", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "containerTheme", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component4", "component5", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIImage;", "component7", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "component8", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "component9", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "component10", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "component11", "()Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;", "component12", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "component13", "()Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getPrimaryAction", "getSecondaryAction", "getBadgeList", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "getThumbnail", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "getState", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "getCardIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "getSignal", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "getPriceAlertToggle", "Lcom/expedia/bookings/data/sdui/trips/SDUISavedItemPricePrimer;", "getItemPricePrimer", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "getContainerTheme", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsImageSlimCard implements SDUITripsComposableElement, SDUITripsCard {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List<SDUITripsEGDSBadge> badgeList;
    private final SDUITripsCardIcon cardIcon;
    private final SDUILayoutTheme containerTheme;
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final SDUISavedItemPricePrimer itemPricePrimer;
    private final SDUITripsPriceAlertToggle priceAlertToggle;
    private final String primary;
    private final SDUITripsAction primaryAction;
    private final List<String> secondaries;
    private final SDUITripsAction secondaryAction;
    private final SDUITripsSignal signal;
    private final SDUITripsCardState state;
    private final SDUIImage thumbnail;

    /* compiled from: SDUITripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsImageSlimCard> serializer() {
            return SDUITripsImageSlimCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66213f c66213f = new C66213f(C66302x2.f265857a);
        SDUITripsAction.Companion companion = SDUITripsAction.INSTANCE;
        $childSerializers = new InterfaceC56343d[]{null, c66213f, companion.serializer(), companion.serializer(), new C66213f(SDUITripsEGDSBadge$$serializer.INSTANCE), null, C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITripsCardState", SDUITripsCardState.values()), null, null, null, null, null, C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUILayoutTheme", SDUILayoutTheme.values())};
    }

    public /* synthetic */ SDUITripsImageSlimCard(int i14, String str, List list, SDUITripsAction sDUITripsAction, SDUITripsAction sDUITripsAction2, List list2, SDUIImage sDUIImage, SDUITripsCardState sDUITripsCardState, SDUITripsCardIcon sDUITripsCardIcon, SDUITripsSignal sDUITripsSignal, SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle, SDUISavedItemPricePrimer sDUISavedItemPricePrimer, SDUIImpressionAnalytics sDUIImpressionAnalytics, SDUILayoutTheme sDUILayoutTheme, C66281s2 c66281s2) {
        if (8191 != (i14 & 8191)) {
            C66206d2.m207664a(i14, 8191, SDUITripsImageSlimCard$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.secondaries = list;
        this.primaryAction = sDUITripsAction;
        this.secondaryAction = sDUITripsAction2;
        this.badgeList = list2;
        this.thumbnail = sDUIImage;
        this.state = sDUITripsCardState;
        this.cardIcon = sDUITripsCardIcon;
        this.signal = sDUITripsSignal;
        this.priceAlertToggle = sDUITripsPriceAlertToggle;
        this.itemPricePrimer = sDUISavedItemPricePrimer;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.containerTheme = sDUILayoutTheme;
    }

    public static /* synthetic */ SDUITripsImageSlimCard copy$default(SDUITripsImageSlimCard sDUITripsImageSlimCard, String str, List list, SDUITripsAction sDUITripsAction, SDUITripsAction sDUITripsAction2, List list2, SDUIImage sDUIImage, SDUITripsCardState sDUITripsCardState, SDUITripsCardIcon sDUITripsCardIcon, SDUITripsSignal sDUITripsSignal, SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle, SDUISavedItemPricePrimer sDUISavedItemPricePrimer, SDUIImpressionAnalytics sDUIImpressionAnalytics, SDUILayoutTheme sDUILayoutTheme, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsImageSlimCard.primary;
        }
        return sDUITripsImageSlimCard.copy(str, (i14 & 2) != 0 ? sDUITripsImageSlimCard.secondaries : list, (i14 & 4) != 0 ? sDUITripsImageSlimCard.primaryAction : sDUITripsAction, (i14 & 8) != 0 ? sDUITripsImageSlimCard.secondaryAction : sDUITripsAction2, (i14 & 16) != 0 ? sDUITripsImageSlimCard.badgeList : list2, (i14 & 32) != 0 ? sDUITripsImageSlimCard.thumbnail : sDUIImage, (i14 & 64) != 0 ? sDUITripsImageSlimCard.state : sDUITripsCardState, (i14 & 128) != 0 ? sDUITripsImageSlimCard.cardIcon : sDUITripsCardIcon, (i14 & 256) != 0 ? sDUITripsImageSlimCard.signal : sDUITripsSignal, (i14 & 512) != 0 ? sDUITripsImageSlimCard.priceAlertToggle : sDUITripsPriceAlertToggle, (i14 & 1024) != 0 ? sDUITripsImageSlimCard.itemPricePrimer : sDUISavedItemPricePrimer, (i14 & 2048) != 0 ? sDUITripsImageSlimCard.impressionAnalytics : sDUIImpressionAnalytics, (i14 & 4096) != 0 ? sDUITripsImageSlimCard.containerTheme : sDUILayoutTheme);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsImageSlimCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.primary);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.secondaries);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.primaryAction);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.secondaryAction);
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.badgeList);
        output.mo196987z(serialDesc, 5, SDUIImage$$serializer.INSTANCE, self.thumbnail);
        output.mo196987z(serialDesc, 6, interfaceC56343dArr[6], self.state);
        output.mo196987z(serialDesc, 7, SDUITripsCardIcon$$serializer.INSTANCE, self.cardIcon);
        output.mo196987z(serialDesc, 8, SDUITripsSignal$$serializer.INSTANCE, self.signal);
        output.mo196987z(serialDesc, 9, SDUITripsPriceAlertToggle$$serializer.INSTANCE, self.priceAlertToggle);
        output.mo196987z(serialDesc, 10, SDUISavedItemPricePrimer$$serializer.INSTANCE, self.itemPricePrimer);
        output.mo196987z(serialDesc, 11, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
        output.mo196987z(serialDesc, 12, interfaceC56343dArr[12], self.containerTheme);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component10, reason: from getter */
    public final SDUITripsPriceAlertToggle getPriceAlertToggle() {
        return this.priceAlertToggle;
    }

    /* renamed from: component11, reason: from getter */
    public final SDUISavedItemPricePrimer getItemPricePrimer() {
        return this.itemPricePrimer;
    }

    /* renamed from: component12, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component13, reason: from getter */
    public final SDUILayoutTheme getContainerTheme() {
        return this.containerTheme;
    }

    public final List<String> component2() {
        return this.secondaries;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsAction getPrimaryAction() {
        return this.primaryAction;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsAction getSecondaryAction() {
        return this.secondaryAction;
    }

    public final List<SDUITripsEGDSBadge> component5() {
        return this.badgeList;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUIImage getThumbnail() {
        return this.thumbnail;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUITripsCardState getState() {
        return this.state;
    }

    /* renamed from: component8, reason: from getter */
    public final SDUITripsCardIcon getCardIcon() {
        return this.cardIcon;
    }

    /* renamed from: component9, reason: from getter */
    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final SDUITripsImageSlimCard copy(String primary, List<String> secondaries, SDUITripsAction primaryAction, SDUITripsAction secondaryAction, List<SDUITripsEGDSBadge> badgeList, SDUIImage thumbnail, SDUITripsCardState state, SDUITripsCardIcon cardIcon, SDUITripsSignal signal, SDUITripsPriceAlertToggle priceAlertToggle, SDUISavedItemPricePrimer itemPricePrimer, SDUIImpressionAnalytics impressionAnalytics, SDUILayoutTheme containerTheme) {
        return new SDUITripsImageSlimCard(primary, secondaries, primaryAction, secondaryAction, badgeList, thumbnail, state, cardIcon, signal, priceAlertToggle, itemPricePrimer, impressionAnalytics, containerTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsImageSlimCard)) {
            return false;
        }
        SDUITripsImageSlimCard sDUITripsImageSlimCard = (SDUITripsImageSlimCard) other;
        return Intrinsics.m123810e(this.primary, sDUITripsImageSlimCard.primary) && Intrinsics.m123810e(this.secondaries, sDUITripsImageSlimCard.secondaries) && Intrinsics.m123810e(this.primaryAction, sDUITripsImageSlimCard.primaryAction) && Intrinsics.m123810e(this.secondaryAction, sDUITripsImageSlimCard.secondaryAction) && Intrinsics.m123810e(this.badgeList, sDUITripsImageSlimCard.badgeList) && Intrinsics.m123810e(this.thumbnail, sDUITripsImageSlimCard.thumbnail) && this.state == sDUITripsImageSlimCard.state && Intrinsics.m123810e(this.cardIcon, sDUITripsImageSlimCard.cardIcon) && Intrinsics.m123810e(this.signal, sDUITripsImageSlimCard.signal) && Intrinsics.m123810e(this.priceAlertToggle, sDUITripsImageSlimCard.priceAlertToggle) && Intrinsics.m123810e(this.itemPricePrimer, sDUITripsImageSlimCard.itemPricePrimer) && Intrinsics.m123810e(this.impressionAnalytics, sDUITripsImageSlimCard.impressionAnalytics) && this.containerTheme == sDUITripsImageSlimCard.containerTheme;
    }

    public final List<SDUITripsEGDSBadge> getBadgeList() {
        return this.badgeList;
    }

    public final SDUITripsCardIcon getCardIcon() {
        return this.cardIcon;
    }

    public final SDUILayoutTheme getContainerTheme() {
        return this.containerTheme;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final SDUISavedItemPricePrimer getItemPricePrimer() {
        return this.itemPricePrimer;
    }

    public final SDUITripsPriceAlertToggle getPriceAlertToggle() {
        return this.priceAlertToggle;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final SDUITripsAction getPrimaryAction() {
        return this.primaryAction;
    }

    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public final SDUITripsAction getSecondaryAction() {
        return this.secondaryAction;
    }

    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    public final SDUITripsCardState getState() {
        return this.state;
    }

    public final SDUIImage getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SDUITripsAction sDUITripsAction = this.primaryAction;
        int iHashCode3 = (iHashCode2 + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31;
        SDUITripsAction sDUITripsAction2 = this.secondaryAction;
        int iHashCode4 = (iHashCode3 + (sDUITripsAction2 == null ? 0 : sDUITripsAction2.hashCode())) * 31;
        List<SDUITripsEGDSBadge> list2 = this.badgeList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SDUIImage sDUIImage = this.thumbnail;
        int iHashCode6 = (iHashCode5 + (sDUIImage == null ? 0 : sDUIImage.hashCode())) * 31;
        SDUITripsCardState sDUITripsCardState = this.state;
        int iHashCode7 = (iHashCode6 + (sDUITripsCardState == null ? 0 : sDUITripsCardState.hashCode())) * 31;
        SDUITripsCardIcon sDUITripsCardIcon = this.cardIcon;
        int iHashCode8 = (iHashCode7 + (sDUITripsCardIcon == null ? 0 : sDUITripsCardIcon.hashCode())) * 31;
        SDUITripsSignal sDUITripsSignal = this.signal;
        int iHashCode9 = (iHashCode8 + (sDUITripsSignal == null ? 0 : sDUITripsSignal.hashCode())) * 31;
        SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle = this.priceAlertToggle;
        int iHashCode10 = (iHashCode9 + (sDUITripsPriceAlertToggle == null ? 0 : sDUITripsPriceAlertToggle.hashCode())) * 31;
        SDUISavedItemPricePrimer sDUISavedItemPricePrimer = this.itemPricePrimer;
        int iHashCode11 = (iHashCode10 + (sDUISavedItemPricePrimer == null ? 0 : sDUISavedItemPricePrimer.hashCode())) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        int iHashCode12 = (iHashCode11 + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31;
        SDUILayoutTheme sDUILayoutTheme = this.containerTheme;
        return iHashCode12 + (sDUILayoutTheme != null ? sDUILayoutTheme.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsImageSlimCard(primary=" + this.primary + ", secondaries=" + this.secondaries + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ", badgeList=" + this.badgeList + ", thumbnail=" + this.thumbnail + ", state=" + this.state + ", cardIcon=" + this.cardIcon + ", signal=" + this.signal + ", priceAlertToggle=" + this.priceAlertToggle + ", itemPricePrimer=" + this.itemPricePrimer + ", impressionAnalytics=" + this.impressionAnalytics + ", containerTheme=" + this.containerTheme + ")";
    }

    public SDUITripsImageSlimCard(String str, List<String> list, SDUITripsAction sDUITripsAction, SDUITripsAction sDUITripsAction2, List<SDUITripsEGDSBadge> list2, SDUIImage sDUIImage, SDUITripsCardState sDUITripsCardState, SDUITripsCardIcon sDUITripsCardIcon, SDUITripsSignal sDUITripsSignal, SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle, SDUISavedItemPricePrimer sDUISavedItemPricePrimer, SDUIImpressionAnalytics sDUIImpressionAnalytics, SDUILayoutTheme sDUILayoutTheme) {
        this.primary = str;
        this.secondaries = list;
        this.primaryAction = sDUITripsAction;
        this.secondaryAction = sDUITripsAction2;
        this.badgeList = list2;
        this.thumbnail = sDUIImage;
        this.state = sDUITripsCardState;
        this.cardIcon = sDUITripsCardIcon;
        this.signal = sDUITripsSignal;
        this.priceAlertToggle = sDUITripsPriceAlertToggle;
        this.itemPricePrimer = sDUISavedItemPricePrimer;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.containerTheme = sDUILayoutTheme;
    }
}
