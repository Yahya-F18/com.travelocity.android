package com.p063eg.android.core.template.models;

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
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: ErrorCause.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJH\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b.\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b/\u0010\u001a¨\u00062"}, m122960d2 = {"Lcom/eg/android/core/template/models/ErrorCause;", "", "", "type", "detail", "Lcom/eg/android/core/template/models/LOCATION;", "location", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/android/core/template/models/LOCATION;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/eg/android/core/template/models/LOCATION;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$template_release", "(Lcom/eg/android/core/template/models/ErrorCause;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/eg/android/core/template/models/LOCATION;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/android/core/template/models/LOCATION;Ljava/lang/String;Ljava/lang/String;)Lcom/eg/android/core/template/models/ErrorCause;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getDetail", "Lcom/eg/android/core/template/models/LOCATION;", "getLocation", "getName", "getValue", "Companion", "$serializer", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes17.dex */
public final /* data */ class ErrorCause {
    public static final int $stable = 0;

    @NotNull
    private final String detail;
    private final LOCATION location;
    private final String name;

    @NotNull
    private final String type;
    private final String value;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, C66234j0.m207739b("com.eg.android.core.template.models.LOCATION", LOCATION.values()), null, null};

    /* compiled from: ErrorCause.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/ErrorCause$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/eg/android/core/template/models/ErrorCause;", "serializer", "()Lnw3/d;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ErrorCause> serializer() {
            return ErrorCause$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ErrorCause(int i14, String str, String str2, LOCATION location, String str3, String str4, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, ErrorCause$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.detail = str2;
        if ((i14 & 4) == 0) {
            this.location = null;
        } else {
            this.location = location;
        }
        if ((i14 & 8) == 0) {
            this.name = null;
        } else {
            this.name = str3;
        }
        if ((i14 & 16) == 0) {
            this.value = null;
        } else {
            this.value = str4;
        }
    }

    public static /* synthetic */ ErrorCause copy$default(ErrorCause errorCause, String str, String str2, LOCATION location, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = errorCause.type;
        }
        if ((i14 & 2) != 0) {
            str2 = errorCause.detail;
        }
        if ((i14 & 4) != 0) {
            location = errorCause.location;
        }
        if ((i14 & 8) != 0) {
            str3 = errorCause.name;
        }
        if ((i14 & 16) != 0) {
            str4 = errorCause.value;
        }
        String str5 = str4;
        LOCATION location2 = location;
        return errorCause.copy(str, str2, location2, str3, str5);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$template_release(ErrorCause self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.type);
        output.mo196984w(serialDesc, 1, self.detail);
        if (output.mo196960F(serialDesc, 2) || self.location != null) {
            output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.location);
        }
        if (output.mo196960F(serialDesc, 3) || self.name != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.name);
        }
        if (!output.mo196960F(serialDesc, 4) && self.value == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.value);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* renamed from: component3, reason: from getter */
    public final LOCATION getLocation() {
        return this.location;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final ErrorCause copy(@NotNull String type, @NotNull String detail, LOCATION location, String name, String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new ErrorCause(type, detail, location, name, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorCause)) {
            return false;
        }
        ErrorCause errorCause = (ErrorCause) other;
        return Intrinsics.m123810e(this.type, errorCause.type) && Intrinsics.m123810e(this.detail, errorCause.detail) && this.location == errorCause.location && Intrinsics.m123810e(this.name, errorCause.name) && Intrinsics.m123810e(this.value, errorCause.value);
    }

    @NotNull
    public final String getDetail() {
        return this.detail;
    }

    public final LOCATION getLocation() {
        return this.location;
    }

    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.detail.hashCode()) * 31;
        LOCATION location = this.location;
        int iHashCode2 = (iHashCode + (location == null ? 0 : location.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorCause(type=" + this.type + ", detail=" + this.detail + ", location=" + this.location + ", name=" + this.name + ", value=" + this.value + ")";
    }

    public ErrorCause(@NotNull String type, @NotNull String detail, LOCATION location, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.type = type;
        this.detail = detail;
        this.location = location;
        this.name = str;
        this.value = str2;
    }

    public /* synthetic */ ErrorCause(String str, String str2, LOCATION location, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : location, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4);
    }
}
