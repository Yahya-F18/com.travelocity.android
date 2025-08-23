package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsIconAndLabel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lp32/c0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", "()Lmd0/sn3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/tn3;", "()Lmd0/tn3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.c0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SubText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    public SubText(@NotNull String text, sn3 sn3Var, tn3 tn3Var) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.theme = sn3Var;
        this.weight = tn3Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: b, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    /* renamed from: c, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubText)) {
            return false;
        }
        SubText subText = (SubText) other;
        return Intrinsics.m123810e(this.text, subText.text) && this.theme == subText.theme && this.weight == subText.weight;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        sn3 sn3Var = this.theme;
        int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        return iHashCode2 + (tn3Var != null ? tn3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SubText(text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ")";
    }
}
