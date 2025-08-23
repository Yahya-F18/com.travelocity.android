package bv2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bv2.C7057b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import da0.TripsUISaveNotePrimer;
import java.util.ArrayList;
import java.util.List;
import ke.UiLinkAction;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74257p0;
import tv2.C74268v;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import w90.SharedUIAndroid_SaveNoteMutation;

/* compiled from: SaveNoteMutation.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aZ\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lda0/f0;", "tripsUISaveNotePrimer", "", "telemetryComponentName", "", "Lmd0/df1;", "noteData", "Lkotlin/Function1;", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lda0/f0;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bv2.b */
/* loaded from: classes2.dex */
public final class C7057b {

    /* compiled from: SaveNoteMutation.kt */
    @Metadata(m122959d1 = {"\u0000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00103\u001a\u0004\u0018\u000101*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00102R \u00107\u001a\u0004\u0018\u000100*\b\u0012\u0004\u0012\u000205048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u00106¨\u00068"}, m122960d2 = {"bv2/b$a", "Lvu2/a;", "", "execute", "()V", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "appContext", "Ltz2/u;", "b", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "getStartTime", "()Ln0/i1;", "startTime", "La03/j;", "d", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "e", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "Lvj0/d;", "g", "Lvj0/d;", "getEgSignalProvider", "()Lvj0/d;", "egSignalProvider", "Lt50/r4;", "Lke/s3;", "(Lt50/r4;)Lke/s3;", "uiLinkAction", "Luz2/d;", "Lw90/a$b;", "(Luz2/d;)Lt50/r4;", "tripsUIToast", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bv2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final Context appContext;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: c, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: d, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: e, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: g, reason: from kotlin metadata */
        public final InterfaceC77835d egSignalProvider;

        /* renamed from: h */
        public final /* synthetic */ TripsUISaveNotePrimer f36911h;

        /* renamed from: i */
        public final /* synthetic */ List<GraphQLPairInput> f36912i;

        /* renamed from: j */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f36913j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUISaveNotePrimer tripsUISaveNotePrimer, List<GraphQLPairInput> list, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f36911h = tripsUISaveNotePrimer;
            this.f36912i = list;
            this.f36913j = function1;
            this.appContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(1059201365);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_SaveNoteMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
            this.egSignalProvider = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }

        /* renamed from: c */
        public static final Unit m30110c(a aVar, Function1 function1, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.startTime.setValue(null);
                function1.invoke(C41063f.m123531r(C74274z.f300130a.m234047b()));
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.startTime.setValue(null);
                ArrayList arrayList = new ArrayList();
                arrayList.add(C74274z.f300130a.m234046a());
                TripsUIToast tripsUIToastM30112d = aVar.m30112d(result);
                if (tripsUIToastM30112d != null) {
                    String text = tripsUIToastM30112d.getText();
                    String actionText = tripsUIToastM30112d.getActionText();
                    UiLinkAction uiLinkActionM30111e = aVar.m30111e(tripsUIToastM30112d);
                    arrayList.add(new C74247k0(new TripsToastSignalPayload(text, actionText, uiLinkActionM30111e != null ? C60976f.m190426a(uiLinkActionM30111e) : null, null, null, null, false, null, 248, null)));
                }
                if (((SharedUIAndroid_SaveNoteMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getSaveNote().getStatus() == wj4.f205465h) {
                    arrayList.add(new C74257p0(new C74257p0.Payload(null, true)));
                    arrayList.add(new C74268v());
                }
                function1.invoke(arrayList);
            }
            return Unit.f159932a;
        }

        /* renamed from: e */
        private final UiLinkAction m30111e(TripsUIToast tripsUIToast) {
            TripsUIToast.Action action = tripsUIToast.getAction();
            if (action != null) {
                return action.getUiLinkAction();
            }
            return null;
        }

        /* renamed from: d */
        public final TripsUIToast m30112d(AbstractC76863d<SharedUIAndroid_SaveNoteMutation.Data> abstractC76863d) {
            SharedUIAndroid_SaveNoteMutation.SaveNote saveNote;
            SharedUIAndroid_SaveNoteMutation.Toast toast;
            SharedUIAndroid_SaveNoteMutation.Data dataMo240752a = abstractC76863d.mo240752a();
            if (dataMo240752a == null || (saveNote = dataMo240752a.getSaveNote()) == null || (toast = saveNote.getToast()) == null) {
                return null;
            }
            return toast.getTripsUIToast();
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            SharedUIAndroid_SaveNoteMutation sharedUIAndroid_SaveNoteMutation = new SharedUIAndroid_SaveNoteMutation(this.contextInput, this.f36911h.getTripId(), new AbstractC46506w0.Present(this.f36911h.getNoteId()), this.f36912i);
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f36913j;
            C0083j.m233s3(c0083j, sharedUIAndroid_SaveNoteMutation, null, new Function1() { // from class: bv2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7057b.a.m30110c(this.f36902d, function1, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC78415a m30108a(@NotNull TripsUISaveNotePrimer tripsUISaveNotePrimer, @NotNull String telemetryComponentName, @NotNull List<GraphQLPairInput> noteData, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(tripsUISaveNotePrimer, "tripsUISaveNotePrimer");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(noteData, "noteData");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-1048406898);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1048406898, i14, -1, "com.eg.shareduicomponents.trips.mutation.itinerary.notes.saveNoteMutation (SaveNoteMutation.kt:34)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, tripsUISaveNotePrimer, noteData, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
