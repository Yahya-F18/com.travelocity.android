package vq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareTableError.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lvq2/g;", "", "", "errorHeader", "errorBody", "Lke/w3;", "reloadButton", "Lke/d3;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/w3;Lke/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setErrorHeader", "(Ljava/lang/String;)V", "b", "setErrorBody", "Lke/w3;", "d", "()Lke/w3;", "setReloadButton", "(Lke/w3;)V", "Lke/d3;", "()Lke/d3;", "setCloseButton", "(Lke/d3;)V", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CompareTableError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String errorHeader;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String errorBody;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public UiPrimaryButton reloadButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public UITertiaryButton closeButton;

    public CompareTableError(String str, String str2, UiPrimaryButton uiPrimaryButton, UITertiaryButton uITertiaryButton) {
        this.errorHeader = str;
        this.errorBody = str2;
        this.reloadButton = uiPrimaryButton;
        this.closeButton = uITertiaryButton;
    }

    /* renamed from: a, reason: from getter */
    public final UITertiaryButton getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorBody() {
        return this.errorBody;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorHeader() {
        return this.errorHeader;
    }

    /* renamed from: d, reason: from getter */
    public final UiPrimaryButton getReloadButton() {
        return this.reloadButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareTableError)) {
            return false;
        }
        CompareTableError compareTableError = (CompareTableError) other;
        return Intrinsics.m123810e(this.errorHeader, compareTableError.errorHeader) && Intrinsics.m123810e(this.errorBody, compareTableError.errorBody) && Intrinsics.m123810e(this.reloadButton, compareTableError.reloadButton) && Intrinsics.m123810e(this.closeButton, compareTableError.closeButton);
    }

    public int hashCode() {
        String str = this.errorHeader;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorBody;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UiPrimaryButton uiPrimaryButton = this.reloadButton;
        int iHashCode3 = (iHashCode2 + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
        UITertiaryButton uITertiaryButton = this.closeButton;
        return iHashCode3 + (uITertiaryButton != null ? uITertiaryButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CompareTableError(errorHeader=" + this.errorHeader + ", errorBody=" + this.errorBody + ", reloadButton=" + this.reloadButton + ", closeButton=" + this.closeButton + ")";
    }
}
