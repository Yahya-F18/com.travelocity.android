package wx3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2724d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p658v0.C76975c;
import wx3.C81047f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: VacDebugInfo.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lwx3/f;", "", "<init>", "()V", "Lma/w0;", "", "conversationID", "participantID", "variant", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "buildVersion", "subscriptionId", "", "i", "(Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "Lkotlin/Function0;", "onDismiss", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "h", "(Landroid/content/Context;)V", "", "Lwx3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "infoList", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wx3.f */
/* loaded from: classes11.dex */
public final class C81047f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<DebugData> infoList = new ArrayList();

    /* compiled from: VacDebugInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wx3.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Context f334799e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f334800f;

        public a(Context context, Function0<Unit> function0) {
            this.f334799e = context;
            this.f334800f = function0;
        }

        /* renamed from: h */
        public static final Unit m256350h(C81047f c81047f, Context context) {
            c81047f.m256347h(context);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256351g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1244915168, i14, -1, "travelerchat.testtool.DebugView.ShowDebugInfo.<anonymous> (VacDebugInfo.kt:70)");
            }
            final C81047f c81047f = C81047f.this;
            final Context context = this.f334799e;
            Function0<Unit> function0 = this.f334800f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, "COPY", false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(1212071251);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c81047f) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wx3.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81047f.a.m256350h(c81047f, context);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048a, 6, 12);
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, "DONE", false, false, false, null, 122, null), function0, null, null, interfaceC3048a, 6, 12);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256351g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacDebugInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wx3.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: wx3.f$b$a */
        public static final class a extends Lambda implements Function1 {

            /* renamed from: d */
            public static final a f334802d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((DebugData) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(DebugData debugData) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: wx3.f$b$b, reason: collision with other inner class name */
        public static final class C90295b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f334803d;

            /* renamed from: e */
            public final /* synthetic */ List f334804e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90295b(Function1 function1, List list) {
                super(1);
                this.f334803d = function1;
                this.f334804e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f334803d.invoke(this.f334804e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: wx3.f$b$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f334805d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(4);
                this.f334805d = list;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                DebugData debugData = (DebugData) this.f334805d.get(i14);
                interfaceC3048a.mo12271u(2076401475);
                C18465v0.m46468a(debugData.getProperty() + " : " + debugData.getValue(), new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public b() {
        }

        /* renamed from: h */
        public static final Unit m256353h(C81047f c81047f, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List list = c81047f.infoList;
            LazyColumn.mo7967j(list.size(), null, new C90295b(a.f334802d, list), C76975c.m241306c(-632812321, true, new c(list)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256354g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-389569411, i14, -1, "travelerchat.testtool.DebugView.ShowDebugInfo.<anonymous> (VacDebugInfo.kt:60)");
            }
            interfaceC3048a.mo12271u(-343762261);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(C81047f.this);
            final C81047f c81047f = C81047f.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wx3.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81047f.b.m256353h(c81047f, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256354g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final Unit m256342c() {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m256343d(C81047f c81047f, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c81047f.m256346e(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public final void m256346e(Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function0<Unit> function02;
        int i16;
        final Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2052755304);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function02 = function0;
        } else if ((i14 & 6) == 0) {
            function02 = function0;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function02) ? 4 : 2) | i14;
        } else {
            function02 = function0;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function02;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(872989691);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wx3.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81047f.m256342c();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function03 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function03 = function02;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2052755304, i16, -1, "travelerchat.testtool.DebugView.ShowDebugInfo (VacDebugInfo.kt:47)");
            }
            C2724d.m10749a(function03, C76975c.m241308e(-1244915168, true, new a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), function03), interfaceC3048aMo12172C, 54), C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), C81042a.f334786a.m256336a(), C76975c.m241308e(-389569411, true, new b(), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, (i16 & 14) | 28080, 416);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wx3.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81047f.m256343d(this.f334791d, function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public final void m256347h(Context context) {
        StringBuilder sb4 = new StringBuilder();
        for (DebugData debugData : this.infoList) {
            sb4.append(debugData.getProperty() + ": " + debugData.getValue() + "\n");
        }
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Debug Data", sb4.toString()));
        Toast.makeText(context, "Text copied to clipboard", 1).show();
    }

    /* renamed from: i */
    public final void m256348i(@NotNull AbstractC46506w0<String> conversationID, @NotNull AbstractC46506w0<String> participantID, @NotNull AbstractC46506w0<String> variant, String duaid, @NotNull AbstractC46506w0<String> buildVersion, String subscriptionId) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(participantID, "participantID");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        this.infoList.add(new DebugData("ConversationID", String.valueOf(conversationID.m146515a())));
        this.infoList.add(new DebugData("ParticipantID", String.valueOf(participantID.m146515a())));
        this.infoList.add(new DebugData("Variant", String.valueOf(variant.m146515a())));
        this.infoList.add(new DebugData("duaID", duaid));
        this.infoList.add(new DebugData("Build Version", String.valueOf(buildVersion.m146515a())));
        this.infoList.add(new DebugData("SubscriptionId", String.valueOf(subscriptionId)));
    }
}
