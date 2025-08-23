package p199e4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Le4/g;", "T", "Le4/m;", "", "finalException", "<init>", "(Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.g */
/* loaded from: classes.dex */
public final class C23926g<T> extends AbstractC23932m<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Throwable finalException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23926g(@NotNull Throwable finalException) {
        super(null);
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.finalException = finalException;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Throwable getFinalException() {
        return this.finalException;
    }
}
