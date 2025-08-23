package p755xw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MishopUIFullscreenDialog2.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\t\u001a\u001e'*\"\u0018 \u001c$B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010)¨\u0006+"}, m122960d2 = {"Lxw/z0;", "Lma/m0;", "Lxw/z0$a;", "closeAnalytics", "Lxw/z0$b;", "content", "", "fillViewport", "Lxw/z0$h;", "toolbar", "Lxw/z0$i;", "trigger", "<init>", "(Lxw/z0$a;Lxw/z0$b;ZLxw/z0$h;Lxw/z0$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lxw/z0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxw/z0$a;", "e", "Lxw/z0$b;", "b", "()Lxw/z0$b;", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", "Lxw/z0$h;", "()Lxw/z0$h;", "h", "Lxw/z0$i;", "()Lxw/z0$i;", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.z0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class MishopUIFullscreenDialog2 implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAnalytics closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean fillViewport;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/z0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CloseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, closeAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxw/z0$b;", "", "", "Lxw/z0$c;", "elements", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> elements;

        public Content(@NotNull List<Element> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.elements = elements;
        }

        @NotNull
        /* renamed from: a */
        public final List<Element> m265143a() {
            return this.elements;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Content) && Intrinsics.m123810e(this.elements, ((Content) other).elements);
        }

        public int hashCode() {
            return this.elements.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(elements=" + this.elements + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxw/z0$c;", "", "", "__typename", "Lxw/z0$d;", "onMishopUIPricePresentation", "Lxw/z0$e;", "onMishopUIStrikeThroughPriceDisclaimer", "<init>", "(Ljava/lang/String;Lxw/z0$d;Lxw/z0$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxw/z0$d;", "()Lxw/z0$d;", "Lxw/z0$e;", "()Lxw/z0$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIPricePresentation onMishopUIPricePresentation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMishopUIStrikeThroughPriceDisclaimer onMishopUIStrikeThroughPriceDisclaimer;

        public Element(@NotNull String __typename, OnMishopUIPricePresentation onMishopUIPricePresentation, OnMishopUIStrikeThroughPriceDisclaimer onMishopUIStrikeThroughPriceDisclaimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIPricePresentation = onMishopUIPricePresentation;
            this.onMishopUIStrikeThroughPriceDisclaimer = onMishopUIStrikeThroughPriceDisclaimer;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIPricePresentation getOnMishopUIPricePresentation() {
            return this.onMishopUIPricePresentation;
        }

        /* renamed from: b, reason: from getter */
        public final OnMishopUIStrikeThroughPriceDisclaimer getOnMishopUIStrikeThroughPriceDisclaimer() {
            return this.onMishopUIStrikeThroughPriceDisclaimer;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.onMishopUIPricePresentation, element.onMishopUIPricePresentation) && Intrinsics.m123810e(this.onMishopUIStrikeThroughPriceDisclaimer, element.onMishopUIStrikeThroughPriceDisclaimer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIPricePresentation onMishopUIPricePresentation = this.onMishopUIPricePresentation;
            int iHashCode2 = (iHashCode + (onMishopUIPricePresentation == null ? 0 : onMishopUIPricePresentation.hashCode())) * 31;
            OnMishopUIStrikeThroughPriceDisclaimer onMishopUIStrikeThroughPriceDisclaimer = this.onMishopUIStrikeThroughPriceDisclaimer;
            return iHashCode2 + (onMishopUIStrikeThroughPriceDisclaimer != null ? onMishopUIStrikeThroughPriceDisclaimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", onMishopUIPricePresentation=" + this.onMishopUIPricePresentation + ", onMishopUIStrikeThroughPriceDisclaimer=" + this.onMishopUIStrikeThroughPriceDisclaimer + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxw/z0$d;", "", "Lxw/z0$f;", "pricePresentation", "<init>", "(Lxw/z0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxw/z0$f;", "()Lxw/z0$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$d, reason: from toString */
    public static final /* data */ class OnMishopUIPricePresentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricePresentation pricePresentation;

        public OnMishopUIPricePresentation(@NotNull PricePresentation pricePresentation) {
            Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
            this.pricePresentation = pricePresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PricePresentation getPricePresentation() {
            return this.pricePresentation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMishopUIPricePresentation) && Intrinsics.m123810e(this.pricePresentation, ((OnMishopUIPricePresentation) other).pricePresentation);
        }

        public int hashCode() {
            return this.pricePresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIPricePresentation(pricePresentation=" + this.pricePresentation + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lxw/z0$e;", "", "Lxw/z0$g;", TextNodeElement.JSON_PROPERTY_TEXT, "", "", "messageItems", "<init>", "(Lxw/z0$g;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxw/z0$g;", "b", "()Lxw/z0$g;", "getText$annotations", "()V", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$e, reason: from toString */
    public static final /* data */ class OnMishopUIStrikeThroughPriceDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Text text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> messageItems;

        public OnMishopUIStrikeThroughPriceDisclaimer(@NotNull Text text, @NotNull List<String> messageItems) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(messageItems, "messageItems");
            this.text = text;
            this.messageItems = messageItems;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m265148a() {
            return this.messageItems;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Text getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIStrikeThroughPriceDisclaimer)) {
                return false;
            }
            OnMishopUIStrikeThroughPriceDisclaimer onMishopUIStrikeThroughPriceDisclaimer = (OnMishopUIStrikeThroughPriceDisclaimer) other;
            return Intrinsics.m123810e(this.text, onMishopUIStrikeThroughPriceDisclaimer.text) && Intrinsics.m123810e(this.messageItems, onMishopUIStrikeThroughPriceDisclaimer.messageItems);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.messageItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIStrikeThroughPriceDisclaimer(text=" + this.text + ", messageItems=" + this.messageItems + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/z0$f;", "", "", "__typename", "Lrx/sc;", "pricePresentation", "<init>", "(Ljava/lang/String;Lrx/sc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/sc;", "()Lrx/sc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$f, reason: from toString */
    public static final /* data */ class PricePresentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p587rx.PricePresentation pricePresentation;

        public PricePresentation(@NotNull String __typename, @NotNull p587rx.PricePresentation pricePresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
            this.__typename = __typename;
            this.pricePresentation = pricePresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p587rx.PricePresentation getPricePresentation() {
            return this.pricePresentation;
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
            if (!(other instanceof PricePresentation)) {
                return false;
            }
            PricePresentation pricePresentation = (PricePresentation) other;
            return Intrinsics.m123810e(this.__typename, pricePresentation.__typename) && Intrinsics.m123810e(this.pricePresentation, pricePresentation.pricePresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePresentation(__typename=" + this.__typename + ", pricePresentation=" + this.pricePresentation + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/z0$g;", "", "", "__typename", "Lxw/h2;", "mishopUIText", "<init>", "(Ljava/lang/String;Lxw/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/h2;", "()Lxw/h2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$g, reason: from toString */
    public static final /* data */ class Text {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIText mishopUIText;

        public Text(@NotNull String __typename, @NotNull MishopUIText mishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIText, "mishopUIText");
            this.__typename = __typename;
            this.mishopUIText = mishopUIText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIText getMishopUIText() {
            return this.mishopUIText;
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
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.m123810e(this.__typename, text.__typename) && Intrinsics.m123810e(this.mishopUIText, text.mishopUIText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(__typename=" + this.__typename + ", mishopUIText=" + this.mishopUIText + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lxw/z0$h;", "", "", "iconLabel", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$h, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String iconLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public Toolbar(@NotNull String iconLabel, @NotNull String title) {
            Intrinsics.checkNotNullParameter(iconLabel, "iconLabel");
            Intrinsics.checkNotNullParameter(title, "title");
            this.iconLabel = iconLabel;
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getIconLabel() {
            return this.iconLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.iconLabel, toolbar.iconLabel) && Intrinsics.m123810e(this.title, toolbar.title);
        }

        public int hashCode() {
            return (this.iconLabel.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(iconLabel=" + this.iconLabel + ", title=" + this.title + ")";
        }
    }

    /* compiled from: MishopUIFullscreenDialog2.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/z0$i;", "", "", "__typename", "Lxw/a0;", "mishopUIDialogTrigger", "<init>", "(Ljava/lang/String;Lxw/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/a0;", "()Lxw/a0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.z0$i, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIDialogTrigger mishopUIDialogTrigger;

        public Trigger(@NotNull String __typename, @NotNull MishopUIDialogTrigger mishopUIDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIDialogTrigger, "mishopUIDialogTrigger");
            this.__typename = __typename;
            this.mishopUIDialogTrigger = mishopUIDialogTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIDialogTrigger getMishopUIDialogTrigger() {
            return this.mishopUIDialogTrigger;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.mishopUIDialogTrigger, trigger.mishopUIDialogTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIDialogTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", mishopUIDialogTrigger=" + this.mishopUIDialogTrigger + ")";
        }
    }

    public MishopUIFullscreenDialog2(@NotNull CloseAnalytics closeAnalytics, @NotNull Content content, boolean z14, @NotNull Toolbar toolbar, @NotNull Trigger trigger) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.closeAnalytics = closeAnalytics;
        this.content = content;
        this.fillViewport = z14;
        this.toolbar = toolbar;
        this.trigger = trigger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CloseAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getFillViewport() {
        return this.fillViewport;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MishopUIFullscreenDialog2)) {
            return false;
        }
        MishopUIFullscreenDialog2 mishopUIFullscreenDialog2 = (MishopUIFullscreenDialog2) other;
        return Intrinsics.m123810e(this.closeAnalytics, mishopUIFullscreenDialog2.closeAnalytics) && Intrinsics.m123810e(this.content, mishopUIFullscreenDialog2.content) && this.fillViewport == mishopUIFullscreenDialog2.fillViewport && Intrinsics.m123810e(this.toolbar, mishopUIFullscreenDialog2.toolbar) && Intrinsics.m123810e(this.trigger, mishopUIFullscreenDialog2.trigger);
    }

    public int hashCode() {
        return (((((((this.closeAnalytics.hashCode() * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.fillViewport)) * 31) + this.toolbar.hashCode()) * 31) + this.trigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "MishopUIFullscreenDialog2(closeAnalytics=" + this.closeAnalytics + ", content=" + this.content + ", fillViewport=" + this.fillViewport + ", toolbar=" + this.toolbar + ", trigger=" + this.trigger + ")";
    }
}
