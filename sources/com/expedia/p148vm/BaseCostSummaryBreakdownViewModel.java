package com.expedia.p148vm;

import com.expediagroup.egds.tokens.AbstractC18527l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: BaseCostSummaryBreakdownViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003R%\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR1\u0010\u0010\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000f \b*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00140\u00140\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel;", "", "<init>", "()V", "", "trackBreakDownClicked", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "iconVisibilityObservable", "Lvt3/b;", "getIconVisibilityObservable", "()Lvt3/b;", "Lvt3/a;", "", "Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow;", "addRows", "Lvt3/a;", "getAddRows", "()Lvt3/a;", "", "priceSummaryContainerDescription", "getPriceSummaryContainerDescription", "CostSummaryBreakdownRow", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class BaseCostSummaryBreakdownViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<List<CostSummaryBreakdownRow>> addRows;

    @NotNull
    private final C78332b<Boolean> iconVisibilityObservable;

    @NotNull
    private final C78332b<String> priceSummaryContainerDescription;

    /* compiled from: BaseCostSummaryBreakdownViewModel.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001:\u00011Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b!\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b0\u0010/¨\u00062"}, m122960d2 = {"Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow;", "", "", "title", "cost", "", "titleColor", "costColor", "separatorColor", "Lcom/expediagroup/egds/tokens/l;", "titleTypeface", "costTypeface", "", "separator", "strikeThrough", "", "titleTextSize", "costTextSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/expediagroup/egds/tokens/l;Lcom/expediagroup/egds/tokens/l;ZZLjava/lang/Float;Ljava/lang/Float;)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getCost", "Ljava/lang/Integer;", "getTitleColor", "()Ljava/lang/Integer;", "getCostColor", "getSeparatorColor", "Lcom/expediagroup/egds/tokens/l;", "getTitleTypeface", "()Lcom/expediagroup/egds/tokens/l;", "setTitleTypeface", "(Lcom/expediagroup/egds/tokens/l;)V", "getCostTypeface", "setCostTypeface", "Z", "getSeparator", "()Z", "getStrikeThrough", "Ljava/lang/Float;", "getTitleTextSize", "()Ljava/lang/Float;", "getCostTextSize", "Builder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CostSummaryBreakdownRow {
        public static final int $stable = 8;
        private final String cost;
        private final Integer costColor;
        private final Float costTextSize;
        private AbstractC18527l costTypeface;
        private final boolean separator;
        private final Integer separatorColor;
        private final boolean strikeThrough;
        private final String title;
        private final Integer titleColor;
        private final Float titleTextSize;
        private AbstractC18527l titleTypeface;

        /* compiled from: BaseCostSummaryBreakdownViewModel.kt */
        @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R$\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R$\u0010+\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&\"\u0004\b-\u0010(R$\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\"\u0010\u0005\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00105\u001a\u0004\b:\u00107\"\u0004\b;\u00109R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\r\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010<\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@¨\u0006C"}, m122960d2 = {"Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "", "<init>", "()V", "Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow;", "separator", "()Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow;", "", "strikeThrough", "(Z)Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "", "titleTextSize", "(F)Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "costTextSize", "", "title", "(Ljava/lang/String;)Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "cost", "", "color", "(I)Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "titleColor", "costColor", "Lcom/expediagroup/egds/tokens/l;", "typeface", "(Lcom/expediagroup/egds/tokens/l;)Lcom/expedia/vm/BaseCostSummaryBreakdownViewModel$CostSummaryBreakdownRow$Builder;", "titleTypeface", "costTypeface", "build", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCost", "setCost", "Ljava/lang/Integer;", "getTitleColor", "()Ljava/lang/Integer;", "setTitleColor", "(Ljava/lang/Integer;)V", "getCostColor", "setCostColor", "separatorColor", "getSeparatorColor", "setSeparatorColor", "Lcom/expediagroup/egds/tokens/l;", "getTitleTypeface", "()Lcom/expediagroup/egds/tokens/l;", "setTitleTypeface", "(Lcom/expediagroup/egds/tokens/l;)V", "getCostTypeface", "setCostTypeface", "Z", "getSeparator", "()Z", "setSeparator", "(Z)V", "getStrikeThrough", "setStrikeThrough", "Ljava/lang/Float;", "getTitleTextSize", "()Ljava/lang/Float;", "setTitleTextSize", "(Ljava/lang/Float;)V", "getCostTextSize", "setCostTextSize", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Builder {
            public static final int $stable = 8;
            private String cost;
            private Integer costColor;
            private Float costTextSize;
            private AbstractC18527l costTypeface;
            private boolean separator;
            private Integer separatorColor;
            private boolean strikeThrough;
            private String title;
            private Integer titleColor;
            private Float titleTextSize;
            private AbstractC18527l titleTypeface;

            @NotNull
            public final CostSummaryBreakdownRow build() {
                return new CostSummaryBreakdownRow(this.title, this.cost, this.titleColor, this.costColor, this.separatorColor, this.titleTypeface, this.costTypeface, this.separator, this.strikeThrough, this.titleTextSize, this.costTextSize);
            }

            @NotNull
            public final Builder color(int color) {
                titleColor(color);
                costColor(color);
                return this;
            }

            @NotNull
            public final Builder cost(String cost) {
                this.cost = cost;
                if (cost == null || cost.length() == 0) {
                    throw new IllegalArgumentException("Cost can not be null or empty");
                }
                return this;
            }

            @NotNull
            public final Builder costColor(int costColor) {
                this.costColor = Integer.valueOf(costColor);
                return this;
            }

            @NotNull
            public final Builder costTextSize(float costTextSize) {
                this.costTextSize = Float.valueOf(costTextSize);
                return this;
            }

            @NotNull
            public final Builder costTypeface(AbstractC18527l costTypeface) {
                this.costTypeface = costTypeface;
                return this;
            }

            public final String getCost() {
                return this.cost;
            }

            public final Integer getCostColor() {
                return this.costColor;
            }

            public final Float getCostTextSize() {
                return this.costTextSize;
            }

            public final AbstractC18527l getCostTypeface() {
                return this.costTypeface;
            }

            public final boolean getSeparator() {
                return this.separator;
            }

            public final Integer getSeparatorColor() {
                return this.separatorColor;
            }

            public final boolean getStrikeThrough() {
                return this.strikeThrough;
            }

            public final String getTitle() {
                return this.title;
            }

            public final Integer getTitleColor() {
                return this.titleColor;
            }

            public final Float getTitleTextSize() {
                return this.titleTextSize;
            }

            public final AbstractC18527l getTitleTypeface() {
                return this.titleTypeface;
            }

            @NotNull
            public final CostSummaryBreakdownRow separator() {
                this.separator = true;
                return build();
            }

            public final void setCost(String str) {
                this.cost = str;
            }

            public final void setCostColor(Integer num) {
                this.costColor = num;
            }

            public final void setCostTextSize(Float f14) {
                this.costTextSize = f14;
            }

            public final void setCostTypeface(AbstractC18527l abstractC18527l) {
                this.costTypeface = abstractC18527l;
            }

            public final void setSeparator(boolean z14) {
                this.separator = z14;
            }

            public final void setSeparatorColor(Integer num) {
                this.separatorColor = num;
            }

            public final void setStrikeThrough(boolean z14) {
                this.strikeThrough = z14;
            }

            public final void setTitle(String str) {
                this.title = str;
            }

            public final void setTitleColor(Integer num) {
                this.titleColor = num;
            }

            public final void setTitleTextSize(Float f14) {
                this.titleTextSize = f14;
            }

            public final void setTitleTypeface(AbstractC18527l abstractC18527l) {
                this.titleTypeface = abstractC18527l;
            }

            @NotNull
            public final Builder strikeThrough(boolean strikeThrough) {
                this.strikeThrough = strikeThrough;
                return this;
            }

            @NotNull
            public final Builder title(String title) {
                this.title = title;
                if (title == null || title.length() == 0) {
                    throw new IllegalArgumentException("Title can not be null or empty");
                }
                return this;
            }

            @NotNull
            public final Builder titleColor(int titleColor) {
                this.titleColor = Integer.valueOf(titleColor);
                return this;
            }

            @NotNull
            public final Builder titleTextSize(float titleTextSize) {
                this.titleTextSize = Float.valueOf(titleTextSize);
                return this;
            }

            @NotNull
            public final Builder titleTypeface(AbstractC18527l titleTypeface) {
                this.titleTypeface = titleTypeface;
                return this;
            }

            @NotNull
            public final Builder typeface(AbstractC18527l typeface) {
                titleTypeface(typeface);
                costTypeface(typeface);
                return this;
            }
        }

        public CostSummaryBreakdownRow(String str, String str2, Integer num, Integer num2, Integer num3, AbstractC18527l abstractC18527l, AbstractC18527l abstractC18527l2, boolean z14, boolean z15, Float f14, Float f15) {
            this.title = str;
            this.cost = str2;
            this.titleColor = num;
            this.costColor = num2;
            this.separatorColor = num3;
            this.titleTypeface = abstractC18527l;
            this.costTypeface = abstractC18527l2;
            this.separator = z14;
            this.strikeThrough = z15;
            this.titleTextSize = f14;
            this.costTextSize = f15;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CostSummaryBreakdownRow)) {
                return false;
            }
            CostSummaryBreakdownRow costSummaryBreakdownRow = (CostSummaryBreakdownRow) other;
            return Intrinsics.m123810e(this.title, costSummaryBreakdownRow.title) && Intrinsics.m123810e(this.cost, costSummaryBreakdownRow.cost) && Intrinsics.m123810e(this.titleColor, costSummaryBreakdownRow.titleColor) && Intrinsics.m123810e(this.costColor, costSummaryBreakdownRow.costColor) && Intrinsics.m123810e(this.separatorColor, costSummaryBreakdownRow.separatorColor) && Intrinsics.m123810e(this.titleTypeface, costSummaryBreakdownRow.titleTypeface) && Intrinsics.m123810e(this.costTypeface, costSummaryBreakdownRow.costTypeface) && this.separator == costSummaryBreakdownRow.separator && this.strikeThrough == costSummaryBreakdownRow.strikeThrough && Intrinsics.m123809d(this.titleTextSize, costSummaryBreakdownRow.titleTextSize) && Intrinsics.m123809d(this.costTextSize, costSummaryBreakdownRow.costTextSize);
        }

        public final String getCost() {
            return this.cost;
        }

        public final Integer getCostColor() {
            return this.costColor;
        }

        public final Float getCostTextSize() {
            return this.costTextSize;
        }

        public final AbstractC18527l getCostTypeface() {
            return this.costTypeface;
        }

        public final boolean getSeparator() {
            return this.separator;
        }

        public final Integer getSeparatorColor() {
            return this.separatorColor;
        }

        public final boolean getStrikeThrough() {
            return this.strikeThrough;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getTitleColor() {
            return this.titleColor;
        }

        public final Float getTitleTextSize() {
            return this.titleTextSize;
        }

        public final AbstractC18527l getTitleTypeface() {
            return this.titleTypeface;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.cost;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            Integer num = this.titleColor;
            int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
            Integer num2 = this.costColor;
            int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
            Integer num3 = this.separatorColor;
            int iIntValue3 = (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31;
            AbstractC18527l abstractC18527l = this.titleTypeface;
            int iHashCode3 = (iIntValue3 + (abstractC18527l != null ? abstractC18527l.hashCode() : 0)) * 31;
            AbstractC18527l abstractC18527l2 = this.costTypeface;
            int iHashCode4 = (((((iHashCode3 + (abstractC18527l2 != null ? abstractC18527l2.hashCode() : 0)) * 31) + Boolean.hashCode(this.separator)) * 31) + Boolean.hashCode(this.strikeThrough)) * 31;
            Float f14 = this.titleTextSize;
            int iHashCode5 = (iHashCode4 + (f14 != null ? f14.hashCode() : 0)) * 31;
            Float f15 = this.costTextSize;
            return iHashCode5 + (f15 != null ? f15.hashCode() : 0);
        }

        public final void setCostTypeface(AbstractC18527l abstractC18527l) {
            this.costTypeface = abstractC18527l;
        }

        public final void setTitleTypeface(AbstractC18527l abstractC18527l) {
            this.titleTypeface = abstractC18527l;
        }
    }

    public BaseCostSummaryBreakdownViewModel() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.iconVisibilityObservable = c78332bM246056c;
        C78331a<List<CostSummaryBreakdownRow>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.addRows = c78331aM246046c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.priceSummaryContainerDescription = c78332bM246056c2;
    }

    @NotNull
    public final C78331a<List<CostSummaryBreakdownRow>> getAddRows() {
        return this.addRows;
    }

    @NotNull
    public final C78332b<Boolean> getIconVisibilityObservable() {
        return this.iconVisibilityObservable;
    }

    @NotNull
    public final C78332b<String> getPriceSummaryContainerDescription() {
        return this.priceSummaryContainerDescription;
    }

    public abstract void trackBreakDownClicked();
}
