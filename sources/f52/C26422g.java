package f52;

import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d52.C21272c;
import du3.C23268a;
import f52.C26422g;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.h31;
import md0.io0;
import md0.um0;
import md3.AbstractC52077e;
import p415lq.FlightsAnalytics;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68026b;
import s72.C68027c;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsDialogPresentation.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "visible", "Lf52/b;", "data", "isPrebundlePackages", "Llq/q2;", "onDisplayAnalytics", "Lmd0/h31;", DialogElement.JSON_PROPERTY_ANIMATION, "Lkotlin/Function0;", "", "onDismiss", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;ZLf52/b;ZLlq/q2;Lmd0/h31;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "title", GrowthMobileProviderImpl.MESSAGE, "", "Lf52/a;", OTUXParamsKeys.OT_UX_BUTTONS, "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f52.g */
/* loaded from: classes19.dex */
public final class C26422g {

    /* compiled from: FlightsDialogPresentation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f52.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f96333d;

        /* renamed from: e */
        public final /* synthetic */ String f96334e;

        /* renamed from: f */
        public final /* synthetic */ boolean f96335f;

        /* renamed from: g */
        public final /* synthetic */ List<FlightsDialogPresentationButtonData> f96336g;

        public a(String str, String str2, boolean z14, List<FlightsDialogPresentationButtonData> list) {
            this.f96333d = str;
            this.f96334e = str2;
            this.f96335f = z14;
            this.f96336g = list;
        }

        /* renamed from: h */
        public static final Unit m78603h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m78604g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String str;
            boolean z14;
            int i15;
            Object obj;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1893088999, i14, -1, "com.eg.shareduicomponents.flights.internal.dialogPresentation.DialogPresentation.<anonymous> (FlightsDialogPresentation.kt:90)");
            }
            String str2 = this.f96333d;
            String str3 = this.f96334e;
            boolean z15 = this.f96335f;
            List<FlightsDialogPresentationButtonData> list = this.f96336g;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(1894513643);
            if (str2 == null) {
                str = str3;
                z14 = z15;
                obj = null;
                i15 = 0;
            } else {
                AbstractC52077e abstractC52077eM213495a = C68026b.m213495a(um0.f202304k);
                interfaceC3048a2.mo12271u(51336210);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: f52.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C26422g.a.m78603h((InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                str = str3;
                z14 = z15;
                i15 = 0;
                obj = null;
                C18400a1.m45686b(str2, abstractC52077eM213495a, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "FlightsDialogPresentationTitle"), null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.f208154a << 3, 248);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48132D1(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1894529887);
            if (str != null) {
                C18400a1.m45686b(str, C68027c.m213496a(io0.f193082h), C3519q2.m15206a(companion, "FlightsDialogPresentationMessage"), null, false, null, null, 0, interfaceC3048a2, (AbstractC52077e.f208154a << 3) | 384, 248);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48108A1(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, i15);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (z14) {
                interfaceC3048a2.mo12271u(-1398697331);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, i15);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i15);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                interfaceC3048a2.mo12271u(51360226);
                List<FlightsDialogPresentationButtonData> listY0 = CollectionsKt.m123322Y0(list);
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listY0, 10));
                for (FlightsDialogPresentationButtonData flightsDialogPresentationButtonData : listY0) {
                    EGDSButtonKt.m45618g(flightsDialogPresentationButtonData.getType(), flightsDialogPresentationButtonData.m78588b(), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, obj), null, flightsDialogPresentationButtonData.getLabel(), null, false, false, false, null, interfaceC3048a, 384, 1000);
                    interfaceC3048a2 = interfaceC3048a;
                    arrayList.add(Unit.f159932a);
                    obj = obj;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-1398221357);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7421b(), companion2.m12806i(), interfaceC3048a2, 54);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i15);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a2.mo12271u(51380199);
                List<FlightsDialogPresentationButtonData> list2 = list;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                int i16 = i15;
                for (Object obj2 : list2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    FlightsDialogPresentationButtonData flightsDialogPresentationButtonData2 = (FlightsDialogPresentationButtonData) obj2;
                    interfaceC3048a2.mo12271u(51381731);
                    if (i16 > 0) {
                        C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48513z1(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, i15);
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSButtonKt.m45618g(flightsDialogPresentationButtonData2.getType(), flightsDialogPresentationButtonData2.m78588b(), null, null, flightsDialogPresentationButtonData2.getLabel(), null, false, false, false, null, interfaceC3048a, 0, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
                    arrayList2.add(Unit.f159932a);
                    interfaceC3048a2 = interfaceC3048a;
                    i16 = i17;
                    i15 = i15;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m78604g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialogPresentation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.dialogPresentation.FlightsDialogPresentationKt$FlightsDialogPresentation$1$1", m123675f = "FlightsDialogPresentation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f52.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96337d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f96338e;

        /* renamed from: f */
        public final /* synthetic */ FlightsAnalytics f96339f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f96338e = interfaceC74590v;
            this.f96339f = flightsAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f96338e, this.f96339f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f96337d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C21272c.m62466e(this.f96338e, this.f96339f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialogPresentation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f52.g$c */
    public static final class c implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f96340d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDialogPresentationData f96341e;

        /* renamed from: f */
        public final /* synthetic */ boolean f96342f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f96343g;

        public c(Modifier modifier, FlightsDialogPresentationData flightsDialogPresentationData, boolean z14, Function0<Unit> function0) {
            this.f96340d = modifier;
            this.f96341e = flightsDialogPresentationData;
            this.f96342f = z14;
            this.f96343g = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m78606h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m78607g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(781643012, i14, -1, "com.eg.shareduicomponents.flights.internal.dialogPresentation.FlightsDialogPresentation.<anonymous> (FlightsDialogPresentation.kt:54)");
            }
            Modifier modifier = this.f96340d;
            String title = this.f96341e.getTitle();
            String message = this.f96341e.getMessage();
            boolean z14 = this.f96342f;
            List<FlightsDialogPresentationButtonData> listM78590a = this.f96341e.m78590a();
            interfaceC3048a.mo12271u(-1469761775);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f96343g);
            final Function0<Unit> function0 = this.f96343g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: f52.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C26422g.c.m78606h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C26422g.m78596d(modifier, title, message, z14, listM78590a, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m78607g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialogPresentation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f52.g$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f96344a;

        static {
            int[] iArr = new int[h31.values().length];
            try {
                iArr[h31.f192087g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f96344a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78596d(androidx.compose.p019ui.Modifier r16, final java.lang.String r17, final java.lang.String r18, boolean r19, final java.util.List<f52.FlightsDialogPresentationButtonData> r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f52.C26422g.m78596d(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m78597e(Modifier modifier, String str, String str2, boolean z14, List list, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78596d(modifier, str, str2, z14, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78598f(androidx.compose.p019ui.Modifier r22, final boolean r23, @org.jetbrains.annotations.NotNull final f52.FlightsDialogPresentationData r24, boolean r25, p415lq.FlightsAnalytics r26, md0.h31 r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f52.C26422g.m78598f(androidx.compose.ui.Modifier, boolean, f52.b, boolean, lq.q2, md0.h31, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m78599g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m78600h(Modifier modifier, boolean z14, FlightsDialogPresentationData flightsDialogPresentationData, boolean z15, FlightsAnalytics flightsAnalytics, h31 h31Var, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78598f(modifier, z14, flightsDialogPresentationData, z15, flightsAnalytics, h31Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
