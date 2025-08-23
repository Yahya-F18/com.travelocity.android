package l13;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f23.InterfaceC26302c;
import java.util.List;
import kotlin.C45950b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.BasicBlock;
import o03.BlockProperties;
import o03.Section;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import x03.EnumC81264a;

/* compiled from: SectionBlock.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lo03/t8$a;", "Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/t8$a;Lf23/c;Landroidx/compose/runtime/a;I)V", "", "Lo03/c$a;", "", "b", "(Ljava/util/List;)Z", "Lx03/a;", "alignment", "Li2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx03/a;)I", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l13.j */
/* loaded from: classes3.dex */
public final class C42751j {

    /* compiled from: SectionBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f170417a;

        static {
            int[] iArr = new int[EnumC81264a.values().length];
            try {
                iArr[EnumC81264a.f335562h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81264a.f335563i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC81264a.f335561g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f170417a = iArr;
        }
    }

    /* compiled from: SectionBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: l13.j$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<BasicBlock.Element> f170418d;

        /* renamed from: e */
        public final /* synthetic */ BlockProperties f170419e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f170420f;

        /* renamed from: g */
        public final /* synthetic */ int f170421g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<BasicBlock.Element> list, BlockProperties blockProperties, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170418d = list;
            this.f170419e = blockProperties;
            this.f170420f = interfaceC26302c;
            this.f170421g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1095136864, i14, -1, "com.eg.universal_login.ui.common.component.composition.toView.<anonymous> (SectionBlock.kt:47)");
            }
            List<BasicBlock.Element> list = this.f170418d;
            BlockProperties blockProperties = this.f170419e;
            float fM144706b = C45950b.m144706b(blockProperties != null ? blockProperties.getInternalSpace() : null, interfaceC3048a, 0);
            BlockProperties blockProperties2 = this.f170419e;
            C42745d.m134697b(list, this.f170420f, fM144706b, this.f170421g, C45950b.m144706b(blockProperties2 != null ? blockProperties2.getBottomSpace() : null, interfaceC3048a, 0), interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SectionBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.j$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Section.Block f170422d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170423e;

        /* renamed from: f */
        public final /* synthetic */ int f170424f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Section.Block block, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170422d = block;
            this.f170423e = interfaceC26302c;
            this.f170424f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42751j.m134714c(this.f170422d, this.f170423e, interfaceC3048a, C53512x1.m167679a(this.f170424f | 1));
        }
    }

    /* renamed from: a */
    public static final int m134712a(EnumC81264a enumC81264a) {
        int i14 = enumC81264a == null ? -1 : a.f170417a[enumC81264a.ordinal()];
        return i14 != 2 ? i14 != 3 ? C33519j.INSTANCE.m99528d() : C33519j.INSTANCE.m99525a() : C33519j.INSTANCE.m99529e();
    }

    /* renamed from: b */
    public static final boolean m134713b(List<BasicBlock.Element> list) {
        return list.size() == 1 && list.get(0).getErrorStandardMessageCard() != null;
    }

    /* renamed from: c */
    public static final void m134714c(@NotNull Section.Block block, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        float fM144706b;
        BasicBlock.Properties properties;
        BlockProperties blockProperties;
        EnumC81264a alignment;
        BasicBlock.Properties properties2;
        BlockProperties blockProperties2;
        BasicBlock.Properties properties3;
        Intrinsics.checkNotNullParameter(block, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(636978917);
        if (C3049b.m12463J()) {
            C3049b.m12472S(636978917, i14, -1, "com.eg.universal_login.ui.common.component.composition.toView (SectionBlock.kt:16)");
        }
        BasicBlock basicBlock = block.getBasicBlock();
        BlockProperties blockProperties3 = (basicBlock == null || (properties3 = basicBlock.getProperties()) == null) ? null : properties3.getBlockProperties();
        BasicBlock basicBlock2 = block.getBasicBlock();
        List<BasicBlock.Element> listM176161b = basicBlock2 != null ? basicBlock2.m176161b() : null;
        List<BasicBlock.Element> list = listM176161b;
        if (list != null && !list.isEmpty()) {
            interfaceC3048aMo12172C.mo12197N(649935469);
            if (m134713b(listM176161b)) {
                fM144706b = C42759h.m134762p(0);
            } else {
                fM144706b = C45950b.m144706b(blockProperties3 != null ? blockProperties3.getTopSpace() : null, interfaceC3048aMo12172C, 0);
            }
            float f14 = fM144706b;
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            BasicBlock basicBlock3 = block.getBasicBlock();
            int iM134712a = m134712a((basicBlock3 == null || (properties2 = basicBlock3.getProperties()) == null || (blockProperties2 = properties2.getBlockProperties()) == null) ? null : blockProperties2.getAlignment());
            BasicBlock basicBlock4 = block.getBasicBlock();
            if (basicBlock4 != null && (properties = basicBlock4.getProperties()) != null && (blockProperties = properties.getBlockProperties()) != null && (alignment = blockProperties.getAlignment()) != null) {
                int i15 = a.f170417a[alignment.ordinal()];
                bVarM12808k = i15 != 1 ? i15 != 2 ? i15 != 3 ? companion.m12808k() : companion.m12804g() : companion.m12807j() : companion.m12808k();
            }
            C45950b.m144705a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, f14, 0.0f, 0.0f, 13, null), bVarM12808k, C76975c.m241305b(interfaceC3048aMo12172C, -1095136864, true, new b(listM176161b, blockProperties3, viewModel, iM134712a)), interfaceC3048aMo12172C, 384, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(block, viewModel, i14));
        }
    }
}
