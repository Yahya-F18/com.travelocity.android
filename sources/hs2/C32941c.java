package hs2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hz2.C33413b;
import iz2.InterfaceC35841c;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.SponsoredContentContextInput;
import p658v0.C76975c;
import pr2.EnumC60905a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import x20.SponsoredContentImageGalleryQuery;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÏ\u0001\u0010 \u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u00112\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u001f\u001a\u00020\u0015H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/sl3;", "sponsoredContentContext", "Lma/w0;", "Lmd0/ty2;", "shoppingCriteriaInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "inLazyLoadWindow", "Lpr2/a;", "layout", "Ljs2/g;", "onClickAction", "Ljs2/f;", "onImpressionAction", "pageName", "b", "(Lmd0/u40;Lmd0/sl3;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ZLpr2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs2.c */
/* loaded from: classes2.dex */
public final class C32941c {

    /* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.QueryComponents_SponsoredContentImageGalleryContainer_1Kt$SponsoredContentImageGalleryContainer$1$1", m123675f = "QueryComponents_SponsoredContentImageGalleryContainer_1.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hs2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124153d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SponsoredContentImageGalleryQuery.Data> f124154e;

        /* renamed from: f */
        public final /* synthetic */ SponsoredContentImageGalleryQuery f124155f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f124156g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f124157h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f124158i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SponsoredContentImageGalleryQuery.Data> interfaceC0087n, SponsoredContentImageGalleryQuery c81470g, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f124154e = interfaceC0087n;
            this.f124155f = c81470g;
            this.f124156g = enumC81214a;
            this.f124157h = enumC76865f;
            this.f124158i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f124154e, this.f124155f, this.f124156g, this.f124157h, this.f124158i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f124153d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f124154e.mo242w(this.f124155f, this.f124156g, this.f124157h, false, this.f124158i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hs2.c$b */
    public static final class b implements Function3<AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f124159d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SponsoredContentImageGalleryQuery.Data>> f124160e;

        /* renamed from: f */
        public final /* synthetic */ d f124161f;

        /* renamed from: g */
        public final /* synthetic */ boolean f124162g;

        /* renamed from: h */
        public final /* synthetic */ EnumC60905a f124163h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC37959g, Unit> f124164i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f124165j;

        /* renamed from: k */
        public final /* synthetic */ String f124166k;

        /* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hs2.c$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<SponsoredContentImageGalleryQuery.Data> f124167d;

            /* renamed from: e */
            public final /* synthetic */ d f124168e;

            /* renamed from: f */
            public final /* synthetic */ boolean f124169f;

            /* renamed from: g */
            public final /* synthetic */ EnumC60905a f124170g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC37959g, Unit> f124171h;

            /* renamed from: i */
            public final /* synthetic */ Function1<AbstractC37958f, Unit> f124172i;

            /* renamed from: j */
            public final /* synthetic */ String f124173j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<SponsoredContentImageGalleryQuery.Data> abstractC76863d, d dVar, boolean z14, EnumC60905a enumC60905a, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, String str) {
                this.f124167d = abstractC76863d;
                this.f124168e = dVar;
                this.f124169f = z14;
                this.f124170g = enumC60905a;
                this.f124171h = function1;
                this.f124172i = function12;
                this.f124173j = str;
            }

            /* renamed from: a */
            public final void m97737a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<SponsoredContentImageGalleryQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
                if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1552079664, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryContainer.<anonymous>.<anonymous> (QueryComponents_SponsoredContentImageGalleryContainer_1.kt:138)");
                }
                C32955n.m97797k(this.f124167d, this.f124168e, this.f124169f, this.f124170g, this.f124171h, this.f124172i, this.f124173j, interfaceC3048a, AbstractC76863d.f311893d, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m97737a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, InterfaceC53426d3<? extends AbstractC76863d<SponsoredContentImageGalleryQuery.Data>> interfaceC53426d3, d dVar, boolean z14, EnumC60905a enumC60905a, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, String str2) {
            this.f124159d = str;
            this.f124160e = interfaceC53426d3;
            this.f124161f = dVar;
            this.f124162g = z14;
            this.f124163h = enumC60905a;
            this.f124164i = function1;
            this.f124165j = function12;
            this.f124166k = str2;
        }

        /* renamed from: a */
        public final void m97736a(AbstractC76863d<SponsoredContentImageGalleryQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-198294204, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryContainer.<anonymous> (QueryComponents_SponsoredContentImageGalleryContainer_1.kt:137)");
            }
            C33413b.m99013b(null, true, this.f124159d, null, this.f124160e, C76975c.m241308e(1552079664, true, new a(result, this.f124161f, this.f124162g, this.f124163h, this.f124164i, this.f124165j, this.f124166k), interfaceC3048a, 54), interfaceC3048a, 196656, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m97736a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hs2.c$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<SponsoredContentImageGalleryQuery.Data> f124174d;

        /* renamed from: e */
        public final /* synthetic */ d f124175e;

        /* renamed from: f */
        public final /* synthetic */ boolean f124176f;

        /* renamed from: g */
        public final /* synthetic */ EnumC60905a f124177g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC37959g, Unit> f124178h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f124179i;

        /* renamed from: j */
        public final /* synthetic */ String f124180j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<SponsoredContentImageGalleryQuery.Data> abstractC76863d, d dVar, boolean z14, EnumC60905a enumC60905a, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, String str) {
            this.f124174d = abstractC76863d;
            this.f124175e = dVar;
            this.f124176f = z14;
            this.f124177g = enumC60905a;
            this.f124178h = function1;
            this.f124179i = function12;
            this.f124180j = str;
        }

        /* renamed from: a */
        public final void m97738a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<SponsoredContentImageGalleryQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(270873060, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.sponsoredcontentimagegallery.SponsoredContentImageGalleryContainer.<anonymous> (QueryComponents_SponsoredContentImageGalleryContainer_1.kt:145)");
            }
            C32955n.m97797k(this.f124174d, this.f124175e, this.f124176f, this.f124177g, this.f124178h, this.f124179i, this.f124180j, interfaceC3048a, AbstractC76863d.f311893d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m97738a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_SponsoredContentImageGalleryContainer_1.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"hs2/c$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hs2.c$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SponsoredContentImageGalleryQuery.Data> f124181a;

        /* renamed from: b */
        public final /* synthetic */ SponsoredContentImageGalleryQuery f124182b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f124183c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f124184d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f124185e;

        public d(InterfaceC0087n<SponsoredContentImageGalleryQuery.Data> interfaceC0087n, SponsoredContentImageGalleryQuery c81470g, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f124181a = interfaceC0087n;
            this.f124182b = c81470g;
            this.f124183c = enumC81214a;
            this.f124184d = viewMetadata;
            this.f124185e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f124181a.mo242w(this.f124182b, this.f124183c, fetchStrategy, true, this.f124184d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f124181a.mo242w(this.f124182b, this.f124183c, this.f124185e, true, this.f124184d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97734b(md0.ContextInput r39, @org.jetbrains.annotations.NotNull final md0.SponsoredContentContextInput r40, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, ah1.ChoreographyConfig r46, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, java.lang.String r49, final boolean r50, @org.jetbrains.annotations.NotNull final pr2.EnumC60905a r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r53, @org.jetbrains.annotations.NotNull final java.lang.String r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hs2.C32941c.m97734b(md0.u40, md0.sl3, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, boolean, pr2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m97735c(ContextInput contextInput, SponsoredContentContextInput sponsoredContentContextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, boolean z15, EnumC60905a enumC60905a, Function1 function1, Function1 function12, String str3, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97734b(contextInput, sponsoredContentContextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, z15, enumC60905a, function1, function12, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
