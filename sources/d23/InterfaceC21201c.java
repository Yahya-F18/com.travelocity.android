package d23;

import androidx.compose.runtime.InterfaceC3048a;
import h23.InterfaceC31268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ld23/c;", "", "Ld23/e;", "screen", "Lkotlin/Function1;", "Lh23/a;", "", "navigateTo", "Lkotlin/Function0;", "showSharedUiScreen", "(Ld23/e;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;", "", "email", "phoneNumber", "", "performIdentityUserAuthenticatorsListQuery", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.c */
/* loaded from: classes3.dex */
public interface InterfaceC21201c {

    /* compiled from: SharedUIProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: d23.c$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m62294a(InterfaceC21201c interfaceC21201c, String str, String str2, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performIdentityUserAuthenticatorsListQuery");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            return interfaceC21201c.performIdentityUserAuthenticatorsListQuery(str, str2, continuation);
        }
    }

    Object performIdentityUserAuthenticatorsListQuery(String str, String str2, @NotNull Continuation<? super Boolean> continuation);

    @NotNull
    Function2<InterfaceC3048a, Integer, Unit> showSharedUiScreen(@NotNull EnumC21203e screen, @NotNull Function1<? super InterfaceC31268a, Unit> navigateTo);
}
