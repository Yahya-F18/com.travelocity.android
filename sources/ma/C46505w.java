package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lma/w;", "Lma/a0;", "ofType", "<init>", "(Lma/a0;)V", "Lma/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/x;", "Lma/a0;", "b", "()Lma/a0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.w */
/* loaded from: classes12.dex */
public final class C46505w extends AbstractC46461a0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC46461a0 ofType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46505w(@NotNull AbstractC46461a0 ofType) {
        super(null);
        Intrinsics.checkNotNullParameter(ofType, "ofType");
        this.ofType = ofType;
    }

    @Override // ma.AbstractC46461a0
    @NotNull
    /* renamed from: a */
    public AbstractC46507x mo146334a() {
        return this.ofType.mo146334a();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC46461a0 getOfType() {
        return this.ofType;
    }
}
