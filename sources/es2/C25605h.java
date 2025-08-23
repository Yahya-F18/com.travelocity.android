package es2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import gs2.C30627g;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Set;
import jo.DiscoveryClientSideAnalytics;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import js2.C37955c;
import ke.HttpURI;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import qr2.EnumC62979e;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vr2.SponsoredContentAdData;
import x20.MultiListingAdQuery;
import xv3.InterfaceC84103o0;

/* compiled from: SponsoredContentMultiListingAdComponent.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0087\u0001\u0010\u0014\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0081\u0001\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aC\u0010 \u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0004\b \u0010!\u001a)\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006%²\u0006\u000e\u0010$\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lx20/f$d;", "result", "Liz2/c;", "forceRefresh", "Lma/w0;", "", "pageId", "", "inLazyLoadWindow", "Lkotlin/Function1;", "Lc02/s;", "", "discoveryInteraction", "Ljs2/f;", "sponsoredContentAction", "Ljs2/g;", "sponsoredContentInteraction", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Luz2/d;Liz2/c;Lma/w0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "interaction", "isHomeSponsoredAdsClickRefactoringEnabled", "clickBeacon", "", "mesoClickBeaconList", "state", "Ltz2/v;", "tracking", "o", "(Lc02/s;ZLjava/lang/String;Ljava/util/List;Luz2/d;Ltz2/v;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "p", "(Lc02/s;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;)V", "n", "(Lc02/s;Ltz2/v;Ljava/lang/String;)V", "shouldRefresh", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: es2.h */
/* loaded from: classes2.dex */
public final class C25605h {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: es2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92562d;

        /* renamed from: e */
        public /* synthetic */ Object f92563e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f92564f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f92565g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f92566h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f92567i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f92564f = interfaceC77835d;
            this.f92565g = coroutineContext;
            this.f92566h = function1;
            this.f92567i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f92564f, this.f92565g, this.f92566h, this.f92567i, continuation);
            aVar.f92563e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92562d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f92563e;
            this.f92564f.subscribe(Reflection.m123839c(C30627g.class), interfaceC84103o0, this.f92565g, this.f92566h, this.f92567i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentMultiListingAdComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.multiListing.home.SponsoredContentMultiListingAdComponentKt$SponsoredContentMultiListingAdContainer$2$1", m123675f = "SponsoredContentMultiListingAdComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: es2.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92568d;

        /* renamed from: e */
        public final /* synthetic */ boolean f92569e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f92570f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f92571g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, InterfaceC35841c interfaceC35841c, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f92569e = z14;
            this.f92570f = interfaceC35841c;
            this.f92571g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f92569e, this.f92570f, this.f92571g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92568d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f92569e && C25605h.m76136f(this.f92571g)) {
                this.f92570f.invoke();
                C25605h.m76139i(this.f92571g, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76135e(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<x20.MultiListingAdQuery.Data> r42, iz2.InterfaceC35841c r43, ma.AbstractC46506w0<java.lang.String> r44, boolean r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: es2.C25605h.m76135e(uz2.d, iz2.c, ma.w0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final boolean m76136f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final Unit m76137g(Function1 function1, AbstractC37958f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m76138h(AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, AbstractC46506w0 abstractC46506w0, boolean z14, Function1 function1, Function1 function12, Function1 function13, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76135e(abstractC76863d, interfaceC35841c, abstractC46506w0, z14, function1, function12, function13, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m76139i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m76140j(InterfaceC53449i1 interfaceC53449i1, C30627g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m76139i(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m76141k(Set set, Function1 function1, boolean z14, String str, List list, AbstractC76863d abstractC76863d, InterfaceC74590v interfaceC74590v, AbstractC46506w0 abstractC46506w0, Function1 function12, Function1 function13, AbstractC7318s interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (!(interaction instanceof AbstractC7318s.l)) {
            m76145o(interaction, z14, str, list, abstractC76863d, interfaceC74590v, (String) abstractC46506w0.m146515a(), function12, function1);
        } else if (set.add(Integer.valueOf(((AbstractC7318s.l) interaction).getIndex()))) {
            function1.invoke(interaction);
        }
        m76146p(interaction, function13, str, list);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m76144n(AbstractC7318s abstractC7318s, InterfaceC74590v interfaceC74590v, String str) {
        if (abstractC7318s instanceof AbstractC7318s.j) {
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics = ((AbstractC7318s.j) abstractC7318s).getData().getDiscoveryUILinkAction().getAnalytics().getDiscoveryClientSideAnalytics();
            String referrerId = discoveryClientSideAnalytics.getReferrerId();
            String linkName = discoveryClientSideAnalytics.getLinkName();
            String rawValue = vr0.f205000g.getRawValue();
            if (str == null) {
                str = "";
            }
            interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C41076s.m123584f(TuplesKt.m122991a(CarConstants.KEY_PAGE_IDENTIFIER, str)));
            return;
        }
        if (abstractC7318s instanceof AbstractC7318s.m) {
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics2 = ((AbstractC7318s.m) abstractC7318s).getData().getAnalytics().getDiscoveryClientSideAnalytics();
            String referrerId2 = discoveryClientSideAnalytics2.getReferrerId();
            String linkName2 = discoveryClientSideAnalytics2.getLinkName();
            String rawValue2 = vr0.f205000g.getRawValue();
            if (str == null) {
                str = "";
            }
            interfaceC74590v.trackEvent(referrerId2, linkName2, rawValue2, C41076s.m123584f(TuplesKt.m122991a(CarConstants.KEY_PAGE_IDENTIFIER, str)));
        }
    }

    /* renamed from: o */
    public static final void m76145o(AbstractC7318s abstractC7318s, boolean z14, String str, List<String> list, AbstractC76863d<MultiListingAdQuery.Data> abstractC76863d, InterfaceC74590v interfaceC74590v, String str2, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC7318s, Unit> function12) {
        HttpURI httpURI;
        boolean z15 = abstractC7318s instanceof AbstractC7318s.j;
        boolean z16 = abstractC7318s instanceof AbstractC7318s.m;
        if ((!z15 && !z16) || !z14) {
            function12.invoke(abstractC7318s);
            return;
        }
        String value = null;
        if (z15) {
            HttpURI httpURI2 = ((AbstractC7318s.j) abstractC7318s).getData().getDiscoveryUILinkAction().getResource().getUri().getHttpURI();
            if (httpURI2 != null) {
                value = httpURI2.getValue();
            }
        } else if (z16 && (httpURI = ((AbstractC7318s.m) abstractC7318s).getData().getResource().getUri().getHttpURI()) != null) {
            value = httpURI.getValue();
        }
        SponsoredContentAdData sponsoredContentAdData = new SponsoredContentAdData(null, null, str == null ? "" : str, list, C37955c.m113770a(abstractC76863d.mo240753b()), value, EnumC62979e.f251232f, 3, null);
        m76144n(abstractC7318s, interfaceC74590v, str2);
        function1.invoke(new AbstractC37959g.OnClick(sponsoredContentAdData));
    }

    /* renamed from: p */
    public static final void m76146p(@NotNull AbstractC7318s interaction, @NotNull Function1<? super AbstractC37958f, Unit> sponsoredContentAction, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(sponsoredContentAction, "sponsoredContentAction");
        if ((interaction instanceof AbstractC7318s.m) || (interaction instanceof AbstractC7318s.j)) {
            if (str != null) {
                sponsoredContentAction.invoke(new AbstractC37958f.GamBeaconCallback(C41062e.m123518e(str)));
            }
            if (list != null) {
                sponsoredContentAction.invoke(new AbstractC37958f.GamBeaconCallback(list));
            }
        }
    }
}
