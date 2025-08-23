package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCommunicationPreferenceUpdateInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/ut4;", "", "Lmd0/wt4;", "category", "Lma/w0;", "", "Lmd0/m30;", "selectedChannels", "<init>", "(Lmd0/wt4;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/wt4;", "()Lmd0/wt4;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ut4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileCommunicationPreferenceUpdateInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final wt4 category;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<m30>> selectedChannels;

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalProfileCommunicationPreferenceUpdateInput(@NotNull wt4 category, @NotNull AbstractC46506w0<? extends List<? extends m30>> selectedChannels) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(selectedChannels, "selectedChannels");
        this.category = category;
        this.selectedChannels = selectedChannels;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final wt4 getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<m30>> m159373b() {
        return this.selectedChannels;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCommunicationPreferenceUpdateInput)) {
            return false;
        }
        UniversalProfileCommunicationPreferenceUpdateInput universalProfileCommunicationPreferenceUpdateInput = (UniversalProfileCommunicationPreferenceUpdateInput) other;
        return this.category == universalProfileCommunicationPreferenceUpdateInput.category && Intrinsics.m123810e(this.selectedChannels, universalProfileCommunicationPreferenceUpdateInput.selectedChannels);
    }

    public int hashCode() {
        return (this.category.hashCode() * 31) + this.selectedChannels.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCommunicationPreferenceUpdateInput(category=" + this.category + ", selectedChannels=" + this.selectedChannels + ")";
    }
}
