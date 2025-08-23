package qn2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hz2.C33413b;
import j30.AnsweringTravellerQuestionsQuery;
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
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_TravelerQAComponent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0085\u0001\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "propertyId", "b", "(Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qn2.c */
/* loaded from: classes2.dex */
public final class C62678c {

    /* compiled from: QueryComponents_TravelerQAComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.travelerQA.QueryComponents_TravelerQAComponentKt$TravelerQAComponent$1$1", m123675f = "QueryComponents_TravelerQAComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qn2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f249605d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AnsweringTravellerQuestionsQuery.Data> f249606e;

        /* renamed from: f */
        public final /* synthetic */ AnsweringTravellerQuestionsQuery f249607f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f249608g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f249609h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f249610i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<AnsweringTravellerQuestionsQuery.Data> interfaceC0087n, AnsweringTravellerQuestionsQuery c36090a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f249606e = interfaceC0087n;
            this.f249607f = c36090a;
            this.f249608g = enumC81214a;
            this.f249609h = enumC76865f;
            this.f249610i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f249606e, this.f249607f, this.f249608g, this.f249609h, this.f249610i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f249605d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f249606e.mo242w(this.f249607f, this.f249608g, this.f249609h, false, this.f249610i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_TravelerQAComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qn2.c$b */
    public static final class b implements Function3<AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f249611d;

        /* renamed from: e */
        public final /* synthetic */ String f249612e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AnsweringTravellerQuestionsQuery.Data>> f249613f;

        /* renamed from: g */
        public final /* synthetic */ String f249614g;

        /* compiled from: QueryComponents_TravelerQAComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qn2.c$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f249615d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> f249616e;

            public a(String str, AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> abstractC76863d) {
                this.f249615d = str;
                this.f249616e = abstractC76863d;
            }

            /* renamed from: a */
            public final void m195042a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<AnsweringTravellerQuestionsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(1986092955, i14, -1, "com.eg.shareduicomponents.product.travelerQA.TravelerQAComponent.<anonymous>.<anonymous> (QueryComponents_TravelerQAComponent.kt:113)");
                }
                C62683h.m195048e(modifier, this.f249615d, this.f249616e, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 6));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m195042a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<AnsweringTravellerQuestionsQuery.Data>> interfaceC53426d3, String str2) {
            this.f249611d = modifier;
            this.f249612e = str;
            this.f249613f = interfaceC53426d3;
            this.f249614g = str2;
        }

        /* renamed from: a */
        public final void m195041a(AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1998866169, i14, -1, "com.eg.shareduicomponents.product.travelerQA.TravelerQAComponent.<anonymous> (QueryComponents_TravelerQAComponent.kt:112)");
            }
            C33413b.m99013b(this.f249611d, true, this.f249612e, null, this.f249613f, C76975c.m241308e(1986092955, true, new a(this.f249614g, result), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m195041a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_TravelerQAComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qn2.c$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f249617d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> f249618e;

        public c(String str, AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> abstractC76863d) {
            this.f249617d = str;
            this.f249618e = abstractC76863d;
        }

        /* renamed from: a */
        public final void m195043a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<AnsweringTravellerQuestionsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1937676185, i14, -1, "com.eg.shareduicomponents.product.travelerQA.TravelerQAComponent.<anonymous> (QueryComponents_TravelerQAComponent.kt:120)");
            }
            C62683h.m195048e(modifier, this.f249617d, this.f249618e, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AnsweringTravellerQuestionsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m195043a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195039b(md0.ContextInput r30, wz2.EnumC81214a r31, uz2.EnumC76865f r32, vz2.AbstractC78634e r33, boolean r34, ah1.ChoreographyConfig r35, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, java.lang.String r37, java.lang.String r38, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qn2.C62678c.m195039b(md0.u40, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m195040c(ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str, String str2, Modifier modifier, String str3, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195039b(contextInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str, str2, modifier, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
