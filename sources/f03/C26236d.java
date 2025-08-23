package f03;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginErrors.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lf03/d;", "Lf03/f;", "", "error", "<init>", "(Ljava/lang/String;)V", "d", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f03.d */
/* loaded from: classes2.dex */
public final class C26236d extends AbstractC26238f {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26236d(@NotNull String error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }
}
