package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomSheetDialog.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, m122960d2 = {"Lcq1/f;", "", "Lkotlin/Function0;", "", "onDismiss", "dialogContent", "", "backgroundColor", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;I)Lcq1/f;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function2;", "e", "()Lkotlin/jvm/functions/Function2;", "I", "getBackgroundColor", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cq1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BottomSheetDialogData {

    /* renamed from: d */
    public static final int f70302d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onDismiss;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> dialogContent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int backgroundColor;

    public BottomSheetDialogData() {
        this(null, null, 0, 7, null);
    }

    /* renamed from: b */
    public static final Unit m59680b() {
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ BottomSheetDialogData m59681d(BottomSheetDialogData bottomSheetDialogData, Function0 function0, Function2 function2, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            function0 = bottomSheetDialogData.onDismiss;
        }
        if ((i15 & 2) != 0) {
            function2 = bottomSheetDialogData.dialogContent;
        }
        if ((i15 & 4) != 0) {
            i14 = bottomSheetDialogData.backgroundColor;
        }
        return bottomSheetDialogData.m59682c(function0, function2, i14);
    }

    @NotNull
    /* renamed from: c */
    public final BottomSheetDialogData m59682c(@NotNull Function0<Unit> onDismiss, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> dialogContent, int backgroundColor) {
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        return new BottomSheetDialogData(onDismiss, dialogContent, backgroundColor);
    }

    @NotNull
    /* renamed from: e */
    public final Function2<InterfaceC3048a, Integer, Unit> m59683e() {
        return this.dialogContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetDialogData)) {
            return false;
        }
        BottomSheetDialogData bottomSheetDialogData = (BottomSheetDialogData) other;
        return Intrinsics.m123810e(this.onDismiss, bottomSheetDialogData.onDismiss) && Intrinsics.m123810e(this.dialogContent, bottomSheetDialogData.dialogContent) && this.backgroundColor == bottomSheetDialogData.backgroundColor;
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m59684f() {
        return this.onDismiss;
    }

    public int hashCode() {
        return (((this.onDismiss.hashCode() * 31) + this.dialogContent.hashCode()) * 31) + Integer.hashCode(this.backgroundColor);
    }

    @NotNull
    public String toString() {
        return "BottomSheetDialogData(onDismiss=" + this.onDismiss + ", dialogContent=" + this.dialogContent + ", backgroundColor=" + this.backgroundColor + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomSheetDialogData(@NotNull Function0<Unit> onDismiss, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> dialogContent, int i14) {
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        this.onDismiss = onDismiss;
        this.dialogContent = dialogContent;
        this.backgroundColor = i14;
    }

    public /* synthetic */ BottomSheetDialogData(Function0 function0, Function2 function2, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new Function0() { // from class: cq1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BottomSheetDialogData.m59680b();
            }
        } : function0, (i15 & 2) != 0 ? C20493p.f70414a.m59780a() : function2, (i15 & 4) != 0 ? C18515R.color.dialog__full_screen__default__background_color : i14);
    }
}
