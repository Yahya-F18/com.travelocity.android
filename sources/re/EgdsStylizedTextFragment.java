package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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

/* compiled from: EgdsStylizedTextFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lre/fu;", "Lma/m0;", "", "size", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/bm0;", "decorative", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;Lmd0/bm0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lmd0/sn3;", "()Lmd0/sn3;", "g", "Lmd0/tn3;", "()Lmd0/tn3;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Lmd0/bm0;", "b", "()Lmd0/bm0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.fu, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsStylizedTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String size;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final bm0 decorative;

    public EgdsStylizedTextFragment(String str, @NotNull String text, sn3 sn3Var, tn3 tn3Var, String str2, bm0 bm0Var) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.size = str;
        this.text = text;
        this.theme = sn3Var;
        this.weight = tn3Var;
        this.accessibility = str2;
        this.decorative = bm0Var;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final bm0 getDecorative() {
        return this.decorative;
    }

    /* renamed from: c, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: e, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsStylizedTextFragment)) {
            return false;
        }
        EgdsStylizedTextFragment egdsStylizedTextFragment = (EgdsStylizedTextFragment) other;
        return Intrinsics.m123810e(this.size, egdsStylizedTextFragment.size) && Intrinsics.m123810e(this.text, egdsStylizedTextFragment.text) && this.theme == egdsStylizedTextFragment.theme && this.weight == egdsStylizedTextFragment.weight && Intrinsics.m123810e(this.accessibility, egdsStylizedTextFragment.accessibility) && this.decorative == egdsStylizedTextFragment.decorative;
    }

    /* renamed from: f, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    public int hashCode() {
        String str = this.size;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31;
        sn3 sn3Var = this.theme;
        int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        int iHashCode3 = (iHashCode2 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        bm0 bm0Var = this.decorative;
        return iHashCode4 + (bm0Var != null ? bm0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsStylizedTextFragment(size=" + this.size + ", text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", accessibility=" + this.accessibility + ", decorative=" + this.decorative + ")";
    }
}
