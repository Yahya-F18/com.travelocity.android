package com.expedia.profile.settings.language;

import ad3.EGDSRadioButtonAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LanguageSelectDialogState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u0003\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "", "", "isVisible", "", "indexOfSelectedLanguage", "", "Lad3/a;", "languageOptions", "<init>", "(ZILjava/util/List;)V", "component1", "()Z", "component2", "()I", "component3", "()Ljava/util/List;", "copy", "(ZILjava/util/List;)Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "I", "getIndexOfSelectedLanguage", "Ljava/util/List;", "getLanguageOptions", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class LanguageSelectDialogState {
    public static final int $stable = 8;
    private final int indexOfSelectedLanguage;
    private final boolean isVisible;

    @NotNull
    private final List<EGDSRadioButtonAttributes> languageOptions;

    public LanguageSelectDialogState(boolean z14, int i14, @NotNull List<EGDSRadioButtonAttributes> languageOptions) {
        Intrinsics.checkNotNullParameter(languageOptions, "languageOptions");
        this.isVisible = z14;
        this.indexOfSelectedLanguage = i14;
        this.languageOptions = languageOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanguageSelectDialogState copy$default(LanguageSelectDialogState languageSelectDialogState, boolean z14, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            z14 = languageSelectDialogState.isVisible;
        }
        if ((i15 & 2) != 0) {
            i14 = languageSelectDialogState.indexOfSelectedLanguage;
        }
        if ((i15 & 4) != 0) {
            list = languageSelectDialogState.languageOptions;
        }
        return languageSelectDialogState.copy(z14, i14, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* renamed from: component2, reason: from getter */
    public final int getIndexOfSelectedLanguage() {
        return this.indexOfSelectedLanguage;
    }

    @NotNull
    public final List<EGDSRadioButtonAttributes> component3() {
        return this.languageOptions;
    }

    @NotNull
    public final LanguageSelectDialogState copy(boolean isVisible, int indexOfSelectedLanguage, @NotNull List<EGDSRadioButtonAttributes> languageOptions) {
        Intrinsics.checkNotNullParameter(languageOptions, "languageOptions");
        return new LanguageSelectDialogState(isVisible, indexOfSelectedLanguage, languageOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageSelectDialogState)) {
            return false;
        }
        LanguageSelectDialogState languageSelectDialogState = (LanguageSelectDialogState) other;
        return this.isVisible == languageSelectDialogState.isVisible && this.indexOfSelectedLanguage == languageSelectDialogState.indexOfSelectedLanguage && Intrinsics.m123810e(this.languageOptions, languageSelectDialogState.languageOptions);
    }

    public final int getIndexOfSelectedLanguage() {
        return this.indexOfSelectedLanguage;
    }

    @NotNull
    public final List<EGDSRadioButtonAttributes> getLanguageOptions() {
        return this.languageOptions;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isVisible) * 31) + Integer.hashCode(this.indexOfSelectedLanguage)) * 31) + this.languageOptions.hashCode();
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        return "LanguageSelectDialogState(isVisible=" + this.isVisible + ", indexOfSelectedLanguage=" + this.indexOfSelectedLanguage + ", languageOptions=" + this.languageOptions + ")";
    }

    public /* synthetic */ LanguageSelectDialogState(boolean z14, int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i15 & 2) != 0 ? -1 : i14, list);
    }
}
