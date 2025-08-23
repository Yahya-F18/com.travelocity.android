package i33;

import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i33.C33618x;
import j23.AbstractC36073o;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p658v0.C76975c;
import sb3.EnumC68191p;

/* compiled from: EGDSTextInputComposeViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Li33/x;", "Lj23/o;", "Li33/r0;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li33/r0;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "", "fieldValue", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.x */
/* loaded from: classes3.dex */
public final class C33618x extends AbstractC36073o<TextInputComposeAttributes> {

    /* renamed from: e */
    public static final int f126889e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGDSTextInputComposeViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i33.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextInputComposeAttributes f126891d;

        /* compiled from: EGDSTextInputComposeViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: i33.x$a$a, reason: collision with other inner class name */
        public static final class C89783a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TextInputComposeAttributes f126892d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f126893e;

            public C89783a(TextInputComposeAttributes textInputComposeAttributes, InterfaceC3127m interfaceC3127m) {
                this.f126892d = textInputComposeAttributes;
                this.f126893e = interfaceC3127m;
            }

            /* renamed from: i */
            public static final String m99784i(InterfaceC53449i1<String> interfaceC53449i1) {
                return interfaceC53449i1.getValue();
            }

            /* renamed from: k */
            public static final void m99785k(InterfaceC53449i1<String> interfaceC53449i1, String str) {
                interfaceC53449i1.setValue(str);
            }

            /* renamed from: m */
            public static final Unit m99786m(InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
                Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
                InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
                return Unit.f159932a;
            }

            /* renamed from: n */
            public static final Unit m99787n(TextInputComposeAttributes textInputComposeAttributes, InterfaceC53449i1 interfaceC53449i1, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                m99785k(interfaceC53449i1, it);
                textInputComposeAttributes.m99758d().invoke(it);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m99788h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1855275983, i14, -1, "com.egcomponents.formfield.EGDSTextInputComposeViewHolder.bindViewModel.<anonymous>.<anonymous> (EGDSTextInputComposeViewHolder.kt:29)");
                }
                interfaceC3048a.mo12271u(1324095291);
                TextInputComposeAttributes textInputComposeAttributes = this.f126892d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(textInputComposeAttributes.getValue(), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                String label = this.f126892d.getLabel();
                String strM99784i = m99784i(interfaceC53449i1);
                EnumC68191p textInputType = this.f126892d.getTextInputType();
                String placeholder = this.f126892d.getPlaceholder();
                String errorMessage = this.f126892d.getErrorMessage();
                int iM62153b = C21173r.INSTANCE.m62153b();
                boolean enabled = this.f126892d.getEnabled();
                boolean required = this.f126892d.getRequired();
                interfaceC3048a.mo12271u(1324114336);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f126893e);
                final InterfaceC3127m interfaceC3127m = this.f126893e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: i33.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33618x.a.C89783a.m99786m(interfaceC3127m, (InterfaceC2642u) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C2644v c2644v = new C2644v((Function1) objMo12199O2, null, null, null, null, null, 62, null);
                boolean readOnly = this.f126892d.getReadOnly();
                interfaceC3048a.mo12271u(1324120117);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f126892d);
                final TextInputComposeAttributes textInputComposeAttributes2 = this.f126892d;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: i33.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33618x.a.C89783a.m99787n(textInputComposeAttributes2, interfaceC53449i1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C75356c.m236281d(label, null, textInputType, strM99784i, placeholder, errorMessage, null, null, null, enabled, required, readOnly, iM62153b, c2644v, null, null, null, (Function1) objMo12199O3, interfaceC3048a, 0, 384, 115138);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m99788h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(TextInputComposeAttributes textInputComposeAttributes) {
            this.f126891d = textInputComposeAttributes;
        }

        /* renamed from: a */
        public final void m99781a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(137370694, i14, -1, "com.egcomponents.formfield.EGDSTextInputComposeViewHolder.bindViewModel.<anonymous> (EGDSTextInputComposeViewHolder.kt:27)");
            }
            Function0.m31514c(C76975c.m241308e(-1855275983, true, new C89783a(this.f126891d, (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h())), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99781a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33618x(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull TextInputComposeAttributes viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(137370694, true, new a(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
