package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.x30;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalCardFeaturedHeader.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Loo/q;", "Lma/m0;", "Lmd0/x30;", "tag", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lmd0/x30;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/x30;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/x30;", "e", "Ljava/lang/String;", "b", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.q, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalCardFeaturedHeader implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final x30 tag;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public ExperimentalCardFeaturedHeader(x30 x30Var, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.tag = x30Var;
        this.text = text;
    }

    /* renamed from: a, reason: from getter */
    public final x30 getTag() {
        return this.tag;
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
        if (!(other instanceof ExperimentalCardFeaturedHeader)) {
            return false;
        }
        ExperimentalCardFeaturedHeader experimentalCardFeaturedHeader = (ExperimentalCardFeaturedHeader) other;
        return this.tag == experimentalCardFeaturedHeader.tag && Intrinsics.m123810e(this.text, experimentalCardFeaturedHeader.text);
    }

    public int hashCode() {
        x30 x30Var = this.tag;
        return ((x30Var == null ? 0 : x30Var.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperimentalCardFeaturedHeader(tag=" + this.tag + ", text=" + this.text + ")";
    }
}
