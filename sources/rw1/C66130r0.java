package rw1;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88673l;
import kotlin.C88680n0;
import kotlin.C88683o0;
import kotlin.C88693r1;
import kotlin.C90423g0;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC88677m0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.ox4;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileSettingsQuery;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rw1.C66130r0;
import rw1.InterfaceC66098b0;
import rz2.C66903q;
import sw1.C70046b0;
import sw1.C70062r;
import sw1.C70069y;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileLegal;
import tm.UniversalProfileLoginInformationSettings;
import tm.UniversalProfileTravelerSettings;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SettingsBasePage.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a_\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aM\u0010\u001d\u001a\u00020\u00122\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001aM\u0010 \u001a\u00020\u00122\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0007\u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0001¢\u0006\u0004\b \u0010!\u001a;\u0010&\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b&\u0010'\u001aA\u0010,\u001a\u00020\u00122\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120)\u0012\u0006\u0012\u0004\u0018\u00010*0(2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0007¢\u0006\u0004\b,\u0010-¨\u00060²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lrw1/c0;", "handler", "Lzv1/m0;", "refresh", "", "Lmd0/ox4;", "", "cardMap", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "t", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lrw1/c0;Lzv1/m0;Ljava/util/Map;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lrm/i$b;", "state", "Lrw1/x0;", "viewModel", "Lkotlin/Function0;", "retry", "u", "(Ln0/d3;Ljava/util/Map;Lrw1/x0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lrw1/a0;", "B", "(Ln0/d3;Ljava/util/Map;Lrw1/a0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltm/he;", "settings", "Lrw1/w;", "composableSource", "o", "(Ltm/he;Lrw1/a0;Lrw1/w;Ljava/util/Map;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "showToast", "H", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.r0 */
/* loaded from: classes18.dex */
public final class C66130r0 {

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw1.r0$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC66139w f265537d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileLoginInformationSettings f265538e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC66096a0 f265539f;

        public a(InterfaceC66139w interfaceC66139w, UniversalProfileLoginInformationSettings universalProfileLoginInformationSettings, InterfaceC66096a0 interfaceC66096a0) {
            this.f265537d = interfaceC66139w;
            this.f265538e = universalProfileLoginInformationSettings;
            this.f265539f = interfaceC66096a0;
        }

        /* renamed from: a */
        public final void m207366a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1347032696, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.Settings.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsBasePage.kt:266)");
            }
            this.f265537d.mo207403a(this.f265538e, this.f265539f, C3519q2.m15206a(Modifier.INSTANCE, "LOGIN_SECTION"), interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m207366a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw1.r0$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileTravelerSettings f265540d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC66139w f265541e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC66096a0 f265542f;

        /* renamed from: g */
        public final /* synthetic */ Map<ox4, String> f265543g;

        public b(UniversalProfileTravelerSettings universalProfileTravelerSettings, InterfaceC66139w interfaceC66139w, InterfaceC66096a0 interfaceC66096a0, Map<ox4, String> map) {
            this.f265540d = universalProfileTravelerSettings;
            this.f265541e = interfaceC66139w;
            this.f265542f = interfaceC66096a0;
            this.f265543g = map;
        }

        /* renamed from: a */
        public final void m207367a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1458439741, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.Settings.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsBasePage.kt:274)");
            }
            this.f265541e.mo207407e(this.f265540d.getPreferences().getUniversalProfilePreferences(), this.f265542f, this.f265543g, C3519q2.m15206a(Modifier.INSTANCE, "PREFERENCES_SECTION"), interfaceC3048a, 3072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m207367a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw1.r0$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC66139w f265544d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileLegal f265545e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC66096a0 f265546f;

        public c(InterfaceC66139w interfaceC66139w, UniversalProfileLegal universalProfileLegal, InterfaceC66096a0 interfaceC66096a0) {
            this.f265544d = interfaceC66139w;
            this.f265545e = universalProfileLegal;
            this.f265546f = interfaceC66096a0;
        }

        /* renamed from: a */
        public final void m207368a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-518974287, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.Settings.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsBasePage.kt:285)");
            }
            this.f265544d.mo207405c(this.f265545e, this.f265546f, C3519q2.m15206a(Modifier.INSTANCE, "LEGAL_SECTION"), interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m207368a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw1.r0$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileTravelerSettings f265547d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC66139w f265548e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC66096a0 f265549f;

        public d(UniversalProfileTravelerSettings universalProfileTravelerSettings, InterfaceC66139w interfaceC66139w, InterfaceC66096a0 interfaceC66096a0) {
            this.f265547d = universalProfileTravelerSettings;
            this.f265548e = interfaceC66139w;
            this.f265549f = interfaceC66096a0;
        }

        /* renamed from: a */
        public final void m207369a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-206962132, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.Settings.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsBasePage.kt:289)");
            }
            this.f265548e.mo207404b(this.f265547d.getAccountManagement().getUniversalProfileAccountManagementSettings(), this.f265549f, C3519q2.m15206a(Modifier.INSTANCE, "MANAGEMENT_SECTION"), interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m207369a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$1$1", m123675f = "SettingsBasePage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rw1.r0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265550d;

        /* renamed from: e */
        public final /* synthetic */ C66142x0 f265551e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileSettingsQuery f265552f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f265553g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f265554h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C66142x0 c66142x0, UniversalProfileSettingsQuery universalProfileSettingsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f265551e = c66142x0;
            this.f265552f = universalProfileSettingsQuery;
            this.f265553g = enumC81214a;
            this.f265554h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f265551e, this.f265552f, this.f265553g, this.f265554h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f265550d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f265551e.mo241L2(this.f265552f, this.f265553g, this.f265554h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$4$1", m123675f = "SettingsBasePage.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: rw1.r0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265555d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f265556e;

        /* renamed from: f */
        public final /* synthetic */ C66142x0 f265557f;

        /* renamed from: g */
        public final /* synthetic */ C2831w2 f265558g;

        /* compiled from: SettingsBasePage.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$4$1$1", m123675f = "SettingsBasePage.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: rw1.r0$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f265559d;

            /* renamed from: e */
            public /* synthetic */ Object f265560e;

            /* renamed from: f */
            public final /* synthetic */ C66142x0 f265561f;

            /* renamed from: g */
            public final /* synthetic */ C2831w2 f265562g;

            /* compiled from: SettingsBasePage.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$4$1$1$1", m123675f = "SettingsBasePage.kt", m123676l = {148}, m123677m = "invokeSuspend")
            /* renamed from: rw1.r0$f$a$a, reason: collision with other inner class name */
            public static final class C90102a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f265563d;

                /* renamed from: e */
                public final /* synthetic */ C66142x0 f265564e;

                /* renamed from: f */
                public final /* synthetic */ C2831w2 f265565f;

                /* compiled from: SettingsBasePage.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$4$1$1$1$1", m123675f = "SettingsBasePage.kt", m123676l = {149}, m123677m = "invokeSuspend")
                /* renamed from: rw1.r0$f$a$a$a, reason: collision with other inner class name */
                public static final class C90103a extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f265566d;

                    /* renamed from: e */
                    public /* synthetic */ Object f265567e;

                    /* renamed from: f */
                    public final /* synthetic */ C2831w2 f265568f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C90103a(C2831w2 c2831w2, Continuation<? super C90103a> continuation) {
                        super(2, continuation);
                        this.f265568f = c2831w2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C90103a c90103a = new C90103a(this.f265568f, continuation);
                        c90103a.f265567e = obj;
                        return c90103a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f265566d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            String str = (String) this.f265567e;
                            C2749h3 snackbarHostState = this.f265568f.getSnackbarHostState();
                            this.f265566d = 1;
                            if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return ((C90103a) create(str, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90102a(C66142x0 c66142x0, C2831w2 c2831w2, Continuation<? super C90102a> continuation) {
                    super(2, continuation);
                    this.f265564e = c66142x0;
                    this.f265565f = c2831w2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90102a(this.f265564e, this.f265565f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f265563d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5605i0<String> interfaceC5605i0M207419o3 = this.f265564e.m207419o3();
                        C90103a c90103a = new C90103a(this.f265565f, null);
                        this.f265563d = 1;
                        if (C5608k.m25696k(interfaceC5605i0M207419o3, c90103a, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90102a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C66142x0 c66142x0, C2831w2 c2831w2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f265561f = c66142x0;
                this.f265562g = c2831w2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f265561f, this.f265562g, continuation);
                aVar.f265560e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f265559d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C84086k.m264625d((InterfaceC84103o0) this.f265560e, null, null, new C90102a(this.f265561f, this.f265562g, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC4126q abstractC4126q, C66142x0 c66142x0, C2831w2 c2831w2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f265556e = abstractC4126q;
            this.f265557f = c66142x0;
            this.f265558g = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f265556e, this.f265557f, this.f265558g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f265555d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f265556e;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                a aVar = new a(this.f265557f, this.f265558g, null);
                this.f265555d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsBasePage$5$1", m123675f = "SettingsBasePage.kt", m123676l = {157}, m123677m = "invokeSuspend")
    /* renamed from: rw1.r0$g */
    public static final class g extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265569d;

        /* renamed from: e */
        public /* synthetic */ Object f265570e;

        /* renamed from: f */
        public final /* synthetic */ C2831w2 f265571f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2831w2 c2831w2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f265571f = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f265571f, continuation);
            gVar.f265570e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f265569d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = (String) this.f265570e;
                C2749h3 snackbarHostState = this.f265571f.getSnackbarHostState();
                this.f265569d = 1;
                if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((g) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rw1.r0$h */
    public static final class h implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<UniversalProfileSettingsQuery.Data>> f265572d;

        /* renamed from: e */
        public final /* synthetic */ Map<ox4, String> f265573e;

        /* renamed from: f */
        public final /* synthetic */ C66142x0 f265574f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f265575g;

        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileSettingsQuery.Data>> interfaceC53426d3, Map<ox4, String> map, C66142x0 c66142x0, Function0<Unit> function0) {
            this.f265572d = interfaceC53426d3;
            this.f265573e = map;
            this.f265574f = c66142x0;
            this.f265575g = function0;
        }

        /* renamed from: a */
        public final void m207370a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1644028604, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePage.<anonymous> (SettingsBasePage.kt:170)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, it);
            InterfaceC53426d3<AbstractC76863d<UniversalProfileSettingsQuery.Data>> interfaceC53426d3 = this.f265572d;
            Map<ox4, String> map = this.f265573e;
            C66142x0 c66142x0 = this.f265574f;
            Function0<Unit> function0 = this.f265575g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C66130r0.m207332B(interfaceC53426d3, map, c66142x0, function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m207370a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsSignalSubscribers$1$1", m123675f = "SettingsBasePage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rw1.r0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265576d;

        /* renamed from: e */
        public /* synthetic */ Object f265577e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f265578f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f265579g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f265580h;

        /* compiled from: SettingsBasePage.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageKt$SettingsSignalSubscribers$1$1$1$1", m123675f = "SettingsBasePage.kt", m123676l = {316}, m123677m = "invokeSuspend")
        /* renamed from: rw1.r0$i$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f265581d;

            /* renamed from: e */
            public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f265582e;

            /* renamed from: f */
            public final /* synthetic */ C88683o0 f265583f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, C88683o0 c88683o0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f265582e = function2;
                this.f265583f = c88683o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f265582e, this.f265583f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f265581d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function2<String, Continuation<? super Unit>, Object> function2 = this.f265582e;
                    String toast = this.f265583f.getTopic().getToast();
                    this.f265581d = 1;
                    if (function2.invoke(toast, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC77835d interfaceC77835d, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Function0<Unit> function0, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f265578f = interfaceC77835d;
            this.f265579g = function2;
            this.f265580h = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final Unit m207373w(InterfaceC84103o0 interfaceC84103o0, Function2 function2, C88683o0 c88683o0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(function2, c88683o0, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final Unit m207374x(Function0 function0, C88680n0 c88680n0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f265578f, this.f265579g, this.f265580h, continuation);
            iVar.f265577e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f265576d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f265577e;
            InterfaceC77835d interfaceC77835d = this.f265578f;
            KClass kClassM123839c = Reflection.m123839c(C88683o0.class);
            final Function2<String, Continuation<? super Unit>, Object> function2 = this.f265579g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: rw1.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C66130r0.i.m207373w(interfaceC84103o0, function2, (C88683o0) obj2);
                }
            }, 12, null);
            InterfaceC77835d interfaceC77835d2 = this.f265578f;
            KClass kClassM123839c2 = Reflection.m123839c(C88680n0.class);
            final Function0<Unit> function0 = this.f265580h;
            InterfaceC77835d.a.m244739a(interfaceC77835d2, kClassM123839c2, interfaceC84103o0, null, null, new Function1() { // from class: rw1.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C66130r0.i.m207374x(function0, (C88680n0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m207331A(C66142x0 c66142x0, UniversalProfileSettingsQuery universalProfileSettingsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        c66142x0.mo241L2(universalProfileSettingsQuery, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m207332B(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileSettingsQuery.Data>> state, @NotNull final Map<ox4, String> cardMap, @NotNull final InterfaceC66096a0 handler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<UniversalProfileTravelerSettings.Analytic> listM231306b;
        UniversalProfileTravelerSettings.Analytic analytic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cardMap, "cardMap");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-618585833);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardMap) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-618585833, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePageContent (SettingsBasePage.kt:187)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<UniversalProfileSettingsQuery.Data> value = state.getValue();
            UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent = null;
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-174985411);
                UniversalProfileTravelerSettings universalProfileTravelerSettings = ((UniversalProfileSettingsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformation().getUniversalProfileTravelerSettings();
                if (universalProfileTravelerSettings != null && (listM231306b = universalProfileTravelerSettings.m231306b()) != null && (analytic = (UniversalProfileTravelerSettings.Analytic) CollectionsKt.firstOrNull(listM231306b)) != null) {
                    universalProfileImpressionAnalyticEvent = analytic.getUniversalProfileImpressionAnalyticEvent();
                }
                if (universalProfileTravelerSettings != null) {
                    interfaceC3048aMo12172C.mo12271u(-174727398);
                    C88643b.m278528d(universalProfileImpressionAnalyticEvent, tracking);
                    m207354o(universalProfileTravelerSettings, handler, C66137v.f265599a, cardMap, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | ((i15 >> 3) & 112) | 384);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-174444678);
                    C88693r1.m278635g("User Account Settings", tracking, retry, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-174223245);
                    C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(-282740508);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-174139142);
                    interfaceC3048aMo12172C.mo12271u(-282711783);
                    if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                        interfaceC3048aMo12172C.mo12271u(-282709393);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion.m12453a()) {
                            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        if (m207333C(interfaceC53449i1)) {
                            interfaceC3048aMo12172C.mo12271u(-282699964);
                            boolean z14 = (i15 & 7168) == 2048;
                            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                            if (z14 || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: rw1.o0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C66130r0.m207335E(retry, interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                            }
                            Function0 function0 = (Function0) objMo12199O2;
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12271u(-282703872);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: rw1.p0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C66130r0.m207336F(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            C90465s0.m278640b(function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C88693r1.m278635g("User Account Settings", tracking, retry, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66130r0.m207337G(state, cardMap, handler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final boolean m207333C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m207334D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final Unit m207335E(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m207334D(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m207336F(InterfaceC53449i1 interfaceC53449i1) {
        m207334D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m207337G(InterfaceC53426d3 interfaceC53426d3, Map map, InterfaceC66096a0 interfaceC66096a0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207332B(interfaceC53426d3, map, interfaceC66096a0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m207338H(@NotNull final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> showToast, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1141262646);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1141262646, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.SettingsSignalSubscribers (SettingsBasePage.kt:306)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1918686653);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(showToast);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(interfaceC77835d, showToast, retry, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66130r0.m207339I(showToast, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m207339I(Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207338H(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m207354o(@NotNull final UniversalProfileTravelerSettings settings, @NotNull final InterfaceC66096a0 handler, @NotNull final InterfaceC66139w composableSource, @NotNull final Map<ox4, String> cardMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(composableSource, "composableSource");
        Intrinsics.checkNotNullParameter(cardMap, "cardMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1367726579);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(settings) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(composableSource) : interfaceC3048aMo12172C.mo12203Q(composableSource) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardMap) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1367726579, i16, -1, "com.eg.shareduicomponents.customerprofile.settings.Settings (SettingsBasePage.kt:244)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String title = settings.getHeading().getUniversalProfileHeading().getTitle();
            if (title == null) {
                title = "";
            }
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TOOLBAR");
            interfaceC3048aMo12172C.mo12271u(-550737207);
            int i17 = i16 & 112;
            boolean z14 = i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rw1.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66130r0.m207355p(handler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            composableSource.mo207406d(title, modifierM15206a, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i16 << 3) & 7168) | 48);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(c18518c.m48144E5(interfaceC3048aMo12172C, i18));
            boolean z15 = false;
            Modifier modifierM6778d = C1882e.m6778d(companion, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-550728745);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: rw1.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66130r0.m207356q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O2, 1, null), "LAZY_COLUMN");
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48493w5(interfaceC3048aMo12172C, i18));
            interfaceC3048aMo12172C.mo12271u(-550720818);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(settings) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(composableSource)));
            if (i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) {
                z15 = true;
            }
            boolean zMo12203Q2 = zMo12203Q | z15 | interfaceC3048aMo12172C.mo12203Q(cardMap);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: rw1.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66130r0.m207357r(settings, composableSource, handler, cardMap, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a2, null, interfaceC2006f1M7338a, false, fVarM7434o, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 234);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66130r0.m207358s(settings, handler, composableSource, cardMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m207355p(InterfaceC66096a0 interfaceC66096a0) {
        interfaceC66096a0.handle(InterfaceC66098b0.a.f265454a);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m207356q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(0, 0));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m207357r(UniversalProfileTravelerSettings universalProfileTravelerSettings, InterfaceC66139w interfaceC66139w, InterfaceC66096a0 interfaceC66096a0, Map map, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        UniversalProfileLoginInformationSettings universalProfileLoginInformationSettings = universalProfileTravelerSettings.getLoginInformation().getUniversalProfileLoginInformationSettings();
        if (universalProfileLoginInformationSettings.getHeading() != null || !universalProfileLoginInformationSettings.m232096b().isEmpty()) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1347032696, true, new a(interfaceC66139w, universalProfileLoginInformationSettings, interfaceC66096a0)), 3, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1458439741, true, new b(universalProfileTravelerSettings, interfaceC66139w, interfaceC66096a0, map)), 3, null);
        UniversalProfileTravelerSettings.Legal legal = universalProfileTravelerSettings.getLegal();
        UniversalProfileLegal universalProfileLegal = legal != null ? legal.getUniversalProfileLegal() : null;
        if (universalProfileLegal != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-518974287, true, new c(interfaceC66139w, universalProfileLegal, interfaceC66096a0)), 3, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-206962132, true, new d(universalProfileTravelerSettings, interfaceC66139w, interfaceC66096a0)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m207358s(UniversalProfileTravelerSettings universalProfileTravelerSettings, InterfaceC66096a0 interfaceC66096a0, InterfaceC66139w interfaceC66139w, Map map, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207354o(universalProfileTravelerSettings, interfaceC66096a0, interfaceC66139w, map, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m207359t(@org.jetbrains.annotations.NotNull final md0.ContextInput r32, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r33, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r34, @org.jetbrains.annotations.NotNull final rw1.InterfaceC66100c0 r35, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC88677m0 r36, @org.jetbrains.annotations.NotNull final java.util.Map<md0.ox4, java.lang.String> r37, wz2.EnumC81214a r38, uz2.EnumC76865f r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rw1.C66130r0.m207359t(md0.u40, md0.qu4, md0.nt4, rw1.c0, zv1.m0, java.util.Map, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final void m207360u(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileSettingsQuery.Data>> state, @NotNull final Map<ox4, String> cardMap, @NotNull final C66142x0 viewModel, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cardMap, "cardMap");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(78148222);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardMap) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(78148222, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.SettingsBasePage (SettingsBasePage.kt:140)");
            }
            C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3);
            AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1233292323);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lifecycle) | interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12268t(c2831w2M11213g);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new f(lifecycle, viewModel, c2831w2M11213g, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-1233282045);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c2831w2M11213g);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new g(c2831w2M11213g, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 6;
            m207338H((Function2) objMo12199O2, retry, interfaceC3048aMo12172C, i16 & 112);
            C2821u2.m11207a(null, c2831w2M11213g, null, null, C66097b.f265451a.m207317a(), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1644028604, true, new h(state, cardMap, viewModel, retry), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24576, 12582912, 131053);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C70069y.m218650k(viewModel, retry, interfaceC3048a2, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66130r0.m207362w(state, cardMap, viewModel, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m207361v(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, InterfaceC66100c0 interfaceC66100c0, InterfaceC88677m0 interfaceC88677m0, Map map, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207359t(contextInput, universalProfileContextInput, universalProfileClientInfoInput, interfaceC66100c0, interfaceC88677m0, map, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m207362w(InterfaceC53426d3 interfaceC53426d3, Map map, C66142x0 c66142x0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207360u(interfaceC53426d3, map, c66142x0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final AbstractC4086d1 m207363x(C0083j c0083j, InterfaceC74591w interfaceC74591w, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput) {
        return new C70062r(c0083j, interfaceC74591w, universalProfileContextInput, universalProfileClientInfoInput);
    }

    /* renamed from: y */
    public static final AbstractC4086d1 m207364y(C70062r c70062r) {
        return new C70046b0(c70062r);
    }

    /* renamed from: z */
    public static final AbstractC4086d1 m207365z(InterfaceC0087n interfaceC0087n, C70046b0 c70046b0, InterfaceC66100c0 interfaceC66100c0, InterfaceC74591w interfaceC74591w, InterfaceC74589u interfaceC74589u) {
        return new C66142x0(interfaceC0087n, c70046b0, interfaceC66100c0, interfaceC74591w, interfaceC74589u);
    }
}
