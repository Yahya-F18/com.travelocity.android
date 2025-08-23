package g22;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import e22.C23881b;
import f22.InterfaceC26297a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kv0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import y12.ModalConfig;
import y12.TemplateComponent;
import za3.C87004d;

/* compiled from: Modal.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a1\u0010\u0015\u001a\u00020\u00072\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "Lkotlin/Function0;", "", "onDismissRequest", "r", "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ly12/j0;", "config", "", "content", "G", "(Landroidx/compose/ui/Modifier;Ly12/j0;Ljava/util/List;Lf22/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "x", "Ln0/i1;", "", "modal", "B", "(Ln0/i1;Landroidx/compose/ui/Modifier;Lf22/a;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.k1 */
/* loaded from: classes19.dex */
public final class C28777k1 {

    /* compiled from: Modal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g22.k1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f106794d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f106795e;

        /* renamed from: f */
        public final /* synthetic */ List<TemplateComponent> f106796f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26297a f106797g;

        /* compiled from: Modal.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: g22.k1$a$a, reason: collision with other inner class name */
        public static final class C89713a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<TemplateComponent> f106798d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC26297a f106799e;

            public C89713a(List<TemplateComponent> list, InterfaceC26297a interfaceC26297a) {
                this.f106798d = list;
                this.f106799e = interfaceC26297a;
            }

            /* renamed from: a */
            public final void m85771a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-848186042, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ModalEmpty.<anonymous>.<anonymous> (Modal.kt:130)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), "MODAL_CONTENT");
                List<TemplateComponent> list = this.f106798d;
                InterfaceC26297a interfaceC26297a = this.f106799e;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a.mo12271u(-480730026);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C23881b.m70231b((TemplateComponent) it.next(), interfaceC26297a, null, interfaceC3048a, 0, 4);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m85771a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Modifier modifier, C2738f2 c2738f2, List<TemplateComponent> list, InterfaceC26297a interfaceC26297a) {
            this.f106794d = modifier;
            this.f106795e = c2738f2;
            this.f106796f = list;
            this.f106797g = interfaceC26297a;
        }

        /* renamed from: a */
        public final void m85770a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836257499, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ModalEmpty.<anonymous> (Modal.kt:123)");
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-848186042, true, new C89713a(this.f106796f, this.f106797g), interfaceC3048a, 54)), C3519q2.m15206a(this.f106794d, "MODAL"), this.f106795e, false, false, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | 24576 | (C2738f2.f14586e << 6), 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85770a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Modal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g22.k1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TemplateComponent> f106800d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26297a f106801e;

        public b(List<TemplateComponent> list, InterfaceC26297a interfaceC26297a) {
            this.f106800d = list;
            this.f106801e = interfaceC26297a;
        }

        /* renamed from: a */
        public final void m85772a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-754094533, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ModalWithToolbar.<anonymous> (Modal.kt:71)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(Modifier.INSTANCE, "MODAL_CONTENT"), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            List<TemplateComponent> list = this.f106800d;
            InterfaceC26297a interfaceC26297a = this.f106801e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1335634311);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C23881b.m70231b((TemplateComponent) it.next(), interfaceC26297a, null, interfaceC3048a, 0, 4);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85772a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Modal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g22.k1$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f106802a;

        static {
            int[] iArr = new int[kv0.values().length];
            try {
                iArr[kv0.f194620i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f106802a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m85732A(Modifier modifier, ModalConfig modalConfig, List list, InterfaceC26297a interfaceC26297a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85767x(modifier, modalConfig, list, interfaceC26297a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Deprecated
    /* renamed from: B */
    public static final void m85733B(@NotNull final InterfaceC53449i1<String> modal, Modifier modifier, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modal, "modal");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-804088011);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modal) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-804088011, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ModalReceiver (Modal.kt:152)");
            }
            String value = modal.getValue();
            if (value == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier4 = modifier3;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.x0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28777k1.m85734C(modal, modifier4, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            final Modifier modifier5 = modifier3;
            TemplateComponent templateComponentResolve = viewModel.resolve(value);
            if (templateComponentResolve == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.y0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28777k1.m85735D(modal, modifier5, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048a2.mo12271u(1481140579);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28777k1.m85736E(modal);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            m85761r(modifier5, templateComponentResolve, viewModel, (Function0) objMo12199O, interfaceC3048a2, (i16 & 896) | ((i16 >> 3) & 14), 0);
            modifier2 = modifier5;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: g22.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28777k1.m85737F(modal, modifier2, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m85734C(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85733B(interfaceC53449i1, modifier, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m85735D(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85733B(interfaceC53449i1, modifier, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m85736E(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m85737F(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85733B(interfaceC53449i1, modifier, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85738G(final androidx.compose.p019ui.Modifier r26, final y12.ModalConfig r27, final java.util.List<y12.TemplateComponent> r28, final f22.InterfaceC26297a r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g22.C28777k1.m85738G(androidx.compose.ui.Modifier, y12.j0, java.util.List, f22.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m85739H() {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m85740I(Modifier modifier, ModalConfig modalConfig, List list, InterfaceC26297a interfaceC26297a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85738G(modifier, modalConfig, list, interfaceC26297a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m85741J(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m85742K(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m85743L(Modifier modifier, ModalConfig modalConfig, List list, InterfaceC26297a interfaceC26297a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85738G(modifier, modalConfig, list, interfaceC26297a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m85761r(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        boolean z14;
        final Modifier modifier2;
        final Function0<Unit> function03;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1059904440);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(element) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-404646060);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: g22.t0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28777k1.m85762s();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1059904440, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Modal (Modal.kt:38)");
            }
            ModalConfig modal = element.getElement().getConfig().getModal();
            if (modal == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier3 = modifier;
                    final Function0<Unit> function04 = function02;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.b1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28777k1.m85763t(modifier3, element, viewModel, function04, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier4 = modifier;
            final Function0<Unit> function05 = function02;
            List<String> listM266413c = element.m266413c();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM266413c.iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentResolve = viewModel.resolve((String) it.next());
                if (templateComponentResolve != null) {
                    arrayList.add(templateComponentResolve);
                }
            }
            if (modal.getToolbar() == null) {
                interfaceC3048aMo12172C.mo12271u(341046917);
                interfaceC3048aMo12172C.mo12271u(-404638660);
                z14 = (i16 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: g22.c1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28777k1.m85764u(function05);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m85767x(modifier4, modal, arrayList, viewModel, (Function0) objMo12199O2, interfaceC3048a2, (i16 & 14) | ((i16 << 3) & 7168), 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(341159199);
                interfaceC3048a2.mo12271u(-404634852);
                z14 = (i16 & 7168) == 2048;
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: g22.d1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28777k1.m85765v(function05);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                m85738G(modifier4, modal, arrayList, viewModel, (Function0) objMo12199O3, interfaceC3048a2, (i16 & 14) | ((i16 << 3) & 7168), 0);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
            function03 = function05;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28777k1.m85766w(modifier2, element, viewModel, function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m85762s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m85763t(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85761r(modifier, templateComponent, interfaceC26297a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m85764u(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m85765v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m85766w(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85761r(modifier, templateComponent, interfaceC26297a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85767x(final androidx.compose.p019ui.Modifier r22, y12.ModalConfig r23, final java.util.List<y12.TemplateComponent> r24, final f22.InterfaceC26297a r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g22.C28777k1.m85767x(androidx.compose.ui.Modifier, y12.j0, java.util.List, f22.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m85768y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m85769z(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }
}
