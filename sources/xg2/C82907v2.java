package xg2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import p556qy.PropertyContentQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyContent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÃ\u0001\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "", "useNewHostSection", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;ZLwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg2.v2 */
/* loaded from: classes19.dex */
public final class C82907v2 {

    /* compiled from: QueryComponents_PropertyContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.QueryComponents_PropertyContentKt$PropertyContent$1$1", m123675f = "QueryComponents_PropertyContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xg2.v2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342109d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyContentQuery.Data> f342110e;

        /* renamed from: f */
        public final /* synthetic */ PropertyContentQuery f342111f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f342112g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f342113h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f342114i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyContentQuery.Data> interfaceC0087n, PropertyContentQuery c63389i, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342110e = interfaceC0087n;
            this.f342111f = c63389i;
            this.f342112g = enumC81214a;
            this.f342113h = enumC76865f;
            this.f342114i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f342110e, this.f342111f, this.f342112g, this.f342113h, this.f342114i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342109d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f342110e.mo242w(this.f342111f, this.f342112g, this.f342113h, false, this.f342114i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.v2$b */
    public static final class b implements Function3<AbstractC76863d<? extends PropertyContentQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f342115d;

        /* renamed from: e */
        public final /* synthetic */ String f342116e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyContentQuery.Data>> f342117f;

        /* renamed from: g */
        public final /* synthetic */ d f342118g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f342119h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f342120i;

        /* compiled from: QueryComponents_PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.v2$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyContentQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<PropertyContentQuery.Data> f342121d;

            /* renamed from: e */
            public final /* synthetic */ d f342122e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f342123f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f342124g;

            public a(AbstractC76863d<PropertyContentQuery.Data> abstractC76863d, d dVar, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ShoppingContextInput> abstractC46506w02) {
                this.f342121d = abstractC76863d;
                this.f342122e = dVar;
                this.f342123f = abstractC46506w0;
                this.f342124g = abstractC46506w02;
            }

            /* renamed from: a */
            public final void m261752a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyContentQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-378948798, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContent.<anonymous>.<anonymous> (QueryComponents_PropertyContent.kt:135)");
                }
                C82835d2.m261512P0(this.f342121d, modifier, this.f342122e, this.f342123f, this.f342124g, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyContentQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m261752a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<PropertyContentQuery.Data>> interfaceC53426d3, d dVar, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ShoppingContextInput> abstractC46506w02) {
            this.f342115d = modifier;
            this.f342116e = str;
            this.f342117f = interfaceC53426d3;
            this.f342118g = dVar;
            this.f342119h = abstractC46506w0;
            this.f342120i = abstractC46506w02;
        }

        /* renamed from: a */
        public final void m261751a(AbstractC76863d<PropertyContentQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(75170990, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContent.<anonymous> (QueryComponents_PropertyContent.kt:134)");
            }
            C33413b.m99013b(this.f342115d, true, this.f342116e, null, this.f342117f, C76975c.m241308e(-378948798, true, new a(result, this.f342118g, this.f342119h, this.f342120i), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends PropertyContentQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m261751a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.v2$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyContentQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PropertyContentQuery.Data> f342125d;

        /* renamed from: e */
        public final /* synthetic */ d f342126e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f342127f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f342128g;

        public c(AbstractC76863d<PropertyContentQuery.Data> abstractC76863d, d dVar, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ShoppingContextInput> abstractC46506w02) {
            this.f342125d = abstractC76863d;
            this.f342126e = dVar;
            this.f342127f = abstractC46506w0;
            this.f342128g = abstractC46506w02;
        }

        /* renamed from: a */
        public final void m261753a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyContentQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(771781646, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContent.<anonymous> (QueryComponents_PropertyContent.kt:142)");
            }
            C82835d2.m261512P0(this.f342125d, modifier, this.f342126e, this.f342127f, this.f342128g, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyContentQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m261753a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"xg2/v2$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.v2$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PropertyContentQuery.Data> f342129a;

        /* renamed from: b */
        public final /* synthetic */ PropertyContentQuery f342130b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f342131c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f342132d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f342133e;

        public d(InterfaceC0087n<PropertyContentQuery.Data> interfaceC0087n, PropertyContentQuery c63389i, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f342129a = interfaceC0087n;
            this.f342130b = c63389i;
            this.f342131c = enumC81214a;
            this.f342132d = viewMetadata;
            this.f342133e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f342129a.mo242w(this.f342130b, this.f342131c, fetchStrategy, true, this.f342132d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f342129a.mo242w(this.f342130b, this.f342131c, this.f342133e, true, this.f342132d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261749b(md0.ContextInput r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, ma.AbstractC46506w0<md0.ShoppingContextInput> r38, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r39, ma.AbstractC46506w0<md0.SearchOfferInput> r40, final boolean r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, ah1.ChoreographyConfig r46, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, java.lang.String r49, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82907v2.m261749b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, boolean, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m261750c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, boolean z14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z15, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261749b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, z14, enumC81214a, enumC76865f, abstractC78634e, z15, choreographyConfig, function3, str2, str3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
