package vh2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import nz.LodgingTripUpgradesQuery;
import p789yv.LodgingTripUpgradeCallToAction;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LodgingTripUpgrades.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aµ\u0001\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "", "itineraryNumber", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "allowPartialSuccess", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "isImpressionTracked", "Lkotlin/Function0;", "onSuccess", "Lyv/b$a;", "onUpgradeClick", "b", "(Lmd0/u40;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vh2.p */
/* loaded from: classes19.dex */
public final class C77795p {

    /* compiled from: QueryComponents_LodgingTripUpgrades.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.upgrades.QueryComponents_LodgingTripUpgradesKt$LodgingTripUpgrades$1$1", m123675f = "QueryComponents_LodgingTripUpgrades.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vh2.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318680d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LodgingTripUpgradesQuery.Data> f318681e;

        /* renamed from: f */
        public final /* synthetic */ LodgingTripUpgradesQuery f318682f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f318683g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f318684h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f318685i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LodgingTripUpgradesQuery.Data> interfaceC0087n, LodgingTripUpgradesQuery lodgingTripUpgradesQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f318681e = interfaceC0087n;
            this.f318682f = lodgingTripUpgradesQuery;
            this.f318683g = enumC81214a;
            this.f318684h = enumC76865f;
            this.f318685i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f318681e, this.f318682f, this.f318683g, this.f318684h, this.f318685i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f318680d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f318681e.mo242w(this.f318682f, this.f318683g, this.f318684h, false, this.f318685i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingTripUpgrades.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh2.p$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingTripUpgradesQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LodgingTripUpgradesQuery.Data>> f318686d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f318687e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f318688f;

        /* renamed from: g */
        public final /* synthetic */ Function1<LodgingTripUpgradeCallToAction.Action, Unit> f318689g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<LodgingTripUpgradesQuery.Data>> interfaceC53426d3, Boolean bool, Function0<Unit> function0, Function1<? super LodgingTripUpgradeCallToAction.Action, Unit> function1) {
            this.f318686d = interfaceC53426d3;
            this.f318687e = bool;
            this.f318688f = function0;
            this.f318689g = function1;
        }

        /* renamed from: a */
        public final void m244640a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<LodgingTripUpgradesQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1128524506, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.LodgingTripUpgrades.<anonymous> (QueryComponents_LodgingTripUpgrades.kt:93)");
            }
            C77793n.m244622m(this.f318686d, this.f318687e, this.f318688f, this.f318689g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingTripUpgradesQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m244640a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244638b(md0.ContextInput r31, ma.AbstractC46506w0<java.lang.String> r32, wz2.EnumC81214a r33, uz2.EnumC76865f r34, vz2.AbstractC78634e r35, boolean r36, boolean r37, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, java.lang.String r39, java.lang.String r40, final java.lang.Boolean r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p789yv.LodgingTripUpgradeCallToAction.Action, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vh2.C77795p.m244638b(md0.u40, ma.w0, wz2.a, uz2.f, vz2.e, boolean, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m244639c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, boolean z15, Function3 function3, String str, String str2, Boolean bool, Function0 function0, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m244638b(contextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, z15, function3, str, str2, bool, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
