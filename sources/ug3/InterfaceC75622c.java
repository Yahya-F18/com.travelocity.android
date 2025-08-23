package ug3;

import bt2.InterfaceC7003a;
import c02.AbstractC7318s;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import hq2.InterfaceC32732k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m02.InterfaceC45746d1;
import m02.InterfaceC45785n0;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import xs2.InterfaceC83952c;
import zs2.InterfaceC88504d;

/* compiled from: MerchandisingAction.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Lug3/c;", "", "i", PhoneLaunchActivity.TAG, "g", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "h", "l", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "Lug3/c$a;", "Lug3/c$b;", "Lug3/c$c;", "Lug3/c$d;", "Lug3/c$e;", "Lug3/c$f;", "Lug3/c$g;", "Lug3/c$h;", "Lug3/c$i;", "Lug3/c$j;", "Lug3/c$k;", "Lug3/c$l;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ug3.c */
/* loaded from: classes6.dex */
public interface InterfaceC75622c {

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$a;", "Lug3/c;", "Lc02/s;", "interaction", "<init>", "(Lc02/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc02/s;", "()Lc02/s;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$a, reason: from toString */
    public static final /* data */ class CollectionLodgingCarouselAction implements InterfaceC75622c {

        /* renamed from: b */
        public static final int f306315b = AbstractC7318s.f37963a;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC7318s interaction;

        public CollectionLodgingCarouselAction(@NotNull AbstractC7318s interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC7318s getInteraction() {
            return this.interaction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CollectionLodgingCarouselAction) && Intrinsics.m123810e(this.interaction, ((CollectionLodgingCarouselAction) other).interaction);
        }

        public int hashCode() {
            return this.interaction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionLodgingCarouselAction(interaction=" + this.interaction + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lug3/c$b;", "Lug3/c;", "Lfo/b$m;", "data", "Lc02/s;", "interaction", "", CarConstants.KEY_PAGE_IDENTIFIER, "<init>", "(Lfo/b$m;Lc02/s;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfo/b$m;", "()Lfo/b$m;", "b", "Lc02/s;", "()Lc02/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$b, reason: from toString */
    public static final /* data */ class CollectionLodgingListAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC7318s interaction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageIdentifier;

        public CollectionLodgingListAction(@NotNull CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data, @NotNull AbstractC7318s interaction, @NotNull String pageIdentifier) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
            this.data = data;
            this.interaction = interaction;
            this.pageIdentifier = pageIdentifier;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel getData() {
            return this.data;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC7318s getInteraction() {
            return this.interaction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageIdentifier() {
            return this.pageIdentifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionLodgingListAction)) {
                return false;
            }
            CollectionLodgingListAction collectionLodgingListAction = (CollectionLodgingListAction) other;
            return Intrinsics.m123810e(this.data, collectionLodgingListAction.data) && Intrinsics.m123810e(this.interaction, collectionLodgingListAction.interaction) && Intrinsics.m123810e(this.pageIdentifier, collectionLodgingListAction.pageIdentifier);
        }

        public int hashCode() {
            return (((this.data.hashCode() * 31) + this.interaction.hashCode()) * 31) + this.pageIdentifier.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionLodgingListAction(data=" + this.data + ", interaction=" + this.interaction + ", pageIdentifier=" + this.pageIdentifier + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$c;", "Lug3/c;", "Lxs2/c;", "interaction", "<init>", "(Lxs2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxs2/c;", "()Lxs2/c;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$c, reason: from toString */
    public static final /* data */ class ExperienceCardAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC83952c interaction;

        public ExperienceCardAction(@NotNull InterfaceC83952c interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC83952c getInteraction() {
            return this.interaction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperienceCardAction) && Intrinsics.m123810e(this.interaction, ((ExperienceCardAction) other).interaction);
        }

        public int hashCode() {
            return this.interaction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExperienceCardAction(interaction=" + this.interaction + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lug3/c$d;", "Lug3/c;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lug3/c$d$a;", "Lug3/c$d$b;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$d */
    public interface d extends InterfaceC75622c {

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lug3/c$d$a;", "Lug3/c$d;", "Ln02/a;", "event", "", CarConstants.KEY_PAGE_IDENTIFIER, "<init>", "(Ln02/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln02/a;", "()Ln02/a;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$d$a */
        public static final class a implements d {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC53526a event;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final String pageIdentifier;

            public a(@NotNull InterfaceC53526a event, @NotNull String pageIdentifier) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
                this.event = event;
                this.pageIdentifier = pageIdentifier;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final InterfaceC53526a getEvent() {
                return this.event;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getPageIdentifier() {
                return this.pageIdentifier;
            }
        }

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lug3/c$d$b;", "Lug3/c$d;", "Lm02/n0;", "interaction", "<init>", "(Lm02/n0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lm02/n0;", "()Lm02/n0;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$d$b */
        public static final class b implements d {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC45785n0 interaction;

            public b(@NotNull InterfaceC45785n0 interaction) {
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                this.interaction = interaction;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final InterfaceC45785n0 getInteraction() {
                return this.interaction;
            }
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$e;", "Lug3/c;", "Lzs2/d;", "action", "<init>", "(Lzs2/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzs2/d;", "()Lzs2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$e, reason: from toString */
    public static final /* data */ class HeroBannerAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC88504d action;

        public HeroBannerAction(@NotNull InterfaceC88504d action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC88504d getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HeroBannerAction) && Intrinsics.m123810e(this.action, ((HeroBannerAction) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeroBannerAction(action=" + this.action + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$f;", "Lug3/c;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "action", "<init>", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "()Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$f, reason: from toString */
    public static final /* data */ class LobSelectorAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final StorefrontAction action;

        public LobSelectorAction(@NotNull StorefrontAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StorefrontAction getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LobSelectorAction) && Intrinsics.m123810e(this.action, ((LobSelectorAction) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "LobSelectorAction(action=" + this.action + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\tB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lug3/c$g;", "Lug3/c;", "", "uri", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Lug3/c$g$a;", "Lug3/c$g$b;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$g */
    public static abstract class g implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata */
        public final String uri;

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lug3/c$g$a;", "Lug3/c$g;", "", "uri", "<init>", "(Ljava/lang/String;)V", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$g$a */
        public static final class a extends g {
            public a(String str) {
                super(str, null);
            }
        }

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lug3/c$g$b;", "Lug3/c$g;", "", "uri", "<init>", "(Ljava/lang/String;)V", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$g$b */
        public static final class b extends g {
            public b(String str) {
                super(str, null);
            }
        }

        public /* synthetic */ g(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public g(String str) {
            this.uri = str;
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lug3/c$h;", "Lug3/c;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lug3/c$h$a;", "Lug3/c$h$b;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$h */
    public interface h extends InterfaceC75622c {

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lug3/c$h$a;", "Lug3/c$h;", "Ln02/a;", "event", "", CarConstants.KEY_PAGE_IDENTIFIER, "<init>", "(Ln02/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln02/a;", "()Ln02/a;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$h$a */
        public static final class a implements h {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC53526a event;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final String pageIdentifier;

            public a(@NotNull InterfaceC53526a event, @NotNull String pageIdentifier) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
                this.event = event;
                this.pageIdentifier = pageIdentifier;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final InterfaceC53526a getEvent() {
                return this.event;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getPageIdentifier() {
                return this.pageIdentifier;
            }
        }

        /* compiled from: MerchandisingAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lug3/c$h$b;", "Lug3/c$h;", "Lm02/d1;", "interaction", "<init>", "(Lm02/d1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lm02/d1;", "()Lm02/d1;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ug3.c$h$b */
        public static final class b implements h {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC45746d1 interaction;

            public b(@NotNull InterfaceC45746d1 interaction) {
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                this.interaction = interaction;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final InterfaceC45746d1 getInteraction() {
                return this.interaction;
            }
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$i;", "Lug3/c;", "Lhq2/k;", "action", "<init>", "(Lhq2/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhq2/k;", "()Lhq2/k;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$i, reason: from toString */
    public static final /* data */ class ProductSearchFormAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC32732k action;

        public ProductSearchFormAction(@NotNull InterfaceC32732k action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC32732k getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductSearchFormAction) && Intrinsics.m123810e(this.action, ((ProductSearchFormAction) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductSearchFormAction(action=" + this.action + ")";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lug3/c$j;", "Lug3/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$j */
    public static final /* data */ class j implements InterfaceC75622c {

        /* renamed from: a */
        @NotNull
        public static final j f306331a = new j();

        public boolean equals(Object other) {
            return this == other || (other instanceof j);
        }

        public int hashCode() {
            return -1024575378;
        }

        @NotNull
        public String toString() {
            return "RetryAction";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lug3/c$k;", "Lug3/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$k */
    public static final /* data */ class k implements InterfaceC75622c {

        /* renamed from: a */
        @NotNull
        public static final k f306332a = new k();

        public boolean equals(Object other) {
            return this == other || (other instanceof k);
        }

        public int hashCode() {
            return -342275718;
        }

        @NotNull
        public String toString() {
            return "SignInButtonAction";
        }
    }

    /* compiled from: MerchandisingAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lug3/c$l;", "Lug3/c;", "Lbt2/a;", "action", "<init>", "(Lbt2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbt2/a;", "()Lbt2/a;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug3.c$l, reason: from toString */
    public static final /* data */ class TextAction implements InterfaceC75622c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC7003a action;

        public TextAction(@NotNull InterfaceC7003a action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC7003a getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextAction) && Intrinsics.m123810e(this.action, ((TextAction) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextAction(action=" + this.action + ")";
        }
    }
}
