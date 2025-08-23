package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lma2/a;", "Lma2/u;", "", "moduleName", "", "payload", "<init>", "(Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getModuleName", "()Ljava/lang/String;", "d", "Z", "b", "()Ljava/lang/Boolean;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.a */
/* loaded from: classes19.dex */
public final class C46516a extends AbstractC46536u {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String moduleName;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46516a(@NotNull String moduleName, boolean z14) {
        super(moduleName, Boolean.valueOf(z14), null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.moduleName = moduleName;
        this.payload = z14;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean getPayload() {
        return Boolean.valueOf(this.payload);
    }
}
