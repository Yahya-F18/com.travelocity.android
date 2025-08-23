package v13;

import java.util.List;
import kotlin.Metadata;
import o03.IdentityOtherOptionsSignInAction;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityStateModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001Jg\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lv13/b;", "", "", "id", "", "noErrorRules", "visibilityRule", "availabilityRule", "Lo03/s5;", "submitAction", "Lo03/t3;", "identityOtherOptionsSignInAction", "", "isEnabled", "isVisible", "", "Z1", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lo03/s5;Lo03/t3;ZZ)V", "Lv13/a;", "E2", "(Ljava/lang/String;)Lv13/a;", "newAction", "S", "(Ljava/lang/String;Lo03/s5;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Z", "(Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.b */
/* loaded from: classes3.dex */
public interface InterfaceC77110b {

    /* compiled from: IdentityStateModel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v13.b$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m241869a(InterfaceC77110b interfaceC77110b, String str, List list, List list2, List list3, IdentitySubmitAction identitySubmitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initButtonState");
            }
            interfaceC77110b.mo78166Z1(str, list, list2, list3, identitySubmitAction, (i14 & 32) != 0 ? null : identityOtherOptionsSignInAction, z14, z15);
        }

        /* renamed from: b */
        public static /* synthetic */ void m241870b(InterfaceC77110b interfaceC77110b, String str, IdentitySubmitAction identitySubmitAction, Boolean bool, Boolean bool2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onButtonUpdate");
            }
            if ((i14 & 4) != 0) {
                bool = null;
            }
            if ((i14 & 8) != 0) {
                bool2 = null;
            }
            interfaceC77110b.mo78152S(str, identitySubmitAction, bool, bool2);
        }
    }

    /* renamed from: E2 */
    ButtonModel mo78134E2(@NotNull String id4);

    /* renamed from: S */
    void mo78152S(@NotNull String id4, IdentitySubmitAction newAction, Boolean isEnabled, Boolean isVisible);

    /* renamed from: Z */
    void mo78165Z(@NotNull String id4);

    /* renamed from: Z1 */
    void mo78166Z1(@NotNull String id4, @NotNull List<String> noErrorRules, @NotNull List<String> visibilityRule, @NotNull List<String> availabilityRule, IdentitySubmitAction submitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean isEnabled, boolean isVisible);
}
