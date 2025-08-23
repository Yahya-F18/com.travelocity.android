package com.expedia.p125lx.searchresults.header;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortDisclaimer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "clickAction", "Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;)V", "getText", "()Ljava/lang/String;", "getClickAction", "()Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SortDisclaimer {
    public static final int $stable = 0;

    @NotNull
    private final SortDisclaimerClickAction clickAction;
    private final String text;

    public SortDisclaimer(String str, @NotNull SortDisclaimerClickAction clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.text = str;
        this.clickAction = clickAction;
    }

    public static /* synthetic */ SortDisclaimer copy$default(SortDisclaimer sortDisclaimer, String str, SortDisclaimerClickAction sortDisclaimerClickAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sortDisclaimer.text;
        }
        if ((i14 & 2) != 0) {
            sortDisclaimerClickAction = sortDisclaimer.clickAction;
        }
        return sortDisclaimer.copy(str, sortDisclaimerClickAction);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SortDisclaimerClickAction getClickAction() {
        return this.clickAction;
    }

    @NotNull
    public final SortDisclaimer copy(String text, @NotNull SortDisclaimerClickAction clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        return new SortDisclaimer(text, clickAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortDisclaimer)) {
            return false;
        }
        SortDisclaimer sortDisclaimer = (SortDisclaimer) other;
        return Intrinsics.m123810e(this.text, sortDisclaimer.text) && Intrinsics.m123810e(this.clickAction, sortDisclaimer.clickAction);
    }

    @NotNull
    public final SortDisclaimerClickAction getClickAction() {
        return this.clickAction;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.clickAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortDisclaimer(text=" + this.text + ", clickAction=" + this.clickAction + ")";
    }
}
