package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugContextInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/xd0;", "", "", "Lmd0/lw0;", "abacusOverrides", "Lma/w0;", "Lmd0/pk;", "alterMode", "<init>", "(Ljava/util/List;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lma/w0;)Lmd0/xd0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lma/w0;", "d", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.xd0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DebugContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ExposureInput> abacusOverrides;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC49889pk> alterMode;

    /* JADX WARN: Multi-variable type inference failed */
    public DebugContextInput(@NotNull List<ExposureInput> abacusOverrides, @NotNull AbstractC46506w0<? extends EnumC49889pk> alterMode) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        Intrinsics.checkNotNullParameter(alterMode, "alterMode");
        this.abacusOverrides = abacusOverrides;
        this.alterMode = alterMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ DebugContextInput m162243b(DebugContextInput debugContextInput, List list, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = debugContextInput.abacusOverrides;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = debugContextInput.alterMode;
        }
        return debugContextInput.m162244a(list, abstractC46506w0);
    }

    @NotNull
    /* renamed from: a */
    public final DebugContextInput m162244a(@NotNull List<ExposureInput> abacusOverrides, @NotNull AbstractC46506w0<? extends EnumC49889pk> alterMode) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        Intrinsics.checkNotNullParameter(alterMode, "alterMode");
        return new DebugContextInput(abacusOverrides, alterMode);
    }

    @NotNull
    /* renamed from: c */
    public final List<ExposureInput> m162245c() {
        return this.abacusOverrides;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<EnumC49889pk> m162246d() {
        return this.alterMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugContextInput)) {
            return false;
        }
        DebugContextInput debugContextInput = (DebugContextInput) other;
        return Intrinsics.m123810e(this.abacusOverrides, debugContextInput.abacusOverrides) && Intrinsics.m123810e(this.alterMode, debugContextInput.alterMode);
    }

    public int hashCode() {
        return (this.abacusOverrides.hashCode() * 31) + this.alterMode.hashCode();
    }

    @NotNull
    public String toString() {
        return "DebugContextInput(abacusOverrides=" + this.abacusOverrides + ", alterMode=" + this.alterMode + ")";
    }

    public /* synthetic */ DebugContextInput(List list, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
