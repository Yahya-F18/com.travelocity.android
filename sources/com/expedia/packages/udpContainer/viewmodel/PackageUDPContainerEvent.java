package com.expedia.packages.udpContainer.viewmodel;

import android.content.Context;
import com.expedia.packages.common.ViewEvent;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udpContainer.handler.GTCarouselCallbackEvents;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageUDPContainerEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "Lcom/expedia/packages/common/ViewEvent;", "<init>", "()V", "Refresh", "PackagePrimers", "OneKeyLoyaltyBannerInteractionEvent", "LodgingCardInteractionEvents", "FlightCardInteractionEvents", "GTCarouselInteractionEvents", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$FlightCardInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$GTCarouselInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$LodgingCardInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$OneKeyLoyaltyBannerInteractionEvent;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$PackagePrimers;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$Refresh;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageUDPContainerEvent implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$FlightCardInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", Key.EVENTS, "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "<init>", "(Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;)V", "getEvents", "()Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightCardInteractionEvents extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        private final FlightCardCallbackEvents events;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightCardInteractionEvents(@NotNull FlightCardCallbackEvents events) {
            super(null);
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        public static /* synthetic */ FlightCardInteractionEvents copy$default(FlightCardInteractionEvents flightCardInteractionEvents, FlightCardCallbackEvents flightCardCallbackEvents, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                flightCardCallbackEvents = flightCardInteractionEvents.events;
            }
            return flightCardInteractionEvents.copy(flightCardCallbackEvents);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final FlightCardCallbackEvents getEvents() {
            return this.events;
        }

        @NotNull
        public final FlightCardInteractionEvents copy(@NotNull FlightCardCallbackEvents events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new FlightCardInteractionEvents(events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightCardInteractionEvents) && Intrinsics.m123810e(this.events, ((FlightCardInteractionEvents) other).events);
        }

        @NotNull
        public final FlightCardCallbackEvents getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightCardInteractionEvents(events=" + this.events + ")";
        }
    }

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$GTCarouselInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", Key.EVENTS, "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "<init>", "(Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;)V", "getEvents", "()Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GTCarouselInteractionEvents extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        private final GTCarouselCallbackEvents events;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GTCarouselInteractionEvents(@NotNull GTCarouselCallbackEvents events) {
            super(null);
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        public static /* synthetic */ GTCarouselInteractionEvents copy$default(GTCarouselInteractionEvents gTCarouselInteractionEvents, GTCarouselCallbackEvents gTCarouselCallbackEvents, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                gTCarouselCallbackEvents = gTCarouselInteractionEvents.events;
            }
            return gTCarouselInteractionEvents.copy(gTCarouselCallbackEvents);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final GTCarouselCallbackEvents getEvents() {
            return this.events;
        }

        @NotNull
        public final GTCarouselInteractionEvents copy(@NotNull GTCarouselCallbackEvents events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new GTCarouselInteractionEvents(events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GTCarouselInteractionEvents) && Intrinsics.m123810e(this.events, ((GTCarouselInteractionEvents) other).events);
        }

        @NotNull
        public final GTCarouselCallbackEvents getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "GTCarouselInteractionEvents(events=" + this.events + ")";
        }
    }

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$LodgingCardInteractionEvents;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", Key.EVENTS, "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "<init>", "(Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;)V", "getEvents", "()Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingCardInteractionEvents extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        private final LodgingCardCallbackEvents events;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LodgingCardInteractionEvents(@NotNull LodgingCardCallbackEvents events) {
            super(null);
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        public static /* synthetic */ LodgingCardInteractionEvents copy$default(LodgingCardInteractionEvents lodgingCardInteractionEvents, LodgingCardCallbackEvents lodgingCardCallbackEvents, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                lodgingCardCallbackEvents = lodgingCardInteractionEvents.events;
            }
            return lodgingCardInteractionEvents.copy(lodgingCardCallbackEvents);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final LodgingCardCallbackEvents getEvents() {
            return this.events;
        }

        @NotNull
        public final LodgingCardInteractionEvents copy(@NotNull LodgingCardCallbackEvents events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new LodgingCardInteractionEvents(events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LodgingCardInteractionEvents) && Intrinsics.m123810e(this.events, ((LodgingCardInteractionEvents) other).events);
        }

        @NotNull
        public final LodgingCardCallbackEvents getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingCardInteractionEvents(events=" + this.events + ")";
        }
    }

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$OneKeyLoyaltyBannerInteractionEvent;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "resource", "", "context", "Landroid/content/Context;", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "getResource", "()Ljava/lang/String;", "getContext", "()Landroid/content/Context;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OneKeyLoyaltyBannerInteractionEvent extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        private final Context context;

        @NotNull
        private final String resource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneKeyLoyaltyBannerInteractionEvent(@NotNull String resource, @NotNull Context context) {
            super(null);
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(context, "context");
            this.resource = resource;
            this.context = context;
        }

        public static /* synthetic */ OneKeyLoyaltyBannerInteractionEvent copy$default(OneKeyLoyaltyBannerInteractionEvent oneKeyLoyaltyBannerInteractionEvent, String str, Context context, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = oneKeyLoyaltyBannerInteractionEvent.resource;
            }
            if ((i14 & 2) != 0) {
                context = oneKeyLoyaltyBannerInteractionEvent.context;
            }
            return oneKeyLoyaltyBannerInteractionEvent.copy(str, context);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final OneKeyLoyaltyBannerInteractionEvent copy(@NotNull String resource, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(context, "context");
            return new OneKeyLoyaltyBannerInteractionEvent(resource, context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyLoyaltyBannerInteractionEvent)) {
                return false;
            }
            OneKeyLoyaltyBannerInteractionEvent oneKeyLoyaltyBannerInteractionEvent = (OneKeyLoyaltyBannerInteractionEvent) other;
            return Intrinsics.m123810e(this.resource, oneKeyLoyaltyBannerInteractionEvent.resource) && Intrinsics.m123810e(this.context, oneKeyLoyaltyBannerInteractionEvent.context);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final String getResource() {
            return this.resource;
        }

        public int hashCode() {
            return (this.resource.hashCode() * 31) + this.context.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyLoyaltyBannerInteractionEvent(resource=" + this.resource + ", context=" + this.context + ")";
        }
    }

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$PackagePrimers;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "primers", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "<init>", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)V", "getPrimers", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PackagePrimers extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        private final ShoppingPathPrimers primers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackagePrimers(@NotNull ShoppingPathPrimers primers) {
            super(null);
            Intrinsics.checkNotNullParameter(primers, "primers");
            this.primers = primers;
        }

        public static /* synthetic */ PackagePrimers copy$default(PackagePrimers packagePrimers, ShoppingPathPrimers shoppingPathPrimers, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                shoppingPathPrimers = packagePrimers.primers;
            }
            return packagePrimers.copy(shoppingPathPrimers);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ShoppingPathPrimers getPrimers() {
            return this.primers;
        }

        @NotNull
        public final PackagePrimers copy(@NotNull ShoppingPathPrimers primers) {
            Intrinsics.checkNotNullParameter(primers, "primers");
            return new PackagePrimers(primers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackagePrimers) && Intrinsics.m123810e(this.primers, ((PackagePrimers) other).primers);
        }

        @NotNull
        public final ShoppingPathPrimers getPrimers() {
            return this.primers;
        }

        public int hashCode() {
            return this.primers.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackagePrimers(primers=" + this.primers + ")";
        }
    }

    /* compiled from: PackageUDPContainerEvent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent$Refresh;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Refresh extends PackageUDPContainerEvent {
        public static final int $stable = 0;

        @NotNull
        public static final Refresh INSTANCE = new Refresh();

        private Refresh() {
            super(null);
        }
    }

    public /* synthetic */ PackageUDPContainerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackageUDPContainerEvent() {
    }
}
