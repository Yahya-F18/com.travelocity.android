package a82;

import aw3.InterfaceC5625s0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityCancelAction;
import p251fw.IdentityDeleteAction;
import p251fw.IdentityDeleteDialog;

/* compiled from: DeletePhoneNumberDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J<\u0010\u000b\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"La82/a;", "", "Lfw/e2;", "action", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "toast", "", "onSuccessDelete", "D1", "(Lfw/e2;Lkotlin/jvm/functions/Function1;)V", "Lfw/n1;", "I", "(Lfw/n1;)V", "B", "()V", "Law3/s0;", "Lfw/i2;", "T1", "()Law3/s0;", "deletePhoneNumberDialogState", "Ln0/i1;", "", "O0", "()Ln0/i1;", "showDeletePhoneLoading", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a82.a */
/* loaded from: classes19.dex */
public interface InterfaceC0339a {
    /* renamed from: B */
    void mo936B();

    /* renamed from: D1 */
    void mo937D1(IdentityDeleteAction action, @NotNull Function1<? super String, Unit> onSuccessDelete);

    /* renamed from: I */
    void mo938I(IdentityCancelAction action);

    @NotNull
    /* renamed from: O0 */
    InterfaceC53449i1<Boolean> mo939O0();

    @NotNull
    /* renamed from: T1 */
    InterfaceC5625s0<IdentityDeleteDialog> mo940T1();
}
