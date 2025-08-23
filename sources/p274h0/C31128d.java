package p274h0;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76927m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;

/* compiled from: PullRefreshIndicatorTransform.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lh0/g;", "state", "", "scale", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lh0/g;Z)Landroidx/compose/ui/Modifier;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h0.d */
/* loaded from: classes.dex */
public final class C31128d {

    /* compiled from: PullRefreshIndicatorTransform.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h0.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public static final a f116616d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m92828a(@NotNull InterfaceC26241c interfaceC26241c) {
            int iM13369b = C3182i0.INSTANCE.m13369b();
            InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iM13369b);
                interfaceC26241c.mo77875z0();
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m92828a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: PullRefreshIndicatorTransform.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h0.d$b */
    public static final class b extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C31131g f116617d;

        /* renamed from: e */
        public final /* synthetic */ boolean f116618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C31131g c31131g, boolean z14) {
            super(1);
            this.f116617d = c31131g;
            this.f116618e = z14;
        }

        /* renamed from: a */
        public final void m92829a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            interfaceC3247z0.mo13165e(this.f116617d.m92845i() - C21067m.m61966g(interfaceC3247z0.getSize()));
            if (!this.f116618e || this.f116617d.m92847k()) {
                return;
            }
            float fMo27573a = C76927m0.m241044f().mo27573a(this.f116617d.m92845i() / this.f116617d.m92848l());
            if (fMo27573a < 0.0f) {
                fMo27573a = 0.0f;
            }
            if (fMo27573a > 1.0f) {
                fMo27573a = 1.0f;
            }
            interfaceC3247z0.mo13171j(fMo27573a);
            interfaceC3247z0.mo13174l(fMo27573a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m92829a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m92827a(@NotNull Modifier modifier, @NotNull C31131g c31131g, boolean z14) {
        return C3244y0.m13758a(C3082j.m12849d(modifier, a.f116616d), new b(c31131g, z14));
    }
}
