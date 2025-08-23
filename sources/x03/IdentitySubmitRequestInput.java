package x03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySubmitRequestInput.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010 ¨\u0006\""}, m122960d2 = {"Lx03/j2;", "", "", "Lx03/p0;", "atoInputs", "", "context", "Lx03/k0;", "input", "Lma/w0;", "migrationContextInput", "Lx03/b2;", "socialInput", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lma/w0;", "()Lma/w0;", "e", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.j2, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentitySubmitRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GraphQLPairInput> input;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> migrationContextInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentitySocialInput> socialInput;

    public IdentitySubmitRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull String context, @NotNull List<GraphQLPairInput> input, @NotNull AbstractC46506w0<String> migrationContextInput, @NotNull AbstractC46506w0<IdentitySocialInput> socialInput) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(migrationContextInput, "migrationContextInput");
        Intrinsics.checkNotNullParameter(socialInput, "socialInput");
        this.atoInputs = atoInputs;
        this.context = context;
        this.input = input;
        this.migrationContextInput = migrationContextInput;
        this.socialInput = socialInput;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m257122a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final List<GraphQLPairInput> m257124c() {
        return this.input;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m257125d() {
        return this.migrationContextInput;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<IdentitySocialInput> m257126e() {
        return this.socialInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySubmitRequestInput)) {
            return false;
        }
        IdentitySubmitRequestInput identitySubmitRequestInput = (IdentitySubmitRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identitySubmitRequestInput.atoInputs) && Intrinsics.m123810e(this.context, identitySubmitRequestInput.context) && Intrinsics.m123810e(this.input, identitySubmitRequestInput.input) && Intrinsics.m123810e(this.migrationContextInput, identitySubmitRequestInput.migrationContextInput) && Intrinsics.m123810e(this.socialInput, identitySubmitRequestInput.socialInput);
    }

    public int hashCode() {
        return (((((((this.atoInputs.hashCode() * 31) + this.context.hashCode()) * 31) + this.input.hashCode()) * 31) + this.migrationContextInput.hashCode()) * 31) + this.socialInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentitySubmitRequestInput(atoInputs=" + this.atoInputs + ", context=" + this.context + ", input=" + this.input + ", migrationContextInput=" + this.migrationContextInput + ", socialInput=" + this.socialInput + ")";
    }
}
