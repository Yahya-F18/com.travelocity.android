package mu1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import mu1.InterfaceC53208b;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusableField.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmu1/b;", "", "", "hasFocus", "Lkotlin/Function0;", "", "onValidationCompleted", "k", "(ZLkotlin/jvm/functions/Function0;)V", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mu1.b */
/* loaded from: classes18.dex */
public interface InterfaceC53208b {

    /* compiled from: FocusableField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mu1.b$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ void m166925b(InterfaceC53208b interfaceC53208b, boolean z14, Function0 function0, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFocusChange");
            }
            if ((i14 & 2) != 0) {
                function0 = new Function0() { // from class: mu1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InterfaceC53208b.a.m166926c();
                    }
                };
            }
            interfaceC53208b.mo114298k(z14, function0);
        }

        /* renamed from: c */
        public static Unit m166926c() {
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    void mo114298k(boolean hasFocus, @NotNull Function0<Unit> onValidationCompleted);
}
