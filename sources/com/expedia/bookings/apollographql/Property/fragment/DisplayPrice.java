package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DisplayPrice.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;", "disclaimer", "Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;", AppsFlyerConstants.PRICE, "", "role", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;", "component3", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;", "getDisclaimer", "Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;", "getPrice", "Ljava/lang/String;", "getRole", "Disclaimer", "Price", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DisplayPrice implements InterfaceC46486m0 {
    private final Disclaimer disclaimer;

    @NotNull
    private final Price price;

    @NotNull
    private final String role;

    /* compiled from: DisplayPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Disclaimer;", "", "content", "", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getContent", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Disclaimer {

        @NotNull
        private final List<String> content;
        private final String title;

        public Disclaimer(@NotNull List<String> content, String str) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            this.title = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Disclaimer copy$default(Disclaimer disclaimer, List list, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = disclaimer.content;
            }
            if ((i14 & 2) != 0) {
                str = disclaimer.title;
            }
            return disclaimer.copy(list, str);
        }

        @NotNull
        public final List<String> component1() {
            return this.content;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Disclaimer copy(@NotNull List<String> content, String title) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new Disclaimer(content, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.content, disclaimer.content) && Intrinsics.m123810e(this.title, disclaimer.title);
        }

        @NotNull
        public final List<String> getContent() {
            return this.content;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.content.hashCode() * 31;
            String str = this.title;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Disclaimer(content=" + this.content + ", title=" + this.title + ")";
        }
    }

    /* compiled from: DisplayPrice.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/DisplayPrice$Price;", "", "formatted", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFormatted", "()Ljava/lang/String;", "getAccessibilityLabel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Price {
        private final String accessibilityLabel;

        @NotNull
        private final String formatted;

        public Price(@NotNull String formatted, String str) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
            this.accessibilityLabel = str;
        }

        public static /* synthetic */ Price copy$default(Price price, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = price.formatted;
            }
            if ((i14 & 2) != 0) {
                str2 = price.accessibilityLabel;
            }
            return price.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        /* renamed from: component2, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        public final Price copy(@NotNull String formatted, String accessibilityLabel) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            return new Price(formatted, accessibilityLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.formatted, price.formatted) && Intrinsics.m123810e(this.accessibilityLabel, price.accessibilityLabel);
        }

        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        public final String getFormatted() {
            return this.formatted;
        }

        public int hashCode() {
            int iHashCode = this.formatted.hashCode() * 31;
            String str = this.accessibilityLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Price(formatted=" + this.formatted + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    public DisplayPrice(Disclaimer disclaimer, @NotNull Price price, @NotNull String role) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(role, "role");
        this.disclaimer = disclaimer;
        this.price = price;
        this.role = role;
    }

    public static /* synthetic */ DisplayPrice copy$default(DisplayPrice displayPrice, Disclaimer disclaimer, Price price, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            disclaimer = displayPrice.disclaimer;
        }
        if ((i14 & 2) != 0) {
            price = displayPrice.price;
        }
        if ((i14 & 4) != 0) {
            str = displayPrice.role;
        }
        return displayPrice.copy(disclaimer, price, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    @NotNull
    public final DisplayPrice copy(Disclaimer disclaimer, @NotNull Price price, @NotNull String role) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(role, "role");
        return new DisplayPrice(disclaimer, price, role);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayPrice)) {
            return false;
        }
        DisplayPrice displayPrice = (DisplayPrice) other;
        return Intrinsics.m123810e(this.disclaimer, displayPrice.disclaimer) && Intrinsics.m123810e(this.price, displayPrice.price) && Intrinsics.m123810e(this.role, displayPrice.role);
    }

    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final String getRole() {
        return this.role;
    }

    public int hashCode() {
        Disclaimer disclaimer = this.disclaimer;
        return ((((disclaimer == null ? 0 : disclaimer.hashCode()) * 31) + this.price.hashCode()) * 31) + this.role.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisplayPrice(disclaimer=" + this.disclaimer + ", price=" + this.price + ", role=" + this.role + ")";
    }
}
