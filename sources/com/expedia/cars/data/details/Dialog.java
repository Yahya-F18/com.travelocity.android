package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceDetailPriming.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/data/details/Dialog;", "", "__typename", "", "buttonPrimary", "header", "Lcom/expedia/cars/data/details/Header;", "id", "texts", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/details/Header;Ljava/lang/String;Ljava/util/List;)V", "get__typename", "()Ljava/lang/String;", "getButtonPrimary", "getHeader", "()Lcom/expedia/cars/data/details/Header;", "getId", "getTexts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Dialog {
    public static final int $stable = 8;

    @NotNull
    private final String __typename;

    @NotNull
    private final String buttonPrimary;

    @NotNull
    private final Header header;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> texts;

    public Dialog(@NotNull String __typename, @NotNull String buttonPrimary, @NotNull Header header, @NotNull String id4, @NotNull List<String> texts) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(buttonPrimary, "buttonPrimary");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.__typename = __typename;
        this.buttonPrimary = buttonPrimary;
        this.header = header;
        this.id = id4;
        this.texts = texts;
    }

    public static /* synthetic */ Dialog copy$default(Dialog dialog, String str, String str2, Header header, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = dialog.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = dialog.buttonPrimary;
        }
        if ((i14 & 4) != 0) {
            header = dialog.header;
        }
        if ((i14 & 8) != 0) {
            str3 = dialog.id;
        }
        if ((i14 & 16) != 0) {
            list = dialog.texts;
        }
        List list2 = list;
        Header header2 = header;
        return dialog.copy(str, str2, header2, str3, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getButtonPrimary() {
        return this.buttonPrimary;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> component5() {
        return this.texts;
    }

    @NotNull
    public final Dialog copy(@NotNull String __typename, @NotNull String buttonPrimary, @NotNull Header header, @NotNull String id4, @NotNull List<String> texts) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(buttonPrimary, "buttonPrimary");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(texts, "texts");
        return new Dialog(__typename, buttonPrimary, header, id4, texts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Dialog)) {
            return false;
        }
        Dialog dialog = (Dialog) other;
        return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.buttonPrimary, dialog.buttonPrimary) && Intrinsics.m123810e(this.header, dialog.header) && Intrinsics.m123810e(this.id, dialog.id) && Intrinsics.m123810e(this.texts, dialog.texts);
    }

    @NotNull
    public final String getButtonPrimary() {
        return this.buttonPrimary;
    }

    @NotNull
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getTexts() {
        return this.texts;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        return (((((((this.__typename.hashCode() * 31) + this.buttonPrimary.hashCode()) * 31) + this.header.hashCode()) * 31) + this.id.hashCode()) * 31) + this.texts.hashCode();
    }

    @NotNull
    public String toString() {
        return "Dialog(__typename=" + this.__typename + ", buttonPrimary=" + this.buttonPrimary + ", header=" + this.header + ", id=" + this.id + ", texts=" + this.texts + ")";
    }
}
