package m02;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import fo.PersonalizedModuleListQuery;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import md3.AbstractC52073a;
import p02.DiscoveryModuleProperties;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.ScreenBorderRatio;
import vz2.AbstractC78634e;
import wt2.C80866a;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import zz1.DiscoveryCardsProperties;

/* compiled from: QueryComponents_PersonalizedModuleList.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¿\u0001\u0010 \u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/nh0;", "cardContentSize", "Lmd0/u40;", "ctx", "Lmd0/mi0;", "personalizedContext", "Lma/w0;", "", "orderId", "tripId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lwt2/a;", "intentLauncher", "Lzz1/w;", "cardsProperties", "Lp02/c;", "moduleProperties", "b", "(Lmd0/nh0;Lmd0/u40;Lmd0/mi0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lwt2/a;Lzz1/w;Lp02/c;Landroidx/compose/runtime/a;III)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.v2 */
/* loaded from: classes19.dex */
public final class C45819v2 {

    /* compiled from: QueryComponents_PersonalizedModuleList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.QueryComponents_PersonalizedModuleListKt$PersonalizedModuleList$1$1", m123675f = "QueryComponents_PersonalizedModuleList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m02.v2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184108d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PersonalizedModuleListQuery.Data> f184109e;

        /* renamed from: f */
        public final /* synthetic */ PersonalizedModuleListQuery f184110f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f184111g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f184112h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f184113i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PersonalizedModuleListQuery.Data> interfaceC0087n, PersonalizedModuleListQuery c27670e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f184109e = interfaceC0087n;
            this.f184110f = c27670e;
            this.f184111g = enumC81214a;
            this.f184112h = enumC76865f;
            this.f184113i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f184109e, this.f184110f, this.f184111g, this.f184112h, this.f184113i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f184108d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f184109e.mo242w(this.f184110f, this.f184111g, this.f184112h, false, this.f184113i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PersonalizedModuleList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.v2$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PersonalizedModuleListQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PersonalizedModuleListQuery.Data>> f184114d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f184115e;

        /* renamed from: f */
        public final /* synthetic */ c f184116f;

        /* renamed from: g */
        public final /* synthetic */ C80866a f184117g;

        /* renamed from: h */
        public final /* synthetic */ DiscoveryCardsProperties f184118h;

        /* renamed from: i */
        public final /* synthetic */ DiscoveryModuleProperties f184119i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<PersonalizedModuleListQuery.Data>> interfaceC53426d3, AbstractC46506w0<String> abstractC46506w0, c cVar, C80866a c80866a, DiscoveryCardsProperties c89012w, DiscoveryModuleProperties c59149c) {
            this.f184114d = interfaceC53426d3;
            this.f184115e = abstractC46506w0;
            this.f184116f = cVar;
            this.f184117g = c80866a;
            this.f184118h = c89012w;
            this.f184119i = c59149c;
        }

        /* renamed from: a */
        public final void m144343a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PersonalizedModuleListQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1580752808, i15, -1, "com.eg.shareduicomponents.discovery.modules.PersonalizedModuleList.<anonymous> (QueryComponents_PersonalizedModuleList.kt:113)");
            }
            C45814u1.m144301J(modifier, this.f184114d, this.f184115e, this.f184116f, this.f184117g, this.f184118h, this.f184119i, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 15) | (i15 & 14) | (C80866a.f334068b << 12), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PersonalizedModuleListQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m144343a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PersonalizedModuleList.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"m02/v2$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.v2$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PersonalizedModuleListQuery.Data> f184120a;

        /* renamed from: b */
        public final /* synthetic */ PersonalizedModuleListQuery f184121b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f184122c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f184123d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f184124e;

        public c(InterfaceC0087n<PersonalizedModuleListQuery.Data> interfaceC0087n, PersonalizedModuleListQuery c27670e, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f184120a = interfaceC0087n;
            this.f184121b = c27670e;
            this.f184122c = enumC81214a;
            this.f184123d = viewMetadata;
            this.f184124e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f184120a.mo242w(this.f184121b, this.f184122c, fetchStrategy, true, this.f184123d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f184120a.mo242w(this.f184121b, this.f184122c, this.f184124e, true, this.f184123d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0124  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144341b(@org.jetbrains.annotations.NotNull final md0.nh0 r36, md0.ContextInput r37, @org.jetbrains.annotations.NotNull final md0.DiscoveryPersonalizedModuleListContextInput r38, ma.AbstractC46506w0<java.lang.String> r39, ma.AbstractC46506w0<java.lang.String> r40, wz2.EnumC81214a r41, uz2.EnumC76865f r42, vz2.AbstractC78634e r43, boolean r44, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, java.lang.String r46, java.lang.String r47, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r48, @org.jetbrains.annotations.NotNull final wt2.C80866a r49, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r50, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45819v2.m144341b(md0.nh0, md0.u40, md0.mi0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, wt2.a, zz1.w, p02.c, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m144342c(nh0 nh0Var, ContextInput contextInput, DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, C80866a c80866a, DiscoveryCardsProperties c89012w, DiscoveryModuleProperties c59149c, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144341b(nh0Var, contextInput, discoveryPersonalizedModuleListContextInput, abstractC46506w0, abstractC46506w02, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, c80866a, c89012w, c59149c, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
