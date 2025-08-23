package dv2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.trips.C9483R;
import dv2.C23290b;
import e80.SharedUIAndroid_SaveTripItemCommentMutation;
import g80.TripsUIUpdateCommentFailureResponse;
import g80.TripsUIUpdateCommentSuccessResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k90.TripsUIComment;
import k90.TripsUIUpdateCommentPrimer;
import ke.UiLinkAction;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import pt2.TripsUINavigationAction;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74241h0;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;

/* compiled from: SaveTripItemCommentMutation.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006*\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u0019\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u00150\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\u0004\u0018\u00010\u001a*\b\u0012\u0004\u0012\u00020\u00150\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0018\u0010 \u001a\u00020\u0000*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\u0004\u0018\u00010\u0000*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\"\u001a\u0010&\u001a\u0004\u0018\u00010#*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0018\u0010*\u001a\u00020'*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"", "comment", "Lk90/x1;", "updateTripItemCommentPrimer", "telemetryComponentName", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", "n", "(Ljava/lang/String;Lk90/x1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "Lg80/y0$b;", "Lk90/a;", "o", "(Ljava/util/List;)Ljava/util/List;", "Luz2/d$c;", "Le80/m$b;", "Lg80/y0;", "k", "(Luz2/d$c;)Lg80/y0;", ReqResponseLog.KEY_RESPONSE, "Lg80/v0;", "j", "(Luz2/d$c;)Lg80/v0;", "failureResponse", "l", "(Lg80/v0;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "i", "actionLabel", "Lpt2/e;", "h", "(Lg80/v0;)Lpt2/e;", "action", "Lt50/r4;", "m", "(Lg80/v0;)Lt50/r4;", "tripsUIToast", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dv2.b */
/* loaded from: classes2.dex */
public final class C23290b {

    /* compiled from: SaveTripItemCommentMutation.kt */
    @Metadata(m122959d1 = {"\u0000[\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"dv2/b$a", "Lvu2/a;", "", "execute", "()V", "Luz2/d$c;", "Le80/m$b;", "result", "", "Ltv2/l0;", "d", "(Luz2/d$c;)Ljava/util/List;", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "appContext", "Lmd0/u40;", "b", "Lmd0/u40;", "contextInput", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", "Ln0/i1;", "startTime", "La03/j;", "e", "La03/j;", "sharedUIMutationsViewModel", "", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "componentName", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dv2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final Context appContext;

        /* renamed from: b, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: c, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: d, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: e, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: f, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: g */
        public final /* synthetic */ TripsUIUpdateCommentPrimer f81235g;

        /* renamed from: h */
        public final /* synthetic */ String f81236h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f81237i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUIUpdateCommentPrimer tripsUIUpdateCommentPrimer, String str2, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f81235g = tripsUIUpdateCommentPrimer;
            this.f81236h = str2;
            this.f81237i = function1;
            this.appContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(-294037678);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_SaveTripItemCommentMutation";
        }

        /* renamed from: c */
        public static final Unit m68254c(a aVar, Function1 function1, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(C23291c.f81238a.m68258c()));
            } else if (result instanceof AbstractC76863d.Error) {
                aVar.startTime.setValue(null);
                C74273y c74273yM68257b = C23291c.f81238a.m68257b();
                String string = aVar.appContext.getString(C9483R.string.error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                function1.invoke(C41063f.m123530q(c74273yM68257b, new C74247k0(new TripsToastSignalPayload(string, null, null, null, null, null, false, null, 254, null))));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.startTime.setValue(null);
                function1.invoke(aVar.m68255d((AbstractC76863d.Success) result));
            }
            return Unit.f159932a;
        }

        /* renamed from: d */
        public final List<AbstractC74249l0<?>> m68255d(AbstractC76863d.Success<SharedUIAndroid_SaveTripItemCommentMutation.Data> result) {
            String string;
            if (result.mo240752a().getSaveTripItemComment().getTripsUIUpdateCommentFailureResponse() == null) {
                C74273y c74273yM68256a = C23291c.f81238a.m68256a();
                TripsUIUpdateCommentSuccessResponse tripsUIUpdateCommentSuccessResponseM68248k = C23290b.m68248k(result);
                return C41063f.m123532s(c74273yM68256a, tripsUIUpdateCommentSuccessResponseM68248k != null ? new C74241h0(new SaveTripItemCommentSignalPayload(C23290b.m68252o(tripsUIUpdateCommentSuccessResponseM68248k.m86690b()), tripsUIUpdateCommentSuccessResponseM68248k.getActionCount().getTripsUIActionCount())) : null);
            }
            C74273y c74273yM68257b = C23291c.f81238a.m68257b();
            TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponseM68247j = C23290b.m68247j(result);
            if (tripsUIUpdateCommentFailureResponseM68247j == null || (string = C23290b.m68249l(tripsUIUpdateCommentFailureResponseM68247j)) == null) {
                string = this.appContext.getString(C9483R.string.error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponseM68247j2 = C23290b.m68247j(result);
            String strM68246i = tripsUIUpdateCommentFailureResponseM68247j2 != null ? C23290b.m68246i(tripsUIUpdateCommentFailureResponseM68247j2) : null;
            TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponseM68247j3 = C23290b.m68247j(result);
            TripsUINavigationAction tripsUINavigationActionM68245h = tripsUIUpdateCommentFailureResponseM68247j3 != null ? C23290b.m68245h(tripsUIUpdateCommentFailureResponseM68247j3) : null;
            TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponseM68247j4 = C23290b.m68247j(result);
            return C41063f.m123530q(c74273yM68257b, new C74247k0(new TripsToastSignalPayload(string, strM68246i, tripsUINavigationActionM68245h, null, null, C7025a.m30038a(tripsUIUpdateCommentFailureResponseM68247j4 != null ? C23290b.m68250m(tripsUIUpdateCommentFailureResponseM68247j4) : null), false, null, 216, null)));
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            ContextInput contextInput = this.contextInput;
            String itemId = this.f81235g.getItemId();
            SharedUIAndroid_SaveTripItemCommentMutation sharedUIAndroid_SaveTripItemCommentMutation = new SharedUIAndroid_SaveTripItemCommentMutation(contextInput, this.f81235g.getTripId(), itemId, this.f81236h, AbstractC46506w0.INSTANCE.m146519c(this.f81235g.getCommentId()));
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f81237i;
            C0083j.m233s3(c0083j, sharedUIAndroid_SaveTripItemCommentMutation, null, new Function1() { // from class: dv2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C23290b.a.m68254c(this.f81227d, function1, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: h */
    public static final TripsUINavigationAction m68245h(TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse) {
        UiLinkAction uiLinkAction;
        TripsUIToast.Action action = tripsUIUpdateCommentFailureResponse.getToast().getTripsUIToast().getAction();
        if (action == null || (uiLinkAction = action.getUiLinkAction()) == null) {
            return null;
        }
        return C60976f.m190426a(uiLinkAction);
    }

    /* renamed from: i */
    public static final String m68246i(TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse) {
        return tripsUIUpdateCommentFailureResponse.getToast().getTripsUIToast().getActionText();
    }

    /* renamed from: j */
    public static final TripsUIUpdateCommentFailureResponse m68247j(AbstractC76863d.Success<SharedUIAndroid_SaveTripItemCommentMutation.Data> success) {
        return success.mo240752a().getSaveTripItemComment().getTripsUIUpdateCommentFailureResponse();
    }

    /* renamed from: k */
    public static final TripsUIUpdateCommentSuccessResponse m68248k(AbstractC76863d.Success<SharedUIAndroid_SaveTripItemCommentMutation.Data> success) {
        return success.mo240752a().getSaveTripItemComment().getTripsUIUpdateCommentSuccessResponse();
    }

    /* renamed from: l */
    public static final String m68249l(TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse) {
        return tripsUIUpdateCommentFailureResponse.getToast().getTripsUIToast().getText();
    }

    /* renamed from: m */
    public static final TripsUIToast m68250m(TripsUIUpdateCommentFailureResponse tripsUIUpdateCommentFailureResponse) {
        return tripsUIUpdateCommentFailureResponse.getToast().getTripsUIToast();
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC78415a m68251n(@NotNull String comment, @NotNull TripsUIUpdateCommentPrimer updateTripItemCommentPrimer, @NotNull String telemetryComponentName, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(updateTripItemCommentPrimer, "updateTripItemCommentPrimer");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-129937264);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-129937264, i14, -1, "com.eg.shareduicomponents.trips.mutation.saveTripItemComment.saveTripItemCommentMutation (SaveTripItemCommentMutation.kt:35)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, updateTripItemCommentPrimer, comment, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    /* renamed from: o */
    public static final List<TripsUIComment> m68252o(List<TripsUIUpdateCommentSuccessResponse.Comment> list) {
        List<TripsUIUpdateCommentSuccessResponse.Comment> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIUpdateCommentSuccessResponse.Comment) it.next()).getTripsUIComment());
        }
        return arrayList;
    }
}
