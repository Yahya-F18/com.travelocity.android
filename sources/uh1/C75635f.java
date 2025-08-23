package uh1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18460t;
import du3.C23268a;
import ge.EgdsHeading;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import pq1.C60875j;
import qq1.C62931l;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import th1.LXFaqDataModel;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vh1.C77778a;
import vh1.C77779b;
import xv3.InterfaceC84103o0;

/* compiled from: LXFaqComponent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u0014\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "activityId", "Lvh1/b;", "lxFaqViewModelFactory", "", "n", "(Ljava/lang/String;Lvh1/b;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lth1/a;", "lxFaqResult", "l", "(Luz2/d;Landroidx/compose/runtime/a;I)V", "lxFaqDataModel", PhoneLaunchActivity.TAG, "(Lth1/a;Landroidx/compose/runtime/a;I)V", "", "expanded", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh1.f */
/* loaded from: classes18.dex */
public final class C75635f {

    /* compiled from: LXFaqComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh1.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LXFaqDataModel f306383d;

        public a(LXFaqDataModel lXFaqDataModel) {
            this.f306383d = lXFaqDataModel;
        }

        /* renamed from: a */
        public final void m236986a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(515950010, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.FaqComponent.<anonymous> (LXFaqComponent.kt:78)");
            }
            C62931l.m195906b(null, new EgdsHeading(this.f306383d.getHeading().getText(), um0.f202304k), null, null, 0, interfaceC3048a, 0, 29);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236986a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXFaqComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh1.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LXFaqDataModel f306384d;

        public b(LXFaqDataModel lXFaqDataModel) {
            this.f306384d = lXFaqDataModel;
        }

        /* renamed from: a */
        public final void m236987a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-752720069, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.FaqComponent.<anonymous> (LXFaqComponent.kt:84)");
            }
            C18460t.m46397a(C75637h.m236989b(this.f306384d.m228651c(), interfaceC3048a, 0), null, false, false, false, interfaceC3048a, 384, 26);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236987a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXFaqComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.LXFaqComponentKt$LXFaqComponent$1$1", m123675f = "LXFaqComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uh1.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f306385d;

        /* renamed from: e */
        public final /* synthetic */ C77778a f306386e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C77778a c77778a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f306386e = c77778a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f306386e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f306385d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f306386e.m244598s3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m236975f(final LXFaqDataModel lXFaqDataModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-504916782);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lXFaqDataModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-504916782, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.FaqComponent (LXFaqComponent.kt:68)");
            }
            interfaceC3048aMo12172C.mo12271u(1296963026);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (lXFaqDataModel.getHeading() != null && lXFaqDataModel.m228651c() != null) {
                ClientSideAnalytics analytics = lXFaqDataModel.getAnalytics();
                if (analytics != null) {
                    C68042r.m213549l(tracking, analytics);
                }
                boolean zM236979j = m236979j(interfaceC53449i1);
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(515950010, true, new a(lXFaqDataModel), interfaceC3048aMo12172C, 54);
                InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-752720069, true, new b(lXFaqDataModel), interfaceC3048aMo12172C, 54);
                interfaceC3048aMo12172C.mo12271u(1296992461);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: uh1.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75635f.m236976g(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                List listM123518e = C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM236979j, (Function1) objMo12199O2));
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1296998127);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lXFaqDataModel);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: uh1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75635f.m236977h(lXFaqDataModel, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18460t.m46397a(listM123518e, C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null), false, false, false, interfaceC3048aMo12172C, 384, 24);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75635f.m236978i(lXFaqDataModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m236976g(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m236980k(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m236977h(LXFaqDataModel lXFaqDataModel, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = lXFaqDataModel.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m236978i(LXFaqDataModel lXFaqDataModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236975f(lXFaqDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m236979j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m236980k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final void m236981l(final AbstractC76863d<LXFaqDataModel> abstractC76863d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1346197730);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1346197730, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.HandleFaqLoadedData (LXFaqComponent.kt:50)");
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-2032654612);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-2032619396);
                C60875j.m190236l(null, null, null, null, 0.0f, 0.0f, false, null, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(1735544506);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-2032535820);
                LXFaqDataModel lXFaqDataModel = (LXFaqDataModel) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                if (lXFaqDataModel != null) {
                    m236975f(lXFaqDataModel, interfaceC3048aMo12172C, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75635f.m236982m(abstractC76863d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m236982m(AbstractC76863d abstractC76863d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236981l(abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m236983n(@NotNull final String activityId, @NotNull C77779b lxFaqViewModelFactory, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C77779b c77779b;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(lxFaqViewModelFactory, "lxFaqViewModelFactory");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-486192578);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lxFaqViewModelFactory) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c77779b = lxFaqViewModelFactory;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-486192578, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.LXFaqComponent (LXFaqComponent.kt:31)");
            }
            int i16 = (i15 << 3) & 896;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C77778a.class), interfaceC4101i1M258235a, null, lxFaqViewModelFactory, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 3) & 7168, 0);
            c77779b = lxFaqViewModelFactory;
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            C77778a c77778a = (C77778a) abstractC4086d1M258242e;
            c77778a.m244600u3(activityId, C66892f0.m209675E(interfaceC3048aMo12172C, 0));
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1232041589);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c77778a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c77778a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            m236981l(m236984o(C77246a.m242495c(c77778a.m244599t3(), null, null, null, interfaceC3048aMo12172C, 0, 7)), interfaceC3048aMo12172C, AbstractC76863d.f311893d);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75635f.m236985p(activityId, c77779b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final AbstractC76863d<LXFaqDataModel> m236984o(InterfaceC53426d3<? extends AbstractC76863d<LXFaqDataModel>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final Unit m236985p(String str, C77779b c77779b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236983n(str, c77779b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
