package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003JK\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u000eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, m122960d2 = {"Lcom/expedia/cars/data/details/PriceDetails;", "", "breakupSection", "", "Lcom/expedia/cars/data/details/BreakupSection;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "Lcom/expedia/cars/data/details/Action;", "closeIcon", "Lcom/expedia/cars/data/details/Icon;", "priceDetailsButton", "Lcom/expedia/cars/data/details/CarActionableItem;", OTUXParamsKeys.OT_UX_SUMMARY, "Lcom/expedia/cars/data/details/Summary;", "title", "", "<init>", "(Ljava/util/List;Lcom/expedia/cars/data/details/Action;Lcom/expedia/cars/data/details/Icon;Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/Summary;Ljava/lang/String;)V", "getBreakupSection", "()Ljava/util/List;", "getCloseAction", "()Lcom/expedia/cars/data/details/Action;", "getCloseIcon", "()Lcom/expedia/cars/data/details/Icon;", "getPriceDetailsButton", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getSummary", "()Lcom/expedia/cars/data/details/Summary;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDetails {
    public static final int $stable = 8;

    @NotNull
    private final List<BreakupSection> breakupSection;

    @NotNull
    private final Action closeAction;

    @NotNull
    private final Icon closeIcon;

    @NotNull
    private final CarActionableItem priceDetailsButton;

    @NotNull
    private final Summary summary;

    @NotNull
    private final String title;

    public PriceDetails(@NotNull List<BreakupSection> breakupSection, @NotNull Action closeAction, @NotNull Icon closeIcon, @NotNull CarActionableItem priceDetailsButton, @NotNull Summary summary, @NotNull String title) {
        Intrinsics.checkNotNullParameter(breakupSection, "breakupSection");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
        Intrinsics.checkNotNullParameter(priceDetailsButton, "priceDetailsButton");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(title, "title");
        this.breakupSection = breakupSection;
        this.closeAction = closeAction;
        this.closeIcon = closeIcon;
        this.priceDetailsButton = priceDetailsButton;
        this.summary = summary;
        this.title = title;
    }

    public static /* synthetic */ PriceDetails copy$default(PriceDetails priceDetails, List list, Action action, Icon icon, CarActionableItem carActionableItem, Summary summary, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = priceDetails.breakupSection;
        }
        if ((i14 & 2) != 0) {
            action = priceDetails.closeAction;
        }
        if ((i14 & 4) != 0) {
            icon = priceDetails.closeIcon;
        }
        if ((i14 & 8) != 0) {
            carActionableItem = priceDetails.priceDetailsButton;
        }
        if ((i14 & 16) != 0) {
            summary = priceDetails.summary;
        }
        if ((i14 & 32) != 0) {
            str = priceDetails.title;
        }
        Summary summary2 = summary;
        String str2 = str;
        return priceDetails.copy(list, action, icon, carActionableItem, summary2, str2);
    }

    @NotNull
    public final List<BreakupSection> component1() {
        return this.breakupSection;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Action getCloseAction() {
        return this.closeAction;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Icon getCloseIcon() {
        return this.closeIcon;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CarActionableItem getPriceDetailsButton() {
        return this.priceDetailsButton;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final PriceDetails copy(@NotNull List<BreakupSection> breakupSection, @NotNull Action closeAction, @NotNull Icon closeIcon, @NotNull CarActionableItem priceDetailsButton, @NotNull Summary summary, @NotNull String title) {
        Intrinsics.checkNotNullParameter(breakupSection, "breakupSection");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
        Intrinsics.checkNotNullParameter(priceDetailsButton, "priceDetailsButton");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PriceDetails(breakupSection, closeAction, closeIcon, priceDetailsButton, summary, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetails)) {
            return false;
        }
        PriceDetails priceDetails = (PriceDetails) other;
        return Intrinsics.m123810e(this.breakupSection, priceDetails.breakupSection) && Intrinsics.m123810e(this.closeAction, priceDetails.closeAction) && Intrinsics.m123810e(this.closeIcon, priceDetails.closeIcon) && Intrinsics.m123810e(this.priceDetailsButton, priceDetails.priceDetailsButton) && Intrinsics.m123810e(this.summary, priceDetails.summary) && Intrinsics.m123810e(this.title, priceDetails.title);
    }

    @NotNull
    public final List<BreakupSection> getBreakupSection() {
        return this.breakupSection;
    }

    @NotNull
    public final Action getCloseAction() {
        return this.closeAction;
    }

    @NotNull
    public final Icon getCloseIcon() {
        return this.closeIcon;
    }

    @NotNull
    public final CarActionableItem getPriceDetailsButton() {
        return this.priceDetailsButton;
    }

    @NotNull
    public final Summary getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.breakupSection.hashCode() * 31) + this.closeAction.hashCode()) * 31) + this.closeIcon.hashCode()) * 31) + this.priceDetailsButton.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDetails(breakupSection=" + this.breakupSection + ", closeAction=" + this.closeAction + ", closeIcon=" + this.closeIcon + ", priceDetailsButton=" + this.priceDetailsButton + ", summary=" + this.summary + ", title=" + this.title + ")";
    }
}
