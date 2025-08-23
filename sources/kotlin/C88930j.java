package kotlin;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.destination.navigation.ScreenKt;
import du3.C23268a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.ExternalDestinationAnalyticsData;
import ly1.LoginResultHandler;
import ly1.TravelGuideToolbarHandler;
import md0.ContextInput;
import p709wm.WishlistToggleStatusQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_TravelGuideToolbarStateHolder.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÅ\u0001\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd0/u40;", "context", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lly1/f0;", "externalAnalyticsData", "Ln0/i1;", "toolbarTitle", "Lkotlin/Function0;", "callBackButtonNavigation", "Lly1/q0;", "handler", "Lly1/l0;", "onLoginFlow", "onShare", "b", "(Lmd0/u40;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lly1/f0;Ln0/i1;Lkotlin/jvm/functions/Function0;Lly1/q0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zy1.j */
/* loaded from: classes18.dex */
public final class C88930j {

    /* compiled from: QueryComponents_TravelGuideToolbarStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.toolbar.QueryComponents_TravelGuideToolbarStateHolderKt$TravelGuideToolbarStateHolder$1$1", m123675f = "QueryComponents_TravelGuideToolbarStateHolder.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zy1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367756d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<WishlistToggleStatusQuery.Data> f367757e;

        /* renamed from: f */
        public final /* synthetic */ WishlistToggleStatusQuery f367758f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f367759g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f367760h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f367761i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<WishlistToggleStatusQuery.Data> interfaceC0087n, WishlistToggleStatusQuery wishlistToggleStatusQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f367757e = interfaceC0087n;
            this.f367758f = wishlistToggleStatusQuery;
            this.f367759g = enumC81214a;
            this.f367760h = enumC76865f;
            this.f367761i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f367757e, this.f367758f, this.f367759g, this.f367760h, this.f367761i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367756d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f367757e.mo242w(this.f367758f, this.f367759g, this.f367760h, false, this.f367761i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_TravelGuideToolbarStateHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zy1.j$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends WishlistToggleStatusQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<WishlistToggleStatusQuery.Data> f367762d;

        /* renamed from: e */
        public final /* synthetic */ ExternalDestinationAnalyticsData f367763e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f367764f;

        /* renamed from: g */
        public final /* synthetic */ c f367765g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f367766h;

        /* renamed from: i */
        public final /* synthetic */ TravelGuideToolbarHandler f367767i;

        /* renamed from: j */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f367768j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f367769k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<WishlistToggleStatusQuery.Data> abstractC76863d, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1<String> interfaceC53449i1, c cVar, Function0<Unit> function0, TravelGuideToolbarHandler travelGuideToolbarHandler, Function1<? super LoginResultHandler, Unit> function1, Function0<Unit> function02) {
            this.f367762d = abstractC76863d;
            this.f367763e = externalDestinationAnalyticsData;
            this.f367764f = interfaceC53449i1;
            this.f367765g = cVar;
            this.f367766h = function0;
            this.f367767i = travelGuideToolbarHandler;
            this.f367768j = function1;
            this.f367769k = function02;
        }

        /* renamed from: a */
        public final void m279437a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<WishlistToggleStatusQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(565392572, i14, -1, "com.eg.shareduicomponents.destination.toolbar.TravelGuideToolbarStateHolder.<anonymous> (QueryComponents_TravelGuideToolbarStateHolder.kt:110)");
            }
            C88941u.m279453o(this.f367762d, this.f367763e, this.f367764f, this.f367765g, this.f367766h, this.f367767i, this.f367768j, this.f367769k, interfaceC3048a, AbstractC76863d.f311893d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends WishlistToggleStatusQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m279437a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_TravelGuideToolbarStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"zy1/j$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zy1.j$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<WishlistToggleStatusQuery.Data> f367770a;

        /* renamed from: b */
        public final /* synthetic */ WishlistToggleStatusQuery f367771b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f367772c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f367773d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f367774e;

        public c(InterfaceC0087n<WishlistToggleStatusQuery.Data> interfaceC0087n, WishlistToggleStatusQuery wishlistToggleStatusQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f367770a = interfaceC0087n;
            this.f367771b = wishlistToggleStatusQuery;
            this.f367772c = enumC81214a;
            this.f367773d = viewMetadata;
            this.f367774e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f367770a.mo242w(this.f367771b, this.f367772c, fetchStrategy, true, this.f367773d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f367770a.mo242w(this.f367771b, this.f367772c, this.f367774e, true, this.f367773d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0131  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279435b(md0.ContextInput r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, wz2.EnumC81214a r34, uz2.EnumC76865f r35, vz2.AbstractC78634e r36, boolean r37, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, java.lang.String r39, java.lang.String r40, final ly1.ExternalDestinationAnalyticsData r41, final kotlin.InterfaceC53449i1<java.lang.String> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final ly1.TravelGuideToolbarHandler r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C88930j.m279435b(md0.u40, java.lang.String, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, ly1.f0, n0.i1, kotlin.jvm.functions.Function0, ly1.q0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m279436c(ContextInput contextInput, String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1 interfaceC53449i1, Function0 function0, TravelGuideToolbarHandler travelGuideToolbarHandler, Function1 function1, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m279435b(contextInput, str, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, externalDestinationAnalyticsData, interfaceC53449i1, function0, travelGuideToolbarHandler, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
