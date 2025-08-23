package nn2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18515R;
import du3.C23268a;
import i20.ProductTravelerSelectorQuery;
import java.util.UUID;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln2.AbstractC44426a;
import ln2.ProductTravelerSelectorUiState;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import mn2.C52638a;
import nn2.C55654j0;
import on2.C57969a;
import on2.C57971c;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p658v0.C76975c;
import p662v4.C77246a;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EgdsSearchFormTravelersField;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68191p;
import sb3.IconData;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import za3.C87006f;
import zz2.C89025f;

/* compiled from: ProductTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0095\u0001\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u00102\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aS\u0010\u001d\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a=\u0010 \u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0001¢\u0006\u0004\b \u0010!\u001a1\u0010%\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0001¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0003¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lmd0/jx2;", "productIdentifierInput", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lmd0/w23;", "", "onParametersChanged", "", "onError", "Lkotlin/Function0;", "dateSelectorContent", "q", "(Lmd0/jx2;Landroidx/compose/ui/Modifier;Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Luz2/d;", "Li20/a$b;", "result", "r", "(Luz2/d;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "state", "p", "(Landroidx/compose/ui/Modifier;Li20/a$b;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lq10/k1;", "data", "onClick", "A", "(Landroidx/compose/ui/Modifier;Lq10/k1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "F", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "n", "(Landroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn2.j0 */
/* loaded from: classes2.dex */
public final class C55654j0 {

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelectorKt$ProductTravelerSelector$1$1", m123675f = "ProductTravelerSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn2.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220592d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ProductTravelerSelectorQuery.Data> f220593e;

        /* renamed from: f */
        public final /* synthetic */ ProductTravelerSelectorQuery f220594f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f220595g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f220596h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ProductTravelerSelectorQuery.Data> interfaceC0087n, ProductTravelerSelectorQuery productTravelerSelectorQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220593e = interfaceC0087n;
            this.f220594f = productTravelerSelectorQuery;
            this.f220595g = enumC81214a;
            this.f220596h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220593e, this.f220594f, this.f220595g, this.f220596h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220592d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f220593e.mo241L2(this.f220594f, this.f220595g, this.f220596h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.j0$b */
    public static final class b implements Function3<AbstractC76863d<? extends ProductTravelerSelectorQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductIdentifierInput f220597d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PropertySearchCriteriaInput, Unit> f220598e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f220599f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f220600g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProductIdentifierInput productIdentifierInput, Function1<? super PropertySearchCriteriaInput, Unit> function1, Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f220597d = productIdentifierInput;
            this.f220598e = function1;
            this.f220599f = modifier;
            this.f220600g = function2;
        }

        /* renamed from: a */
        public final void m173576a(AbstractC76863d<ProductTravelerSelectorQuery.Data> res, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(res, "res");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(res) : interfaceC3048a.mo12203Q(res) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-683845011, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelector.<anonymous> (ProductTravelerSelector.kt:146)");
            }
            C55654j0.m173567r(res, this.f220597d, this.f220598e, this.f220599f, this.f220600g, interfaceC3048a, AbstractC76863d.f311893d | (i14 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductTravelerSelectorQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m173576a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelectorKt$ProductTravelerSelector$7$1", m123675f = "ProductTravelerSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn2.j0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220601d;

        /* renamed from: e */
        public final /* synthetic */ C57969a f220602e;

        /* renamed from: f */
        public final /* synthetic */ EgdsSearchFormTravelersField f220603f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C57969a c57969a, EgdsSearchFormTravelersField egdsSearchFormTravelersField, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f220602e = c57969a;
            this.f220603f = egdsSearchFormTravelersField;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f220602e, this.f220603f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220601d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f220602e.m181299Q3(this.f220603f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nn2.j0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductTravelerSelectorUiState> f220604d;

        /* renamed from: e */
        public final /* synthetic */ C57969a f220605e;

        /* renamed from: f */
        public final /* synthetic */ Function1<PropertySearchCriteriaInput, Unit> f220606f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f220607g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53426d3<ProductTravelerSelectorUiState> interfaceC53426d3, C57969a c57969a, Function1<? super PropertySearchCriteriaInput, Unit> function1, PropertySearchCriteriaInput propertySearchCriteriaInput) {
            this.f220604d = interfaceC53426d3;
            this.f220605e = c57969a;
            this.f220606f = function1;
            this.f220607g = propertySearchCriteriaInput;
        }

        /* renamed from: h */
        public static final Unit m173578h(C57969a c57969a, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, AbstractC44426a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c57969a.m181296L3(it, function1, propertySearchCriteriaInput);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m173579g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1511977277, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelector.<anonymous> (ProductTravelerSelector.kt:245)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            ProductTravelerSelectorUiState value = this.f220604d.getValue();
            interfaceC3048a.mo12271u(-1489435904);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f220605e) | interfaceC3048a.mo12268t(this.f220606f) | interfaceC3048a.mo12203Q(this.f220607g);
            final C57969a c57969a = this.f220605e;
            final Function1<PropertySearchCriteriaInput, Unit> function1 = this.f220606f;
            final PropertySearchCriteriaInput propertySearchCriteriaInput = this.f220607g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nn2.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55654j0.d.m173578h(c57969a, function1, propertySearchCriteriaInput, (AbstractC44426a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55674v.m173636t(modifierM7573h, value, (Function1) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173579g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m173544A(Modifier modifier, final EgdsSearchFormTravelersField egdsSearchFormTravelersField, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z14;
        IconData iconDataM173549F;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(470426316);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsSearchFormTravelersField) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(470426316, i16, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerTextInput (ProductTravelerSelector.kt:276)");
            }
            if (egdsSearchFormTravelersField == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.i0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C55654j0.m173545B(modifier5, egdsSearchFormTravelersField, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier6 = modifier4;
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            EgdsSearchFormTravelersField.Action action = egdsSearchFormTravelersField.getAction();
            EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = action != null ? action.getEGDSOpenTravelerSelectorActionFragment() : null;
            final ClientSideAnalytics clientSideAnalytics = (eGDSOpenTravelerSelectorActionFragment == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
            String travelSelectorLabel = egdsSearchFormTravelersField.getTravelSelectorLabel();
            if (travelSelectorLabel == null) {
                travelSelectorLabel = "";
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier6, "ProductTravelerSelector");
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            String value = egdsSearchFormTravelersField.getValue();
            String placeholder = egdsSearchFormTravelersField.getPlaceholder();
            String errorMessage = egdsSearchFormTravelersField.getErrorMessage();
            String str = errorMessage != null ? errorMessage : "";
            String instructions = egdsSearchFormTravelersField.getInstructions();
            EgdsSearchFormTravelersField.LeftIcon leftIcon = egdsSearchFormTravelersField.getLeftIcon();
            Icon icon = leftIcon != null ? leftIcon.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(205384897);
            IconData iconDataM173549F2 = icon == null ? null : m173549F(icon, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            EgdsSearchFormTravelersField.RightIcon rightIcon = egdsSearchFormTravelersField.getRightIcon();
            Icon icon2 = rightIcon != null ? rightIcon.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(205386913);
            if (icon2 == null) {
                iconDataM173549F = null;
                z14 = false;
            } else {
                z14 = false;
                iconDataM173549F = m173549F(icon2, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = !egdsSearchFormTravelersField.getReadOnly();
            Boolean required = egdsSearchFormTravelersField.getRequired();
            boolean zBooleanValue = required != null ? required.booleanValue() : z14;
            boolean readOnly = egdsSearchFormTravelersField.getReadOnly();
            int iM62152a = C21173r.INSTANCE.m62152a();
            C2644v c2644vM10427a = C2644v.INSTANCE.m10427a();
            interfaceC3048aMo12172C.mo12271u(205396888);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nn2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55654j0.m173546C(interfaceC74590vM234673a, clientSideAnalytics, onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(205399924);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: nn2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55654j0.m173547D((String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = IconData.f272847d;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(travelSelectorLabel, modifierM15206a, enumC68191p, value, placeholder, str, instructions, iconDataM173549F2, iconDataM173549F, z15, zBooleanValue, readOnly, iM62152a, c2644vM10427a, null, null, function0, (Function1) objMo12199O2, interfaceC3048a2, (i18 << 24) | (i18 << 21) | 384, 12807552, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier6;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: nn2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55654j0.m173548E(modifier3, egdsSearchFormTravelersField, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m173545B(Modifier modifier, EgdsSearchFormTravelersField egdsSearchFormTravelersField, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173544A(modifier, egdsSearchFormTravelersField, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m173546C(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m173547D(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m173548E(Modifier modifier, EgdsSearchFormTravelersField egdsSearchFormTravelersField, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173544A(modifier, egdsSearchFormTravelersField, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final IconData m173549F(Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1122810327);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1122810327, i14, -1, "com.eg.shareduicomponents.product.selector.ui.asEGDSIconData (ProductTravelerSelector.kt:308)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
        IconData iconData = new IconData(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__person, icon.getDescription(), null, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }

    /* renamed from: n */
    public static final void m173563n(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1894205126);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1894205126, i14, -1, "com.eg.shareduicomponents.product.selector.ui.LogErrorForTravelerSelector (ProductTravelerSelector.kt:314)");
            }
            C89025f.m279683f("ProductTravelerSelector", "eGDSRoomTravelerSelectorFragment is null", "", C41076s.m123584f(TuplesKt.m122991a("LoB", "Lodging")), interfaceC3048aMo12172C, 3510, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55654j0.m173564o(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m173564o(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173563n(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m173565p(Modifier modifier, @NotNull final ProductTravelerSelectorQuery.Data state, @NotNull final ProductIdentifierInput productIdentifierInput, @NotNull final Function1<? super PropertySearchCriteriaInput, Unit> onParametersChanged, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ProductIdentifierInput productIdentifierInput2;
        final Function1<? super PropertySearchCriteriaInput, Unit> function1;
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(onParametersChanged, "onParametersChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1319755816);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productIdentifierInput) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onParametersChanged) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            productIdentifierInput2 = productIdentifierInput;
            function1 = onParametersChanged;
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            final Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1319755816, i16, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelector (ProductTravelerSelector.kt:215)");
            }
            EgdsSearchFormTravelersField egdsSearchFormTravelersFieldM165380h = C52638a.m165380h(state);
            if (egdsSearchFormTravelersFieldM165380h == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.c0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C55654j0.m173575z(modifier4, state, productIdentifierInput, onParametersChanged, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-852892163);
            if (C52638a.m165378f(egdsSearchFormTravelersFieldM165380h) == null) {
                m173563n(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: nn2.d0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C55654j0.m173568s(modifier4, state, productIdentifierInput, onParametersChanged, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            productIdentifierInput2 = productIdentifierInput;
            function1 = onParametersChanged;
            Modifier modifier5 = modifier4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-852887478);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(productIdentifierInput2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                TravelSearchCriteriaInput travelSearchCriteriaInputM146515a = productIdentifierInput2.m152396g().m146515a();
                objMo12199O = (travelSearchCriteriaInputM146515a == null || (abstractC46506w0M153959f = travelSearchCriteriaInputM146515a.m153959f()) == null) ? null : abstractC46506w0M153959f.m146515a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final C57969a c57969aM181318b = C57971c.m181318b(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c57969aM181318b.m181290F3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(-852876329);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(c57969aM181318b) | interfaceC3048a2.mo12203Q(egdsSearchFormTravelersFieldM165380h);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(c57969aM181318b, egdsSearchFormTravelersFieldM165380h, null);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(egdsSearchFormTravelersFieldM165380h, (Function2) objMo12199O2, interfaceC3048a2, 0);
            EgdsSearchFormTravelersField travelerSelectorState = ((ProductTravelerSelectorUiState) interfaceC53426d3M242495c.getValue()).getTravelerSelectorState();
            interfaceC3048a2.mo12271u(-852868972);
            int i18 = i16 & 7168;
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c57969aM181318b) | (i18 == 2048) | interfaceC3048a2.mo12203Q(propertySearchCriteriaInput);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: nn2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55654j0.m173569t(c57969aM181318b, function1, propertySearchCriteriaInput);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            m173544A(modifier5, travelerSelectorState, (Function0) objMo12199O3, interfaceC3048a2, i16 & 14, 0);
            if (((ProductTravelerSelectorUiState) interfaceC53426d3M242495c.getValue()).getShouldShowDialog()) {
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1511977277, true, new d(interfaceC53426d3M242495c, c57969aM181318b, function1, propertySearchCriteriaInput), interfaceC3048a2, 54));
                C3632f c3632f = new C3632f(false, false, false, 3, (DefaultConstructorMarker) null);
                interfaceC3048a2.mo12271u(-852828954);
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c57969aM181318b) | (i18 == 2048) | interfaceC3048a2.mo12203Q(propertySearchCriteriaInput);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: nn2.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55654j0.m173570u(c57969aM181318b, function1, propertySearchCriteriaInput);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                C87006f.m273045c(cVar, false, null, null, c3632f, (Function0) objMo12199O4, interfaceC3048a2, AbstractC7990d.c.f41033d | 24624, 12);
                interfaceC3048a2 = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            final ProductIdentifierInput productIdentifierInput3 = productIdentifierInput2;
            final Function1<? super PropertySearchCriteriaInput, Unit> function12 = function1;
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: nn2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55654j0.m173571v(modifier3, state, productIdentifierInput3, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173566q(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r32, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r33, md0.ContextInput r34, wz2.EnumC81214a r35, uz2.EnumC76865f r36, vz2.AbstractC78634e r37, boolean r38, ah1.ChoreographyConfig r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.PropertySearchCriteriaInput, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn2.C55654j0.m173566q(md0.jx2, androidx.compose.ui.Modifier, md0.u40, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ef  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173567r(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<i20.ProductTravelerSelectorQuery.Data> r17, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.PropertySearchCriteriaInput, kotlin.Unit> r19, androidx.compose.p019ui.Modifier r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn2.C55654j0.m173567r(uz2.d, md0.jx2, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m173568s(Modifier modifier, ProductTravelerSelectorQuery.Data data, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173565p(modifier, data, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m173569t(C57969a c57969a, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput) {
        c57969a.m181296L3(AbstractC44426a.i.f178326a, function1, propertySearchCriteriaInput);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m173570u(C57969a c57969a, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput) {
        c57969a.m181296L3(AbstractC44426a.h.f178325a, function1, propertySearchCriteriaInput);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m173571v(Modifier modifier, ProductTravelerSelectorQuery.Data data, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173565p(modifier, data, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final String m173572w() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: x */
    public static final Unit m173573x(ProductIdentifierInput productIdentifierInput, Modifier modifier, ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function1 function1, Function3 function3, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173566q(productIdentifierInput, modifier, contextInput, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function1, function3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m173574y(AbstractC76863d abstractC76863d, ProductIdentifierInput productIdentifierInput, Function1 function1, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173567r(abstractC76863d, productIdentifierInput, function1, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m173575z(Modifier modifier, ProductTravelerSelectorQuery.Data data, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173565p(modifier, data, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
