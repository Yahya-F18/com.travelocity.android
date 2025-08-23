package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSStylizedTextFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b\u0019\u0010\r¨\u0006#"}, m122960d2 = {"Lwr/h1;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lmd0/sn3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/sn3;", "g", "Lmd0/tn3;", "()Lmd0/tn3;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.h1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSStylizedTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public EGDSStylizedTextFragment(String str, @NotNull String text, sn3 sn3Var, tn3 tn3Var, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.accessibility = str;
        this.text = text;
        this.theme = sn3Var;
        this.weight = tn3Var;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: c, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    /* renamed from: d, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSStylizedTextFragment)) {
            return false;
        }
        EGDSStylizedTextFragment eGDSStylizedTextFragment = (EGDSStylizedTextFragment) other;
        return Intrinsics.m123810e(this.accessibility, eGDSStylizedTextFragment.accessibility) && Intrinsics.m123810e(this.text, eGDSStylizedTextFragment.text) && this.theme == eGDSStylizedTextFragment.theme && this.weight == eGDSStylizedTextFragment.weight && Intrinsics.m123810e(this.__typename, eGDSStylizedTextFragment.__typename);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31;
        sn3 sn3Var = this.theme;
        int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        return ((iHashCode2 + (tn3Var != null ? tn3Var.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSStylizedTextFragment(accessibility=" + this.accessibility + ", text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", __typename=" + this.__typename + ")";
    }
}
