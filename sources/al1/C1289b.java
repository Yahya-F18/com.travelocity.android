package al1;

import a03.C0083j;
import al1.C1289b;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.BookingServicingCancelCriteriaInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingCancelConfirmationLoadedMutation;
import rz2.C66892f0;
import uz2.AbstractC76863d;

/* compiled from: BookingServicingCancelConfirmationLoadedMutation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002'\u0010\t\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lmd0/so;", "criteriaInput", "Lkotlin/Function1;", "Luz2/d;", "Lcj/h$c;", "Lkotlin/ParameterName;", "name", "result", "", "onResult", "Lal1/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/so;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lal1/j;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al1.b */
/* loaded from: classes18.dex */
public final class C1289b {

    /* compiled from: BookingServicingCancelConfirmationLoadedMutation.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"al1/b$a", "Lal1/j;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "La03/j;", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "Lmd0/u40;", "b", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al1.b$a */
    public static final class a implements InterfaceC1305j {

        /* renamed from: a, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: b, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: c */
        public final /* synthetic */ BookingServicingCancelCriteriaInput f6559c;

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC76863d<BookingServicingCancelConfirmationLoadedMutation.Data>, Unit> f6560d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, BookingServicingCancelCriteriaInput bookingServicingCancelCriteriaInput, Function1<? super AbstractC76863d<BookingServicingCancelConfirmationLoadedMutation.Data>, Unit> function1) {
            this.f6559c = bookingServicingCancelCriteriaInput;
            this.f6560d = function1;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static final Unit m4184c(Function1 function1, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            function1.invoke(result);
            return Unit.f159932a;
        }

        @Override // al1.InterfaceC1305j
        /* renamed from: a */
        public void mo4185a() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            BookingServicingCancelConfirmationLoadedMutation bookingServicingCancelConfirmationLoadedMutation = new BookingServicingCancelConfirmationLoadedMutation(this.contextInput, this.f6559c);
            final Function1<AbstractC76863d<BookingServicingCancelConfirmationLoadedMutation.Data>, Unit> function1 = this.f6560d;
            C0083j.m233s3(c0083j, bookingServicingCancelConfirmationLoadedMutation, null, new Function1() { // from class: al1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1289b.a.m4184c(function1, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1305j m4182a(@NotNull BookingServicingCancelCriteriaInput criteriaInput, @NotNull Function1<? super AbstractC76863d<BookingServicingCancelConfirmationLoadedMutation.Data>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-341879479);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-341879479, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingcancel.views.confirmation.cancelConfirmationLoadedMutation (BookingServicingCancelConfirmationLoadedMutation.kt:13)");
        }
        a aVar = new a(interfaceC3048a, criteriaInput, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
