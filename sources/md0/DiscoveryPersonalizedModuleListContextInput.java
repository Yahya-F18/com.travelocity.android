package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryPersonalizedModuleListContextInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lmd0/mi0;", "", "Lma/w0;", "", "", "dismissedCards", "useCaseId", "<init>", "(Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.mi0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DiscoveryPersonalizedModuleListContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> dismissedCards;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String useCaseId;

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryPersonalizedModuleListContextInput(@NotNull AbstractC46506w0<? extends List<String>> dismissedCards, @NotNull String useCaseId) {
        Intrinsics.checkNotNullParameter(dismissedCards, "dismissedCards");
        Intrinsics.checkNotNullParameter(useCaseId, "useCaseId");
        this.dismissedCards = dismissedCards;
        this.useCaseId = useCaseId;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<String>> m153863a() {
        return this.dismissedCards;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUseCaseId() {
        return this.useCaseId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryPersonalizedModuleListContextInput)) {
            return false;
        }
        DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput = (DiscoveryPersonalizedModuleListContextInput) other;
        return Intrinsics.m123810e(this.dismissedCards, discoveryPersonalizedModuleListContextInput.dismissedCards) && Intrinsics.m123810e(this.useCaseId, discoveryPersonalizedModuleListContextInput.useCaseId);
    }

    public int hashCode() {
        return (this.dismissedCards.hashCode() * 31) + this.useCaseId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryPersonalizedModuleListContextInput(dismissedCards=" + this.dismissedCards + ", useCaseId=" + this.useCaseId + ")";
    }

    public /* synthetic */ DiscoveryPersonalizedModuleListContextInput(AbstractC46506w0 abstractC46506w0, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str);
    }
}
