package mo1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextInputFieldFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentTextInputField.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lmo1/t;", "", "Lge/ca;", "inputField", "Lkotlin/Function0;", "", "leadingIconOnClick", "trailingIconOnClick", "<init>", "(Lge/ca;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/ca;", "e", "()Lge/ca;", "b", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTrailingIconOnClick", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentTextInputFieldData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextInputFieldFragment inputField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> leadingIconOnClick;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> trailingIconOnClick;

    public PaymentTextInputFieldData(@NotNull EgdsTextInputFieldFragment inputField, @NotNull Function0<Unit> leadingIconOnClick, @NotNull Function0<Unit> trailingIconOnClick) {
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        Intrinsics.checkNotNullParameter(leadingIconOnClick, "leadingIconOnClick");
        Intrinsics.checkNotNullParameter(trailingIconOnClick, "trailingIconOnClick");
        this.inputField = inputField;
        this.leadingIconOnClick = leadingIconOnClick;
        this.trailingIconOnClick = trailingIconOnClick;
    }

    /* renamed from: c */
    public static final Unit m165436c() {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m165437d() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EgdsTextInputFieldFragment getInputField() {
        return this.inputField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTextInputFieldData)) {
            return false;
        }
        PaymentTextInputFieldData paymentTextInputFieldData = (PaymentTextInputFieldData) other;
        return Intrinsics.m123810e(this.inputField, paymentTextInputFieldData.inputField) && Intrinsics.m123810e(this.leadingIconOnClick, paymentTextInputFieldData.leadingIconOnClick) && Intrinsics.m123810e(this.trailingIconOnClick, paymentTextInputFieldData.trailingIconOnClick);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m165439f() {
        return this.leadingIconOnClick;
    }

    public int hashCode() {
        return (((this.inputField.hashCode() * 31) + this.leadingIconOnClick.hashCode()) * 31) + this.trailingIconOnClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentTextInputFieldData(inputField=" + this.inputField + ", leadingIconOnClick=" + this.leadingIconOnClick + ", trailingIconOnClick=" + this.trailingIconOnClick + ")";
    }

    public /* synthetic */ PaymentTextInputFieldData(EgdsTextInputFieldFragment egdsTextInputFieldFragment, Function0 function0, Function0 function02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(egdsTextInputFieldFragment, (i14 & 2) != 0 ? new Function0() { // from class: mo1.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaymentTextInputFieldData.m165436c();
            }
        } : function0, (i14 & 4) != 0 ? new Function0() { // from class: mo1.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaymentTextInputFieldData.m165437d();
            }
        } : function02);
    }
}
