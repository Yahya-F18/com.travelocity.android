package rl2;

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
import p182dl.ProductAmenitiesQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_ProductAmenities.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¡\u0001\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lrl2/l;", "productAmenitiesViewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lrl2/d;", "productAmenitiesInteraction", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lrl2/l;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rl2.p */
/* loaded from: classes2.dex */
public final class C65706p {

    /* compiled from: QueryComponents_ProductAmenities.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.amenities.QueryComponents_ProductAmenitiesKt$ProductAmenities$1$1", m123675f = "QueryComponents_ProductAmenities.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rl2.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f263674d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductAmenitiesQuery.Data> f263675e;

        /* renamed from: f */
        public final /* synthetic */ ProductAmenitiesQuery f263676f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f263677g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f263678h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f263679i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductAmenitiesQuery.Data> interfaceC0087n, ProductAmenitiesQuery productAmenitiesQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f263675e = interfaceC0087n;
            this.f263676f = productAmenitiesQuery;
            this.f263677g = enumC81214a;
            this.f263678h = enumC76865f;
            this.f263679i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f263675e, this.f263676f, this.f263677g, this.f263678h, this.f263679i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f263674d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f263675e.mo242w(this.f263676f, this.f263677g, this.f263678h, false, this.f263679i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductAmenities.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl2.p$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductAmenitiesQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f263680d;

        /* renamed from: e */
        public final /* synthetic */ String f263681e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductAmenitiesQuery.Data>> f263682f;

        /* renamed from: g */
        public final /* synthetic */ C65702l f263683g;

        /* renamed from: h */
        public final /* synthetic */ ProductIdentifierInput f263684h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC65694d, Unit> f263685i;

        /* compiled from: QueryComponents_ProductAmenities.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rl2.p$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductAmenitiesQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ProductAmenitiesQuery.Data> f263686d;

            /* renamed from: e */
            public final /* synthetic */ C65702l f263687e;

            /* renamed from: f */
            public final /* synthetic */ ProductIdentifierInput f263688f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC65694d, Unit> f263689g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<ProductAmenitiesQuery.Data> abstractC76863d, C65702l c65702l, ProductIdentifierInput productIdentifierInput, Function1<? super AbstractC65694d, Unit> function1) {
                this.f263686d = abstractC76863d;
                this.f263687e = c65702l;
                this.f263688f = productIdentifierInput;
                this.f263689g = function1;
            }

            /* renamed from: a */
            public final void m205912a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductAmenitiesQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-130189635, i14, -1, "com.eg.shareduicomponents.product.amenities.ProductAmenities.<anonymous>.<anonymous> (QueryComponents_ProductAmenities.kt:117)");
                }
                C65701k.m205893h(this.f263686d, this.f263687e, modifier, this.f263688f, this.f263689g, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 6) & 896), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductAmenitiesQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m205912a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductAmenitiesQuery.Data>> interfaceC53426d3, C65702l c65702l, ProductIdentifierInput productIdentifierInput, Function1<? super AbstractC65694d, Unit> function1) {
            this.f263680d = modifier;
            this.f263681e = str;
            this.f263682f = interfaceC53426d3;
            this.f263683g = c65702l;
            this.f263684h = productIdentifierInput;
            this.f263685i = function1;
        }

        /* renamed from: a */
        public final void m205911a(AbstractC76863d<ProductAmenitiesQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1924103377, i14, -1, "com.eg.shareduicomponents.product.amenities.ProductAmenities.<anonymous> (QueryComponents_ProductAmenities.kt:116)");
            }
            C33413b.m99013b(this.f263680d, true, this.f263681e, null, this.f263682f, C76975c.m241308e(-130189635, true, new a(result, this.f263683g, this.f263684h, this.f263685i), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductAmenitiesQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m205911a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductAmenities.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl2.p$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductAmenitiesQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductAmenitiesQuery.Data> f263690d;

        /* renamed from: e */
        public final /* synthetic */ C65702l f263691e;

        /* renamed from: f */
        public final /* synthetic */ ProductIdentifierInput f263692f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC65694d, Unit> f263693g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<ProductAmenitiesQuery.Data> abstractC76863d, C65702l c65702l, ProductIdentifierInput productIdentifierInput, Function1<? super AbstractC65694d, Unit> function1) {
            this.f263690d = abstractC76863d;
            this.f263691e = c65702l;
            this.f263692f = productIdentifierInput;
            this.f263693g = function1;
        }

        /* renamed from: a */
        public final void m205913a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductAmenitiesQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-573617807, i14, -1, "com.eg.shareduicomponents.product.amenities.ProductAmenities.<anonymous> (QueryComponents_ProductAmenities.kt:124)");
            }
            C65701k.m205893h(this.f263690d, this.f263691e, modifier, this.f263692f, this.f263693g, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 6) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductAmenitiesQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m205913a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205909b(md0.ContextInput r35, @org.jetbrains.annotations.NotNull md0.ProductIdentifierInput r36, wz2.EnumC81214a r37, uz2.EnumC76865f r38, vz2.AbstractC78634e r39, boolean r40, ah1.ChoreographyConfig r41, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, java.lang.String r43, java.lang.String r44, @org.jetbrains.annotations.NotNull rl2.C65702l r45, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rl2.AbstractC65694d, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl2.C65706p.m205909b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, rl2.l, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m205910c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, C65702l c65702l, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m205909b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, c65702l, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
