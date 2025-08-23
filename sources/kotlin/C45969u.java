package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18467w0;
import f23.InterfaceC26302c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.EgdsToast;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68193r;

/* compiled from: Toast.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lo03/m0;", "Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/m0;Lf23/c;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.u */
/* loaded from: classes3.dex */
public final class C45969u {

    /* compiled from: Toast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.u$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsToast f184787d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184788e;

        /* renamed from: f */
        public final /* synthetic */ int f184789f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EgdsToast egdsToast, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184787d = egdsToast;
            this.f184788e = interfaceC26302c;
            this.f184789f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45969u.m144822a(this.f184787d, this.f184788e, interfaceC3048a, C53512x1.m167679a(this.f184789f | 1));
        }
    }

    /* renamed from: a */
    public static final void m144822a(@NotNull EgdsToast egdsToast, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(egdsToast, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(62836924);
        if (C3049b.m12463J()) {
            C3049b.m12472S(62836924, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToToast (Toast.kt:15)");
        }
        viewModel.mo78139I2(egdsToast.getText());
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(companion2.m12812o(), false, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7571f);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        C18467w0.m46480b(c2024l.mo7508d(companion, companion2.m12799b()), viewModel.getToastState().getValue(), EnumC68193r.f272842d, interfaceC3048aMo12172C, 384, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(egdsToast, viewModel, i14));
        }
    }
}
