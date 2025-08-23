package com.expedia.cars.data.details;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.DialogContentCarPhrase;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJH\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b \u0010\u000e¨\u0006!"}, m122960d2 = {"Lcom/expedia/cars/data/details/CommonDialog;", "", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", TextNodeElement.JSON_PROPERTY_TEXT, "title", "Ltl/o8;", "phraseText", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/cars/data/details/CommonDialog;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getButtonText", "Ljava/util/List;", "getText", "getTitle", "getPhraseText", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CommonDialog {
    public static final int $stable = 8;

    @NotNull
    private final String buttonText;
    private final List<DialogContentCarPhrase> phraseText;
    private final List<String> text;

    @NotNull
    private final String title;

    public CommonDialog(@NotNull String buttonText, List<String> list, @NotNull String title, List<DialogContentCarPhrase> list2) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(title, "title");
        this.buttonText = buttonText;
        this.text = list;
        this.title = title;
        this.phraseText = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommonDialog copy$default(CommonDialog commonDialog, String str, List list, String str2, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = commonDialog.buttonText;
        }
        if ((i14 & 2) != 0) {
            list = commonDialog.text;
        }
        if ((i14 & 4) != 0) {
            str2 = commonDialog.title;
        }
        if ((i14 & 8) != 0) {
            list2 = commonDialog.phraseText;
        }
        return commonDialog.copy(str, list, str2, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    public final List<String> component2() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<DialogContentCarPhrase> component4() {
        return this.phraseText;
    }

    @NotNull
    public final CommonDialog copy(@NotNull String buttonText, List<String> text, @NotNull String title, List<DialogContentCarPhrase> phraseText) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(title, "title");
        return new CommonDialog(buttonText, text, title, phraseText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonDialog)) {
            return false;
        }
        CommonDialog commonDialog = (CommonDialog) other;
        return Intrinsics.m123810e(this.buttonText, commonDialog.buttonText) && Intrinsics.m123810e(this.text, commonDialog.text) && Intrinsics.m123810e(this.title, commonDialog.title) && Intrinsics.m123810e(this.phraseText, commonDialog.phraseText);
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    public final List<DialogContentCarPhrase> getPhraseText() {
        return this.phraseText;
    }

    public final List<String> getText() {
        return this.text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.buttonText.hashCode() * 31;
        List<String> list = this.text;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.title.hashCode()) * 31;
        List<DialogContentCarPhrase> list2 = this.phraseText;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommonDialog(buttonText=" + this.buttonText + ", text=" + this.text + ", title=" + this.title + ", phraseText=" + this.phraseText + ")";
    }

    public /* synthetic */ CommonDialog(String str, List list, String str2, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : list, str2, (i14 & 8) != 0 ? null : list2);
    }
}
