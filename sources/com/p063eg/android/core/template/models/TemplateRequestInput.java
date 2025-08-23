package com.p063eg.android.core.template.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateRequestInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateRequestInput;", "", "templateId", "", "egPlatformUrl", "fallbackTemplate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getTemplateId", "()Ljava/lang/String;", "getEgPlatformUrl", "getFallbackTemplate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/eg/android/core/template/models/TemplateRequestInput;", "equals", "", "other", "hashCode", "toString", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final /* data */ class TemplateRequestInput {
    public static final int $stable = 0;
    private final String egPlatformUrl;
    private final Integer fallbackTemplate;
    private final String templateId;

    public TemplateRequestInput() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TemplateRequestInput copy$default(TemplateRequestInput templateRequestInput, String str, String str2, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateRequestInput.templateId;
        }
        if ((i14 & 2) != 0) {
            str2 = templateRequestInput.egPlatformUrl;
        }
        if ((i14 & 4) != 0) {
            num = templateRequestInput.fallbackTemplate;
        }
        return templateRequestInput.copy(str, str2, num);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEgPlatformUrl() {
        return this.egPlatformUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getFallbackTemplate() {
        return this.fallbackTemplate;
    }

    @NotNull
    public final TemplateRequestInput copy(String templateId, String egPlatformUrl, Integer fallbackTemplate) {
        return new TemplateRequestInput(templateId, egPlatformUrl, fallbackTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateRequestInput)) {
            return false;
        }
        TemplateRequestInput templateRequestInput = (TemplateRequestInput) other;
        return Intrinsics.m123810e(this.templateId, templateRequestInput.templateId) && Intrinsics.m123810e(this.egPlatformUrl, templateRequestInput.egPlatformUrl) && Intrinsics.m123810e(this.fallbackTemplate, templateRequestInput.fallbackTemplate);
    }

    public final String getEgPlatformUrl() {
        return this.egPlatformUrl;
    }

    public final Integer getFallbackTemplate() {
        return this.fallbackTemplate;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.egPlatformUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.fallbackTemplate;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateRequestInput(templateId=" + this.templateId + ", egPlatformUrl=" + this.egPlatformUrl + ", fallbackTemplate=" + this.fallbackTemplate + ")";
    }

    public TemplateRequestInput(String str, String str2, Integer num) {
        this.templateId = str;
        this.egPlatformUrl = str2;
        this.fallbackTemplate = num;
    }

    public /* synthetic */ TemplateRequestInput(String str, String str2, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : num);
    }
}
