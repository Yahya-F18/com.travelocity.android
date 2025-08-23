package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: VersionRequirement.kt */
/* loaded from: classes11.dex */
public final class VersionRequirementTable {

    /* renamed from: b */
    @NotNull
    public static final Companion f162722b = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final VersionRequirementTable f162723c = new VersionRequirementTable(C41063f.m123527n());

    /* renamed from: a */
    @NotNull
    public final List<ProtoBuf.VersionRequirement> f162724a;

    /* compiled from: VersionRequirement.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VersionRequirementTable m127635a(@NotNull ProtoBuf.VersionRequirementTable table) {
            Intrinsics.checkNotNullParameter(table, "table");
            if (table.m127568q() == 0) {
                return m127636b();
            }
            List<ProtoBuf.VersionRequirement> listM127569r = table.m127569r();
            Intrinsics.checkNotNullExpressionValue(listM127569r, "getRequirementList(...)");
            return new VersionRequirementTable(listM127569r, null);
        }

        @NotNull
        /* renamed from: b */
        public final VersionRequirementTable m127636b() {
            return VersionRequirementTable.f162723c;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VersionRequirementTable(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public VersionRequirementTable(List<ProtoBuf.VersionRequirement> list) {
        this.f162724a = list;
    }
}
