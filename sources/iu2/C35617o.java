package iu2;

import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.p063eg.clickstream.Event;
import iu2.InterfaceC35609k;
import iu2.InterfaceC35613m;
import iz2.InterfaceC35841c;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import v60.SharedUIAndroid_TripItemImageGalleryQuery;
import x60.ImageGallerySheetToolbar;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010$\u001a\u00020\u00072\u0010\u0010#\u001a\f\u0012\u0004\u0012\u00020!0 j\u0002`\"H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R \u00104\u001a\b\u0012\u0004\u0012\u0002000/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u00101\u001a\u0004\b2\u00103R\"\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b'\u00108¨\u0006:"}, m122960d2 = {"Liu2/o;", "Liu2/n;", "", "errorText", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "close", "Lx60/y;", "toolbar", "Lxv3/o0;", "scope", "<init>", "(Ljava/lang/String;Ltz2/v;Lkotlin/jvm/functions/Function0;Lx60/y;Lxv3/o0;)V", "Lke/l;", "analytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)V", "Lk50/c;", "clickStreamAnalytics", "Liu2/k;", ProductTemplateFailureEventKeys.EVENT_TYPE, PhoneLaunchActivity.TAG, "(Lk50/c;Liu2/k;)V", "Liz2/c;", "refresh", "d", "(Liz2/c;)V", "g", "()V", "dismiss", "Luz2/d;", "Lv60/a$b;", "Lcom/eg/shareduicomponents/trips/gallery/ImageGalleryResult;", "result", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;)V", "Ljava/lang/String;", "b", "Ltz2/v;", "Lkotlin/jvm/functions/Function0;", "Lx60/y;", "e", "()Lx60/y;", "Lxv3/o0;", "Liz2/c;", "Law3/e0;", "Liu2/m;", "Law3/e0;", "getUiState", "()Law3/e0;", "uiState", "Law3/d0;", "h", "Law3/d0;", "()Law3/d0;", "toast", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.o */
/* loaded from: classes2.dex */
public final class C35617o implements InterfaceC35615n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String errorText;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> close;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageGallerySheetToolbar toolbar;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC35841c refresh;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InterfaceC35613m> uiState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> toast;

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.gallery.ImageGalleryViewModelImpl$mapToUIState$1", m123675f = "ImageGalleryViewModel.kt", m123676l = {157, 158}, m123677m = "invokeSuspend")
    /* renamed from: iu2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136178d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35613m f136180f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC35613m interfaceC35613m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f136180f = interfaceC35613m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C35617o.this.new a(this.f136180f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f136178d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L4d
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                iu2.o r5 = iu2.C35617o.this
                aw3.e0 r5 = r5.getUiState()
                iu2.m r1 = r4.f136180f
                r4.f136178d = r3
                java.lang.Object r5 = r5.emit(r1, r4)
                if (r5 != r0) goto L32
                goto L4c
            L32:
                iu2.m r5 = r4.f136180f
                boolean r5 = r5 instanceof iu2.InterfaceC35613m.a
                if (r5 == 0) goto L4d
                iu2.o r5 = iu2.C35617o.this
                aw3.d0 r5 = r5.mo106343b()
                iu2.o r1 = iu2.C35617o.this
                java.lang.String r1 = iu2.C35617o.m106349h(r1)
                r4.f136178d = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: iu2.C35617o.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C35617o(@NotNull String errorText, @NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> close, @NotNull ImageGallerySheetToolbar toolbar, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.errorText = errorText;
        this.tracking = tracking;
        this.close = close;
        this.toolbar = toolbar;
        this.scope = scope;
        this.uiState = C5629u0.m25784a(InterfaceC35613m.c.f136159a);
        this.toast = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // iu2.InterfaceC35615n
    /* renamed from: a */
    public void mo106342a(ClientSideAnalytics analytics) {
        C68042r.m213549l(this.tracking, analytics);
    }

    @Override // iu2.InterfaceC35615n
    @NotNull
    /* renamed from: b */
    public InterfaceC5595d0<String> mo106343b() {
        return this.toast;
    }

    @Override // iu2.InterfaceC35615n
    /* renamed from: c */
    public void mo106344c(@NotNull AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C84086k.m264625d(this.scope, null, null, new a(C35619p.m106367r(result), null), 3, null);
    }

    @Override // iu2.InterfaceC35615n
    /* renamed from: d */
    public void mo106345d(@NotNull InterfaceC35841c refresh) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        this.refresh = refresh;
    }

    @Override // iu2.InterfaceC35615n
    public void dismiss() {
        ImageGallerySheetToolbar.CloseClickstreamAnalytics closeClickstreamAnalytics = getToolbar().getCloseClickstreamAnalytics();
        mo106347f(closeClickstreamAnalytics != null ? closeClickstreamAnalytics.getTripsUIClickstreamAnalytics() : null, InterfaceC35609k.a.f136137a);
        this.close.invoke();
    }

    @Override // iu2.InterfaceC35615n
    @NotNull
    /* renamed from: e, reason: from getter */
    public ImageGallerySheetToolbar getToolbar() {
        return this.toolbar;
    }

    @Override // iu2.InterfaceC35615n
    /* renamed from: f */
    public void mo106347f(TripsUIClickstreamAnalytics clickStreamAnalytics, @NotNull InterfaceC35609k eventType) {
        Event eventM106363n;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (clickStreamAnalytics != null) {
            if (eventType instanceof InterfaceC35609k.b) {
                eventM106363n = C35619p.m106364o(clickStreamAnalytics);
            } else if (eventType instanceof InterfaceC35609k.c) {
                eventM106363n = C35619p.m106365p(clickStreamAnalytics);
            } else if (eventType instanceof InterfaceC35609k.d) {
                eventM106363n = C35619p.m106366q(clickStreamAnalytics);
            } else {
                if (!(eventType instanceof InterfaceC35609k.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                eventM106363n = C35619p.m106363n(clickStreamAnalytics);
            }
            this.tracking.track(eventM106363n, clickStreamAnalytics.getPayload());
        }
    }

    @Override // iu2.InterfaceC35615n
    /* renamed from: g */
    public void mo106348g() {
        InterfaceC35841c interfaceC35841c = this.refresh;
        if (interfaceC35841c != null) {
            interfaceC35841c.invoke();
        }
    }

    @Override // iu2.InterfaceC35615n
    @NotNull
    public InterfaceC5597e0<InterfaceC35613m> getUiState() {
        return this.uiState;
    }

    public /* synthetic */ C35617o(String str, InterfaceC74590v interfaceC74590v, Function0 function0, ImageGallerySheetToolbar imageGallerySheetToolbar, InterfaceC84103o0 interfaceC84103o0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC74590v, function0, imageGallerySheetToolbar, (i14 & 16) != 0 ? C84107p0.m264715b() : interfaceC84103o0);
    }
}
