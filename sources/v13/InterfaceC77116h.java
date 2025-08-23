package v13;

import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import o03.Validations;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityStateModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014R,\u0010\u0018\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lv13/h;", "", "", "id", "value", "", "Lo03/ab;", "validationList", "", "c2", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lv13/g;", "W", "(Ljava/lang/String;)Lv13/g;", "R2", "(Ljava/lang/String;Ljava/lang/String;)V", "t0", "(Ljava/lang/String;)V", "Ln0/i1;", "k", "()Ln0/i1;", "Lkotlin/Function1;", "d3", "()Lkotlin/jvm/functions/Function1;", "inputsResolver", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.h */
/* loaded from: classes3.dex */
public interface InterfaceC77116h {
    /* renamed from: R2 */
    void mo78150R2(@NotNull String id4, @NotNull String value);

    /* renamed from: W */
    InputModel mo78157W(@NotNull String id4);

    /* renamed from: c2 */
    void mo78174c2(@NotNull String id4, String value, List<Validations> validationList);

    @NotNull
    /* renamed from: d3 */
    Function1<List<String>, List<String>> mo78177d3();

    @NotNull
    /* renamed from: k */
    InterfaceC53449i1<String> mo78189k();

    /* renamed from: t0 */
    void mo78199t0(@NotNull String id4);
}
