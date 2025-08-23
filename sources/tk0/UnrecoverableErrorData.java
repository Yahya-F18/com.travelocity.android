package tk0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.UISignalPayloadSharedInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Ltk0/f0;", "", "", "errorToken", "Ltk0/z;", "reason", "errorName", "errorDescription", "reasonUrn", "Lmd0/fr4;", "uiSignalSharedTypeInput", "<init>", "(Ljava/lang/String;Ltk0/z;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/fr4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltk0/z;", "d", "()Ltk0/z;", "e", PhoneLaunchActivity.TAG, "Lmd0/fr4;", "()Lmd0/fr4;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.f0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UnrecoverableErrorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String errorToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC72893z reason;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String errorName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String reasonUrn;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UISignalPayloadSharedInput uiSignalSharedTypeInput;

    public UnrecoverableErrorData() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorName() {
        return this.errorName;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorToken() {
        return this.errorToken;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC72893z getReason() {
        return this.reason;
    }

    /* renamed from: e, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnrecoverableErrorData)) {
            return false;
        }
        UnrecoverableErrorData unrecoverableErrorData = (UnrecoverableErrorData) other;
        return Intrinsics.m123810e(this.errorToken, unrecoverableErrorData.errorToken) && Intrinsics.m123810e(this.reason, unrecoverableErrorData.reason) && Intrinsics.m123810e(this.errorName, unrecoverableErrorData.errorName) && Intrinsics.m123810e(this.errorDescription, unrecoverableErrorData.errorDescription) && Intrinsics.m123810e(this.reasonUrn, unrecoverableErrorData.reasonUrn) && Intrinsics.m123810e(this.uiSignalSharedTypeInput, unrecoverableErrorData.uiSignalSharedTypeInput);
    }

    /* renamed from: f, reason: from getter */
    public final UISignalPayloadSharedInput getUiSignalSharedTypeInput() {
        return this.uiSignalSharedTypeInput;
    }

    public int hashCode() {
        String str = this.errorToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.reason.hashCode()) * 31;
        String str2 = this.errorName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.reasonUrn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UISignalPayloadSharedInput uISignalPayloadSharedInput = this.uiSignalSharedTypeInput;
        return iHashCode4 + (uISignalPayloadSharedInput != null ? uISignalPayloadSharedInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UnrecoverableErrorData(errorToken=" + this.errorToken + ", reason=" + this.reason + ", errorName=" + this.errorName + ", errorDescription=" + this.errorDescription + ", reasonUrn=" + this.reasonUrn + ", uiSignalSharedTypeInput=" + this.uiSignalSharedTypeInput + ")";
    }

    public UnrecoverableErrorData(String str, @NotNull AbstractC72893z reason, String str2, String str3, String str4, UISignalPayloadSharedInput uISignalPayloadSharedInput) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.errorToken = str;
        this.reason = reason;
        this.errorName = str2;
        this.errorDescription = str3;
        this.reasonUrn = str4;
        this.uiSignalSharedTypeInput = uISignalPayloadSharedInput;
    }

    public /* synthetic */ UnrecoverableErrorData(String str, AbstractC72893z abstractC72893z, String str2, String str3, String str4, UISignalPayloadSharedInput uISignalPayloadSharedInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? C72867e0.f293961d : abstractC72893z, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : uISignalPayloadSharedInput);
    }
}
