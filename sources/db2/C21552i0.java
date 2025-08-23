package db2;

import a03.C0083j;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.trips.C9483R;
import java.util.List;
import java.util.Map;
import kb2.SaveItemToTripInput;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lb2.C43389d;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.TripItemInput;
import md0.cr3;
import md0.xz3;
import o30.CreateNewTripMutation;
import o30.SaveItemToTripMutation;
import o30.UnsaveItemFromTripMutation;
import org.jetbrains.annotations.NotNull;
import s30.TripsToast;
import s30.TripsView;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vv2.C78448h;
import zz2.C89027h;

/* compiled from: TripsService.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\"\b\u0002\u0010\u0010\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010 \u001a\u00020\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u00020\u00152\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R1\u0010\u0010\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\f8\u0006¢\u0006\f\n\u0004\b \u0010:\u001a\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Ldb2/i0;", "", "Llb2/d;", "viewProvider", "Lmd0/u40;", "context", "La03/j;", "viewModel", "Landroid/content/Context;", "appContext", "Ltz2/u;", "telemetryProvider", "Lkotlin/Function1;", "", "", "", "getLoadingDurationData", "<init>", "(Llb2/d;Lmd0/u40;La03/j;Landroid/content/Context;Ltz2/u;Lkotlin/jvm/functions/Function1;)V", "Lkb2/a0;", "itemInput", "", "i", "(Lkb2/a0;)V", "Lmd0/cr3;", "tripEntity", "Lmd0/ir3;", "k", "(Lmd0/cr3;Lmd0/ir3;)V", "", "Lmd0/df1;", "inputs", PhoneLaunchActivity.TAG, "(Ljava/util/List;)V", "Luz2/d;", "result", "h", "(Luz2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llb2/d;", "getViewProvider", "()Llb2/d;", "b", "Lmd0/u40;", "getContext", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "getViewModel", "()La03/j;", "d", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "e", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "Lkotlin/jvm/functions/Function1;", "getGetLoadingDurationData", "()Lkotlin/jvm/functions/Function1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db2.i0 */
/* loaded from: classes19.dex */
public final class C21552i0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43389d viewProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Map<String, String>> getLoadingDurationData;

    /* JADX WARN: Multi-variable type inference failed */
    public C21552i0(@NotNull C43389d viewProvider, @NotNull ContextInput context, @NotNull C0083j viewModel, @NotNull Context appContext, @NotNull InterfaceC74589u telemetryProvider, @NotNull Function1<? super Long, ? extends Map<String, String>> getLoadingDurationData) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(getLoadingDurationData, "getLoadingDurationData");
        this.viewProvider = viewProvider;
        this.context = context;
        this.viewModel = viewModel;
        this.appContext = appContext;
        this.telemetryProvider = telemetryProvider;
        this.getLoadingDurationData = getLoadingDurationData;
    }

    /* renamed from: e */
    public static final Map m63287e(Long l14) {
        return C41077t.m123590j();
    }

    /* renamed from: g */
    public static final Unit m63288g(C21552i0 c21552i0, AbstractC76863d it) {
        TripsView.Toast toast;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c21552i0.viewProvider.m136792d(false);
            TripsView tripsView = ((CreateNewTripMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getTrip().getCreateTrip().getTripsView();
            c21552i0.viewProvider.m136789a(new TripsViewData((tripsView == null || (toast = tripsView.getToast()) == null) ? null : toast.getTripsToast(), tripsView != null ? tripsView.getStatus() : null, tripsView != null ? tripsView.m211541j() : null, null, 8, null));
        } else {
            c21552i0.m63292h(it);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Long] */
    /* renamed from: j */
    public static final Unit m63289j(C21552i0 c21552i0, String str, Ref.ObjectRef objectRef, AbstractC76863d it) {
        TripsView.Toast toast;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c21552i0.viewProvider.m136792d(false);
            TripsView tripsView = ((SaveItemToTripMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getTrip().getSaveItemToTrip().getTripsView();
            c21552i0.viewProvider.m136789a(new TripsViewData((tripsView == null || (toast = tripsView.getToast()) == null) ? null : toast.getTripsToast(), tripsView != null ? tripsView.getStatus() : null, tripsView != null ? tripsView.m211541j() : null, null, 8, null));
            C89027h.m279703j(c21552i0.telemetryProvider, str, C41077t.m123597q(c21552i0.getLoadingDurationData.invoke(objectRef.f160328d), C78448h.m246334a()));
            objectRef.f160328d = null;
        } else if (it instanceof AbstractC76863d.Loading) {
            objectRef.f160328d = Long.valueOf(System.currentTimeMillis());
            C89027h.m279702i(c21552i0.telemetryProvider, str, C78448h.m246334a());
            c21552i0.m63292h(it);
        } else {
            if (!(it instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            C89027h.m279698e(c21552i0.telemetryProvider, str, (AbstractC76863d.Error) it, C41077t.m123597q(c21552i0.getLoadingDurationData.invoke(objectRef.f160328d), C78448h.m246334a()));
            objectRef.f160328d = null;
            c21552i0.m63292h(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m63290l(C21552i0 c21552i0, AbstractC76863d it) {
        TripsView.Toast toast;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c21552i0.viewProvider.m136792d(false);
            TripsView tripsView = ((UnsaveItemFromTripMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getTrip().getUnsaveItemFromTrip().getTripsView();
            c21552i0.viewProvider.m136789a(new TripsViewData((tripsView == null || (toast = tripsView.getToast()) == null) ? null : toast.getTripsToast(), tripsView != null ? tripsView.getStatus() : null, tripsView != null ? tripsView.m211541j() : null, null, 8, null));
        } else {
            c21552i0.m63292h(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public final void m63291f(@NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        C0083j.m233s3(this.viewModel, new CreateNewTripMutation(this.context, inputs), null, new Function1() { // from class: db2.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21552i0.m63288g(this.f74429d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: h */
    public final void m63292h(AbstractC76863d<?> result) {
        if (!(result instanceof AbstractC76863d.Error)) {
            if (result instanceof AbstractC76863d.Loading) {
                this.viewProvider.m136792d(true);
            }
        } else {
            C43389d c43389d = this.viewProvider;
            String string = this.appContext.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c43389d.m136789a(new TripsViewData(new TripsToast("", null, string, null, null), xz3.f206463g, null, null, 12, null));
        }
    }

    /* renamed from: i */
    public final void m63293i(@NotNull SaveItemToTripInput itemInput) {
        Intrinsics.checkNotNullParameter(itemInput, "itemInput");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0083j c0083j = this.viewModel;
        SaveItemToTripMutation saveItemToTripMutation = new SaveItemToTripMutation(this.context, itemInput.m116584b(), itemInput.getItemInput(), itemInput.m116585c());
        final String str = "LegacySaveItemToTripMutation";
        C0083j.m233s3(c0083j, saveItemToTripMutation, null, new Function1() { // from class: db2.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21552i0.m63289j(this.f74424d, str, objectRef, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: k */
    public final void m63294k(@NotNull cr3 tripEntity, @NotNull TripItemInput itemInput) {
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(itemInput, "itemInput");
        C0083j.m233s3(this.viewModel, new UnsaveItemFromTripMutation(this.context, tripEntity, itemInput), null, new Function1() { // from class: db2.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21552i0.m63290l(this.f74432d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    public /* synthetic */ C21552i0(C43389d c43389d, ContextInput contextInput, C0083j c0083j, Context context, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c43389d, contextInput, c0083j, context, interfaceC74589u, (i14 & 32) != 0 ? new Function1() { // from class: db2.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21552i0.m63287e((Long) obj);
            }
        } : function1);
    }
}
