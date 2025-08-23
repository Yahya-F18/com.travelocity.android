package i33;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.expediagroup.egds.components.core.views.EGDSTextInputView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: EGDSTextInputViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR1\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Li33/c0;", "Lj23/o;", "Li33/s0;", "Lcom/expediagroup/egds/components/core/views/EGDSTextInputView;", "textInputView", "<init>", "(Lcom/expediagroup/egds/components/core/views/EGDSTextInputView;)V", "viewModel", "", "h", "(Li33/s0;)V", "d", "Lcom/expediagroup/egds/components/core/views/EGDSTextInputView;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TextNodeElement.JSON_PROPERTY_TEXT, "e", "Lkotlin/jvm/functions/Function1;", "textChangedCallback", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.c0 */
/* loaded from: classes3.dex */
public final class C33577c0 extends AbstractC36073o<InterfaceC33609s0> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextInputView textInputView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super CharSequence, Unit> textChangedCallback;

    /* compiled from: EGDSTextInputViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.c0$b */
    public static final class b<T> implements InterfaceC88517g {
        public b() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            EGDSTextInputView eGDSTextInputView = C33577c0.this.textInputView;
            Intrinsics.m123812g(str);
            eGDSTextInputView.setError(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33577c0(@NotNull EGDSTextInputView textInputView) {
        super(textInputView);
        Intrinsics.checkNotNullParameter(textInputView, "textInputView");
        this.textInputView = textInputView;
        this.textChangedCallback = new Function1() { // from class: i33.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33577c0.m99709n((CharSequence) obj);
            }
        };
        textInputView.getEditText().addTextChangedListener(new a());
    }

    /* renamed from: l */
    public static final Unit m99707l(InterfaceC33609s0 interfaceC33609s0, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceC33609s0.onTextChanged(text);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m99708m(C33577c0 c33577c0, InterfaceC33609s0 interfaceC33609s0, View view, boolean z14) {
        if (z14) {
            return;
        }
        String strMo99712a = C33582f.m99718c().mo99712a(c33577c0.textInputView.getInputValue(), interfaceC33609s0.getEgdsValidations());
        if (strMo99712a.length() <= 0) {
            c33577c0.textInputView.m46616m();
        } else {
            interfaceC33609s0.onError();
            c33577c0.textInputView.setError(strMo99712a);
        }
    }

    /* renamed from: n */
    public static final Unit m99709n(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceC33609s0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.textChangedCallback = new Function1() { // from class: i33.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33577c0.m99707l(viewModel, (CharSequence) obj);
            }
        };
        this.textInputView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i33.b0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                C33577c0.m99708m(this.f126814d, viewModel, view, z14);
            }
        });
        C78332b<String> actionErrorListener = viewModel.getActionErrorListener();
        if (actionErrorListener != null) {
            actionErrorListener.subscribe(new b());
        }
        this.textInputView.setViewModel(viewModel.getEgdsTextInputViewModel());
        this.textInputView.getViewModel().m213991x(viewModel.getEgdsTextInputViewModel().m213989v());
    }

    /* compiled from: EGDSTextInputViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"i33/c0$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TextNodeElement.JSON_PROPERTY_TEXT, "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.c0$a */
    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(text, "text");
            C33577c0.this.textChangedCallback.invoke(text);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s14) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s14, int start, int count, int after) {
        }
    }
}
