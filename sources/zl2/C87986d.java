package zl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl2.AbstractC87983a;

/* compiled from: ProductSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lzl2/d;", "Lzl2/b;", "Lzl2/a$b;", "", "actionId", "<init>", "(Ljava/lang/String;)V", "b", "Lzl2/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzl2/a$b;", "topic", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zl2.d */
/* loaded from: classes2.dex */
public final class C87986d extends AbstractC87984b<AbstractC87983a.b> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC87983a.b topic;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C87986d(@NotNull String actionId) {
        super(actionId);
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.topic = AbstractC87983a.b.f364123a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: c, reason: from getter */
    public AbstractC87983a.b getTopic() {
        return this.topic;
    }
}
