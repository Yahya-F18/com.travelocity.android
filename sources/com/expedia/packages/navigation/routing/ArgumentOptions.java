package com.expedia.packages.navigation.routing;

import kotlin.AbstractC33731g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArgumentOptions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R&\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/navigation/routing/ArgumentOptions;", "", "Li7/g0;", "type", "", "optional", "<init>", "(Li7/g0;Z)V", "Li7/g0;", "getType", "()Li7/g0;", "setType", "(Li7/g0;)V", "Z", "getOptional", "()Z", "setOptional", "(Z)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ArgumentOptions {
    public static final int $stable = 8;
    private boolean optional;

    @NotNull
    private AbstractC33731g0<?> type;

    /* JADX WARN: Multi-variable type inference failed */
    public ArgumentOptions() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public final boolean getOptional() {
        return this.optional;
    }

    @NotNull
    public final AbstractC33731g0<?> getType() {
        return this.type;
    }

    public final void setOptional(boolean z14) {
        this.optional = z14;
    }

    public final void setType(@NotNull AbstractC33731g0<?> abstractC33731g0) {
        Intrinsics.checkNotNullParameter(abstractC33731g0, "<set-?>");
        this.type = abstractC33731g0;
    }

    public ArgumentOptions(@NotNull AbstractC33731g0<?> type, boolean z14) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.optional = z14;
    }

    public /* synthetic */ ArgumentOptions(AbstractC33731g0 abstractC33731g0, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC33731g0.f127391m : abstractC33731g0, (i14 & 2) != 0 ? false : z14);
    }
}
