package of0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.RawBatchEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import of0.AbstractC57461k;
import org.jetbrains.annotations.NotNull;
import uf0.BatchId;

/* compiled from: NoOpDataUploader.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lof0/g;", "Lof0/d;", "<init>", "()V", "Lcf0/a;", "context", "", "Lff0/f;", "batch", "", "batchMeta", "Luf0/e;", "batchId", "Lof0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Ljava/util/List;[BLuf0/e;)Lof0/k;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: of0.g */
/* loaded from: classes17.dex */
public final class C57457g implements InterfaceC57454d {
    @Override // of0.InterfaceC57454d
    @NotNull
    /* renamed from: a */
    public AbstractC57461k mo179464a(@NotNull DatadogContext context, @NotNull List<RawBatchEvent> batch, byte[] batchMeta, BatchId batchId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(batch, "batch");
        return AbstractC57461k.l.f228346e;
    }
}
