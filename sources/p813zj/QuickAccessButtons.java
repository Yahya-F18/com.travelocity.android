package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuickAccessButtons.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lzj/t3;", "Lma/m0;", "", "__typename", "", "disabled", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;ZLke/w3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLke/w3;)Lzj/t3;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", PhoneLaunchActivity.TAG, "Lke/w3;", "()Lke/w3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.t3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class QuickAccessButtons implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UiPrimaryButton uiPrimaryButton;

    public QuickAccessButtons(@NotNull String __typename, boolean z14, UiPrimaryButton uiPrimaryButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.disabled = z14;
        this.uiPrimaryButton = uiPrimaryButton;
    }

    /* renamed from: b */
    public static /* synthetic */ QuickAccessButtons m276080b(QuickAccessButtons quickAccessButtons, String str, boolean z14, UiPrimaryButton uiPrimaryButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = quickAccessButtons.__typename;
        }
        if ((i14 & 2) != 0) {
            z14 = quickAccessButtons.disabled;
        }
        if ((i14 & 4) != 0) {
            uiPrimaryButton = quickAccessButtons.uiPrimaryButton;
        }
        return quickAccessButtons.m276081a(str, z14, uiPrimaryButton);
    }

    @NotNull
    /* renamed from: a */
    public final QuickAccessButtons m276081a(@NotNull String __typename, boolean disabled, UiPrimaryButton uiPrimaryButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new QuickAccessButtons(__typename, disabled, uiPrimaryButton);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: d, reason: from getter */
    public final UiPrimaryButton getUiPrimaryButton() {
        return this.uiPrimaryButton;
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
        if (!(other instanceof QuickAccessButtons)) {
            return false;
        }
        QuickAccessButtons quickAccessButtons = (QuickAccessButtons) other;
        return Intrinsics.m123810e(this.__typename, quickAccessButtons.__typename) && this.disabled == quickAccessButtons.disabled && Intrinsics.m123810e(this.uiPrimaryButton, quickAccessButtons.uiPrimaryButton);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + Boolean.hashCode(this.disabled)) * 31;
        UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
        return iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode());
    }

    @NotNull
    public String toString() {
        return "QuickAccessButtons(__typename=" + this.__typename + ", disabled=" + this.disabled + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
    }
}
