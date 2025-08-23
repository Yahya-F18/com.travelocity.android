package v13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentityOtherOptionsSignInAction;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: ButtonModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJl\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b \u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b)\u0010(¨\u0006*"}, m122960d2 = {"Lv13/a;", "", "", "", "noErrorRuleList", "visibilityRuleList", "availabilityRuleList", "Lo03/s5;", "submitAction", "Lo03/t3;", "identityOtherOptionsSignInAction", "", "isEnabled", "isVisible", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lo03/s5;Lo03/t3;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lo03/s5;Lo03/t3;ZZ)Lv13/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lo03/s5;", PhoneLaunchActivity.TAG, "()Lo03/s5;", "Lo03/t3;", "()Lo03/t3;", "Z", "h", "()Z", "i", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ButtonModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> noErrorRuleList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> visibilityRuleList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> availabilityRuleList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IdentitySubmitAction submitAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isVisible;

    public ButtonModel(@NotNull List<String> noErrorRuleList, @NotNull List<String> visibilityRuleList, @NotNull List<String> availabilityRuleList, IdentitySubmitAction identitySubmitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(noErrorRuleList, "noErrorRuleList");
        Intrinsics.checkNotNullParameter(visibilityRuleList, "visibilityRuleList");
        Intrinsics.checkNotNullParameter(availabilityRuleList, "availabilityRuleList");
        this.noErrorRuleList = noErrorRuleList;
        this.visibilityRuleList = visibilityRuleList;
        this.availabilityRuleList = availabilityRuleList;
        this.submitAction = identitySubmitAction;
        this.identityOtherOptionsSignInAction = identityOtherOptionsSignInAction;
        this.isEnabled = z14;
        this.isVisible = z15;
    }

    /* renamed from: b */
    public static /* synthetic */ ButtonModel m241860b(ButtonModel buttonModel, List list, List list2, List list3, IdentitySubmitAction identitySubmitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = buttonModel.noErrorRuleList;
        }
        if ((i14 & 2) != 0) {
            list2 = buttonModel.visibilityRuleList;
        }
        if ((i14 & 4) != 0) {
            list3 = buttonModel.availabilityRuleList;
        }
        if ((i14 & 8) != 0) {
            identitySubmitAction = buttonModel.submitAction;
        }
        if ((i14 & 16) != 0) {
            identityOtherOptionsSignInAction = buttonModel.identityOtherOptionsSignInAction;
        }
        if ((i14 & 32) != 0) {
            z14 = buttonModel.isEnabled;
        }
        if ((i14 & 64) != 0) {
            z15 = buttonModel.isVisible;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction2 = identityOtherOptionsSignInAction;
        List list4 = list3;
        return buttonModel.m241861a(list, list2, list4, identitySubmitAction, identityOtherOptionsSignInAction2, z16, z17);
    }

    @NotNull
    /* renamed from: a */
    public final ButtonModel m241861a(@NotNull List<String> noErrorRuleList, @NotNull List<String> visibilityRuleList, @NotNull List<String> availabilityRuleList, IdentitySubmitAction submitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean isEnabled, boolean isVisible) {
        Intrinsics.checkNotNullParameter(noErrorRuleList, "noErrorRuleList");
        Intrinsics.checkNotNullParameter(visibilityRuleList, "visibilityRuleList");
        Intrinsics.checkNotNullParameter(availabilityRuleList, "availabilityRuleList");
        return new ButtonModel(noErrorRuleList, visibilityRuleList, availabilityRuleList, submitAction, identityOtherOptionsSignInAction, isEnabled, isVisible);
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m241862c() {
        return this.availabilityRuleList;
    }

    /* renamed from: d, reason: from getter */
    public final IdentityOtherOptionsSignInAction getIdentityOtherOptionsSignInAction() {
        return this.identityOtherOptionsSignInAction;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m241864e() {
        return this.noErrorRuleList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonModel)) {
            return false;
        }
        ButtonModel buttonModel = (ButtonModel) other;
        return Intrinsics.m123810e(this.noErrorRuleList, buttonModel.noErrorRuleList) && Intrinsics.m123810e(this.visibilityRuleList, buttonModel.visibilityRuleList) && Intrinsics.m123810e(this.availabilityRuleList, buttonModel.availabilityRuleList) && Intrinsics.m123810e(this.submitAction, buttonModel.submitAction) && Intrinsics.m123810e(this.identityOtherOptionsSignInAction, buttonModel.identityOtherOptionsSignInAction) && this.isEnabled == buttonModel.isEnabled && this.isVisible == buttonModel.isVisible;
    }

    /* renamed from: f, reason: from getter */
    public final IdentitySubmitAction getSubmitAction() {
        return this.submitAction;
    }

    @NotNull
    /* renamed from: g */
    public final List<String> m241866g() {
        return this.visibilityRuleList;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((this.noErrorRuleList.hashCode() * 31) + this.visibilityRuleList.hashCode()) * 31) + this.availabilityRuleList.hashCode()) * 31;
        IdentitySubmitAction identitySubmitAction = this.submitAction;
        int iHashCode2 = (iHashCode + (identitySubmitAction == null ? 0 : identitySubmitAction.hashCode())) * 31;
        IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction = this.identityOtherOptionsSignInAction;
        return ((((iHashCode2 + (identityOtherOptionsSignInAction != null ? identityOtherOptionsSignInAction.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isVisible);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        return "ButtonModel(noErrorRuleList=" + this.noErrorRuleList + ", visibilityRuleList=" + this.visibilityRuleList + ", availabilityRuleList=" + this.availabilityRuleList + ", submitAction=" + this.submitAction + ", identityOtherOptionsSignInAction=" + this.identityOtherOptionsSignInAction + ", isEnabled=" + this.isEnabled + ", isVisible=" + this.isVisible + ")";
    }
}
