package l13;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f23.InterfaceC26302c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import o03.BasicBlock;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import y13.C84665d;

/* compiled from: ListElement.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a<\u0010\n\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"", "Lo03/c$a;", "Lf23/c;", "viewModel", "Ll2/h;", "internalSpace", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "bottomSpace", "", "b", "(Ljava/util/List;Lf23/c;FIFLandroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: l13.d */
/* loaded from: classes3.dex */
public final class C42745d {

    /* compiled from: ListElement.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<BasicBlock.Element> f170385d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170386e;

        /* renamed from: f */
        public final /* synthetic */ float f170387f;

        /* renamed from: g */
        public final /* synthetic */ int f170388g;

        /* renamed from: h */
        public final /* synthetic */ float f170389h;

        /* renamed from: i */
        public final /* synthetic */ int f170390i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<BasicBlock.Element> list, InterfaceC26302c interfaceC26302c, float f14, int i14, float f15, int i15) {
            super(2);
            this.f170385d = list;
            this.f170386e = interfaceC26302c;
            this.f170387f = f14;
            this.f170388g = i14;
            this.f170389h = f15;
            this.f170390i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42745d.m134697b(this.f170385d, this.f170386e, this.f170387f, this.f170388g, this.f170389h, interfaceC3048a, C53512x1.m167679a(this.f170390i | 1));
        }
    }

    /* renamed from: a */
    public static final boolean m134696a(List<BasicBlock.Element> list, int i14) {
        for (BasicBlock.Element element : list.subList(i14 + 1, list.size())) {
            if (element.getPasswordStrengthInput() != null || element.getEmailInput() != null || element.getTextInput() != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m134697b(@NotNull List<BasicBlock.Element> toView, @NotNull InterfaceC26302c interfaceC26302c, float f14, int i14, float f15, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(toView, "$this$toView");
        InterfaceC26302c viewModel = interfaceC26302c;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1564006006);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1564006006, i15, -1, "com.eg.universal_login.ui.common.component.composition.toView (ListElement.kt:21)");
        }
        Iterator<BasicBlock.Element> it = toView.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            boolean zM134694f = C42743b.m134694f(it.next(), viewModel, f15, C84665d.m266454a(interfaceC3048aMo12172C, 0), m134696a(toView, i16) ? C21173r.INSTANCE.m62153b() : C21173r.INSTANCE.m62155d(), i14, interfaceC3048aMo12172C, (i15 & 112) | 8 | ((i15 >> 6) & 896) | (458752 & (i15 << 6)), 0);
            interfaceC3048aMo12172C.mo12197N(649935955);
            if (i16 != toView.size() - 1 && toView.size() > 1 && zM134694f) {
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, f14), "SPACE_BETWEEN_COMPONENTS"), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12221Z();
            viewModel = interfaceC26302c;
            i16 = i17;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(toView, interfaceC26302c, f14, i14, f15, i15));
        }
    }
}
