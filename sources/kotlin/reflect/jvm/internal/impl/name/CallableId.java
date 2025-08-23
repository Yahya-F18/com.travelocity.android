package kotlin.reflect.jvm.internal.impl.name;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: CallableId.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CallableId {

    /* renamed from: f */
    @NotNull
    public static final Companion f162844f = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Name f162845g;

    /* renamed from: h */
    @NotNull
    public static final FqName f162846h;

    /* renamed from: a */
    @NotNull
    public final FqName f162847a;

    /* renamed from: b */
    public final FqName f162848b;

    /* renamed from: c */
    @NotNull
    public final Name f162849c;

    /* renamed from: d */
    public final ClassId f162850d;

    /* renamed from: e */
    public final FqName f162851e;

    /* compiled from: CallableId.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Name name = SpecialNames.f162884m;
        f162845g = name;
        FqName fqNameM127852k = FqName.m127852k(name);
        Intrinsics.checkNotNullExpressionValue(fqNameM127852k, "topLevel(...)");
        f162846h = fqNameM127852k;
    }

    public CallableId(FqName fqName, FqName fqName2, Name name, ClassId classId, FqName fqName3) {
        this.f162847a = fqName;
        this.f162848b = fqName2;
        this.f162849c = name;
        this.f162850d = classId;
        this.f162851e = fqName3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallableId)) {
            return false;
        }
        CallableId callableId = (CallableId) obj;
        return Intrinsics.m123810e(this.f162847a, callableId.f162847a) && Intrinsics.m123810e(this.f162848b, callableId.f162848b) && Intrinsics.m123810e(this.f162849c, callableId.f162849c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f162847a.hashCode()) * 31;
        FqName fqName = this.f162848b;
        return ((iHashCode + (fqName != null ? fqName.hashCode() : 0)) * 31) + this.f162849c.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        String strM127853b = this.f162847a.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        sb4.append(C41405k.m130406I(strM127853b, '.', '/', false, 4, null));
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        FqName fqName = this.f162848b;
        if (fqName != null) {
            sb4.append(fqName);
            sb4.append(TypeaheadConstants.DOT_VALUE);
        }
        sb4.append(this.f162849c);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallableId(@NotNull FqName packageName, @NotNull Name callableName) {
        this(packageName, null, callableName, null, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
    }
}
