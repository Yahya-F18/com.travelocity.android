package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm1/q;", "", "", "payload", "", "updateBookButton", "updateDialogContent", "<init>", "(Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckoutPlatformUpdateData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String payload;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean updateBookButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean updateDialogContent;

    public CheckoutPlatformUpdateData(String str, boolean z14, boolean z15) {
        this.payload = str;
        this.updateBookButton = z14;
        this.updateDialogContent = z15;
    }

    /* renamed from: a, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getUpdateBookButton() {
        return this.updateBookButton;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUpdateDialogContent() {
        return this.updateDialogContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPlatformUpdateData)) {
            return false;
        }
        CheckoutPlatformUpdateData checkoutPlatformUpdateData = (CheckoutPlatformUpdateData) other;
        return Intrinsics.m123810e(this.payload, checkoutPlatformUpdateData.payload) && this.updateBookButton == checkoutPlatformUpdateData.updateBookButton && this.updateDialogContent == checkoutPlatformUpdateData.updateDialogContent;
    }

    public int hashCode() {
        String str = this.payload;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.updateBookButton)) * 31) + Boolean.hashCode(this.updateDialogContent);
    }

    @NotNull
    public String toString() {
        return "CheckoutPlatformUpdateData(payload=" + this.payload + ", updateBookButton=" + this.updateBookButton + ", updateDialogContent=" + this.updateDialogContent + ")";
    }

    public /* synthetic */ CheckoutPlatformUpdateData(String str, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? true : z15);
    }
}
