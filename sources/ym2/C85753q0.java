package ym2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import d00.ProductRatingSummaryQuery;
import du3.C23268a;
import hz2.C33413b;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_ProductRatingSummary.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "reviewsDetailedContent", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ym2.q0 */
/* loaded from: classes2.dex */
public final class C85753q0 {

    /* compiled from: QueryComponents_ProductRatingSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.rating.QueryComponents_ProductRatingSummaryKt$ProductRatingSummary$1$1", m123675f = "QueryComponents_ProductRatingSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ym2.q0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f353702d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductRatingSummaryQuery.Data> f353703e;

        /* renamed from: f */
        public final /* synthetic */ ProductRatingSummaryQuery f353704f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f353705g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f353706h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f353707i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductRatingSummaryQuery.Data> interfaceC0087n, ProductRatingSummaryQuery productRatingSummaryQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f353703e = interfaceC0087n;
            this.f353704f = productRatingSummaryQuery;
            this.f353705g = enumC81214a;
            this.f353706h = enumC76865f;
            this.f353707i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f353703e, this.f353704f, this.f353705g, this.f353706h, this.f353707i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f353702d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f353703e.mo242w(this.f353704f, this.f353705g, this.f353706h, false, this.f353707i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductRatingSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ym2.q0$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductRatingSummaryQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f353708d;

        /* renamed from: e */
        public final /* synthetic */ String f353709e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> f353710f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f353711g;

        /* compiled from: QueryComponents_ProductRatingSummary.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ym2.q0$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductRatingSummaryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ProductRatingSummaryQuery.Data> f353712d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f353713e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<ProductRatingSummaryQuery.Data> abstractC76863d, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f353712d = abstractC76863d;
                this.f353713e = function2;
            }

            /* renamed from: a */
            public final void m269306a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductRatingSummaryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
                }
                if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1250994491, i14, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummary.<anonymous>.<anonymous> (QueryComponents_ProductRatingSummary.kt:116)");
                }
                C85725c0.m269197C(modifier, this.f353712d, this.f353713e, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 3), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductRatingSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m269306a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f353708d = modifier;
            this.f353709e = str;
            this.f353710f = interfaceC53426d3;
            this.f353711g = function2;
        }

        /* renamed from: a */
        public final void m269305a(AbstractC76863d<ProductRatingSummaryQuery.Data> productRatingSummaryResult, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(productRatingSummaryResult, "productRatingSummaryResult");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(productRatingSummaryResult) : interfaceC3048a.mo12203Q(productRatingSummaryResult) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1736725809, i14, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummary.<anonymous> (QueryComponents_ProductRatingSummary.kt:115)");
            }
            C33413b.m99013b(this.f353708d, true, this.f353709e, null, this.f353710f, C76975c.m241308e(-1250994491, true, new a(productRatingSummaryResult, this.f353711g), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductRatingSummaryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m269305a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductRatingSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ym2.q0$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductRatingSummaryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductRatingSummaryQuery.Data> f353714d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f353715e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<ProductRatingSummaryQuery.Data> abstractC76863d, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f353714d = abstractC76863d;
            this.f353715e = function2;
        }

        /* renamed from: a */
        public final void m269307a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductRatingSummaryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-28955503, i14, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummary.<anonymous> (QueryComponents_ProductRatingSummary.kt:123)");
            }
            C85725c0.m269197C(modifier, this.f353714d, this.f353715e, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductRatingSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m269307a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269303b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r35, wz2.EnumC81214a r36, uz2.EnumC76865f r37, vz2.AbstractC78634e r38, boolean r39, ah1.ChoreographyConfig r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, java.lang.String r42, java.lang.String r43, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r44, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.C85753q0.m269303b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m269304c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, Modifier modifier, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m269303b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
