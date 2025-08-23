package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalInfoSectionDescriptions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Loo/u1;", "Lma/m0;", "", "showAsList", "", "", "texts", "<init>", "(ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.u1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalInfoSectionDescriptions implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showAsList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> texts;

    public ExperimentalInfoSectionDescriptions(boolean z14, List<String> list) {
        this.showAsList = z14;
        this.texts = list;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowAsList() {
        return this.showAsList;
    }

    /* renamed from: b */
    public final List<String> m181768b() {
        return this.texts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalInfoSectionDescriptions)) {
            return false;
        }
        ExperimentalInfoSectionDescriptions experimentalInfoSectionDescriptions = (ExperimentalInfoSectionDescriptions) other;
        return this.showAsList == experimentalInfoSectionDescriptions.showAsList && Intrinsics.m123810e(this.texts, experimentalInfoSectionDescriptions.texts);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showAsList) * 31;
        List<String> list = this.texts;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ExperimentalInfoSectionDescriptions(showAsList=" + this.showAsList + ", texts=" + this.texts + ")";
    }
}
