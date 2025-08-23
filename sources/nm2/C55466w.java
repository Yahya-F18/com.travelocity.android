package nm2;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import om2.AbstractC57956a;
import p188dt.ProductHeadlineQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_ProductHeadline.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0001\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lom2/a;", "headlineAction", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nm2.w */
/* loaded from: classes2.dex */
public final class C55466w {

    /* compiled from: QueryComponents_ProductHeadline.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.headline.QueryComponents_ProductHeadlineKt$ProductHeadline$1$1", m123675f = "QueryComponents_ProductHeadline.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nm2.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f219631d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductHeadlineQuery.Data> f219632e;

        /* renamed from: f */
        public final /* synthetic */ ProductHeadlineQuery f219633f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f219634g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f219635h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f219636i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductHeadlineQuery.Data> interfaceC0087n, ProductHeadlineQuery productHeadlineQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f219632e = interfaceC0087n;
            this.f219633f = productHeadlineQuery;
            this.f219634g = enumC81214a;
            this.f219635h = enumC76865f;
            this.f219636i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f219632e, this.f219633f, this.f219634g, this.f219635h, this.f219636i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f219631d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f219632e.mo242w(this.f219633f, this.f219634g, this.f219635h, false, this.f219636i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductHeadline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nm2.w$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductHeadlineQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f219637d;

        /* renamed from: e */
        public final /* synthetic */ String f219638e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductHeadlineQuery.Data>> f219639f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC57956a, Unit> f219640g;

        /* compiled from: QueryComponents_ProductHeadline.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nm2.w$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHeadlineQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ProductHeadlineQuery.Data> f219641d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC57956a, Unit> f219642e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<ProductHeadlineQuery.Data> abstractC76863d, Function1<? super AbstractC57956a, Unit> function1) {
                this.f219641d = abstractC76863d;
                this.f219642e = function1;
            }

            /* renamed from: a */
            public final void m172725a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductHeadlineQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(846443788, i14, -1, "com.eg.shareduicomponents.product.headline.ProductHeadline.<anonymous>.<anonymous> (QueryComponents_ProductHeadline.kt:117)");
                }
                C55440e.m172642c(this.f219641d, modifier, this.f219642e, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHeadlineQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m172725a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductHeadlineQuery.Data>> interfaceC53426d3, Function1<? super AbstractC57956a, Unit> function1) {
            this.f219637d = modifier;
            this.f219638e = str;
            this.f219639f = interfaceC53426d3;
            this.f219640g = function1;
        }

        /* renamed from: a */
        public final void m172724a(AbstractC76863d<ProductHeadlineQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(650491512, i14, -1, "com.eg.shareduicomponents.product.headline.ProductHeadline.<anonymous> (QueryComponents_ProductHeadline.kt:116)");
            }
            C33413b.m99013b(this.f219637d, true, this.f219638e, null, this.f219639f, C76975c.m241308e(846443788, true, new a(result, this.f219640g), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductHeadlineQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m172724a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductHeadline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nm2.w$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHeadlineQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductHeadlineQuery.Data> f219643d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC57956a, Unit> f219644e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<ProductHeadlineQuery.Data> abstractC76863d, Function1<? super AbstractC57956a, Unit> function1) {
            this.f219643d = abstractC76863d;
            this.f219644e = function1;
        }

        /* renamed from: a */
        public final void m172726a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductHeadlineQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1629444648, i14, -1, "com.eg.shareduicomponents.product.headline.ProductHeadline.<anonymous> (QueryComponents_ProductHeadline.kt:124)");
            }
            C55440e.m172642c(this.f219643d, modifier, this.f219644e, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductHeadlineQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m172726a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172722b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r35, wz2.EnumC81214a r36, uz2.EnumC76865f r37, vz2.AbstractC78634e r38, boolean r39, ah1.ChoreographyConfig r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, java.lang.String r42, java.lang.String r43, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super om2.AbstractC57956a, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nm2.C55466w.m172722b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m172723c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m172722b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
