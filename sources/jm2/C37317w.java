package jm2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import fm2.AbstractC27554c;
import gm2.ProductGalleryFullSheetData;
import hz2.C33413b;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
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
import ls.ProductGalleryQuery;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¯\u0001\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lgm2/n;", "productGalleryFullSheetData", "Landroidx/compose/ui/Modifier;", "modifier", "Lfm2/c;", "actionHandler", "Lkotlin/Function0;", "onDismiss", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lgm2/n;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jm2.w */
/* loaded from: classes2.dex */
public final class C37317w {

    /* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.fullsheet.QueryComponents_ProductGalleryFullSheetKt$ProductGalleryFullSheet$1$1", m123675f = "QueryComponents_ProductGalleryFullSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jm2.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f143299d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductGalleryQuery.Data> f143300e;

        /* renamed from: f */
        public final /* synthetic */ ProductGalleryQuery f143301f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f143302g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f143303h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f143304i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, ProductGalleryQuery productGalleryQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f143300e = interfaceC0087n;
            this.f143301f = productGalleryQuery;
            this.f143302g = enumC81214a;
            this.f143303h = enumC76865f;
            this.f143304i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f143300e, this.f143301f, this.f143302g, this.f143303h, this.f143304i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f143299d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f143300e.mo242w(this.f143301f, this.f143302g, this.f143303h, false, this.f143304i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm2.w$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductGalleryQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f143305d;

        /* renamed from: e */
        public final /* synthetic */ String f143306e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductGalleryQuery.Data>> f143307f;

        /* renamed from: g */
        public final /* synthetic */ ProductGalleryFullSheetData f143308g;

        /* renamed from: h */
        public final /* synthetic */ d f143309h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f143310i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f143311j;

        /* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jm2.w$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ProductGalleryQuery.Data> f143312d;

            /* renamed from: e */
            public final /* synthetic */ ProductGalleryFullSheetData f143313e;

            /* renamed from: f */
            public final /* synthetic */ d f143314f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC27554c, Unit> f143315g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f143316h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, ProductGalleryFullSheetData productGalleryFullSheetData, d dVar, Function1<? super AbstractC27554c, Unit> function1, Function0<Unit> function0) {
                this.f143312d = abstractC76863d;
                this.f143313e = productGalleryFullSheetData;
                this.f143314f = dVar;
                this.f143315g = function1;
                this.f143316h = function0;
            }

            /* renamed from: a */
            public final void m111548a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(1639963081, i14, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet.<anonymous>.<anonymous> (QueryComponents_ProductGalleryFullSheet.kt:134)");
                }
                C37307m.m111514f(this.f143312d, this.f143313e, this.f143314f, modifier, this.f143315g, this.f143316h, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 9) & 7168), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m111548a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> interfaceC53426d3, ProductGalleryFullSheetData productGalleryFullSheetData, d dVar, Function1<? super AbstractC27554c, Unit> function1, Function0<Unit> function0) {
            this.f143305d = modifier;
            this.f143306e = str;
            this.f143307f = interfaceC53426d3;
            this.f143308g = productGalleryFullSheetData;
            this.f143309h = dVar;
            this.f143310i = function1;
            this.f143311j = function0;
        }

        /* renamed from: a */
        public final void m111547a(AbstractC76863d<ProductGalleryQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i15 = ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-585147683, i15, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet.<anonymous> (QueryComponents_ProductGalleryFullSheet.kt:133)");
            }
            C33413b.m99013b(this.f143305d, true, this.f143306e, null, this.f143307f, C76975c.m241308e(1639963081, true, new a(result, this.f143308g, this.f143309h, this.f143310i, this.f143311j), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductGalleryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m111547a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm2.w$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductGalleryQuery.Data> f143317d;

        /* renamed from: e */
        public final /* synthetic */ ProductGalleryFullSheetData f143318e;

        /* renamed from: f */
        public final /* synthetic */ d f143319f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f143320g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f143321h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, ProductGalleryFullSheetData productGalleryFullSheetData, d dVar, Function1<? super AbstractC27554c, Unit> function1, Function0<Unit> function0) {
            this.f143317d = abstractC76863d;
            this.f143318e = productGalleryFullSheetData;
            this.f143319f = dVar;
            this.f143320g = function1;
            this.f143321h = function0;
        }

        /* renamed from: a */
        public final void m111549a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1060896899, i14, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet.<anonymous> (QueryComponents_ProductGalleryFullSheet.kt:141)");
            }
            C37307m.m111514f(this.f143317d, this.f143318e, this.f143319f, modifier, this.f143320g, this.f143321h, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 9) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m111549a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductGalleryFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"jm2/w$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm2.w$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<ProductGalleryQuery.Data> f143322a;

        /* renamed from: b */
        public final /* synthetic */ ProductGalleryQuery f143323b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f143324c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f143325d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f143326e;

        public d(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, ProductGalleryQuery productGalleryQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f143322a = interfaceC0087n;
            this.f143323b = productGalleryQuery;
            this.f143324c = enumC81214a;
            this.f143325d = viewMetadata;
            this.f143326e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f143322a.mo242w(this.f143323b, this.f143324c, fetchStrategy, true, this.f143325d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f143322a.mo242w(this.f143323b, this.f143324c, this.f143326e, true, this.f143325d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m111545b(md0.ContextInput r37, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r38, wz2.EnumC81214a r39, uz2.EnumC76865f r40, vz2.AbstractC78634e r41, boolean r42, ah1.ChoreographyConfig r43, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, java.lang.String r45, java.lang.String r46, @org.jetbrains.annotations.NotNull final gm2.ProductGalleryFullSheetData r47, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.C37317w.m111545b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, gm2.n, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m111546c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, ProductGalleryFullSheetData productGalleryFullSheetData, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m111545b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, productGalleryFullSheetData, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
