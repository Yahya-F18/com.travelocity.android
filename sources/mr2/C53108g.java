package mr2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18471y0;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import du3.C23268a;
import ie.TypeaheadInfo;
import ie.TypeaheadMultiSelect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp2.C37754d;
import jp2.C37758h;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.C73824t;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import n10.EgdsSearchFormSelectedLocation;
import n10.TypeaheadInfoFragment;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EmptyResultAttributes;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import p813zj.ShoppingTextInputField;
import qp2.C62888b;
import qp2.C62889c;
import qp2.C62890d;
import qp2.C62891e;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74571c;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyTypeAheadSearch.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzj/wb;", "textInputField", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "repository", "Lkotlin/Function1;", "Lfp2/l2;", "", "eventHandler", "g", "(Landroidx/compose/ui/Modifier;Lzj/wb;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "contextInput", "Lfp2/m2;", "n", "(Lmd0/u40;Lzj/wb;)Lfp2/m2;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mr2.g */
/* loaded from: classes2.dex */
public final class C53108g {

    /* compiled from: PropertyTypeAheadSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.typeahead.PropertyTypeAheadSearchKt$PropertyTypeAheadSearch$1$1", m123675f = "PropertyTypeAheadSearch.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mr2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212965d;

        /* renamed from: e */
        public final /* synthetic */ C37754d f212966e;

        /* renamed from: f */
        public final /* synthetic */ Context f212967f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C37754d c37754d, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f212966e = c37754d;
            this.f212967f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f212966e, this.f212967f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212965d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C37754d c37754d = this.f212966e;
            Resources resources = this.f212967f.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            c37754d.m113066t3(true, resources);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m166721g(Modifier modifier, @NotNull final ShoppingTextInputField textInputField, TypeAheadRepository typeAheadRepository, @NotNull final Function1<? super AbstractC27767l2, Unit> eventHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        final TypeAheadRepository typeAheadRepository2;
        TypeAheadRepository typeAheadRepository3;
        InterfaceC57374c next;
        TypeAheadRepository typeAheadRepository4 = typeAheadRepository;
        Intrinsics.checkNotNullParameter(textInputField, "textInputField");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1526687638);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(textInputField) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(typeAheadRepository4) : interfaceC3048aMo12172C.mo12203Q(typeAheadRepository4) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eventHandler) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
            typeAheadRepository2 = typeAheadRepository4;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (i18 != 0) {
                typeAheadRepository4 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1526687638, i16, -1, "com.eg.shareduicomponents.sortandfilter.typeahead.PropertyTypeAheadSearch (PropertyTypeAheadSearch.kt:38)");
            }
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            InterfaceC74571c interfaceC74571c = (InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I());
            interfaceC3048aMo12172C.mo12271u(-1300104714);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(textInputField);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                TypeaheadData typeaheadDataM166728n = m166728n(contextInputM209675E, textInputField);
                TypeAheadRepository typeAheadRepository5 = typeAheadRepository4 == null ? new TypeAheadRepository(interfaceC74571c) : typeAheadRepository4;
                Lazy lazyM122956b = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: mr2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53108g.m166722h();
                    }
                });
                ShoppingTextInputField.TypeaheadInfo typeaheadInfo = textInputField.getTypeaheadInfo();
                C37754d c37754d = new C37754d(typeaheadDataM166728n, typeAheadRepository5, lazyM122956b, false, typeaheadInfo != null ? typeaheadInfo.getTypeaheadInfo() : null, abstractC74583o, null, null, null, 448, null);
                interfaceC3048aMo12172C.mo12187I(c37754d);
                objMo12199O = c37754d;
            }
            final C37754d c37754d2 = (C37754d) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1300081423);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c37754d2) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c37754d2, context, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            SnapshotStateList<InterfaceC57374c> snapshotStateListM113064r3 = c37754d2.m113064r3();
            List<EGDSTypeaheadList> listM232876h = C73824t.m232876h(c37754d2.getTypeaheadData().m82738s().getValue());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM232876h, 10));
            for (EGDSTypeaheadList eGDSTypeaheadList : listM232876h) {
                List<EGDSTypeaheadListItem> listM179181f = eGDSTypeaheadList.m179181f();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM179181f) {
                    EGDSTypeaheadListItem eGDSTypeaheadListItem = (EGDSTypeaheadListItem) obj;
                    Iterator<InterfaceC57374c> it = snapshotStateListM113064r3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            typeAheadRepository3 = typeAheadRepository4;
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            typeAheadRepository3 = typeAheadRepository4;
                            if (Intrinsics.m123810e(eGDSTypeaheadListItem.getText(), next.getText())) {
                                break;
                            } else {
                                typeAheadRepository4 = typeAheadRepository3;
                            }
                        }
                    }
                    if (next == null) {
                        arrayList2.add(obj);
                    }
                    typeAheadRepository4 = typeAheadRepository3;
                }
                arrayList.add(EGDSTypeaheadList.m179176b(eGDSTypeaheadList, null, arrayList2, 0, null, null, 29, null));
                typeAheadRepository4 = typeAheadRepository4;
            }
            TypeAheadRepository typeAheadRepository6 = typeAheadRepository4;
            String placeholder = textInputField.getPlaceholder();
            String str = placeholder == null ? "" : placeholder;
            String label = textInputField.getLabel();
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes = new EGDSTypeaheadDefaultAttributes(str, "", label == null ? "" : label, null, new EmptyResultAttributes(C18515R.drawable.icon__search, c37754d2.getTypeaheadData().getEmptyResultsPlaceholder(), c37754d2.getTypeaheadData().getEmptyResultsPrimary(), c37754d2.getTypeaheadData().getEmptyResultsSecondary()), 8, null);
            List<EGDSTypeaheadList> listM232876h2 = c37754d2.getInputValue().getValue().length() == 0 ? C73824t.m232876h(c37754d2.getDefaultItems().getValue()) : C41063f.m123527n();
            interfaceC3048aMo12172C.mo12271u(-1300022930);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c37754d2) | interfaceC3048aMo12172C.mo12203Q(textInputField);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: mr2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C53108g.m166727m(c37754d2, textInputField, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier4, false, (Function1) objMo12199O3, 1, null);
            String value = c37754d2.getInputValue().getValue();
            interfaceC3048aMo12172C.mo12271u(-1300035449);
            int i19 = i16 & 7168;
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c37754d2) | (i19 == 2048);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: mr2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53108g.m166723i(c37754d2, eventHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1300017244);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c37754d2) | (i19 == 2048) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: mr2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C53108g.m166724j(c37754d2, eventHandler, context, (InterfaceC57374c) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1300011281);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c37754d2) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function1() { // from class: mr2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C53108g.m166725k(c37754d2, context, (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18471y0.m46530c(arrayList, eGDSTypeaheadDefaultAttributes, function0, null, function1, modifierM241498f, listM232876h2, true, false, (Function1) objMo12199O6, false, value, null, false, false, interfaceC3048a2, 12585984, 0, 29952);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
            typeAheadRepository2 = typeAheadRepository6;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mr2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C53108g.m166726l(modifier3, textInputField, typeAheadRepository2, eventHandler, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final C62891e m166722h() {
        return new C62891e(new C62890d(C62888b.f250853a.m195805c(), new C62889c()));
    }

    /* renamed from: i */
    public static final Unit m166723i(C37754d c37754d, Function1 function1) {
        c37754d.onInputChanged("");
        function1.invoke(new AbstractC27767l2.d(c37754d.getInputValue().getValue().length() == 0));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m166724j(C37754d c37754d, Function1 function1, Context context, InterfaceC57374c typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.onItemClick(typeaheadItem, function1, resources);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m166725k(C37754d c37754d, Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c37754d.onInputChanged(it);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.m113066t3(false, resources);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m166726l(Modifier modifier, ShoppingTextInputField shoppingTextInputField, TypeAheadRepository typeAheadRepository, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166721g(modifier, shoppingTextInputField, typeAheadRepository, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m166727m(C37754d c37754d, ShoppingTextInputField shoppingTextInputField, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String value = c37754d.getInputValue().getValue();
        if (value.length() == 0 && (value = shoppingTextInputField.getPlaceholder()) == null) {
            value = "";
        }
        C77035t.m241632d0(semantics, value);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final TypeaheadData m166728n(ContextInput contextInput, ShoppingTextInputField shoppingTextInputField) {
        String selectedItemHeading;
        TypeaheadInfo.TypeaheadMultiSelect typeaheadMultiSelect;
        TypeaheadMultiSelect typeaheadMultiSelect2;
        AbstractC46506w0<String> abstractC46506w0M148365d;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        ShoppingTextInputField.TypeaheadInfo typeaheadInfo = shoppingTextInputField.getTypeaheadInfo();
        ArrayList arrayList = null;
        TypeaheadInfo typeaheadInfo2 = typeaheadInfo != null ? typeaheadInfo.getTypeaheadInfo() : null;
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        String str = strM146515a == null ? "" : strM146515a;
        String strM146515a2 = (identityInputM146515a == null || (abstractC46506w0M148365d = identityInputM146515a.m148365d()) == null) ? null : abstractC46506w0M148365d.m146515a();
        String str2 = strM146515a2 == null ? "" : strM146515a2;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String placeholder = shoppingTextInputField.getPlaceholder();
        String str3 = placeholder == null ? "" : placeholder;
        String emptyResultsPlaceholder = typeaheadInfo2 != null ? typeaheadInfo2.getEmptyResultsPlaceholder() : null;
        String str4 = emptyResultsPlaceholder == null ? "" : emptyResultsPlaceholder;
        TypeaheadInfoFragment typeaheadInfoFragmentM113078a = typeaheadInfo2 != null ? C37758h.m113078a(typeaheadInfo2) : null;
        if (typeaheadInfo2 == null || (typeaheadMultiSelect = typeaheadInfo2.getTypeaheadMultiSelect()) == null || (typeaheadMultiSelect2 = typeaheadMultiSelect.getTypeaheadMultiSelect()) == null || (selectedItemHeading = typeaheadMultiSelect2.getSelectedItemHeading()) == null) {
            selectedItemHeading = TypeaheadConstants.SELECTED_ITEM_TITLE;
        }
        String str5 = selectedItemHeading;
        List<ShoppingTextInputField.MultiSelection> listM276284i = shoppingTextInputField.m276284i();
        if (listM276284i != null) {
            List<ShoppingTextInputField.MultiSelection> list = listM276284i;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ShoppingTextInputField.MultiSelection multiSelection : list) {
                arrayList.add(new EgdsSearchFormSelectedLocation(multiSelection.getText(), multiSelection.getValue()));
            }
        }
        return new TypeaheadData(str, str2, siteId, locale, str3, "", null, null, null, typeaheadInfoFragmentM113078a, null, null, false, null, false, false, str5, str4, null, null, false, false, null, null, arrayList, false, false, false, false, null, 1056767424, null);
    }
}
