package p746xn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsRadioGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectFeedbackRadioGroup.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lxn/e;", "Lma/m0;", "", "__typename", "", "required", "Lge/v6;", "egdsRadioGroup", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lge/v6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Boolean;Lge/v6;)Lxn/e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "Lge/v6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/v6;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xn.e, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DirectFeedbackRadioGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsRadioGroup egdsRadioGroup;

    public DirectFeedbackRadioGroup(@NotNull String __typename, Boolean bool, @NotNull EgdsRadioGroup egdsRadioGroup) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(egdsRadioGroup, "egdsRadioGroup");
        this.__typename = __typename;
        this.required = bool;
        this.egdsRadioGroup = egdsRadioGroup;
    }

    /* renamed from: b */
    public static /* synthetic */ DirectFeedbackRadioGroup m262999b(DirectFeedbackRadioGroup directFeedbackRadioGroup, String str, Boolean bool, EgdsRadioGroup egdsRadioGroup, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = directFeedbackRadioGroup.__typename;
        }
        if ((i14 & 2) != 0) {
            bool = directFeedbackRadioGroup.required;
        }
        if ((i14 & 4) != 0) {
            egdsRadioGroup = directFeedbackRadioGroup.egdsRadioGroup;
        }
        return directFeedbackRadioGroup.m263000a(str, bool, egdsRadioGroup);
    }

    @NotNull
    /* renamed from: a */
    public final DirectFeedbackRadioGroup m263000a(@NotNull String __typename, Boolean required, @NotNull EgdsRadioGroup egdsRadioGroup) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(egdsRadioGroup, "egdsRadioGroup");
        return new DirectFeedbackRadioGroup(__typename, required, egdsRadioGroup);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EgdsRadioGroup getEgdsRadioGroup() {
        return this.egdsRadioGroup;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectFeedbackRadioGroup)) {
            return false;
        }
        DirectFeedbackRadioGroup directFeedbackRadioGroup = (DirectFeedbackRadioGroup) other;
        return Intrinsics.m123810e(this.__typename, directFeedbackRadioGroup.__typename) && Intrinsics.m123810e(this.required, directFeedbackRadioGroup.required) && Intrinsics.m123810e(this.egdsRadioGroup, directFeedbackRadioGroup.egdsRadioGroup);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Boolean bool = this.required;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.egdsRadioGroup.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackRadioGroup(__typename=" + this.__typename + ", required=" + this.required + ", egdsRadioGroup=" + this.egdsRadioGroup + ")";
    }
}
