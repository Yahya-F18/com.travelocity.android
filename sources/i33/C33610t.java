package i33;

import com.egcomponents.formfield.EGTextArea;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTextAreaViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m122960d2 = {"Li33/t;", "Lj23/o;", "Li33/q0;", "Lcom/egcomponents/formfield/EGTextArea;", "textAreaView", "<init>", "(Lcom/egcomponents/formfield/EGTextArea;)V", "viewModel", "", "d", "(Li33/q0;)V", "Lcom/egcomponents/formfield/EGTextArea;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.t */
/* loaded from: classes3.dex */
public final class C33610t extends AbstractC36073o<InterfaceC33605q0> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGTextArea textAreaView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33610t(@NotNull EGTextArea textAreaView) {
        super(textAreaView);
        Intrinsics.checkNotNullParameter(textAreaView, "textAreaView");
        this.textAreaView = textAreaView;
    }

    /* renamed from: e */
    public static final Unit m99765e(InterfaceC33605q0 interfaceC33605q0, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceC33605q0.onTextChanged(text);
        return Unit.f159932a;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceC33605q0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        EGTextArea eGTextArea = this.textAreaView;
        eGTextArea.setViewModel(viewModel.getEgdsTextAreaViewModel());
        eGTextArea.setOnTextChanged(new Function1() { // from class: i33.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33610t.m99765e(viewModel, (CharSequence) obj);
            }
        });
    }
}
