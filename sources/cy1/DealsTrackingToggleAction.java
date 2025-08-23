package cy1;

import by1.DealsTrackingToggleActionInput;
import by1.EnumC7207d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingToggleUiModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcy1/b;", "", "Lby1/a;", "input", "Lby1/d;", "triggerAction", "<init>", "(Lby1/a;Lby1/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lby1/a;Lby1/d;)Lcy1/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lby1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lby1/a;", "b", "Lby1/d;", "d", "()Lby1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsTrackingToggleAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsTrackingToggleActionInput input;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC7207d triggerAction;

    public DealsTrackingToggleAction(@NotNull DealsTrackingToggleActionInput input, @NotNull EnumC7207d triggerAction) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        this.input = input;
        this.triggerAction = triggerAction;
    }

    /* renamed from: b */
    public static /* synthetic */ DealsTrackingToggleAction m61362b(DealsTrackingToggleAction dealsTrackingToggleAction, DealsTrackingToggleActionInput dealsTrackingToggleActionInput, EnumC7207d enumC7207d, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dealsTrackingToggleActionInput = dealsTrackingToggleAction.input;
        }
        if ((i14 & 2) != 0) {
            enumC7207d = dealsTrackingToggleAction.triggerAction;
        }
        return dealsTrackingToggleAction.m61363a(dealsTrackingToggleActionInput, enumC7207d);
    }

    @NotNull
    /* renamed from: a */
    public final DealsTrackingToggleAction m61363a(@NotNull DealsTrackingToggleActionInput input, @NotNull EnumC7207d triggerAction) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        return new DealsTrackingToggleAction(input, triggerAction);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DealsTrackingToggleActionInput getInput() {
        return this.input;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC7207d getTriggerAction() {
        return this.triggerAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsTrackingToggleAction)) {
            return false;
        }
        DealsTrackingToggleAction dealsTrackingToggleAction = (DealsTrackingToggleAction) other;
        return Intrinsics.m123810e(this.input, dealsTrackingToggleAction.input) && this.triggerAction == dealsTrackingToggleAction.triggerAction;
    }

    public int hashCode() {
        return (this.input.hashCode() * 31) + this.triggerAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsTrackingToggleAction(input=" + this.input + ", triggerAction=" + this.triggerAction + ")";
    }
}
