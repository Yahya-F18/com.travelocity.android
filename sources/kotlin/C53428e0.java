package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositionLocal.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/e0;", "T", "Ln0/u1;", "Ln0/r2;", "policy", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Ln0/r2;Lkotlin/jvm/functions/Function0;)V", "value", "Ln0/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Ln0/v1;", "b", "Ln0/r2;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.e0 */
/* loaded from: classes.dex */
public final class C53428e0<T> extends AbstractC53500u1<T> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53489r2<T> policy;

    public C53428e0(@NotNull InterfaceC53489r2<T> interfaceC53489r2, @NotNull Function0<? extends T> function0) {
        super(function0);
        this.policy = interfaceC53489r2;
    }

    @Override // kotlin.AbstractC53500u1
    @NotNull
    /* renamed from: c */
    public C53504v1<T> mo167396c(T value) {
        return new C53504v1<>(this, value, value == null, this.policy, null, null, true);
    }
}
