package zl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: ProductSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\f"}, m122960d2 = {"Lzl2/b;", "Topic", "Lvj0/c;", "", "actionId", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "payload", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zl2.b */
/* loaded from: classes2.dex */
public abstract class AbstractC87984b<Topic> implements InterfaceC77834c<Topic, String> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String actionId;

    public AbstractC87984b(@NotNull String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.actionId = actionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getPayload() {
        return this.actionId;
    }
}
