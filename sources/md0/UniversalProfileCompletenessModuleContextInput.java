package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCompletenessModuleContextInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lmd0/iu4;", "", "Lma/w0;", "Lmd0/lu4;", "completenessModuleRequest", "Lmd0/qv4;", "experienceType", "Lmd0/pw4;", "informationFormType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.iu4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileCompletenessModuleContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UniversalProfileCompletenessModuleRequestInput> completenessModuleRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<qv4> experienceType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<pw4> informationFormType;

    public UniversalProfileCompletenessModuleContextInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<UniversalProfileCompletenessModuleRequestInput> m151800a() {
        return this.completenessModuleRequest;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<qv4> m151801b() {
        return this.experienceType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<pw4> m151802c() {
        return this.informationFormType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCompletenessModuleContextInput)) {
            return false;
        }
        UniversalProfileCompletenessModuleContextInput universalProfileCompletenessModuleContextInput = (UniversalProfileCompletenessModuleContextInput) other;
        return Intrinsics.m123810e(this.completenessModuleRequest, universalProfileCompletenessModuleContextInput.completenessModuleRequest) && Intrinsics.m123810e(this.experienceType, universalProfileCompletenessModuleContextInput.experienceType) && Intrinsics.m123810e(this.informationFormType, universalProfileCompletenessModuleContextInput.informationFormType);
    }

    public int hashCode() {
        return (((this.completenessModuleRequest.hashCode() * 31) + this.experienceType.hashCode()) * 31) + this.informationFormType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCompletenessModuleContextInput(completenessModuleRequest=" + this.completenessModuleRequest + ", experienceType=" + this.experienceType + ", informationFormType=" + this.informationFormType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalProfileCompletenessModuleContextInput(@NotNull AbstractC46506w0<UniversalProfileCompletenessModuleRequestInput> completenessModuleRequest, @NotNull AbstractC46506w0<? extends qv4> experienceType, @NotNull AbstractC46506w0<? extends pw4> informationFormType) {
        Intrinsics.checkNotNullParameter(completenessModuleRequest, "completenessModuleRequest");
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        Intrinsics.checkNotNullParameter(informationFormType, "informationFormType");
        this.completenessModuleRequest = completenessModuleRequest;
        this.experienceType = experienceType;
        this.informationFormType = informationFormType;
    }

    public /* synthetic */ UniversalProfileCompletenessModuleContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
