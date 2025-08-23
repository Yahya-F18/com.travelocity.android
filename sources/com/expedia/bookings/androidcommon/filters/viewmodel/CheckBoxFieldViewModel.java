package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: CheckBoxFieldViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0007\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u0017\u0010\u000fR%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00050\u00050\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/CheckBoxFieldViewModel;", "", "", PillElement.JSON_PROPERTY_LABEL, "rightLabel", "", "enabled", "isChecked", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "option", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;Ljava/lang/String;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getRightLabel", "Z", "getEnabled", "()Z", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "getOption", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "getDescription", "Lvt3/b;", "kotlin.jvm.PlatformType", "selectedState", "Lvt3/b;", "getSelectedState", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CheckBoxFieldViewModel {
    public static final int $stable = 8;
    private final String description;
    private final boolean enabled;
    private final boolean isChecked;

    @NotNull
    private final String label;

    @NotNull
    private final OptionValue option;

    @NotNull
    private final String rightLabel;

    @NotNull
    private final C78332b<Boolean> selectedState;

    public CheckBoxFieldViewModel(@NotNull String label, @NotNull String rightLabel, boolean z14, boolean z15, @NotNull OptionValue option, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(rightLabel, "rightLabel");
        Intrinsics.checkNotNullParameter(option, "option");
        this.label = label;
        this.rightLabel = rightLabel;
        this.enabled = z14;
        this.isChecked = z15;
        this.option = option;
        this.description = str;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.selectedState = c78332bM246056c;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final OptionValue getOption() {
        return this.option;
    }

    @NotNull
    public final String getRightLabel() {
        return this.rightLabel;
    }

    @NotNull
    public final C78332b<Boolean> getSelectedState() {
        return this.selectedState;
    }

    /* renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public /* synthetic */ CheckBoxFieldViewModel(String str, String str2, boolean z14, boolean z15, OptionValue optionValue, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z14, z15, optionValue, (i14 & 32) != 0 ? null : str3);
    }
}
