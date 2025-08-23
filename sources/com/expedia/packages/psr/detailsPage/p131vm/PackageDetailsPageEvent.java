package com.expedia.packages.psr.detailsPage.p131vm;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.packages.common.ViewEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightNaturalKeyInput;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p497oy.LodgingCard;
import p699wb.PackagePriceSummaryQuery;

/* compiled from: PackageDetailsPageState.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Lcom/expedia/packages/common/ViewEvent;", "<init>", "()V", "RoomDetailsRoomUpdate", "SummaryFooterViewButtonAction", "SummaryDetailsLinkAction", "ErrorAction", "CheckoutButtonAction", "ErrorActionForCard", "ChangeRoomError", "ModuleRenderingFailed", "FlightModuleRenderFailed", "ChangeFlightButtonAction", "FareSheetButtonAction", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ChangeFlightButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ChangeRoomError;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$CheckoutButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorActionForCard;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$FareSheetButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$FlightModuleRenderFailed;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ModuleRenderingFailed;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$RoomDetailsRoomUpdate;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryDetailsLinkAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryFooterViewButtonAction;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageDetailsPageEvent implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ChangeFlightButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Llq/p1;", "linkAction", "", "isInbound", "<init>", "(Llq/p1;Z)V", "Llq/p1;", "getLinkAction", "()Llq/p1;", "Z", "()Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChangeFlightButtonAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;
        private final boolean isInbound;

        @NotNull
        private final FlightsAction linkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeFlightButtonAction(@NotNull FlightsAction linkAction, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
            this.isInbound = z14;
        }

        @NotNull
        public final FlightsAction getLinkAction() {
            return this.linkAction;
        }

        /* renamed from: isInbound, reason: from getter */
        public final boolean getIsInbound() {
            return this.isInbound;
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ChangeRoomError;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChangeRoomError extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeRoomError(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$CheckoutButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Lwb/s0$b;", "data", "<init>", "(Lwb/s0$b;)V", "component1", "()Lwb/s0$b;", "copy", "(Lwb/s0$b;)Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$CheckoutButtonAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwb/s0$b;", "getData", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckoutButtonAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final PackagePriceSummaryQuery.CheckoutButtonPrimer data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutButtonAction(@NotNull PackagePriceSummaryQuery.CheckoutButtonPrimer data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ CheckoutButtonAction copy$default(CheckoutButtonAction checkoutButtonAction, PackagePriceSummaryQuery.CheckoutButtonPrimer checkoutButtonPrimer, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                checkoutButtonPrimer = checkoutButtonAction.data;
            }
            return checkoutButtonAction.copy(checkoutButtonPrimer);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PackagePriceSummaryQuery.CheckoutButtonPrimer getData() {
            return this.data;
        }

        @NotNull
        public final CheckoutButtonAction copy(@NotNull PackagePriceSummaryQuery.CheckoutButtonPrimer data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new CheckoutButtonAction(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckoutButtonAction) && Intrinsics.m123810e(this.data, ((CheckoutButtonAction) other).data);
        }

        @NotNull
        public final PackagePriceSummaryQuery.CheckoutButtonPrimer getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckoutButtonAction(data=" + this.data + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Loj2/i;", "data", "", "error", "<init>", "(Loj2/i;Ljava/lang/Throwable;)V", "component1", "()Loj2/i;", "component2", "()Ljava/lang/Throwable;", "copy", "(Loj2/i;Ljava/lang/Throwable;)Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Loj2/i;", "getData", "Ljava/lang/Throwable;", "getError", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ErrorAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final PackagesError data;

        @NotNull
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorAction(@NotNull PackagesError data, @NotNull Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(error, "error");
            this.data = data;
            this.error = error;
        }

        public static /* synthetic */ ErrorAction copy$default(ErrorAction errorAction, PackagesError packagesError, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                packagesError = errorAction.data;
            }
            if ((i14 & 2) != 0) {
                th4 = errorAction.error;
            }
            return errorAction.copy(packagesError, th4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final ErrorAction copy(@NotNull PackagesError data, @NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(error, "error");
            return new ErrorAction(data, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorAction)) {
                return false;
            }
            ErrorAction errorAction = (ErrorAction) other;
            return Intrinsics.m123810e(this.data, errorAction.data) && Intrinsics.m123810e(this.error, errorAction.error);
        }

        @NotNull
        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return (this.data.hashCode() * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAction(data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorActionForCard;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Loj2/i;", "data", "", "error", "<init>", "(Loj2/i;Ljava/lang/Throwable;)V", "component1", "()Loj2/i;", "component2", "()Ljava/lang/Throwable;", "copy", "(Loj2/i;Ljava/lang/Throwable;)Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ErrorActionForCard;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Loj2/i;", "getData", "Ljava/lang/Throwable;", "getError", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ErrorActionForCard extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final PackagesError data;

        @NotNull
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorActionForCard(@NotNull PackagesError data, @NotNull Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(error, "error");
            this.data = data;
            this.error = error;
        }

        public static /* synthetic */ ErrorActionForCard copy$default(ErrorActionForCard errorActionForCard, PackagesError packagesError, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                packagesError = errorActionForCard.data;
            }
            if ((i14 & 2) != 0) {
                th4 = errorActionForCard.error;
            }
            return errorActionForCard.copy(packagesError, th4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final ErrorActionForCard copy(@NotNull PackagesError data, @NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(error, "error");
            return new ErrorActionForCard(data, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorActionForCard)) {
                return false;
            }
            ErrorActionForCard errorActionForCard = (ErrorActionForCard) other;
            return Intrinsics.m123810e(this.data, errorActionForCard.data) && Intrinsics.m123810e(this.error, errorActionForCard.error);
        }

        @NotNull
        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return (this.data.hashCode() * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorActionForCard(data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$FareSheetButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "", "sessionId", "Lmd0/py0;", "flightsInput", "<init>", "(Ljava/lang/String;Lmd0/py0;)V", "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "Lmd0/py0;", "getFlightsInput", "()Lmd0/py0;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FareSheetButtonAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;
        private final FlightNaturalKeyInput flightsInput;

        @NotNull
        private final String sessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FareSheetButtonAction(@NotNull String sessionId, FlightNaturalKeyInput flightNaturalKeyInput) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
            this.flightsInput = flightNaturalKeyInput;
        }

        public final FlightNaturalKeyInput getFlightsInput() {
            return this.flightsInput;
        }

        @NotNull
        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$FlightModuleRenderFailed;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightModuleRenderFailed extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightModuleRenderFailed(@NotNull Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ FlightModuleRenderFailed copy$default(FlightModuleRenderFailed flightModuleRenderFailed, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                th4 = flightModuleRenderFailed.error;
            }
            return flightModuleRenderFailed.copy(th4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final FlightModuleRenderFailed copy(@NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new FlightModuleRenderFailed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightModuleRenderFailed) && Intrinsics.m123810e(this.error, ((FlightModuleRenderFailed) other).error);
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightModuleRenderFailed(error=" + this.error + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$ModuleRenderingFailed;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ModuleRenderingFailed extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModuleRenderingFailed(@NotNull Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ ModuleRenderingFailed copy$default(ModuleRenderingFailed moduleRenderingFailed, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                th4 = moduleRenderingFailed.error;
            }
            return moduleRenderingFailed.copy(th4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final ModuleRenderingFailed copy(@NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new ModuleRenderingFailed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ModuleRenderingFailed) && Intrinsics.m123810e(this.error, ((ModuleRenderingFailed) other).error);
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModuleRenderingFailed(error=" + this.error + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$RoomDetailsRoomUpdate;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "packageOfferID", "", "<init>", "(Ljava/lang/String;)V", "getPackageOfferID", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RoomDetailsRoomUpdate extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final String packageOfferID;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomDetailsRoomUpdate(@NotNull String packageOfferID) {
            super(null);
            Intrinsics.checkNotNullParameter(packageOfferID, "packageOfferID");
            this.packageOfferID = packageOfferID;
        }

        @NotNull
        public final String getPackageOfferID() {
            return this.packageOfferID;
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryDetailsLinkAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "Loy/c1$j0;", "linkAction", "<init>", "(Loy/c1$j0;)V", "Loy/c1$j0;", "getLinkAction", "()Loy/c1$j0;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SummaryDetailsLinkAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final LodgingCard.OnShoppingNavigateToURI linkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryDetailsLinkAction(@NotNull LodgingCard.OnShoppingNavigateToURI linkAction) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
        }

        @NotNull
        public final LodgingCard.OnShoppingNavigateToURI getLinkAction() {
            return this.linkAction;
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryFooterViewButtonAction;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "actionId", "", "misId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getMisId", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SummaryFooterViewButtonAction extends PackageDetailsPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final String actionId;

        @NotNull
        private final String misId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryFooterViewButtonAction(@NotNull String actionId, @NotNull String misId) {
            super(null);
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(misId, "misId");
            this.actionId = actionId;
            this.misId = misId;
        }

        @NotNull
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        public final String getMisId() {
            return this.misId;
        }
    }

    public /* synthetic */ PackageDetailsPageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackageDetailsPageEvent() {
    }
}
