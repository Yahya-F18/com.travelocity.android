package mo1;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentFormField.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\b\u0012\u0004\u0012\u00020\u00110\rH\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020\"8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%\"\u0004\b&\u0010'R\"\u0010,\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0014\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010+R8\u00103\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0.\u0012\u0006\u0012\u0004\u0018\u00010\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010/\u001a\u0004\b#\u00100\"\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lmo1/i;", "", "", "isFocusable", "", "formFieldName", "<init>", "(ZLjava/lang/String;)V", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "Ljm1/b2;", "k", "()Ljava/util/List;", "Ltg1/b;", "j", "(Ljava/util/List;)Ljava/util/List;", "Z", PhoneLaunchActivity.TAG, "()Z", "b", "Ljava/lang/String;", "getFormFieldName", "()Ljava/lang/String;", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/focus/y;", "()Landroidx/compose/ui/focus/y;", "i", "(Landroidx/compose/ui/focus/y;)V", "focusRequester", "Landroidx/compose/foundation/relocation/b;", "d", "Landroidx/compose/foundation/relocation/b;", "()Landroidx/compose/foundation/relocation/b;", "g", "(Landroidx/compose/foundation/relocation/b;)V", "bringIntoViewRequester", "e", "h", "(Z)V", "isFieldInputted", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setScrollToField", "(Lkotlin/jvm/functions/Function1;)V", "scrollToField", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo1.i */
/* loaded from: classes18.dex */
public abstract class AbstractC52655i {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isFocusable;

    /* renamed from: b, reason: from kotlin metadata */
    public final String formFieldName;

    /* renamed from: c, reason: from kotlin metadata */
    public C3143y focusRequester;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC2306b bringIntoViewRequester;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isFieldInputted;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Continuation<? super Unit>, ? extends Object> scrollToField;

    /* compiled from: PaymentFormField.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentFormField$scrollToField$1", m123675f = "PaymentFormField.kt", m123676l = {25}, m123677m = "invokeSuspend")
    /* renamed from: mo1.i$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210761d;

        public a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AbstractC52655i.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f210761d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC52655i abstractC52655i = AbstractC52655i.this;
                if (abstractC52655i.bringIntoViewRequester != null) {
                    InterfaceC2306b interfaceC2306bM165404b = abstractC52655i.m165404b();
                    this.f210761d = 1;
                    if (InterfaceC2306b.m8646b(interfaceC2306bM165404b, null, this, 1, null) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            AbstractC52655i abstractC52655i2 = AbstractC52655i.this;
            if (abstractC52655i2.focusRequester != null && abstractC52655i2.getIsFocusable()) {
                AbstractC52655i.this.m165405c().m13095g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC52655i() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1563395347);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1563395347, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.field.PaymentFormField.Content (PaymentFormField.kt:34)");
        }
        interfaceC3048a.mo12271u(1337377141);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C2308d.m8649a();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        m165409g((InterfaceC2306b) objMo12199O);
        if (this.isFocusable) {
            interfaceC3048a.mo12271u(1337380918);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            Object obj = objMo12199O2;
            if (objMo12199O2 == companion.m12453a()) {
                C3143y c3143y = new C3143y();
                C52647a.f210713a.m165389a(this.formFieldName, c3143y);
                interfaceC3048a.mo12187I(c3143y);
                obj = c3143y;
            }
            interfaceC3048a.mo12262r();
            m165411i((C3143y) obj);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC2306b m165404b() {
        InterfaceC2306b interfaceC2306b = this.bringIntoViewRequester;
        if (interfaceC2306b != null) {
            return interfaceC2306b;
        }
        Intrinsics.m123828w("bringIntoViewRequester");
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final C3143y m165405c() {
        C3143y c3143y = this.focusRequester;
        if (c3143y != null) {
            return c3143y;
        }
        Intrinsics.m123828w("focusRequester");
        return null;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Continuation<? super Unit>, Object> m165406d() {
        return this.scrollToField;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsFieldInputted() {
        return this.isFieldInputted;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsFocusable() {
        return this.isFocusable;
    }

    /* renamed from: g */
    public final void m165409g(@NotNull InterfaceC2306b interfaceC2306b) {
        Intrinsics.checkNotNullParameter(interfaceC2306b, "<set-?>");
        this.bringIntoViewRequester = interfaceC2306b;
    }

    /* renamed from: h */
    public final void m165410h(boolean z14) {
        this.isFieldInputted = z14;
    }

    /* renamed from: i */
    public final void m165411i(@NotNull C3143y c3143y) {
        Intrinsics.checkNotNullParameter(c3143y, "<set-?>");
        this.focusRequester = c3143y;
    }

    @NotNull
    /* renamed from: j */
    public final List<ValidationError> m165412j(@NotNull List<tg1.ValidationError> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<tg1.ValidationError> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ValidationError(((tg1.ValidationError) it.next()).getInputId(), this.scrollToField));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: k */
    public abstract List<ValidationError> mo165394k();

    public AbstractC52655i(boolean z14, String str) {
        this.isFocusable = z14;
        this.formFieldName = str;
        this.scrollToField = new a(null);
    }

    public /* synthetic */ AbstractC52655i(boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str);
    }
}
