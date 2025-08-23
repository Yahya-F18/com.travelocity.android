package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ly12/j;", "", "", "showAsList", "", "", "texts", "<init>", "(ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Descriptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showAsList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> texts;

    public Descriptions(boolean z14, @NotNull List<String> texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.showAsList = z14;
        this.texts = texts;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowAsList() {
        return this.showAsList;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m266347b() {
        return this.texts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Descriptions)) {
            return false;
        }
        Descriptions descriptions = (Descriptions) other;
        return this.showAsList == descriptions.showAsList && Intrinsics.m123810e(this.texts, descriptions.texts);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.showAsList) * 31) + this.texts.hashCode();
    }

    @NotNull
    public String toString() {
        return "Descriptions(showAsList=" + this.showAsList + ", texts=" + this.texts + ")";
    }
}
