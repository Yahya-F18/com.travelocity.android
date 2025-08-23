package com.expedia.bookings.androidcommon.mojo.adapters.localstate;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ILocalStateContext.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BD\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012'\u0010\u0005\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J*\u0010\u0014\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006HÆ\u0003JJ\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032)\b\u0002\u0010\u0005\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R2\u0010\u0005\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", "", "properties", "", "", "update", "Lkotlin/Function1;", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStatePropertyMutation;", "Lkotlin/ParameterName;", "name", "mutations", "", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "getProperties", "()Ljava/util/Map;", "getUpdate", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ILocalStateContext {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, String> properties;

    @NotNull
    private final Function1<List<? extends LocalStatePropertyMutation>, Unit> update;

    /* JADX WARN: Multi-variable type inference failed */
    public ILocalStateContext(@NotNull Map<String, String> properties, @NotNull Function1<? super List<? extends LocalStatePropertyMutation>, Unit> update) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(update, "update");
        this.properties = properties;
        this.update = update;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ILocalStateContext copy$default(ILocalStateContext iLocalStateContext, Map map, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = iLocalStateContext.properties;
        }
        if ((i14 & 2) != 0) {
            function1 = iLocalStateContext.update;
        }
        return iLocalStateContext.copy(map, function1);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.properties;
    }

    @NotNull
    public final Function1<List<? extends LocalStatePropertyMutation>, Unit> component2() {
        return this.update;
    }

    @NotNull
    public final ILocalStateContext copy(@NotNull Map<String, String> properties, @NotNull Function1<? super List<? extends LocalStatePropertyMutation>, Unit> update) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(update, "update");
        return new ILocalStateContext(properties, update);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ILocalStateContext)) {
            return false;
        }
        ILocalStateContext iLocalStateContext = (ILocalStateContext) other;
        return Intrinsics.m123810e(this.properties, iLocalStateContext.properties) && Intrinsics.m123810e(this.update, iLocalStateContext.update);
    }

    @NotNull
    public final Map<String, String> getProperties() {
        return this.properties;
    }

    @NotNull
    public final Function1<List<? extends LocalStatePropertyMutation>, Unit> getUpdate() {
        return this.update;
    }

    public int hashCode() {
        return (this.properties.hashCode() * 31) + this.update.hashCode();
    }

    @NotNull
    public String toString() {
        return "ILocalStateContext(properties=" + this.properties + ", update=" + this.update + ")";
    }
}
