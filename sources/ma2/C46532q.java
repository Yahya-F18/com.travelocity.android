package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lma2/q;", "Lma2/u;", "", "moduleName", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "d", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.q */
/* loaded from: classes19.dex */
public final class C46532q extends AbstractC46536u {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String moduleName;

    /* renamed from: d, reason: from kotlin metadata */
    public final Object payload;

    public /* synthetic */ C46532q(String str, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : obj);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46532q(@NotNull String moduleName, Object obj) {
        super(moduleName, obj, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.moduleName = moduleName;
        this.payload = obj;
    }
}
