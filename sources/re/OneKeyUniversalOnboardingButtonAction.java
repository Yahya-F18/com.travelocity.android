package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsDismissAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import q30.UILinkActionFragment;

/* compiled from: OneKeyUniversalOnboardingButtonAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/g60;", "Lma/m0;", "", "__typename", "Lq30/p;", "uILinkActionFragment", "Lge/o2;", "egdsDismissAction", "Lre/j70;", "oneKeyUniversalOnboardingOperationAction", "<init>", "(Ljava/lang/String;Lq30/p;Lge/o2;Lre/j70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lq30/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq30/p;", PhoneLaunchActivity.TAG, "Lge/o2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/o2;", "g", "Lre/j70;", "b", "()Lre/j70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.g60, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyUniversalOnboardingButtonAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UILinkActionFragment uILinkActionFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsDismissAction egdsDismissAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OneKeyUniversalOnboardingOperationAction oneKeyUniversalOnboardingOperationAction;

    public OneKeyUniversalOnboardingButtonAction(@NotNull String __typename, UILinkActionFragment uILinkActionFragment, EgdsDismissAction egdsDismissAction, OneKeyUniversalOnboardingOperationAction oneKeyUniversalOnboardingOperationAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.uILinkActionFragment = uILinkActionFragment;
        this.egdsDismissAction = egdsDismissAction;
        this.oneKeyUniversalOnboardingOperationAction = oneKeyUniversalOnboardingOperationAction;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsDismissAction getEgdsDismissAction() {
        return this.egdsDismissAction;
    }

    /* renamed from: b, reason: from getter */
    public final OneKeyUniversalOnboardingOperationAction getOneKeyUniversalOnboardingOperationAction() {
        return this.oneKeyUniversalOnboardingOperationAction;
    }

    /* renamed from: c, reason: from getter */
    public final UILinkActionFragment getUILinkActionFragment() {
        return this.uILinkActionFragment;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyUniversalOnboardingButtonAction)) {
            return false;
        }
        OneKeyUniversalOnboardingButtonAction oneKeyUniversalOnboardingButtonAction = (OneKeyUniversalOnboardingButtonAction) other;
        return Intrinsics.m123810e(this.__typename, oneKeyUniversalOnboardingButtonAction.__typename) && Intrinsics.m123810e(this.uILinkActionFragment, oneKeyUniversalOnboardingButtonAction.uILinkActionFragment) && Intrinsics.m123810e(this.egdsDismissAction, oneKeyUniversalOnboardingButtonAction.egdsDismissAction) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingOperationAction, oneKeyUniversalOnboardingButtonAction.oneKeyUniversalOnboardingOperationAction);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        UILinkActionFragment uILinkActionFragment = this.uILinkActionFragment;
        int iHashCode2 = (iHashCode + (uILinkActionFragment == null ? 0 : uILinkActionFragment.hashCode())) * 31;
        EgdsDismissAction egdsDismissAction = this.egdsDismissAction;
        int iHashCode3 = (iHashCode2 + (egdsDismissAction == null ? 0 : egdsDismissAction.hashCode())) * 31;
        OneKeyUniversalOnboardingOperationAction oneKeyUniversalOnboardingOperationAction = this.oneKeyUniversalOnboardingOperationAction;
        return iHashCode3 + (oneKeyUniversalOnboardingOperationAction != null ? oneKeyUniversalOnboardingOperationAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneKeyUniversalOnboardingButtonAction(__typename=" + this.__typename + ", uILinkActionFragment=" + this.uILinkActionFragment + ", egdsDismissAction=" + this.egdsDismissAction + ", oneKeyUniversalOnboardingOperationAction=" + this.oneKeyUniversalOnboardingOperationAction + ")";
    }
}
