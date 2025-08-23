package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightLivePriceDetail.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\f!+#$(75.\u001f13&B_\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001f\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b#\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b+\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Lrx/j0;", "Lma/m0;", "", "Lrx/j0$b;", "displayAnalyticsList", "Lrx/j0$h;", "onClickAnalyticsList", "Lrx/j0$e;", "lastSeenPriceLabel", "Lrx/j0$f;", "livePriceLabel", "Lrx/j0$g;", "livePriceUnavailableLabel", "Lrx/j0$l;", "seenAction", "", "subscriptionId", "Lrx/j0$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/util/List;Ljava/util/List;Lrx/j0$e;Lrx/j0$f;Lrx/j0$g;Lrx/j0$l;Ljava/lang/String;Lrx/j0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PhoneLaunchActivity.TAG, "Lrx/j0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/j0$e;", "g", "Lrx/j0$f;", "()Lrx/j0$f;", "h", "Lrx/j0$g;", "()Lrx/j0$g;", "i", "Lrx/j0$l;", "()Lrx/j0$l;", "j", "Ljava/lang/String;", "k", "Lrx/j0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/j0$a;", "l", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.j0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightLivePriceDetail implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalyticsList> displayAnalyticsList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<OnClickAnalyticsList> onClickAnalyticsList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LastSeenPriceLabel lastSeenPriceLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LivePriceLabel livePriceLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final LivePriceUnavailableLabel livePriceUnavailableLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SeenAction seenAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Accessibility accessibility;

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j0$a;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public Accessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.__typename, accessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, accessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/j0$b;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$b, reason: from toString */
    public static final /* data */ class DisplayAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        public DisplayAnalyticsList(@NotNull String referrerId, @NotNull String event) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(event, "event");
            this.referrerId = referrerId;
            this.event = event;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayAnalyticsList)) {
                return false;
            }
            DisplayAnalyticsList displayAnalyticsList = (DisplayAnalyticsList) other;
            return Intrinsics.m123810e(this.referrerId, displayAnalyticsList.referrerId) && Intrinsics.m123810e(this.event, displayAnalyticsList.event);
        }

        public int hashCode() {
            return (this.referrerId.hashCode() * 31) + this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalyticsList(referrerId=" + this.referrerId + ", event=" + this.event + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lrx/j0$c;", "", "", "id", "token", "title", "Lmd0/wh1;", "theme", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/wh1;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/wh1;", "()Lmd0/wh1;", "Lmd0/uh1;", "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$c, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon1(@NotNull String id4, @NotNull String token, String str, wh1 wh1Var, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
            this.title = str;
            this.theme = wh1Var;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.id, icon1.id) && Intrinsics.m123810e(this.token, icon1.token) && Intrinsics.m123810e(this.title, icon1.title) && this.theme == icon1.theme && this.size == icon1.size;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.token.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            int iHashCode3 = (iHashCode2 + (wh1Var == null ? 0 : wh1Var.hashCode())) * 31;
            uh1 uh1Var = this.size;
            return iHashCode3 + (uh1Var != null ? uh1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon1(id=" + this.id + ", token=" + this.token + ", title=" + this.title + ", theme=" + this.theme + ", size=" + this.size + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lrx/j0$d;", "", "", "id", "token", "title", "Lmd0/wh1;", "theme", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/wh1;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/wh1;", "()Lmd0/wh1;", "Lmd0/uh1;", "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon(@NotNull String id4, @NotNull String token, String str, wh1 wh1Var, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
            this.title = str;
            this.theme = wh1Var;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.title, icon.title) && this.theme == icon.theme && this.size == icon.size;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.token.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            int iHashCode3 = (iHashCode2 + (wh1Var == null ? 0 : wh1Var.hashCode())) * 31;
            uh1 uh1Var = this.size;
            return iHashCode3 + (uh1Var != null ? uh1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ", token=" + this.token + ", title=" + this.title + ", theme=" + this.theme + ", size=" + this.size + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/j0$e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$e, reason: from toString */
    public static final /* data */ class LastSeenPriceLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public LastSeenPriceLabel(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LastSeenPriceLabel) && Intrinsics.m123810e(this.text, ((LastSeenPriceLabel) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "LastSeenPriceLabel(text=" + this.text + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lrx/j0$f;", "", "", "__typename", "Lrx/j0$i;", "onEGDSIconText", "Lrx/j0$j;", "onEGDSStylizedText", "Lrx/j0$k;", "onEGDSText", "<init>", "(Ljava/lang/String;Lrx/j0$i;Lrx/j0$j;Lrx/j0$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lrx/j0$i;", "()Lrx/j0$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrx/j0$j;", "()Lrx/j0$j;", "Lrx/j0$k;", "()Lrx/j0$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$f, reason: from toString */
    public static final /* data */ class LivePriceLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSIconText onEGDSIconText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSStylizedText onEGDSStylizedText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSText onEGDSText;

        public LivePriceLabel(@NotNull String __typename, OnEGDSIconText onEGDSIconText, OnEGDSStylizedText onEGDSStylizedText, @NotNull OnEGDSText onEGDSText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSText, "onEGDSText");
            this.__typename = __typename;
            this.onEGDSIconText = onEGDSIconText;
            this.onEGDSStylizedText = onEGDSStylizedText;
            this.onEGDSText = onEGDSText;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSIconText getOnEGDSIconText() {
            return this.onEGDSIconText;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSStylizedText getOnEGDSStylizedText() {
            return this.onEGDSStylizedText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final OnEGDSText getOnEGDSText() {
            return this.onEGDSText;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LivePriceLabel)) {
                return false;
            }
            LivePriceLabel livePriceLabel = (LivePriceLabel) other;
            return Intrinsics.m123810e(this.__typename, livePriceLabel.__typename) && Intrinsics.m123810e(this.onEGDSIconText, livePriceLabel.onEGDSIconText) && Intrinsics.m123810e(this.onEGDSStylizedText, livePriceLabel.onEGDSStylizedText) && Intrinsics.m123810e(this.onEGDSText, livePriceLabel.onEGDSText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSIconText onEGDSIconText = this.onEGDSIconText;
            int iHashCode2 = (iHashCode + (onEGDSIconText == null ? 0 : onEGDSIconText.hashCode())) * 31;
            OnEGDSStylizedText onEGDSStylizedText = this.onEGDSStylizedText;
            return ((iHashCode2 + (onEGDSStylizedText != null ? onEGDSStylizedText.hashCode() : 0)) * 31) + this.onEGDSText.hashCode();
        }

        @NotNull
        public String toString() {
            return "LivePriceLabel(__typename=" + this.__typename + ", onEGDSIconText=" + this.onEGDSIconText + ", onEGDSStylizedText=" + this.onEGDSStylizedText + ", onEGDSText=" + this.onEGDSText + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j0$g;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrx/j0$c;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lrx/j0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/j0$c;", "()Lrx/j0$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$g, reason: from toString */
    public static final /* data */ class LivePriceUnavailableLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon1 icon;

        public LivePriceUnavailableLabel(@NotNull String text, @NotNull Icon1 icon) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.text = text;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LivePriceUnavailableLabel)) {
                return false;
            }
            LivePriceUnavailableLabel livePriceUnavailableLabel = (LivePriceUnavailableLabel) other;
            return Intrinsics.m123810e(this.text, livePriceUnavailableLabel.text) && Intrinsics.m123810e(this.icon, livePriceUnavailableLabel.icon);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LivePriceUnavailableLabel(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/j0$h;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$h, reason: from toString */
    public static final /* data */ class OnClickAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public OnClickAnalyticsList(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClickAnalyticsList)) {
                return false;
            }
            OnClickAnalyticsList onClickAnalyticsList = (OnClickAnalyticsList) other;
            return Intrinsics.m123810e(this.linkName, onClickAnalyticsList.linkName) && Intrinsics.m123810e(this.referrerId, onClickAnalyticsList.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClickAnalyticsList(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j0$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrx/j0$d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lrx/j0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/j0$d;", "()Lrx/j0$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$i, reason: from toString */
    public static final /* data */ class OnEGDSIconText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public OnEGDSIconText(@NotNull String text, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.text = text;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSIconText)) {
                return false;
            }
            OnEGDSIconText onEGDSIconText = (OnEGDSIconText) other;
            return Intrinsics.m123810e(this.text, onEGDSIconText.text) && Intrinsics.m123810e(this.icon, onEGDSIconText.icon);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSIconText(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/j0$j;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$j, reason: from toString */
    public static final /* data */ class OnEGDSStylizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSStylizedText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSStylizedText) && Intrinsics.m123810e(this.text, ((OnEGDSStylizedText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStylizedText(text=" + this.text + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/j0$k;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$k, reason: from toString */
    public static final /* data */ class OnEGDSText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSText) && Intrinsics.m123810e(this.text, ((OnEGDSText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSText(text=" + this.text + ")";
        }
    }

    /* compiled from: APIPriceInsightLivePriceDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lrx/j0$l;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "priceValue", "subscriptionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j0$l, reason: from toString */
    public static final /* data */ class SeenAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String priceValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subscriptionId;

        public SeenAction(String str, @NotNull String priceValue, @NotNull String subscriptionId) {
            Intrinsics.checkNotNullParameter(priceValue, "priceValue");
            Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
            this.accessibility = str;
            this.priceValue = priceValue;
            this.subscriptionId = subscriptionId;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPriceValue() {
            return this.priceValue;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubscriptionId() {
            return this.subscriptionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeenAction)) {
                return false;
            }
            SeenAction seenAction = (SeenAction) other;
            return Intrinsics.m123810e(this.accessibility, seenAction.accessibility) && Intrinsics.m123810e(this.priceValue, seenAction.priceValue) && Intrinsics.m123810e(this.subscriptionId, seenAction.subscriptionId);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.priceValue.hashCode()) * 31) + this.subscriptionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeenAction(accessibility=" + this.accessibility + ", priceValue=" + this.priceValue + ", subscriptionId=" + this.subscriptionId + ")";
        }
    }

    public APIPriceInsightLivePriceDetail(List<DisplayAnalyticsList> list, List<OnClickAnalyticsList> list2, LastSeenPriceLabel lastSeenPriceLabel, LivePriceLabel livePriceLabel, LivePriceUnavailableLabel livePriceUnavailableLabel, SeenAction seenAction, @NotNull String subscriptionId, @NotNull Accessibility accessibility) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.displayAnalyticsList = list;
        this.onClickAnalyticsList = list2;
        this.lastSeenPriceLabel = lastSeenPriceLabel;
        this.livePriceLabel = livePriceLabel;
        this.livePriceUnavailableLabel = livePriceUnavailableLabel;
        this.seenAction = seenAction;
        this.subscriptionId = subscriptionId;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b */
    public final List<DisplayAnalyticsList> m208402b() {
        return this.displayAnalyticsList;
    }

    /* renamed from: c, reason: from getter */
    public final LastSeenPriceLabel getLastSeenPriceLabel() {
        return this.lastSeenPriceLabel;
    }

    /* renamed from: d, reason: from getter */
    public final LivePriceLabel getLivePriceLabel() {
        return this.livePriceLabel;
    }

    /* renamed from: e, reason: from getter */
    public final LivePriceUnavailableLabel getLivePriceUnavailableLabel() {
        return this.livePriceUnavailableLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightLivePriceDetail)) {
            return false;
        }
        APIPriceInsightLivePriceDetail aPIPriceInsightLivePriceDetail = (APIPriceInsightLivePriceDetail) other;
        return Intrinsics.m123810e(this.displayAnalyticsList, aPIPriceInsightLivePriceDetail.displayAnalyticsList) && Intrinsics.m123810e(this.onClickAnalyticsList, aPIPriceInsightLivePriceDetail.onClickAnalyticsList) && Intrinsics.m123810e(this.lastSeenPriceLabel, aPIPriceInsightLivePriceDetail.lastSeenPriceLabel) && Intrinsics.m123810e(this.livePriceLabel, aPIPriceInsightLivePriceDetail.livePriceLabel) && Intrinsics.m123810e(this.livePriceUnavailableLabel, aPIPriceInsightLivePriceDetail.livePriceUnavailableLabel) && Intrinsics.m123810e(this.seenAction, aPIPriceInsightLivePriceDetail.seenAction) && Intrinsics.m123810e(this.subscriptionId, aPIPriceInsightLivePriceDetail.subscriptionId) && Intrinsics.m123810e(this.accessibility, aPIPriceInsightLivePriceDetail.accessibility);
    }

    /* renamed from: f */
    public final List<OnClickAnalyticsList> m208406f() {
        return this.onClickAnalyticsList;
    }

    /* renamed from: g, reason: from getter */
    public final SeenAction getSeenAction() {
        return this.seenAction;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        List<DisplayAnalyticsList> list = this.displayAnalyticsList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<OnClickAnalyticsList> list2 = this.onClickAnalyticsList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        LastSeenPriceLabel lastSeenPriceLabel = this.lastSeenPriceLabel;
        int iHashCode3 = (iHashCode2 + (lastSeenPriceLabel == null ? 0 : lastSeenPriceLabel.hashCode())) * 31;
        LivePriceLabel livePriceLabel = this.livePriceLabel;
        int iHashCode4 = (iHashCode3 + (livePriceLabel == null ? 0 : livePriceLabel.hashCode())) * 31;
        LivePriceUnavailableLabel livePriceUnavailableLabel = this.livePriceUnavailableLabel;
        int iHashCode5 = (iHashCode4 + (livePriceUnavailableLabel == null ? 0 : livePriceUnavailableLabel.hashCode())) * 31;
        SeenAction seenAction = this.seenAction;
        return ((((iHashCode5 + (seenAction != null ? seenAction.hashCode() : 0)) * 31) + this.subscriptionId.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightLivePriceDetail(displayAnalyticsList=" + this.displayAnalyticsList + ", onClickAnalyticsList=" + this.onClickAnalyticsList + ", lastSeenPriceLabel=" + this.lastSeenPriceLabel + ", livePriceLabel=" + this.livePriceLabel + ", livePriceUnavailableLabel=" + this.livePriceUnavailableLabel + ", seenAction=" + this.seenAction + ", subscriptionId=" + this.subscriptionId + ", accessibility=" + this.accessibility + ")";
    }
}
