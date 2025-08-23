package com.p063eg.android.core.template.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: TemplateResponse.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB_\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u001e\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010$JX\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001dJ\u0010\u0010(\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\"R%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010$¨\u00069"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateResponse;", "", "", "id", "version", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "components", "Lcom/eg/android/core/template/models/ModelError;", "errors", "", "extension", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/eg/android/core/template/models/ModelError;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/eg/android/core/template/models/ModelError;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$template_release", "(Lcom/eg/android/core/template/models/TemplateResponse;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/eg/android/core/template/models/ModelError;", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/eg/android/core/template/models/ModelError;Ljava/util/Map;)Lcom/eg/android/core/template/models/TemplateResponse;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getVersion", "Ljava/util/List;", "getComponents", "Lcom/eg/android/core/template/models/ModelError;", "getErrors", "Ljava/util/Map;", "getExtension", "Companion", "$serializer", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes17.dex */
public final /* data */ class TemplateResponse {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    @NotNull
    private final List<TemplateComponent> components;
    private final ModelError errors;
    private final Map<String, String> extension;

    @NotNull
    private final String id;

    @NotNull
    private final String version;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TemplateResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateResponse$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/eg/android/core/template/models/TemplateResponse;", "serializer", "()Lnw3/d;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TemplateResponse> serializer() {
            return TemplateResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66213f c66213f = new C66213f(TemplateComponent$$serializer.INSTANCE);
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, c66213f, null, new C66195b1(c66302x2, c66302x2)};
    }

    public /* synthetic */ TemplateResponse(int i14, String str, String str2, List list, ModelError modelError, Map map, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, TemplateResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.version = str2;
        this.components = list;
        if ((i14 & 8) == 0) {
            this.errors = null;
        } else {
            this.errors = modelError;
        }
        if ((i14 & 16) == 0) {
            this.extension = null;
        } else {
            this.extension = map;
        }
    }

    public static /* synthetic */ TemplateResponse copy$default(TemplateResponse templateResponse, String str, String str2, List list, ModelError modelError, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateResponse.id;
        }
        if ((i14 & 2) != 0) {
            str2 = templateResponse.version;
        }
        if ((i14 & 4) != 0) {
            list = templateResponse.components;
        }
        if ((i14 & 8) != 0) {
            modelError = templateResponse.errors;
        }
        if ((i14 & 16) != 0) {
            map = templateResponse.extension;
        }
        Map map2 = map;
        List list2 = list;
        return templateResponse.copy(str, str2, list2, modelError, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$template_release(TemplateResponse self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.id);
        output.mo196984w(serialDesc, 1, self.version);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.components);
        if (output.mo196960F(serialDesc, 3) || self.errors != null) {
            output.mo196987z(serialDesc, 3, ModelError$$serializer.INSTANCE, self.errors);
        }
        if (!output.mo196960F(serialDesc, 4) && self.extension == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.extension);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final List<TemplateComponent> component3() {
        return this.components;
    }

    /* renamed from: component4, reason: from getter */
    public final ModelError getErrors() {
        return this.errors;
    }

    public final Map<String, String> component5() {
        return this.extension;
    }

    @NotNull
    public final TemplateResponse copy(@NotNull String id4, @NotNull String version, @NotNull List<TemplateComponent> components, ModelError errors, Map<String, String> extension) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(components, "components");
        return new TemplateResponse(id4, version, components, errors, extension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateResponse)) {
            return false;
        }
        TemplateResponse templateResponse = (TemplateResponse) other;
        return Intrinsics.m123810e(this.id, templateResponse.id) && Intrinsics.m123810e(this.version, templateResponse.version) && Intrinsics.m123810e(this.components, templateResponse.components) && Intrinsics.m123810e(this.errors, templateResponse.errors) && Intrinsics.m123810e(this.extension, templateResponse.extension);
    }

    @NotNull
    public final List<TemplateComponent> getComponents() {
        return this.components;
    }

    public final ModelError getErrors() {
        return this.errors;
    }

    public final Map<String, String> getExtension() {
        return this.extension;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.version.hashCode()) * 31) + this.components.hashCode()) * 31;
        ModelError modelError = this.errors;
        int iHashCode2 = (iHashCode + (modelError == null ? 0 : modelError.hashCode())) * 31;
        Map<String, String> map = this.extension;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateResponse(id=" + this.id + ", version=" + this.version + ", components=" + this.components + ", errors=" + this.errors + ", extension=" + this.extension + ")";
    }

    public TemplateResponse(@NotNull String id4, @NotNull String version, @NotNull List<TemplateComponent> components, ModelError modelError, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(components, "components");
        this.id = id4;
        this.version = version;
        this.components = components;
        this.errors = modelError;
        this.extension = map;
    }

    public /* synthetic */ TemplateResponse(String str, String str2, List list, ModelError modelError, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i14 & 8) != 0 ? null : modelError, (i14 & 16) != 0 ? null : map);
    }
}
