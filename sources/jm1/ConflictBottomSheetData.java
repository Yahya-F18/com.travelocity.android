package jm1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflictBottomSheetData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b%\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b&\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ljm1/b0;", "", "", "heading", GrowthMobileProviderImpl.MESSAGE, "primaryButtonLabel", "tertiaryButtonLabel", "Lkotlin/Function0;", "", "onPrimaryButtonClick", "onTertiaryButtonClick", "paymentMethodToBeRemoved", "newPaymentMethodSelected", "", "showDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "d", "k", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "h", "getPaymentMethodToBeRemoved", "getNewPaymentMethodSelected", "Z", "j", "()Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.b0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ConflictBottomSheetData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String primaryButtonLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String tertiaryButtonLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onPrimaryButtonClick;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onTertiaryButtonClick;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String paymentMethodToBeRemoved;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String newPaymentMethodSelected;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean showDescription;

    public ConflictBottomSheetData() {
        this(null, null, null, null, null, null, null, null, false, 511, null);
    }

    /* renamed from: c */
    public static final Unit m111351c() {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m111352d() {
        return Unit.f159932a;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConflictBottomSheetData)) {
            return false;
        }
        ConflictBottomSheetData conflictBottomSheetData = (ConflictBottomSheetData) other;
        return Intrinsics.m123810e(this.heading, conflictBottomSheetData.heading) && Intrinsics.m123810e(this.message, conflictBottomSheetData.message) && Intrinsics.m123810e(this.primaryButtonLabel, conflictBottomSheetData.primaryButtonLabel) && Intrinsics.m123810e(this.tertiaryButtonLabel, conflictBottomSheetData.tertiaryButtonLabel) && Intrinsics.m123810e(this.onPrimaryButtonClick, conflictBottomSheetData.onPrimaryButtonClick) && Intrinsics.m123810e(this.onTertiaryButtonClick, conflictBottomSheetData.onTertiaryButtonClick) && Intrinsics.m123810e(this.paymentMethodToBeRemoved, conflictBottomSheetData.paymentMethodToBeRemoved) && Intrinsics.m123810e(this.newPaymentMethodSelected, conflictBottomSheetData.newPaymentMethodSelected) && this.showDescription == conflictBottomSheetData.showDescription;
    }

    /* renamed from: f, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m111355g() {
        return this.onPrimaryButtonClick;
    }

    @NotNull
    /* renamed from: h */
    public final Function0<Unit> m111356h() {
        return this.onTertiaryButtonClick;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryButtonLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tertiaryButtonLabel;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.onPrimaryButtonClick.hashCode()) * 31) + this.onTertiaryButtonClick.hashCode()) * 31;
        String str5 = this.paymentMethodToBeRemoved;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.newPaymentMethodSelected;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.showDescription);
    }

    /* renamed from: i, reason: from getter */
    public final String getPrimaryButtonLabel() {
        return this.primaryButtonLabel;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getShowDescription() {
        return this.showDescription;
    }

    /* renamed from: k, reason: from getter */
    public final String getTertiaryButtonLabel() {
        return this.tertiaryButtonLabel;
    }

    @NotNull
    public String toString() {
        return "ConflictBottomSheetData(heading=" + this.heading + ", message=" + this.message + ", primaryButtonLabel=" + this.primaryButtonLabel + ", tertiaryButtonLabel=" + this.tertiaryButtonLabel + ", onPrimaryButtonClick=" + this.onPrimaryButtonClick + ", onTertiaryButtonClick=" + this.onTertiaryButtonClick + ", paymentMethodToBeRemoved=" + this.paymentMethodToBeRemoved + ", newPaymentMethodSelected=" + this.newPaymentMethodSelected + ", showDescription=" + this.showDescription + ")";
    }

    public ConflictBottomSheetData(String str, String str2, String str3, String str4, @NotNull Function0<Unit> onPrimaryButtonClick, @NotNull Function0<Unit> onTertiaryButtonClick, String str5, String str6, boolean z14) {
        Intrinsics.checkNotNullParameter(onPrimaryButtonClick, "onPrimaryButtonClick");
        Intrinsics.checkNotNullParameter(onTertiaryButtonClick, "onTertiaryButtonClick");
        this.heading = str;
        this.message = str2;
        this.primaryButtonLabel = str3;
        this.tertiaryButtonLabel = str4;
        this.onPrimaryButtonClick = onPrimaryButtonClick;
        this.onTertiaryButtonClick = onTertiaryButtonClick;
        this.paymentMethodToBeRemoved = str5;
        this.newPaymentMethodSelected = str6;
        this.showDescription = z14;
    }

    public /* synthetic */ ConflictBottomSheetData(String str, String str2, String str3, String str4, Function0 function0, Function0 function02, String str5, String str6, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? new Function0() { // from class: jm1.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConflictBottomSheetData.m111351c();
            }
        } : function0, (i14 & 32) != 0 ? new Function0() { // from class: jm1.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConflictBottomSheetData.m111352d();
            }
        } : function02, (i14 & 64) != 0 ? null : str5, (i14 & 128) != 0 ? null : str6, (i14 & 256) != 0 ? false : z14);
    }
}
