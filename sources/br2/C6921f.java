package br2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import br2.C6921f;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import cr2.C20539a;
import dd3.EnumC21643f;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46510y0;
import md0.ShoppingSearchCriteriaInput;
import md0.vr0;
import md3.AbstractC52077e;
import or2.AbstractC58276b;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p325iv.PropertySearchUniversalFiltersQuery;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p813zj.UisPrimeMessages;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingSortAndFilterFooter.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0017\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u001b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbr2/j;", "footerProvider", "Lmd0/ge3;", "searchCriteria", "Lor2/h;", "viewModel", "Lkotlin/Function0;", "", "onDoneClick", "k", "(Lbr2/j;Lmd0/ge3;Lor2/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lor2/b;", "footerState", "sortAndFilterViewModel", "i", "(Lor2/b;Lor2/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lke/l;", "clickAnalytics", "Ltz2/v;", "tracking", "", "Lzj/nd$a;", "uisPrimeMessages", "p", "(Lke/l;Ltz2/v;Ljava/util/List;)V", "g", "(Lor2/b;Landroidx/compose/runtime/a;I)V", "e", "(Lbr2/j;Lmd0/ge3;Lor2/h;Landroidx/compose/runtime/a;I)V", "", "o", "(Landroidx/compose/runtime/a;I)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: br2.f */
/* loaded from: classes2.dex */
public final class C6921f {

    /* compiled from: ShoppingSortAndFilterFooter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.dynamicfooter.ShoppingSortAndFilterFooterKt$DynamicFooter$1$1", m123675f = "ShoppingSortAndFilterFooter.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
    /* renamed from: br2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f36208d;

        /* renamed from: e */
        public final /* synthetic */ C58282h f36209e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<InterfaceC46510y0.a> f36210f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6925j f36211g;

        /* compiled from: ShoppingSortAndFilterFooter.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: br2.f$a$a, reason: collision with other inner class name */
        public static final class C89330a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC0087n<InterfaceC46510y0.a> f36212d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC6925j f36213e;

            public C89330a(InterfaceC0087n<InterfaceC46510y0.a> interfaceC0087n, InterfaceC6925j interfaceC6925j) {
                this.f36212d = interfaceC0087n;
                this.f36213e = interfaceC6925j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Continuation<? super Unit> continuation) {
                InterfaceC0087n.a.m243a(this.f36212d, this.f36213e.updateQuery(shoppingSearchCriteriaInput), null, null, false, 14, null);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C58282h c58282h, InterfaceC0087n<InterfaceC46510y0.a> interfaceC0087n, InterfaceC6925j interfaceC6925j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36209e = c58282h;
            this.f36210f = interfaceC0087n;
            this.f36211g = interfaceC6925j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f36209e, this.f36210f, this.f36211g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f36208d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<ShoppingSearchCriteriaInput> interfaceC5605i0M182366V3 = this.f36209e.m182366V3();
                C89330a c89330a = new C89330a(this.f36210f, this.f36211g);
                this.f36208d = 1;
                if (interfaceC5605i0M182366V3.collect(c89330a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingSortAndFilterFooter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.dynamicfooter.ShoppingSortAndFilterFooterKt$DynamicFooter$2$1", m123675f = "ShoppingSortAndFilterFooter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: br2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f36214d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<InterfaceC46510y0.a>> f36215e;

        /* renamed from: f */
        public final /* synthetic */ C58282h f36216f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6925j f36217g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<? extends InterfaceC46510y0.a>> interfaceC53426d3, C58282h c58282h, InterfaceC6925j interfaceC6925j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f36215e = interfaceC53426d3;
            this.f36216f = c58282h;
            this.f36217g = interfaceC6925j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f36215e, this.f36216f, this.f36217g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC46510y0.a aVarExtractSortAndFilter;
            C23268a.m68194g();
            if (this.f36214d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d<InterfaceC46510y0.a> value = this.f36215e.getValue();
            if (!(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Success) && !(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f36216f.m182353E4(this.f36217g.extractSortAndFilterFooter(value.mo240752a()));
                if (this.f36216f.m182350A4()) {
                    if (this.f36216f.getIsModalRefreshEnabled()) {
                        InterfaceC46510y0.a aVarMo240752a = value.mo240752a();
                        aVarExtractSortAndFilter = aVarMo240752a instanceof PropertySearchUniversalFiltersQuery.Data ? (PropertySearchUniversalFiltersQuery.Data) aVarMo240752a : null;
                    } else {
                        aVarExtractSortAndFilter = this.f36217g.extractSortAndFilter(value.mo240752a());
                    }
                    if (this.f36216f.m182380k4() != null) {
                        this.f36216f.m182356H4(aVarExtractSortAndFilter);
                    } else {
                        this.f36216f.m182358J4(aVarExtractSortAndFilter);
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingSortAndFilterFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: br2.f$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C58282h f36218d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC58276b f36219e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<AbstractC82441k> f36220f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<Modifier> f36221g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f36222h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f36223i;

        public c(C58282h c58282h, AbstractC58276b abstractC58276b, Ref.ObjectRef<AbstractC82441k> objectRef, Ref.ObjectRef<Modifier> objectRef2, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f36218d = c58282h;
            this.f36219e = abstractC58276b;
            this.f36220f = objectRef;
            this.f36221g = objectRef2;
            this.f36222h = interfaceC74590v;
            this.f36223i = function0;
        }

        /* renamed from: i */
        public static final Unit m29728i(SortAndFilterApplyAction sortAndFilterApplyAction, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = sortAndFilterApplyAction.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m29729k(SortAndFilterApplyAction sortAndFilterApplyAction, InterfaceC74590v interfaceC74590v, Function0 function0) {
            C6921f.m29724p(sortAndFilterApplyAction.getClickAnalytics(), interfaceC74590v, sortAndFilterApplyAction.m29735e());
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m29730h(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(904884390, i14, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.FooterContent.<anonymous>.<anonymous> (ShoppingSortAndFilterFooter.kt:101)");
            }
            interfaceC3048a.mo12271u(-1870460203);
            if (this.f36218d.getIsDynamicFooterEnabled() || this.f36218d.getIsModalResultCountEnabled()) {
                C6921f.m29715g(this.f36219e, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            final SortAndFilterApplyAction sortAndFilterApplyActionM182305a = this.f36219e.m182305a();
            if (sortAndFilterApplyActionM182305a != null) {
                Ref.ObjectRef<AbstractC82441k> objectRef = this.f36220f;
                Ref.ObjectRef<Modifier> objectRef2 = this.f36221g;
                final InterfaceC74590v interfaceC74590v = this.f36222h;
                final Function0<Unit> function0 = this.f36223i;
                AbstractC58276b abstractC58276b = this.f36219e;
                interfaceC3048a.mo12271u(-1870451918);
                if (!C6921f.m29723o(interfaceC3048a, 0)) {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(objectRef.f160328d, null, sortAndFilterApplyActionM182305a.getPrimary(), false, !sortAndFilterApplyActionM182305a.getDisabled(), false, null, 106, null);
                    Modifier modifierM15206a = C3519q2.m15206a(objectRef2.f160328d, "SnF footer apply action");
                    interfaceC3048a.mo12271u(-1061684281);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(sortAndFilterApplyActionM182305a);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: br2.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C6921f.c.m29728i(sortAndFilterApplyActionM182305a, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                    interfaceC3048a.mo12271u(-1061675979);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(sortAndFilterApplyActionM182305a) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function0);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: br2.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C6921f.c.m29729k(sortAndFilterApplyActionM182305a, interfaceC74590v, function0);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048a, 0, 8);
                }
                interfaceC3048a.mo12262r();
                if ((abstractC58276b instanceof AbstractC58276b.Success) && sortAndFilterApplyActionM182305a.getDisabled()) {
                    InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.FilterShowProperties.0.Viewed", null, null, null, 14, null);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m29730h(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m29713e(final InterfaceC6925j interfaceC6925j, final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, final C58282h c58282h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1663498656);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC6925j) : interfaceC3048aMo12172C.mo12203Q(interfaceC6925j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingSearchCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c58282h) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1663498656, i16, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.DynamicFooter (ShoppingSortAndFilterFooter.kt:197)");
            }
            if (c58282h.m182351B4() && interfaceC6925j != null) {
                interfaceC3048aMo12172C.mo12271u(-2025252080);
                int i17 = i16 & 14;
                boolean z14 = false;
                boolean z15 = i17 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(interfaceC6925j));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = interfaceC6925j.updateQuery(shoppingSearchCriteriaInput);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x((InterfaceC46510y0) objMo12199O, null, false, false, interfaceC3048aMo12172C, 0, 14);
                interfaceC3048aMo12172C.mo12271u(-2025242812);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c58282h) | interfaceC3048aMo12172C.mo12203Q(interfaceC0087nM209699x) | (i17 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC6925j)));
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(c58282h, interfaceC0087nM209699x, interfaceC6925j, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(interfaceC6925j, (Function2) objMo12199O2, interfaceC3048aMo12172C, i17);
                InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
                Object value = interfaceC53426d3M242495c.getValue();
                interfaceC3048aMo12172C.mo12271u(-2025228004);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(c58282h);
                if (i17 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC6925j))) {
                    z14 = true;
                }
                boolean z16 = zMo12268t | z14;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new b(interfaceC53426d3M242495c, c58282h, interfaceC6925j, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(value, (Function2) objMo12199O3, interfaceC3048aMo12172C, AbstractC76863d.f311893d);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: br2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6921f.m29714f(interfaceC6925j, shoppingSearchCriteriaInput, c58282h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m29714f(InterfaceC6925j interfaceC6925j, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, C58282h c58282h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29713e(interfaceC6925j, shoppingSearchCriteriaInput, c58282h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m29715g(final AbstractC58276b abstractC58276b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1200708078);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC58276b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1200708078, i15, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.FiltersFooterLabel (ShoppingSortAndFilterFooter.kt:162)");
            }
            if (abstractC58276b instanceof AbstractC58276b.Loading) {
                interfaceC3048aMo12172C.mo12271u(1912910491);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "Footer Count Skeleton");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC58276b instanceof AbstractC58276b.Success) && !(abstractC58276b instanceof AbstractC58276b.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1170084031);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1913319040);
                String strM182306b = abstractC58276b.m182306b();
                if (strM182306b != null) {
                    EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(strM182306b, null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null);
                    AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion3, c18518c2.m48128C5(interfaceC3048aMo12172C, i17), c18518c2.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 12, null), "SnF footer label"), eGDSTypographyAttributes, pVar, interfaceC3048aMo12172C, (AbstractC52077e.p.f208309k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: br2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6921f.m29716h(abstractC58276b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m29716h(AbstractC58276b abstractC58276b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29715g(abstractC58276b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, xb3.k$d] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, xb3.k$h] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier$Companion] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, androidx.compose.ui.Modifier] */
    /* renamed from: i */
    public static final void m29717i(final AbstractC58276b abstractC58276b, C58282h c58282h, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM6778d;
        final C58282h c58282h2 = c58282h;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(356730017);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC58276b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c58282h2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(356730017, i15, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.FooterContent (ShoppingSortAndFilterFooter.kt:75)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = AbstractC82441k.d.f340283b;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ?? r84 = Modifier.INSTANCE;
            objectRef2.f160328d = r84;
            Modifier modifierM7573h = C2043r1.m7573h(r84, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null);
            String strM182306b = abstractC58276b.m182306b();
            interfaceC3048aMo12172C.mo12271u(-976572727);
            if (strM182306b == null) {
                modifierM6778d = r84;
            } else {
                objectRef.f160328d = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                objectRef2.f160328d = C1998d1.m7352o(r84, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
                modifierM6778d = C1882e.m6778d(r84, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            String strM182306b2 = abstractC58276b.m182306b();
            interfaceC3048aMo12172C.mo12271u(-748996259);
            if (strM182306b2 != null) {
                C18452r.m46347a(r84, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            c58282h2 = c58282h;
            C1997d0.m7318a(modifierM7350m, c2008g.m7424e(), c2008g.m7421b(), 0, 0, null, C76975c.m241308e(904884390, true, new c(c58282h2, abstractC58276b, objectRef, objectRef2, tracking, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573296, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: br2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6921f.m29718j(abstractC58276b, c58282h2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m29718j(AbstractC58276b abstractC58276b, C58282h c58282h, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29717i(abstractC58276b, c58282h, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m29719k(final InterfaceC6925j interfaceC6925j, @NotNull final ShoppingSearchCriteriaInput searchCriteria, @NotNull final C58282h viewModel, @NotNull final Function0<Unit> onDoneClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDoneClick, "onDoneClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1835534219);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC6925j) : interfaceC3048aMo12172C.mo12203Q(interfaceC6925j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchCriteria) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDoneClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1835534219, i15, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.ShoppingSortAndFilterBottomBar (ShoppingSortAndFilterFooter.kt:55)");
            }
            m29713e(interfaceC6925j, searchCriteria, viewModel, interfaceC3048aMo12172C, i15 & 1022);
            m29717i(viewModel.m182374d4().getValue(), viewModel, onDoneClick, interfaceC3048aMo12172C, (i15 >> 3) & 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: br2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6921f.m29720l(interfaceC6925j, searchCriteria, viewModel, onDoneClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m29720l(InterfaceC6925j interfaceC6925j, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, C58282h c58282h, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29719k(interfaceC6925j, shoppingSearchCriteriaInput, c58282h, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final boolean m29723o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-417524320);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-417524320, i14, -1, "com.eg.shareduicomponents.sortandfilter.dynamicfooter.isKeyboardOpen (ShoppingSortAndFilterFooter.kt:247)");
        }
        boolean z14 = C2007f2.m7414b(InterfaceC2064y1.INSTANCE, interfaceC3048a, 6).mo7242b((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())) > 0;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: p */
    public static final void m29724p(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, List<UisPrimeMessages.UisPrimeMessage> list) {
        String rawValue;
        if (clientSideAnalytics != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
                rawValue = vr0.f205000g.getRawValue();
            }
            Map<String, String> mapM59950a = list != null ? C20539a.m59950a(list) : null;
            if (mapM59950a == null) {
                mapM59950a = C41077t.m123590j();
            }
            interfaceC74590v.trackEvent(referrerId, linkName, rawValue, mapM59950a);
        }
    }
}
