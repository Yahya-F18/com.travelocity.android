package av2;

import a03.C0083j;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av2.C5463d;
import bu2.C7025a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74268v;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import u90.TripsUIDeleteNoteDialogSubmitButton;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import w90.SharedUIAndroid_TripsDeleteNoteMutation;

/* compiled from: DeleteNoteFromItineraryItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aL\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lu90/j0;", "noteDialogSubmitButton", "", "telemetryComponentName", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu90/j0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: av2.d */
/* loaded from: classes2.dex */
public final class C5463d {

    /* compiled from: DeleteNoteFromItineraryItem.kt */
    @Metadata(m122959d1 = {"\u0000I\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001e\u0010)\u001a\u00020'*\b\u0012\u0004\u0012\u00020&0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010(¨\u0006*"}, m122960d2 = {"av2/d$a", "Lvu2/a;", "", "execute", "()V", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "", "<set-?>", "b", "Ln0/i1;", "d", "()Ljava/lang/Long;", PhoneLaunchActivity.TAG, "(Ljava/lang/Long;)V", "startTime", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", "e", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "Luz2/d$c;", "Lw90/c$b;", "Lt50/r4;", "(Luz2/d$c;)Lt50/r4;", "tripsUIToast", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: av2.d$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC53449i1 startTime;

        /* renamed from: c, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: d, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: e, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: f */
        public final /* synthetic */ TripsUIDeleteNoteDialogSubmitButton f29374f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f29375g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUIDeleteNoteDialogSubmitButton tripsUIDeleteNoteDialogSubmitButton, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f29374f = tripsUIDeleteNoteDialogSubmitButton;
            this.f29375g = function1;
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(-1986931594);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "DeleteNoteFromItinerary";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* renamed from: c */
        public static final Unit m25213c(a aVar, Function1 function1, TripsUIDeleteNoteDialogSubmitButton tripsUIDeleteNoteDialogSubmitButton, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.m25215d(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.m25216f(null);
                function1.invoke(C41063f.m123530q(C74274z.f300130a.m234046a(), new C74247k0(new TripsToastSignalPayload(tripsUIDeleteNoteDialogSubmitButton.getErrorToast().getTripsUIToast().getText(), null, null, null, null, null, false, null, 254, null))));
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.m25216f(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.m25216f(null);
                ArrayList arrayList = new ArrayList();
                arrayList.add(C74274z.f300130a.m234046a());
                AbstractC76863d.Success<SharedUIAndroid_TripsDeleteNoteMutation.Data> success = (AbstractC76863d.Success) result;
                if (success.mo240752a().getDeleteNote().getStatus() == wj4.f205465h) {
                    arrayList.add(new C74268v());
                }
                arrayList.add(new C74247k0(new TripsToastSignalPayload(aVar.m25214e(success).getText(), aVar.m25214e(success).getActionText(), null, null, null, C7025a.m30038a(aVar.m25214e(success)), false, null, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, null)));
                function1.invoke(arrayList);
            }
            return Unit.f159932a;
        }

        /* renamed from: e */
        private final TripsUIToast m25214e(AbstractC76863d.Success<SharedUIAndroid_TripsDeleteNoteMutation.Data> success) {
            return success.mo240752a().getDeleteNote().getToast().getTripsUIToast();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public final Long m25215d() {
            return (Long) this.startTime.getValue();
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            SharedUIAndroid_TripsDeleteNoteMutation sharedUIAndroid_TripsDeleteNoteMutation = new SharedUIAndroid_TripsDeleteNoteMutation(this.contextInput, this.f29374f.getPrimer().getDeleteNotePrimer().getNoteId());
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f29375g;
            final TripsUIDeleteNoteDialogSubmitButton tripsUIDeleteNoteDialogSubmitButton = this.f29374f;
            C0083j.m233s3(c0083j, sharedUIAndroid_TripsDeleteNoteMutation, null, new Function1() { // from class: av2.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5463d.a.m25213c(this.f29366d, function1, tripsUIDeleteNoteDialogSubmitButton, (AbstractC76863d) obj);
                }
            }, 2, null);
        }

        /* renamed from: f */
        public final void m25216f(Long l14) {
            this.startTime.setValue(l14);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC78415a m25211a(@NotNull TripsUIDeleteNoteDialogSubmitButton noteDialogSubmitButton, @NotNull String telemetryComponentName, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(noteDialogSubmitButton, "noteDialogSubmitButton");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(305000303);
        if (C3049b.m12463J()) {
            C3049b.m12472S(305000303, i14, -1, "com.eg.shareduicomponents.trips.mutation.itinerary.deleteNoteMutation (DeleteNoteFromItineraryItem.kt:29)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, noteDialogSubmitButton, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
