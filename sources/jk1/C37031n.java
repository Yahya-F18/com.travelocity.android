package jk1;

import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.components.core.composables.C18471y0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.InterfaceC57374c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p176dc.AffiliateTravelerShopQuery;
import p237fc.AffiliatesTypeaheadClientSideSearchableSource;
import p237fc.AffiliatesTypeaheadSelectableBasicOption;
import p237fc.AffiliatesTypeaheadSelectableOptionData;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import tk1.C72895b;
import tk1.DestinationFilterPayload;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateTravellerDestinationFilter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aI\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0014\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001ac\u0010\u001d\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!¨\u0006'²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u0012\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020\"8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ldc/a$a;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "w", "(Ldc/a$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", TextNodeElement.JSON_PROPERTY_TEXT, "sectionTitle", "Ljk1/o;", "viewModel", "Lvj0/d;", "signalProvider", "z", "(Ljava/lang/String;Ln0/i1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljk1/o;Lvj0/d;Landroidx/compose/runtime/a;II)V", "title", "hint", "G", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Lfc/i4$a;", UrlParamsAndKeys.optionsParam, "placeHolder", "", "maxCount", "emptyResultsPlaceHolder", "n", "(Ljava/util/List;Ljk1/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ln0/i1;Lvj0/d;Landroidx/compose/runtime/a;I)V", "it", "H", "(Lvj0/d;Lfc/i4$a;)V", "", "showTypeaheadScreen", "Lod3/d;", "items", "showLoading", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk1.n */
/* loaded from: classes18.dex */
public final class C37031n {

    /* compiled from: AffiliateTravellerDestinationFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.destinationFilter.AffiliateTravellerDestinationFilterKt$AffiliateShopTypeAheadFilterSheet$1$1", m123675f = "AffiliateTravellerDestinationFilter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jk1.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f142062d;

        /* renamed from: e */
        public final /* synthetic */ C37032o f142063e;

        /* renamed from: f */
        public final /* synthetic */ List<AffiliatesTypeaheadClientSideSearchableSource.Option> f142064f;

        /* renamed from: g */
        public final /* synthetic */ String f142065g;

        /* renamed from: h */
        public final /* synthetic */ String f142066h;

        /* renamed from: i */
        public final /* synthetic */ String f142067i;

        /* renamed from: j */
        public final /* synthetic */ int f142068j;

        /* renamed from: k */
        public final /* synthetic */ String f142069k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C37032o c37032o, List<AffiliatesTypeaheadClientSideSearchableSource.Option> list, String str, String str2, String str3, int i14, String str4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f142063e = c37032o;
            this.f142064f = list;
            this.f142065g = str;
            this.f142066h = str2;
            this.f142067i = str3;
            this.f142068j = i14;
            this.f142069k = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f142063e, this.f142064f, this.f142065g, this.f142066h, this.f142067i, this.f142068j, this.f142069k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f142062d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f142063e.m110620A3(this.f142064f);
            this.f142063e.m110636y3(this.f142065g);
            this.f142063e.m110621B3(this.f142066h);
            this.f142063e.m110635x3(this.f142067i);
            this.f142063e.m110637z3(this.f142068j);
            this.f142063e.m110622C3(this.f142069k);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateTravellerDestinationFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.destinationFilter.AffiliateTravellerDestinationFilterKt$AffiliateShopTypeAheadFilterSheet$5$1$1", m123675f = "AffiliateTravellerDestinationFilter.kt", m123676l = {221}, m123677m = "invokeSuspend")
    /* renamed from: jk1.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f142070d;

        /* renamed from: e */
        public final /* synthetic */ C37032o f142071e;

        /* renamed from: f */
        public final /* synthetic */ String f142072f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C37032o c37032o, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f142071e = c37032o;
            this.f142072f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f142071e, this.f142072f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f142070d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f142070d = 1;
                if (C84143y0.m264760b(500L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f142071e.m110625F3(this.f142072f);
            this.f142071e.m110632u3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m110586A(InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m110587B(InterfaceC53449i1 interfaceC53449i1, InterfaceC77835d interfaceC77835d) {
        interfaceC53449i1.setValue("");
        interfaceC77835d.publish(new C72895b("AffiliateTravelerShopFilter", new DestinationFilterPayload(false, null)));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m110588C(C37032o c37032o) {
        c37032o.m110624E3();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m110589D(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m110590E(String str, InterfaceC53449i1 interfaceC53449i1, String str2, Modifier modifier, C37032o c37032o, InterfaceC77835d interfaceC77835d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110619z(str, interfaceC53449i1, str2, modifier, c37032o, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m110591F(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final String m110592G(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        return str + ", " + str2;
    }

    /* renamed from: H */
    public static final void m110593H(InterfaceC77835d interfaceC77835d, AffiliatesTypeaheadClientSideSearchableSource.Option option) {
        AffiliatesTypeaheadSelectableBasicOption.Data data;
        AffiliatesTypeaheadSelectableOptionData affiliatesTypeaheadSelectableOptionData;
        AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption = option.getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
        interfaceC77835d.publish(new C72895b("AffiliateTravelerShopFilter", new DestinationFilterPayload(true, (affiliatesTypeaheadSelectableBasicOption == null || (data = affiliatesTypeaheadSelectableBasicOption.getData()) == null || (affiliatesTypeaheadSelectableOptionData = data.getAffiliatesTypeaheadSelectableOptionData()) == null) ? null : affiliatesTypeaheadSelectableOptionData.getAffiliatesTravelShopDestinationData())));
    }

    /* renamed from: n */
    public static final void m110607n(final List<AffiliatesTypeaheadClientSideSearchableSource.Option> list, C37032o c37032o, final String str, final String str2, final String str3, final int i14, final String str4, final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC77835d interfaceC77835d, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        String str5;
        String str6;
        int i17;
        int i18;
        int i19;
        InterfaceC84103o0 interfaceC84103o0;
        InterfaceC3048a.Companion companion;
        Unit unit;
        int i24;
        InterfaceC3048a interfaceC3048a2;
        final C37032o c37032o2 = c37032o;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(400193329);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c37032o2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            str5 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str5) ? 256 : 128;
        } else {
            str5 = str;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            str6 = str3;
            i16 |= interfaceC3048aMo12172C.mo12268t(str6) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            str6 = str3;
        }
        if ((196608 & i15) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 131072 : 65536;
        } else {
            i17 = i14;
        }
        if ((i15 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str4) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 67108864 : 33554432;
        }
        if ((i16 & 38347923) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(400193329, i16, -1, "com.eg.shareduicomponents.affiliate.destinationFilter.AffiliateShopTypeAheadFilterSheet (AffiliateTravellerDestinationFilter.kt:177)");
            }
            interfaceC3048aMo12172C.mo12271u(-1249616802);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = c37032o2.m110630s3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1249615073);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = c37032o2.m110631t3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1<String> inputValue = c37032o2.getInputValue();
            interfaceC3048aMo12172C.mo12271u(-1249611780);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = c37032o2.m110629r3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O4 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O4).getCoroutineScope();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1249607982);
            int i25 = i16 & 7168;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c37032o2) | interfaceC3048aMo12172C.mo12203Q(list) | ((i16 & 896) == 256) | (i25 == 2048) | ((i16 & 3670016) == 1048576) | ((458752 & i16) == 131072) | ((57344 & i16) == 16384);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion2.m12453a()) {
                i18 = i16;
                i19 = i25;
                interfaceC84103o0 = coroutineScope;
                companion = companion2;
                int i26 = i17;
                unit = unit2;
                i24 = 1;
                a aVar = new a(c37032o2, list, str5, str2, str4, i26, str6, null);
                c37032o2 = c37032o2;
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O5 = aVar;
            } else {
                i18 = i16;
                interfaceC84103o0 = coroutineScope;
                i19 = i25;
                companion = companion2;
                unit = unit2;
                i24 = 1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O5, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AffiliateTravellerTypeAheadSheet");
            interfaceC3048aMo12172C.mo12271u(-1249595918);
            int i27 = i19 == 2048 ? i24 : 0;
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (i27 != 0 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: jk1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37031n.m110611r(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O6, i24, null);
            List<EGDSTypeaheadList> listM110609p = m110609p(interfaceC53449i13);
            int i28 = i24;
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributesM110627p3 = c37032o2.m110627p3();
            boolean zM110608o = m110608o(interfaceC53449i12);
            boolean zM110610q = m110610q(interfaceC53449i14);
            String value = inputValue.getValue();
            if (value == null) {
                value = "";
            }
            String str7 = value;
            interfaceC3048aMo12172C.mo12271u(-1249587881);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c37032o2);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function0() { // from class: jk1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37031n.m110612s(c37032o2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            Function0 function0 = (Function0) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1249585541);
            int i29 = (interfaceC3048aMo12172C.mo12203Q(c37032o2) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 1 : 0) | ((29360128 & i18) == 8388608 ? i28 : 0);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (i29 != 0 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: jk1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37031n.m110613t(c37032o2, interfaceC77835d, interfaceC53449i1, (InterfaceC57374c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            Function1 function1 = (Function1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1249562498);
            final InterfaceC84103o0 interfaceC84103o02 = interfaceC84103o0;
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(inputValue) | interfaceC3048aMo12172C.mo12203Q(c37032o2) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o02);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function1() { // from class: jk1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37031n.m110614u(inputValue, c37032o2, interfaceC84103o02, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18471y0.m46530c(listM110609p, eGDSTypeaheadDefaultAttributesM110627p3, function0, null, function1, modifierM241498f, null, zM110608o, false, (Function1) objMo12199O9, zM110610q, str7, null, true, false, interfaceC3048a2, 3072, 3072, 20800);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jk1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37031n.m110615v(list, c37032o2, str, str2, str3, i14, str4, interfaceC53449i1, interfaceC77835d, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final boolean m110608o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final List<EGDSTypeaheadList> m110609p(InterfaceC53449i1<List<EGDSTypeaheadList>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final boolean m110610q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final Unit m110611r(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m110612s(C37032o c37032o) {
        c37032o.m110633v3();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m110613t(C37032o c37032o, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, InterfaceC57374c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c37032o.m110634w3();
        AffiliatesTypeaheadClientSideSearchableSource.Option optionM110628q3 = c37032o.m110628q3(it.getText());
        if (optionM110628q3 != null) {
            m110593H(interfaceC77835d, optionM110628q3);
            AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption = optionM110628q3.getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
            if (affiliatesTypeaheadSelectableBasicOption != null) {
                String title = affiliatesTypeaheadSelectableBasicOption.getTitle();
                if (title == null) {
                    title = "";
                }
                String subTitle = affiliatesTypeaheadSelectableBasicOption.getSubTitle();
                List listM123530q = C41063f.m123530q(title, subTitle != null ? subTitle : "");
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM123530q) {
                    if (!StringsKt.m130339n0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                interfaceC53449i1.setValue(CollectionsKt.m123302E0(arrayList, ", ", null, null, 0, null, null, 62, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m110614u(InterfaceC53449i1 interfaceC53449i1, C37032o c37032o, InterfaceC84103o0 interfaceC84103o0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        c37032o.showLoading();
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c37032o, it, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m110615v(List list, C37032o c37032o, String str, String str2, String str3, int i14, String str4, InterfaceC53449i1 interfaceC53449i1, InterfaceC77835d interfaceC77835d, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110607n(list, c37032o, str, str2, str3, i14, str4, interfaceC53449i1, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110616w(@org.jetbrains.annotations.NotNull final p176dc.AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jk1.C37031n.m110616w(dc.a$a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final C37032o m110617x(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C37032o();
    }

    /* renamed from: y */
    public static final Unit m110618y(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110616w(affiliatesTravelerShopDetails, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015f  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110619z(final java.lang.String r31, final kotlin.InterfaceC53449i1<java.lang.String> r32, java.lang.String r33, final androidx.compose.p019ui.Modifier r34, final jk1.C37032o r35, final vj0.InterfaceC77835d r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jk1.C37031n.m110619z(java.lang.String, n0.i1, java.lang.String, androidx.compose.ui.Modifier, jk1.o, vj0.d, androidx.compose.runtime.a, int, int):void");
    }
}
