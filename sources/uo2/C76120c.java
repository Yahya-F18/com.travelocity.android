package uo2;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;
import uo2.C76120c;

/* compiled from: AppShellModifiers.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\" \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"/\u0010\u0011\u001a\u00020\u0004*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\f\u0010\r\"\u0004\b\u0005\u0010\u000e*\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lv1/v;", "", "b", "Lv1/v;", "getAppShellSearchToolsPageMarginKey", "()Lv1/v;", "AppShellSearchToolsPageMarginKey", "Lv1/w;", "<set-?>", "getAppShellSearchToolsPageMargin", "(Lv1/w;)Z", "(Lv1/w;Z)V", "getAppShellSearchToolsPageMargin$delegate", "(Lv1/w;)Ljava/lang/Object;", "appShellSearchToolsPageMargin", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uo2.c */
/* loaded from: classes2.dex */
public final class C76120c {

    /* renamed from: a */
    public static final /* synthetic */ KProperty<Object>[] f308576a = {Reflection.m123844h(new MutablePropertyReference1Impl(C76120c.class, "appShellSearchToolsPageMargin", "getAppShellSearchToolsPageMargin(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1))};

    /* renamed from: b */
    @NotNull
    public static final C77037v<Boolean> f308577b = new C77037v<>("AppShellSearchToolsMargin", null, 2, null);

    /* compiled from: AppShellModifiers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uo2.c$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f308578d = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m238304h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C76120c.m238301b(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m238305g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1844972487);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1844972487, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.tryAddSemanticAppShellPageMargin.<anonymous> (AppShellModifiers.kt:20)");
            }
            if (C76118a.m238294g(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-305543343);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: uo2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C76120c.a.m238304h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                composed = C77028m.m241498f(composed, false, (Function1) objMo12199O, 1, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m238305g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: b */
    public static final void m238301b(InterfaceC77038w interfaceC77038w, boolean z14) {
        f308577b.m241682d(interfaceC77038w, f308576a[0], Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m238302c(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, a.f308578d, 1, null);
    }
}
