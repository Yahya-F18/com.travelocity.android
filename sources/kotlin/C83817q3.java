package kotlin;

import a03.C0083j;
import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import bk0.ViewMetadata;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fs1.C27960i;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C83817q3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.ActionCards;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import os1.PushOptInReminderModel;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pz2.C61719f;
import qs1.AbstractC63013v;
import qs1.AbstractC63015x;
import qs1.EnumC63016y;
import qs1.NotificationMenuItemModel;
import sz2.InterfaceC71247a;
import tr1.C74043a;
import ur1.C76257d;
import ur1.C76259f;
import ur1.C76269p;
import ur1.C76276w;
import vr1.C78266c;
import w12.EnumC78671a;

/* compiled from: NotificationsList.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u009c\u0001\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2'\u0010\u0010\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0083\u0001\u0010'\u001a\u00020\u000f*\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000f0\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b'\u0010(\u001a3\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"", "Lqs1/x;", "notifications", "La03/j;", "mutationViewModel", "Lur1/d;", "clickProvider", "Lsz2/a;", "notificationPermissionHelper", "Ltr1/a;", "tracking", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "listOfNotifications", "", "updateNotificationsList", "Llg1/a;", "pushOptInReminder", "Lkotlin/Function0;", "onDismissPushOptInReminder", "", "scrollStateCompletion", "shouldDisplayPushOptInReminder", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;La03/j;Lur1/d;Lsz2/a;Ltr1/a;Lkotlin/jvm/functions/Function1;Llg1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/c;", "Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/x$b;", "data", "feedsExperimentEnabled", "Lmd0/u40;", "context", "Lqs1/y;", "onInverseStateSuccess", "onDeleteSuccess", "unsubscribeAction", "onItemClick", "m", "(Landroidx/compose/foundation/lazy/c;Landroidx/compose/ui/Modifier;Lqs1/x$b;ZLtr1/a;La03/j;Lmd0/u40;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "currentNotifications", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "reverseState", "C", "(Ljava/util/List;ILqs1/y;)Ljava/util/List;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.q3 */
/* loaded from: classes18.dex */
public final class C83817q3 {

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PushOptInReminderModel f345773d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f345774e;

        /* renamed from: f */
        public final /* synthetic */ C74043a f345775f;

        /* renamed from: g */
        public final /* synthetic */ ActionCards f345776g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC71247a f345777h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f345778i;

        /* renamed from: j */
        public final /* synthetic */ C76257d f345779j;

        public a(PushOptInReminderModel pushOptInReminderModel, LazyListState lazyListState, C74043a c74043a, ActionCards actionCards, InterfaceC71247a interfaceC71247a, Function0<Unit> function0, C76257d c76257d) {
            this.f345773d = pushOptInReminderModel;
            this.f345774e = lazyListState;
            this.f345775f = c74043a;
            this.f345776g = actionCards;
            this.f345777h = interfaceC71247a;
            this.f345778i = function0;
            this.f345779j = c76257d;
        }

        /* renamed from: k */
        public static final Unit m263886k(C74043a c74043a, ActionCards actionCards) {
            c74043a.m233466B(actionCards);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m263887m(C74043a c74043a, ActionCards actionCards, Function0 function0, C76257d c76257d) {
            c74043a.m233488z(actionCards);
            function0.invoke();
            c76257d.m238894i();
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m263888n(C74043a c74043a, ActionCards actionCards, C76257d c76257d) {
            c74043a.m233465A(actionCards);
            c76257d.m238900o(InterfaceC71247a.a.f285453f);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m263889i(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-352355607, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationsList.kt:81)");
            }
            String heading = this.f345773d.getHeading();
            LazyListState lazyListState = this.f345774e;
            interfaceC3048a.mo12271u(-913636316);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f345775f) | interfaceC3048a.mo12203Q(this.f345776g);
            final C74043a c74043a = this.f345775f;
            final ActionCards actionCards = this.f345776g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xr1.n3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83817q3.a.m263886k(c74043a, actionCards);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76269p.m238943q(heading, lazyListState, (Function0) objMo12199O, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C2043r1.m7573h(InterfaceC2082c.m7749i(item, Modifier.INSTANCE, null, null, null, 7, null), 0.0f, 1, null), C76259f.f309382a.m238921o(interfaceC3048a, 6)), "PushOptInReminder");
            PushOptInReminderModel pushOptInReminderModel = this.f345773d;
            InterfaceC71247a interfaceC71247a = this.f345777h;
            C74043a c74043a2 = this.f345775f;
            interfaceC3048a.mo12271u(-913614645);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f345775f) | interfaceC3048a.mo12203Q(this.f345776g) | interfaceC3048a.mo12268t(this.f345778i) | interfaceC3048a.mo12203Q(this.f345779j);
            final C74043a c74043a3 = this.f345775f;
            final ActionCards actionCards2 = this.f345776g;
            final Function0<Unit> function0 = this.f345778i;
            final C76257d c76257d = this.f345779j;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xr1.o3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83817q3.a.m263887m(c74043a3, actionCards2, function0, c76257d);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-913605712);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f345775f) | interfaceC3048a.mo12203Q(this.f345776g) | interfaceC3048a.mo12203Q(this.f345779j);
            final C74043a c74043a4 = this.f345775f;
            final ActionCards actionCards3 = this.f345776g;
            final C76257d c76257d2 = this.f345779j;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: xr1.p3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83817q3.a.m263888n(c74043a4, actionCards3, c76257d2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C83777k.m263767o(modifierM15206a, pushOptInReminderModel, interfaceC71247a, c74043a2, function02, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263889i(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$b */
    public static final class b implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345780d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f345781e;

        public b(AbstractC63015x abstractC63015x, C74043a c74043a) {
            this.f345780d = abstractC63015x;
            this.f345781e = c74043a;
        }

        /* renamed from: a */
        public final void m263890a() {
            AnalyticsUiState impressionAnalytics = this.f345780d.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                this.f345781e.m233478n(impressionAnalytics);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263890a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$c */
    public static final class c implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345782d;

        /* renamed from: e */
        public final /* synthetic */ String f345783e;

        /* renamed from: f */
        public final /* synthetic */ String f345784f;

        /* compiled from: NotificationsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xr1.q3$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f345785a;

            static {
                int[] iArr = new int[EnumC63016y.values().length];
                try {
                    iArr[EnumC63016y.f251421d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f345785a = iArr;
            }
        }

        public c(AbstractC63015x abstractC63015x, String str, String str2) {
            this.f345782d = abstractC63015x;
            this.f345783e = str;
            this.f345784f = str2;
        }

        /* renamed from: a */
        public final void m263891a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241664t0(semantics, a.f345785a[this.f345782d.getState().ordinal()] == 1 ? this.f345783e : this.f345784f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m263891a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$d */
    public static final class d implements Function1<EnumC63016y, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<AbstractC63015x> f345786d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345787e;

        /* renamed from: f */
        public final /* synthetic */ List<AbstractC63015x> f345788f;

        /* renamed from: g */
        public final /* synthetic */ int f345789g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53449i1<AbstractC63015x> interfaceC53449i1, Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, int i14) {
            this.f345786d = interfaceC53449i1;
            this.f345787e = function1;
            this.f345788f = list;
            this.f345789g = i14;
        }

        /* renamed from: a */
        public final void m263892a(EnumC63016y reverseState) {
            Intrinsics.checkNotNullParameter(reverseState, "reverseState");
            C78266c.m245844i(this.f345786d, null, 1, null);
            this.f345787e.invoke(C83817q3.m263856C(this.f345788f, this.f345789g, reverseState));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC63016y enumC63016y) {
            m263892a(enumC63016y);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345790d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC63015x> f345791e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC63015x f345792f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, AbstractC63015x abstractC63015x) {
            this.f345790d = function1;
            this.f345791e = list;
            this.f345792f = abstractC63015x;
        }

        /* renamed from: a */
        public final void m263893a() {
            Function1<List<? extends AbstractC63015x>, Unit> function1 = this.f345790d;
            List<AbstractC63015x> list = this.f345791e;
            AbstractC63015x abstractC63015x = this.f345792f;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.m123810e(((AbstractC63015x) obj).getCardId(), abstractC63015x.getCardId())) {
                    arrayList.add(obj);
                }
            }
            function1.invoke(arrayList);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263893a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$f */
    public static final class f implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345793d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345794e;

        /* renamed from: f */
        public final /* synthetic */ Context f345795f;

        /* renamed from: g */
        public final /* synthetic */ C74043a f345796g;

        public f(AbstractC63015x abstractC63015x, C76257d c76257d, Context context, C74043a c74043a) {
            this.f345793d = abstractC63015x;
            this.f345794e = c76257d;
            this.f345795f = context;
            this.f345796g = c74043a;
        }

        /* renamed from: a */
        public final void m263894a() {
            Object next;
            AnalyticsUiState clickAnalytics;
            Iterator<T> it = this.f345793d.getMenu().m196137c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((NotificationMenuItemModel) next).getType() instanceof AbstractC63013v.e) {
                        break;
                    }
                }
            }
            NotificationMenuItemModel notificationMenuItemModel = (NotificationMenuItemModel) next;
            if (notificationMenuItemModel != null && (clickAnalytics = notificationMenuItemModel.getClickAnalytics()) != null) {
                this.f345796g.m233478n(clickAnalytics);
            }
            this.f345794e.m238903r(this.f345795f, this.f345793d.getDeeplink());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263894a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$g */
    public static final class g implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76257d f345797d;

        /* renamed from: e */
        public final /* synthetic */ Context f345798e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC63015x f345799f;

        public g(C76257d c76257d, Context context, AbstractC63015x abstractC63015x) {
            this.f345797d = c76257d;
            this.f345798e = context;
            this.f345799f = abstractC63015x;
        }

        /* renamed from: a */
        public final void m263895a() {
            this.f345797d.m238899n(this.f345798e, this.f345799f.getDeeplink());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263895a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$h */
    public static final class h implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345800d;

        /* renamed from: e */
        public final /* synthetic */ String f345801e;

        /* renamed from: f */
        public final /* synthetic */ String f345802f;

        /* compiled from: NotificationsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xr1.q3$h$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f345803a;

            static {
                int[] iArr = new int[EnumC63016y.values().length];
                try {
                    iArr[EnumC63016y.f251421d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f345803a = iArr;
            }
        }

        public h(AbstractC63015x abstractC63015x, String str, String str2) {
            this.f345800d = abstractC63015x;
            this.f345801e = str;
            this.f345802f = str2;
        }

        /* renamed from: a */
        public final void m263896a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241664t0(semantics, a.f345803a[this.f345800d.getState().ordinal()] == 1 ? this.f345801e : this.f345802f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m263896a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345804d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f345805e;

        /* renamed from: f */
        public final /* synthetic */ C0083j f345806f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f345807g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f345808h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<AbstractC63015x> f345809i;

        /* renamed from: j */
        public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345810j;

        /* renamed from: k */
        public final /* synthetic */ List<AbstractC63015x> f345811k;

        /* renamed from: l */
        public final /* synthetic */ int f345812l;

        /* compiled from: NotificationsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xr1.q3$i$a */
        public static final class a implements Function1<EnumC63016y, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<AbstractC63015x> f345813d;

            /* renamed from: e */
            public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345814e;

            /* renamed from: f */
            public final /* synthetic */ List<AbstractC63015x> f345815f;

            /* renamed from: g */
            public final /* synthetic */ int f345816g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53449i1<AbstractC63015x> interfaceC53449i1, Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, int i14) {
                this.f345813d = interfaceC53449i1;
                this.f345814e = function1;
                this.f345815f = list;
                this.f345816g = i14;
            }

            /* renamed from: a */
            public final void m263898a(EnumC63016y reverseState) {
                Intrinsics.checkNotNullParameter(reverseState, "reverseState");
                C78266c.m245844i(this.f345813d, null, 1, null);
                this.f345814e.invoke(C83817q3.m263856C(this.f345815f, this.f345816g, reverseState));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EnumC63016y enumC63016y) {
                m263898a(enumC63016y);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(AbstractC63015x abstractC63015x, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, InterfaceC53449i1<AbstractC63015x> interfaceC53449i1, Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, int i14) {
            this.f345804d = abstractC63015x;
            this.f345805e = c74043a;
            this.f345806f = c0083j;
            this.f345807g = contextInput;
            this.f345808h = viewMetadata;
            this.f345809i = interfaceC53449i1;
            this.f345810j = function1;
            this.f345811k = list;
            this.f345812l = i14;
        }

        /* renamed from: a */
        public final void m263897a() {
            C76276w.m238962h(this.f345804d, this.f345805e, this.f345806f, this.f345807g, this.f345808h, new a(this.f345809i, this.f345810j, this.f345811k, this.f345812l));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263897a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345817d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f345818e;

        /* renamed from: f */
        public final /* synthetic */ C0083j f345819f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f345820g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f345821h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345822i;

        /* renamed from: j */
        public final /* synthetic */ List<AbstractC63015x> f345823j;

        /* compiled from: NotificationsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: xr1.q3$j$a */
        public static final class a implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345824d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC63015x> f345825e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC63015x f345826f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, AbstractC63015x abstractC63015x) {
                this.f345824d = function1;
                this.f345825e = list;
                this.f345826f = abstractC63015x;
            }

            /* renamed from: a */
            public final void m263900a() {
                Function1<List<? extends AbstractC63015x>, Unit> function1 = this.f345824d;
                List<AbstractC63015x> list = this.f345825e;
                AbstractC63015x abstractC63015x = this.f345826f;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!Intrinsics.m123810e(((AbstractC63015x) obj).getCardId(), abstractC63015x.getCardId())) {
                        arrayList.add(obj);
                    }
                }
                function1.invoke(arrayList);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m263900a();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(AbstractC63015x abstractC63015x, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list) {
            this.f345817d = abstractC63015x;
            this.f345818e = c74043a;
            this.f345819f = c0083j;
            this.f345820g = contextInput;
            this.f345821h = viewMetadata;
            this.f345822i = function1;
            this.f345823j = list;
        }

        /* renamed from: a */
        public final void m263899a() {
            AbstractC63015x abstractC63015x = this.f345817d;
            C76276w.m238959e(abstractC63015x, this.f345818e, this.f345819f, this.f345820g, this.f345821h, new a(this.f345822i, this.f345823j, abstractC63015x));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263899a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345827d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345828e;

        /* renamed from: f */
        public final /* synthetic */ Context f345829f;

        /* renamed from: g */
        public final /* synthetic */ C74043a f345830g;

        public k(AbstractC63015x abstractC63015x, C76257d c76257d, Context context, C74043a c74043a) {
            this.f345827d = abstractC63015x;
            this.f345828e = c76257d;
            this.f345829f = context;
            this.f345830g = c74043a;
        }

        /* renamed from: a */
        public final void m263901a() {
            Object next;
            AnalyticsUiState clickAnalytics;
            Iterator<T> it = this.f345827d.getMenu().m196137c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((NotificationMenuItemModel) next).getType() instanceof AbstractC63013v.e) {
                        break;
                    }
                }
            }
            NotificationMenuItemModel notificationMenuItemModel = (NotificationMenuItemModel) next;
            if (notificationMenuItemModel != null && (clickAnalytics = notificationMenuItemModel.getClickAnalytics()) != null) {
                this.f345830g.m233478n(clickAnalytics);
            }
            this.f345828e.m238903r(this.f345829f, this.f345827d.getDeeplink());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263901a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$l */
    public static final class l implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345831d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f345832e;

        public l(AbstractC63015x abstractC63015x, C74043a c74043a) {
            this.f345831d = abstractC63015x;
            this.f345832e = c74043a;
        }

        /* renamed from: a */
        public final void m263902a() {
            AnalyticsUiState clickAnalytics = this.f345831d.getMenu().getClickAnalytics();
            if (clickAnalytics != null) {
                this.f345832e.m233478n(clickAnalytics);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263902a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$m */
    public static final class m implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345833d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f345834e;

        public m(AbstractC63015x abstractC63015x, C74043a c74043a) {
            this.f345833d = abstractC63015x;
            this.f345834e = c74043a;
        }

        /* renamed from: a */
        public final void m263903a() {
            AnalyticsUiState impressionAnalytics = ((AbstractC63015x.a) this.f345833d).getBookingConfirmation().getImpressionAnalytics();
            if (impressionAnalytics != null) {
                this.f345834e.m233478n(impressionAnalytics);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263903a();
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.q3$n */
    public static final class n implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345835d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345836e;

        /* renamed from: f */
        public final /* synthetic */ Context f345837f;

        /* renamed from: g */
        public final /* synthetic */ C74043a f345838g;

        public n(AbstractC63015x abstractC63015x, C76257d c76257d, Context context, C74043a c74043a) {
            this.f345835d = abstractC63015x;
            this.f345836e = c76257d;
            this.f345837f = context;
            this.f345838g = c74043a;
        }

        /* renamed from: a */
        public final void m263904a(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AnalyticsUiState viewReceiptClickAnalytics = ((AbstractC63015x.a) this.f345835d).getBookingConfirmation().getViewReceiptClickAnalytics();
            if (viewReceiptClickAnalytics != null) {
                this.f345838g.m233478n(viewReceiptClickAnalytics);
            }
            this.f345836e.m238888c(this.f345837f, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m263904a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.q3$o */
    public static final class o implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f345839d;

        /* renamed from: e */
        public final /* synthetic */ C0083j f345840e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f345841f;

        /* renamed from: g */
        public final /* synthetic */ ViewMetadata f345842g;

        /* renamed from: h */
        public final /* synthetic */ C76257d f345843h;

        /* renamed from: i */
        public final /* synthetic */ Context f345844i;

        /* renamed from: j */
        public final /* synthetic */ C74043a f345845j;

        /* renamed from: k */
        public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345846k;

        /* renamed from: l */
        public final /* synthetic */ List<AbstractC63015x> f345847l;

        /* renamed from: m */
        public final /* synthetic */ int f345848m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<AbstractC63015x> f345849n;

        /* compiled from: NotificationsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xr1.q3$o$a */
        public static final class a implements Function1<EnumC63016y, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<List<? extends AbstractC63015x>, Unit> f345850d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC63015x> f345851e;

            /* renamed from: f */
            public final /* synthetic */ int f345852f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<AbstractC63015x> f345853g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, int i14, InterfaceC53449i1<AbstractC63015x> interfaceC53449i1) {
                this.f345850d = function1;
                this.f345851e = list;
                this.f345852f = i14;
                this.f345853g = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m263906a(EnumC63016y reverseState) {
                Intrinsics.checkNotNullParameter(reverseState, "reverseState");
                this.f345850d.invoke(C83817q3.m263856C(this.f345851e, this.f345852f, reverseState));
                C78266c.m245844i(this.f345853g, null, 1, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EnumC63016y enumC63016y) {
                m263906a(enumC63016y);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public o(AbstractC63015x abstractC63015x, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, C76257d c76257d, Context context, C74043a c74043a, Function1<? super List<? extends AbstractC63015x>, Unit> function1, List<? extends AbstractC63015x> list, int i14, InterfaceC53449i1<AbstractC63015x> interfaceC53449i1) {
            this.f345839d = abstractC63015x;
            this.f345840e = c0083j;
            this.f345841f = contextInput;
            this.f345842g = viewMetadata;
            this.f345843h = c76257d;
            this.f345844i = context;
            this.f345845j = c74043a;
            this.f345846k = function1;
            this.f345847l = list;
            this.f345848m = i14;
            this.f345849n = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m263905a() {
            AnalyticsUiState clickAnalytic = this.f345839d.getClickAnalytic();
            if (clickAnalytic != null) {
                this.f345845j.m233478n(clickAnalytic);
            }
            C76276w.m238966l(this.f345839d, this.f345840e, this.f345841f, this.f345842g, new a(this.f345846k, this.f345847l, this.f345848m, this.f345849n));
            this.f345843h.m238899n(this.f345844i, this.f345839d.getDeeplink());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m263905a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xr1.q3$p */
    public static final class p extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f345854d;

        /* renamed from: e */
        public final /* synthetic */ List f345855e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function2 function2, List list) {
            super(1);
            this.f345854d = function2;
            this.f345855e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f345854d.invoke(Integer.valueOf(i14), this.f345855e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: xr1.q3$q */
    public static final class q extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f345856d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(List list) {
            super(1);
            this.f345856d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f345856d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: xr1.q3$r */
    public static final class r extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f345857d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f345858e;

        /* renamed from: f */
        public final /* synthetic */ C74043a f345859f;

        /* renamed from: g */
        public final /* synthetic */ String f345860g;

        /* renamed from: h */
        public final /* synthetic */ String f345861h;

        /* renamed from: i */
        public final /* synthetic */ C0083j f345862i;

        /* renamed from: j */
        public final /* synthetic */ ContextInput f345863j;

        /* renamed from: k */
        public final /* synthetic */ ViewMetadata f345864k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f345865l;

        /* renamed from: m */
        public final /* synthetic */ List f345866m;

        /* renamed from: n */
        public final /* synthetic */ C76257d f345867n;

        /* renamed from: o */
        public final /* synthetic */ Context f345868o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(List list, LazyListState lazyListState, C74043a c74043a, String str, String str2, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1 function1, List list2, C76257d c76257d, Context context) {
            super(4);
            this.f345857d = list;
            this.f345858e = lazyListState;
            this.f345859f = c74043a;
            this.f345860g = str;
            this.f345861h = str2;
            this.f345862i = c0083j;
            this.f345863j = contextInput;
            this.f345864k = viewMetadata;
            this.f345865l = function1;
            this.f345866m = list2;
            this.f345867n = c76257d;
            this.f345868o = context;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Modifier modifier;
            int i17;
            AbstractC63015x abstractC63015x;
            InterfaceC53449i1 interfaceC53449i1;
            int i18;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a2.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a2.mo12283y(i14) ? 32 : 16;
            }
            int i19 = i16;
            if ((i19 & 147) == 146 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i19, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            AbstractC63015x abstractC63015x2 = (AbstractC63015x) this.f345857d.get(i14);
            interfaceC3048a2.mo12271u(2014923021);
            interfaceC3048a2.mo12271u(1450464290);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(abstractC63015x2, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a2.mo12262r();
            String cardId = abstractC63015x2.getCardId();
            LazyListState lazyListState = this.f345858e;
            interfaceC3048a2.mo12271u(1450467802);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(abstractC63015x2) | interfaceC3048a2.mo12203Q(this.f345859f);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(abstractC63015x2, this.f345859f);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C76269p.m238943q(cardId, lazyListState, (Function0) objMo12199O2, interfaceC3048a2, 0);
            if (abstractC63015x2 instanceof AbstractC63015x.a) {
                interfaceC3048a2.mo12271u(2015158124);
                Modifier modifierM7749i = InterfaceC2082c.m7749i(interfaceC2082c, Modifier.INSTANCE, null, null, null, 7, null);
                interfaceC3048a2.mo12271u(1450480965);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(abstractC63015x2) | interfaceC3048a2.mo12268t(this.f345860g) | interfaceC3048a2.mo12268t(this.f345861h);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new h(abstractC63015x2, this.f345860g, this.f345861h);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifierM7749i, true, (Function1) objMo12199O3), "NotificationItem");
                Object value = interfaceC53449i12.getValue();
                Intrinsics.m123813h(value, "null cannot be cast to non-null type com.eg.shareduicomponents.communicationcenter.model.cc.NotificationModel.BookingConfirmationNotificationModel");
                AbstractC63015x.a aVar = (AbstractC63015x.a) value;
                interfaceC3048a2.mo12271u(1450514209);
                int i24 = (i19 & 112) ^ 48;
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(abstractC63015x2) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345862i) | interfaceC3048a2.mo12203Q(this.f345863j) | interfaceC3048a2.mo12203Q(this.f345864k) | interfaceC3048a2.mo12268t(this.f345865l) | interfaceC3048a2.mo12203Q(this.f345866m) | ((i24 > 32 && interfaceC3048a2.mo12283y(i14)) || (i19 & 48) == 32);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                    i17 = i24;
                    i iVar = new i(abstractC63015x2, this.f345859f, this.f345862i, this.f345863j, this.f345864k, interfaceC53449i12, this.f345865l, this.f345866m, i14);
                    abstractC63015x = abstractC63015x2;
                    interfaceC53449i1 = interfaceC53449i12;
                    i18 = i14;
                    interfaceC3048a2.mo12187I(iVar);
                    objMo12199O4 = iVar;
                } else {
                    interfaceC53449i1 = interfaceC53449i12;
                    i17 = i24;
                    i18 = i14;
                    abstractC63015x = abstractC63015x2;
                }
                Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450544206);
                boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345862i) | interfaceC3048a2.mo12203Q(this.f345863j) | interfaceC3048a2.mo12203Q(this.f345864k) | interfaceC3048a2.mo12268t(this.f345865l) | interfaceC3048a2.mo12203Q(this.f345866m);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12203Q4 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new j(abstractC63015x, this.f345859f, this.f345862i, this.f345863j, this.f345864k, this.f345865l, this.f345866m);
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                Function0 function02 = (Function0) objMo12199O5;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450600591);
                boolean zMo12203Q5 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345867n) | interfaceC3048a2.mo12203Q(this.f345868o);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12203Q5 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new k(abstractC63015x, this.f345867n, this.f345868o, this.f345859f);
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                Function0 function03 = (Function0) objMo12199O6;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450595282);
                boolean zMo12203Q6 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f);
                Object objMo12199O7 = interfaceC3048a2.mo12199O();
                if (zMo12203Q6 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new l(abstractC63015x, this.f345859f);
                    interfaceC3048a2.mo12187I(objMo12199O7);
                }
                Function0 function04 = (Function0) objMo12199O7;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450612550);
                boolean zMo12203Q7 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f);
                Object objMo12199O8 = interfaceC3048a2.mo12199O();
                if (zMo12203Q7 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new m(abstractC63015x, this.f345859f);
                    interfaceC3048a2.mo12187I(objMo12199O8);
                }
                Function0 function05 = (Function0) objMo12199O8;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450499033);
                boolean zMo12203Q8 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345867n) | interfaceC3048a2.mo12203Q(this.f345868o);
                Object objMo12199O9 = interfaceC3048a2.mo12199O();
                if (zMo12203Q8 || objMo12199O9 == companion.m12453a()) {
                    objMo12199O9 = new n(abstractC63015x, this.f345867n, this.f345868o, this.f345859f);
                    interfaceC3048a2.mo12187I(objMo12199O9);
                }
                Function1 function1 = (Function1) objMo12199O9;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450562758);
                boolean zMo12203Q9 = interfaceC3048a2.mo12203Q(abstractC63015x) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345862i) | interfaceC3048a2.mo12203Q(this.f345863j) | interfaceC3048a2.mo12203Q(this.f345864k) | interfaceC3048a2.mo12268t(this.f345865l) | interfaceC3048a2.mo12203Q(this.f345866m) | ((i17 > 32 && interfaceC3048a2.mo12283y(i18)) || (i19 & 48) == 32) | interfaceC3048a2.mo12203Q(this.f345867n) | interfaceC3048a2.mo12203Q(this.f345868o);
                Object objMo12199O10 = interfaceC3048a2.mo12199O();
                if (zMo12203Q9 || objMo12199O10 == companion.m12453a()) {
                    o oVar = new o(abstractC63015x, this.f345862i, this.f345863j, this.f345864k, this.f345867n, this.f345868o, this.f345859f, this.f345865l, this.f345866m, i14, interfaceC53449i1);
                    interfaceC3048a2.mo12187I(oVar);
                    objMo12199O10 = oVar;
                }
                interfaceC3048a2.mo12262r();
                C27960i.m83310b(modifierM15206a, aVar, function0, function02, function03, function04, function05, function1, (Function0) objMo12199O10, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else {
                if (!(abstractC63015x2 instanceof AbstractC63015x.b)) {
                    interfaceC3048a2.mo12271u(1450477875);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(2019618032);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(1450624301);
                boolean zMo12203Q10 = interfaceC3048a2.mo12203Q(abstractC63015x2) | interfaceC3048a2.mo12268t(this.f345860g) | interfaceC3048a2.mo12268t(this.f345861h);
                Object objMo12199O11 = interfaceC3048a2.mo12199O();
                if (zMo12203Q10 || objMo12199O11 == companion.m12453a()) {
                    objMo12199O11 = new c(abstractC63015x2, this.f345860g, this.f345861h);
                    interfaceC3048a2.mo12187I(objMo12199O11);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(companion2, true, (Function1) objMo12199O11);
                Object value2 = interfaceC53449i12.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicomponents.communicationcenter.model.cc.NotificationModel.DefaultNotificationModel");
                AbstractC63015x.b bVar = (AbstractC63015x.b) value2;
                boolean zM192516a = C61719f.m192516a(EnumC78671a.f322499c1, false, interfaceC3048a2, 6, 1);
                C74043a c74043a = this.f345859f;
                C0083j c0083j = this.f345862i;
                ContextInput contextInput = this.f345863j;
                interfaceC3048a2.mo12271u(1450647112);
                boolean zMo12268t = interfaceC3048a2.mo12268t(this.f345865l) | interfaceC3048a2.mo12203Q(this.f345866m) | ((((i19 & 112) ^ 48) > 32 && interfaceC3048a2.mo12283y(i14)) || (i19 & 48) == 32);
                Object objMo12199O12 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O12 == companion.m12453a()) {
                    objMo12199O12 = new d(interfaceC53449i12, this.f345865l, this.f345866m, i14);
                    interfaceC3048a2.mo12187I(objMo12199O12);
                }
                Function1 function12 = (Function1) objMo12199O12;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450662755);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(this.f345865l) | interfaceC3048a2.mo12203Q(this.f345866m) | interfaceC3048a2.mo12203Q(abstractC63015x2);
                Object objMo12199O13 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O13 == companion.m12453a()) {
                    objMo12199O13 = new e(this.f345865l, this.f345866m, abstractC63015x2);
                    interfaceC3048a2.mo12187I(objMo12199O13);
                }
                Function0 function06 = (Function0) objMo12199O13;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450668745);
                boolean zMo12203Q11 = interfaceC3048a2.mo12203Q(abstractC63015x2) | interfaceC3048a2.mo12203Q(this.f345859f) | interfaceC3048a2.mo12203Q(this.f345867n) | interfaceC3048a2.mo12203Q(this.f345868o);
                Object objMo12199O14 = interfaceC3048a2.mo12199O();
                if (zMo12203Q11 || objMo12199O14 == companion.m12453a()) {
                    modifier = modifierM241497e;
                    objMo12199O14 = new f(abstractC63015x2, this.f345867n, this.f345868o, this.f345859f);
                    interfaceC3048a2.mo12187I(objMo12199O14);
                } else {
                    modifier = modifierM241497e;
                }
                Function0 function07 = (Function0) objMo12199O14;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1450685273);
                boolean zMo12203Q12 = interfaceC3048a2.mo12203Q(this.f345867n) | interfaceC3048a2.mo12203Q(this.f345868o) | interfaceC3048a2.mo12203Q(abstractC63015x2);
                Object objMo12199O15 = interfaceC3048a2.mo12199O();
                if (zMo12203Q12 || objMo12199O15 == companion.m12453a()) {
                    objMo12199O15 = new g(this.f345867n, this.f345868o, abstractC63015x2);
                    interfaceC3048a2.mo12187I(objMo12199O15);
                }
                interfaceC3048a2.mo12262r();
                C83817q3.m263869m(interfaceC2082c, modifier, bVar, zM192516a, c74043a, c0083j, contextInput, function12, function06, function07, (Function0) objMo12199O15, interfaceC3048a2, (i19 & 14) | (C0083j.f360e << 15), 0, 0);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: C */
    public static final List<AbstractC63015x> m263856C(List<? extends AbstractC63015x> list, int i14, EnumC63016y enumC63016y) {
        AbstractC63015x bVar;
        List<AbstractC63015x> listT1 = CollectionsKt.m123358t1(list);
        AbstractC63015x abstractC63015x = listT1.get(i14);
        if (abstractC63015x instanceof AbstractC63015x.a) {
            bVar = new AbstractC63015x.a(abstractC63015x.getCardId(), abstractC63015x.getTitle(), abstractC63015x.getBody(), abstractC63015x.getDateText(), abstractC63015x.getCom.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_ICON_ID java.lang.String(), enumC63016y, abstractC63015x.getMenu(), abstractC63015x.getDeeplink(), abstractC63015x.getImpressionAnalytics(), abstractC63015x.getClickAnalytic(), ((AbstractC63015x.a) abstractC63015x).getBookingConfirmation());
        } else {
            if (!(abstractC63015x instanceof AbstractC63015x.b)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = new AbstractC63015x.b(abstractC63015x.getCardId(), abstractC63015x.getTitle(), abstractC63015x.getBody(), abstractC63015x.getDateText(), abstractC63015x.getCom.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_ICON_ID java.lang.String(), enumC63016y, abstractC63015x.getMenu(), abstractC63015x.getDeeplink(), abstractC63015x.getImpressionAnalytics(), abstractC63015x.getClickAnalytic());
        }
        listT1.set(i14, bVar);
        return listT1;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263869m(final androidx.compose.foundation.lazy.InterfaceC2082c r28, androidx.compose.p019ui.Modifier r29, final qs1.AbstractC63015x.b r30, final boolean r31, final tr1.C74043a r32, final a03.C0083j r33, final md0.ContextInput r34, final kotlin.jvm.functions.Function1<? super qs1.EnumC63016y, kotlin.Unit> r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83817q3.m263869m(androidx.compose.foundation.lazy.c, androidx.compose.ui.Modifier, qs1.x$b, boolean, tr1.a, a03.j, md0.u40, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m263870n(AbstractC63015x.b bVar, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1 function1, Function0 function0, C74043a c74043a) {
        AnalyticsUiState clickAnalytic = bVar.getClickAnalytic();
        if (clickAnalytic != null) {
            c74043a.m233478n(clickAnalytic);
        }
        C76276w.m238966l(bVar, c0083j, contextInput, viewMetadata, function1);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m263871o(AbstractC63015x.b bVar, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1 function1) {
        C76276w.m238962h(bVar, c74043a, c0083j, contextInput, viewMetadata, function1);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m263872p(AbstractC63015x.b bVar, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function0 function0) {
        C76276w.m238959e(bVar, c74043a, c0083j, contextInput, viewMetadata, function0);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m263873q(AbstractC63015x.b bVar, C74043a c74043a) {
        AnalyticsUiState clickAnalytics = bVar.getMenu().getClickAnalytics();
        if (clickAnalytics != null) {
            c74043a.m233478n(clickAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m263874r(AbstractC63015x.b bVar, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1 function1, Function0 function0, C74043a c74043a, AbstractC63015x it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AnalyticsUiState clickAnalytic = bVar.getClickAnalytic();
        if (clickAnalytic != null) {
            c74043a.m233478n(clickAnalytic);
        }
        C76276w.m238966l(bVar, c0083j, contextInput, viewMetadata, function1);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m263875s(AbstractC63015x.b bVar, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function1 function1) {
        C76276w.m238962h(bVar, c74043a, c0083j, contextInput, viewMetadata, function1);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m263876t(AbstractC63015x.b bVar, C74043a c74043a, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, Function0 function0) {
        C76276w.m238959e(bVar, c74043a, c0083j, contextInput, viewMetadata, function0);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m263877u(InterfaceC2082c interfaceC2082c, Modifier modifier, AbstractC63015x.b bVar, boolean z14, C74043a c74043a, C0083j c0083j, ContextInput contextInput, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m263869m(interfaceC2082c, modifier, bVar, z14, c74043a, c0083j, contextInput, function1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263878v(@org.jetbrains.annotations.NotNull final java.util.List<? extends qs1.AbstractC63015x> r25, @org.jetbrains.annotations.NotNull final a03.C0083j r26, @org.jetbrains.annotations.NotNull final ur1.C76257d r27, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r28, @org.jetbrains.annotations.NotNull final tr1.C74043a r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends qs1.AbstractC63015x>, kotlin.Unit> r30, final lg1.ActionCards r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, boolean r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83817q3.m263878v(java.util.List, a03.j, ur1.d, sz2.a, tr1.a, kotlin.jvm.functions.Function1, lg1.a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final boolean m263879w(LazyListState lazyListState) {
        return lazyListState.m7713o() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m263880x(lg1.ActionCards r18, java.util.List r19, boolean r20, androidx.compose.foundation.lazy.LazyListState r21, tr1.C74043a r22, sz2.InterfaceC71247a r23, kotlin.jvm.functions.Function0 r24, ur1.C76257d r25, java.lang.String r26, java.lang.String r27, a03.C0083j r28, md0.ContextInput r29, bk0.ViewMetadata r30, kotlin.jvm.functions.Function1 r31, android.content.Context r32, androidx.compose.foundation.lazy.InterfaceC2252x r33) {
        /*
            r4 = r18
            r8 = r19
            r9 = r33
            java.lang.String r0 = "$this$LazyColumn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r13 = 1
            if (r4 == 0) goto L39
            os1.c r1 = new os1.c
            r1.<init>(r4)
            if (r20 == 0) goto L39
            java.lang.String r10 = r1.getHeading()
            xr1.q3$a r0 = new xr1.q3$a
            r2 = r21
            r3 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -352355607(0xffffffffeaff7ae9, float:-1.5442826E26)
            v0.a r3 = p658v0.C76975c.m241306c(r1, r13, r0)
            r4 = 2
            r5 = 0
            r2 = 0
            r0 = r9
            r1 = r10
            androidx.compose.foundation.lazy.InterfaceC2252x.m8447f(r0, r1, r2, r3, r4, r5)
            r14 = r0
            goto L3a
        L39:
            r14 = r9
        L3a:
            xr1.g3 r0 = new xr1.g3
            r0.<init>()
            int r15 = r8.size()
            xr1.q3$p r1 = new xr1.q3$p
            r1.<init>(r0, r8)
            xr1.q3$q r0 = new xr1.q3$q
            r0.<init>(r8)
            r2 = r0
            xr1.q3$r r0 = new xr1.q3$r
            r10 = r19
            r3 = r22
            r11 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r9 = r31
            r12 = r32
            r16 = r1
            r17 = r2
            r1 = r8
            r2 = r21
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            v0.a r0 = p658v0.C76975c.m241306c(r1, r13, r0)
            r1 = r16
            r2 = r17
            r14.mo7967j(r15, r1, r2, r0)
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83817q3.m263880x(lg1.a, java.util.List, boolean, androidx.compose.foundation.lazy.LazyListState, tr1.a, sz2.a, kotlin.jvm.functions.Function0, ur1.d, java.lang.String, java.lang.String, a03.j, md0.u40, bk0.d, kotlin.jvm.functions.Function1, android.content.Context, androidx.compose.foundation.lazy.x):kotlin.Unit");
    }

    /* renamed from: y */
    public static final Object m263881y(int i14, AbstractC63015x item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getCardId();
    }

    /* renamed from: z */
    public static final Unit m263882z(List list, C0083j c0083j, C76257d c76257d, InterfaceC71247a interfaceC71247a, C74043a c74043a, Function1 function1, ActionCards actionCards, Function0 function0, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263878v(list, c0083j, c76257d, interfaceC71247a, c74043a, function1, actionCards, function0, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
