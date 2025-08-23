package re;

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

/* compiled from: CreditCardStylizedText.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u000f¨\u0006("}, m122960d2 = {"Lre/oq;", "Lma/m0;", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/bm0;", "decorative", "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/bm0;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bm0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/bm0;", "g", "Lmd0/sn3;", "()Lmd0/sn3;", "h", "Lmd0/tn3;", "()Lmd0/tn3;", "i", "b", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.oq, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardStylizedText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final bm0 decorative;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String size;

    public CreditCardStylizedText(@NotNull String __typename, @NotNull String text, bm0 bm0Var, sn3 sn3Var, tn3 tn3Var, String str) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(text, "text");
        this.__typename = __typename;
        this.text = text;
        this.decorative = bm0Var;
        this.theme = sn3Var;
        this.weight = tn3Var;
        this.size = str;
    }

    /* renamed from: a, reason: from getter */
    public final bm0 getDecorative() {
        return this.decorative;
    }

    /* renamed from: b, reason: from getter */
    public final String getSize() {
        return this.size;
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
        if (!(other instanceof CreditCardStylizedText)) {
            return false;
        }
        CreditCardStylizedText creditCardStylizedText = (CreditCardStylizedText) other;
        return Intrinsics.m123810e(this.__typename, creditCardStylizedText.__typename) && Intrinsics.m123810e(this.text, creditCardStylizedText.text) && this.decorative == creditCardStylizedText.decorative && this.theme == creditCardStylizedText.theme && this.weight == creditCardStylizedText.weight && Intrinsics.m123810e(this.size, creditCardStylizedText.size);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31;
        bm0 bm0Var = this.decorative;
        int iHashCode2 = (iHashCode + (bm0Var == null ? 0 : bm0Var.hashCode())) * 31;
        sn3 sn3Var = this.theme;
        int iHashCode3 = (iHashCode2 + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        int iHashCode4 = (iHashCode3 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
        String str = this.size;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreditCardStylizedText(__typename=" + this.__typename + ", text=" + this.text + ", decorative=" + this.decorative + ", theme=" + this.theme + ", weight=" + this.weight + ", size=" + this.size + ")";
    }
}
