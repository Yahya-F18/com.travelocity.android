package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kr2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardinalTemplate.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lge/a;", "Lma/m0;", "Lmd0/kr2;", "category", "", "template", "<init>", "(Lmd0/kr2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/kr2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/kr2;", "e", "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CardinalTemplate implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final kr2 category;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String template;

    public CardinalTemplate(@NotNull kr2 category, @NotNull String template) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(template, "template");
        this.category = category;
        this.template = template;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final kr2 getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardinalTemplate)) {
            return false;
        }
        CardinalTemplate cardinalTemplate = (CardinalTemplate) other;
        return this.category == cardinalTemplate.category && Intrinsics.m123810e(this.template, cardinalTemplate.template);
    }

    public int hashCode() {
        return (this.category.hashCode() * 31) + this.template.hashCode();
    }

    @NotNull
    public String toString() {
        return "CardinalTemplate(category=" + this.category + ", template=" + this.template + ")";
    }
}
