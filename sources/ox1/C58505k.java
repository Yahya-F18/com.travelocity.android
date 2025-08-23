package ox1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18471y0;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadData;
import du3.C23268a;
import ix1.C35717a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lx1.AbstractC45586a;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EmptyResultAttributes;
import od3.InterfaceC57374c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import px1.C61537b;
import rz2.C66903q;
import tz2.InterfaceC74571c;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTypeaheadComponent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a=\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aY\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012²\u0006\u000e\u0010\u000e\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Llx1/a;", "", "eventHandler", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "typeaheadData", "", "supportPlayback", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;ZLandroidx/compose/runtime/a;II)V", "Lpx1/b;", "viewModel", "showTypeAhead", "modifyShowTypeAhead", "m", "(Landroidx/compose/ui/Modifier;Lpx1/b;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ox1.k */
/* loaded from: classes18.dex */
public final class C58505k {

    /* compiled from: DealsTypeaheadComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.location.DealsTypeaheadComponentKt$DealsTypeaheadComponent$1$1", m123675f = "DealsTypeaheadComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ox1.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f232680d;

        /* renamed from: e */
        public final /* synthetic */ C61537b f232681e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C61537b c61537b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f232681e = c61537b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f232681e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f232680d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f232681e.m192155s3(true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: h */
    public static final void m182859h(Modifier modifier, @NotNull final Function1<? super AbstractC45586a, Unit> eventHandler, @NotNull final DealsTypeaheadData typeaheadData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1915244558);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eventHandler) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(typeaheadData) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1915244558, i16, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.location.DealsTypeaheadComponent (DealsTypeaheadComponent.kt:27)");
            }
            InterfaceC74571c interfaceC74571c = (InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I());
            Object typeaheadInfoFragment = typeaheadData.getTypeaheadInfoFragment();
            interfaceC3048aMo12172C.mo12271u(569068790);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(typeaheadInfoFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C61537b(typeaheadData, C35717a.f136741a.m106861c(interfaceC74571c), z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C61537b c61537b = (C61537b) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(569078903);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c61537b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c61537b, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(569081630);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM182860i = m182860i(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(569090163);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ox1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58505k.m182862k(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier3 = modifier;
            m182864m(modifier3, c61537b, typeaheadData, eventHandler, zM182860i, (Function1) objMo12199O4, interfaceC3048aMo12172C, (i16 & 14) | 196608 | (i16 & 896) | ((i16 << 6) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ox1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58505k.m182863l(modifier2, eventHandler, typeaheadData, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final boolean m182860i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m182861j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m182862k(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m182861j(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m182863l(Modifier modifier, Function1 function1, DealsTypeaheadData dealsTypeaheadData, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m182859h(modifier, function1, dealsTypeaheadData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m182864m(Modifier modifier, final C61537b c61537b, final DealsTypeaheadData dealsTypeaheadData, final Function1<? super AbstractC45586a, Unit> function1, final boolean z14, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1882234306);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(c61537b) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(dealsTypeaheadData) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            z15 = z14;
        } else {
            z15 = z14;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1882234306, i16, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.location.DealsTypeaheadUiHelper (DealsTypeaheadComponent.kt:61)");
            }
            List<EGDSTypeaheadList> value = c61537b.getTypeaheadData().getSuggestions().getValue();
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes = new EGDSTypeaheadDefaultAttributes(dealsTypeaheadData.getTextFieldPlaceHolder(), "", "", null, new EmptyResultAttributes(C18515R.drawable.icon__search, dealsTypeaheadData.getEmptyResultsPlaceholder(), dealsTypeaheadData.getEmptyResultsPrimary(), ""), 8, null);
            List<EGDSTypeaheadList> value2 = c61537b.getInputValue().getValue().length() == 0 ? c61537b.getDefaultItems().getValue() : C41063f.m123527n();
            interfaceC3048aMo12172C.mo12271u(2130508904);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c61537b) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ox1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58505k.m182865n(c61537b, dealsTypeaheadData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier4, false, (Function1) objMo12199O, 1, null);
            String value3 = c61537b.getInputValue().getValue();
            boolean zBooleanValue = c61537b.isGoogle().getValue().booleanValue();
            interfaceC3048aMo12172C.mo12271u(2130496861);
            int i18 = i16 & 7168;
            int i19 = i16 & 458752;
            boolean zMo12203Q2 = (i19 == 131072) | (i18 == 2048) | interfaceC3048aMo12172C.mo12203Q(c61537b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ox1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58505k.m182866o(function1, c61537b, function12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2130515090);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c61537b) | (i18 == 2048) | (i19 == 131072);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ox1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58505k.m182867p(c61537b, function1, function12, (InterfaceC57374c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function13 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2130523022);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c61537b);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ox1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58505k.m182868q(c61537b, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18471y0.m46530c(value, eGDSTypeaheadDefaultAttributes, function0, null, function13, modifierM241498f, value2, z15, zBooleanValue, (Function1) objMo12199O4, false, value3, null, true, false, interfaceC3048a2, ((i16 << 9) & 29360128) | 3072, 27648, 5120);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ox1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58505k.m182869r(modifier3, c61537b, dealsTypeaheadData, function1, z14, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m182865n(C61537b c61537b, DealsTypeaheadData dealsTypeaheadData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String value = c61537b.getInputValue().getValue();
        if (value.length() == 0) {
            value = dealsTypeaheadData.getTextFieldPlaceHolder();
        }
        C77035t.m241632d0(semantics, value);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m182866o(Function1 function1, C61537b c61537b, Function1 function12) {
        function1.invoke(new AbstractC45586a.b(c61537b.getInputValue().getValue().length() == 0));
        function12.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m182867p(C61537b c61537b, Function1 function1, Function1 function12, InterfaceC57374c typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        c61537b.m192157u3(typeaheadItem, function1);
        function12.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m182868q(C61537b c61537b, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c61537b.onInputChanged(it);
        c61537b.m192155s3(false);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m182869r(Modifier modifier, C61537b c61537b, DealsTypeaheadData dealsTypeaheadData, Function1 function1, boolean z14, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m182864m(modifier, c61537b, dealsTypeaheadData, function1, z14, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
