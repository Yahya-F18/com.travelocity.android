package com.egcomponents.formfield;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.formfield.EGTextArea;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;
import sb3.EGDSTextAreaViewModel;

/* compiled from: EGTextArea.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RC\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 ²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/egcomponents/formfield/EGTextArea;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "Lsb3/o;", "<set-?>", "d", "Ln0/i1;", "getViewModel", "()Lsb3/o;", "setViewModel", "(Lsb3/o;)V", "viewModel", "Lkotlin/Function1;", "", "e", "getOnTextChanged", "()Lkotlin/jvm/functions/Function1;", "setOnTextChanged", "(Lkotlin/jvm/functions/Function1;)V", "onTextChanged", "", TextNodeElement.JSON_PROPERTY_TEXT, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGTextArea extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 viewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onTextChanged;

    /* compiled from: EGTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.formfield.EGTextArea$a */
    public static final class C9500a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f46516e;

        public C9500a(InterfaceC53449i1<String> interfaceC53449i1) {
            this.f46516e = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m37140h(EGTextArea eGTextArea, InterfaceC53449i1 interfaceC53449i1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EGTextArea.m37135e(interfaceC53449i1, it);
            eGTextArea.getOnTextChanged().invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m37141g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1806815401, i14, -1, "com.egcomponents.formfield.EGTextArea.Content.<anonymous> (EGTextArea.kt:28)");
            }
            EGDSTextAreaViewModel eGDSTextAreaViewModelM213976r = EGDSTextAreaViewModel.m213976r(EGTextArea.this.getViewModel(), null, EGTextArea.m37134d(this.f46516e), null, false, null, null, null, null, false, 509, null);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-379888642);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f46516e) | interfaceC3048a.mo12268t(EGTextArea.this);
            final EGTextArea eGTextArea = EGTextArea.this;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f46516e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i33.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EGTextArea.C9500a.m37140h(eGTextArea, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C75355b.m236225d(eGDSTextAreaViewModelM213976r, modifierM7573h, (Function1) objMo12199O, false, false, null, interfaceC3048a, EGDSTextAreaViewModel.f272806m | 48, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37141g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGTextArea(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: c */
    public static final InterfaceC53449i1 m37133c() {
        return C53513x2.m167685f("", null, 2, null);
    }

    /* renamed from: d */
    public static final String m37134d(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: e */
    public static final void m37135e(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: h */
    public static final Unit m37138h(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1675532308);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1675532308, i14, -1, "com.egcomponents.formfield.EGTextArea.Content (EGTextArea.kt:24)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1855386786);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: i33.n0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EGTextArea.m37133c();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        kotlin.Function0.m31514c(C76975c.m241308e(-1806815401, true, new C9500a((InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6)), interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final Function1<CharSequence, Unit> getOnTextChanged() {
        return (Function1) this.onTextChanged.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final EGDSTextAreaViewModel getViewModel() {
        return (EGDSTextAreaViewModel) this.viewModel.getValue();
    }

    public final void setOnTextChanged(@NotNull Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onTextChanged.setValue(function1);
    }

    public final void setViewModel(@NotNull EGDSTextAreaViewModel eGDSTextAreaViewModel) {
        Intrinsics.checkNotNullParameter(eGDSTextAreaViewModel, "<set-?>");
        this.viewModel.setValue(eGDSTextAreaViewModel);
    }

    public /* synthetic */ EGTextArea(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGTextArea(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = C53513x2.m167685f(new EGDSTextAreaViewModel("", null, null, false, null, null, null, null, false, 510, null), null, 2, null);
        this.onTextChanged = C53513x2.m167685f(new Function1() { // from class: i33.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EGTextArea.m37138h((CharSequence) obj);
            }
        }, null, 2, null);
    }
}
