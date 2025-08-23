package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAccountTakeOverInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lmd0/yh1;", "", "", "Lmd0/df1;", "inputs", "", "type", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.yh1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityAccountTakeOverInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GraphQLPairInput> inputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String type;

    public IdentityAccountTakeOverInput(@NotNull List<GraphQLPairInput> inputs, @NotNull String type) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(type, "type");
        this.inputs = inputs;
        this.type = type;
    }

    @NotNull
    /* renamed from: a */
    public final List<GraphQLPairInput> m162837a() {
        return this.inputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAccountTakeOverInput)) {
            return false;
        }
        IdentityAccountTakeOverInput identityAccountTakeOverInput = (IdentityAccountTakeOverInput) other;
        return Intrinsics.m123810e(this.inputs, identityAccountTakeOverInput.inputs) && Intrinsics.m123810e(this.type, identityAccountTakeOverInput.type);
    }

    public int hashCode() {
        return (this.inputs.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityAccountTakeOverInput(inputs=" + this.inputs + ", type=" + this.type + ")";
    }
}
