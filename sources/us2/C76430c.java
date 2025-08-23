package us2;

import android.content.res.Configuration;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import us2.C76430c;

/* compiled from: AdViewInWindow.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aX\u0010\r\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0013\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "firstScrolled", "", "windowOffsetFromTop", "", "bottomOffsetFactor", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "visibility", "", "onVisibilityChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLjava/lang/Integer;Ljava/lang/Float;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "screenHeightInPx", OTUXParamsKeys.OT_UX_HEIGHT, "windowTopEdgeOffset", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/w;FILjava/lang/Integer;Ljava/lang/Float;)Z", "adIsVisible", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us2.c */
/* loaded from: classes2.dex */
public final class C76430c {

    /* compiled from: AdViewInWindow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: us2.c$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f309968d;

        /* renamed from: e */
        public final /* synthetic */ Integer f309969e;

        /* renamed from: f */
        public final /* synthetic */ Float f309970f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f309971g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Integer num, Float f14, Function1<? super Boolean, Unit> function1) {
            this.f309968d = z14;
            this.f309969e = num;
            this.f309970f = f14;
            this.f309971g = function1;
        }

        /* renamed from: h */
        private static final Boolean m239468h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: i */
        private static final void m239469i(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
        }

        /* renamed from: k */
        public static final Unit m239470k(boolean z14, InterfaceC42755d interfaceC42755d, Integer num, Float f14, Function1 function1, Configuration configuration, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z15 = z14 && C76430c.m239466f(it, interfaceC42755d.mo6765w1(C42759h.m134762p((float) configuration.screenHeightDp)), C42769r.m134845f(it.mo14052b()), num, f14);
            if (!Intrinsics.m123810e(Boolean.valueOf(z15), m239468h(interfaceC53449i1))) {
                m239469i(interfaceC53449i1, Boolean.valueOf(z15));
                function1.invoke(Boolean.valueOf(z15));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m239471g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(379167347);
            if (C3049b.m12463J()) {
                C3049b.m12472S(379167347, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.viewability.adViewInWindow.<anonymous> (AdViewInWindow.kt:22)");
            }
            interfaceC3048a.mo12271u(-1148139691);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            interfaceC3048a.mo12271u(-1148134267);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f309968d) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(configuration) | interfaceC3048a.mo12268t(this.f309969e) | interfaceC3048a.mo12268t(this.f309970f) | interfaceC3048a.mo12268t(this.f309971g);
            final boolean z14 = this.f309968d;
            final Integer num = this.f309969e;
            final Float f14 = this.f309970f;
            final Function1<Boolean, Unit> function1 = this.f309971g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O2 == companion.m12453a()) {
                Object obj = new Function1() { // from class: us2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C76430c.a.m239470k(z14, interfaceC42755d, num, f14, function1, configuration, interfaceC53449i1, (InterfaceC3348w) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m239471g(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m239463c(@NotNull Modifier modifier, boolean z14, Integer num, Float f14, @NotNull Function1<? super Boolean, Unit> onVisibilityChanged) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onVisibilityChanged, "onVisibilityChanged");
        return C3093f.m12880c(modifier, null, new a(z14, num, f14, onVisibilityChanged), 1, null);
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m239464d(Modifier modifier, boolean z14, Integer num, Float f14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            num = null;
        }
        if ((i14 & 4) != 0) {
            f14 = null;
        }
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: us2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C76430c.m239465e(((Boolean) obj2).booleanValue());
                }
            };
        }
        return m239463c(modifier, z14, num, f14, function1);
    }

    /* renamed from: e */
    public static final Unit m239465e(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final boolean m239466f(InterfaceC3348w interfaceC3348w, float f14, int i14, Integer num, Float f15) {
        int iIntValue = num != null ? num.intValue() : 0;
        float fFloatValue = f15 != null ? f15.floatValue() : 0.0f;
        float fM61897n = C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) + (i14 / 2);
        return interfaceC3348w.isAttached() && fM61897n <= f14 + (fFloatValue * f14) && fM61897n - ((float) iIntValue) >= 0.0f;
    }
}
