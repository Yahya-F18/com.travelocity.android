package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lv22/e;", "", "", "checkboxText", "Lmd0/kl0;", "checkboxState", "Llq/j;", "clientAction", "<init>", "(Ljava/lang/String;Lmd0/kl0;Llq/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/kl0;", "getCheckboxState", "()Lmd0/kl0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/j;", "()Llq/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ApplySameAncillaryCheckBox {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String checkboxText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final kl0 checkboxState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientActionFragment clientAction;

    public ApplySameAncillaryCheckBox(String str, @NotNull kl0 checkboxState, @NotNull ClientActionFragment clientAction) {
        Intrinsics.checkNotNullParameter(checkboxState, "checkboxState");
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        this.checkboxText = str;
        this.checkboxState = checkboxState;
        this.clientAction = clientAction;
    }

    /* renamed from: a, reason: from getter */
    public final String getCheckboxText() {
        return this.checkboxText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientActionFragment getClientAction() {
        return this.clientAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplySameAncillaryCheckBox)) {
            return false;
        }
        ApplySameAncillaryCheckBox applySameAncillaryCheckBox = (ApplySameAncillaryCheckBox) other;
        return Intrinsics.m123810e(this.checkboxText, applySameAncillaryCheckBox.checkboxText) && this.checkboxState == applySameAncillaryCheckBox.checkboxState && Intrinsics.m123810e(this.clientAction, applySameAncillaryCheckBox.clientAction);
    }

    public int hashCode() {
        String str = this.checkboxText;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.checkboxState.hashCode()) * 31) + this.clientAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplySameAncillaryCheckBox(checkboxText=" + this.checkboxText + ", checkboxState=" + this.checkboxState + ", clientAction=" + this.clientAction + ")";
    }
}
