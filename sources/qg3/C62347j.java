package qg3;

import ah1.C0878u;
import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import du3.C23268a;
import eg3.C24734a;
import eg3.C24735b;
import ez1.DestinationWishList;
import fz1.C28589o;
import fz1.C28597q1;
import fz1.C28612v1;
import gg3.EnumC29958c;
import gg3.InterfaceC29957b;
import kg3.C40467a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p183dn.WishlistToast;
import p658v0.C76975c;
import sg3.C68684c;
import sg3.InterfaceC68685d;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: DestinationWishlist.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R'\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0<0;8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lqg3/j;", "Lgg3/b;", "Lsg3/d;", "Lqg3/m;", "viewModel", "Lkg3/a;", "destinationTravelGuideActionHandler", "Lsg3/c;", "refreshController", "Leg3/a;", "discoverTabLoadingSpinnerDisplayController", "Leg3/b;", "discoverTabSnackbarDisplayController", "<init>", "(Lqg3/m;Lkg3/a;Lsg3/c;Leg3/a;Leg3/b;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "b", "()V", "Luz2/d$c;", "Ldn/v4;", "it", "l", "(Landroidx/compose/ui/Modifier;Luz2/d$c;Landroidx/compose/runtime/a;I)V", "", "deepLink", "B", "(Ljava/lang/String;)V", "url", "A", "E", "toastMessage", "D", "Lqg3/m;", "Lkg3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg3/a;", "d", "Leg3/b;", "Landroid/content/Context;", "e", "Landroid/content/Context;", "context", PhoneLaunchActivity.TAG, "Z", "shouldShowSnackbar", "Lgg3/c;", "g", "Lgg3/c;", "getId", "()Lgg3/c;", "id", "Law3/s0;", "Luz2/d;", "h", "Lkotlin/Lazy;", "z", "()Law3/s0;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qg3.j */
/* loaded from: classes6.dex */
public final class C62347j implements InterfaceC29957b, InterfaceC68685d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C62350m viewModel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C40467a destinationTravelGuideActionHandler;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C24734a discoverTabLoadingSpinnerDisplayController;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C24735b discoverTabSnackbarDisplayController;

    /* renamed from: e, reason: from kotlin metadata */
    public Context context;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean shouldShowSnackbar;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EnumC29958c id;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy flow;

    /* compiled from: DestinationWishlist.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qg3.j$a */
    public static final class a<T> implements InterfaceC88517g {
        public a() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean isAuth) {
            Intrinsics.checkNotNullParameter(isAuth, "isAuth");
            C62347j.this.viewModel.m194291r3().invoke(isAuth);
            C62347j.this.viewModel.m194295v3();
            C62347j.this.viewModel.m194296w3();
        }
    }

    /* compiled from: DestinationWishlist.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qg3.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends DestinationWishListResponse>>> {
        public b() {
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> m194285a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-5275314);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-5275314, i14, -1, "com.experiences.discover.item.wishlist.DestinationWishlist.Composable.<anonymous> (DestinationWishlist.kt:70)");
            }
            InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> flow = C62347j.this.getFlow();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return flow;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends DestinationWishListResponse>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m194285a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: DestinationWishlist.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qg3.j$c */
    public static final class c implements Function3<AbstractC76863d<? extends DestinationWishListResponse>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f248415d;

        /* renamed from: e */
        public final /* synthetic */ C62347j f248416e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f248417f;

        public c(InterfaceC2006f1 interfaceC2006f1, C62347j c62347j, Modifier modifier) {
            this.f248415d = interfaceC2006f1;
            this.f248416e = c62347j;
            this.f248417f = modifier;
        }

        /* renamed from: a */
        public final void m194286a(AbstractC76863d<DestinationWishListResponse> state, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(state, "state");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(state) : interfaceC3048a.mo12203Q(state) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1774398126, i14, -1, "com.experiences.discover.item.wishlist.DestinationWishlist.Composable.<anonymous> (DestinationWishlist.kt:73)");
            }
            if (state instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(1639782104);
                interfaceC3048a.mo12262r();
            } else if (state instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1639829658);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, this.f248415d.getTop(), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.mo12169B()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C28612v1.m85205k(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                if (!(state instanceof AbstractC76863d.Success)) {
                    interfaceC3048a.mo12271u(1299820934);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1640056144);
                this.f248416e.m194282l(this.f248417f, (AbstractC76863d.Success) state, interfaceC3048a, AbstractC76863d.Success.f311906j << 3);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends DestinationWishListResponse> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m194286a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationWishlist.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.discover.item.wishlist.DestinationWishlist$showDeleteDestinationSnackbar$1", m123675f = "DestinationWishlist.kt", m123676l = {169, 170}, m123677m = "invokeSuspend")
    /* renamed from: qg3.j$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f248418d;

        /* renamed from: f */
        public final /* synthetic */ String f248420f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f248420f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C62347j.this.new d(this.f248420f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r5.m73414b(r1, r4) == r0) goto L15;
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
                int r1 = r4.f248418d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L46
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.m122984b(r5)
                qg3.j r5 = qg3.C62347j.this
                eg3.a r5 = qg3.C62347j.m194273u(r5)
                r4.f248418d = r3
                java.lang.Object r5 = r5.m73411b(r4)
                if (r5 != r0) goto L30
                goto L45
            L30:
                qg3.j r5 = qg3.C62347j.this
                eg3.b r5 = qg3.C62347j.m194274v(r5)
                qg3.j$d$a r1 = new qg3.j$d$a
                java.lang.String r3 = r4.f248420f
                r1.<init>(r3)
                r4.f248418d = r2
                java.lang.Object r4 = r5.m73414b(r1, r4)
                if (r4 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: qg3.C62347j.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: DestinationWishlist.kt */
        @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"qg3/j$d$a", "Landroidx/compose/material/d3;", "", "dismiss", "()V", "performAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getActionLabel", "()Ljava/lang/String;", "actionLabel", "Landroidx/compose/material/f3;", "b", "Landroidx/compose/material/f3;", "getDuration", "()Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMessage", GrowthMobileProviderImpl.MESSAGE, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qg3.j$d$a */
        public static final class a implements InterfaceC2728d3 {

            /* renamed from: a, reason: from kotlin metadata */
            public final String actionLabel = "";

            /* renamed from: b, reason: from kotlin metadata */
            public final EnumC2739f3 duration = EnumC2739f3.Short;

            /* renamed from: c, reason: from kotlin metadata */
            public final String message;

            public a(String str) {
                this.message = str;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public String getActionLabel() {
                return this.actionLabel;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public EnumC2739f3 getDuration() {
                return this.duration;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public String getMessage() {
                return this.message;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public void dismiss() {
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public void performAction() {
            }
        }
    }

    /* compiled from: DestinationWishlist.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.discover.item.wishlist.DestinationWishlist$showLoadingSpinner$1", m123675f = "DestinationWishlist.kt", m123676l = {161}, m123677m = "invokeSuspend")
    /* renamed from: qg3.j$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f248424d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C62347j.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f248424d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C24734a c24734a = C62347j.this.discoverTabLoadingSpinnerDisplayController;
                this.f248424d = 1;
                if (c24734a.m73412c(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C62347j.this.shouldShowSnackbar = false;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C62347j(@NotNull C62350m viewModel, @NotNull C40467a destinationTravelGuideActionHandler, @NotNull C68684c refreshController, @NotNull C24734a discoverTabLoadingSpinnerDisplayController, @NotNull C24735b discoverTabSnackbarDisplayController) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(destinationTravelGuideActionHandler, "destinationTravelGuideActionHandler");
        Intrinsics.checkNotNullParameter(refreshController, "refreshController");
        Intrinsics.checkNotNullParameter(discoverTabLoadingSpinnerDisplayController, "discoverTabLoadingSpinnerDisplayController");
        Intrinsics.checkNotNullParameter(discoverTabSnackbarDisplayController, "discoverTabSnackbarDisplayController");
        this.viewModel = viewModel;
        this.destinationTravelGuideActionHandler = destinationTravelGuideActionHandler;
        this.discoverTabLoadingSpinnerDisplayController = discoverTabLoadingSpinnerDisplayController;
        this.discoverTabSnackbarDisplayController = discoverTabSnackbarDisplayController;
        this.id = EnumC29958c.f111774g;
        this.flow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: qg3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C62347j.m194277y(this.f248392d);
            }
        });
        refreshController.m214706a(this);
        viewModel.m194292s3().subscribe(new a());
    }

    /* renamed from: C */
    public static final Unit m194255C(C62347j c62347j, String str, boolean z14) {
        if (z14) {
            c62347j.m194278A(str);
            c62347j.viewModel.m194296w3();
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m194265m(C62347j c62347j) {
        c62347j.m194281E();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m194266n(C62347j c62347j, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (c62347j.viewModel.isUserAuth()) {
            c62347j.m194278A(it);
        } else {
            c62347j.m194279B(it);
            C62350m c62350m = c62347j.viewModel;
            Context context = c62347j.context;
            if (context == null) {
                Intrinsics.m123828w("context");
                context = null;
            }
            c62350m.m194294u3(context);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m194267o(C62347j c62347j, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c62347j.m194278A(it);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m194268p(C62347j c62347j, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c62347j.m194278A(it);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m194269q(C62347j c62347j, String str) {
        if (str != null) {
            c62347j.m194278A(str);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m194270r(C62347j c62347j, WishlistToast toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        c62347j.mo102795b();
        c62347j.m194280D(toast.getText());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m194271s(C62347j c62347j, Modifier modifier, AbstractC76863d.Success success, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c62347j.m194282l(modifier, success, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final InterfaceC5625s0 m194277y(C62347j c62347j) {
        return c62347j.viewModel.m194293t3();
    }

    /* renamed from: A */
    public final void m194278A(String url) {
        C40467a c40467a = this.destinationTravelGuideActionHandler;
        Context context = this.context;
        if (context == null) {
            Intrinsics.m123828w("context");
            context = null;
        }
        c40467a.m121497b(context).onLinkClicked(EnumC45615c.f183201f, url);
    }

    /* renamed from: B */
    public final void m194279B(final String deepLink) {
        this.viewModel.m194297y3(new Function1() { // from class: qg3.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62347j.m194255C(this.f248403d, deepLink, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: D */
    public final void m194280D(String toastMessage) {
        if (this.shouldShowSnackbar) {
            return;
        }
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264496c()), null, null, new d(toastMessage, null), 3, null);
        this.shouldShowSnackbar = true;
    }

    /* renamed from: E */
    public final void m194281E() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264496c()), null, null, new e(null), 3, null);
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-1333486834);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1333486834, i14, -1, "com.experiences.discover.item.wishlist.DestinationWishlist.Composable (DestinationWishlist.kt:67)");
        }
        C0878u.m2776b(new ChoreographyConfig(z14, false, null, null, 14, null), new b(), "DestinationWishlist", C76975c.m241308e(-1774398126, true, new c(paddingValues, this, modifier), interfaceC3048a, 54), interfaceC3048a, ChoreographyConfig.f4220e | 3456, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // sg3.InterfaceC68685d
    /* renamed from: b */
    public void mo102795b() {
        this.viewModel.m194295v3();
    }

    /* renamed from: l */
    public final void m194282l(final Modifier modifier, final AbstractC76863d.Success<DestinationWishListResponse> success, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1667470762);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1667470762, i15, -1, "com.experiences.discover.item.wishlist.DestinationWishlist.SuccessEntryPoint (DestinationWishlist.kt:91)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (C62351n.m194304g(success.mo240752a()) != null) {
                interfaceC3048aMo12172C.mo12271u(-1116311481);
                DestinationWishList destinationWishList = new DestinationWishList(C62351n.m194302e(success.mo240752a()), C62351n.m194305h(success.mo240752a()), C62351n.m194303f(success.mo240752a()));
                interfaceC3048aMo12172C.mo12271u(-1282923402);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qg3.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62347j.m194267o(this.f248393d, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1282921674);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: qg3.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62347j.m194268p(this.f248394d, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function12 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1282919808);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: qg3.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62347j.m194269q(this.f248395d, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function1 function13 = (Function1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1282915347);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: qg3.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62347j.m194270r(this.f248396d, (WishlistToast) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function14 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1282907704);
                boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: qg3.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62347j.m194265m(this.f248397d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C28597q1.m85186i(null, destinationWishList, null, function1, function12, function13, function14, (Function0) objMo12199O5, null, interfaceC3048aMo12172C, (DestinationWishList.f94681d << 3) | 384, 257);
                interfaceC3048aMo12172C.mo12262r();
            } else if (C62351n.m194300c(success.mo240752a()) != null) {
                interfaceC3048aMo12172C.mo12271u(-1115269044);
                DestinationWishList destinationWishList2 = new DestinationWishList(C62351n.m194298a(success.mo240752a()), C62351n.m194301d(success.mo240752a()), C62351n.m194299b(success.mo240752a()));
                interfaceC3048aMo12172C.mo12271u(-1282890582);
                boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: qg3.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62347j.m194266n(this.f248398d, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C28589o.m85155m(destinationWishList2, null, (Function1) objMo12199O6, interfaceC3048aMo12172C, DestinationWishList.f94681d | 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1114636706);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qg3.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62347j.m194271s(this.f248399d, modifier, success, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> getFlow() {
        return (InterfaceC5625s0) this.flow.getValue();
    }
}
