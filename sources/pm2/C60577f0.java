package pm2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import tt.ProductHighlightsQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import yn2.C85782f;

/* compiled from: QueryComponents_ProductHighlights.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "isTabletMode", "Lyn2/f;", "highlightsViewModel", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLyn2/f;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pm2.f0 */
/* loaded from: classes2.dex */
public final class C60577f0 {

    /* compiled from: QueryComponents_ProductHighlights.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.highlights.QueryComponents_ProductHighlightsKt$ProductHighlights$1$1", m123675f = "QueryComponents_ProductHighlights.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pm2.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f240816d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductHighlightsQuery.Data> f240817e;

        /* renamed from: f */
        public final /* synthetic */ ProductHighlightsQuery f240818f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f240819g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f240820h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f240821i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductHighlightsQuery.Data> interfaceC0087n, ProductHighlightsQuery c74127a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f240817e = interfaceC0087n;
            this.f240818f = c74127a;
            this.f240819g = enumC81214a;
            this.f240820h = enumC76865f;
            this.f240821i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f240817e, this.f240818f, this.f240819g, this.f240820h, this.f240821i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f240816d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f240817e.mo242w(this.f240818f, this.f240819g, this.f240820h, false, this.f240821i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductHighlights.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pm2.f0$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductHighlightsQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f240822d;

        /* renamed from: e */
        public final /* synthetic */ String f240823e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> f240824f;

        /* renamed from: g */
        public final /* synthetic */ boolean f240825g;

        /* renamed from: h */
        public final /* synthetic */ C85782f f240826h;

        /* compiled from: QueryComponents_ProductHighlights.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pm2.f0$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHighlightsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ProductHighlightsQuery.Data> f240827d;

            /* renamed from: e */
            public final /* synthetic */ boolean f240828e;

            /* renamed from: f */
            public final /* synthetic */ C85782f f240829f;

            public a(AbstractC76863d<ProductHighlightsQuery.Data> abstractC76863d, boolean z14, C85782f c85782f) {
                this.f240827d = abstractC76863d;
                this.f240828e = z14;
                this.f240829f = c85782f;
            }

            /* renamed from: a */
            public final void m189172a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductHighlightsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-58674324, i14, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlights.<anonymous>.<anonymous> (QueryComponents_ProductHighlights.kt:117)");
                }
                C60573d0.m189163d(this.f240827d, modifier, this.f240828e, this.f240829f, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHighlightsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m189172a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d3, boolean z14, C85782f c85782f) {
            this.f240822d = modifier;
            this.f240823e = str;
            this.f240824f = interfaceC53426d3;
            this.f240825g = z14;
            this.f240826h = c85782f;
        }

        /* renamed from: a */
        public final void m189171a(AbstractC76863d<ProductHighlightsQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1568045952, i14, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlights.<anonymous> (QueryComponents_ProductHighlights.kt:116)");
            }
            C33413b.m99013b(this.f240822d, true, this.f240823e, null, this.f240824f, C76975c.m241308e(-58674324, true, new a(result, this.f240825g, this.f240826h), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductHighlightsQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m189171a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductHighlights.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pm2.f0$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHighlightsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductHighlightsQuery.Data> f240830d;

        /* renamed from: e */
        public final /* synthetic */ boolean f240831e;

        /* renamed from: f */
        public final /* synthetic */ C85782f f240832f;

        public c(AbstractC76863d<ProductHighlightsQuery.Data> abstractC76863d, boolean z14, C85782f c85782f) {
            this.f240830d = abstractC76863d;
            this.f240831e = z14;
            this.f240832f = c85782f;
        }

        /* renamed from: a */
        public final void m189173a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductHighlightsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-991385312, i14, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlights.<anonymous> (QueryComponents_ProductHighlights.kt:124)");
            }
            C60573d0.m189163d(this.f240830d, modifier, this.f240831e, this.f240832f, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHighlightsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m189173a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0127  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189169b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r35, wz2.EnumC81214a r36, uz2.EnumC76865f r37, vz2.AbstractC78634e r38, boolean r39, ah1.ChoreographyConfig r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, java.lang.String r42, java.lang.String r43, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r44, final boolean r45, @org.jetbrains.annotations.NotNull final yn2.C85782f r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.C60577f0.m189169b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, boolean, yn2.f, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m189170c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, Modifier modifier, boolean z15, C85782f c85782f, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m189169b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, modifier, z15, c85782f, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
