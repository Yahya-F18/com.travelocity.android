package com.expedia.bookingservicing.shared.p104vm;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import kotlin.C53493s2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;

/* compiled from: BookingServicingVm.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookingservicing/shared/vm/BookingServicingVm;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "screen", "Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "input", "", "updateScreenQueryData", "(Ljava/lang/String;Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)V", "", "useScreenQueryData$delegate", "Lkotlin/Lazy;", "getUseScreenQueryData", "()Z", "useScreenQueryData", "Ly0/x;", "screenQueryData", "Ly0/x;", "getScreenQueryData", "()Ly0/x;", "useExperienceContainer$delegate", "getUseExperienceContainer", "useExperienceContainer", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingVm extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final SnapshotStateMap<String, BookingServicingInputs> screenQueryData;

    /* renamed from: useExperienceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy useExperienceContainer;

    /* renamed from: useScreenQueryData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy useScreenQueryData;

    public BookingServicingVm(@NotNull final TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.useScreenQueryData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.shared.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BookingServicingVm.useScreenQueryData_delegate$lambda$0(tnLEvaluator));
            }
        });
        this.screenQueryData = C53493s2.m167621h();
        this.useExperienceContainer = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.shared.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BookingServicingVm.useExperienceContainer_delegate$lambda$1(tnLEvaluator));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean useExperienceContainer_delegate$lambda$1(TnLEvaluator tnLEvaluator) {
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.RESHOP_EXPERIENCE_CONTAINERS_VOL_CHANGE, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean useScreenQueryData_delegate$lambda$0(TnLEvaluator tnLEvaluator) {
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_SCREEN_PARAMS, false, 2, null);
    }

    @NotNull
    public final SnapshotStateMap<String, BookingServicingInputs> getScreenQueryData() {
        return this.screenQueryData;
    }

    public final boolean getUseExperienceContainer() {
        return ((Boolean) this.useExperienceContainer.getValue()).booleanValue();
    }

    public final boolean getUseScreenQueryData() {
        return ((Boolean) this.useScreenQueryData.getValue()).booleanValue();
    }

    public final void updateScreenQueryData(@NotNull String screen, BookingServicingInputs input) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screenQueryData.put(screen, input);
    }
}
