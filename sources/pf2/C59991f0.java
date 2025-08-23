package pf2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.InterfaceC2006f1;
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
import p556qy.LodgingCheaperDatesQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LodgingCheaperDates.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÉ\u0001\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "", "cheapestLeadPrice", "", "maxSegmentLabel", "minSegmentLabel", "pinLabel", "", "pinPosition", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Lpf2/e;", "interaction", "b", "(Lmd0/u40;Lmd0/jx2;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf2.f0 */
/* loaded from: classes19.dex */
public final class C59991f0 {

    /* compiled from: QueryComponents_LodgingCheaperDates.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.QueryComponents_LodgingCheaperDatesKt$LodgingCheaperDates$1$1", m123675f = "QueryComponents_LodgingCheaperDates.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pf2.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f238503d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LodgingCheaperDatesQuery.Data> f238504e;

        /* renamed from: f */
        public final /* synthetic */ LodgingCheaperDatesQuery f238505f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f238506g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f238507h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f238508i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LodgingCheaperDatesQuery.Data> interfaceC0087n, LodgingCheaperDatesQuery c63386f, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f238504e = interfaceC0087n;
            this.f238505f = c63386f;
            this.f238506g = enumC81214a;
            this.f238507h = enumC76865f;
            this.f238508i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f238504e, this.f238505f, this.f238506g, this.f238507h, this.f238508i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f238503d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f238504e.mo242w(this.f238505f, this.f238506g, this.f238507h, false, this.f238508i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingCheaperDates.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.f0$b */
    public static final class b implements Function3<AbstractC76863d<? extends LodgingCheaperDatesQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f238509d;

        /* renamed from: e */
        public final /* synthetic */ String f238510e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LodgingCheaperDatesQuery.Data>> f238511f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f238512g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC59988e, Unit> f238513h;

        /* compiled from: QueryComponents_LodgingCheaperDates.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pf2.f0$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingCheaperDatesQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2006f1 f238514d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC76863d<LodgingCheaperDatesQuery.Data> f238515e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC59988e, Unit> f238516f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC2006f1 interfaceC2006f1, AbstractC76863d<LodgingCheaperDatesQuery.Data> abstractC76863d, Function1<? super AbstractC59988e, Unit> function1) {
                this.f238514d = interfaceC2006f1;
                this.f238515e = abstractC76863d;
                this.f238516f = function1;
            }

            /* renamed from: a */
            public final void m187393a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<LodgingCheaperDatesQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-1415826027, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.LodgingCheaperDates.<anonymous>.<anonymous> (QueryComponents_LodgingCheaperDates.kt:125)");
                }
                C60010y.m187409O(modifier, this.f238514d, this.f238515e, this.f238516f, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 6), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingCheaperDatesQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m187393a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<LodgingCheaperDatesQuery.Data>> interfaceC53426d3, InterfaceC2006f1 interfaceC2006f1, Function1<? super AbstractC59988e, Unit> function1) {
            this.f238509d = modifier;
            this.f238510e = str;
            this.f238511f = interfaceC53426d3;
            this.f238512g = interfaceC2006f1;
            this.f238513h = function1;
        }

        /* renamed from: a */
        public final void m187392a(AbstractC76863d<LodgingCheaperDatesQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-854392831, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.LodgingCheaperDates.<anonymous> (QueryComponents_LodgingCheaperDates.kt:124)");
            }
            C33413b.m99013b(this.f238509d, true, this.f238510e, null, this.f238511f, C76975c.m241308e(-1415826027, true, new a(this.f238512g, result, this.f238513h), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends LodgingCheaperDatesQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m187392a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_LodgingCheaperDates.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.f0$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingCheaperDatesQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f238517d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<LodgingCheaperDatesQuery.Data> f238518e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC59988e, Unit> f238519f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2006f1 interfaceC2006f1, AbstractC76863d<LodgingCheaperDatesQuery.Data> abstractC76863d, Function1<? super AbstractC59988e, Unit> function1) {
            this.f238517d = interfaceC2006f1;
            this.f238518e = abstractC76863d;
            this.f238519f = function1;
        }

        /* renamed from: a */
        public final void m187394a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<LodgingCheaperDatesQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1746454687, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.LodgingCheaperDates.<anonymous> (QueryComponents_LodgingCheaperDates.kt:132)");
            }
            C60010y.m187409O(modifier, this.f238517d, this.f238518e, this.f238519f, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingCheaperDatesQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m187394a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187390b(md0.ContextInput r36, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r37, final double r38, @org.jetbrains.annotations.NotNull final java.lang.String r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, @org.jetbrains.annotations.NotNull final java.lang.String r42, final int r43, wz2.EnumC81214a r44, uz2.EnumC76865f r45, vz2.AbstractC78634e r46, boolean r47, ah1.ChoreographyConfig r48, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, java.lang.String r50, java.lang.String r51, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r52, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super pf2.AbstractC59988e, kotlin.Unit> r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C59991f0.m187390b(md0.u40, md0.jx2, double, java.lang.String, java.lang.String, java.lang.String, int, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m187391c(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, double d14, String str, String str2, String str3, int i14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str4, String str5, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function1 function1, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m187390b(contextInput, productIdentifierInput, d14, str, str2, str3, i14, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str4, str5, modifier, interfaceC2006f1, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
