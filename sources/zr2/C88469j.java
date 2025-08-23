package zr2;

import a30.SponsoredContentVideo;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import as2.C5361a;
import du3.C23268a;
import gs2.C30621a;
import iz2.HttpURI;
import iz2.InterfaceC35841c;
import java.util.List;
import js2.AbstractC37959g;
import js2.C37955c;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import qr2.EnumC62975a;
import qr2.EnumC62979e;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vr2.SponsoredContentAdData;
import xv3.InterfaceC84103o0;
import z20.MarqueeSponsoredContent;

/* compiled from: MarqueeContainer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u009f\u0001\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072&\b\u0002\u0010\u000f\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000e0\n2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00102\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0016\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lx20/e$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "", "isTablet", "inLazyLoadWindow", "Lkotlin/Function3;", "", "Liz2/a;", "", "", "onClickAction", "Lkotlin/Function1;", "Ljs2/g;", "onSponsoredContentInteraction", "onImpressionAction", "i", "(Luz2/d;Landroidx/compose/ui/Modifier;Liz2/c;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "shouldRefresh", "alreadySeen", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zr2.j */
/* loaded from: classes2.dex */
public final class C88469j {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zr2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f366198d;

        /* renamed from: e */
        public /* synthetic */ Object f366199e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f366200f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f366201g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f366202h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f366203i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f366200f = interfaceC77835d;
            this.f366201g = coroutineContext;
            this.f366202h = function1;
            this.f366203i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f366200f, this.f366201g, this.f366202h, this.f366203i, continuation);
            aVar.f366199e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f366198d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f366199e;
            this.f366200f.subscribe(Reflection.m123839c(C30621a.class), interfaceC84103o0, this.f366201g, this.f366202h, this.f366203i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MarqueeContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueeContainerKt$MarqueeContainer$5$1", m123675f = "MarqueeContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zr2.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f366204d;

        /* renamed from: e */
        public final /* synthetic */ boolean f366205e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f366206f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f366207g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, InterfaceC35841c interfaceC35841c, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f366205e = z14;
            this.f366206f = interfaceC35841c;
            this.f366207g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f366205e, this.f366206f, this.f366207g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f366204d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f366205e && C88469j.m278276t(this.f366207g)) {
                this.f366206f.invoke();
                C88469j.m278277u(this.f366207g, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MarqueeContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.marquee.MarqueeContainerKt$MarqueeContainer$6$1$1", m123675f = "MarqueeContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zr2.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f366208d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<String>, Unit> f366209e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f366210f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super List<String>, Unit> function1, List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f366209e = function1;
            this.f366210f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f366209e, this.f366210f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f366208d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f366209e.invoke(this.f366210f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278265i(@org.jetbrains.annotations.NotNull uz2.AbstractC76863d<x20.MarqueesSponsoredQuery.Data> r31, androidx.compose.p019ui.Modifier r32, iz2.InterfaceC35841c r33, boolean r34, boolean r35, kotlin.jvm.functions.Function3<? super java.lang.String, ? super iz2.HttpURI, ? super java.util.List<java.lang.String>, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr2.C88469j.m278265i(uz2.d, androidx.compose.ui.Modifier, iz2.c, boolean, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m278266j(String str, HttpURI httpURI, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(httpURI, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m278267k(InterfaceC53449i1 interfaceC53449i1, C30621a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m278277u(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC53449i1 m278268l() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: m */
    public static final boolean m278269m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m278270n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m278271o(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, SponsoredContentVideo sponsoredContentVideo, InterfaceC74590v interfaceC74590v, MarqueeSponsoredContent marqueeSponsoredContent, InterfaceC53449i1 interfaceC53449i1) {
        if (m278269m(interfaceC53449i1)) {
            return Unit.f159932a;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205001h));
        if (sponsoredContentVideo != null) {
            C5361a.m24998b(interfaceC74590v, "Home", marqueeSponsoredContent.getPresentedAnalytics());
        }
        m278270n(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m278272p(boolean z14, MarqueeSponsoredContent marqueeSponsoredContent, SponsoredContentVideo sponsoredContentVideo, AbstractC76863d abstractC76863d, List list, String str, Function1 function1, Function3 function3, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, EnumC62975a actionLocation) {
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        if (z14) {
            function1.invoke(new AbstractC37959g.OnClick(new SponsoredContentAdData(null, marqueeSponsoredContent.getHeading(), marqueeSponsoredContent.getLink().getResource().getUri().getValue(), list, C37955c.m113770a(((AbstractC76863d.Success) abstractC76863d).mo240753b()), str, sponsoredContentVideo != null ? EnumC62979e.f251235i : EnumC62979e.f251234h, 1, null)));
        } else {
            function3.invoke(marqueeSponsoredContent.getHeading(), new HttpURI(str), list);
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        if (sponsoredContentVideo != null) {
            C5361a.m24999c(interfaceC74590v, "Home", marqueeSponsoredContent.getSelectedAnalytics(), actionLocation);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m278273q(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC35841c interfaceC35841c, boolean z14, boolean z15, Function3 function3, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278265i(abstractC76863d, modifier, interfaceC35841c, z14, z15, function3, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m278274r(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m278275s(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m278276t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m278277u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
