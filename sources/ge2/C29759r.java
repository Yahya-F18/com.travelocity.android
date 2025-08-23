package ge2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import cd3.AbstractC7990d;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import he2.C31971a;
import he2.EnumC31972b;
import he2.EnumC31973c;
import id2.C34064a0;
import id2.C34076g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C20482l0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import re.CompareMediaRowFragment;
import rz2.C66903q;
import s30.TripsToast;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tq2.C73982j1;
import tz2.AbstractC74583o;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import yq2.AbstractC85947a;
import yq2.C85950d;
import za3.C87006f;

/* compiled from: CompareStateM1.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001c\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aZ\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*\u001a'\u0010/\u001a\u00020\r2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100¨\u00065²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u00103\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lge2/c0;", "viewModel", "Lid2/g0;", "m2BottomSheetViewModel", "Lmd0/w23;", "searchCriteriaInput", "", "isLoggedIn", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "y", "(Lge2/c0;Lid2/g0;Lmd0/w23;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lyq2/d;", "compareTableViewModel", "Lkotlin/Function0;", "onDismiss", "refreshQuery", "u", "(Lge2/c0;Lyq2/d;Lmd0/w23;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "K", "(Lge2/c0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/k;", "Lre/di;", "item", "p", "(Landroidx/compose/foundation/layout/k;Lre/di;Lyq2/d;Landroidx/compose/runtime/a;I)V", "Lcd2/k;", "lodgingCardData", "onSuccess", "reDrawDialog", "W", "(Lcd2/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/material/h3;", "snackBarHostState", "O", "(Lyq2/d;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "isTableOpen", "U", "(ZZ)V", "Ltz2/u;", "telemetryProvider", "Lhe2/c;", "changeSource", "V", "(Ltz2/u;Lge2/c0;Lhe2/c;)V", "Lhe2/b;", "compareState", "showSpinner", "isSaveTripLoading", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.r */
/* loaded from: classes19.dex */
public final class C29759r {

    /* compiled from: CompareStateM1.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ge2.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f111019d;

        /* renamed from: e */
        public final /* synthetic */ C85950d f111020e;

        /* renamed from: f */
        public final /* synthetic */ boolean f111021f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f111022g;

        /* renamed from: h */
        public final /* synthetic */ C2749h3 f111023h;

        /* compiled from: CompareStateM1.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ge2.r$a$a, reason: collision with other inner class name */
        public static final class C89725a implements Function4<InterfaceC2021k, Object, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C85950d f111024d;

            public C89725a(C85950d c85950d) {
                this.f111024d = c85950d;
            }

            /* renamed from: a */
            public final void m88778a(InterfaceC2021k ShoppingCompareTable, Object item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ShoppingCompareTable, "$this$ShoppingCompareTable");
                Intrinsics.checkNotNullParameter(item, "item");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1859516804, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareTable.<anonymous>.<anonymous>.<anonymous> (CompareStateM1.kt:202)");
                }
                if (item instanceof CompareMediaRowFragment) {
                    C29759r.m88766p(ShoppingCompareTable, (CompareMediaRowFragment) item, this.f111024d, interfaceC3048a, (i14 & 14) | (CompareMediaRowFragment.f256384i << 3) | (C85950d.f354454v << 6));
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
                m88778a(interfaceC2021k, obj, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(C29729c0 c29729c0, C85950d c85950d, boolean z14, PropertySearchCriteriaInput propertySearchCriteriaInput, C2749h3 c2749h3) {
            this.f111019d = c29729c0;
            this.f111020e = c85950d;
            this.f111021f = z14;
            this.f111022g = propertySearchCriteriaInput;
            this.f111023h = c2749h3;
        }

        /* renamed from: a */
        public final void m88777a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(85932091, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareTable.<anonymous> (CompareStateM1.kt:194)");
            }
            C29729c0 c29729c0 = this.f111019d;
            C85950d c85950d = this.f111020e;
            boolean z14 = this.f111021f;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.f111022g;
            C2749h3 c2749h3 = this.f111023h;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int size = c29729c0.m88648G3().size();
            List<IndexedProperty> listM88648G3 = c29729c0.m88648G3();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88648G3, 10));
            Iterator<T> it = listM88648G3.iterator();
            while (it.hasNext()) {
                arrayList.add(((IndexedProperty) it.next()).getData().getId());
            }
            List listQ1 = CollectionsKt.m123352q1(arrayList);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1859516804, true, new C89725a(c85950d), interfaceC3048a, 54);
            int i15 = C85950d.f354454v;
            C73982j1.m233215p(size, c85950d, false, z14, propertySearchCriteriaInput, null, listQ1, null, interfaceC76973aM241308e, interfaceC3048a, (i15 << 3) | 100663296, 164);
            C29759r.m88737K(c29729c0, interfaceC3048a, 0);
            C29759r.m88741O(c85950d, c2749h3, interfaceC3048a, i15 | 48);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m88777a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareStateM1.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareStateM1Kt$PropertyDetailLoading$1$1", m123675f = "CompareStateM1.kt", m123676l = {MFADialogViewModel.CHALLENGE}, m123677m = "invokeSuspend")
    /* renamed from: ge2.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111025d;

        /* renamed from: e */
        public final /* synthetic */ C29729c0 f111026e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111027f;

        /* compiled from: CompareStateM1.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ge2.r$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f111028d;

            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f111028d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final Object m88779a(boolean z14, Continuation<? super Unit> continuation) {
                C29759r.m88739M(this.f111028d, z14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m88779a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C29729c0 c29729c0, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f111026e = c29729c0;
            this.f111027f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f111026e, this.f111027f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111025d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> interfaceC5625s0M88649H3 = this.f111026e.m88649H3();
                a aVar = new a(this.f111027f);
                this.f111025d = 1;
                if (interfaceC5625s0M88649H3.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CompareStateM1.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareStateM1Kt$SavePropertyEGDSSnackBar$1$1", m123675f = "CompareStateM1.kt", m123676l = {312}, m123677m = "invokeSuspend")
    /* renamed from: ge2.r$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111029d;

        /* renamed from: e */
        public final /* synthetic */ C85950d f111030e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f111031f;

        /* compiled from: CompareStateM1.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ge2.r$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C2749h3 f111032d;

            public a(C2749h3 c2749h3) {
                this.f111032d = c2749h3;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                if (str.length() <= 0) {
                    return Unit.f159932a;
                }
                Object objM10859e = C2749h3.m10859e(this.f111032d, str, null, EnumC2739f3.Short, continuation, 2, null);
                return objM10859e == C23268a.m68194g() ? objM10859e : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C85950d c85950d, C2749h3 c2749h3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f111030e = c85950d;
            this.f111031f = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f111030e, this.f111031f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111029d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0M269874B3 = this.f111030e.m269874B3();
                a aVar = new a(this.f111031f);
                this.f111029d = 1;
                if (interfaceC5605i0M269874B3.collect(aVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CompareStateM1.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge2.r$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f111033a;

        static {
            int[] iArr = new int[EnumC31972b.values().length];
            try {
                iArr[EnumC31972b.f120188d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31972b.f120189e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f111033a = iArr;
        }
    }

    /* renamed from: A */
    public static final C85950d m88727A(InterfaceC53449i1<C85950d> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final Unit m88728B(InterfaceC74589u interfaceC74589u, C29729c0 c29729c0) {
        C31971a c31971a = C31971a.f120182a;
        if (c31971a.m94674g()) {
            m88748V(interfaceC74589u, c29729c0, EnumC31973c.f120194f);
            c31971a.m94671d();
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m88729C(InterfaceC74589u interfaceC74589u, C29729c0 c29729c0, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        m88733G(interfaceC53449i1, true);
        m88748V(interfaceC74589u, c29729c0, EnumC31973c.f120192d);
        function1.invoke(new AbstractC7918j1.j(c29729c0.m88648G3()));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m88730D(C29729c0 c29729c0, InterfaceC74590v interfaceC74590v, boolean z14) {
        String referrerId;
        vr0 eventType;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        EgdsFullScreenDialog compareTableDialog = c29729c0.getCompareTableDialog();
        String rawValue = null;
        ClientSideAnalytics clientSideAnalytics = (compareTableDialog == null || (closeAnalytics = compareTableDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
            referrerId = "HOT.SR.PROPERTY.COMPARISON.modal.close";
        }
        String str = referrerId;
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null) {
            rawValue = eventType.getRawValue();
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName, rawValue, null, 8, null);
        C31971a.f120182a.m94672e(EnumC31972b.f120188d);
        m88747U(false, z14);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m88731E(C29729c0 c29729c0, C34076g0 c34076g0, PropertySearchCriteriaInput propertySearchCriteriaInput, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m88775y(c29729c0, c34076g0, propertySearchCriteriaInput, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final boolean m88732F(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: G */
    public static final void m88733G(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public static final Unit m88734H(final C29729c0 c29729c0, final InterfaceC53449i1 interfaceC53449i1, Function1 function1, final InterfaceC74589u interfaceC74589u, AbstractC85947a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC85947a.b) {
            m88733G(interfaceC53449i1, false);
            c29729c0.m88668a4(((AbstractC85947a.b) it).getIndex());
        } else if (it instanceof AbstractC85947a.c) {
            IndexedProperty indexedProperty = (IndexedProperty) CollectionsKt.m123365x0(c29729c0.m88648G3(), ((AbstractC85947a.c) it).getIndex());
            if (indexedProperty != null) {
                c29729c0.m88654M3().setValue(Boolean.TRUE);
                m88749W(indexedProperty.getData(), function1, new Function0() { // from class: ge2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29759r.m88735I(c29729c0);
                    }
                }, new Function0() { // from class: ge2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29759r.m88736J(c29729c0, interfaceC74589u, interfaceC53449i1);
                    }
                });
            }
        } else if (it instanceof AbstractC85947a.a) {
            C31971a.f120182a.m94672e(EnumC31972b.f120188d);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m88735I(C29729c0 c29729c0) {
        c29729c0.m88654M3().setValue(Boolean.FALSE);
        C31971a.f120182a.m94672e(EnumC31972b.f120188d);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m88736J(C29729c0 c29729c0, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1) {
        c29729c0.m88654M3().setValue(Boolean.FALSE);
        m88733G(interfaceC53449i1, false);
        m88748V(interfaceC74589u, c29729c0, EnumC31973c.f120193e);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m88737K(final C29729c0 c29729c0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1952091908);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c29729c0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1952091908, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.PropertyDetailLoading (CompareStateM1.kt:225)");
            }
            interfaceC3048aMo12172C.mo12271u(-42311479);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-42309315);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(c29729c0, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(c29729c0, (Function2) objMo12199O2, interfaceC3048aMo12172C, i16);
            C18422e0.m45865a(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C71323b.m223039a(C18515R.color.card__background_color, interfaceC3048aMo12172C, 0), null, 2, null), AbstractC68185j.c.f272777i, m88738L(interfaceC53449i1), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j << 3, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29759r.m88740N(c29729c0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final boolean m88738L(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final void m88739M(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public static final Unit m88740N(C29729c0 c29729c0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m88737K(c29729c0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m88741O(final C85950d c85950d, C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-798069334);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c85950d) : interfaceC3048aMo12172C.mo12203Q(c85950d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h32 = c2749h3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-798069334, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.SavePropertyEGDSSnackBar (CompareStateM1.kt:303)");
            }
            int i16 = i15 & 112;
            c2749h32 = c2749h3;
            C18467w0.m46480b(C3519q2.m15206a(Modifier.INSTANCE, "SaveSnackBar"), c2749h32, EnumC68193r.f272842d, interfaceC3048aMo12172C, i16 | 390, 0);
            interfaceC3048aMo12172C.mo12271u(1764284301);
            boolean z14 = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c85950d))) | (i16 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c85950d, c2749h32, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(c2749h32, c85950d, (Function2) objMo12199O, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (C85950d.f354454v << 3) | ((i15 << 3) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29759r.m88742P(c85950d, c2749h32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m88742P(C85950d c85950d, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m88741O(c85950d, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m88747U(boolean z14, boolean z15) {
        if (z15) {
            return;
        }
        C31971a.f120182a.m94673f(z14);
    }

    /* renamed from: V */
    public static final void m88748V(InterfaceC74589u interfaceC74589u, C29729c0 c29729c0, EnumC31973c enumC31973c) {
        if (c29729c0.m88648G3().size() > 1) {
            C31971a.f120182a.m94672e(EnumC31972b.f120189e);
            return;
        }
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Error(C31971a.f120182a.m94668a(), "Compare state has changed to CompareTable from " + enumC31973c.name(), null, 4, null));
    }

    /* renamed from: W */
    public static final void m88749W(LodgingCardData lodgingCardData, Function1<? super AbstractC7918j1, Unit> function1, final Function0<Unit> function0, Function0<Unit> function02) {
        function1.invoke(new AbstractC7918j1.e(lodgingCardData, function02, new Function1() { // from class: ge2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C29759r.m88750X(function0, ((Boolean) obj).booleanValue());
            }
        }, 0, null, 0, false, Constants.SWIPE_MIN_DISTANCE, null));
    }

    /* renamed from: X */
    public static final Unit m88750X(Function0 function0, boolean z14) {
        if (z14) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m88766p(final InterfaceC2021k interfaceC2021k, final CompareMediaRowFragment compareMediaRowFragment, final C85950d c85950d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1254609836);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(compareMediaRowFragment) : interfaceC3048aMo12172C.mo12203Q(compareMediaRowFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c85950d) : interfaceC3048aMo12172C.mo12203Q(c85950d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1254609836, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CarouselOverlay (CompareStateM1.kt:248)");
            }
            interfaceC3048aMo12172C.mo12271u(-1610458769);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierMo7508d = interfaceC2021k.mo7508d(C3519q2.m15206a(Modifier.INSTANCE, "Overlay Compare"), InterfaceC3070c.INSTANCE.m12811n());
            interfaceC3048aMo12172C.mo12271u(-1610450416);
            boolean z14 = (i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c85950d));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ge2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29759r.m88769s(interfaceC53449i1, c85950d, (AbstractC7918j1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29724a1.m88627e(compareMediaRowFragment, modifierMo7508d, (Function1) objMo12199O2, interfaceC3048aMo12172C, CompareMediaRowFragment.f256384i | ((i15 >> 3) & 14), 0);
            if (m88767q(interfaceC53449i1)) {
                C20482l0.m59713d(null, null, null, interfaceC3048aMo12172C, 0, 7);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29759r.m88770t(interfaceC2021k, compareMediaRowFragment, c85950d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m88767q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m88768r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m88769s(InterfaceC53449i1 interfaceC53449i1, C85950d c85950d, AbstractC7918j1 it) {
        TripsToast toast;
        String primary;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC7918j1.k0) {
            m88768r(interfaceC53449i1, ((AbstractC7918j1.k0) it).getIsLoading());
        } else if ((it instanceof AbstractC7918j1.l0) && (toast = ((AbstractC7918j1.l0) it).getTripsViewData().getToast()) != null && (primary = toast.getPrimary()) != null) {
            c85950d.m269889Q3(primary);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m88770t(InterfaceC2021k interfaceC2021k, CompareMediaRowFragment compareMediaRowFragment, C85950d c85950d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m88766p(interfaceC2021k, compareMediaRowFragment, c85950d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m88771u(final C29729c0 c29729c0, final C85950d c85950d, final PropertySearchCriteriaInput propertySearchCriteriaInput, final Function0<Unit> function0, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        C29729c0 c29729c02;
        int i15;
        PropertySearchCriteriaInput propertySearchCriteriaInput2;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        EgdsFullScreenDialog.Toolbar toolbar2;
        EgdsDialogToolbar egdsDialogToolbar2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2041210540);
        if ((i14 & 6) == 0) {
            c29729c02 = c29729c0;
            i15 = (interfaceC3048aMo12172C.mo12268t(c29729c02) ? 4 : 2) | i14;
        } else {
            c29729c02 = c29729c0;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c85950d) : interfaceC3048aMo12172C.mo12203Q(c85950d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput2) ? 256 : 128;
        } else {
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2041210540, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareTable (CompareStateM1.kt:175)");
            }
            interfaceC3048aMo12172C.mo12271u(-1977860296);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EgdsFullScreenDialog compareTableDialog = c29729c02.getCompareTableDialog();
            String strM223057b = null;
            String title = (compareTableDialog == null || (toolbar2 = compareTableDialog.getToolbar()) == null || (egdsDialogToolbar2 = toolbar2.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar2.getTitle();
            interfaceC3048aMo12172C.mo12271u(-1977849960);
            if (title == null) {
                title = C71330i.m223057b(C9324R.string.lodging_compare, interfaceC3048aMo12172C, 0);
            }
            String str = title;
            interfaceC3048aMo12172C.mo12262r();
            EgdsFullScreenDialog compareTableDialog2 = c29729c02.getCompareTableDialog();
            if (compareTableDialog2 != null && (toolbar = compareTableDialog2.getToolbar()) != null && (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) != null) {
                strM223057b = egdsDialogToolbar.getCloseText();
            }
            interfaceC3048aMo12172C.mo12271u(-1977844186);
            if (strM223057b == null) {
                strM223057b = C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0);
            }
            String str2 = strM223057b;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1977852349);
            int i16 = i15 & 7168;
            boolean z15 = i16 == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ge2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29759r.m88772v(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(str, (Function0) objMo12199O2, str2, null, null, null, false, C76975c.m241308e(85932091, true, new a(c29729c02, c85950d, z14, propertySearchCriteriaInput2, c2749h3), interfaceC3048aMo12172C, 54), 56, null);
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C71323b.m223039a(C18515R.color.card__background_color, interfaceC3048aMo12172C, 0), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1977856581);
            boolean z16 = i16 == 2048;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ge2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29759r.m88773w(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(modifierM6778d, null, (Function0) objMo12199O3, eVar, true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221184, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29759r.m88774x(c29729c0, c85950d, propertySearchCriteriaInput, function0, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m88772v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m88773w(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m88774x(C29729c0 c29729c0, C85950d c85950d, PropertySearchCriteriaInput propertySearchCriteriaInput, Function0 function0, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m88771u(c29729c0, c85950d, propertySearchCriteriaInput, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m88775y(@NotNull final C29729c0 viewModel, @NotNull final C34076g0 m2BottomSheetViewModel, final PropertySearchCriteriaInput propertySearchCriteriaInput, final boolean z14, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(m2BottomSheetViewModel, "m2BottomSheetViewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1348628113);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(m2BottomSheetViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1348628113, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.CompareTableState (CompareStateM1.kt:61)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(C31971a.f120182a.m94669b(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(567545535);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C20475j();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C20475j c20475j = (C20475j) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(567547558);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O2 = interfaceC53449i1M167685f;
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12271u(567553500);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(new C85950d(new Function1() { // from class: ge2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29759r.m88734H(viewModel, interfaceC53449i1, interaction, interfaceC74589u, (AbstractC85947a) obj);
                    }
                }, tracking, abstractC74583o, false), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(567624824);
            int i16 = i15 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | (i16 == 4);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ge2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29759r.m88728B(interfaceC74589u, viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
            int i17 = d.f111033a[m88776z(interfaceC53426d3M242495c).ordinal()];
            if (i17 == 1) {
                interfaceC3048aMo12172C.mo12271u(416880081);
                interfaceC3048aMo12172C.mo12271u(567640256);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | (i16 == 4) | ((57344 & i15) == 16384);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: ge2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29759r.m88729C(interfaceC74589u, viewModel, interaction, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C34064a0.m101421G(m2BottomSheetViewModel, (Function0) objMo12199O5, interfaceC3048aMo12172C, (i15 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i17 != 2) {
                    interfaceC3048aMo12172C.mo12271u(567635442);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(417427076);
                C85950d c85950dM88727A = m88727A(interfaceC53449i12);
                interfaceC3048aMo12172C.mo12271u(567661301);
                boolean zMo12203Q3 = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: ge2.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29759r.m88730D(viewModel, tracking, z14);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                m88771u(viewModel, c85950dM88727A, propertySearchCriteriaInput, (Function0) objMo12199O6, m88732F(interfaceC53449i1), interfaceC3048aMo12172C, (C85950d.f354454v << 3) | i16 | (i15 & 896));
                m88747U(true, z14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29759r.m88731E(viewModel, m2BottomSheetViewModel, propertySearchCriteriaInput, z14, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final EnumC31972b m88776z(InterfaceC53426d3<? extends EnumC31972b> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
