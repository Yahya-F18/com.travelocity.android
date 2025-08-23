package p296hp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.bm0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailEgdsTextFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001dB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lhp/j1;", "Lma/m0;", "", "__typename", "Lhp/j1$a;", "onEGDSPlainText", "Lhp/j1$b;", "onEGDSStylizedText", "<init>", "(Ljava/lang/String;Lhp/j1$a;Lhp/j1$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lhp/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhp/j1$a;", PhoneLaunchActivity.TAG, "Lhp/j1$b;", "b", "()Lhp/j1$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.j1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailEgdsTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSPlainText onEGDSPlainText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSStylizedText onEGDSStylizedText;

    /* compiled from: FlightsDetailEgdsTextFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lhp/j1$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.j1$a, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSPlainText(@NotNull String text) {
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
            return (other instanceof OnEGDSPlainText) && Intrinsics.m123810e(this.text, ((OnEGDSPlainText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsDetailEgdsTextFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0019\u0010\u000e¨\u0006\""}, m122960d2 = {"Lhp/j1$b;", "", "Lmd0/bm0;", "decorative", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "stylizedSize", "<init>", "(Lmd0/bm0;Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/bm0;", "()Lmd0/bm0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/sn3;", "d", "()Lmd0/sn3;", "Lmd0/tn3;", "e", "()Lmd0/tn3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.j1$b, reason: from toString */
    public static final /* data */ class OnEGDSStylizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final bm0 decorative;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String stylizedSize;

        public OnEGDSStylizedText(bm0 bm0Var, @NotNull String text, sn3 sn3Var, tn3 tn3Var, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.decorative = bm0Var;
            this.text = text;
            this.theme = sn3Var;
            this.weight = tn3Var;
            this.stylizedSize = str;
        }

        /* renamed from: a, reason: from getter */
        public final bm0 getDecorative() {
            return this.decorative;
        }

        /* renamed from: b, reason: from getter */
        public final String getStylizedSize() {
            return this.stylizedSize;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        /* renamed from: e, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSStylizedText)) {
                return false;
            }
            OnEGDSStylizedText onEGDSStylizedText = (OnEGDSStylizedText) other;
            return this.decorative == onEGDSStylizedText.decorative && Intrinsics.m123810e(this.text, onEGDSStylizedText.text) && this.theme == onEGDSStylizedText.theme && this.weight == onEGDSStylizedText.weight && Intrinsics.m123810e(this.stylizedSize, onEGDSStylizedText.stylizedSize);
        }

        public int hashCode() {
            bm0 bm0Var = this.decorative;
            int iHashCode = (((bm0Var == null ? 0 : bm0Var.hashCode()) * 31) + this.text.hashCode()) * 31;
            sn3 sn3Var = this.theme;
            int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
            tn3 tn3Var = this.weight;
            int iHashCode3 = (iHashCode2 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
            String str = this.stylizedSize;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSStylizedText(decorative=" + this.decorative + ", text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", stylizedSize=" + this.stylizedSize + ")";
        }
    }

    public FlightsDetailEgdsTextFragment(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText, OnEGDSStylizedText onEGDSStylizedText) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSPlainText = onEGDSPlainText;
        this.onEGDSStylizedText = onEGDSStylizedText;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSPlainText getOnEGDSPlainText() {
        return this.onEGDSPlainText;
    }

    /* renamed from: b, reason: from getter */
    public final OnEGDSStylizedText getOnEGDSStylizedText() {
        return this.onEGDSStylizedText;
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
        if (!(other instanceof FlightsDetailEgdsTextFragment)) {
            return false;
        }
        FlightsDetailEgdsTextFragment flightsDetailEgdsTextFragment = (FlightsDetailEgdsTextFragment) other;
        return Intrinsics.m123810e(this.__typename, flightsDetailEgdsTextFragment.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, flightsDetailEgdsTextFragment.onEGDSPlainText) && Intrinsics.m123810e(this.onEGDSStylizedText, flightsDetailEgdsTextFragment.onEGDSStylizedText);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
        int iHashCode2 = (iHashCode + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode())) * 31;
        OnEGDSStylizedText onEGDSStylizedText = this.onEGDSStylizedText;
        return iHashCode2 + (onEGDSStylizedText != null ? onEGDSStylizedText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailEgdsTextFragment(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ", onEGDSStylizedText=" + this.onEGDSStylizedText + ")";
    }
}
