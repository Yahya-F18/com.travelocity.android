package yg2;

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
import ma.AbstractC46506w0;
import md0.ContextInput;
import p658v0.C76975c;
import p685vy.PropertyOffersDamageAndIncidentalsQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyDamageAndIncidental.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0097\u0001\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yg2.i0 */
/* loaded from: classes19.dex */
public final class C85399i0 {

    /* compiled from: QueryComponents_PropertyDamageAndIncidental.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.QueryComponents_PropertyDamageAndIncidentalKt$PropertyDamageAndIncidental$1$1", m123675f = "QueryComponents_PropertyDamageAndIncidental.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yg2.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352434d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyOffersDamageAndIncidentalsQuery.Data> f352435e;

        /* renamed from: f */
        public final /* synthetic */ PropertyOffersDamageAndIncidentalsQuery f352436f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f352437g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f352438h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f352439i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyOffersDamageAndIncidentalsQuery.Data> interfaceC0087n, PropertyOffersDamageAndIncidentalsQuery c78547a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f352435e = interfaceC0087n;
            this.f352436f = c78547a;
            this.f352437g = enumC81214a;
            this.f352438h = enumC76865f;
            this.f352439i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f352435e, this.f352436f, this.f352437g, this.f352438h, this.f352439i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352434d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f352435e.mo242w(this.f352436f, this.f352437g, this.f352438h, false, this.f352439i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyDamageAndIncidental.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.i0$b */
    public static final class b implements Function3<AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f352440d;

        /* renamed from: e */
        public final /* synthetic */ String f352441e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data>> f352442f;

        /* compiled from: QueryComponents_PropertyDamageAndIncidental.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yg2.i0$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> f352443d;

            public a(AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> abstractC76863d) {
                this.f352443d = abstractC76863d;
            }

            /* renamed from: a */
            public final void m268380a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-1067759562, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyDamageAndIncidental.<anonymous>.<anonymous> (QueryComponents_PropertyDamageAndIncidental.kt:116)");
                }
                C85393f0.m268372c(this.f352443d, modifier, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m268380a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data>> interfaceC53426d3) {
            this.f352440d = modifier;
            this.f352441e = str;
            this.f352442f = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m268379a(AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(986533450, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyDamageAndIncidental.<anonymous> (QueryComponents_PropertyDamageAndIncidental.kt:115)");
            }
            C33413b.m99013b(this.f352440d, true, this.f352441e, null, this.f352442f, C76975c.m241308e(-1067759562, true, new a(result), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m268379a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyDamageAndIncidental.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.i0$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> f352444d;

        public c(AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> abstractC76863d) {
            this.f352444d = abstractC76863d;
        }

        /* renamed from: a */
        public final void m268381a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1511187734, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyDamageAndIncidental.<anonymous> (QueryComponents_PropertyDamageAndIncidental.kt:123)");
            }
            C85393f0.m268372c(this.f352444d, modifier, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersDamageAndIncidentalsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m268381a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268377b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r36, wz2.EnumC81214a r37, uz2.EnumC76865f r38, vz2.AbstractC78634e r39, boolean r40, ah1.ChoreographyConfig r41, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, java.lang.String r43, java.lang.String r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85399i0.m268377b(md0.u40, java.lang.String, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m268378c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m268377b(contextInput, str, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str2, str3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
