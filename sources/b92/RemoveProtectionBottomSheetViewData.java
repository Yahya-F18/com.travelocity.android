package b92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechDialog;

/* compiled from: RemoveProtectionBottomSheetViewData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lb92/g;", "", "Lku/h1$b;", "dialogContent", "Lku/h1$d;", "dialogHeading", "Lku/h1$c;", "dialogFooter", "<init>", "(Lku/h1$b;Lku/h1$d;Lku/h1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lku/h1$b;", "()Lku/h1$b;", "b", "Lku/h1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/h1$d;", "Lku/h1$c;", "()Lku/h1$c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RemoveProtectionBottomSheetViewData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final InsurtechDialog.DialogContent dialogContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InsurtechDialog.DialogHeading dialogHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final InsurtechDialog.DialogFooter dialogFooter;

    public RemoveProtectionBottomSheetViewData(InsurtechDialog.DialogContent dialogContent, InsurtechDialog.DialogHeading dialogHeading, InsurtechDialog.DialogFooter dialogFooter) {
        this.dialogContent = dialogContent;
        this.dialogHeading = dialogHeading;
        this.dialogFooter = dialogFooter;
    }

    /* renamed from: a, reason: from getter */
    public final InsurtechDialog.DialogContent getDialogContent() {
        return this.dialogContent;
    }

    /* renamed from: b, reason: from getter */
    public final InsurtechDialog.DialogFooter getDialogFooter() {
        return this.dialogFooter;
    }

    /* renamed from: c, reason: from getter */
    public final InsurtechDialog.DialogHeading getDialogHeading() {
        return this.dialogHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoveProtectionBottomSheetViewData)) {
            return false;
        }
        RemoveProtectionBottomSheetViewData removeProtectionBottomSheetViewData = (RemoveProtectionBottomSheetViewData) other;
        return Intrinsics.m123810e(this.dialogContent, removeProtectionBottomSheetViewData.dialogContent) && Intrinsics.m123810e(this.dialogHeading, removeProtectionBottomSheetViewData.dialogHeading) && Intrinsics.m123810e(this.dialogFooter, removeProtectionBottomSheetViewData.dialogFooter);
    }

    public int hashCode() {
        InsurtechDialog.DialogContent dialogContent = this.dialogContent;
        int iHashCode = (dialogContent == null ? 0 : dialogContent.hashCode()) * 31;
        InsurtechDialog.DialogHeading dialogHeading = this.dialogHeading;
        int iHashCode2 = (iHashCode + (dialogHeading == null ? 0 : dialogHeading.hashCode())) * 31;
        InsurtechDialog.DialogFooter dialogFooter = this.dialogFooter;
        return iHashCode2 + (dialogFooter != null ? dialogFooter.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RemoveProtectionBottomSheetViewData(dialogContent=" + this.dialogContent + ", dialogHeading=" + this.dialogHeading + ", dialogFooter=" + this.dialogFooter + ")";
    }
}
