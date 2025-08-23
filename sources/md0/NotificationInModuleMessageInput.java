package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationInModuleMessageInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmd0/te2;", "", "Lma/w0;", "Lmd0/ve2;", "moduleName", "Lmd0/ue2;", "name", "<init>", "(Lma/w0;Lmd0/ue2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/ue2;", "()Lmd0/ue2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.te2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class NotificationInModuleMessageInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ve2> moduleName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ue2 name;

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationInModuleMessageInput(@NotNull AbstractC46506w0<? extends ve2> moduleName, @NotNull ue2 name) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.moduleName = moduleName;
        this.name = name;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ve2> m158545a() {
        return this.moduleName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ue2 getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationInModuleMessageInput)) {
            return false;
        }
        NotificationInModuleMessageInput notificationInModuleMessageInput = (NotificationInModuleMessageInput) other;
        return Intrinsics.m123810e(this.moduleName, notificationInModuleMessageInput.moduleName) && this.name == notificationInModuleMessageInput.name;
    }

    public int hashCode() {
        return (this.moduleName.hashCode() * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "NotificationInModuleMessageInput(moduleName=" + this.moduleName + ", name=" + this.name + ")";
    }
}
