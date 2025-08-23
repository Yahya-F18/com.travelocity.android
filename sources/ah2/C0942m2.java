package ah2;

import ah2.C0942m2;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expediagroup.egds.tokens.C18518c;
import gh2.C30108w3;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p449nk.ProductLocationQuery;
import rf2.AbstractC65356c0;
import tm2.AbstractC73759z;

/* compiled from: ProductLocationWrapper.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ar\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001ad\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnk/b$b;", "data", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "mapConfiguration", "Lmd0/jx2;", "productIdentifierInput", "", "isTabletMode", "Lkotlin/Function1;", "Lrf2/c0;", "Lkotlin/ParameterName;", "name", "propertyInteraction", "", "Lkotlin/Function0;", "onMapClicked", "h", "(Landroidx/compose/ui/Modifier;Lnk/b$b;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lmd0/jx2;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "propertyId", "Lmd0/w23;", "searchCriteria", "requestedFrom", "toolbarNavIconDescription", "onCloseClicked", "p", "(Ljava/lang/String;Lmd0/w23;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "requestFrom", "s", "(Lmd0/w23;Ljava/lang/String;)Lmd0/w23;", "showReviewsOverlay", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.m2 */
/* loaded from: classes19.dex */
public final class C0942m2 {

    /* compiled from: ProductLocationWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah2.m2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f4634d;

        /* renamed from: e */
        public final /* synthetic */ String f4635e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f4636f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4637g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1<? super AbstractC65356c0, Unit> function1) {
            this.f4634d = contextInput;
            this.f4635e = str;
            this.f4636f = propertySearchCriteriaInput;
            this.f4637g = function1;
        }

        /* renamed from: h */
        public static final Unit m2919h(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC65356c0.PropertySummaryExternalLaunchUrlEvent(it));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m2920g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(331186897, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.ProductUGCReviewsOverlay.<anonymous> (ProductLocationWrapper.kt:93)");
            }
            ContextInput contextInput = this.f4634d;
            String str = this.f4635e;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.f4636f;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-852307307);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f4637g);
            final Function1<AbstractC65356c0, Unit> function1 = this.f4637g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ah2.l2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0942m2.a.m2919h(function1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30108w3.m89780g0(contextInput, str, propertySearchCriteriaInput, modifierM7350m, (Function1) objMo12199O, null, null, null, interfaceC3048a, 0, 224);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2920g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0181  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2906h(androidx.compose.p019ui.Modifier r63, final p449nk.ProductLocationQuery.Data r64, com.expedia.android.maps.api.configuration.EGMapConfiguration r65, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r66, final boolean r67, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r68, kotlin.jvm.functions.Function0<kotlin.Unit> r69, androidx.compose.runtime.InterfaceC3048a r70, final int r71, final int r72) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0942m2.m2906h(androidx.compose.ui.Modifier, nk.b$b, com.expedia.android.maps.api.configuration.EGMapConfiguration, md0.jx2, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m2907i(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m2908j(InterfaceC53449i1 interfaceC53449i1) {
        m2912n(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m2909k(Modifier modifier, ProductLocationQuery.Data data, EGMapConfiguration eGMapConfiguration, ProductIdentifierInput productIdentifierInput, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2906h(modifier, data, eGMapConfiguration, productIdentifierInput, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m2910l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m2911m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m2912n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m2913o(Function0 function0, InterfaceC53449i1 interfaceC53449i1, AbstractC73759z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC73759z.b) {
            function0.invoke();
        } else if (it instanceof AbstractC73759z.HighlightLinkClickedEvent) {
            m2912n(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2914p(@org.jetbrains.annotations.NotNull final java.lang.String r13, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, java.lang.String r16, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0942m2.m2914p(java.lang.String, md0.w23, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m2915q(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m2916r(String str, PropertySearchCriteriaInput propertySearchCriteriaInput, String str2, String str3, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2914p(str, propertySearchCriteriaInput, str2, str3, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: s */
    public static final PropertySearchCriteriaInput m2917s(@NotNull PropertySearchCriteriaInput searchCriteria, @NotNull String requestFrom) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        List listM123533t = C41063f.m123533t(new SelectedValueInput("requestFrom", requestFrom));
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            listM123533t.addAll(listM146515a);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return PropertySearchCriteriaInput.m161534b(searchCriteria, null, companion.m146519c(shoppingSearchCriteriaInputM146515a != null ? ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, null, null, null, companion.m146519c(listM123533t), 15, null) : null), 1, null);
    }
}
