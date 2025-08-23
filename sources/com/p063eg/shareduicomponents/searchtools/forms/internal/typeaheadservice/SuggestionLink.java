package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "", "value", "", "target", "useRelativePath", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getValue", "()Ljava/lang/String;", "getTarget", "getUseRelativePath", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SuggestionLink {
    public static final int $stable = 0;

    @NotNull
    private final String target;
    private final boolean useRelativePath;

    @NotNull
    private final String value;

    public SuggestionLink(@NotNull String value, @NotNull String target, boolean z14) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(target, "target");
        this.value = value;
        this.target = target;
        this.useRelativePath = z14;
    }

    public static /* synthetic */ SuggestionLink copy$default(SuggestionLink suggestionLink, String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = suggestionLink.value;
        }
        if ((i14 & 2) != 0) {
            str2 = suggestionLink.target;
        }
        if ((i14 & 4) != 0) {
            z14 = suggestionLink.useRelativePath;
        }
        return suggestionLink.copy(str, str2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getUseRelativePath() {
        return this.useRelativePath;
    }

    @NotNull
    public final SuggestionLink copy(@NotNull String value, @NotNull String target, boolean useRelativePath) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(target, "target");
        return new SuggestionLink(value, target, useRelativePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionLink)) {
            return false;
        }
        SuggestionLink suggestionLink = (SuggestionLink) other;
        return Intrinsics.m123810e(this.value, suggestionLink.value) && Intrinsics.m123810e(this.target, suggestionLink.target) && this.useRelativePath == suggestionLink.useRelativePath;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public final boolean getUseRelativePath() {
        return this.useRelativePath;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.value.hashCode() * 31) + this.target.hashCode()) * 31) + Boolean.hashCode(this.useRelativePath);
    }

    @NotNull
    public String toString() {
        return "SuggestionLink(value=" + this.value + ", target=" + this.target + ", useRelativePath=" + this.useRelativePath + ")";
    }

    public /* synthetic */ SuggestionLink(String str, String str2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? false : z14);
    }
}
