package com.p063eg.clickstream.api;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/eg/clickstream/api/Identifiers;", "Ljava/io/Serializable;", "device_user_agent_id", "", "(Ljava/lang/String;)V", "getDevice_user_agent_id", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class Identifiers implements Serializable {

    @NotNull
    private final String device_user_agent_id;

    public Identifiers(@NotNull String device_user_agent_id) {
        Intrinsics.checkNotNullParameter(device_user_agent_id, "device_user_agent_id");
        this.device_user_agent_id = device_user_agent_id;
    }

    public static /* synthetic */ Identifiers copy$default(Identifiers identifiers, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = identifiers.device_user_agent_id;
        }
        return identifiers.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDevice_user_agent_id() {
        return this.device_user_agent_id;
    }

    @NotNull
    public final Identifiers copy(@NotNull String device_user_agent_id) {
        Intrinsics.checkNotNullParameter(device_user_agent_id, "device_user_agent_id");
        return new Identifiers(device_user_agent_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Identifiers) && Intrinsics.m123810e(this.device_user_agent_id, ((Identifiers) other).device_user_agent_id);
    }

    @NotNull
    public final String getDevice_user_agent_id() {
        return this.device_user_agent_id;
    }

    public int hashCode() {
        return this.device_user_agent_id.hashCode();
    }

    @NotNull
    public String toString() {
        return "Identifiers(device_user_agent_id=" + this.device_user_agent_id + ")";
    }
}
