package com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Identifiers.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Identifiers;", "", "traceIdOfTheView", "", "<init>", "(Ljava/lang/String;)V", "getTraceIdOfTheView", "()Ljava/lang/String;", "setTraceIdOfTheView", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Identifiers {

    @InterfaceC55851c("trace_id_of_the_view")
    private String traceIdOfTheView;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Identifiers$Builder;", "", "<init>", "()V", "traceIdOfTheView", "", "build", "Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Identifiers;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private String traceIdOfTheView;

        @NotNull
        public final Identifiers build() {
            return new Identifiers(this.traceIdOfTheView);
        }

        @NotNull
        public final Builder traceIdOfTheView(String traceIdOfTheView) {
            this.traceIdOfTheView = traceIdOfTheView;
            return this;
        }
    }

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Identifiers$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Identifiers$Builder;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Identifiers() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Identifiers copy$default(Identifiers identifiers, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = identifiers.traceIdOfTheView;
        }
        return identifiers.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    @NotNull
    public final Identifiers copy(String traceIdOfTheView) {
        return new Identifiers(traceIdOfTheView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Identifiers) && Intrinsics.m123810e(this.traceIdOfTheView, ((Identifiers) other).traceIdOfTheView);
    }

    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    public int hashCode() {
        String str = this.traceIdOfTheView;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setTraceIdOfTheView(String str) {
        this.traceIdOfTheView = str;
    }

    @NotNull
    public String toString() {
        return "Identifiers(traceIdOfTheView=" + this.traceIdOfTheView + ")";
    }

    public Identifiers(String str) {
        this.traceIdOfTheView = str;
    }

    public /* synthetic */ Identifiers(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str);
    }
}
