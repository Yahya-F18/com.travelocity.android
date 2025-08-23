package hs2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import du3.C23268a;
import gs2.C30627g;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import iz2.InterfaceC35841c;
import java.util.List;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import js2.C37955c;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import pr2.EnumC60905a;
import qr2.EnumC62979e;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vr2.SponsoredContentAdData;
import xv3.InterfaceC84103o0;
import z20.SponsoredContentImageGallery;

/* compiled from: SponsoredContentImageGalleryContainer.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ao\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aY\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010 \u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0000¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lx20/g$b;", "result", "Liz2/c;", "forceRefresh", "", "inLazyLoadWindow", "Lpr2/a;", "layout", "Lkotlin/Function1;", "Ljs2/g;", "", "onClickAction", "Ljs2/f;", "onImpressionAction", "", "pageName", "k", "(Luz2/d;Liz2/c;ZLpr2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "state", "r", "(Luz2/d;Ljava/lang/String;Lpr2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetry", "additionalDataMessage", "A", "(Ltz2/u;Ljava/lang/String;Ljava/lang/String;)V", "Ltz2/v;", "tracking", "Lke/l;", "clientSideAnalytics", ProductTemplateFailureEventKeys.EVENT_TYPE, "B", "(Ltz2/v;Lke/l;Ljava/lang/String;)V", "shouldRefresh", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs2.n */
/* loaded from: classes2.dex */
public final class C32955n {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: hs2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124245d;

        /* renamed from: e */
        public /* synthetic */ Object f124246e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f124247f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f124248g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f124249h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f124250i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f124247f = interfaceC77835d;
            this.f124248g = coroutineContext;
            this.f124249h = function1;
            this.f124250i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f124247f, this.f124248g, this.f124249h, this.f124250i, continuation);
            aVar.f124246e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f124245d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f124246e;
            this.f124247f.subscribe(Reflection.m123839c(C30627g.class), interfaceC84103o0, this.f124248g, this.f124249h, this.f124250i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentImageGalleryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryContainerKt$SponsoredContentImageGalleryContainer$7$1", m123675f = "SponsoredContentImageGalleryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hs2.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124251d;

        /* renamed from: e */
        public final /* synthetic */ boolean f124252e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f124253f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f124254g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, InterfaceC35841c interfaceC35841c, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f124252e = z14;
            this.f124253f = interfaceC35841c;
            this.f124254g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f124252e, this.f124253f, this.f124254g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f124251d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f124252e && C32955n.m97798l(this.f124254g)) {
                this.f124253f.invoke();
                C32955n.m97799m(this.f124254g, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentImageGalleryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryContainerKt$SponsoredContentImageGalleryContent$4$1", m123675f = "SponsoredContentImageGalleryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hs2.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124255d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f124256e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f124257f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC37958f, Unit> function1, List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f124256e = function1;
            this.f124257f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f124256e, this.f124257f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f124255d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f124256e.invoke(new AbstractC37958f.GamBeaconCallback(this.f124257f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m97785A(@NotNull InterfaceC74589u telemetry, @NotNull String pageName, @NotNull String additionalDataMessage) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(additionalDataMessage, "additionalDataMessage");
        C74588t.m234663a(telemetry, new AbstractC74587s.Error("SponsoredContentImageGalleryContainer", "No partner image gallery found", C41077t.m123594n(TuplesKt.m122991a("QueryReturn", additionalDataMessage), TuplesKt.m122991a("Page", pageName))));
    }

    /* renamed from: B */
    public static final void m97786B(@NotNull InterfaceC74590v tracking, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC74590v.a.m234672f(tracking, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), eventType, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97797k(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<x20.SponsoredContentImageGalleryQuery.Data> r21, iz2.InterfaceC35841c r22, boolean r23, pr2.EnumC60905a r24, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hs2.C32955n.m97797k(uz2.d, iz2.c, boolean, pr2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final boolean m97798l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m97799m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m97800n(InterfaceC53449i1 interfaceC53449i1, C30627g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m97799m(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m97801o(AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, boolean z14, EnumC60905a enumC60905a, Function1 function1, Function1 function12, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97797k(abstractC76863d, interfaceC35841c, z14, enumC60905a, function1, function12, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m97802p(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m97803q(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97804r(@org.jetbrains.annotations.NotNull uz2.AbstractC76863d<x20.SponsoredContentImageGalleryQuery.Data> r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final pr2.EnumC60905a r25, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hs2.C32955n.m97804r(uz2.d, java.lang.String, pr2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m97805s(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m97806t(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m97807u(AbstractC76863d abstractC76863d, String str, EnumC60905a enumC60905a, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97804r(abstractC76863d, str, enumC60905a, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m97808v(SponsoredContentImageGallery sponsoredContentImageGallery, boolean z14, AbstractC76863d abstractC76863d, Function1 function1, Function1 function12, InterfaceC74590v interfaceC74590v) {
        List<String> listM123527n;
        AbstractC37959g linkActionInteraction;
        ClientSideAnalytics clientSideAnalytics;
        SponsoredContentImageGallery.Analytics analytics;
        SponsoredContentImageGallery.Resource resource;
        Uri uri;
        SponsoredContentImageGallery.Link link = sponsoredContentImageGallery.getLink();
        String value = (link == null || (resource = link.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        if (value == null) {
            value = "";
        }
        String str = value;
        SponsoredContentImageGallery.Link link2 = sponsoredContentImageGallery.getLink();
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics = (link2 == null || (analytics = link2.getAnalytics()) == null) ? null : analytics.getClientSideIncludeURLsAnalytics();
        if (clientSideIncludeURLsAnalytics == null || (listM123527n = clientSideIncludeURLsAnalytics.m120889b()) == null) {
            listM123527n = C41063f.m123527n();
        }
        if (z14) {
            String strI1 = StringsKt.m130330i1(str, "adurl=", null, 2, null);
            List<String> listV0 = CollectionsKt.m123319V0(C41062e.m123518e(str), listM123527n);
            linkActionInteraction = new AbstractC37959g.OnClick(new SponsoredContentAdData(null, sponsoredContentImageGallery.getHeading(), str, listV0, C37955c.m113770a(((AbstractC76863d.Success) abstractC76863d).mo240753b()), strI1, EnumC62979e.f251233g, 1, null));
            listM123527n = listV0;
        } else {
            linkActionInteraction = new AbstractC37959g.LinkActionInteraction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null));
        }
        function1.invoke(linkActionInteraction);
        function12.invoke(new AbstractC37958f.GamBeaconCallback(listM123527n));
        if (clientSideIncludeURLsAnalytics != null && (clientSideAnalytics = clientSideIncludeURLsAnalytics.getClientSideAnalytics()) != null) {
            m97786B(interfaceC74590v, clientSideAnalytics, vr0.f205000g.getRawValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m97809w(SponsoredContentImageGallery sponsoredContentImageGallery, InterfaceC74590v interfaceC74590v, Function1 function1) {
        String viewabilityBeacon;
        ClientSideAnalytics clientSideAnalytics;
        SponsoredContentImageGallery.ImpressionAnalytics impressionAnalytics = sponsoredContentImageGallery.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideAnalytics = impressionAnalytics.getClientSideAnalytics()) != null) {
            m97786B(interfaceC74590v, clientSideAnalytics, vr0.f205001h.getRawValue());
        }
        SponsoredContentImageGallery.Beacons beacons = sponsoredContentImageGallery.getBeacons();
        if (beacons != null && (viewabilityBeacon = beacons.getViewabilityBeacon()) != null) {
            function1.invoke(new AbstractC37958f.BeaconCallback(viewabilityBeacon));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m97810x(AbstractC76863d abstractC76863d, String str, EnumC60905a enumC60905a, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97804r(abstractC76863d, str, enumC60905a, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
