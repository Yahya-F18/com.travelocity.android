package x03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugContextInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lx03/j;", "", "", "Lx03/g0;", "abacusOverrides", "Lma/w0;", "Lx03/b;", "alterMode", "<init>", "(Ljava/util/List;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.j, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class DebugContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ExposureInput> abacusOverrides;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC81269b> alterMode;

    /* JADX WARN: Multi-variable type inference failed */
    public DebugContextInput(@NotNull List<ExposureInput> abacusOverrides, @NotNull AbstractC46506w0<? extends EnumC81269b> alterMode) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        Intrinsics.checkNotNullParameter(alterMode, "alterMode");
        this.abacusOverrides = abacusOverrides;
        this.alterMode = alterMode;
    }

    @NotNull
    /* renamed from: a */
    public final List<ExposureInput> m257116a() {
        return this.abacusOverrides;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<EnumC81269b> m257117b() {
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
