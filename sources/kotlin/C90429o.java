package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.destination.C9142R;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.C90429o;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45611a1;
import ly1.C45616c0;
import ly1.C45670z0;
import ly1.LoginResultHandler;
import nd3.EnumC54971t;
import o93.C57201c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DeleteDestinationFromWishlistMutation;
import p709wm.DestinationsGalleryQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import r93.AbstractC63904f;
import r93.EnumC63903e;
import rz2.C66892f0;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationGalleryContainer.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a©\u0001\u0010\u0014\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0019\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a£\u0001\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b \u0010!¨\u0006&²\u0006\u0016\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0016\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onCategoryClick", "onTravelGuideClick", "Lkotlin/Function0;", "onToolbarClick", "Ln0/d3;", "Luz2/d;", "Lwm/k$i;", "state", "Liz2/c;", "forceRefresh", "Lly1/l0;", "Lkotlin/ParameterName;", "name", "onLoginResult", "onLoginFlow", "deeplink", "onToastAction", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "toolbarBackClick", "Ln0/i1;", "toolbarTitle", "u", "(Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;I)V", "data", "", "isHeadingVisible", "Ltz2/v;", "tracking", "o", "(Lwm/k$i;Ln0/i1;Liz2/c;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/b$b;", "deleteMutationState", "Lwm/a$c;", "addMutationState", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy1.o, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90429o {

    /* compiled from: DestinationGalleryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DestinationGalleryContainerKt$DestinationGalleryContainer$1$1", m123675f = "DestinationGalleryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oy1.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234609d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35841c f234610e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC35841c interfaceC35841c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f234610e = interfaceC35841c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f234610e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234609d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f234610e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationGalleryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DestinationGalleryContainerKt$DestinationGalleryContent$1$1", m123675f = "DestinationGalleryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: oy1.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234611d;

        /* renamed from: e */
        public final /* synthetic */ DestinationsGalleryQuery.Data f234612e;

        /* renamed from: f */
        public final /* synthetic */ C45670z0 f234613f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DestinationsGalleryQuery.Data data, C45670z0 c45670z0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f234612e = data;
            this.f234613f = c45670z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f234612e, this.f234613f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<DestinationsGalleryQuery.Card1> listM252664a;
            C23268a.m68194g();
            if (this.f234611d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides = this.f234612e.getExploreAllGuides();
            if (exploreAllGuides != null && (listM252664a = exploreAllGuides.m252664a()) != null) {
                this.f234613f.m143913c4(listM252664a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationGalleryContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.o$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationsGalleryQuery.DiscoverDestinations f234614d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f234615e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f234616f;

        /* renamed from: g */
        public final /* synthetic */ DestinationsGalleryQuery.ExploreAllGuides f234617g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f234618h;

        /* renamed from: i */
        public final /* synthetic */ C45670z0 f234619i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f234620j;

        /* renamed from: k */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f234621k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC35841c f234622l;

        /* JADX WARN: Multi-variable type inference failed */
        public c(DestinationsGalleryQuery.DiscoverDestinations discoverDestinations, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, C45670z0 c45670z0, Function1<? super String, Unit> function12, Function1<? super LoginResultHandler, Unit> function13, InterfaceC35841c interfaceC35841c) {
            this.f234614d = discoverDestinations;
            this.f234615e = function1;
            this.f234616f = interfaceC53449i1;
            this.f234617g = exploreAllGuides;
            this.f234618h = interfaceC53426d3;
            this.f234619i = c45670z0;
            this.f234620j = function12;
            this.f234621k = function13;
            this.f234622l = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m184692h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184693g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1001022428, i14, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationGalleryContainer.kt:190)");
            }
            DestinationsGalleryQuery.DiscoverDestinations discoverDestinations = this.f234614d;
            Function1<String, Unit> function1 = this.f234615e;
            interfaceC3048a.mo12271u(-33058436);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f234616f);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f234616f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90429o.c.m184692h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C59070y1.m184852u(discoverDestinations, function1, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            C59047s2.m184772E(this.f234617g, this.f234618h, this.f234619i, this.f234620j, this.f234621k, this.f234622l, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m184693g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationGalleryContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.o$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35841c f234623d;

        public d(InterfaceC35841c interfaceC35841c) {
            this.f234623d = interfaceC35841c;
        }

        /* renamed from: h */
        public static final Unit m184695h(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184696g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-840315731, i14, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationGalleryContainer.kt:208)");
            }
            Modifier modifierMo7754j = item.mo7754j(Modifier.INSTANCE, 1.0f);
            InterfaceC3070c interfaceC3070cM12799b = InterfaceC3070c.INSTANCE.m12799b();
            final InterfaceC35841c interfaceC35841c = this.f234623d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierMo7754j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-2097159091);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC35841c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oy1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90429o.d.m184695h(interfaceC35841c);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90431u.m184812d((Function0) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m184696g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"oy1/o$e", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.o$e */
    public static final class e implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C45670z0 f234624a;

        public e(C45670z0 c45670z0) {
            this.f234624a = c45670z0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f234624a.m143910Z3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184677j(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p709wm.DestinationsGalleryQuery.Data>> r33, iz2.InterfaceC35841c r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1071
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90429o.m184677j(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, n0.d3, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m184678k(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        InterfaceC74590v.a.m234672f(interfaceC74590v, "App.TravelGuideGallery.back.interaction", "back button click", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m184679l(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m184680m(InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        C58972a c58972a = C58972a.f234404a;
        InterfaceC2252x.m8447f(LazyColumn, null, null, c58972a.m184591a(), 3, null);
        InterfaceC2252x.m8446e(LazyColumn, 7, null, null, c58972a.m184592b(), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m184681n(Function1 function1, Function1 function12, Function0 function0, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function1 function13, Function1 function14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m184677j(function1, function12, function0, interfaceC53426d3, interfaceC35841c, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    /* renamed from: o */
    public static final void m184682o(@NotNull final DestinationsGalleryQuery.Data data, @NotNull final InterfaceC53449i1<Boolean> isHeadingVisible, @NotNull final InterfaceC35841c forceRefresh, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super String, Unit> onTravelGuideClick, @NotNull final Function1<? super String, Unit> onCategoryClick, @NotNull final Function1<? super LoginResultHandler, Unit> onLoginFlow, @NotNull final Function1<? super String, Unit> onToastAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        final C45670z0 c45670z0;
        ?? r04;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(isHeadingVisible, "isHeadingVisible");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        Intrinsics.checkNotNullParameter(onToastAction, "onToastAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-100102289);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isHeadingVisible) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCategoryClick) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoginFlow) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onToastAction) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-100102289, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryContent (DestinationGalleryContainer.kt:161)");
            }
            final DestinationsGalleryQuery.DiscoverDestinations discoverDestinations = data.getDiscoverDestinations();
            int i17 = i15;
            final DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides = data.getExploreAllGuides();
            C45611a1 c45611a1 = new C45611a1(C66892f0.m209693r(interfaceC3048aMo12172C, 0), C66892f0.m209693r(interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C45670z0.class), interfaceC4101i1M258235a, null, c45611a1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C45670z0 c45670z02 = (C45670z0) abstractC4086d1M258242e;
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1904258435);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(c45670z02);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(data, c45670z02, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(c45670z02.m143901J3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(c45670z02.m143899F3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(c45670z02.m143898E3(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(1904271186);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c45670z02);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oy1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90429o.m184685r(c45670z02, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "DestinationCategoryLazyColumn");
            interfaceC3048aMo12172C.mo12271u(-2050127761);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(discoverDestinations) | interfaceC3048aMo12172C.mo12203Q(exploreAllGuides) | ((458752 & i17) == 131072) | ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167615b) | interfaceC3048aMo12172C.mo12203Q(c45670z02) | ((57344 & i17) == 16384) | ((3670016 & i17) == 1048576) | interfaceC3048aMo12172C.mo12203Q(forceRefresh);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i17;
                c45670z0 = c45670z02;
                r04 = 0;
                companion = companion2;
                Function1 function1 = new Function1() { // from class: oy1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90429o.m184686s(discoverDestinations, exploreAllGuides, onCategoryClick, isHeadingVisible, interfaceC53426d3M167615b, c45670z0, onTravelGuideClick, onLoginFlow, forceRefresh, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O3 = function1;
            } else {
                i16 = i17;
                c45670z0 = c45670z02;
                r04 = 0;
                companion = companion2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, null, null, false, null, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 6, 254);
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion3.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), r04);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r04);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863dM184683p = m184683p(interfaceC53426d3M167615b2);
            AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863dM184684q = m184684q(interfaceC53426d3M167615b3);
            Function0<Unit> function0M143900G3 = c45670z0.m143900G3();
            int i18 = AbstractC76863d.f311893d;
            C45616c0.m143623i(tracking, abstractC76863dM184683p, abstractC76863dM184684q, onToastAction, function0M143900G3, interfaceC3048aMo12172C, ((i16 >> 9) & 14) | (i18 << 3) | (i18 << 6) | ((i16 >> 12) & 7168), 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90429o.m184687t(data, isHeadingVisible, forceRefresh, tracking, onTravelGuideClick, onCategoryClick, onLoginFlow, onToastAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> m184683p(InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: q */
    public static final AbstractC76863d<AddDestinationToWishlistMutation.Data> m184684q(InterfaceC53426d3<? extends AbstractC76863d<AddDestinationToWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: r */
    public static final InterfaceC53418c0 m184685r(C45670z0 c45670z0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new e(c45670z0);
    }

    /* renamed from: s */
    public static final Unit m184686s(DestinationsGalleryQuery.DiscoverDestinations discoverDestinations, DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function12, Function1 function13, InterfaceC35841c interfaceC35841c, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (discoverDestinations == null || exploreAllGuides == null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-840315731, true, new d(interfaceC35841c)), 3, null);
        } else {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1001022428, true, new c(discoverDestinations, function1, interfaceC53449i1, exploreAllGuides, interfaceC53426d3, c45670z0, function12, function13, interfaceC35841c)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m184687t(DestinationsGalleryQuery.Data data, InterfaceC53449i1 interfaceC53449i1, InterfaceC35841c interfaceC35841c, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184682o(data, interfaceC53449i1, interfaceC35841c, interfaceC74590v, function1, function12, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m184688u(@NotNull final Function0<Unit> toolbarBackClick, @NotNull final InterfaceC53449i1<String> toolbarTitle, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(toolbarBackClick, "toolbarBackClick");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(276934989);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolbarBackClick) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(toolbarTitle) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(276934989, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryToolbar (DestinationGalleryContainer.kt:134)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DestinationGalleryToolbar");
            AbstractC63904f.a aVar = new AbstractC63904f.a(EnumC63903e.f254813e);
            int i16 = i15;
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9142R.string.back_accessibility, interfaceC3048aMo12172C, 0);
            String value = toolbarTitle.getValue();
            interfaceC3048aMo12172C.mo12271u(1897581509);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oy1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90429o.m184689v(toolbarBackClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C57201c.m178344b(aVar, enumC54971t, modifierM15206a, (Function0) objMo12199O, value, null, null, false, strM223057b, null, null, null, null, interfaceC3048a2, AbstractC63904f.a.f254821d | 432, 0, 7904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90429o.m184690w(toolbarBackClick, toolbarTitle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m184689v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m184690w(Function0 function0, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m184688u(function0, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
