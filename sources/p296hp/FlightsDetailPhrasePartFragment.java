package p296hp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.l81;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailPhrasePartFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lhp/i3;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lmd0/l81;", "styles", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.i3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailPhrasePartFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<l81> styles;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDetailPhrasePartFragment(@NotNull String text, @NotNull List<? extends l81> styles) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(styles, "styles");
        this.text = text;
        this.styles = styles;
    }

    @NotNull
    /* renamed from: a */
    public final List<l81> m96559a() {
        return this.styles;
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
        if (!(other instanceof FlightsDetailPhrasePartFragment)) {
            return false;
        }
        FlightsDetailPhrasePartFragment flightsDetailPhrasePartFragment = (FlightsDetailPhrasePartFragment) other;
        return Intrinsics.m123810e(this.text, flightsDetailPhrasePartFragment.text) && Intrinsics.m123810e(this.styles, flightsDetailPhrasePartFragment.styles);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.styles.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailPhrasePartFragment(text=" + this.text + ", styles=" + this.styles + ")";
    }
}
