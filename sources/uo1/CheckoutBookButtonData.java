package uo1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC50153qu;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Luo1/a;", "", "", "isDefault", "", "primaryText", "paymentMethod", "Lmd0/qu;", "bookButtonType", "testTag", "Luo1/d;", "urlButtonParams", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lmd0/qu;Ljava/lang/String;Luo1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/qu;", "()Lmd0/qu;", "e", "Luo1/d;", "()Luo1/d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uo1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckoutBookButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isDefault;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primaryText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String paymentMethod;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC50153qu bookButtonType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String testTag;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UrlButtonParams urlButtonParams;

    public CheckoutBookButtonData(boolean z14, @NotNull String primaryText, String str, @NotNull EnumC50153qu bookButtonType, @NotNull String testTag, UrlButtonParams urlButtonParams) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(bookButtonType, "bookButtonType");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        this.isDefault = z14;
        this.primaryText = primaryText;
        this.paymentMethod = str;
        this.bookButtonType = bookButtonType;
        this.testTag = testTag;
        this.urlButtonParams = urlButtonParams;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC50153qu getBookButtonType() {
        return this.bookButtonType;
    }

    /* renamed from: b, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTestTag() {
        return this.testTag;
    }

    /* renamed from: e, reason: from getter */
    public final UrlButtonParams getUrlButtonParams() {
        return this.urlButtonParams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutBookButtonData)) {
            return false;
        }
        CheckoutBookButtonData checkoutBookButtonData = (CheckoutBookButtonData) other;
        return this.isDefault == checkoutBookButtonData.isDefault && Intrinsics.m123810e(this.primaryText, checkoutBookButtonData.primaryText) && Intrinsics.m123810e(this.paymentMethod, checkoutBookButtonData.paymentMethod) && this.bookButtonType == checkoutBookButtonData.bookButtonType && Intrinsics.m123810e(this.testTag, checkoutBookButtonData.testTag) && Intrinsics.m123810e(this.urlButtonParams, checkoutBookButtonData.urlButtonParams);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isDefault) * 31) + this.primaryText.hashCode()) * 31;
        String str = this.paymentMethod;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bookButtonType.hashCode()) * 31) + this.testTag.hashCode()) * 31;
        UrlButtonParams urlButtonParams = this.urlButtonParams;
        return iHashCode2 + (urlButtonParams != null ? urlButtonParams.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutBookButtonData(isDefault=" + this.isDefault + ", primaryText=" + this.primaryText + ", paymentMethod=" + this.paymentMethod + ", bookButtonType=" + this.bookButtonType + ", testTag=" + this.testTag + ", urlButtonParams=" + this.urlButtonParams + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ CheckoutBookButtonData(boolean r2, java.lang.String r3, java.lang.String r4, md0.EnumC50153qu r5, java.lang.String r6, uo1.UrlButtonParams r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 4
            r0 = 0
            if (r9 == 0) goto Lb
            r4 = r0
        Lb:
            r9 = r8 & 8
            if (r9 == 0) goto L11
            md0.qu r5 = md0.EnumC50153qu.f198610i
        L11:
            r9 = r8 & 16
            if (r9 == 0) goto L17
            java.lang.String r6 = "FallbackBookButton"
        L17:
            r8 = r8 & 32
            if (r8 == 0) goto L23
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2a
        L23:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2a:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uo1.CheckoutBookButtonData.<init>(boolean, java.lang.String, java.lang.String, md0.qu, java.lang.String, uo1.d, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
