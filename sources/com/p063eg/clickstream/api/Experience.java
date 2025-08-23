package com.p063eg.clickstream.api;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0018"}, m122960d2 = {"Lcom/eg/clickstream/api/Experience;", "Ljava/io/Serializable;", "page_name", "", "(Ljava/lang/String;)V", "app_name", "getApp_name", "()Ljava/lang/String;", "setApp_name", C20314k.a.f69545q, "getApp_version", "setApp_version", "experience_type", "getExperience_type", "getPage_name", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class Experience implements Serializable {
    private String app_name;
    private String app_version;

    @NotNull
    private final String experience_type;

    @NotNull
    private final String page_name;

    public Experience(@NotNull String page_name) {
        Intrinsics.checkNotNullParameter(page_name, "page_name");
        this.page_name = page_name;
        this.experience_type = "Native App";
    }

    public static /* synthetic */ Experience copy$default(Experience experience, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = experience.page_name;
        }
        return experience.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPage_name() {
        return this.page_name;
    }

    @NotNull
    public final Experience copy(@NotNull String page_name) {
        Intrinsics.checkNotNullParameter(page_name, "page_name");
        return new Experience(page_name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Experience) && Intrinsics.m123810e(this.page_name, ((Experience) other).page_name);
    }

    public final String getApp_name() {
        return this.app_name;
    }

    public final String getApp_version() {
        return this.app_version;
    }

    @NotNull
    public final String getExperience_type() {
        return this.experience_type;
    }

    @NotNull
    public final String getPage_name() {
        return this.page_name;
    }

    public int hashCode() {
        return this.page_name.hashCode();
    }

    public final void setApp_name(String str) {
        this.app_name = str;
    }

    public final void setApp_version(String str) {
        this.app_version = str;
    }

    @NotNull
    public String toString() {
        return "Experience(page_name=" + this.page_name + ")";
    }
}
