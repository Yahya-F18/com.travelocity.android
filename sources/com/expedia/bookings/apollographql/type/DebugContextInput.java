package com.expedia.bookings.apollographql.type;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugContextInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "", "", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "abacusOverrides", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/AlterMode;", "alterMode", "<init>", "(Ljava/util/List;Lma/w0;)V", "component1", "()Ljava/util/List;", "component2", "()Lma/w0;", "copy", "(Ljava/util/List;Lma/w0;)Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getAbacusOverrides", "Lma/w0;", "getAlterMode", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DebugContextInput {

    @NotNull
    private final List<ExposureInput> abacusOverrides;

    @NotNull
    private final AbstractC46506w0<AlterMode> alterMode;

    /* JADX WARN: Multi-variable type inference failed */
    public DebugContextInput(@NotNull List<ExposureInput> abacusOverrides, @NotNull AbstractC46506w0<? extends AlterMode> alterMode) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        Intrinsics.checkNotNullParameter(alterMode, "alterMode");
        this.abacusOverrides = abacusOverrides;
        this.alterMode = alterMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DebugContextInput copy$default(DebugContextInput debugContextInput, List list, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = debugContextInput.abacusOverrides;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = debugContextInput.alterMode;
        }
        return debugContextInput.copy(list, abstractC46506w0);
    }

    @NotNull
    public final List<ExposureInput> component1() {
        return this.abacusOverrides;
    }

    @NotNull
    public final AbstractC46506w0<AlterMode> component2() {
        return this.alterMode;
    }

    @NotNull
    public final DebugContextInput copy(@NotNull List<ExposureInput> abacusOverrides, @NotNull AbstractC46506w0<? extends AlterMode> alterMode) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        Intrinsics.checkNotNullParameter(alterMode, "alterMode");
        return new DebugContextInput(abacusOverrides, alterMode);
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

    @NotNull
    public final List<ExposureInput> getAbacusOverrides() {
        return this.abacusOverrides;
    }

    @NotNull
    public final AbstractC46506w0<AlterMode> getAlterMode() {
        return this.alterMode;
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
