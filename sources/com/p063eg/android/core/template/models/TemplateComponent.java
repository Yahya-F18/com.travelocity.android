package com.p063eg.android.core.template.models;

import com.p063eg.clickstream.serde.Key;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import nw3.C56339b;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: TemplateComponent.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!JP\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateComponent;", "", "", "type", "Lcom/eg/android/core/template/models/TemplateComponentMetadata;", Key.METADATA, "", "children", "", "config", "<init>", "(Ljava/lang/String;Lcom/eg/android/core/template/models/TemplateComponentMetadata;Ljava/util/List;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/eg/android/core/template/models/TemplateComponentMetadata;Ljava/util/List;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$template_release", "(Lcom/eg/android/core/template/models/TemplateComponent;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "component3", "()Ljava/util/List;", "component4", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Lcom/eg/android/core/template/models/TemplateComponentMetadata;Ljava/util/List;Ljava/util/Map;)Lcom/eg/android/core/template/models/TemplateComponent;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "getMetadata", "Ljava/util/List;", "getChildren", "Ljava/util/Map;", "getConfig", "Companion", "$serializer", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes17.dex */
public final /* data */ class TemplateComponent {

    @NotNull
    private final List<TemplateComponent> children;
    private final Map<String, Object> config;
    private final TemplateComponentMetadata metadata;

    @NotNull
    private final String type;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, new C66195b1(C66302x2.f265857a, C58471a.m182808u(new C56339b(Reflection.m123839c(Object.class), null, new InterfaceC56343d[0])))};

    /* compiled from: TemplateComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateComponent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/eg/android/core/template/models/TemplateComponent;", "serializer", "()Lnw3/d;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TemplateComponent> serializer() {
            return TemplateComponent$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TemplateComponent(int i14, String str, TemplateComponentMetadata templateComponentMetadata, List list, Map map, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, TemplateComponent$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        if ((i14 & 2) == 0) {
            this.metadata = null;
        } else {
            this.metadata = templateComponentMetadata;
        }
        if ((i14 & 4) == 0) {
            this.children = C41063f.m123527n();
        } else {
            this.children = list;
        }
        if ((i14 & 8) == 0) {
            this.config = C41077t.m123590j();
        } else {
            this.config = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateComponent copy$default(TemplateComponent templateComponent, String str, TemplateComponentMetadata templateComponentMetadata, List list, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateComponent.type;
        }
        if ((i14 & 2) != 0) {
            templateComponentMetadata = templateComponent.metadata;
        }
        if ((i14 & 4) != 0) {
            list = templateComponent.children;
        }
        if ((i14 & 8) != 0) {
            map = templateComponent.config;
        }
        return templateComponent.copy(str, templateComponentMetadata, list, map);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$template_release(TemplateComponent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.type);
        if (output.mo196960F(serialDesc, 1) || self.metadata != null) {
            output.mo196987z(serialDesc, 1, TemplateComponentMetadata$$serializer.INSTANCE, self.metadata);
        }
        if (output.mo196960F(serialDesc, 2) || !Intrinsics.m123810e(self.children, C41063f.m123527n())) {
            output.mo196976o(serialDesc, 2, new C66213f(TemplateComponent$$serializer.INSTANCE), self.children);
        }
        if (!output.mo196960F(serialDesc, 3) && Intrinsics.m123810e(self.config, C41077t.m123590j())) {
            return;
        }
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.config);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final TemplateComponentMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<TemplateComponent> component3() {
        return this.children;
    }

    public final Map<String, Object> component4() {
        return this.config;
    }

    @NotNull
    public final TemplateComponent copy(@NotNull String type, TemplateComponentMetadata metadata, @NotNull List<TemplateComponent> children, Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(children, "children");
        return new TemplateComponent(type, metadata, children, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateComponent)) {
            return false;
        }
        TemplateComponent templateComponent = (TemplateComponent) other;
        return Intrinsics.m123810e(this.type, templateComponent.type) && Intrinsics.m123810e(this.metadata, templateComponent.metadata) && Intrinsics.m123810e(this.children, templateComponent.children) && Intrinsics.m123810e(this.config, templateComponent.config);
    }

    @NotNull
    public final List<TemplateComponent> getChildren() {
        return this.children;
    }

    public final Map<String, Object> getConfig() {
        return this.config;
    }

    public final TemplateComponentMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        TemplateComponentMetadata templateComponentMetadata = this.metadata;
        int iHashCode2 = (((iHashCode + (templateComponentMetadata == null ? 0 : templateComponentMetadata.hashCode())) * 31) + this.children.hashCode()) * 31;
        Map<String, Object> map = this.config;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateComponent(type=" + this.type + ", metadata=" + this.metadata + ", children=" + this.children + ", config=" + this.config + ")";
    }

    public TemplateComponent(@NotNull String type, TemplateComponentMetadata templateComponentMetadata, @NotNull List<TemplateComponent> children, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(children, "children");
        this.type = type;
        this.metadata = templateComponentMetadata;
        this.children = children;
        this.config = map;
    }

    public /* synthetic */ TemplateComponent(String str, TemplateComponentMetadata templateComponentMetadata, List list, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : templateComponentMetadata, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? C41077t.m123590j() : map);
    }
}
