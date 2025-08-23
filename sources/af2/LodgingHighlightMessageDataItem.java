package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Laf2/n;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Laf2/o;", "type", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Laf2/o;Lmd0/tn3;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Laf2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Laf2/o;", "Lmd0/tn3;", "d", "()Lmd0/tn3;", "Lmd0/sn3;", "()Lmd0/sn3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingHighlightMessageDataItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC0788o type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final tn3 weight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final sn3 theme;

    public LodgingHighlightMessageDataItem(@NotNull String text, @NotNull EnumC0788o type, @NotNull tn3 weight, @NotNull sn3 theme) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.text = text;
        this.type = type;
        this.weight = weight;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC0788o getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingHighlightMessageDataItem)) {
            return false;
        }
        LodgingHighlightMessageDataItem lodgingHighlightMessageDataItem = (LodgingHighlightMessageDataItem) other;
        return Intrinsics.m123810e(this.text, lodgingHighlightMessageDataItem.text) && this.type == lodgingHighlightMessageDataItem.type && this.weight == lodgingHighlightMessageDataItem.weight && this.theme == lodgingHighlightMessageDataItem.theme;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.type.hashCode()) * 31) + this.weight.hashCode()) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingHighlightMessageDataItem(text=" + this.text + ", type=" + this.type + ", weight=" + this.weight + ", theme=" + this.theme + ")";
    }
}
