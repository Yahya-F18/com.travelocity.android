package xu2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_CreateTripMutation;
import g60.TripsUICreateTripPrimer;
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
import md0.TripsUITripContextInput;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74250m;
import tv2.C74273y;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import xu2.C84015b;

/* compiled from: CreateTripMutation.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ad\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00002+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\f\b\t\u0012\b\b\u0001\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "name", "description", "Lg60/n;", "tripsUICreateTripPrimer", "telemetryComponentName", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "signals", "", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lg60/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lvu2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xu2.b */
/* loaded from: classes2.dex */
public final class C84015b {

    /* compiled from: CreateTripMutation.kt */
    @Metadata(m122959d1 = {"\u0000i\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\u0004\u0018\u00010+*\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010,R\u001e\u00101\u001a\u00020**\b\u0012\u0004\u0012\u00020/0.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00100R\u0018\u00105\u001a\u000203*\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u00104¨\u00066"}, m122960d2 = {"xu2/b$a", "Lvu2/a;", "", "execute", "()V", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "appContext", "Ltz2/u;", "b", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "getStartTime", "()Ln0/i1;", "startTime", "La03/j;", "d", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "e", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "Lt50/r4;", "Lke/s3;", "(Lt50/r4;)Lke/s3;", "uiLinkAction", "Luz2/d$c;", "Le80/f$c;", "(Luz2/d$c;)Lt50/r4;", "tripsUIToast", "Lg60/n;", "Lmd0/jn4;", "(Lg60/n;)Lmd0/jn4;", "toTripsUITripContextInput", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xu2.b$a */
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

        /* renamed from: g */
        public final /* synthetic */ TripsUICreateTripPrimer f346618g;

        /* renamed from: h */
        public final /* synthetic */ String f346619h;

        /* renamed from: i */
        public final /* synthetic */ String f346620i;

        /* renamed from: j */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f346621j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUICreateTripPrimer tripsUICreateTripPrimer, String str2, String str3, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f346618g = tripsUICreateTripPrimer;
            this.f346619h = str2;
            this.f346620i = str3;
            this.f346621j = function1;
            this.appContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(-1725693254);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_CreateTripMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* renamed from: c */
        public static final Unit m264373c(a aVar, Function1 function1, TripsUICreateTripPrimer tripsUICreateTripPrimer, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.startTime.setValue(null);
                C74273y c74273yM234046a = C74274z.f300130a.m234046a();
                String string = aVar.appContext.getString(C9483R.string.error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                function1.invoke(C41063f.m123530q(c74273yM234046a, new C74247k0(new TripsToastSignalPayload(string, null, null, null, null, null, false, null, 254, null))));
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.startTime.setValue(null);
                C74273y c74273yM234046a2 = C74274z.f300130a.m234046a();
                AbstractC76863d.Success<SharedUIAndroid_CreateTripMutation.Data> success = (AbstractC76863d.Success) result;
                String text = aVar.m264375e(success).getText();
                String actionText = aVar.m264375e(success).getActionText();
                UiLinkAction uiLinkActionM264376f = aVar.m264376f(aVar.m264375e(success));
                function1.invoke(C41063f.m123532s(c74273yM234046a2, new C74247k0(new TripsToastSignalPayload(text, actionText, uiLinkActionM264376f != null ? C60976f.m190426a(uiLinkActionM264376f) : null, null, null, C7025a.m30038a(aVar.m264375e(success)), false, null, 216, null)), tripsUICreateTripPrimer != null ? new C74250m() : null));
            }
            return Unit.f159932a;
        }

        /* renamed from: d */
        public final TripsUITripContextInput m264374d(TripsUICreateTripPrimer tripsUICreateTripPrimer) {
            return new TripsUITripContextInput(tripsUICreateTripPrimer.getTripContext().getTripsUITripContext().getFromTripId(), AbstractC46506w0.INSTANCE.m146519c(tripsUICreateTripPrimer.getTripContext().getTripsUITripContext().getToTripId()));
        }

        /* renamed from: e */
        public final TripsUIToast m264375e(AbstractC76863d.Success<SharedUIAndroid_CreateTripMutation.Data> success) {
            return success.mo240752a().getCreateTrip().getToast().getTripsUIToast();
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            ContextInput contextInput = this.contextInput;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            TripsUICreateTripPrimer tripsUICreateTripPrimer = this.f346618g;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(tripsUICreateTripPrimer != null ? tripsUICreateTripPrimer.getItemId() : null);
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(this.f346619h);
            TripsUICreateTripPrimer tripsUICreateTripPrimer2 = this.f346618g;
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(tripsUICreateTripPrimer2 != null ? tripsUICreateTripPrimer2.getOperationType() : null);
            TripsUICreateTripPrimer tripsUICreateTripPrimer3 = this.f346618g;
            SharedUIAndroid_CreateTripMutation sharedUIAndroid_CreateTripMutation = new SharedUIAndroid_CreateTripMutation(contextInput, abstractC46506w0M146519c2, abstractC46506w0M146519c, this.f346620i, abstractC46506w0M146519c3, companion.m146519c(tripsUICreateTripPrimer3 != null ? m264374d(tripsUICreateTripPrimer3) : null));
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f346621j;
            final TripsUICreateTripPrimer tripsUICreateTripPrimer4 = this.f346618g;
            C0083j.m233s3(c0083j, sharedUIAndroid_CreateTripMutation, null, new Function1() { // from class: xu2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C84015b.a.m264373c(this.f346609d, function1, tripsUICreateTripPrimer4, (AbstractC76863d) obj);
                }
            }, 2, null);
        }

        /* renamed from: f */
        public final UiLinkAction m264376f(TripsUIToast tripsUIToast) {
            TripsUIToast.Action action = tripsUIToast.getAction();
            if (action != null) {
                return action.getUiLinkAction();
            }
            return null;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC78415a m264371a(@NotNull String name, String str, TripsUICreateTripPrimer tripsUICreateTripPrimer, @NotNull String telemetryComponentName, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(298286531);
        if ((i15 & 2) != 0) {
            str = null;
        }
        if ((i15 & 4) != 0) {
            tripsUICreateTripPrimer = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(298286531, i14, -1, "com.eg.shareduicomponents.trips.mutation.createTrip.createTripMutation (CreateTripMutation.kt:34)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, tripsUICreateTripPrimer, str, name, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
