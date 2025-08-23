package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCreationMetadataInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lmd0/yq3;", "", "Lma/w0;", "Lmd0/wq3;", "entryPoint", "", "itemId", "Lmd0/ir3;", "moveItemInput", "Lmd0/gz3;", "saveItemInput", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.yq3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripCreationMetadataInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<wq3> entryPoint;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripItemInput> moveItemInput;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsPlanInput> saveItemInput;

    public TripCreationMetadataInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<wq3> m162959a() {
        return this.entryPoint;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m162960b() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripItemInput> m162961c() {
        return this.moveItemInput;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<TripsPlanInput> m162962d() {
        return this.saveItemInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCreationMetadataInput)) {
            return false;
        }
        TripCreationMetadataInput tripCreationMetadataInput = (TripCreationMetadataInput) other;
        return Intrinsics.m123810e(this.entryPoint, tripCreationMetadataInput.entryPoint) && Intrinsics.m123810e(this.itemId, tripCreationMetadataInput.itemId) && Intrinsics.m123810e(this.moveItemInput, tripCreationMetadataInput.moveItemInput) && Intrinsics.m123810e(this.saveItemInput, tripCreationMetadataInput.saveItemInput);
    }

    public int hashCode() {
        return (((((this.entryPoint.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.moveItemInput.hashCode()) * 31) + this.saveItemInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripCreationMetadataInput(entryPoint=" + this.entryPoint + ", itemId=" + this.itemId + ", moveItemInput=" + this.moveItemInput + ", saveItemInput=" + this.saveItemInput + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripCreationMetadataInput(@NotNull AbstractC46506w0<? extends wq3> entryPoint, @NotNull AbstractC46506w0<String> itemId, @NotNull AbstractC46506w0<TripItemInput> moveItemInput, @NotNull AbstractC46506w0<TripsPlanInput> saveItemInput) {
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(moveItemInput, "moveItemInput");
        Intrinsics.checkNotNullParameter(saveItemInput, "saveItemInput");
        this.entryPoint = entryPoint;
        this.itemId = itemId;
        this.moveItemInput = moveItemInput;
        this.saveItemInput = saveItemInput;
    }

    public /* synthetic */ TripCreationMetadataInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
