package vj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.CreateCollectionForm;

/* compiled from: CreateCollection.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, m122960d2 = {"Lvj1/w;", "", "Lkc/ox$j;", "selectedOption", "<init>", "(Lkc/ox$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/ox$j;", "()Lkc/ox$j;", "b", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vj1.w, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SelectedVisibilityOption {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public CreateCollectionForm.InputOption selectedOption;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectedVisibilityOption() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final CreateCollectionForm.InputOption getSelectedOption() {
        return this.selectedOption;
    }

    /* renamed from: b */
    public final void m244796b(CreateCollectionForm.InputOption inputOption) {
        this.selectedOption = inputOption;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectedVisibilityOption) && Intrinsics.m123810e(this.selectedOption, ((SelectedVisibilityOption) other).selectedOption);
    }

    public int hashCode() {
        CreateCollectionForm.InputOption inputOption = this.selectedOption;
        if (inputOption == null) {
            return 0;
        }
        return inputOption.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedVisibilityOption(selectedOption=" + this.selectedOption + ")";
    }

    public SelectedVisibilityOption(CreateCollectionForm.InputOption inputOption) {
        this.selectedOption = inputOption;
    }

    public /* synthetic */ SelectedVisibilityOption(CreateCollectionForm.InputOption inputOption, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : inputOption);
    }
}
