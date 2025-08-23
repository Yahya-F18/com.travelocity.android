package i33;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFormFieldViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR1\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Li33/j0;", "Lj23/o;", "Li33/l0;", "Lcom/eg/android/ui/components/input/UDSFormField;", "formField", "<init>", "(Lcom/eg/android/ui/components/input/UDSFormField;)V", "viewModel", "", PhoneLaunchActivity.TAG, "(Li33/l0;)V", "d", "Lcom/eg/android/ui/components/input/UDSFormField;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TextNodeElement.JSON_PROPERTY_TEXT, "e", "Lkotlin/jvm/functions/Function1;", "textChangedCallback", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.j0 */
/* loaded from: classes3.dex */
public final class C33591j0 extends AbstractC36073o<InterfaceViewOnClickListenerC33595l0> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSFormField formField;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super CharSequence, Unit> textChangedCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33591j0(@NotNull UDSFormField formField) {
        super(formField);
        Intrinsics.checkNotNullParameter(formField, "formField");
        this.formField = formField;
        this.textChangedCallback = new Function1() { // from class: i33.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33591j0.m99732h((CharSequence) obj);
            }
        };
        formField.addTextWatcher(new a());
    }

    /* renamed from: g */
    public static final Unit m99731g(InterfaceViewOnClickListenerC33595l0 interfaceViewOnClickListenerC33595l0, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceViewOnClickListenerC33595l0.onTextChanged(text);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m99732h(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceViewOnClickListenerC33595l0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.textChangedCallback = new Function1() { // from class: i33.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33591j0.m99731g(viewModel, (CharSequence) obj);
            }
        };
        UDSFormField uDSFormField = this.formField;
        uDSFormField.setText(viewModel.getValue());
        uDSFormField.setLabel(viewModel.getLabel());
        uDSFormField.setOnClickListener(viewModel);
        DrawableResource.ResIdHolder leftIcon = viewModel.getLeftIcon();
        Integer numValueOf = leftIcon != null ? Integer.valueOf(leftIcon.getId()) : null;
        DrawableResource.ResIdHolder rightIcon = viewModel.getRightIcon();
        Integer numValueOf2 = rightIcon != null ? Integer.valueOf(rightIcon.getId()) : null;
        if (numValueOf == null) {
            uDSFormField.setLeftDrawable((Drawable) null);
        } else {
            uDSFormField.setLeftDrawable(numValueOf.intValue());
        }
        if (numValueOf2 == null) {
            uDSFormField.setRightDrawable((Drawable) null);
        } else {
            uDSFormField.setRightDrawable(numValueOf2.intValue());
        }
        uDSFormField.setError(viewModel.isError(), viewModel.getErrorMessage());
        uDSFormField.isFieldEditable(viewModel.isEditable());
        uDSFormField.setTag(viewModel.getTag());
    }

    /* compiled from: EGFormFieldViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"i33/j0$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TextNodeElement.JSON_PROPERTY_TEXT, "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.j0$a */
    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(text, "text");
            C33591j0.this.textChangedCallback.invoke(text);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s14) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s14, int start, int count, int after) {
        }
    }
}
