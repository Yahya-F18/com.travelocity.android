package com.expedia.bookings.apollographql.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessagingCard.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/MessagingCard;", "Lma/m0;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;", "graphic", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;)Lcom/expedia/bookings/apollographql/fragment/MessagingCard;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;", "getGraphic", "Graphic", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MessagingCard implements InterfaceC46486m0 {
    private final Graphic graphic;
    private final String primary;
    private final List<String> secondaries;

    /* compiled from: MessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/MessagingCard$Graphic;", "", "__typename", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/apollographql/fragment/Icon;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Icon;)V", "get__typename", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/apollographql/fragment/Icon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Graphic {

        @NotNull
        private final String __typename;
        private final Icon icon;

        public Graphic(@NotNull String __typename, Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        public static /* synthetic */ Graphic copy$default(Graphic graphic, String str, Icon icon, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = graphic.__typename;
            }
            if ((i14 & 2) != 0) {
                icon = graphic.icon;
            }
            return graphic.copy(str, icon);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final Graphic copy(@NotNull String __typename, Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Graphic(__typename, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    public MessagingCard(String str, List<String> list, Graphic graphic) {
        this.primary = str;
        this.secondaries = list;
        this.graphic = graphic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessagingCard copy$default(MessagingCard messagingCard, String str, List list, Graphic graphic, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messagingCard.primary;
        }
        if ((i14 & 2) != 0) {
            list = messagingCard.secondaries;
        }
        if ((i14 & 4) != 0) {
            graphic = messagingCard.graphic;
        }
        return messagingCard.copy(str, list, graphic);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> component2() {
        return this.secondaries;
    }

    /* renamed from: component3, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    public final MessagingCard copy(String primary, List<String> secondaries, Graphic graphic) {
        return new MessagingCard(primary, secondaries, graphic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingCard)) {
            return false;
        }
        MessagingCard messagingCard = (MessagingCard) other;
        return Intrinsics.m123810e(this.primary, messagingCard.primary) && Intrinsics.m123810e(this.secondaries, messagingCard.secondaries) && Intrinsics.m123810e(this.graphic, messagingCard.graphic);
    }

    public final Graphic getGraphic() {
        return this.graphic;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Graphic graphic = this.graphic;
        return iHashCode2 + (graphic != null ? graphic.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingCard(primary=" + this.primary + ", secondaries=" + this.secondaries + ", graphic=" + this.graphic + ")";
    }
}
