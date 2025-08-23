package fm2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import du3.C23268a;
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
import yn2.C85777a;

/* compiled from: QueryComponents_ProductCarousel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a£\u0001\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "productId", "Lyn2/a;", "productCarouselViewModel", "Law3/s0;", "Lfm2/d;", "carouselConfigState", "b", "(Lmd0/u40;Lmd0/jx2;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lyn2/a;Law3/s0;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fm2.w1 */
/* loaded from: classes2.dex */
public final class C27616w1 {

    /* compiled from: QueryComponents_ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.QueryComponents_ProductCarouselKt$ProductCarousel$1$1", m123675f = "QueryComponents_ProductCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fm2.w1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101749d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductGalleryQuery.Data> f101750e;

        /* renamed from: f */
        public final /* synthetic */ ProductGalleryQuery f101751f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f101752g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f101753h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f101754i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, ProductGalleryQuery c45133a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101750e = interfaceC0087n;
            this.f101751f = c45133a;
            this.f101752g = enumC81214a;
            this.f101753h = enumC76865f;
            this.f101754i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101750e, this.f101751f, this.f101752g, this.f101753h, this.f101754i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101749d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f101750e.mo242w(this.f101751f, this.f101752g, this.f101753h, false, this.f101754i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.w1$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductGalleryQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f101755d;

        /* renamed from: e */
        public final /* synthetic */ String f101756e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductGalleryQuery.Data>> f101757f;

        /* renamed from: g */
        public final /* synthetic */ String f101758g;

        /* renamed from: h */
        public final /* synthetic */ ProductIdentifierInput f101759h;

        /* renamed from: i */
        public final /* synthetic */ C85777a f101760i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC5625s0<ProductCarouselConfigState> f101761j;

        /* renamed from: k */
        public final /* synthetic */ d f101762k;

        /* compiled from: QueryComponents_ProductCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fm2.w1$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f101763d;

            /* renamed from: e */
            public final /* synthetic */ ProductIdentifierInput f101764e;

            /* renamed from: f */
            public final /* synthetic */ C85777a f101765f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC5625s0<ProductCarouselConfigState> f101766g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC76863d<ProductGalleryQuery.Data> f101767h;

            /* renamed from: i */
            public final /* synthetic */ d f101768i;

            public a(String str, ProductIdentifierInput productIdentifierInput, C85777a c85777a, InterfaceC5625s0<ProductCarouselConfigState> interfaceC5625s0, AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, d dVar) {
                this.f101763d = str;
                this.f101764e = productIdentifierInput;
                this.f101765f = c85777a;
                this.f101766g = interfaceC5625s0;
                this.f101767h = abstractC76863d;
                this.f101768i = dVar;
            }

            /* renamed from: a */
            public final void m82123a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                if ((i14 & 6) == 0) {
                    i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
                } else {
                    i15 = i14;
                }
                if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1358827526, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarousel.<anonymous>.<anonymous> (QueryComponents_ProductCarousel.kt:133)");
                }
                C27606t0.m82009c0(modifier, this.f101763d, this.f101764e, this.f101765f, this.f101766g, this.f101767h, this.f101768i, interfaceC3048a, (AbstractC76863d.f311893d << 15) | (i15 & 14), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m82123a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> interfaceC53426d3, String str2, ProductIdentifierInput productIdentifierInput, C85777a c85777a, InterfaceC5625s0<ProductCarouselConfigState> interfaceC5625s0, d dVar) {
            this.f101755d = modifier;
            this.f101756e = str;
            this.f101757f = interfaceC53426d3;
            this.f101758g = str2;
            this.f101759h = productIdentifierInput;
            this.f101760i = c85777a;
            this.f101761j = interfaceC5625s0;
            this.f101762k = dVar;
        }

        /* renamed from: a */
        public final void m82122a(AbstractC76863d<ProductGalleryQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-15911566, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarousel.<anonymous> (QueryComponents_ProductCarousel.kt:132)");
            }
            C33413b.m99013b(this.f101755d, true, this.f101756e, null, this.f101757f, C76975c.m241308e(1358827526, true, new a(this.f101758g, this.f101759h, this.f101760i, this.f101761j, result, this.f101762k), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductGalleryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m82122a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.w1$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f101769d;

        /* renamed from: e */
        public final /* synthetic */ ProductIdentifierInput f101770e;

        /* renamed from: f */
        public final /* synthetic */ C85777a f101771f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5625s0<ProductCarouselConfigState> f101772g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC76863d<ProductGalleryQuery.Data> f101773h;

        /* renamed from: i */
        public final /* synthetic */ d f101774i;

        public c(String str, ProductIdentifierInput productIdentifierInput, C85777a c85777a, InterfaceC5625s0<ProductCarouselConfigState> interfaceC5625s0, AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, d dVar) {
            this.f101769d = str;
            this.f101770e = productIdentifierInput;
            this.f101771f = c85777a;
            this.f101772g = interfaceC5625s0;
            this.f101773h = abstractC76863d;
            this.f101774i = dVar;
        }

        /* renamed from: a */
        public final void m82124a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ProductGalleryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(425542866, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarousel.<anonymous> (QueryComponents_ProductCarousel.kt:140)");
            }
            C27606t0.m82009c0(modifier, this.f101769d, this.f101770e, this.f101771f, this.f101772g, this.f101773h, this.f101774i, interfaceC3048a, (AbstractC76863d.f311893d << 15) | (i15 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ProductGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m82124a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"fm2/w1$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.w1$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<ProductGalleryQuery.Data> f101775a;

        /* renamed from: b */
        public final /* synthetic */ ProductGalleryQuery f101776b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f101777c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f101778d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f101779e;

        public d(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, ProductGalleryQuery c45133a, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f101775a = interfaceC0087n;
            this.f101776b = c45133a;
            this.f101777c = enumC81214a;
            this.f101778d = viewMetadata;
            this.f101779e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f101775a.mo242w(this.f101776b, this.f101777c, fetchStrategy, true, this.f101778d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f101775a.mo242w(this.f101776b, this.f101777c, this.f101779e, true, this.f101778d);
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
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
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
    public static final void m82120b(md0.ContextInput r36, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r37, wz2.EnumC81214a r38, uz2.EnumC76865f r39, vz2.AbstractC78634e r40, boolean r41, ah1.ChoreographyConfig r42, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final yn2.C85777a r48, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<fm2.ProductCarouselConfigState> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27616w1.m82120b(md0.u40, md0.jx2, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, yn2.a, aw3.s0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m82121c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, Modifier modifier, String str3, C85777a c85777a, InterfaceC5625s0 interfaceC5625s0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m82120b(contextInput, productIdentifierInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, modifier, str3, c85777a, interfaceC5625s0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
