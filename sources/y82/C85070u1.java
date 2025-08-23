package y82;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gu.UpfunnelInsurtechShoppingQuery;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43321l;
import m92.C46448q;
import m92.InsurtechShoppingResponseModel;
import md0.ResidencyDetailsInput;
import md0.jt1;
import md0.m53;
import nu.InsurtechShoppingModule;
import nu.InsurtechShoppingModuleFooter;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechPageLevelInfoFragment;
import p390ku.InsurtechSelectionSection;
import p390ku.InsurtechShoppingModuleSection;
import p390ku.InsurtechUpdateProductSelectionAction;
import p658v0.C76975c;
import p92.C59779a;
import p92.C59781c;
import rz2.C66892f0;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechShoppingCard.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aP\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lgu/f$b;", "state", "Lkotlin/Function1;", "Lm92/e0;", "Lkotlin/ParameterName;", "name", "addProtection", "", "onInsurtechButtonClicked", "j", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lgu/f$c;", "data", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "l", "(Landroidx/compose/ui/Modifier;Lgu/f$c;Lp92/c;Landroidx/compose/runtime/a;I)V", "Lgu/f$d;", "it", "q", "(Landroidx/compose/ui/Modifier;Lgu/f$d;Lgu/f$c;Lp92/c;Landroidx/compose/runtime/a;I)V", "Luz2/d$c;", "result", "o", "(Luz2/d$c;Landroidx/compose/ui/Modifier;Lp92/c;Landroidx/compose/runtime/a;I)V", "", "showDivider", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.u1 */
/* loaded from: classes19.dex */
public final class C85070u1 {

    /* compiled from: InsurtechShoppingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingCardKt$InsurtechShoppingCard$1$1", m123675f = "InsurtechShoppingCard.kt", m123676l = {48}, m123677m = "invokeSuspend")
    /* renamed from: y82.u1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f350245d;

        /* renamed from: e */
        public final /* synthetic */ C59781c f350246e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InsurtechShoppingResponseModel, Unit> f350247f;

        /* compiled from: InsurtechShoppingCard.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm92/e0;", "it", "", "<anonymous>", "(Lm92/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingCardKt$InsurtechShoppingCard$1$1$1", m123675f = "InsurtechShoppingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: y82.u1$a$a, reason: collision with other inner class name */
        public static final class C90333a extends SuspendLambda implements Function2<InsurtechShoppingResponseModel, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f350248d;

            /* renamed from: e */
            public /* synthetic */ Object f350249e;

            /* renamed from: f */
            public final /* synthetic */ Function1<InsurtechShoppingResponseModel, Unit> f350250f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90333a(Function1<? super InsurtechShoppingResponseModel, Unit> function1, Continuation<? super C90333a> continuation) {
                super(2, continuation);
                this.f350250f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90333a c90333a = new C90333a(this.f350250f, continuation);
                c90333a.f350249e = obj;
                return c90333a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f350248d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InsurtechShoppingResponseModel insurtechShoppingResponseModel = (InsurtechShoppingResponseModel) this.f350249e;
                if (insurtechShoppingResponseModel.getStatus() == jt1.f193914h) {
                    this.f350250f.invoke(insurtechShoppingResponseModel);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InsurtechShoppingResponseModel insurtechShoppingResponseModel, Continuation<? super Unit> continuation) {
                return ((C90333a) create(insurtechShoppingResponseModel, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C59781c c59781c, Function1<? super InsurtechShoppingResponseModel, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f350246e = c59781c;
            this.f350247f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f350246e, this.f350247f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f350245d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<InsurtechShoppingResponseModel> interfaceC5625s0M186903u3 = this.f350246e.m186903u3();
                C90333a c90333a = new C90333a(this.f350247f, null);
                this.f350245d = 1;
                if (C5608k.m25696k(interfaceC5625s0M186903u3, c90333a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechShoppingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y82.u1$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f350251d;

        /* renamed from: e */
        public final /* synthetic */ UpfunnelInsurtechShoppingQuery.InsurtechShopping f350252e;

        /* renamed from: f */
        public final /* synthetic */ C59781c f350253f;

        public b(Modifier modifier, UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c) {
            this.f350251d = modifier;
            this.f350252e = insurtechShopping;
            this.f350253f = c59781c;
        }

        /* renamed from: a */
        public final void m267515a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(541628494, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingCardContent.<anonymous> (InsurtechShoppingCard.kt:103)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(this.f350251d, "InsurtechShoppingCardContent"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 7, null);
            UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping = this.f350252e;
            Modifier modifier = this.f350251d;
            C59781c c59781c = this.f350253f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            UpfunnelInsurtechShoppingQuery.Module module = insurtechShopping.getModule();
            interfaceC3048a.mo12271u(1455296430);
            if (module == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C85070u1.m267505q(modifier, module, insurtechShopping, c59781c, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m267515a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m267498j(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<UpfunnelInsurtechShoppingQuery.Data>> state, @NotNull final Function1<? super InsurtechShoppingResponseModel, Unit> onInsurtechButtonClicked, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier4;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onInsurtechButtonClicked, "onInsurtechButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1034057189);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onInsurtechButtonClicked) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1034057189, i16, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingCard (InsurtechShoppingCard.kt:39)");
            }
            C59781c c59781c = new C59781c(C66892f0.m209696u(interfaceC3048aMo12172C, 0));
            AbstractC76863d<UpfunnelInsurtechShoppingQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1520981200);
                InterfaceC5625s0<InsurtechShoppingResponseModel> interfaceC5625s0M186903u3 = c59781c.m186903u3();
                interfaceC3048aMo12172C.mo12271u(464707999);
                boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c59781c);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                String insuranceContinuationToken = null;
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(c59781c, onInsurtechButtonClicked, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(interfaceC5625s0M186903u3, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                ((UpfunnelInsurtechShoppingQuery.Data) success.mo240752a()).getInsurtechShopping();
                C43321l c43321l = C43321l.f173203a;
                if (c43321l.m136621a()) {
                    interfaceC3048aMo12172C.mo12271u(1482508628);
                    m267503o(success, modifier5, c59781c, interfaceC3048aMo12172C, ((i16 << 3) & 112) | AbstractC76863d.Success.f311906j);
                    C59779a c59779a = new C59779a();
                    c59779a.m186884q3();
                    InsurtechDialog insurtechDialogM267460v = C85052q.m267460v(((UpfunnelInsurtechShoppingQuery.Data) success.mo240752a()).getInsurtechShopping().getPageLevelInfo(), null, "EGDSFullScreenDialog", interfaceC3048aMo12172C, 384);
                    UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo = ((UpfunnelInsurtechShoppingQuery.Data) success.mo240752a()).getInsurtechShopping().getPageLevelInfo();
                    if (pageLevelInfo != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null) {
                        insuranceContinuationToken = insurtechPageLevelInfoFragment.getInsuranceContinuationToken();
                    }
                    modifier3 = modifier5;
                    C46448q.m146259A(insurtechDialogM267460v, c59779a, null, null, c59781c, insuranceContinuationToken, null, false, null, null, null, false, null, null, interfaceC3048aMo12172C, 0, 0, 16332);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    c43321l.m136622b(false);
                    interfaceC3048a2.mo12262r();
                } else {
                    modifier3 = modifier5;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(1483614460);
                    m267503o(success, modifier3, c59781c, interfaceC3048a2, AbstractC76863d.Success.f311906j | ((i16 << 3) & 112));
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                modifier3 = modifier5;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048a2.mo12271u(1522819438);
                    C85028k.m267400i(interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(1522890211);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85070u1.m267499k(modifier4, state, onInsurtechButtonClicked, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m267499k(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267498j(modifier, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m267500l(@NotNull final Modifier modifier, @NotNull final UpfunnelInsurtechShoppingQuery.InsurtechShopping data, @NotNull final C59781c insurtechUpdateProductSelectionViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(insurtechUpdateProductSelectionViewModel, "insurtechUpdateProductSelectionViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2049123760);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionViewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2049123760, i15, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechShoppingCardContent (InsurtechShoppingCard.kt:98)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, null, null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(541628494, true, new b(modifier, data, insurtechUpdateProductSelectionViewModel), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, 1006);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85070u1.m267501m(modifier, data, insurtechUpdateProductSelectionViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m267501m(Modifier modifier, UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267500l(modifier, insurtechShopping, c59781c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m267503o(final AbstractC76863d.Success<UpfunnelInsurtechShoppingQuery.Data> success, final Modifier modifier, final C59781c c59781c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1485100308);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1485100308, i15, -1, "com.eg.shareduicomponents.insurtech.attach.setData (InsurtechShoppingCard.kt:233)");
            }
            UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping = success.mo240752a().getInsurtechShopping();
            UpfunnelInsurtechShoppingQuery.Module module = insurtechShopping.getModule();
            interfaceC3048aMo12172C.mo12271u(-1992752949);
            if (module != null) {
                m267500l(modifier, insurtechShopping, c59781c, interfaceC3048aMo12172C, (i15 & 896) | ((i15 >> 3) & 14));
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85070u1.m267504p(success, modifier, c59781c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m267504p(AbstractC76863d.Success success, Modifier modifier, C59781c c59781c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267503o(success, modifier, c59781c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m267505q(final Modifier modifier, final UpfunnelInsurtechShoppingQuery.Module module, final UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c, InterfaceC3048a interfaceC3048a, final int i14) {
        UpfunnelInsurtechShoppingQuery.Module module2;
        int i15;
        final C59781c c59781c2;
        final C59781c c59781c3 = c59781c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-752131722);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            module2 = module;
            i16 |= interfaceC3048aMo12172C.mo12203Q(module2) ? 32 : 16;
        } else {
            module2 = module;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c59781c3) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c59781c2 = c59781c3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-752131722, i16, -1, "com.eg.shareduicomponents.insurtech.attach.setInsurtechView (InsurtechShoppingCard.kt:127)");
            }
            interfaceC3048aMo12172C.mo12271u(-1896607583);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C85002e0.m267319b(module2.getInsurtechShoppingModule().getHeading().getInsurtechModuleHeading(), null, null, interfaceC3048aMo12172C, 0, 6);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1710399879);
            if (!module.getInsurtechShoppingModule().m175164a().isEmpty()) {
                for (InsurtechShoppingModule.Content content : module.getInsurtechShoppingModule().m175164a()) {
                    if (content.getInsurtechShoppingModuleSection().getInsurtechBenefitSection() != null) {
                        m267513y(interfaceC53449i1, !r5.getList().getInsurtechTextList().m175038a().isEmpty());
                        Unit unit = Unit.f159932a;
                    }
                    InsurtechShoppingModuleSection insurtechShoppingModuleSection = content.getInsurtechShoppingModuleSection();
                    UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo = insurtechShopping.getPageLevelInfo();
                    interfaceC3048aMo12172C.mo12271u(1710421662);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59781c3);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function2() { // from class: y82.o1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C85070u1.m267507s(c59781c3, (ResidencyDetailsInput) obj, (m53) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    final C59781c c59781c4 = c59781c3;
                    C85014g2.m267354c(insurtechShoppingModuleSection, (Function2) objMo12199O2, c59781c4, pageLevelInfo, interfaceC3048aMo12172C, (i16 >> 3) & 896, 0);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48517z5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                    InsurtechSelectionSection insurtechSelectionSection = content.getInsurtechShoppingModuleSection().getInsurtechSelectionSection();
                    interfaceC3048aMo12172C.mo12271u(1710442697);
                    if (insurtechSelectionSection != null) {
                        UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo2 = insurtechShopping.getPageLevelInfo();
                        interfaceC3048aMo12172C.mo12271u(-1182550400);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(insurtechShopping) | interfaceC3048aMo12172C.mo12203Q(c59781c4);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: y82.p1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C85070u1.m267506r(insurtechShopping, c59781c4, (InsurtechActionFragment) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C85013g1.m267344s(insurtechSelectionSection, false, pageLevelInfo2, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48, 0);
                        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    c59781c3 = c59781c4;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-1896515342);
            if (m267512x(interfaceC53449i1)) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                C18452r.m46347a(companion3, interfaceC3048aMo12172C, 6);
                i15 = 0;
                C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
            } else {
                i15 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c3 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            float fM48128C5 = c18518c3.m48128C5(interfaceC3048aMo12172C, i19);
            float fM48128C52 = c18518c3.m48128C5(interfaceC3048aMo12172C, i19);
            c59781c2 = c59781c;
            Modifier modifierM7352o2 = C1998d1.m7352o(modifier, fM48128C5, 0.0f, fM48128C52, 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i15);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i15);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            C2044s c2044s3 = C2044s.f10280a;
            InsurtechShoppingModule.Footer footer = module.getInsurtechShoppingModule().getFooter();
            interfaceC3048aMo12172C.mo12271u(1710486370);
            if (footer != null) {
                InsurtechShoppingModule.Footer footer2 = module.getInsurtechShoppingModule().getFooter();
                interfaceC3048aMo12172C.mo12271u(1710488313);
                if (footer2 != null) {
                    InsurtechShoppingModuleFooter insurtechShoppingModuleFooter = footer2.getInsurtechShoppingModuleFooter();
                    UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo3 = insurtechShopping.getPageLevelInfo();
                    interfaceC3048aMo12172C.mo12271u(-352558209);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion6 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O4 == companion6.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: y82.q1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C85070u1.m267508t();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    Function0 function0 = (Function0) objMo12199O4;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-352535749);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c59781c2);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O5 == companion6.m12453a()) {
                        objMo12199O5 = new Function2() { // from class: y82.r1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C85070u1.m267509u(c59781c2, (ResidencyDetailsInput) obj, (m53) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    Function2 function2 = (Function2) objMo12199O5;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-352555987);
                    boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(insurtechShopping) | interfaceC3048aMo12172C.mo12203Q(c59781c2);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q4 || objMo12199O6 == companion6.m12453a()) {
                        objMo12199O6 = new Function1() { // from class: y82.s1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85070u1.m267510v(insurtechShopping, c59781c2, (InsurtechActionFragment) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C84999d2.m267314r(insurtechShoppingModuleFooter, pageLevelInfo3, function0, function2, (Function1) objMo12199O6, interfaceC3048aMo12172C, 384, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C59781c c59781c5 = c59781c2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85070u1.m267511w(modifier, module, insurtechShopping, c59781c5, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m267506r(UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c, InsurtechActionFragment it) {
        UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        String insuranceContinuationToken;
        Intrinsics.checkNotNullParameter(it, "it");
        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = it.getInsurtechUpdateProductSelectionAction();
        if (insurtechUpdateProductSelectionAction != null && (pageLevelInfo = insurtechShopping.getPageLevelInfo()) != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null && (insuranceContinuationToken = insurtechPageLevelInfoFragment.getInsuranceContinuationToken()) != null) {
            c59781c.m186888D3(insurtechUpdateProductSelectionAction, insuranceContinuationToken);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m267507s(C59781c c59781c, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        c59781c.m186904v3().mo25601h(new InsurtechShoppingResponseModel(jt1.f193914h, "", null, residencyDetailsInput, null));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m267508t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m267509u(C59781c c59781c, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        c59781c.m186904v3().mo25601h(new InsurtechShoppingResponseModel(jt1.f193914h, "", null, residencyDetailsInput, null));
        C43321l.f173203a.m136622b(true);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m267510v(UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c, InsurtechActionFragment it) {
        UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        String insuranceContinuationToken;
        Intrinsics.checkNotNullParameter(it, "it");
        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = it.getInsurtechUpdateProductSelectionAction();
        if (insurtechUpdateProductSelectionAction != null && (pageLevelInfo = insurtechShopping.getPageLevelInfo()) != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null && (insuranceContinuationToken = insurtechPageLevelInfoFragment.getInsuranceContinuationToken()) != null) {
            c59781c.m186888D3(insurtechUpdateProductSelectionAction, insuranceContinuationToken);
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m267511w(Modifier modifier, UpfunnelInsurtechShoppingQuery.Module module, UpfunnelInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C59781c c59781c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267505q(modifier, module, insurtechShopping, c59781c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final boolean m267512x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m267513y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
