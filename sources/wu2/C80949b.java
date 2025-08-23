package wu2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import c70.TripsUIAcceptInvitePrimer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_AcceptInviteMutation;
import g80.TripsUIAcceptInviteFailureResponse;
import g80.TripsUIAcceptInviteSuccessResponse;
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
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wu2.C80949b;

/* compiled from: AcceptInviteMutation.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aV\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lc70/a;", "primer", "", "telemetryComponentName", "Lwt2/b;", "navigator", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc70/a;Ljava/lang/String;Lwt2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lvu2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wu2.b */
/* loaded from: classes2.dex */
public final class C80949b {

    /* compiled from: AcceptInviteMutation.kt */
    @Metadata(m122959d1 = {"\u0000c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"wu2/b$a", "Lvu2/a;", "", "execute", "()V", "Lg80/k;", ReqResponseLog.KEY_RESPONSE, "d", "(Lg80/k;)V", "Luz2/d$c;", "Le80/b$c;", "result", "", "Ltv2/l0;", "e", "(Luz2/d$c;)Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "componentName", "Ltz2/u;", "b", "Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "startTime", "La03/j;", "La03/j;", "sharedUIMutationsViewModel", "Lmd0/u40;", "Lmd0/u40;", "contextInput", "Landroid/content/Context;", PhoneLaunchActivity.TAG, "Landroid/content/Context;", "appContext", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wu2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: c, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: d, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: e, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: f, reason: from kotlin metadata */
        public final Context appContext;

        /* renamed from: g */
        public final /* synthetic */ TripsUIAcceptInvitePrimer f334408g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f334409h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC80867b f334410i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, InterfaceC3048a interfaceC3048a, TripsUIAcceptInvitePrimer tripsUIAcceptInvitePrimer, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC80867b interfaceC80867b) {
            this.f334408g = tripsUIAcceptInvitePrimer;
            this.f334409h = function1;
            this.f334410i = interfaceC80867b;
            this.componentName = str + "_AcceptInviteMutation";
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(2114056538);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
            this.appContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        }

        /* renamed from: c */
        public static final Unit m256112c(a aVar, Function1 function1, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
            } else if (result instanceof AbstractC76863d.Success) {
                aVar.startTime.setValue(null);
                AbstractC76863d.Success<SharedUIAndroid_AcceptInviteMutation.Data> success = (AbstractC76863d.Success) result;
                function1.invoke(aVar.m256114e(success));
                if (success.mo240752a().getAcceptInvite().getTripsUIAcceptInviteSuccessResponse() != null) {
                    TripsUIAcceptInviteSuccessResponse tripsUIAcceptInviteSuccessResponse = success.mo240752a().getAcceptInvite().getTripsUIAcceptInviteSuccessResponse();
                    Intrinsics.m123812g(tripsUIAcceptInviteSuccessResponse);
                    aVar.m256113d(tripsUIAcceptInviteSuccessResponse);
                }
            } else {
                if (!(result instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.startTime.setValue(null);
                C74273y c74273yM234047b = C74274z.f300130a.m234047b();
                String string = aVar.appContext.getString(C9483R.string.error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                function1.invoke(C41063f.m123530q(c74273yM234047b, new C74247k0(new TripsToastSignalPayload(string, null, null, null, null, null, false, null, 254, null))));
            }
            return Unit.f159932a;
        }

        /* renamed from: d */
        public final void m256113d(TripsUIAcceptInviteSuccessResponse response) {
            this.f334410i.navigate(new InterfaceC80868c.e(response.getLink().getHttpURI().getValue(), true, false, false, false, 28, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[], tv2.l0[]] */
        /* JADX WARN: Type inference failed for: r6v0, types: [tv2.k0] */
        /* renamed from: e */
        public final List<AbstractC74249l0<?>> m256114e(AbstractC76863d.Success<SharedUIAndroid_AcceptInviteMutation.Data> result) {
            TripsUIAcceptInviteSuccessResponse.Toast toast;
            TripsUIToast tripsUIToast;
            UiLinkAction uiLinkAction;
            UiLinkAction uiLinkAction2;
            InterfaceC80868c c74247k0 = null;
            if (result.mo240752a().getAcceptInvite().getTripsUIAcceptInviteFailureResponse() != null) {
                TripsUIAcceptInviteFailureResponse tripsUIAcceptInviteFailureResponse = result.mo240752a().getAcceptInvite().getTripsUIAcceptInviteFailureResponse();
                Intrinsics.m123812g(tripsUIAcceptInviteFailureResponse);
                TripsUIToast tripsUIToast2 = tripsUIAcceptInviteFailureResponse.getToast().getTripsUIToast();
                C74273y c74273yM234047b = C74274z.f300130a.m234047b();
                String text = tripsUIToast2.getText();
                String actionText = tripsUIToast2.getActionText();
                TripsUIToast.Action action = tripsUIToast2.getAction();
                if (action != null && (uiLinkAction2 = action.getUiLinkAction()) != null) {
                    c74247k0 = C80871f.m255877h(uiLinkAction2);
                }
                return C41063f.m123530q(c74273yM234047b, new C74247k0(new TripsToastSignalPayload(text, actionText, null, c74247k0, null, C7025a.m30038a(tripsUIToast2), false, null, 212, null)));
            }
            C74273y c74273yM234046a = C74274z.f300130a.m234046a();
            TripsUIAcceptInviteSuccessResponse tripsUIAcceptInviteSuccessResponse = result.mo240752a().getAcceptInvite().getTripsUIAcceptInviteSuccessResponse();
            if (tripsUIAcceptInviteSuccessResponse != null && (toast = tripsUIAcceptInviteSuccessResponse.getToast()) != null && (tripsUIToast = toast.getTripsUIToast()) != null) {
                String text2 = tripsUIToast.getText();
                String actionText2 = tripsUIToast.getActionText();
                TripsUIToast.Action action2 = tripsUIToast.getAction();
                if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null) {
                    c74247k0 = C80871f.m255877h(uiLinkAction);
                }
                c74247k0 = new C74247k0(new TripsToastSignalPayload(text2, actionText2, null, c74247k0, null, C7025a.m30038a(tripsUIToast), false, null, 212, null));
            }
            return C41063f.m123532s(new AbstractC74249l0[]{c74273yM234046a, c74247k0});
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            SharedUIAndroid_AcceptInviteMutation sharedUIAndroid_AcceptInviteMutation = new SharedUIAndroid_AcceptInviteMutation(this.f334408g.getInviteId(), this.f334408g.getTripId(), this.contextInput);
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f334409h;
            C0083j.m233s3(c0083j, sharedUIAndroid_AcceptInviteMutation, null, new Function1() { // from class: wu2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C80949b.a.m256112c(this.f334400d, function1, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC78415a m256110a(@NotNull TripsUIAcceptInvitePrimer primer, @NotNull String telemetryComponentName, InterfaceC80867b interfaceC80867b, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-1487049618);
        if ((i15 & 4) != 0) {
            interfaceC80867b = (InterfaceC80867b) interfaceC3048a.mo12231e(C80871f.m255875f());
        }
        InterfaceC80867b interfaceC80867b2 = interfaceC80867b;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1487049618, i14, -1, "com.eg.shareduicomponents.trips.mutation.acceptInvite.acceptInviteMutation (AcceptInviteMutation.kt:32)");
        }
        a aVar = new a(telemetryComponentName, interfaceC3048a, primer, onResult, interfaceC80867b2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
